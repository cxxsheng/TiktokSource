package com.ss.android.ugc.aweme.share.command;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes17.dex */
public final class BackPack implements Serializable {

    @SerializedName("imgurl")
    public List<String> imageurl = new ArrayList();

    @SerializedName("room_type")
    public int roomType;

    @SerializedName("sub_title")
    public String subTitle;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public final List<String> getImageurl() {
        return this.imageurl;
    }

    public final int getRoomType() {
        return this.roomType;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setImageurl(List<String> list) {
        this.imageurl = list;
    }

    public final void setRoomType(int i) {
        this.roomType = i;
    }

    public final void setSubTitle(String str) {
        this.subTitle = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }
}
