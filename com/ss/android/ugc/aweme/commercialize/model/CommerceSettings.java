package com.ss.android.ugc.aweme.commercialize.model;

import X.C1289650jYW;
import X.C368270EPe;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes2.dex */
public class CommerceSettings extends BaseResponse {

    @SerializedName("aweme_post_ad")
    public C368270EPe a;

    @SerializedName("hot_search_ad")
    public C368270EPe b;

    @SerializedName("music_list_ads")
    public C1289650jYW[] c;

    @SerializedName("douplus_toast")
    public DouplusToastStruct d;

    @SerializedName("douplus_native_scene_switch")
    public boolean e;

    @SerializedName("douplus_native_scene_period")
    public int f;
}
