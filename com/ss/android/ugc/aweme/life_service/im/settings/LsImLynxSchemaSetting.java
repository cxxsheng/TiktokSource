package com.ss.android.ugc.aweme.life_service.im.settings;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@SettingsKey("poi_im_lynx_schema_setting")
/* loaded from: classes17.dex */
public final class LsImLynxSchemaSetting {
    public static final LsImLynxSchemaSetting INSTANCE = new LsImLynxSchemaSetting();

    @Group(isDefault = true, value = "本地生活IM默认内置Lynx Schema")
    public static final ImLynxSchemaConfig LIZ;
    public static final int LIZIZ;
    public static final Lazy LIZJ;

    public final int getENABLE() {
        return LIZIZ;
    }

    public final ImLynxSchemaConfig getConfig() {
        return (ImLynxSchemaConfig) LIZJ.getValue();
    }

    static {
        LsImLynxSchemaSetting lsImLynxSchemaSetting = INSTANCE;
        lsImLynxSchemaSetting.getClass();
        lsImLynxSchemaSetting.getClass();
        LIZ = new ImLynxSchemaConfig(MapsKt__MapsKt.mapOf(TuplesKt.to("card.local_life_goods", new ImLynxSchemaConfigItem("aweme://lynxview/?surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Flsim%2Fdouyin%2Flynx%2Fls_im%2Fcustomer_service%2Fmessage_card%2Fgoods_card%2Ftemplate.js&channel=ls_im&bundle=customer_service/message_card/goods_card/template.js&dynamic=3&thread_strategy=2&is_preserve=1", 0, 112.0f, 300.0f, 80.0f, 0.0f)), TuplesKt.to("card.local_life_order", new ImLynxSchemaConfigItem("aweme://lynxview/?surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Flsim%2Fdouyin%2Flynx%2Fls_im%2Fcustomer_service%2Fmessage_card%2Forder_card%2Ftemplate.js&channel=ls_im&bundle=customer_service/message_card/order_card/template.js&dynamic=3&thread_strategy=2&is_preserve=1", 0, 112.0f, 300.0f, 129.5f, 0.0f))));
        LIZIZ = 1;
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(738));
    }
}
