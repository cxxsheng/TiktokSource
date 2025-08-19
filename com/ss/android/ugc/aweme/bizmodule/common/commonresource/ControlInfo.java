package com.ss.android.ugc.aweme.bizmodule.common.commonresource;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ControlInfo {

    @SerializedName("bottom_bar_rely_request")
    public final List<Integer> bottomBarRelyRequest;

    public final ControlInfo copy(List<Integer> list) {
        return new ControlInfo(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ControlInfo) && Intrinsics.areEqual(this.bottomBarRelyRequest, ((ControlInfo) obj).bottomBarRelyRequest);
    }

    public int hashCode() {
        List<Integer> list = this.bottomBarRelyRequest;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ControlInfo(bottomBarRelyRequest=");
        sb.append(this.bottomBarRelyRequest);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Integer> getBottomBarRelyRequest() {
        return this.bottomBarRelyRequest;
    }

    public ControlInfo() {
        this(null);
    }

    public ControlInfo(List<Integer> list) {
        this.bottomBarRelyRequest = list;
    }
}
