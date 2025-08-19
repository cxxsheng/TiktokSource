package com.ss.android.ugc.aweme.life_service.im.settings;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class ImLynxSchemaConfig {

    @SerializedName("lynx_schema_map")
    public Map<String, ImLynxSchemaConfigItem> LIZ;

    public final Map<String, ImLynxSchemaConfigItem> getLynxSchemaMap() {
        return this.LIZ;
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ImLynxSchemaConfig:%s", this.LIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ImLynxSchemaConfig() {
        this(MapsKt__MapsKt.mapOf(TuplesKt.to("card.local_life_goods", new ImLynxSchemaConfigItem("aweme://lynxview/?surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Flsim%2Fdouyin%2Flynx%2Fls_im%2Fcustomer_service%2Fmessage_card%2Fgoods_card%2Ftemplate.js&channel=ls_im&bundle=customer_service/message_card/goods_card/template.js&dynamic=3&thread_strategy=2&is_preserve=1", 0, 112.0f, 300.0f, 80.0f, 0.0f)), TuplesKt.to("card.local_life_order", new ImLynxSchemaConfigItem("aweme://lynxview/?surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Flsim%2Fdouyin%2Flynx%2Fls_im%2Fcustomer_service%2Fmessage_card%2Forder_card%2Ftemplate.js&channel=ls_im&bundle=customer_service/message_card/order_card/template.js&dynamic=3&thread_strategy=2&is_preserve=1", 0, 112.0f, 300.0f, 129.5f, 0.0f))));
        LsImLynxSchemaSetting lsImLynxSchemaSetting = LsImLynxSchemaSetting.INSTANCE;
        lsImLynxSchemaSetting.getClass();
        lsImLynxSchemaSetting.getClass();
    }

    public ImLynxSchemaConfig(Map<String, ImLynxSchemaConfigItem> lynxSchemaMap) {
        Intrinsics.checkNotNullParameter(lynxSchemaMap, "lynxSchemaMap");
        this.LIZ = lynxSchemaMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImLynxSchemaConfig)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((ImLynxSchemaConfig) obj).LIZ}, new Object[]{this.LIZ});
    }
}
