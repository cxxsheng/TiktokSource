package com.ss.android.ugc.aweme.payment.adcharge;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class PlayletDetailGuideUIConfig implements Serializable {

    @SerializedName("background")
    public UrlModel background;

    @SerializedName("buttons")
    public ArrayList<PlayletDetailGuideButton> buttons;

    @SerializedName("cover")
    public UrlModel cover;

    @SerializedName("sub_title")
    public String subTitle = "";

    public final UrlModel getBackground() {
        return this.background;
    }

    public final ArrayList<PlayletDetailGuideButton> getButtons() {
        return this.buttons;
    }

    public final UrlModel getCover() {
        return this.cover;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final void setBackground(UrlModel urlModel) {
        this.background = urlModel;
    }

    public final void setButtons(ArrayList<PlayletDetailGuideButton> arrayList) {
        this.buttons = arrayList;
    }

    public final void setCover(UrlModel urlModel) {
        this.cover = urlModel;
    }

    public final void setSubTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.subTitle = str;
    }
}
