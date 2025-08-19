package javax.jmdns.impl.constants;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes43.dex */
public enum DNSOptionCode {
    Unknown("Unknown", 65535),
    LLQ("LLQ", 1),
    UL("UL", 2),
    NSID("NSID", 3),
    Owner("Owner", 4);

    public final String _externalName;
    public final int _index;

    public String externalName() {
        return this._externalName;
    }

    public int indexValue() {
        return this._index;
    }

    @Override // java.lang.Enum
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(name());
        sb.append(" index ");
        sb.append(indexValue());
        return StringBuilderCache.release(sb);
    }

    public static DNSOptionCode resultCodeForFlags(int i) {
        for (DNSOptionCode dNSOptionCode : values()) {
            if (dNSOptionCode._index == i) {
                return dNSOptionCode;
            }
        }
        return Unknown;
    }

    DNSOptionCode(String str, int i) {
        this._externalName = str;
        this._index = i;
    }
}
