package org.nanohttpd.protocols.http;

import X.C14SO;
import X.C21419418lJ;
import X.InterfaceC21419518lK;
import X.InterfaceC21749819xV;
import X.InterfaceC21757519yk;
import X.InterfaceC2176731A0u;
import X.InterfaceC969460bE5;
import X.RunnableC21756919ye;
import X.RunnableC21757019yf;
import com.GlobalProxyLancet;
import com.byted.cast.proxy.CastProxyMonitor;
import com.byted.cast.proxy.IServerListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.URL;
import java.net.URLDecoder;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.StringTokenizer;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Pattern;
import javax.net.ssl.KeyManager;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLServerSocket;
import javax.net.ssl.SSLServerSocketFactory;
import javax.net.ssl.TrustManagerFactory;
import org.json.JSONException;
import org.nanohttpd.protocols.http.response.Response;
import org.nanohttpd.protocols.http.response.Status;

/* loaded from: classes41.dex */
public abstract class NanoHTTPD {
    public static Map<String, String> MIME_TYPES;
    public InterfaceC21419518lK asyncRunner;
    public volatile RunnableC21756919ye currentHandler;
    public final String hostname;
    public InterfaceC21757519yk<InterfaceC2176731A0u, Response> httpHandler;
    public List<InterfaceC21757519yk<InterfaceC2176731A0u, Response>> interceptors;
    public final int myPort;
    public volatile ServerSocket myServerSocket;
    public Thread myThread;
    public IServerListener serverListener;
    public C14SO<ServerSocket, IOException> serverSocketFactory;
    public InterfaceC969460bE5<InterfaceC21749819xV> tempFileManagerFactory;
    public static final Pattern CONTENT_DISPOSITION_PATTERN = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("([ |\t]*Content-Disposition[ |\t]*:)(.*)", 2);
    public static final Pattern CONTENT_TYPE_PATTERN = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("([ |\t]*content-type[ |\t]*:)(.*)", 2);
    public static final Pattern CONTENT_DISPOSITION_ATTRIBUTE_PATTERN = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("[ |\t]*([a-zA-Z]*)[ |\t]*=[ |\t]*['|\"]([^\"^']*)['|\"]");
    public static final Logger LOG = Logger.getLogger(NanoHTTPD.class.getName());

    public static final class ResponseException extends Exception {
        public static final long serialVersionUID = 6569838532917408380L;
        public final Status status;

        public Status getStatus() {
            return this.status;
        }

        public ResponseException(Status status, String str) {
            super(str);
            this.status = status;
        }

        public ResponseException(Status status, String str, Exception exc) {
            super(str, exc);
            this.status = status;
        }
    }

    public String getHostname() {
        return this.hostname;
    }

    public ServerSocket getMyServerSocket() {
        return this.myServerSocket;
    }

    public IServerListener getServerListener() {
        return this.serverListener;
    }

    public C14SO<ServerSocket, IOException> getServerSocketFactory() {
        return this.serverSocketFactory;
    }

    public InterfaceC969460bE5<InterfaceC21749819xV> getTempFileManagerFactory() {
        return this.tempFileManagerFactory;
    }

    public void start() throws IOException {
        start(5000);
    }

    public synchronized void closeAllConnections() {
        stop();
    }

    public final int getListeningPort() {
        if (this.myServerSocket == null) {
            return -1;
        }
        return this.myServerSocket.getLocalPort();
    }

    public final boolean wasStarted() {
        if (this.myServerSocket != null && this.myThread != null) {
            return true;
        }
        return false;
    }

    public final boolean isAlive() {
        if (wasStarted() && !this.myServerSocket.isClosed() && ThreadMethodProxy.isAlive(this.myThread)) {
            return true;
        }
        return false;
    }

    public static Map<String, String> mimeTypes() throws IOException {
        if (MIME_TYPES == null) {
            HashMap map = new HashMap();
            MIME_TYPES = map;
            loadMimeTypes(map, "META-INF/nanohttpd/default-mimetypes.properties");
            loadMimeTypes(MIME_TYPES, "META-INF/nanohttpd/mimetypes.properties");
            if (MIME_TYPES.isEmpty()) {
                LOG.log(Level.WARNING, "no mime types found in the classpath! please provide mimetypes.properties");
            }
        }
        return MIME_TYPES;
    }

    public boolean stop() {
        try {
            safeClose(this.myServerSocket);
            C21419418lJ c21419418lJ = (C21419418lJ) this.asyncRunner;
            c21419418lJ.getClass();
            Iterator it = new ArrayList(c21419418lJ.LIZIZ).iterator();
            while (it.hasNext()) {
                RunnableC21756919ye runnableC21756919ye = (RunnableC21756919ye) it.next();
                safeClose(runnableC21756919ye.b);
                safeClose(runnableC21756919ye.c);
            }
            Thread thread = this.myThread;
            if (thread != null) {
                ThreadMethodProxy.join(thread);
                return true;
            }
            return true;
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Could not stop all connections", (Throwable) e);
            return false;
        }
    }

