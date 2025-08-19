package com.ss.android.ugc.aweme.ad.container.business;

import X.C1544500qBZ;
import X.C1548480qHz;
import X.C1548500qI1;
import X.C1550180qKj;
import X.C1550670qLW;
import X.C21426618mT;
import X.InterfaceC895170YxM;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import com.ss.android.ugc.aweme.ad.container.api.business.Business;
import com.ss.android.ugc.aweme.ad.hybrid.api.ILandPageLogService;
import com.ss.android.ugc.aweme.commercialize.log.LandPageLogServiceImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class AdLynxStatRifleBusiness extends Business {
    public boolean LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public long LJ;
    public final List<String> LJFF;
    public boolean LJI;
    public long LJII;
    public final Lazy LJIIIIZZ;

    public final Bundle LIZLLL() {
        String strLJIILIIL;
        String strLJIIJJI;
        StringParam stringParamLJII;
        String string;
        String strLIZJ;
        Bundle bundle = new Bundle();
        C1548480qHz extraParams = this.LIZ.getExtraParams();
        String str = "";
        if (extraParams == null) {
            strLJIILIIL = "";
        } else {
            strLJIILIIL = extraParams.LJIILIIL();
        }
        bundle.putString("bundle_download_app_log_extra", strLJIILIIL);
        C1548480qHz extraParams2 = this.LIZ.getExtraParams();
        if (extraParams2 != null && (strLIZJ = extraParams2.LIZJ()) != null) {
            str = strLIZJ;
        }
        bundle.putString("aweme_id", str);
        C1548480qHz extraParams3 = this.LIZ.getExtraParams();
        String str2 = "0";
        if (extraParams3 == null || (strLJIIJJI = extraParams3.LJIIJJI()) == null) {
            strLJIIJJI = "0";
        }
        bundle.putString("aweme_group_id", strLJIIJJI);
        C1548480qHz extraParams4 = this.LIZ.getExtraParams();
        if (extraParams4 != null && (stringParamLJII = extraParams4.LJII()) != null && (string = stringParamLJII.toString()) != null) {
            str2 = string;
        }
        bundle.putString("aweme_creative_id", str2);
        return bundle;
    }

    public final void LJIIIIZZ() {
        BooleanParam booleanParamLJIJI;
        String str;
        String strLIZIZ;
        C1548500qI1 c1548500qI1;
        C1548480qHz extraParams = this.LIZ.getExtraParams();
        if (extraParams != null && (booleanParamLJIJI = extraParams.LJIJI()) != null && Intrinsics.areEqual(booleanParamLJIJI.getValue(), Boolean.TRUE)) {
            Bundle bundleLIZLLL = LIZLLL();
            ILandPageLogService iLandPageLogServiceLJ = LandPageLogServiceImpl.LJ();
            if (iLandPageLogServiceLJ != null && (str = (String) this.LJIIIIZZ.getValue()) != null) {
                HashMap map = new HashMap();
                map.put("container", "rifle");
                ISchemaModel kitModel = this.LIZ.getKitModel();
                if ((kitModel instanceof C1548500qI1) && (c1548500qI1 = (C1548500qI1) kitModel) != null) {
                    strLIZIZ = c1548500qI1.LIZIZ();
                } else {
                    strLIZIZ = "";
                }
                map.put("channel_name", strLIZIZ);
                iLandPageLogServiceLJ.LIZIZ(bundleLIZLLL, str, map);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdLynxStatRifleBusiness(C1550180qKj rifleBusiness) {
        super(rifleBusiness);
        Intrinsics.checkNotNullParameter(rifleBusiness, "rifleBusiness");
        this.LJ = -1L;
        this.LJFF = new ArrayList();
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(rifleBusiness, 270));
    }

    public final void LIZ(String str) {
        BooleanParam booleanParamLJIJI;
        C1548480qHz extraParams = this.LIZ.getExtraParams();
        if (extraParams != null && (booleanParamLJIJI = extraParams.LJIJI()) != null && Intrinsics.areEqual(booleanParamLJIJI.getValue(), Boolean.TRUE)) {
            LJ("init_fail", str);
            LJFF(1, str);
            C21426618mT.LIZ("落地页", "lynx落地页降级为web");
        }
    }

    public final void LIZIZ(String str) {
        BooleanParam booleanParamLJIJI;
        C1548480qHz extraParams = this.LIZ.getExtraParams();
        if (extraParams != null && (booleanParamLJIJI = extraParams.LJIJI()) != null && Intrinsics.areEqual(booleanParamLJIJI.getValue(), Boolean.TRUE)) {
            this.LIZIZ = true;
            this.LIZLLL = true;
            if (str != null) {
                ((ArrayList) this.LJFF).add(str);
            }
            C21426618mT.LIZ("落地页", "lynx落地页加载失败");
        }
    }

    public final void LIZJ(IKitViewService iKitViewService) {
        BooleanParam booleanParamLJIJI;
        C1548480qHz extraParams = this.LIZ.getExtraParams();
        if (extraParams != null && (booleanParamLJIJI = extraParams.LJIJI()) != null && Intrinsics.areEqual(booleanParamLJIJI.getValue(), Boolean.TRUE)) {
            this.LIZIZ = true;
            LJIIIZ(iKitViewService);
            LJFF(0, "");
            C21426618mT.LIZ("落地页", "lynx落地页加载成功");
        }
    }

    public final void LJII(boolean z) {
        BooleanParam booleanParamLJIJI;
        Activity activity;
        C1548480qHz extraParams = this.LIZ.getExtraParams();
        if (extraParams == null || (booleanParamLJIJI = extraParams.LJIJI()) == null || !Intrinsics.areEqual(booleanParamLJIJI.getValue(), Boolean.TRUE) || (activity = this.LIZ.getActivity()) == null) {
            return;
        }
        if (!this.LJI) {
            LJI("stay_page", null);
        }
        if (z || activity.isFinishing()) {
            if (!this.LIZIZ) {
                LJI(TrackLoadSettingsAtom.TYPE, null);
                LJFF(2, "");
            } else {
                if (!this.LIZLLL) {
                    return;
                }
                LJ("load_fail", this.LJFF.toString());
            }
        }
    }

    public final void LJIIIZ(IKitViewService iKitViewService) {
        InterfaceC895170YxM contextProviderFactory;
        ContextProviderFactory contextProviderFactory2;
        C1550670qLW c1550670qLW;
        if (this.LIZIZ && this.LIZJ) {
            HashMap map = null;
            if (iKitViewService != null) {
                contextProviderFactory = iKitViewService.getContextProviderFactory();
            } else {
                contextProviderFactory = null;
            }
            if ((contextProviderFactory instanceof ContextProviderFactory) && (contextProviderFactory2 = (ContextProviderFactory) contextProviderFactory) != null && (c1550670qLW = (C1550670qLW) contextProviderFactory2.provideInstance(C1550670qLW.class)) != null) {
                map = new HashMap();
                String str = c1550670qLW.LIZ;
                if (str != null) {
                    map.put("click_from", str);
                }
                map.put("context_type", Integer.valueOf(c1550670qLW.LIZIZ));
            }
            LJI("load_finish", map);
        }
    }

    public final void LJ(String str, String str2) throws JSONException, NumberFormatException {
        Context applicationContext;
        IAppLogDepend iAppLogDepend;
        long j;
        C1548500qI1 c1548500qI1;
        String str3 = str2;
        C1548480qHz extraParams = this.LIZ.getExtraParams();
        if (extraParams == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        ISchemaModel kitModel = this.LIZ.getKitModel();
        String strLIZIZ = null;
        if ((kitModel instanceof C1548500qI1) && (c1548500qI1 = (C1548500qI1) kitModel) != null) {
            strLIZIZ = c1548500qI1.LIZIZ();
        }
        jSONObject.put("channel_name", strLIZIZ);
        jSONObject.put("status", str);
        if (str3 == null) {
            str3 = "";
        }
        jSONObject.put("message", str3);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("is_ad_event", ProfileManager.VERSION);
        jSONObject2.put("ad_extra_data", jSONObject);
        jSONObject2.put("log_extra", extraParams.LJIILIIL());
        jSONObject2.put("tag", "draw_ad");
        IHostContextDepend iHostContextDepend = C1544500qBZ.LIZLLL;
        if (iHostContextDepend != null && (applicationContext = iHostContextDepend.getApplicationContext()) != null && (iAppLogDepend = C1544500qBZ.LIZIZ) != null) {
            String strLJFF = extraParams.LJFF();
            String strLJIIJJI = extraParams.LJIIJJI();
            if (strLJIIJJI != null) {
                j = Long.parseLong(strLJIIJJI);
            } else {
                j = 0;
            }
            iAppLogDepend.onEventV1(applicationContext, "lynx_landing_page", null, "fallback", strLJFF, j, jSONObject2);
        }
    }

    public final void LJFF(int i, String str) {
        String str2;
        C1548500qI1 c1548500qI1;
        String strLIZIZ;
        Bundle bundleLIZLLL = LIZLLL();
        ILandPageLogService iLandPageLogServiceLJ = LandPageLogServiceImpl.LJ();
        if (iLandPageLogServiceLJ != null && (str2 = (String) this.LJIIIIZZ.getValue()) != null) {
            HashMap map = new HashMap();
            map.put("container", "rifle");
            ISchemaModel kitModel = this.LIZ.getKitModel();
            if (kitModel instanceof C1548500qI1) {
                c1548500qI1 = (C1548500qI1) kitModel;
            } else {
                c1548500qI1 = null;
            }
            if (c1548500qI1 == null) {
                strLIZIZ = "";
            } else {
                strLIZIZ = c1548500qI1.LIZIZ();
            }
            map.put("channel_name", strLIZIZ);
            map.put("result", Integer.valueOf(i));
            if (str == null) {
                str = "";
            }
            map.put("message", str);
            iLandPageLogServiceLJ.LIZLLL(bundleLIZLLL, str2, map);
        }
    }

    public final void LJI(String str, Map<String, ? extends Object> map) throws JSONException, NumberFormatException {
        JSONObject jSONObject;
        Context applicationContext;
        IAppLogDepend iAppLogDepend;
        C1548500qI1 c1548500qI1;
        C1548480qHz extraParams = this.LIZ.getExtraParams();
        if (extraParams == null) {
            return;
        }
        if (map != null) {
            jSONObject = new JSONObject(map);
        } else {
            jSONObject = new JSONObject();
        }
        jSONObject.put("render_type", "lynx");
        long j = 0;
        if (Intrinsics.areEqual("load_finish", str)) {
            jSONObject.put("duration", this.LJ);
        } else if (Intrinsics.areEqual("stay_page", str)) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.LJII;
            this.LJII = 0L;
            if (jCurrentTimeMillis <= 0) {
                return;
            }
            jSONObject.put("stay_time", jCurrentTimeMillis);
            this.LJI = true;
        }
        ISchemaModel kitModel = this.LIZ.getKitModel();
        String strLIZIZ = null;
        if ((kitModel instanceof C1548500qI1) && (c1548500qI1 = (C1548500qI1) kitModel) != null) {
            strLIZIZ = c1548500qI1.LIZIZ();
        }
        jSONObject.put("channel_name", strLIZIZ);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("is_ad_event", ProfileManager.VERSION);
        jSONObject2.put("ad_extra_data", jSONObject);
        jSONObject2.put("log_extra", extraParams.LJIILIIL());
        jSONObject2.put("tag", "draw_ad");
        IHostContextDepend iHostContextDepend = C1544500qBZ.LIZLLL;
        if (iHostContextDepend != null && (applicationContext = iHostContextDepend.getApplicationContext()) != null && (iAppLogDepend = C1544500qBZ.LIZIZ) != null) {
            String strLJFF = extraParams.LJFF();
            String strLJIIJJI = extraParams.LJIIJJI();
            if (strLJIIJJI != null) {
                j = Long.parseLong(strLJIIJJI);
            }
            iAppLogDepend.onEventV1(applicationContext, "ad_wap_stat", null, str, strLJFF, j, jSONObject2);
        }
    }
}
