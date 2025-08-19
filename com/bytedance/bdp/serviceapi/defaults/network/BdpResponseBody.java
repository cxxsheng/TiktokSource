package com.bytedance.bdp.serviceapi.defaults.network;

import O.O;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.log.BdpLogService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class BdpResponseBody extends InputStream {
    public final String TAG;
    public byte[] bytesBody;
    public boolean closed;
    public final long contentLength;
    public final String contentType;
    public boolean finished;
    public long readLength;
    public final InputStream real;
    public String stringBody;

    public long contentLength() {
        return this.contentLength;
    }

    public String contentType() {
        return this.contentType;
    }

    public boolean isClosed() {
        return this.closed;
    }

    public boolean isReadFinished() {
        return this.finished;
    }

    public long readLength() {
        return this.readLength;
    }

    public String cachedStringBody() {
        String str = this.stringBody;
        if (str != null) {
            Intrinsics.checkNotNull(str);
            return str;
        }
        return "";
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.closed = true;
        this.real.close();
    }

    public InputStream getRealStream() {
        InputStream realStream = this.real;
        while (realStream instanceof BdpResponseBody) {
            realStream = ((BdpResponseBody) realStream).getRealStream();
        }
        return realStream;
    }

    public JSONObject jsonBody() {
        try {
            return new JSONObject(stringBody());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.ser2.def.n.bdp41", "jbo", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        int i = this.real.read();
        if (i != -1) {
            this.readLength++;
            return i;
        }
        this.finished = true;
        return i;
    }

    public String stringBody() {
        String str = this.stringBody;
        if (str != null) {
            Intrinsics.checkNotNull(str);
            return str;
        }
        String str2 = new String(bytes(), Charsets.UTF_8);
        this.stringBody = str2;
        Intrinsics.checkNotNull(str2);
        return str2;
    }

    public boolean safeClose() {
        try {
            close();
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.ser2.def.n.bdp41", "safclo", "java/lang/Throwable", ProfileManager.VERSION);
            logE(O.C("close failed ", th.getMessage()));
            return false;
        }
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BdpResponseBody(contentType='");
        sb.append(this.contentType);
        sb.append("', contentLength=");
        sb.append(this.contentLength);
        sb.append(", finished=");
        sb.append(this.finished);
        sb.append(", closed=");
        sb.append(this.closed);
        sb.append(", readLength=");
        sb.append(this.readLength);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0075 A[Catch: all -> 0x0085, TryCatch #1 {, blocks: (B:4:0x0005, B:6:0x0009, B:9:0x000e, B:11:0x0015, B:17:0x006e, B:19:0x0075, B:20:0x0079, B:24:0x0081, B:25:0x0084, B:16:0x003c, B:14:0x0034), top: B:31:0x0005, inners: #0, #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized byte[] bytes() {
        /*
            r7 = this;
            java.lang.String r6 = "getRawData fail: "
            java.lang.String r2 = "getRawData fail: close "
            monitor-enter(r7)
            byte[] r0 = r7.bytesBody     // Catch: java.lang.Throwable -> L85
            if (r0 == 0) goto Le
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)     // Catch: java.lang.Throwable -> L85
            monitor-exit(r7)
            return r0
        Le:
            boolean r0 = r7.isClosed()     // Catch: java.lang.Throwable -> L85
            r5 = 0
            if (r0 == 0) goto L34
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L85
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L85
            boolean r0 = r7.closed     // Catch: java.lang.Throwable -> L85
            r1.append(r0)     // Catch: java.lang.Throwable -> L85
            java.lang.String r0 = ", finish "
            r1.append(r0)     // Catch: java.lang.Throwable -> L85
            boolean r0 = r7.finished     // Catch: java.lang.Throwable -> L85
            r1.append(r0)     // Catch: java.lang.Throwable -> L85
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> L85
            r7.logE(r0)     // Catch: java.lang.Throwable -> L85
            byte[] r0 = new byte[r5]     // Catch: java.lang.Throwable -> L85
            monitor-exit(r7)
            return r0
        L34:
            byte[] r0 = com.bytedance.bdp.bdpbase.util.IOUtils.toByteArray(r7)     // Catch: java.lang.Throwable -> L3b
            r7.bytesBody = r0     // Catch: java.lang.Throwable -> L3b
            goto L6e
        L3b:
            r4 = move-exception
            java.lang.String r3 = "c.b.bd.ser2.def.n.bdp41"
            java.lang.String r2 = "byt1"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L80
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L80
            r1.<init>(r6)     // Catch: java.lang.Throwable -> L80
            java.lang.String r0 = r4.getMessage()     // Catch: java.lang.Throwable -> L80
            r1.append(r0)     // Catch: java.lang.Throwable -> L80
            java.lang.String r0 = " close "
            r1.append(r0)     // Catch: java.lang.Throwable -> L80
            boolean r0 = r7.closed     // Catch: java.lang.Throwable -> L80
            r1.append(r0)     // Catch: java.lang.Throwable -> L80
            java.lang.String r0 = ", finish "
            r1.append(r0)     // Catch: java.lang.Throwable -> L80
            boolean r0 = r7.finished     // Catch: java.lang.Throwable -> L80
            r1.append(r0)     // Catch: java.lang.Throwable -> L80
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> L80
            r7.logE(r0)     // Catch: java.lang.Throwable -> L80
        L6e:
            r7.safeClose()     // Catch: java.lang.Throwable -> L85
            byte[] r0 = r7.bytesBody     // Catch: java.lang.Throwable -> L85
            if (r0 != 0) goto L79
            byte[] r0 = new byte[r5]     // Catch: java.lang.Throwable -> L85
            r7.bytesBody = r0     // Catch: java.lang.Throwable -> L85
        L79:
            byte[] r0 = r7.bytesBody     // Catch: java.lang.Throwable -> L85
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)     // Catch: java.lang.Throwable -> L85
            monitor-exit(r7)
            return r0
        L80:
            r0 = move-exception
            r7.safeClose()     // Catch: java.lang.Throwable -> L85
            throw r0     // Catch: java.lang.Throwable -> L85
        L85:
            r0 = move-exception
            monitor-exit(r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.serviceapi.defaults.network.BdpResponseBody.bytes():byte[]");
    }

    private final void logE(String str) {
        ((BdpLogService) BdpManager.getInst().getService(BdpLogService.class)).e(this.TAG, str);
    }

    public BdpResponseBody(String contentType, long j, InputStream real) {
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(real, "real");
        this.contentType = contentType;
        this.contentLength = j;
        this.real = real;
        this.TAG = "BdpResponseBody";
    }
}
