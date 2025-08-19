package javax.jmdns.impl.constants;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes43.dex */
public enum DNSLabel {
    Unknown("", 128),
    Standard("standard label", 0),
    Compressed("compressed label", 192),
    Extended("extended label", 64);

    public final String _externalName;
    public final int _index;

    public static int labelValue(int i) {
        return i & 63;
    }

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

    public static DNSLabel labelForByte(int i) {
        int i2 = i & 192;
        for (DNSLabel dNSLabel : values()) {
            if (dNSLabel._index == i2) {
                return dNSLabel;
            }
        }
        return Unknown;
    }

    DNSLabel(String str, int i) {
        this._externalName = str;
        this._index = i;
    }
}
