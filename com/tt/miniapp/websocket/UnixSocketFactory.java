package com.tt.miniapp.websocket;

import android.net.LocalSocket;
import android.net.LocalSocketAddress;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketAddress;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.net.SocketFactory;
import okhttp3.Dns;
import okhttp3.HttpUrl;

/* loaded from: classes21.dex */
public class UnixSocketFactory extends SocketFactory implements Dns {
    public final Map<String, String> pathToHostname = new LinkedHashMap();
    public final Map<String, String> hostnameToPath = new LinkedHashMap();
    public int nextId = 1;

    /* loaded from: classes35.dex */
    public class UnixSocket extends Socket {
        public LocalSocket client;

        @Override // java.net.Socket
        public boolean isConnected() {
            LocalSocket localSocket = this.client;
            if (localSocket == null) {
                return false;
            }
            return localSocket.isConnected();
        }

        @Override // java.net.Socket
        public InputStream getInputStream() throws IOException {
            LocalSocket localSocket = this.client;
            if (localSocket != null) {
                return localSocket.getInputStream();
            }
            throw new IOException("socket's input stream == null");
        }

        @Override // java.net.Socket
        public OutputStream getOutputStream() throws IOException {
            LocalSocket localSocket = this.client;
            if (localSocket != null) {
                return localSocket.getOutputStream();
            }
            throw new IOException("socket's output stream == null");
        }

        public UnixSocket() {
        }

        @Override // java.net.Socket
        public void bind(SocketAddress socketAddress) throws IOException {
            LocalSocket localSocket = this.client;
            if (localSocket != null) {
                localSocket.bind(new LocalSocketAddress(socketAddress.toString()));
                return;
            }
            throw new IOException("socket == null");
        }

        @Override // java.net.Socket
        public void connect(SocketAddress socketAddress, int i) throws IOException {
            String strPathForInetAddress = UnixSocketFactory.this.pathForInetAddress(((InetSocketAddress) socketAddress).getAddress());
            System.out.println(strPathForInetAddress);
            if (strPathForInetAddress != null) {
                LocalSocket localSocket = new LocalSocket();
                this.client = localSocket;
                localSocket.connect(new LocalSocketAddress(strPathForInetAddress));
                return;
            }
            throw new IOException("can not find path with this socket");
        }
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket() {
        return new UnixSocket();
    }

    public synchronized String pathForInetAddress(InetAddress inetAddress) {
        return this.hostnameToPath.get(inetAddress.getHostName());
    }

    private synchronized String hostnameForPath(String str) {
        String strRelease;
        strRelease = this.pathToHostname.get(str);
        if (strRelease == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("p");
            int i = this.nextId;
            this.nextId = i + 1;
            sb.append(i);
            sb.append(".socket");
            strRelease = StringBuilderCache.release(sb);
            this.pathToHostname.put(str, strRelease);
            this.hostnameToPath.put(strRelease, str);
        }
        return strRelease;
    }

    @Override // okhttp3.Dns
    public List<InetAddress> lookup(String str) {
        if (str.endsWith(".socket")) {
            return Collections.singletonList(InetAddress.getByAddress(str, new byte[]{0, 0, 0, 0}));
        }
        return Dns.SYSTEM.lookup(str);
    }

    public HttpUrl urlForPath(String str) {
        HttpUrl.Builder builder = new HttpUrl.Builder();
        builder.scheme("http");
        builder.host(hostnameForPath(str));
        return builder.build();
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i) {
        throw new UnsupportedOperationException();
    }

    public HttpUrl urlForPath(String str, String str2) {
        HttpUrl.Builder builder = new HttpUrl.Builder();
        builder.scheme("http");
        builder.host(hostnameForPath(str));
        builder.addPathSegment(str2);
        return builder.build();
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i, InetAddress inetAddress2, int i2) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i, InetAddress inetAddress, int i2) {
        throw new UnsupportedOperationException();
    }

    public HttpUrl urlForPath(String str, String str2, String str3, String str4) {
        HttpUrl.Builder builder = new HttpUrl.Builder();
        builder.scheme("http");
        builder.host(hostnameForPath(str));
        builder.addPathSegment(str2);
        builder.addPathSegment(str3);
        builder.addPathSegment(str4);
        return builder.build();
    }
}
