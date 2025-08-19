package com.ss.android.ugc.aweme.commercialize.setting;

import X.C1009940cHN;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey("ad_power_log_settings")
/* loaded from: classes17.dex */
public final class AdPowerLogSettings {

    @Group(isDefault = true, value = "关闭")
    public static final C1009940cHN LIZ = new C1009940cHN(false, false, new String[]{"show", "othershow", "realtime_click", "break"});
    public static final Lazy LIZIZ;

    static {
        new C1009940cHN(true, true, new String[]{"show", "othershow", "realtime_click", "break"});
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(424));
    }
}
