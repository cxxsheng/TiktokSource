package kotlinx.coroutines.internal;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes45.dex */
public final class Symbol {
    public final String symbol;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('<');
        sb.append(this.symbol);
        sb.append('>');
        return StringBuilderCache.release(sb);
    }

    public Symbol(String str) {
        this.symbol = str;
    }
}
