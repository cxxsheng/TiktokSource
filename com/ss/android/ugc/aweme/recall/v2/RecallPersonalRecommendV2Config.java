package com.ss.android.ugc.aweme.recall.v2;

import X.C1297904vm;
import X.C1298104vo;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes23.dex */
public final class RecallPersonalRecommendV2Config {

    @SerializedName("recall_personal_recommend_popup_settings")
    public C1297904vm popupSettings = new C1297904vm();

    @SerializedName("recall_personal_recommend_notice_settings")
    public C1298104vo noticeSettings = new C1298104vo();

    public final C1298104vo getNoticeSettings() {
        return this.noticeSettings;
    }

    public final C1297904vm getPopupSettings() {
        return this.popupSettings;
    }

    public final void setNoticeSettings(C1298104vo c1298104vo) {
        this.noticeSettings = c1298104vo;
    }

    public final void setPopupSettings(C1297904vm c1297904vm) {
        this.popupSettings = c1297904vm;
    }
}
