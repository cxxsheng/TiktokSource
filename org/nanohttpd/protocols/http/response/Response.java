package org.nanohttpd.protocols.http.response;

import X.C20341914bu;
import X.InterfaceC21756819yd;
import com.byted.cast.proxy.CastProxyMonitor;
import com.byted.cast.proxy.IServerListener;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.UnsupportedEncodingException;
import java.io.Writer;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.zip.GZIPOutputStream;
import org.json.JSONException;
import org.nanohttpd.protocols.http.NanoHTTPD;
import org.nanohttpd.protocols.http.request.Method;

/* loaded from: classes41.dex */
public class Response implements Closeable {
    public final InterfaceC21756819yd a;
    public final String b;
    public final InputStream c;
    public final long d;
    public Method g;
    public boolean h;
    public boolean i;
    public final List<String> j;
    public IServerListener l;
    public final Map<String, String> e = new HashMap<String, String>() { // from class: org.nanohttpd.protocols.http.response.Response.1
        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public String put(String str, String str2) {
            String lowerCase;
            Map<String, String> map = Response.this.f;
            if (str == null) {
                lowerCase = str;
            } else {
                lowerCase = str.toLowerCase();
            }
            ((HashMap) map).put(lowerCase, str2);
            return (String) super.put((AnonymousClass1) str, str2);
        }
    };
    public final Map<String, String> f = new HashMap();
    public GzipUsage k = GzipUsage.DEFAULT;

    /* loaded from: classes30.dex */
    public enum GzipUsage {
        DEFAULT,
        ALWAYS,
        NEVER
    }

    public final List<String> LIZ() {
        return this.j;
    }

    public final InputStream LIZIZ() {
        return this.c;
    }

    public final String LIZLLL() {
        return this.b;
    }

    public final Method LJ() {
        return this.g;
    }

    public final InterfaceC21756819yd LJFF() {
        return this.a;
    }

