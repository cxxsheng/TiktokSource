package pl.droidsonroids.gif;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;

/* loaded from: classes30.dex */
public class GifIOException extends IOException {
    public static final long serialVersionUID = 13038402904505L;
    public final String mErrnoMessage;
    public final GifError reason;

    @Override // java.lang.Throwable
    public String getMessage() {
        if (this.mErrnoMessage == null) {
            return this.reason.getFormattedDescription();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.reason.getFormattedDescription());
        sb.append(": ");
        sb.append(this.mErrnoMessage);
        return StringBuilderCache.release(sb);
    }

    public static GifIOException fromCode(int i) {
        if (i == GifError.NO_ERROR.errorCode) {
            return null;
        }
        return new GifIOException(i, null);
    }

    public GifIOException(int i, String str) {
        this.reason = GifError.fromCode(i);
        this.mErrnoMessage = str;
    }
}