    public void setAsyncRunner(InterfaceC21419518lK interfaceC21419518lK) {
        this.asyncRunner = interfaceC21419518lK;
    }

    public void setHTTPHandler(InterfaceC21757519yk<InterfaceC2176731A0u, Response> interfaceC21757519yk) {
        this.httpHandler = interfaceC21757519yk;
    }

    public void setServerListener(IServerListener iServerListener) {
        this.serverListener = iServerListener;
    }

    public void setServerSocketFactory(C14SO<ServerSocket, IOException> c14so) {
        this.serverSocketFactory = c14so;
    }

    public void setTempFileManagerFactory(InterfaceC969460bE5<InterfaceC21749819xV> interfaceC969460bE5) {
        this.tempFileManagerFactory = interfaceC969460bE5;
    }

    public NanoHTTPD(int i) {
        this(null, i);
    }

    public void addHTTPInterceptor(InterfaceC21757519yk<InterfaceC2176731A0u, Response> interfaceC21757519yk) {
        this.interceptors.add(interfaceC21757519yk);
    }

    public RunnableC21757019yf createServerRunnable(int i) {
        return new RunnableC21757019yf(this, i);
    }

    public static Map<String, List<String>> decodeParameters(Map<String, String> map) {
        return decodeParameters(map.get("NanoHttpd.QUERY_STRING"));
    }

    public Response serve(InterfaceC2176731A0u interfaceC2176731A0u) {
        return Response.LJIIJ(Status.NOT_FOUND, "text/plain", "Not Found");
    }

    public void start(int i) throws IOException {
        start(i, true);
    }

    public static String decodePercent(String str) {
        try {
            return URLDecoder.decode(str, "UTF8");
        } catch (UnsupportedEncodingException e) {
            LOG.log(Level.WARNING, "Encoding not supported, ignored", (Throwable) e);
            return null;
        }
    }

    public Response handle(InterfaceC2176731A0u interfaceC2176731A0u) {
        Iterator<InterfaceC21757519yk<InterfaceC2176731A0u, Response>> it = this.interceptors.iterator();
        while (it.hasNext()) {
            Response responseLIZ = it.next().LIZ(interfaceC2176731A0u);
            if (responseLIZ != null) {
                return responseLIZ;
            }
        }
        return this.httpHandler.LIZ(interfaceC2176731A0u);
    }

