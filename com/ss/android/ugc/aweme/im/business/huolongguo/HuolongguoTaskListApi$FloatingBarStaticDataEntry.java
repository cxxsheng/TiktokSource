package com.ss.android.ugc.aweme.im.business.huolongguo;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes.dex */
public final class HuolongguoTaskListApi$FloatingBarStaticDataEntry {

    @SerializedName("btn_text")
    public final String btnText;

    @SerializedName("expire_time")
    public final Long expireTime;

    @SerializedName("icon")
    public final String icon;

    @SerializedName("scheme")
    public final String scheme;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("title_normal")
    public final String titleNormal;

    @SerializedName("title_simple")
    public final String titleSimple;

    public final String getBtnText() {
        return this.btnText;
    }

    public final Long getExpireTime() {
        return this.expireTime;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getScheme() {
        return this.scheme;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTitleNormal() {
        return this.titleNormal;
    }

    public final String getTitleSimple() {
        return this.titleSimple;
    }

    public String toString() {
        return FormatExtensionKtKt.toJSONString(this);
    }
}
