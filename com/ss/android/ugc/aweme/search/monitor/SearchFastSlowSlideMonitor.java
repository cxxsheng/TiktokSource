package com.ss.android.ugc.aweme.search.monitor;

import X.C0Z9M;
import X.C0ZHL;
import X.C1178580gfN;
import X.C1213360hZT;
import X.C515150K2c;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.aweme.smart_client_api.SmartClientManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam;
import com.ss.android.ugc.aweme.search.monitor.experiment.SearchFastSlowSlideAB;
import kotlin.jvm.internal.ALambdaS494S0200000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class SearchFastSlowSlideMonitor {
    public static final /* synthetic */ int LJI = 0;
    public float LIZ;
    public float LIZIZ;
    public long LIZJ;
    public int LIZLLL;
    public long LJ;
    public long LJFF;

    public final void LIZ() {
        if (this.LJ == 0) {
            return;
        }
        this.LJFF += System.currentTimeMillis() - this.LJ;
        this.LJ = 0L;
    }

    public final void LIZJ(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        SearchIntermediateViewModel.Companion companion = SearchIntermediateViewModel.Companion;
        FragmentActivity fragmentActivity = moduleContext.LIZJ;
        companion.getClass();
        SearchIntermediateViewModel.Companion.LIZIZ(fragmentActivity).yl1().observe(moduleContext.LIZIZ, new C515150K2c(new ALambdaS494S0200000_21(moduleContext, this, 61)));
    }

    public static void LIZIZ(SearchFastSlowSlideMonitor searchFastSlowSlideMonitor, Integer num, Boolean bool, Integer num2, int i) {
        String str;
        long jCurrentTimeMillis;
        String str2;
        String str3;
        String str4;
        SearchCommonMobParam searchCommonMobParamLIZ;
        String str5;
        SearchCommonMobParam searchCommonMobParamLIZ2;
        SearchCommonMobParam searchCommonMobParamLIZ3;
        SearchCommonMobParam searchCommonMobParamLIZ4;
        Boolean bool2 = bool;
        Integer num3 = null;
        if ((i & 1) != 0) {
            num = null;
        }
        if ((i & 2) != 0) {
            bool2 = null;
        }
        if ((i & 4) == 0) {
            num3 = num2;
        }
        searchFastSlowSlideMonitor.getClass();
        if (SearchFastSlowSlideAB.LIZ()) {
            C1178580gfN c1178580gfN = C1178580gfN.LIZ;
            ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = c1178580gfN.LIZ();
            String str6 = "";
            if (iSearchCommonMobParamProviderLIZ == null || (searchCommonMobParamLIZ4 = iSearchCommonMobParamProviderLIZ.LIZ()) == null || (str = searchCommonMobParamLIZ4.LJ) == null) {
                str = "";
            }
            if (C0Z9M.LIZ(str) && num != null) {
                if (num.intValue() == 0 || (num.intValue() == 1 && Intrinsics.areEqual(bool2, Boolean.TRUE))) {
                    long j = searchFastSlowSlideMonitor.LJFF;
                    searchFastSlowSlideMonitor.LJFF = 0L;
                    if (searchFastSlowSlideMonitor.LIZJ != 0) {
                        jCurrentTimeMillis = (System.currentTimeMillis() - searchFastSlowSlideMonitor.LIZJ) - j;
                    } else {
                        jCurrentTimeMillis = 0;
                    }
                    if (num3 != null && num3.intValue() == 1) {
                        str2 = "";
                    } else {
                        float f = searchFastSlowSlideMonitor.LIZ + searchFastSlowSlideMonitor.LIZIZ;
                        if (f <= 0.0f && f < 0.0f) {
                            str2 = "up";
                        } else {
                            str2 = "down";
                        }
                    }
                    float fAbs = Math.abs(searchFastSlowSlideMonitor.LIZ);
                    long jAbs = Math.abs(0L);
                    float fAbs2 = Math.abs(searchFastSlowSlideMonitor.LIZIZ);
                    long jAbs2 = Math.abs(0L);
                    ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ2 = c1178580gfN.LIZ();
                    if (iSearchCommonMobParamProviderLIZ2 == null || (searchCommonMobParamLIZ3 = iSearchCommonMobParamProviderLIZ2.LIZ()) == null || (str3 = searchCommonMobParamLIZ3.LIZ) == null) {
                        str3 = "";
                    }
                    ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ3 = c1178580gfN.LIZ();
                    if (iSearchCommonMobParamProviderLIZ3 == null || (searchCommonMobParamLIZ2 = iSearchCommonMobParamProviderLIZ3.LIZ()) == null || (str4 = searchCommonMobParamLIZ2.LIZIZ) == null) {
                        str4 = "";
                    }
                    long jAbs3 = Math.abs(jCurrentTimeMillis);
                    ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ4 = c1178580gfN.LIZ();
                    if (iSearchCommonMobParamProviderLIZ4 != null && (searchCommonMobParamLIZ = iSearchCommonMobParamProviderLIZ4.LIZ()) != null && (str5 = searchCommonMobParamLIZ.LJ) != null) {
                        str6 = str5;
                    }
                    C1213360hZT c1213360hZT = new C1213360hZT(str2, fAbs, jAbs, fAbs2, jAbs2, str3, str4, jAbs3, str6, Math.abs(searchFastSlowSlideMonitor.LIZLLL));
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.putOpt("direction", c1213360hZT.LIZ);
                        jSONObject.putOpt("drag_start_ts", 0L);
                        jSONObject.putOpt("drag_distance", Float.valueOf(c1213360hZT.LIZJ));
                        jSONObject.putOpt("drag_duration", Long.valueOf(c1213360hZT.LIZLLL));
                        jSONObject.putOpt("drag_speed", Float.valueOf(c1213360hZT.LJIILIIL));
                        jSONObject.putOpt("fling_start_ts", 0L);
                        jSONObject.putOpt("fling_distance", Float.valueOf(c1213360hZT.LJFF));
                        jSONObject.putOpt("fling_duration", Long.valueOf(c1213360hZT.LJI));
                        jSONObject.putOpt("fling_speed", Float.valueOf(c1213360hZT.LJIIL));
                        jSONObject.putOpt("search_id", c1213360hZT.LJII);
                        jSONObject.putOpt("search_key", c1213360hZT.LJIIIIZZ);
                        jSONObject.putOpt("channel", c1213360hZT.LJIIJ);
                        jSONObject.putOpt("velocity_y", Integer.valueOf(c1213360hZT.LJIIJJI));
                        jSONObject.putOpt("stay_duration", Long.valueOf(c1213360hZT.LJIIIZ));
                        if (num3 != null && (num3.intValue() == 2 || num3.intValue() == 1)) {
                            jSONObject.putOpt("single_search_end", 1);
                        } else {
                            jSONObject.putOpt("single_search_end", 0);
                        }
                        SmartClientManager.INSTANCE.onAppLogEvent("slide_info", jSONObject);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.mon.sea208", "m", "org/json/JSONException", ProfileManager.VERSION);
                    }
                    searchFastSlowSlideMonitor.LIZ = 0.0f;
                    searchFastSlowSlideMonitor.LIZIZ = 0.0f;
                    searchFastSlowSlideMonitor.LIZLLL = 0;
                    searchFastSlowSlideMonitor.LJ = 0L;
                    searchFastSlowSlideMonitor.LJFF = 0L;
                    searchFastSlowSlideMonitor.LIZJ = System.currentTimeMillis();
                }
            }
        }
    }
}
