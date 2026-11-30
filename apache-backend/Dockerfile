FROM httpd:2.4
COPY web/ /usr/local/apache2/htdocs/
RUN sed -i -e 's/^#\(LoadModule proxy_module modules\/mod_proxy.so\)/\1/' -e 's/^#\(LoadModule proxy_http_module modules\/mod_proxy_http.so\)/\1/' /usr/local/apache2/conf/httpd.conf && echo 'Include conf/extra/proxy.conf' >> /usr/local/apache2/conf/httpd.conf
COPY apache-backend/proxy.conf /usr/local/apache2/conf/extra/proxy.conf
