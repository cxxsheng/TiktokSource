package com.ss.android.ugc.aweme.creation;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AllowParams {

    @SerializedName("enter_scan")
    public final List<String> enterScan;

    public final AllowParams copy(List<String> list) {
        return new AllowParams(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AllowParams) && Intrinsics.areEqual(this.enterScan, ((AllowParams) obj).enterScan);
    }

    public int hashCode() {
        List<String> list = this.enterScan;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AllowParams(enterScan=");
        sb.append(this.enterScan);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getEnterScan() {
        return this.enterScan;
    }

    public AllowParams(List<String> list) {
        this.enterScan = list;
    }
}
