package com.ss.android.ugc.aweme.im.service.model.incentivechat;

import X.C1856090yI8;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class RelationIdentity implements Serializable {
    public static final C1856090yI8 Companion = new Object() { // from class: X.0yI8
    };

    @SerializedName("identity_id")
    public String identityId;

    @SerializedName("interaction_type")
    public int interactionType;

    @SerializedName("invite_type")
    public int inviteType;

    @SerializedName("last_update_time")
    public long lastUpdateTime;

    public final String getIdentityId() {
        return this.identityId;
    }

    public final int getInteractionType() {
        return this.interactionType;
    }

    public final int getInviteType() {
        return this.inviteType;
    }

    public final long getLastUpdateTime() {
        return this.lastUpdateTime;
    }

    public int hashCode() {
        int iHashCode;
        String str = this.identityId;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = ((((iHashCode * 31) + this.interactionType) * 31) + this.inviteType) * 31;
        long j = this.lastUpdateTime;
        return i + ((int) (j ^ (j >>> 32)));
    }

    public final void setIdentityId(String str) {
        this.identityId = str;
    }

    public final void setInteractionType(int i) {
        this.interactionType = i;
    }

    public final void setInviteType(int i) {
        this.inviteType = i;
    }

    public final void setLastUpdateTime(long j) {
        this.lastUpdateTime = j;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RelationIdentity)) {
            return false;
        }
        RelationIdentity relationIdentity = (RelationIdentity) obj;
        if (Intrinsics.areEqual(this.identityId, relationIdentity.identityId) && this.interactionType == relationIdentity.interactionType && this.inviteType == relationIdentity.inviteType && this.lastUpdateTime == relationIdentity.lastUpdateTime) {
            return true;
        }
        return false;
    }
}
