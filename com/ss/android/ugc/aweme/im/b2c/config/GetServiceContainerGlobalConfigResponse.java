package com.ss.android.ugc.aweme.im.b2c.config;

import X.C1750680vY7;
import X.C1864280yVL;
import X.C1864780yW9;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes29.dex */
public final class GetServiceContainerGlobalConfigResponse extends BaseResponse {

    @SerializedName("msg_tab_style")
    public final int a;

    @SerializedName("upgrade_pop_up_info")
    public final C1750680vY7 b;

    @SerializedName("top_left_corner_menu_list")
    public final List<C1864280yVL> c;

    @SerializedName("expired_time")
    public final long d = 24;

    @SerializedName("msg_tab_info_list")
    public final List<C1864780yW9> e;

    public final long LJJLIIIJLJLI() {
        return this.d;
    }

    public final List<C1864780yW9> LJJLIIIJLLLLLLLZ() {
        return this.e;
    }

    public final int LJJLIIJ() {
        return this.a;
    }

    public final List<C1864280yVL> LJJLJ() {
        return this.c;
    }

    public final C1750680vY7 LJJLJLI() {
        return this.b;
    }
}
