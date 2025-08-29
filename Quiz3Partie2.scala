
/*Question 1 (Charger les donhnées dans un Rdd)*/

val fichier = sc.textFile("C:\\Users\\jason\\Downloads\\publications.txt")
val composante = fichier.map(ligne => ligne.split(",")) 
val TitreEditeur = composante.map(ligne => ligne(ligne.length - 2))
val composante2= TitreEditeur.map(ligne => ligne.split("\\."))


/* Question 2 (Extraire éditeur)

val Editeur= composante2.map(ligne=>ligne(1))

Editeur.foreach(println)
*/


/*Question 3 (Nombre de publications par éditeur)

val composante = fichier.map(ligne => ligne.split(",")) 
val TitreEditeur = composante.map(ligne => ligne(ligne.length - 2))
val composante2= TitreEditeur.map(ligne => ligne.split("\\."))
val cleValeur=composante2.map(chaine => (chaine(1),1))
val resultat=cleValeur.reduceByKey((val1,val2)=> val1+val2)

resultat.foreach(println)
*/


/*Question 4 (Auteur plus grand nombre de publications)

val composante = fichier.map(ligne => ligne.split(",")) 
val auteursArray = composante.map(ligne => ligne.dropRight(2))    
val cleValeur1 = auteursArray.flatMap(authors => authors.map(author => (author.trim, 1)))   
val resultat1 = cleValeur1.reduceByKey((val1, val2) => val1 + val2)
val resultat2=resultat1.sortBy(x=> x._2,false)
val resultatf=resultat2.take(1) 

resultatf.foreach(println)
*/



/*Question 5 (Année avec le plus grand nombre de publications)

val composante = fichier.map(ligne => ligne.split(",")) 
val cleValeurAns=composante.map(ligne=>(ligne(ligne.length-1),1))
val resultatAns=cleValeurAns.reduceByKey((val1,val2)=> val1+val2)
val resultatAns2=resultatAns.sortBy(x=> x._2,false)  
val resultatAnsF=resultatAns2.take(1)

resultatAnsF.foreach(println)
*/



/*Question 6 (Afficher publications avec "spark")

val fichier_spark = fichier.filter(ligne => ligne.toLowerCase.contains("spark")) 
val composante_spark=fichier_spark.map(ligne => ligne.split(","))
val TitreEditeurSpark = composante_spark.map(ligne => ligne(ligne.length - 2))
val composante2_Spark= TitreEditeurSpark.map(ligne => ligne.split("\\."))
val Titre_spark=composante2_Spark.map(ligne=>ligne(0))

Titre_spark.foreach(println)
*/






