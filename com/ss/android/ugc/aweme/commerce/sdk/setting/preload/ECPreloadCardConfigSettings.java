package com.ss.android.ugc.aweme.commerce.sdk.setting.preload;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("ec_native_mall_preload_card_config")
/* loaded from: classes7.dex */
public final class ECPreloadCardConfigSettings {
    public static final ECPreloadCardConfigSettings LIZ = new ECPreloadCardConfigSettings();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((ECPreloadCardConfigSettings$setting$2) new Function0<ECPreloadCardConfig>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.setting.preload.ECPreloadCardConfigSettings$setting$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ECPreloadCardConfig invoke() {
            SettingsManager settingsManager = SettingsManager.getInstance();
            ECPreloadCardConfigSettings eCPreloadCardConfigSettings = ECPreloadCardConfigSettings.LIZ;
            return (ECPreloadCardConfig) settingsManager.getValueSafely("ec_native_mall_preload_card_config", ECPreloadCardConfig.class, null);
        }
    });
}
