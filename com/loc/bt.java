package com.loc;

import android.content.Context;
import android.net.SSLSessionCache;
import android.os.Build;
import com.GlobalProxyLancet;
import com.loc.n;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSessionContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* loaded from: classes41.dex */
public final class bt extends SSLSocketFactory {
    public SSLSocketFactory a;
    public Context b;
    public SSLContext c;

    public bt(Context context, SSLContext sSLContext) {
        if (context != null) {
            try {
                this.b = context.getApplicationContext();
            } catch (Throwable th) {
                try {
                    aw.b(th, "myssl", "<init>");
                    try {
                        if (this.c == null) {
                            this.c = SSLContext.getDefault();
                        }
                    } catch (Throwable th2) {
                        aw.b(th2, "myssl", "<init2>");
                    }
                    try {
                        if (this.a == null) {
                            this.a = (SSLSocketFactory) SSLSocketFactory.getDefault();
                            return;
                        }
                        return;
                    } catch (Throwable th3) {
                        aw.b(th3, "myssl", "<init3>");
                        return;
                    }
                } catch (Throwable th4) {
                    try {
                        if (this.c == null) {
                            this.c = SSLContext.getDefault();
                        }
                    } catch (Throwable th5) {
                        aw.b(th5, "myssl", "<init2>");
                    }
                    try {
                        if (this.a != null) {
                            throw th4;
                        }
                        this.a = (SSLSocketFactory) SSLSocketFactory.getDefault();
                        throw th4;
                    } catch (Throwable th6) {
                        aw.b(th6, "myssl", "<init3>");
                        throw th4;
                    }
                }
            }
        }
        this.c = sSLContext;
        if (sSLContext != null) {
            this.a = sSLContext.getSocketFactory();
        }
        try {
            if (this.c == null) {
                this.c = SSLContext.getDefault();
            }
        } catch (Throwable th7) {
            aw.b(th7, "myssl", "<init2>");
        }
        try {
            if (this.a == null) {
                this.a = (SSLSocketFactory) SSLSocketFactory.getDefault();
            }
        } catch (Throwable th8) {
            aw.b(th8, "myssl", "<init3>");
        }
    }

    public static Socket a(Socket socket) {
        try {
            if (n.f.b && (socket instanceof SSLSocket)) {
                ((SSLSocket) socket).setEnabledProtocols(new String[]{"TLSv1.2"});
                return socket;
            }
        } catch (Throwable th) {
            aw.b(th, "myssl", "stlv2");
        }
        return socket;
    }

