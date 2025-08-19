package com.bytedance.android.shopping.store.slicecard.dto;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ShopSliceItemConfig implements Serializable {

    @SerializedName("templates")
    public List<SliceTemplate> templates = CollectionsKt__CollectionsKt.emptyList();

    public final List<SliceTemplate> getTemplates() {
        return this.templates;
    }

    public final void setTemplates(List<SliceTemplate> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.templates = list;
    }
}
