def call(String imagname){
  sh 'docker build "${imagename}" .
}
