package javax.jmdns.impl.constants;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes3.dex */
public enum DNSOperationCode {
    Query("Query", 0),
    IQuery("Inverse Query", 1),
    Status("Status", 2),
    Unassigned("Unassigned", 3),
    Notify("Notify", 4),
    Update("Update", 5);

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

    public static DNSOperationCode operationCodeForFlags(int i) {
        int i2 = (i & 30720) >> 11;
        for (DNSOperationCode dNSOperationCode : values()) {
            if (dNSOperationCode._index == i2) {
                return dNSOperationCode;
            }
        }
        return Unassigned;
    }

    DNSOperationCode(String str, int i) {
        this._externalName = str;
        this._index = i;
    }
}
