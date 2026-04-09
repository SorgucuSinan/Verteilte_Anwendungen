# Verteilte Anwendungen Übungsaufgabe 1

Mögliche Punktzahl: 10 Punkte

## Deadlines

- 1. Zug: 30.04.2026
- 2. Zug: 30.04.2026

## Aufgabenstellung
Mit dieser Aufgabe erhalten Sie ein Multi-Module Maven Projekt,
welches aus drei Submodulen besteht:
- **quarkus** - Submodul für Aufgabe 1 (Backend mit Filter, Protected Resource und DB Endpoint)
- **wildfly** - Submodul nur für Aufgabe 2 
- **nginx**   - Submodul für Aufgabe 3 (Reverse Proxy vor dem Backend)

Bevor Sie sich jedoch an die Bearbeitung der nachfolgenden Aufgaben machen,
stellen Sie bitte sicher, dass Sie dieses Projekt ohne Fehler mittels Maven bauen können.

```shell script
$ mvn package
```

1.  **(2P)** Folgen Sie der Anleitung in [Quarkus Get Started](quarkus/README.md) und bearbeiten Sie die Aufgabe in den folgenden Schritten: Testen Sie zuerst lokal nur die Endpunkte `GET /hello` und `GET /protected` mit einem REST Client (z.B. curl, Postman oder Insomnia). Bauen Sie danach die Quarkus Applikation als Docker Image in zwei Varianten (JVM und Uber JAR/Fat JAR), starten Sie den Container mit passendem Port Mapping auf Port `8081` und rufen Sie sowohl `GET /hello` als auch `GET /protected` von außen über Port `8081` auf. Das Ergebnis  muss dem lokalen Ergebnis entsprechen. Erklären Sie anschließend die folgenden Punkte:
    - Wie haben Sie die Protected Resource erfolgreich aufgerufen (inklusive notwendiger Header)?
    - Welche Build-Schritte bei den Images fuehren zu Layers?
    - Was ist der Unterschied zwischen JAR und Fat JAR?
    - Wie funktioniert Port Mapping?
