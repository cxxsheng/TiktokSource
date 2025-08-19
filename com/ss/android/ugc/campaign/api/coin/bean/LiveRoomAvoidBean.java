package com.ss.android.ugc.campaign.api.coin.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class LiveRoomAvoidBean {

    @SerializedName("live_block_map")
    public final ArrayList<LiveRoomAvoidItem> blockList;

    public final LiveRoomAvoidBean copy(ArrayList<LiveRoomAvoidItem> arrayList) {
        return new LiveRoomAvoidBean(arrayList);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LiveRoomAvoidBean) && Intrinsics.areEqual(this.blockList, ((LiveRoomAvoidBean) obj).blockList);
    }

    public int hashCode() {
        ArrayList<LiveRoomAvoidItem> arrayList = this.blockList;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveRoomAvoidBean(blockList=");
        sb.append(this.blockList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ArrayList<LiveRoomAvoidItem> getBlockList() {
        return this.blockList;
    }

    public LiveRoomAvoidBean() {
        this(null);
    }

    public LiveRoomAvoidBean(ArrayList<LiveRoomAvoidItem> arrayList) {
        this.blockList = arrayList;
    }
}
