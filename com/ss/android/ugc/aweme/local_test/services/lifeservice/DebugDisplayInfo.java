package com.ss.android.ugc.aweme.local_test.services.lifeservice;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class DebugDisplayInfo {
    public final List<String> detailInfo;
    public final String key;
    public final String value;

    public final DebugDisplayInfo copy(String str, String str2, List<String> list) {
        return new DebugDisplayInfo(str, str2, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DebugDisplayInfo)) {
            return false;
        }
        DebugDisplayInfo debugDisplayInfo = (DebugDisplayInfo) obj;
        return Intrinsics.areEqual(this.key, debugDisplayInfo.key) && Intrinsics.areEqual(this.value, debugDisplayInfo.value) && Intrinsics.areEqual(this.detailInfo, debugDisplayInfo.detailInfo);
    }

    public int hashCode() {
        String str = this.key;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.value;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.detailInfo;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final List<String> getDetailInfo() {
        return this.detailInfo;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getValue() {
        return this.value;
    }

    public DebugDisplayInfo() {
        this(null, null, null);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.key);
        sb.append(": ");
        sb.append(this.value);
        return StringBuilderCache.release(sb);
    }

    public DebugDisplayInfo(String str, String str2, List<String> list) {
        this.key = str;
        this.value = str2;
        this.detailInfo = list;
    }
}
