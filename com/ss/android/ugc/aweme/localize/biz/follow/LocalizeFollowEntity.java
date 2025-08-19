package com.ss.android.ugc.aweme.localize.biz.follow;

import X.C380550EpG;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.localize.tabledefine.LocalizeRelationBaseEntity;

/* loaded from: classes54.dex */
public final class LocalizeFollowEntity extends LocalizeRelationBaseEntity {
    public static final C380550EpG Companion = new Object() { // from class: X.0EpG
    };

    @SerializedName("follow_status")
    public int followStatus;

    @SerializedName("follow_sub_type")
    public int followSubType;

    @SerializedName("follow_type")
    public int followType;

    @SerializedName("uid")
    public String uid;

    public final int getFollowStatus() {
        return this.followStatus;
    }

    public final int getFollowSubType() {
        return this.followSubType;
    }

    public final int getFollowType() {
        return this.followType;
    }

    public final String getUid() {
        return this.uid;
    }

    @Override // com.ss.android.ugc.aweme.localize.tabledefine.LocalizeRelationBaseEntity, X.InterfaceC377530EkO
    public String getPrimaryKey() {
        String str = this.uid;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // com.ss.android.ugc.aweme.localize.tabledefine.LocalizeRelationBaseEntity
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("(uid:");
        sb.append(this.uid);
        sb.append(", follow_status:");
        sb.append(this.followStatus);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setFollowStatus(int i) {
        this.followStatus = i;
    }

    public final void setFollowSubType(int i) {
        this.followSubType = i;
    }

    public final void setFollowType(int i) {
        this.followType = i;
    }

    public final void setUid(String str) {
        this.uid = str;
    }
}
