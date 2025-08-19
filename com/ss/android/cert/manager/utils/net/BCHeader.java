package com.ss.android.cert.manager.utils.net;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes.dex */
public class BCHeader {
    public final String name;
    public final String value;

    public String getName() {
        return this.name;
    }

    public String getValue() {
        return this.value;
    }

    public int hashCode() {
        int iHashCode;
        String str = this.name;
        int iHashCode2 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        String str2 = this.value;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        }
        return i + iHashCode2;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        String str = this.name;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        sb.append(str);
        sb.append(": ");
        String str3 = this.value;
        if (str3 != null) {
            str2 = str3;
        }
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        BCHeader bCHeader = (BCHeader) obj;
        String str = this.name;
        if (str != null) {
            if (!str.equals(bCHeader.name)) {
                return false;
            }
        } else if (bCHeader.name != null) {
            return false;
        }
        String str2 = this.value;
        String str3 = bCHeader.value;
        if (str2 != null) {
            return str2.equals(str3);
        }
        if (str3 == null) {
            return true;
        }
        return false;
    }

    public BCHeader(String str, String str2) {
        this.name = str;
        this.value = str2;
    }
}
