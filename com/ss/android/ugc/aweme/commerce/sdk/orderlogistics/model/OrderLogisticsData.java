package com.ss.android.ugc.aweme.commerce.sdk.orderlogistics.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.commerce.model.CommerceBaseResponse;

/* loaded from: classes42.dex */
public final class OrderLogisticsData extends CommerceBaseResponse {

    @SerializedName("update_send_id")
    public String a;

    @SerializedName("update_time")
    public Long b;

    @SerializedName("show_count_desc")
    public String c;

    @SerializedName("show_icon_tag")
    public boolean d;

    @SerializedName("order_list_schema")
    public String e;

    @SerializedName("tab_id")
    public int f;

    @SerializedName("bubble_msg")
    public String g;

    public final void LJI() {
        this.d = false;
    }

    public final String LIZ() {
        return this.e;
    }

    public final String LIZIZ() {
        return this.c;
    }

    public final boolean LIZJ() {
        return this.d;
    }

    public final String LIZLLL() {
        return this.a;
    }

    public final Long LJ() {
        return this.b;
    }

    public final void LJFF(String str) {
        this.c = str;
    }

    public final void LJII(String str) {
        this.a = str;
    }
}
