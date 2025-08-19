package com.ss.android.ugc.aweme.im.sdk.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes31.dex */
public final class Data implements Serializable {

    @SerializedName("is_member")
    public boolean isMemberShip;

    public final boolean isMemberShip() {
        return this.isMemberShip;
    }

    public final void setMemberShip(boolean z) {
        this.isMemberShip = z;
    }
}
