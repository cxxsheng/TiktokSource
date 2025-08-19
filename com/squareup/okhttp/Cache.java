package com.squareup.okhttp;

import X.C1292090jcS;
import X.C1A7C;
import X.C1A7H;
import X.C1A7I;
import X.C1A7K;
import X.C1A7M;
import X.C1A7R;
import X.C1A7S;
import X.C1A89;
import X.C2178361A7b;
import X.C2178381A7d;
import X.C2178401A7f;
import X.C2178411A7g;
import X.C2178431A7i;
import X.C2178441A7j;
import X.C2178571A7w;
import X.InterfaceC1293980jfV;
import X.InterfaceC2178591A7y;
import X.ThreadFactoryC20349014d3;
import Y.AComparatorS95S0000000_45;
import com.bytedance.memoryx.StringBuilderCache;
import com.squareup.okhttp.Request;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import okio.BufferedSource;
import okio.ByteString;
import okio.Okio;

/* loaded from: classes41.dex */
public final class Cache {
    public static final int VERSION = 201105;
    public final C1A7I cache;
    public int hitCount;
    public final C1A89 internalCache;
    public int networkCount;
    public int requestCount;
    public int writeAbortCount;
    public int writeSuccessCount;

    public void close() {
        this.cache.close();
    }

    public File getDirectory() {
        return this.cache.b;
    }

    public synchronized int getHitCount() {
        return this.hitCount;
    }

    public synchronized int getNetworkCount() {
        return this.networkCount;
    }

    public synchronized int getRequestCount() {
        return this.requestCount;
    }

    public synchronized int getWriteAbortCount() {
        return this.writeAbortCount;
    }

    public synchronized int getWriteSuccessCount() {
        return this.writeSuccessCount;
    }

    public void initialize() {
        this.cache.LJ();
    }

    public boolean isClosed() {
        return this.cache.isClosed();
    }

    public Iterator<String> urls() {
        return new Iterator<String>(this) { // from class: X.1A7Y
            public final C1A7X a;
            public String b;
            public boolean c;

            @Override // java.util.Iterator
            public final String next() {
                if (hasNext()) {
                    String str = this.b;
                    this.b = null;
                    this.c = true;
                    return str;
                }
                throw new NoSuchElementException();
            }

            @Override // java.util.Iterator
            public final void remove() {
                if (this.c) {
                    this.a.remove();
                    return;
                }
                throw new IllegalStateException("remove() before next()");
            }

            @Override // java.util.Iterator
            public final boolean hasNext() throws IOException {
                if (this.b != null) {
                    return true;
                }
                this.c = false;
                while (this.a.hasNext()) {
                    C2178431A7i c2178431A7i = (C2178431A7i) this.a.next();
                    try {
                        this.b = Okio.buffer(c2178431A7i.c[0]).readUtf8LineStrict();
                        return true;
                    } catch (IOException unused) {
                    } finally {
                        c2178431A7i.close();
                    }
                }
                return false;
            }

            {
                C1A7X c1a7x;
                C1A7I c1a7i = this.cache;
                synchronized (c1a7i) {
                    c1a7i.LJ();
                    c1a7x = new C1A7X(c1a7i);
                }
                this.a = c1a7x;
            }
        };
    }

    public void delete() throws IOException {
        C1A7I c1a7i = this.cache;
        c1a7i.close();
        ((C2178361A7b) c1a7i.a).LIZIZ(c1a7i.b);
    }

    public long getMaxSize() {
        long j;
        C1A7I c1a7i = this.cache;
        synchronized (c1a7i) {
            j = c1a7i.g;
        }
        return j;
    }

    public long getSize() {
        long j;
        C1A7I c1a7i = this.cache;
        synchronized (c1a7i) {
            c1a7i.LJ();
            j = c1a7i.i;
        }
        return j;
    }

    public synchronized void trackConditionalCacheHit() {
        this.hitCount++;
    }

    public void flush() {
        C1A7I c1a7i = this.cache;
        synchronized (c1a7i) {
            if (!c1a7i.n) {
                return;
            }
            c1a7i.LIZ();
            c1a7i.LJIJ();
            c1a7i.j.flush();
        }
    }

    public void evictAll() {
        C1A7I c1a7i = this.cache;
        synchronized (c1a7i) {
            c1a7i.LJ();
            for (C1A7M c1a7m : (C1A7M[]) c1a7i.k.values().toArray(new C1A7M[c1a7i.k.size()])) {
                c1a7i.LJIILLIIL(c1a7m);
            }
        }
    }

    private void abortQuietly(C1A7R c1a7r) {
        if (c1a7r != null) {
            try {
                c1a7r.LIZ();
            } catch (IOException unused) {
            }
        }
    }

    public void remove(Request request) {
        this.cache.LJIILL(urlToKey(request));
    }

    public static String urlToKey(Request request) {
        try {
            return ByteString.of(MessageDigest.getInstance("MD5").digest(request.urlString().getBytes("UTF-8"))).hex();
        } catch (UnsupportedEncodingException | NoSuchAlgorithmException e) {
            throw new AssertionError(e);
        }
    }

