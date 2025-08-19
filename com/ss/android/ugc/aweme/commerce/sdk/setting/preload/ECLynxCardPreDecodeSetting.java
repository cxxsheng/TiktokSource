package com.ss.android.ugc.aweme.commerce.sdk.setting.preload;

import X.C01KY;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("ec_mall_async_decode_config")
/* loaded from: classes.dex */
public final class ECLynxCardPreDecodeSetting {
    public static final ECLynxCardPreDecodeSetting LIZ = new ECLynxCardPreDecodeSetting();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((ECLynxCardPreDecodeSetting$setting$2) new Function0<C01KY>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.setting.preload.ECLynxCardPreDecodeSetting$setting$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C01KY invoke() {
            SettingsManager settingsManager = SettingsManager.getInstance();
            ECLynxCardPreDecodeSetting eCLynxCardPreDecodeSetting = ECLynxCardPreDecodeSetting.LIZ;
            return (C01KY) settingsManager.getValueSafely("ec_mall_async_decode_config", C01KY.class, null);
        }
    });
}
