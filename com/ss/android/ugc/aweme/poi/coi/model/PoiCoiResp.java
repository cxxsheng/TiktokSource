package com.ss.android.ugc.aweme.poi.coi.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes38.dex */
public final class PoiCoiResp extends BaseResponse {

    @SerializedName("poi_items")
    public List<RelationPoiCommonItem> a;

    @SerializedName("current_poi_item")
    public final RelationPoiCommonItem b;

    @SerializedName("divide_line_desc")
    public final String c;

    @SerializedName("next_cursor")
    public Long d;

    @SerializedName("has_more")
    public int e;

    @SerializedName("display_style")
    public final int f;

    public final RelationPoiCommonItem LJJLIIIJLJLI() {
        return this.b;
    }

    public final String LJJLIIIJLLLLLLLZ() {
        return this.c;
    }

    public final List<RelationPoiCommonItem> LJJLIIJ() {
        return this.a;
    }

    public final int getHasMore() {
        return this.e;
    }

    public final Long getNextCursor() {
        return this.d;
    }

    public PoiCoiResp() {
        this(new ArrayList(), null, null, 0L, 0, 0);
    }

    public final void LJJLJ(List<RelationPoiCommonItem> list) {
        this.a = list;
    }

    public final void setHasMore(int i) {
        this.e = i;
    }

    public final void setNextCursor(Long l) {
        this.d = l;
    }

    public PoiCoiResp(List<RelationPoiCommonItem> list, RelationPoiCommonItem relationPoiCommonItem, String str, Long l, int i, int i2) {
        this.a = list;
        this.b = relationPoiCommonItem;
        this.c = str;
        this.d = l;
        this.e = i;
        this.f = i2;
    }
}
