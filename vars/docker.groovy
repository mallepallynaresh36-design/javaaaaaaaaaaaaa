def call(String imagname){
  sh 'docker build -t  "${imagename}" .
}
