package com.ss.android.ugc.aweme.im.sdk.chat.media.mango;

import X.C503960Jip;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes5.dex */
public final class EffectPanelData implements Serializable {
    public final transient Boolean a;

    @SerializedName("effect_list")
    public final List<C503960Jip> effectList;

    @SerializedName("panel_title")
    public final String panelTitle;

    @SerializedName("background_pic")
    public final UrlModel topBackground;

    public final List<C503960Jip> getEffectList() {
        return this.effectList;
    }

    public final Boolean getFromNet() {
        return this.a;
    }

    public final String getPanelTitle() {
        return this.panelTitle;
    }

    public final UrlModel getTopBackground() {
        return this.topBackground;
    }

    public EffectPanelData() {
        this(null, null, null, null);
    }

    public EffectPanelData(List<C503960Jip> list, String str, UrlModel urlModel, Boolean bool) {
        this.effectList = list;
        this.panelTitle = str;
        this.topBackground = urlModel;
        this.a = bool;
    }
}
