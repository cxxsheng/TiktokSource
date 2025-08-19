package kotlinx.serialization;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes17.dex */
public final class UnknownFieldException extends SerializationException {
    public UnknownFieldException(String str) {
        super(str);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public UnknownFieldException(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("An unknown field for index ");
        sb.append(i);
        this(StringBuilderCache.release(sb));
    }
}
