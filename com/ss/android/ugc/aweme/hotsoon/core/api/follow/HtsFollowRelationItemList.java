package com.ss.android.ugc.aweme.hotsoon.core.api.follow;

import X.C194769111w;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.profile.model.User;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* loaded from: classes33.dex */
public class HtsFollowRelationItemList {

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public C194769111w extra;

    @SerializedName("data")
    public List<User> items;

    @SerializedName("status_code")
    public int statusCode = -1;

    public C194769111w getExtra() {
        return this.extra;
    }

    public List<User> getItems() {
        return this.items;
    }

    public int getStatusCode() {
        return this.statusCode;
    }

    public void setExtra(C194769111w c194769111w) {
        this.extra = c194769111w;
    }

    public void setItems(List<User> list) {
        this.items = list;
    }

    public void setStatusCode(int i) {
        this.statusCode = i;
    }
}
