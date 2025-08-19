package kotlin;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes.dex */
public final class CharCodeKt {
    public static final int getCode(char c) {
        return c;
    }

    public static /* synthetic */ void getCode$annotations(char c) {
    }

    public static final char Char(int i) {
        if (i >= 0 && i <= 65535) {
            return (char) i;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Invalid Char code: ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }
}
