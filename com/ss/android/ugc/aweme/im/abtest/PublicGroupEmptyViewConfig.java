package com.ss.android.ugc.aweme.im.abtest;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes31.dex */
public final class PublicGroupEmptyViewConfig implements Serializable {

    @SerializedName("des")
    public String des;

    @SerializedName("list")
    public List<PublicGroupEmptyViewDetail> list;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public final String getDes() {
        return this.des;
    }

    public final List<PublicGroupEmptyViewDetail> getList() {
        return this.list;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setDes(String str) {
        this.des = str;
    }

    public final void setList(List<PublicGroupEmptyViewDetail> list) {
        this.list = list;
    }

    public final void setTitle(String str) {
        this.title = str;
    }
}
