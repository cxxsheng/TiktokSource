package com.ss.android.ugc.aweme.search.mob;

import X.C1167910gOA;
import X.C1IUN;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchMiddlePageClickMobEvent extends BaseSearchMobEvent<SearchMiddlePageClickMobEvent> {
    public SearchMiddlePageClickMobEvent() {
        super("search_middle_page_click");
    }

    public final void LJLJL() {
        SearchEnterParam searchEnterParamLLIIIILZ = C1IUN.LIZJ.LLIIIILZ();
        if (searchEnterParamLLIIIILZ != null) {
            LJJLIIIJJI(searchEnterParamLLIIIILZ.getSpuId());
            LJJJLL(searchEnterParamLLIIIILZ.getEnterFromSecond());
            try {
                Map<String, String> mapLIZIZ = C1167910gOA.LIZIZ(searchEnterParamLLIIIILZ);
                if (mapLIZIZ != null) {
                    for (Map.Entry entry : ((LinkedHashMap) mapLIZIZ).entrySet()) {
                        String str = (String) entry.getKey();
                        String str2 = (String) entry.getValue();
                        str2.toString();
                        LIZLLL(str, str2);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.mob.sea209", "apcom42p", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent");
    }
}
