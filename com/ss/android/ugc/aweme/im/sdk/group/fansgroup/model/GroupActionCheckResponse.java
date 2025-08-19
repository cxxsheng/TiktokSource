package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model;

import X.C097D;
import X.C1833130xh6;
import X.C562720LvP;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes31.dex */
public final class GroupActionCheckResponse extends BaseResponse implements C097D {

    @SerializedName("can_action")
    public Integer a;

    @SerializedName("prompt_info")
    public C562720LvP b;

    @SerializedName("fans_group_create_info")
    public C1833130xh6 c;

    @SerializedName("public_group_create_info")
    public PublicGroupCreateInfo d;

    public final Integer LJJLIIIJLJLI() {
        return this.a;
    }

    public final C1833130xh6 LJJLIIIJLLLLLLLZ() {
        return this.c;
    }

    public final PublicGroupCreateInfo LJJLIIJ() {
        return this.d;
    }

    public final C562720LvP LJJLJ() {
        return this.b;
    }

    public final void LJJLJLI(Integer num) {
        this.a = num;
    }
}
