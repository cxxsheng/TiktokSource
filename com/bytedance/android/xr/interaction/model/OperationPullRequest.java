package com.bytedance.android.xr.interaction.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class OperationPullRequest implements Serializable {

    @SerializedName("room_ids")
    public List<Long> roomIds;

    private Object[] getObjects() {
        return new Object[]{this.roomIds};
    }

    public final OperationPullRequest copy(List<Long> roomIds) {
        Intrinsics.checkNotNullParameter(roomIds, "roomIds");
        return new OperationPullRequest(roomIds);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OperationPullRequest) {
            return CheckNpe.checkEqual(((OperationPullRequest) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("OperationPullRequest:%s", getObjects());
    }

    public final List<Long> getRoomIds() {
        return this.roomIds;
    }

    public OperationPullRequest() {
        this(CollectionsKt__CollectionsKt.emptyList());
    }

    public final void setRoomIds(List<Long> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.roomIds = list;
    }

    public OperationPullRequest(List<Long> roomIds) {
        Intrinsics.checkNotNullParameter(roomIds, "roomIds");
        this.roomIds = roomIds;
    }
}
