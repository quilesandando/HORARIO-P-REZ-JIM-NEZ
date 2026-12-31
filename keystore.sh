keytool -genkeypair -v -keystore release.jks -keyalg RSA -keysize 2048 \
  -validity 10000 -alias controlhorario \
  -storepass TU_PASSWORD -keypass TU_PASSWORD \
  -dname "CN=Francisco Quiles Otero, OU=Dev, O=Quiles, L=Granada, C=ES"