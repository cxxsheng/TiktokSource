package com.bytedance.android.livesdkapi.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class VSOptimizeConfig {

    @SerializedName("enter_room")
    public boolean enterRoom;

    @SerializedName("interaction_lazy")
    public boolean interactionLazy;

    @SerializedName("multi_camera")
    public boolean multiCamera;

    @SerializedName("multi_tab_h5")
    public boolean multiTabH5;

    @SerializedName("scope")
    public boolean scope;

    @SerializedName("seek")
    public boolean seek;

    @SerializedName("p3_split_priority_list")
    public List<Double> priorityList = CollectionsKt__CollectionsKt.listOf((Object[]) new Double[]{Double.valueOf(4.1d), Double.valueOf(4.2d), Double.valueOf(4.3d), Double.valueOf(4.9d)});

    @SerializedName("interaction_lazy_time")
    public long interactionLazyTime = 100;

    public final boolean getEnterRoom() {
        return this.enterRoom;
    }

    public final boolean getInteractionLazy() {
        return this.interactionLazy;
    }

    public final long getInteractionLazyTime() {
        return this.interactionLazyTime;
    }

    public final boolean getMultiCamera() {
        return this.multiCamera;
    }

    public final boolean getMultiTabH5() {
        return this.multiTabH5;
    }

    public final List<Double> getPriorityList() {
        return this.priorityList;
    }

    public final boolean getScope() {
        return this.scope;
    }

    public final boolean getSeek() {
        return this.seek;
    }

    public final void setEnterRoom(boolean z) {
        this.enterRoom = z;
    }

    public final void setInteractionLazy(boolean z) {
        this.interactionLazy = z;
    }

    public final void setInteractionLazyTime(long j) {
        this.interactionLazyTime = j;
    }

    public final void setMultiCamera(boolean z) {
        this.multiCamera = z;
    }

    public final void setMultiTabH5(boolean z) {
        this.multiTabH5 = z;
    }

    public final void setScope(boolean z) {
        this.scope = z;
    }

    public final void setSeek(boolean z) {
        this.seek = z;
    }

    public final void setPriorityList(List<Double> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.priorityList = list;
    }
}