2.  **(1P)** Folgen Sie der Anleitung in [WildFly Get Started](wildfly/README.md) und deployen Sie die WAR Applikation im JBoss Application Server. Schreiben Sie anschließend ein Dockerfile mit dem Sie das [offizielle Image des WildFly von Quay.io](https://quay.io/repository/wildfly/wildfly) erweitern. Starten Sie einen Container mit ihrem eigenen Image mittels ``$ docker run -d -p 8085:8080 verteilte-anwendungen-wildfly`` und stellen Sie sicher, dass die korrekte Implementierung unter [http://localhost:8085/verteilte-anwendung/rest/hello](http://localhost:8080/verteilte-anwendung/rest/hello) Sie mit Ihrem eigenen Namen begrüßt.

3.  **(3P)** Erstellen Sie zunaechst ein Docker Image fuer NGINX auf Basis des [offiziellen NGINX Images auf Docker Hub](https://hub.docker.com/_/nginx). Begruenden Sie kurz, fuer welche Variante (z.B. `alpine`, `slim`, Standard) Sie sich entschieden haben und warum. Starten Sie den NGINX Container so, dass ein Aufruf ueber Port `8080` moeglich ist und pruefen Sie, dass ein einfacher Test (`Hello World`) erreichbar ist. Nutzen Sie danach NGINX als Reverse Proxy vor der App aus Aufgabe 1:
    - Das Backend darf dann nicht mehr ueber Port `8081` vom Host erreichbar sein (kein Port Mapping am Backend Container).
    - Alle Requests unter `/api/` muessen vom NGINX Container an das Backend weitergeleitet werden.
    - Hinweis: Pruefen Sie die `default.conf` im Ordner `nginx` und korrigieren Sie insbesondere `proxy_pass http://localhost:8081/;`. Konfigurieren Sie Docker Netzwerk und interne DNS-Namensaufloesung so, dass NGINX das Backend ueber den Containernamen erreicht. Dokumentieren Sie kurz, warum `localhost` im Proxy-Setup hier nicht funktioniert.
    - Beispieltest: `http://localhost:8081/protected` darf nicht mehr funktionieren, aber `http://localhost:8080/api/protected` muss funktionieren.
4.  **(2P)** Arbeiten Sie in dieser Aufgabe mit MySQL und lesen Sie dazu die Dokumentation des [offiziellen MySQL Images auf Docker Hub](https://hub.docker.com/_/mysql). Wir haben Ihnen eine Datei `01_students.sql` bereitgestellt. Diese enthaelt SQL Befehle, um die Datenbankstruktur und Testdaten anzulegen. Starten Sie einen MySQL Container direkt aus dem offiziellen Image (ohne eigenes Docker Image, da hier keine Aenderungen am Image vorgenommen werden sollen). Stellen Sie sicher, dass die Datenbank ueber `localhost:3306` erreichbar ist, und nutzen Sie dazu einen bereits installierten MySQL Client (z.B. MySQL Workbench, IntelliJ Database Tool oder ein anderes SQL Client Tool). Lesen Sie in der offiziellen Doku nach, wie beim Start die `.sql` Datei automatisch ausgefuehrt wird (Hinweis: Docker Volumes und `/docker-entrypoint-initdb.d`). **Am Ende muessen Sie uns die Datenbank in Ihrem SQL Tool zeigen** , sodass die Studentendaten aus der SQL Datei sichtbar sind.
    - Das Backend enthaelt bereits `StudentResource` mit `GET /students`, das alle Datensaetze aus der Tabelle liest. Konfigurieren Sie die Datenbankverbindung in `application.properties` (bzw. ueber Umgebungsvariablen) so, dass Port, Datenbankname, Benutzername und Passwort **exakt** zu den Werten passen, die Sie beim Erstellen des MySQL Containers angegeben haben.
    - Starten Sie Backend und MySQL im **gleichen Docker Netzwerk** wie in Aufgabe 2 (interne Namensaufloesung zwischen Containern, kein `localhost` als DB-Host im Container). Verwenden Sie als DB-Host den **Containernamen** des MySQL Containers (oder den Service-Namen in Compose).
    - Erklaeren Sie kurz, **welche Optionen** Sie in Ihrem `docker run` Befehl fuer MySQL genutzt haben und **wofuer** jede dient (z.B. Umgebungsvariablen, Volumes, Port-Mapping, Netzwerk).
    - **Abnahme:** `http://localhost:8080/api/students` muss die vollstaendige Liste der Studenten aus der Datenbank als JSON zurueckgeben (Aufruf ueber den Reverse Proxy wie in Aufgabe 2, d.h. Pfad `/api/` vor dem Backend-Endpunkt).
5.  **(2P)** Bis hier haben Sie einen Stack mit **drei** Containern (Backend, NGINX, MySQL) aufgebaut: interne Kommunikation ueber **Docker-Netzwerke**, dazu jeweils eigene `docker run` Befehle mit verschiedenen Flags (Umgebungsvariablen, Volumes, Ports, Netzwerk, ...). **Ueberfuehren Sie denselben Stack in eine `docker-compose.yml`**, sodass Sie mit einem Befehl (`docker compose up`) dasselbe System starten wie vorher mit den drei Einzelbefehlen.
    - Konfigurieren Sie die **Services** so, dass Sie **dieselben Ergebnisse** wie in den Aufgaben 1 bis 3 erhalten. Die **Abnahme** lautet: `http://localhost:8080/api/students` listet alle Studenten aus der Datenbank (JSON). NGINX bleibt der **einzige** Einstieg von aussen; das Backend darf **keinen** direkt nach aussen gemappten Port haben.
    - Erklaeren Sie kurz den **Vorteil** von Docker Compose gegenueber drei separaten `docker run` Befehlen.
    - Erklaeren Sie **jede Zeile** (bzw. jeden Block) Ihrer `docker-compose.yml` und ordnen Sie sie dem zugehoerigen Teil eines `docker run` Befehls zu (Image, Build, `environment`, `volumes`, `ports`, `networks`, `depends_on`, `healthcheck`, ...). **Jede Zeile, die Sie nicht zuordnen und nicht erklaeren, fuehrt zu keiner vollen Abnahme.**


## Maven Get Started

`pom.xml` contains the Project Object Model (POM) for this project. The POM is the basic unit of work in Maven. This is important to remember because the POM contains every important piece of information about your project and is essentially one-stop-shopping for finding anything related to your project. Understanding the POM is important and new users are encouraged to refer to the [Maven Getting Started Guide](https://maven.apache.org/guides/getting-started/).

