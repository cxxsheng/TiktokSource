package com.ss.android.excitingvideo.model.reward;

import X.C964120b5T;
import com.bytedance.android.ad.sdk.utils.JsonToStringAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes35.dex */
public final class StandardRewardInfo {

    @SerializedName("legacy_reward_info")
    public String LIZ;

    @SerializedName("is_reward_inexact")
    public boolean LIZIZ;

    @SerializedName("reward")
    public List<C964120b5T> LIZJ;

    @SerializedName("icon_type")
    public Integer LIZLLL;

    @SerializedName("close_icon_url")
    public String LJ;

    @SerializedName("unfinished_template")
    public String LJFF;

    @SerializedName("not_first_unfinished_template")
    public String LJI;

    @SerializedName("finished_template")
    public String LJII;

    @SerializedName("modal_title_template")
    public String LJIIIIZZ;

    @SerializedName("not_first_modal_title_template")
    public String LJIIIZ;

    @SerializedName("modal_icon_url")
    public String LJIIJ;

    @SerializedName("display_modal_close")
    public Boolean LJIIJJI;

    @SerializedName("modal_tip_template")
    public String LJIIL;

    @SerializedName("modal_confirm_button")
    public String LJIILIIL;

    @SerializedName("modal_confirm_button_bubble")
    public String LJIILJJIL;

    @SerializedName("modal_auxiliary_button")
    public String LJIILL;

    @SerializedName("modal_cancel_button")
    public String LJIILLIIL;

    @SerializedName("modal_extra_config")
    @JsonAdapter(JsonToStringAdapter.class)
    public String LJIIZILJ;

    public final List<C964120b5T> LIZ() {
        return this.LIZJ;
    }

    public StandardRewardInfo() {
        this(null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void setModalConfirmButton(String str) {
        this.LJIILIIL = str;
    }

    public final void setModalTitleTemplate(String str) {
        this.LJIIIIZZ = str;
    }

    public StandardRewardInfo(String str, boolean z, List<C964120b5T> list, Integer num, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Boolean bool, String str9, String str10, String str11, String str12, String str13, String str14) {
        this.LIZ = str;
        this.LIZIZ = z;
        this.LIZJ = list;
        this.LIZLLL = num;
        this.LJ = str2;
        this.LJFF = str3;
        this.LJI = str4;
        this.LJII = str5;
        this.LJIIIIZZ = str6;
        this.LJIIIZ = str7;
        this.LJIIJ = str8;
        this.LJIIJJI = bool;
        this.LJIIL = str9;
        this.LJIILIIL = str10;
        this.LJIILJJIL = str11;
        this.LJIILL = str12;
        this.LJIILLIIL = str13;
        this.LJIIZILJ = str14;
    }
}
