package com.bytedance.locallife.aweme.groupon.bizmodule.undertake.handler.subpage;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class SchemaConfig {

    @SerializedName("goods_detail")
    public final List<String> goodsDetailSchemas;

    @SerializedName("poi")
    public final List<String> poiSchemas;

    private Object[] getObjects() {
        return new Object[]{this.poiSchemas, this.goodsDetailSchemas};
    }

    public final SchemaConfig copy(List<String> poiSchemas, List<String> goodsDetailSchemas) {
        Intrinsics.checkNotNullParameter(poiSchemas, "poiSchemas");
        Intrinsics.checkNotNullParameter(goodsDetailSchemas, "goodsDetailSchemas");
        return new SchemaConfig(poiSchemas, goodsDetailSchemas);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SchemaConfig) {
            return CheckNpe.checkEqual(((SchemaConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SchemaConfig:%s,%s", getObjects());
    }

    public final List<String> getGoodsDetailSchemas() {
        return this.goodsDetailSchemas;
    }

    public final List<String> getPoiSchemas() {
        return this.poiSchemas;
    }

    public SchemaConfig() {
        this(CollectionsKt__CollectionsJVMKt.listOf("//poi/detail"), CollectionsKt__CollectionsJVMKt.listOf("//poi/goodsdetail"));
    }

    public SchemaConfig(List<String> poiSchemas, List<String> goodsDetailSchemas) {
        Intrinsics.checkNotNullParameter(poiSchemas, "poiSchemas");
        Intrinsics.checkNotNullParameter(goodsDetailSchemas, "goodsDetailSchemas");
        this.poiSchemas = poiSchemas;
        this.goodsDetailSchemas = goodsDetailSchemas;
    }
}
