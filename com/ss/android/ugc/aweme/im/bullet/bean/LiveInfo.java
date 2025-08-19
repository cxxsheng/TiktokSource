package com.ss.android.ugc.aweme.im.bullet.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class LiveInfo implements Serializable {

    @SerializedName("group_id_list")
    public final List<String> groupIdList;

    public final LiveInfo copy(List<String> list) {
        return new LiveInfo(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LiveInfo) && Intrinsics.areEqual(this.groupIdList, ((LiveInfo) obj).groupIdList);
    }

    public int hashCode() {
        List<String> list = this.groupIdList;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveInfo(groupIdList=");
        sb.append(this.groupIdList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getGroupIdList() {
        return this.groupIdList;
    }

    public LiveInfo() {
        this(null);
    }

    public LiveInfo(List<String> list) {
        this.groupIdList = list;
    }
}
