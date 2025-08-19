package com.ss.android.ugc.aweme.im.group.impl.business.join.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes31.dex */
public final class GroupOwnerInfo implements Serializable {

    @SerializedName("owner_avatar")
    public String ownerAvatarUrl;

    @SerializedName("owner_name")
    public String ownerName;

    @SerializedName("sec_owner_id")
    public String ownerSecUid;

    @SerializedName("owner_id")
    public String ownerUid;

    public final String getOwnerAvatarUrl() {
        return this.ownerAvatarUrl;
    }

    public final String getOwnerName() {
        return this.ownerName;
    }

    public final String getOwnerSecUid() {
        return this.ownerSecUid;
    }

    public final String getOwnerUid() {
        return this.ownerUid;
    }

    public final void setOwnerAvatarUrl(String str) {
        this.ownerAvatarUrl = str;
    }

    public final void setOwnerName(String str) {
        this.ownerName = str;
    }

    public final void setOwnerSecUid(String str) {
        this.ownerSecUid = str;
    }

    public final void setOwnerUid(String str) {
        this.ownerUid = str;
    }
}
