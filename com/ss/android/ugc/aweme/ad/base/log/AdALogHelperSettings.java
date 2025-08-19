package com.ss.android.ugc.aweme.ad.base.log;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("enable_ad_alog_instance")
/* loaded from: classes21.dex */
public final class AdALogHelperSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(400));

    @JvmStatic
    public static final void LIZ(Keva keva) {
        Intrinsics.checkNotNullParameter(keva, "keva");
        keva.storeBoolean("enable_ad_alog_instance", SettingsManager.getInstance().getBooleanValue("enable_ad_alog_instance", true));
    }
}
