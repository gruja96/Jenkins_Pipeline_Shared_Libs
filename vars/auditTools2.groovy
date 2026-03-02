def call(String message) {
  echo "${message}"
  sh '''
    git version
    java -version
    mvn -version
  '''
}
