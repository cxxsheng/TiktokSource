package com.ss.android.ugc.aweme.im.sdk.core;

import com.ss.android.ugc.aweme.im.abtest.ABIMBizAccountOtherFilterLight;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMRelationFilterLight;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes54.dex */
public final class IMUserPreloader {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZIZ(List list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(ImThreadManager.LJ()), null, null, new IMUserPreloader$preloadRecommendFriendInfoUsers$1(list, "TopOnlineLogic-onListRequestSuccess", null), 3, null);
    }

    @JvmStatic
    public static final void LIZ(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (!ABIMRelationFilterLight.LJ && !ABIMBizAccountOtherFilterLight.LJ) {
            List list = (List) ABIMRelationFilterLight.LJIIIIZZ.getValue();
            boolean z = !list.isEmpty();
            boolean zLIZLLL = ABIMBizAccountOtherFilterLight.LIZLLL();
            if (!z && !zLIZLLL) {
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(ImThreadManager.LJ()), null, null, new IMUserPreloader$initNegativeRelationAndBusinessIdCaches$1(z, zLIZLLL, source, list, null), 3, null);
        }
    }
}