    private void a(SSLSessionCache sSLSessionCache) {
        SSLContext sSLContext = this.c;
        if (sSLContext == null) {
            return;
        }
        try {
            SSLSessionContext clientSessionContext = sSLContext.getClientSessionContext();
            Field declaredField = sSLSessionCache.getClass().getDeclaredField(y.c("UbVNlc3Npb25DYWNoZQ"));
            declaredField.setAccessible(true);
            Object obj = declaredField.get(sSLSessionCache);
            Method[] methods = clientSessionContext.getClass().getMethods();
            String strC = y.c("Yc2V0UGVyc2lzdGVudENhY2hl");
            for (Method method : methods) {
                if (method.getName().equals(strC)) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, clientSessionContext, new Object[]{obj});
                    return;
                }
            }
        } catch (Throwable th) {
            aw.b(th, "myssl", "isc2");
        }
    }

    public static void b(Socket socket) {
        int i = Build.VERSION.SDK_INT;
        if (n.f.c && n.f.e && (socket instanceof SSLSocket)) {
            int i2 = n.f.f;
            int i3 = n.f.d;
            if (i2 > i3) {
                i2 = i3;
            }
            if (i2 <= 17 || i <= i2) {
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(socket.getClass().getMethod(y.c("Cc2V0VXNlU2Vzc2lvblRpY2tldHM"), Boolean.TYPE), socket, new Object[]{Boolean.TRUE});
                } catch (Throwable th) {
                    aw.b(th, "myssl", "sust");
                }
            }
        }
    }

    public final void a() {
        int i = Build.VERSION.SDK_INT;
        if (!n.f.c || this.b == null || this.c == null) {
            return;
        }
        int i2 = n.f.d;
        if (i2 <= 17 || i <= i2) {
            SSLSessionCache sSLSessionCache = new SSLSessionCache(this.b);
            if (i >= 28) {
                a(sSLSessionCache);
                return;
            }
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(sSLSessionCache.getClass().getMethod(y.c("MaW5zdGFsbA"), SSLSessionCache.class, SSLContext.class), sSLSessionCache, new Object[]{sSLSessionCache, this.c});
            } catch (Throwable th) {
                aw.b(th, "myssl", "isc1");
                a(sSLSessionCache);
            }
        }
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket() {
        boolean z;
        try {
            SSLSocketFactory sSLSocketFactory = this.a;
            if (sSLSocketFactory == null) {
                return null;
            }
            Socket socketCreateSocket = sSLSocketFactory.createSocket();
            a(socketCreateSocket);
            b(socketCreateSocket);
            return socketCreateSocket;
        } finally {
            if (z) {
            }
        }
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(String str, int i) {
        try {
            SSLSocketFactory sSLSocketFactory = this.a;
            if (sSLSocketFactory == null) {
                return null;
            }
            Socket socketCreateSocket = sSLSocketFactory.createSocket(str, i);
            a(socketCreateSocket);
            b(socketCreateSocket);
            return socketCreateSocket;
        } catch (Throwable th) {
            aw.b(th, "myssl", "cs3");
            if ((th instanceof UnknownHostException) || (th instanceof IOException)) {
                throw th;
            }
            return null;
        }
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(String str, int i, InetAddress inetAddress, int i2) {
        try {
            SSLSocketFactory sSLSocketFactory = this.a;
            if (sSLSocketFactory == null) {
                return null;
            }
            Socket socketCreateSocket = sSLSocketFactory.createSocket(str, i, inetAddress, i2);
            a(socketCreateSocket);
            b(socketCreateSocket);
            return socketCreateSocket;
        } catch (Throwable th) {
            aw.b(th, "myssl", "cs4");
            if ((th instanceof UnknownHostException) || (th instanceof IOException)) {
                throw th;
            }
            return null;
        }
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(InetAddress inetAddress, int i) {
        boolean z;
        try {
            SSLSocketFactory sSLSocketFactory = this.a;
            if (sSLSocketFactory == null) {
                return null;
            }
            Socket socketCreateSocket = sSLSocketFactory.createSocket(inetAddress, i);
            a(socketCreateSocket);
            b(socketCreateSocket);
            return socketCreateSocket;
        } finally {
            if (z) {
            }
        }
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(InetAddress inetAddress, int i, InetAddress inetAddress2, int i2) {
        boolean z;
        try {
            SSLSocketFactory sSLSocketFactory = this.a;
            if (sSLSocketFactory == null) {
                return null;
            }
            Socket socketCreateSocket = sSLSocketFactory.createSocket(inetAddress, i, inetAddress2, i2);
            a(socketCreateSocket);
            b(socketCreateSocket);
            return socketCreateSocket;
        } finally {
            if (z) {
            }
        }
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final Socket createSocket(Socket socket, String str, int i, boolean z) {
        boolean z2;
        try {
            SSLSocketFactory sSLSocketFactory = this.a;
            if (sSLSocketFactory == null) {
                return null;
            }
            Socket socketCreateSocket = sSLSocketFactory.createSocket(socket, str, i, z);
            a(socketCreateSocket);
            b(socketCreateSocket);
            return socketCreateSocket;
        } finally {
            if (z2) {
            }
        }
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final String[] getDefaultCipherSuites() {
        try {
            SSLSocketFactory sSLSocketFactory = this.a;
            if (sSLSocketFactory != null) {
                return sSLSocketFactory.getDefaultCipherSuites();
            }
        } catch (Throwable th) {
            aw.b(th, "myssl", "gdcs");
        }
        return new String[0];
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final String[] getSupportedCipherSuites() {
        try {
            SSLSocketFactory sSLSocketFactory = this.a;
            if (sSLSocketFactory != null) {
                return sSLSocketFactory.getSupportedCipherSuites();
            }
        } catch (Throwable th) {
            aw.b(th, "myssl", "gscs");
        }
        return new String[0];
    }
}
