package com.ss.android.ugc.aweme.bizmodule.diamond.api;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes17.dex */
public final class ExtraInfoStruct implements Serializable {

    @SerializedName("card_type_list")
    public final List<Integer> cardList;

    @SerializedName("animation_icon_list")
    public final List<UrlModel> iconList;

    @SerializedName("permanent_display")
    public final int permanentDisplay;

    public final List<Integer> getCardList() {
        return this.cardList;
    }

    public final List<UrlModel> getIconList() {
        return this.iconList;
    }

    public final int getPermanentDisplay() {
        return this.permanentDisplay;
    }
}
