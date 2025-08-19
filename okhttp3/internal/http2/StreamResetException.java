package okhttp3.internal.http2;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;

/* loaded from: classes41.dex */
public final class StreamResetException extends IOException {
    public final ErrorCode errorCode;

    /* JADX WARN: Illegal instructions before constructor call */
    public StreamResetException(ErrorCode errorCode) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stream was reset: ");
        sb.append(errorCode);
        super(StringBuilderCache.release(sb));
        this.errorCode = errorCode;
    }
}
