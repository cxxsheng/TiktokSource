package okhttp3.internal.http;

import okhttp3.Interceptor;
import okio.Buffer;
import okio.ForwardingSink;
import okio.Sink;

/* loaded from: classes41.dex */
public final class CallServerInterceptor implements Interceptor {
    public final boolean forWebSocket;

    public static final class CountingSink extends ForwardingSink {
        public long successfulCount;

        public CountingSink(Sink sink) {
            super(sink);
        }

        @Override // okio.ForwardingSink, okio.Sink
        public void write(Buffer buffer, long j) {
            super.write(buffer, j);
            this.successfulCount += j;
        }
    }

    public CallServerInterceptor(boolean z) {
        this.forWebSocket = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0156 A[PHI: r7
      0x0156: PHI (r7v4 okhttp3.Response$Builder) = (r7v0 okhttp3.Response$Builder), (r7v5 okhttp3.Response$Builder) binds: [B:7:0x004e, B:9:0x0063] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // okhttp3.Interceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public okhttp3.Response intercept(okhttp3.Interceptor.Chain r12) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 400
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http.CallServerInterceptor.intercept(okhttp3.Interceptor$Chain):okhttp3.Response");
    }
}
