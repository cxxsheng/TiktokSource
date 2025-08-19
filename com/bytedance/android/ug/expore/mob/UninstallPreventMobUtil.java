package com.bytedance.android.ug.expore.mob;

import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes3.dex */
public final class UninstallPreventMobUtil {
    public static void LIZIZ(String showType) {
        Intrinsics.checkNotNullParameter(showType, "showType");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new UninstallPreventMobUtil$cleanRemindShow$1(showType, null), 2, null);
    }

    public static void LIZ(String showType, String target) {
        Intrinsics.checkNotNullParameter(showType, "showType");
        Intrinsics.checkNotNullParameter(target, "target");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new UninstallPreventMobUtil$cleanRemindClick$1(showType, target, null), 2, null);
    }
}