    public static String getMimeTypeForFile(String str) {
        String str2;
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf < 0 || (str2 = mimeTypes().get(str.substring(iLastIndexOf + 1).toLowerCase())) == null) {
            return "application/octet-stream";
        }
        return str2;
    }

    public static final void safeClose(Object obj) throws IOException {
        if (obj != null) {
            try {
                if (obj instanceof Closeable) {
                    ((Closeable) obj).close();
                } else if (obj instanceof Socket) {
                    ((Socket) obj).close();
                } else {
                    if (obj instanceof ServerSocket) {
                        ((ServerSocket) obj).close();
                        return;
                    }
                    throw new IllegalArgumentException("Unknown object to close");
                }
            } catch (IOException e) {
                LOG.log(Level.SEVERE, "Could not close", (Throwable) e);
            }
        }
    }

    public static Map<String, List<String>> decodeParameters(String str) {
        String strDecodePercent;
        String strDecodePercent2;
        HashMap map = new HashMap();
        if (str != null) {
            StringTokenizer stringTokenizer = new StringTokenizer(str, "&");
            while (stringTokenizer.hasMoreTokens()) {
                String strNextToken = stringTokenizer.nextToken();
                int iIndexOf = strNextToken.indexOf(61);
                if (iIndexOf >= 0) {
                    strDecodePercent = decodePercent(strNextToken.substring(0, iIndexOf));
                } else {
                    strDecodePercent = decodePercent(strNextToken);
                }
                String strTrim = strDecodePercent.trim();
                if (!map.containsKey(strTrim)) {
                    map.put(strTrim, new ArrayList());
                }
                if (iIndexOf >= 0 && (strDecodePercent2 = decodePercent(strNextToken.substring(iIndexOf + 1))) != null) {
                    ((List) map.get(strTrim)).add(strDecodePercent2);
                }
            }
        }
        return map;
    }

    public void makeSecure(final SSLServerSocketFactory sSLServerSocketFactory, final String[] strArr) {
        this.serverSocketFactory = new C14SO<ServerSocket, IOException>(sSLServerSocketFactory, strArr) { // from class: X.19yh
            public final SSLServerSocketFactory LIZ;
            public final String[] LIZIZ;

            @Override // X.C14SO
            public final ServerSocket create() {
                SSLServerSocket sSLServerSocket = (SSLServerSocket) this.LIZ.createServerSocket();
                String[] strArr2 = this.LIZIZ;
                if (strArr2 != null) {
                    sSLServerSocket.setEnabledProtocols(strArr2);
                } else {
                    sSLServerSocket.setEnabledProtocols(sSLServerSocket.getSupportedProtocols());
                }
                sSLServerSocket.setUseClientMode(false);
                sSLServerSocket.setWantClientAuth(false);
                sSLServerSocket.setNeedClientAuth(false);
                return sSLServerSocket;
            }

            {
                this.LIZ = sSLServerSocketFactory;
                this.LIZIZ = strArr;
            }
        };
    }

    public void notifyError(int i, String str) throws JSONException {
        CastProxyMonitor.getInstance().notifyError(i, str);
    }

    public RunnableC21756919ye createClientHandler(Socket socket, InputStream inputStream) {
        this.currentHandler = new RunnableC21756919ye(this, inputStream, socket);
        return this.currentHandler;
    }

    public static SSLServerSocketFactory makeSSLSocketFactory(KeyStore keyStore, KeyManagerFactory keyManagerFactory) throws IOException {
        try {
            return makeSSLSocketFactory(keyStore, keyManagerFactory.getKeyManagers());
        } catch (Exception e) {
            throw new IOException(e.getMessage());
        }
    }

    public NanoHTTPD(String str, int i) {
        this.serverSocketFactory = new C14SO<ServerSocket, IOException>() { // from class: X.19yi
            @Override // X.C14SO
            public final ServerSocket create() {
                return new ServerSocket();
            }
        };
        this.interceptors = new ArrayList(4);
        this.hostname = str;
        this.myPort = i;
        setTempFileManagerFactory(new InterfaceC969460bE5<InterfaceC21749819xV>() { // from class: X.19yj
        });
        setAsyncRunner(new C21419418lJ());
        this.httpHandler = new InterfaceC21757519yk<InterfaceC2176731A0u, Response>() { // from class: X.19yg
            @Override // X.InterfaceC21757519yk
            public final Response LIZ(Object obj) {
                return this.LIZ.serve((InterfaceC2176731A0u) obj);
            }
        };
    }

    public static SSLServerSocketFactory makeSSLSocketFactory(KeyStore keyStore, KeyManager[] keyManagerArr) throws NoSuchAlgorithmException, IOException, KeyStoreException, KeyManagementException {
        try {
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            trustManagerFactory.init(keyStore);
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            sSLContext.init(keyManagerArr, trustManagerFactory.getTrustManagers(), null);
            return sSLContext.getServerSocketFactory();
        } catch (Exception e) {
            throw new IOException(e.getMessage());
        }
    }

    public void start(int i, boolean z) throws IOException {
        this.myServerSocket = getServerSocketFactory().create();
        this.myServerSocket.setReuseAddress(true);
        RunnableC21757019yf runnableC21757019yfCreateServerRunnable = createServerRunnable(i);
        TransmitThread transmitThread = new TransmitThread(runnableC21757019yfCreateServerRunnable);
        this.myThread = transmitThread;
        transmitThread.setDaemon(z);
        ThreadMethodProxy.setName(this.myThread, "NanoHttpd Main Listener");
        ThreadMethodProxy.start(this.myThread);
        while (!runnableC21757019yfCreateServerRunnable.d && runnableC21757019yfCreateServerRunnable.c == null) {
            try {
                Thread.sleep(10L);
            } catch (Throwable unused) {
            }
        }
        IOException iOException = runnableC21757019yfCreateServerRunnable.c;
        if (iOException == null) {
        } else {
            throw iOException;
        }
    }

    public static void loadMimeTypes(Map<String, String> map, String str) throws IOException {
        try {
            Enumeration<URL> resources = NanoHTTPD.class.getClassLoader().getResources(str);
            while (resources.hasMoreElements()) {
                URL urlNextElement = resources.nextElement();
                Properties properties = new Properties();
                InputStream inputStreamOpenStream = null;
                try {
                    try {
                        inputStreamOpenStream = urlNextElement.openStream();
                        properties.load(inputStreamOpenStream);
                    } catch (Throwable th) {
                        safeClose(inputStreamOpenStream);
                        throw th;
                    }
                } catch (IOException e) {
                    Logger logger = LOG;
                    Level level = Level.SEVERE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("could not load mimetypes from ");
                    sb.append(urlNextElement);
                    logger.log(level, StringBuilderCache.release(sb), (Throwable) e);
                }
                safeClose(inputStreamOpenStream);
                map.putAll(properties);
            }
        } catch (IOException unused) {
            Logger logger2 = LOG;
            Level level2 = Level.INFO;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("no mime types available at ");
            sb2.append(str);
            logger2.log(level2, StringBuilderCache.release(sb2));
        }
    }

    public static SSLServerSocketFactory makeSSLSocketFactory(String str, char[] cArr) throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, KeyStoreException, CertificateException {
        try {
            KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
            InputStream resourceAsStream = NanoHTTPD.class.getResourceAsStream(str);
            if (resourceAsStream != null) {
                keyStore.load(resourceAsStream, cArr);
                KeyManagerFactory keyManagerFactory = KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm());
                keyManagerFactory.init(keyStore, cArr);
                return makeSSLSocketFactory(keyStore, keyManagerFactory);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unable to load keystore from classpath: ");
            sb.append(str);
            throw new IOException(StringBuilderCache.release(sb));
        } catch (Exception e) {
            throw new IOException(e.getMessage());
        }
    }
}
