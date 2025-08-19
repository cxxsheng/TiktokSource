package com.ss.android.ugc.aweme.interaction.browserecord.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AutoShowRequest implements Serializable {

    @SerializedName("update_list")
    public final List<UpdateInfo> updateList;

    public final AutoShowRequest copy(List<UpdateInfo> list) {
        return new AutoShowRequest(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AutoShowRequest) && Intrinsics.areEqual(this.updateList, ((AutoShowRequest) obj).updateList);
    }

    public int hashCode() {
        List<UpdateInfo> list = this.updateList;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AutoShowRequest(updateList=");
        sb.append(this.updateList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<UpdateInfo> getUpdateList() {
        return this.updateList;
    }

    public AutoShowRequest() {
        this(null);
    }

    public AutoShowRequest(List<UpdateInfo> list) {
        this.updateList = list;
    }
}
