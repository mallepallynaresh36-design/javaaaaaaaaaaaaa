def call(String imagename,String version){
  sh "docker build -t  "${imagename}"."${version}" ."
}
