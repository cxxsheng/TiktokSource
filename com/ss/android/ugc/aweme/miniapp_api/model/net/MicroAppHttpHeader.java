package com.ss.android.ugc.aweme.miniapp_api.model.net;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class MicroAppHttpHeader {
    public final String name;
    public final String value;

    public final String getName() {
        return this.name;
    }

    public final String getValue() {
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
        if (obj == null || !Intrinsics.areEqual(MicroAppHttpHeader.class, obj.getClass())) {
            return false;
        }
        MicroAppHttpHeader microAppHttpHeader = (MicroAppHttpHeader) obj;
        if (!Intrinsics.areEqual(this.name, microAppHttpHeader.name)) {
            return false;
        }
        return Intrinsics.areEqual(this.value, microAppHttpHeader.value);
    }

    public MicroAppHttpHeader(String str, String str2) {
        this.name = str;
        this.value = str2;
    }
}
