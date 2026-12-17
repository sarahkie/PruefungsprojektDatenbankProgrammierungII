Beschreibung der wichtigsten verwendeten Annotationen / Elemente in diesem Projekt: 
#######

@Entity:
ennzeichnet eine Java-Klasse (z. B. Movie, Actor oder Watchlist) als persistentes Domänenobjekt, das von JPA verwaltet wird. Jede Instanz entspricht einem Datensatz in der zugehörigen Tabelle.

@Table:
Legt den genauen Tabellennamen in der Datenbank fest, falls dieser vom Klassennamen abweichen soll, etwa movies statt Movie.

@Id:
Markiert das Feld, das den Primärschlüssel einer Entität bildet und jeden Datensatz eindeutig identifiziert. In der Regel sitzt es auf einem id-Attribut der Klasse.

@GeneratedValue:
Definiert, wie der Primärschlüssel automatisch erzeugt wird (z. B. über Auto-Increment oder eine Sequenz). Dadurch muss man die IDs beim Anlegen neuer Filme oder Watchlists nicht manuell vergeben.

@Column:
Konfiguriert die Spalteneigenschaften eines Feldes in der Datenbank, etwa Spaltenname, Länge, Pflichtfeld (nullable = false) oder Eindeutigkeit (unique = true). Das hilft z. B. bei Filmtiteln, Laufzeiten oder Watchlist-Namen.

@OneToMany:
Beschreibt eine Eins-zu-viele-Beziehung, bei der ein Eintrag auf der einen Seite zu vielen Einträgen auf der anderen Seite gehört. Im Projekt passt das etwa für eine Watchlist, die mehrere Einträge bzw. Filme enthält.

@ManyToOne:
Bildet die Gegenrichtung einer Viele-zu-eins-Beziehung ab, bei der viele Datensätze auf denselben übergeordneten Datensatz verweisen. So können mehrere Watchlist-Einträge oder Bewertungen demselben Movie zugeordnet sein.

@OneToOne:
Stellt eine Eins-zu-eins-Verknüpfung zwischen zwei Entitäten her, bei der jeder Datensatz genau einem Gegenstück zugeordnet ist. Denkbar wäre das z. B. für eine separate Detail- oder Metadaten-Entität zu einem Movie.

@ManyToMany
Modelliert eine Viele-zu-viele-Beziehung über eine Zwischentabelle, wenn beide Seiten mehrfach verknüpft sein können. Das passt klassisch zwischen Movie und Actor, da ein Film viele Schauspieler hat und ein Schauspieler in vielen Filmen mitspielt.


#######
Relevante XML-Tags (z. B. <entity>, <attributes>, <id>, <many-to-one>, …)
Pro Annotation 1–2 Sätze, wofür sie in diesem Projekt verwendet wird.