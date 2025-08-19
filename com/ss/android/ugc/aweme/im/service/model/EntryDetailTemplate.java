package com.ss.android.ugc.aweme.im.service.model;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes6.dex */
public final class EntryDetailTemplate implements Serializable {

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Extra extra;

    @SerializedName("key")
    public Integer key;

    @SerializedName("name")
    public String name;

    public final Extra getExtra() {
        return this.extra;
    }

    public final Integer getKey() {
        return this.key;
    }

    public final String getName() {
        return this.name;
    }

    public final void setExtra(Extra extra) {
        this.extra = extra;
    }

    public final void setKey(Integer num) {
        this.key = num;
    }

    public final void setName(String str) {
        this.name = str;
    }
}
