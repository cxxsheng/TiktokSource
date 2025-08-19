package com.ss.android.ugc.aweme.poi.model;

import X.InterfaceC1331780keT;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;

/* loaded from: classes2.dex */
public class PoiAwemeList extends BaseResponse implements InterfaceC1331780keT {

    @SerializedName("self_pub_aweme_id")
    public String a;

    @SerializedName("aweme_list")
    public List<Aweme> b;

    @SerializedName("has_more")
    public int c;

    @SerializedName("cursor")
    public int d;

    @SerializedName("rid")
    public String e;

    @SerializedName("poi_info")
    public PoiStruct f;

    @SerializedName("remove_aweme_id")
    public String g;

    @Override // X.InterfaceC1331780keT
    public final String getRequestId() {
        return this.e;
    }

    @Override // X.InterfaceC1331780keT
    public final void setRequestId(String str) {
        this.e = str;
    }
}
