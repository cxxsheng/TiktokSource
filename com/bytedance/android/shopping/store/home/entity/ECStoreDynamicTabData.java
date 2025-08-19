package com.bytedance.android.shopping.store.home.entity;

import com.bytedance.android.shopping.store.hybrid.entity.ComponentsWrapper;
import com.bytedance.android.shopping.store.moments.dto.HybridListDTO;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes7.dex */
public final class ECStoreDynamicTabData implements Serializable {

    @SerializedName("block")
    public JsonObject block;

    @SerializedName("components")
    public List<? extends HashMap<String, Object>> components;

    @SerializedName("cursor")
    public long cursor;

    @SerializedName("has_more")
    public boolean hasMore;

    @SerializedName("hybrid_list")
    public HybridListDTO hybridList;

    @SerializedName("raw")
    public String raw;

    public final JsonObject getBlock() {
        return this.block;
    }

    public final List<HashMap<String, Object>> getComponents() {
        return this.components;
    }

    public final long getCursor() {
        return this.cursor;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final HybridListDTO getHybridList() {
        return this.hybridList;
    }

    public final String getRaw() {
        return this.raw;
    }

    public final boolean containsHybridTabData() {
        String str;
        if (new ComponentsWrapper(this.components, this.block).hasComponents() || ((str = this.raw) != null && !StringsKt__StringsKt.isBlank(str) && !Intrinsics.areEqual(this.raw, "{}"))) {
            return true;
        }
        return false;
    }

    public final void setBlock(JsonObject jsonObject) {
        this.block = jsonObject;
    }

    public final void setComponents(List<? extends HashMap<String, Object>> list) {
        this.components = list;
    }

    public final void setCursor(long j) {
        this.cursor = j;
    }

    public final void setHasMore(boolean z) {
        this.hasMore = z;
    }

    public final void setHybridList(HybridListDTO hybridListDTO) {
        this.hybridList = hybridListDTO;
    }

    public final void setRaw(String str) {
        this.raw = str;
    }
}
