package com.ss.android.ugc.aweme.material.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes22.dex */
public final class MaterialListResponse extends BaseResponse {

    @SerializedName("material_list")
    public List<MaterialStruct> a;

    @SerializedName("cursor")
    public Long b;

    @SerializedName("material_type")
    public Long c;

    @SerializedName("can_show_top_search")
    public Boolean d;

    @SerializedName("top_search_word")
    public String e;

    @SerializedName("has_more")
    public Boolean f = Boolean.FALSE;

    public final Long LJJLIIIJLJLI() {
        return this.c;
    }

    public final Long getCursor() {
        return this.b;
    }

    public final Boolean getHasMore() {
        return this.f;
    }

    public final List<MaterialStruct> nw() {
        return this.a;
    }

    public final void LJJLIIIJLLLLLLLZ(List<MaterialStruct> list) {
        this.a = list;
    }

    public final void setHasMore(Boolean bool) {
        this.f = bool;
    }
}
