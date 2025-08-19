package com.ss.android.ugc.aweme.compliance.protection.antiaddiction.api;

import X.C0UY2;
import X.C1316650kG4;
import X.C1316910kGU;
import X.C1317660kHh;
import X.C1317950kIA;
import X.C1318070kIM;
import X.C1318850kJc;
import X.C399850FfI;
import X.C967050bAC;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes22.dex */
public final class AntiAddictionSettingsResponse extends BaseResponse {

    @SerializedName("rest_video_info")
    public final C399850FfI a;

    @SerializedName("sleep_video_info")
    public final C399850FfI b;

    @SerializedName("time_manage_info")
    public final C1316910kGU c;

    @SerializedName("activity_mask_aweme")
    public final AddictionMaskStructList d;

    @SerializedName("addiction_strategy")
    public final C1317660kHh e;

    @SerializedName("normal_mask_aweme")
    public final C1317950kIA f;

    @SerializedName("adapt_elderly_popup")
    public final C967050bAC g;

    @SerializedName("sidebar_bubble")
    public final C0UY2 h;

    @SerializedName("timing_close")
    public final C1318850kJc i;

    @SerializedName("addiction_uiconfig")
    public final C1316650kG4 j;

    @SerializedName("system_block_mask_control")
    public final List<C1318070kIM> k;

    public final AddictionMaskStructList LJJLIIIJLJLI() {
        return this.d;
    }

    public final C1317660kHh LJJLIIIJLLLLLLLZ() {
        return this.e;
    }

    public final C1316650kG4 LJJLIIJ() {
        return this.j;
    }

    public final C967050bAC LJJLJ() {
        return this.g;
    }

    public final C1317950kIA LJJLJLI() {
        return this.f;
    }

    public final C399850FfI LJJLL() {
        return this.a;
    }

    public final C0UY2 LJJZ() {
        return this.h;
    }

    public final C399850FfI LJJZZI() {
        return this.b;
    }

    public final List<C1318070kIM> LJJZZIII() {
        return this.k;
    }

    public final C1316910kGU LJLI() {
        return this.c;
    }

    public final C1318850kJc LJLIIL() {
        return this.i;
    }
}
