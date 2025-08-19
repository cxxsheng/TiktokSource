package com.bytedance.android.xr.xrsdk_api.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class MultiInviteRoomRequest {

    @SerializedName("call_id")
    public final long call_id;

    @SerializedName("call_type")
    public final int call_type;

    @SerializedName("con_short_id")
    public final long con_short_id;

    @SerializedName("conv_id_list")
    public final List<String> im_group_conversation_short_id_list;

    @SerializedName("im_user_id")
    public final long im_user_id;

    @SerializedName("im_user_id_list")
    public final List<Long> im_user_id_list;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.call_id), Long.valueOf(this.im_user_id), Long.valueOf(this.con_short_id), Integer.valueOf(this.call_type), this.im_user_id_list, this.im_group_conversation_short_id_list};
    }

    public final MultiInviteRoomRequest copy(long j, long j2, long j3, int i, List<Long> im_user_id_list, List<String> im_group_conversation_short_id_list) {
        Intrinsics.checkNotNullParameter(im_user_id_list, "im_user_id_list");
        Intrinsics.checkNotNullParameter(im_group_conversation_short_id_list, "im_group_conversation_short_id_list");
        return new MultiInviteRoomRequest(j, j2, j3, i, im_user_id_list, im_group_conversation_short_id_list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MultiInviteRoomRequest) {
            return CheckNpe.checkEqual(((MultiInviteRoomRequest) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("MultiInviteRoomRequest:%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final long getCall_id() {
        return this.call_id;
    }

    public final int getCall_type() {
        return this.call_type;
    }

    public final long getCon_short_id() {
        return this.con_short_id;
    }

    public final List<String> getIm_group_conversation_short_id_list() {
        return this.im_group_conversation_short_id_list;
    }

    public final long getIm_user_id() {
        return this.im_user_id;
    }

    public final List<Long> getIm_user_id_list() {
        return this.im_user_id_list;
    }

    public MultiInviteRoomRequest() {
        this(-1L, -1L, -1L, 0, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
    }

    public MultiInviteRoomRequest(long j, long j2, long j3, int i, List<Long> im_user_id_list, List<String> im_group_conversation_short_id_list) {
        Intrinsics.checkNotNullParameter(im_user_id_list, "im_user_id_list");
        Intrinsics.checkNotNullParameter(im_group_conversation_short_id_list, "im_group_conversation_short_id_list");
        this.call_id = j;
        this.im_user_id = j2;
        this.con_short_id = j3;
        this.call_type = i;
        this.im_user_id_list = im_user_id_list;
        this.im_group_conversation_short_id_list = im_group_conversation_short_id_list;
    }
}
