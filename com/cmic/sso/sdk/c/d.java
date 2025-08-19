package com.cmic.sso.sdk.c;

import android.net.Network;
import android.net.SSLCertificateSocketFactory;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;

/* loaded from: classes3.dex */
public class d extends a {
    public static final String[] b = {"TLSv1.2"};
    public final HttpsURLConnection d;
    public final Network e;
    public final com.cmic.sso.sdk.a f;
    public final String c = "d";
    public HostnameVerifier a = HttpsURLConnection.getDefaultHostnameVerifier();

    /* renamed from: com_cmic_sso_sdk_c_d_-1165339095_java_net_InetAddress_getHostAddress, reason: not valid java name */
    public static String m677xe4aa530b(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-1165339095);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String hostAddress = inetAddress.getHostAddress();
        heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, hostAddress, extraInfo, true);
        return hostAddress;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i) {
        return null;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i, InetAddress inetAddress, int i2) {
        return null;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i) {
        return null;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i, InetAddress inetAddress2, int i2) {
        return null;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getDefaultCipherSuites() {
        return new String[0];
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getSupportedCipherSuites() {
        return new String[0];
    }

    public d(HttpsURLConnection httpsURLConnection, Network network, com.cmic.sso.sdk.a aVar) {
        this.d = httpsURLConnection;
        this.e = network;
        this.f = aVar;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public Socket createSocket(Socket socket, String str, int i, boolean z) throws IOException {
        String requestProperty = this.d.getRequestProperty("Host");
        if (requestProperty != null) {
            str = requestProperty;
        }
        String str2 = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("customized createSocket. host: ");
        sb.append(str);
        com.cmic.sso.sdk.e.c.b(str2, StringBuilderCache.release(sb));
        String str3 = this.c;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("plainSocket localAddress: ");
        sb2.append(m677xe4aa530b(socket.getLocalAddress()));
        com.cmic.sso.sdk.e.c.b(str3, StringBuilderCache.release(sb2));
        if (z) {
            com.cmic.sso.sdk.e.c.b(this.c, "plainSocket close");
            socket.close();
        }
        SSLCertificateSocketFactory sSLCertificateSocketFactory = (SSLCertificateSocketFactory) SSLCertificateSocketFactory.getDefault(0);
        SSLSocket sSLSocket = (SSLSocket) sSLCertificateSocketFactory.createSocket();
        Network network = this.e;
        if (network != null) {
            network.bindSocket(sSLSocket);
        }
        sSLSocket.connect(socket.getRemoteSocketAddress());
        this.f.a("socketip", m677xe4aa530b(sSLSocket.getLocalAddress()));
        sSLSocket.setEnabledProtocols(sSLSocket.getSupportedProtocols());
        com.cmic.sso.sdk.e.c.b(this.c, "Setting SNI hostname");
        sSLCertificateSocketFactory.setHostname(sSLSocket, str);
        SSLSession session = sSLSocket.getSession();
        if (this.a.verify(str, session)) {
            String str4 = this.c;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Established ");
            sb3.append(session.getProtocol());
            sb3.append(" connection with ");
            sb3.append(session.getPeerHost());
            sb3.append(" using ");
            sb3.append(session.getCipherSuite());
            com.cmic.sso.sdk.e.c.b(str4, StringBuilderCache.release(sb3));
            return sSLSocket;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("Cannot verify hostname: ");
        sb4.append(str);
        throw new SSLPeerUnverifiedException(StringBuilderCache.release(sb4));
    }
}
