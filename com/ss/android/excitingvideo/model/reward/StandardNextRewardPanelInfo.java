package com.ss.android.excitingvideo.model.reward;

import X.C964120b5T;
import com.bytedance.android.ad.sdk.utils.JsonToStringAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes35.dex */
public final class StandardNextRewardPanelInfo {

    @SerializedName("is_reward_inexact")
    public boolean LIZ;

    @SerializedName("reward")
    public List<C964120b5T> LIZIZ;

    @SerializedName("modal_title_template")
    public String LIZJ;

    @SerializedName("modal_icon_url")
    public String LIZLLL;

    @SerializedName("modal_tip_template")
    public String LJ;

    @SerializedName("modal_confirm_button")
    public String LJFF;

    @SerializedName("modal_confirm_button_bubble")
    public String LJI;

    @SerializedName("modal_cancel_button")
    public String LJII;

    @SerializedName("modal_extra_config")
    @JsonAdapter(JsonToStringAdapter.class)
    public String LJIIIIZZ;

    public StandardNextRewardPanelInfo() {
        this(false, null, null, null, null, null, null, null, null);
    }

    public final void setModalTitleTemplate(String str) {
        this.LIZJ = str;
    }

    public StandardNextRewardPanelInfo(boolean z, List<C964120b5T> list, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.LIZ = z;
        this.LIZIZ = list;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = str5;
        this.LJII = str6;
        this.LJIIIIZZ = str7;
    }
}