    public final void LJJ() {
        this.k = GzipUsage.NEVER;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        InputStream inputStream = this.c;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    public final boolean LJI() {
        return "close".equals(LIZJ("connection"));
    }

    public final boolean LJJIFFI() {
        GzipUsage gzipUsage = this.k;
        if (gzipUsage == GzipUsage.DEFAULT) {
            String str = this.b;
            if (str != null) {
                if (str.toLowerCase().contains("text/") || this.b.toLowerCase().contains("/json")) {
                    return true;
                }
                return false;
            }
            return false;
        }
        if (gzipUsage == GzipUsage.ALWAYS) {
            return true;
        }
        return false;
    }

    public final void LJIJI(boolean z) {
        this.i = z;
    }

    public final void LJIJJ(Method method) {
        this.g = method;
    }

    public final String LIZJ(String str) {
        return (String) ((HashMap) this.f).get(str.toLowerCase());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5, types: [X.19w4, java.io.OutputStream] */
    public final void LJIILJJIL(final OutputStream outputStream) throws JSONException, IOException, NumberFormatException {
        long jLJIJ;
        String str;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("E, d MMM yyyy HH:mm:ss 'GMT'", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        try {
            if (this.a != null) {
                String str2 = new C20341914bu(this.b).LIZJ;
                if (str2 == null) {
                    str2 = "US-ASCII";
                }
                PrintWriter printWriter = new PrintWriter((Writer) new BufferedWriter(new OutputStreamWriter(outputStream, str2)), false);
                printWriter.append((CharSequence) "HTTP/1.1 ").append((CharSequence) this.a.getDescription()).append((CharSequence) " \r\n");
                String str3 = this.b;
                if (str3 != null) {
                    LJIILIIL(printWriter, "Content-Type", str3);
                }
                if (LIZJ("date") == null) {
                    LJIILIIL(printWriter, "Date", simpleDateFormat.format(new Date()));
                }
                for (Map.Entry entry : ((HashMap) this.e).entrySet()) {
                    LJIILIIL(printWriter, (String) entry.getKey(), (String) entry.getValue());
                }
                Iterator it = ((ArrayList) this.j).iterator();
                while (it.hasNext()) {
                    LJIILIIL(printWriter, "Set-Cookie", (String) it.next());
                }
                if (LIZJ("connection") == null) {
                    if (this.i) {
                        str = "keep-alive";
                    } else {
                        str = "close";
                    }
                    LJIILIIL(printWriter, "Connection", str);
                }
                if (LIZJ("content-length") != null) {
                    this.k = GzipUsage.NEVER;
                }
                if (LJJIFFI()) {
                    LJIILIIL(printWriter, "Content-Encoding", "gzip");
                    this.h = true;
                }
                if (this.c != null) {
                    jLJIJ = this.d;
                } else {
                    jLJIJ = 0;
                }
                Method method = this.g;
                Method method2 = Method.HEAD;
                if (method != method2 && this.h) {
                    LJIILIIL(printWriter, "Transfer-Encoding", "chunked");
                } else if (!LJJIFFI()) {
                    jLJIJ = LJIJ(printWriter, jLJIJ);
                }
                printWriter.append((CharSequence) "\r\n");
                printWriter.flush();
                if (this.g != method2 && this.h) {
                    ?? r2 = new FilterOutputStream(outputStream) { // from class: X.19w4
                        public final void LIZ() {
                            ((FilterOutputStream) this).out.write("0\r\n\r\n".getBytes());
                        }

                        @Override // java.io.FilterOutputStream, java.io.OutputStream
                        public final void write(byte[] bArr) throws IOException {
                            write(bArr, 0, bArr.length);
                        }

                        @Override // java.io.FilterOutputStream, java.io.OutputStream
                        public final void write(int i) throws IOException {
                            write(new byte[]{(byte) i}, 0, 1);
                        }

                        @Override // java.io.FilterOutputStream, java.io.OutputStream
                        public final void write(byte[] bArr, int i, int i2) throws IOException {
                            if (i2 == 0) {
                                return;
                            }
                            ((FilterOutputStream) this).out.write(String.format("%x\r\n", Integer.valueOf(i2)).getBytes());
                            ((FilterOutputStream) this).out.write(bArr, i, i2);
                            ((FilterOutputStream) this).out.write("\r\n".getBytes());
                        }
                    };
                    LJIILLIIL(r2, -1L);
                    try {
                        r2.LIZ();
                    } catch (Exception unused) {
                        if (this.c != null) {
                            this.c.close();
                        }
                    }
                } else {
                    LJIILLIIL(outputStream, jLJIJ);
                }
                outputStream.flush();
                NanoHTTPD.safeClose(this.c);
                return;
            }
            throw new Error("sendResponse(): Status can't be null.");
        } catch (IOException e) {
            NanoHTTPD.LOG.log(Level.SEVERE, "Could not send response to the client", (Throwable) e);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Could not send response to the client:");
            sb.append(e);
            CastProxyMonitor.getInstance().notifyError(24000013, StringBuilderCache.release(sb));
        }
    }

    public final void LJIILLIIL(OutputStream outputStream, long j) throws JSONException, IOException {
        if (LJJIFFI()) {
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                LJIILL(gZIPOutputStream, -1L);
                gZIPOutputStream.finish();
                return;
            } catch (Exception unused) {
                InputStream inputStream = this.c;
                if (inputStream != null) {
                    inputStream.close();
                    return;
                }
                return;
            }
        }
        LJIILL(outputStream, j);
    }

    public final long LJIJ(PrintWriter printWriter, long j) throws NumberFormatException {
        String strLIZJ = LIZJ("content-length");
        if (strLIZJ != null) {
            try {
                j = Long.parseLong(strLIZJ);
                return j;
            } catch (NumberFormatException unused) {
                Logger logger = NanoHTTPD.LOG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("content-length was no number ");
                sb.append(strLIZJ);
                logger.severe(StringBuilderCache.release(sb));
                return j;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Content-Length: ");
        sb2.append(j);
        sb2.append("\r\n");
        printWriter.print(StringBuilderCache.release(sb2));
        return j;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0045 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0022 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL(java.io.OutputStream r10, long r11) throws org.json.JSONException, java.io.IOException {
        /*
            r9 = this;
            r2 = 16777216(0x1000000, double:8.289046E-317)
            int r0 = (int) r2
            byte[] r7 = new byte[r0]
            r4 = -1
            int r0 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            r6 = 0
            if (r0 != 0) goto L54
            r8 = 1
        Le:
            r4 = 0
            int r0 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r0 > 0) goto L4d
            if (r8 == 0) goto L44
        L16:
            r0 = 16777216(0x1000000, double:8.289046E-317)
        L19:
            java.io.InputStream r5 = r9.c
            int r4 = (int) r0
            int r4 = r5.read(r7, r6, r4)
            if (r4 > 0) goto L45
            java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r2 = "read size is "
            r3.append(r2)
            r3.append(r4)
            java.lang.String r2 = ", bytesToRead is "
            r3.append(r2)
            r3.append(r0)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r3)
            com.byted.cast.proxy.CastProxyMonitor r1 = com.byted.cast.proxy.CastProxyMonitor.getInstance()
            r0 = 24000011(0x16e360b, float:4.375247E-38)
            r1.notifyError(r0, r2)
        L44:
            return
        L45:
            r10.write(r7, r6, r4)     // Catch: java.lang.Exception -> L56
            if (r8 != 0) goto Le
            long r0 = (long) r4     // Catch: java.lang.Exception -> L56
            long r11 = r11 - r0
            goto Le
        L4d:
            if (r8 != 0) goto L16
            long r0 = java.lang.Math.min(r11, r2)
            goto L19
        L54:
            r8 = 0
            goto Le
        L56:
            r2 = move-exception
            java.io.InputStream r0 = r9.c
            if (r0 == 0) goto L60
            java.io.InputStream r0 = r9.c
            r0.close()
        L60:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "sendBody write Exception:"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.byted.cast.proxy.CastProxyMonitor r1 = com.byted.cast.proxy.CastProxyMonitor.getInstance()
            r0 = 24000012(0x16e360c, float:4.3752473E-38)
            r1.notifyError(r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.nanohttpd.protocols.http.response.Response.LJIILL(java.io.OutputStream, long):void");
    }

    public static Response LJIIL(Status status, String str, byte[] bArr) {
        return new Response(status, str, new ByteArrayInputStream(bArr), bArr.length);
    }

    public static void LJIILIIL(PrintWriter printWriter, String str, String str2) {
        printWriter.append((CharSequence) str).append(": ").append((CharSequence) str2).append("\r\n");
    }

    public static Response LJIIJ(Status status, String str, String str2) throws UnsupportedEncodingException {
        byte[] bytes;
        C20341914bu c20341914bu = new C20341914bu(str);
        if (str2 == null) {
            return new Response(status, str, new ByteArrayInputStream(new byte[0]), 0L);
        }
        try {
            String str3 = c20341914bu.LIZJ;
            String str4 = "US-ASCII";
            if (str3 == null) {
                str3 = "US-ASCII";
            }
            if (!Charset.forName(str3).newEncoder().canEncode(str2) && c20341914bu.LIZJ == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append("; charset=UTF-8");
                c20341914bu = new C20341914bu(StringBuilderCache.release(sb));
            }
            String str5 = c20341914bu.LIZJ;
            if (str5 != null) {
                str4 = str5;
            }
            bytes = str2.getBytes(str4);
        } catch (UnsupportedEncodingException e) {
            NanoHTTPD.LOG.log(Level.SEVERE, "encoding problem, responding nothing", (Throwable) e);
            bytes = new byte[0];
        }
        return new Response(status, c20341914bu.LIZ, new ByteArrayInputStream(bytes), bytes.length);
    }

    public Response(Status status, String str, InputStream inputStream, long j) {
        this.a = status;
        this.b = str;
        if (inputStream == null) {
            this.c = new ByteArrayInputStream(new byte[0]);
            this.d = 0L;
        } else {
            this.c = inputStream;
            this.d = j;
        }
        this.h = this.d < 0;
        this.i = true;
        this.j = new ArrayList(10);
    }
}
