package com.ss.android.ugc.aweme.search.common.mob;

import X.AbstractC621880OKp;
import X.C1175400gaF;
import X.C1175410gaG;
import X.C1175430gaI;
import X.C997103oM;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class SearchSchemaMonitorEvent extends AbstractC621880OKp<SearchSchemaMonitorEvent> {
    public static long LJI;
    public static final /* synthetic */ int LJII = 0;
    public C1175430gaI LIZJ;
    public final long LIZLLL;
    public final Lazy LJ;
    public String LJFF;

    public static boolean LJFF() {
        String strCurrentSelectTab;
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        String strCurrentShowTab = null;
        if (topTabAbility != null) {
            strCurrentSelectTab = topTabAbility.currentSelectTab(false);
        } else {
            strCurrentSelectTab = null;
        }
        if (!Intrinsics.areEqual(strCurrentSelectTab, "homepage_mall")) {
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility != null) {
                strCurrentShowTab = bottomTabAbility.currentShowTab();
            }
            if (!Intrinsics.areEqual(strCurrentShowTab, "homepage_mall")) {
                return false;
            }
        }
        return true;
    }

    public final void LJ() {
        String str;
        String strCurrentShowTab;
        String str2;
        String str3;
        String str4;
        C1175430gaI c1175430gaI = this.LIZJ;
        if (c1175430gaI != null) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                LIZJ("duration", String.valueOf(jCurrentTimeMillis - c1175430gaI.LIZ));
                C1175410gaG c1175410gaG = C1175400gaF.LIZ;
                if (c1175410gaG != null && c1175410gaG.LIZ()) {
                    LIZJ("start_time", String.valueOf(c1175430gaI.LIZ));
                    LIZJ("end_time", String.valueOf(jCurrentTimeMillis));
                    LIZJ("app_use_time", String.valueOf(jCurrentTimeMillis - this.LIZLLL));
                    String str5 = "0";
                    if (!LJFF()) {
                        str = "0";
                    } else {
                        str = ProfileManager.VERSION;
                    }
                    LIZJ("is_in_mall_top", str);
                    IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                    if (bottomTabAbility != null) {
                        strCurrentShowTab = bottomTabAbility.currentShowTab();
                    } else {
                        strCurrentShowTab = null;
                    }
                    if (!Intrinsics.areEqual(strCurrentShowTab, "homepage_mall")) {
                        str2 = "0";
                    } else {
                        str2 = ProfileManager.VERSION;
                    }
                    LIZJ("is_in_mall_bottom", str2);
                    if (!LJFF()) {
                        str3 = "0";
                    } else {
                        str3 = ProfileManager.VERSION;
                    }
                    LIZJ("is_in_mall", str3);
                    if (!AppMonitor.INSTANCE.isAppBackground()) {
                        str4 = "0";
                    } else {
                        str4 = ProfileManager.VERSION;
                    }
                    LIZJ("is_background", str4);
                    IRouteMonitorApi iRouteMonitorApi = (IRouteMonitorApi) this.LJ.getValue();
                    if (iRouteMonitorApi != null) {
                        if (iRouteMonitorApi.isColdBoot()) {
                            str5 = ProfileManager.VERSION;
                        }
                        LIZJ("is_cold_bot", str5);
                    }
                    LIZJ("enter_mall_time", String.valueOf(LJI));
                    LIZJ("mall_cost", String.valueOf(jCurrentTimeMillis - LJI));
                    String str6 = this.LJFF;
                    if (str6 != null) {
                        try {
                            JSONObject jSONObject = new JSONObject(str6);
                            LIZJ("mall_cost_extra", String.valueOf(jCurrentTimeMillis - jSONObject.optLong("mall_open_time")));
                            LIZJ("mall_lynx_cost_extra", String.valueOf(jCurrentTimeMillis - jSONObject.optLong("mall_lynx_open_time")));
                            LIZJ("mall_schema_cost_extra", String.valueOf(jCurrentTimeMillis - jSONObject.optLong("mall_schema_open_time")));
                            LIZJ("mall_is_loaded", String.valueOf(jSONObject.optBoolean("mall_is_loaded")));
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.mob.sea172", "end", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.com.mob.sea172", "end", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e2, "saas_search_monitor_info");
            }
        }
        LIZLLL();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchSchemaMonitorEvent(String event) {
        super(event);
        Intrinsics.checkNotNullParameter(event, "event");
        this.LIZLLL = C997103oM.LIZ.LJIIIIZZ;
        this.LJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS324S0000000_26.get$arr$(669));
    }
}
