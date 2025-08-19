package com.ss.android.ugc.aweme.im.picker.business.datasource;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.abtest.IMShareGetConvSyncExp;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes45.dex */
public final class DataSourceIntegrityChecker {
    public static HashMap<String, List<Long>> LIZ;

    public static void LIZ(Function2 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (IMShareGetConvSyncExp.LIZ()) {
            if (LIZ == null) {
                LIZ = new HashMap<>();
            }
            HashMap<String, List<Long>> map = LIZ;
            if (map != null) {
                map.clear();
            }
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new DataSourceIntegrityChecker$launch$2(block, null), 2, null);
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new DataSourceIntegrityChecker$launch$1(block, null), 2, null);
    }
}
