package javax.jmdns.impl.constants;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Locale;
import javax.jmdns.logger.JmdnsLogger;

/* loaded from: classes43.dex */
public enum DNSRecordClass {
    CLASS_UNKNOWN("?", 0),
    CLASS_IN("in", 1),
    CLASS_CS("cs", 2),
    CLASS_CH("ch", 3),
    CLASS_HS("hs", 4),
    CLASS_NONE("none", 254),
    CLASS_ANY("any", 255);

    public static final String TAG = "DNSRecordClass";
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

    public boolean isUnique(int i) {
        if (this != CLASS_UNKNOWN && (i & 32768) != 0) {
            return true;
        }
        return false;
    }

    public static DNSRecordClass classForIndex(int i) {
        int i2 = i & 32767;
        for (DNSRecordClass dNSRecordClass : values()) {
            if (dNSRecordClass._index == i2) {
                return dNSRecordClass;
            }
        }
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Could not find record class for index: ");
        sb.append(i);
        JmdnsLogger.warn(str, StringBuilderCache.release(sb));
        return CLASS_UNKNOWN;
    }

    public static DNSRecordClass classForName(String str) {
        if (str != null) {
            String lowerCase = str.toLowerCase(Locale.getDefault());
            for (DNSRecordClass dNSRecordClass : values()) {
                if (dNSRecordClass._externalName.equals(lowerCase)) {
                    return dNSRecordClass;
                }
            }
        }
        String str2 = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Could not find record class for name: ");
        sb.append(str);
        JmdnsLogger.warn(str2, StringBuilderCache.release(sb));
        return CLASS_UNKNOWN;
    }

    DNSRecordClass(String str, int i) {
        this._externalName = str;
        this._index = i;
    }
}
