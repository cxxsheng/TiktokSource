package com.ss.android.ugc.aweme.im.sdk.detail.model;

import X.C1708500uS5;
import X.C20431414qL;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes54.dex */
public final class FansGroupBadMemberResponse extends BaseResponse {

    @SerializedName("inactive_users")
    public List<C20431414qL> a;

    @SerializedName("spam_users")
    public List<C1708500uS5> b;

    @SerializedName("risk_users")
    public List<C20431414qL> c;

    @SerializedName("specified_members")
    public List<Object> d;

    @SerializedName("clean_tip")
    public String e;

    public final List<C20431414qL> LJJLIIIJLJLI() {
        return this.a;
    }

    public final List<C20431414qL> LJJLIIIJLLLLLLLZ() {
        return this.c;
    }

    public final List<C1708500uS5> LJJLIIJ() {
        return this.b;
    }
}