    public synchronized void trackResponse(C2178401A7f c2178401A7f) {
        this.requestCount++;
        if (c2178401A7f.LIZ != null) {
            this.networkCount++;
        } else if (c2178401A7f.LIZIZ != null) {
            this.hitCount++;
        }
    }

    public static int readInt(BufferedSource bufferedSource) {
        try {
            long decimalLong = bufferedSource.readDecimalLong();
            String utf8LineStrict = bufferedSource.readUtf8LineStrict();
            if (decimalLong >= 0 && decimalLong <= 2147483647L && utf8LineStrict.isEmpty()) {
                return (int) decimalLong;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("expected an int but was \"");
            sb.append(decimalLong);
            sb.append(utf8LineStrict);
            sb.append("\"");
            throw new IOException(StringBuilderCache.release(sb));
        } catch (NumberFormatException e) {
            throw new IOException(e.getMessage());
        }
    }

    public InterfaceC1293980jfV put(Response response) {
        C1A7R c1a7rLIZJ;
        String strMethod = response.request().method();
        if (C2178441A7j.LIZ(response.request().method())) {
            try {
                remove(response.request());
            } catch (IOException unused) {
            }
            return null;
        }
        if (!strMethod.equals("GET")) {
            return null;
        }
        AComparatorS95S0000000_45 aComparatorS95S0000000_45 = C1A7C.LIZ;
        if (C1A7C.LJ(response.headers()).contains("*")) {
            return null;
        }
        C1A7H c1a7h = new C1A7H(response);
        try {
            c1a7rLIZJ = this.cache.LIZJ(-1L, urlToKey(response.request()));
            if (c1a7rLIZJ == null) {
                return null;
            }
            try {
                c1a7h.LIZJ(c1a7rLIZJ);
                return new C2178411A7g(this, c1a7rLIZJ);
            } catch (IOException unused2) {
                abortQuietly(c1a7rLIZJ);
                return null;
            }
        } catch (IOException unused3) {
            c1a7rLIZJ = null;
        }
    }

    public Response get(Request request) throws IOException {
        try {
            C2178431A7i c2178431A7iLIZLLL = this.cache.LIZLLL(urlToKey(request));
            if (c2178431A7iLIZLLL == null) {
                return null;
            }
            try {
                C1A7H c1a7h = new C1A7H(c2178431A7iLIZLLL.c[0]);
                String strLIZ = c1a7h.LJI.LIZ("Content-Type");
                String strLIZ2 = c1a7h.LJI.LIZ("Content-Length");
                Request.Builder builder = new Request.Builder();
                builder.url(c1a7h.LIZ);
                builder.method(c1a7h.LIZJ, null);
                builder.headers(c1a7h.LIZIZ);
                Request requestBuild = builder.build();
                C1A7K c1a7k = new C1A7K();
                c1a7k.LIZ = requestBuild;
                c1a7k.LIZIZ = c1a7h.LIZLLL;
                c1a7k.LIZJ = c1a7h.LJ;
                c1a7k.LIZLLL = c1a7h.LJFF;
                c1a7k.LJFF = c1a7h.LJI.LIZJ();
                c1a7k.LJI = new C2178381A7d(c2178431A7iLIZLLL, strLIZ, strLIZ2);
                c1a7k.LJ = c1a7h.LJII;
                Response responseLIZ = c1a7k.LIZ();
                if (c1a7h.LIZ.equals(request.urlString()) && c1a7h.LIZJ.equals(request.method())) {
                    C1A7S c1a7s = c1a7h.LIZIZ;
                    AComparatorS95S0000000_45 aComparatorS95S0000000_45 = C1A7C.LIZ;
                    for (String str : C1A7C.LJ(responseLIZ.headers())) {
                        if (!C1292090jcS.LJ(c1a7s.LJ(str), request.headers(str))) {
                        }
                    }
                    return responseLIZ;
                }
                C1292090jcS.LIZJ(responseLIZ.body());
                return null;
            } catch (IOException unused) {
                C1292090jcS.LIZJ(c2178431A7iLIZLLL);
                return null;
            }
        } catch (IOException unused2) {
        }
    }

    public Cache(File file, long j) {
        this(file, j, InterfaceC2178591A7y.LIZ);
    }

    public void update(Response response, Response response2) {
        C1A7R c1a7rLIZJ;
        C1A7H c1a7h = new C1A7H(response2);
        C2178431A7i c2178431A7i = ((C2178381A7d) response.body()).a;
        try {
            c1a7rLIZJ = c2178431A7i.d.LIZJ(c2178431A7i.b, c2178431A7i.a);
            if (c1a7rLIZJ != null) {
                try {
                    c1a7h.LIZJ(c1a7rLIZJ);
                    c1a7rLIZJ.LIZIZ();
                } catch (IOException unused) {
                    abortQuietly(c1a7rLIZJ);
                }
            }
        } catch (IOException unused2) {
            c1a7rLIZJ = null;
        }
    }

    public Cache(File file, long j, InterfaceC2178591A7y interfaceC2178591A7y) {
        this.internalCache = new C2178571A7w(this);
        Pattern pattern = C1A7I.s;
        if (j > 0) {
            this.cache = new C1A7I(interfaceC2178591A7y, file, j, new TransmitThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC20349014d3("OkHttp DiskLruCache", true)));
            return;
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }
}
