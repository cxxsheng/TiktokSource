package com.ss.android.ugc.aweme.lvideo.theater.model;

import X.InterfaceC2383809Fp;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes45.dex */
public class TitleBlockBeanInfo implements InterfaceC2383809Fp {

    @SerializedName("block_id")
    public String blockId;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public final String getBlockId() {
        return this.blockId;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setBlockId(String str) {
        this.blockId = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }
}
