package com.bytedance.dux.window.mob;

import com.GlobalProxyLancet;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes45.dex */
public final class DuxWindowConfigMobHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String viewStr, String listenerStr) {
        Intrinsics.checkNotNullParameter(viewStr, "viewStr");
        Intrinsics.checkNotNullParameter(listenerStr, "listenerStr");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new DuxWindowConfigMobHelper$mobUpdateViewBreakPointFrequent$1(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("view", viewStr), TuplesKt.to("listeners", listenerStr)), null), 2, null);
    }
}
