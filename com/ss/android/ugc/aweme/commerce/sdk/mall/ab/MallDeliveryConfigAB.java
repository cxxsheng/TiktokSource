package com.ss.android.ugc.aweme.commerce.sdk.mall.ab;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.google.gson.JsonObject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("mall_delivery_config")
/* loaded from: classes.dex */
public final class MallDeliveryConfigAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((MallDeliveryConfigAB$config$2) new Function0<MallDeliveryConfig>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.mall.ab.MallDeliveryConfigAB$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ MallDeliveryConfig invoke() {
            ABManager aBManager = ABManager.getInstance();
            Lazy lazy = MallDeliveryConfigAB.LIZ;
            return (MallDeliveryConfig) aBManager.getValueSafely(true, "mall_delivery_config", 31744, MallDeliveryConfig.class, null);
        }
    });

    public static JsonObject LIZ(String str) {
        JsonObject mallDeliveryEnableChannels;
        MallDeliveryConfig mallDeliveryConfig = (MallDeliveryConfig) LIZ.getValue();
        if (mallDeliveryConfig != null && (mallDeliveryEnableChannels = mallDeliveryConfig.getMallDeliveryEnableChannels()) != null) {
            return mallDeliveryEnableChannels.getAsJsonObject(str);
        }
        return null;
    }
}
