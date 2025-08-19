package com.ss.android.ugc.aweme.localize.biz.friend;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.localize.tabledefine.LocalizeRelationBaseEntity;

/* loaded from: classes54.dex */
public final class LocalizeFriendEntity extends LocalizeRelationBaseEntity {

    @SerializedName("affinity_idx")
    public int affinityIdx;

    @SerializedName("create_time_idx")
    public int createTimeIdx;

    @SerializedName("uid")
    public String uid;

    public final int getAffinityIdx() {
        return this.affinityIdx;
    }

    public final int getCreateTimeIdx() {
        return this.createTimeIdx;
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

    public final void setAffinityIdx(int i) {
        this.affinityIdx = i;
    }

    public final void setCreateTimeIdx(int i) {
        this.createTimeIdx = i;
    }

    public final void setUid(String str) {
        this.uid = str;
    }
}
