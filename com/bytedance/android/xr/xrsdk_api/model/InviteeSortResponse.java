package com.bytedance.android.xr.xrsdk_api.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class InviteeSortResponse {

    @SerializedName("invitee_info")
    public List<Object> invitee_info;

    public final InviteeSortResponse copy(List<Object> list) {
        return new InviteeSortResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof InviteeSortResponse) && Intrinsics.areEqual(this.invitee_info, ((InviteeSortResponse) obj).invitee_info);
    }

    public int hashCode() {
        List<Object> list = this.invitee_info;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InviteeSortResponse(invitee_info=");
        sb.append(this.invitee_info);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Object> getInvitee_info() {
        return this.invitee_info;
    }

    public InviteeSortResponse() {
        this(new ArrayList());
    }

    public final void setInvitee_info(List<Object> list) {
        this.invitee_info = list;
    }

    public InviteeSortResponse(List<Object> list) {
        this.invitee_info = list;
    }
}
