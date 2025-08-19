package com.ss.android.ugc.aweme.legoImp.task;

import X.C1275730jC4;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@SettingsKey("ttwebview_sdk_settings")
/* loaded from: classes21.dex */
public final class TTWebViewSettingsConfig {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1242));

    @Group(isDefault = true, value = "默认不调整")
    public static final C1275730jC4 LIZIZ = new C1275730jC4(1);
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1243));

    public static void LIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1275730jC4 c1275730jC4 = LIZIZ;
        C1275730jC4 c1275730jC42 = (C1275730jC4) settingsManager.getValueSafely("ttwebview_sdk_settings", C1275730jC4.class, c1275730jC4);
        if (c1275730jC42 != null) {
            c1275730jC4 = c1275730jC42;
        }
        ((Keva) LIZ.getValue()).storeInt("pull_settings_active", c1275730jC4.LIZ());
    }
}
