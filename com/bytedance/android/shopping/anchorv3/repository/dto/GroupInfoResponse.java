package com.bytedance.android.shopping.anchorv3.repository.dto;

import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.android.ec.model.response.anchorv3.GroupInfo;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class GroupInfoResponse extends CommerceBaseResponse {

    @SerializedName("group_info")
    public final GroupInfo groupInfo;

    public final GroupInfoResponse copy(GroupInfo groupInfo) {
        Intrinsics.checkNotNullParameter(groupInfo, "groupInfo");
        return new GroupInfoResponse(groupInfo);
    }

    public final GroupInfo getGroupInfo() {
        return this.groupInfo;
    }

    public int hashCode() {
        return Objects.hash(this.groupInfo);
    }

    public String toString() {
        return CheckNpe.toStringFormat("GroupInfoResponse:%s", this.groupInfo);
    }

    public GroupInfoResponse() {
        this(new GroupInfo(0L, CollectionsKt__CollectionsKt.emptyList(), 0, 0, 0, 0L, 0L, 0L, "", null));
    }

    public GroupInfoResponse(GroupInfo groupInfo) {
        Intrinsics.checkNotNullParameter(groupInfo, "groupInfo");
        this.groupInfo = groupInfo;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GroupInfoResponse)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((GroupInfoResponse) obj).groupInfo}, new Object[]{this.groupInfo});
    }
}
