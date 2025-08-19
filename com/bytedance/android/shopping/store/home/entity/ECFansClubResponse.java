package com.bytedance.android.shopping.store.home.entity;

import X.C600180NZd;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes7.dex */
public final class ECFansClubResponse extends CommerceBaseResponse {

    @SerializedName("user_data")
    public final C600180NZd userData;

    public final C600180NZd getUserData() {
        return this.userData;
    }
}
