package com.ss.android.ugc.aweme.qrcode.data;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes45.dex */
public final class AvatarInfo implements Serializable {

    @SerializedName("avatarThumb")
    public UrlModel avatarThumb;

    @SerializedName("avatar_bg_color")
    public String bgColor;

    @SerializedName("avatar_qr_color")
    public String qrColor;

    public final UrlModel getAvatarThumb() {
        return this.avatarThumb;
    }

    public final String getBgColor() {
        return this.bgColor;
    }

    public final String getQrColor() {
        return this.qrColor;
    }

    public final boolean isColorValid() {
        boolean z;
        String str = this.bgColor;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    public final Pair<String, String> getColorPair() {
        String str = this.bgColor;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String str3 = this.qrColor;
        if (str3 != null) {
            str2 = str3;
        }
        return TuplesKt.to(str, str2);
    }

    public final void setAvatarThumb(UrlModel urlModel) {
        this.avatarThumb = urlModel;
    }

    public final void setBgColor(String str) {
        this.bgColor = str;
    }

    public final void setQrColor(String str) {
        this.qrColor = str;
    }
}
