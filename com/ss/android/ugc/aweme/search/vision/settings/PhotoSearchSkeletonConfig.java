package com.ss.android.ugc.aweme.search.vision.settings;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes10.dex */
public final class PhotoSearchSkeletonConfig {

    /* renamed from: double, reason: not valid java name */
    @SerializedName("double")
    public List<String> f53double = CollectionsKt__CollectionsKt.mutableListOf("ecom_photo_search_product_detail_screen_shot");

    @SerializedName("single")
    public List<String> single = new ArrayList();

    public final List<String> getDouble() {
        return this.f53double;
    }

    public final List<String> getSingle() {
        return this.single;
    }

    public final void setDouble(List<String> list) {
        this.f53double = list;
    }

    public final void setSingle(List<String> list) {
        this.single = list;
    }
}
