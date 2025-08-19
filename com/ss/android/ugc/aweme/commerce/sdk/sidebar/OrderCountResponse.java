package com.ss.android.ugc.aweme.commerce.sdk.sidebar;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.commerce.model.CommerceBaseResponse;

/* loaded from: classes42.dex */
public final class OrderCountResponse extends CommerceBaseResponse {

    @SerializedName("show_count_desc")
    public String a;

    @SerializedName("update_send_id")
    public String b;

    @SerializedName("show_icon_tag")
    public boolean c;

    @SerializedName("update_time")
    public Long d;

    @SerializedName("order_list_schema")
    public String e;

    @SerializedName("tab_id")
    public Long f;

    @SerializedName("bubble_msg")
    public String g;

    public final String LIZ() {
        return this.g;
    }

    public final String LIZIZ() {
        return this.e;
    }

    public final String LIZJ() {
        return this.a;
    }

    public final boolean LIZLLL() {
        return this.c;
    }

    public final Long LJ() {
        return this.f;
    }
}
