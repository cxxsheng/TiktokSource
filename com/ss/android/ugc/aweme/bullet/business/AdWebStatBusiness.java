package com.ss.android.ugc.aweme.bullet.business;

import X.C1512440pLr;
import X.C1544500qBZ;
import X.C1548470qHy;
import X.C1549160qJ5;
import X.C1549180qJ7;
import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.IntegerParam;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ad.hybrid.api.ILandPageLogService;
import com.ss.android.ugc.aweme.ad.model.AdExtraParamsBundle;
import com.ss.android.ugc.aweme.ad.preload.AdLandPagePreloadServiceImpl;
import com.ss.android.ugc.aweme.ad.preload.IAdLandPagePreloadService;
import com.ss.android.ugc.aweme.commercialize.log.LandPageLogServiceImpl;
import com.ss.android.ugc.aweme.zhima.BulletBusinessService;
import com.ss.android.ugc.aweme.zhima.IBulletBusiness;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class AdWebStatBusiness extends BulletBusinessService.Business {
    public static final /* synthetic */ int LJII = 0;
    public final C1549180qJ7 LIZIZ;
    public long LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public final Lazy LJI;

    static {
        new ConcurrentHashMap();
    }

    public final String LJIILJJIL() {
        C1548470qHy c1548470qHy;
        ISchemaModel kitModel = this.LIZ.getKitModel();
        if ((kitModel instanceof C1548470qHy) && (c1548470qHy = (C1548470qHy) kitModel) != null) {
            return c1548470qHy.LJFF();
        }
        return "";
    }

    public final void LJIIJ() {
        this.LIZJ = System.currentTimeMillis();
        this.LIZLLL = false;
        this.LJ = false;
        this.LJFF = false;
        C1549180qJ7 c1549180qJ7 = this.LIZIZ;
        c1549180qJ7.LJIIIIZZ = false;
        c1549180qJ7.LJ = false;
        c1549180qJ7.LJFF = false;
        c1549180qJ7.LJII = null;
        c1549180qJ7.LIZJ = 0L;
        c1549180qJ7.LIZ = 0L;
        c1549180qJ7.LJIIIZ = null;
    }

    public final long LJIIL() {
        C1549160qJ5 c1549160qJ5;
        C1512440pLr c1512440pLr;
        Long value;
        ISchemaModel kitModel = this.LIZ.getKitModel();
        if ((kitModel instanceof C1549160qJ5) && (c1549160qJ5 = (C1549160qJ5) kitModel) != null && (c1512440pLr = c1549160qJ5.LJJJJIZL) != null && (value = c1512440pLr.getValue()) != null) {
            return value.longValue();
        }
        return 0L;
    }

    public final int LJIILL() {
        C1548470qHy c1548470qHy;
        ISchemaModel kitModel = this.LIZ.getKitModel();
        IntegerParam integerParam = null;
        if (kitModel instanceof C1548470qHy) {
            c1548470qHy = (C1548470qHy) kitModel;
        } else {
            c1548470qHy = null;
        }
        if (c1548470qHy == null) {
            return 0;
        }
        IntegerParam integerParam2 = c1548470qHy.LJJIJIL;
        if (integerParam2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("useWebUrl");
        } else {
            integerParam = integerParam2;
        }
        Integer value = integerParam.getValue();
        if (value == null) {
            return 0;
        }
        return value.intValue();
    }

    public final JSONObject LJIILIIL() throws JSONException {
        JSONObject jSONObject;
        C1549160qJ5 c1549160qJ5;
        String strLJIIIIZZ;
        String strLJII;
        C1549160qJ5 c1549160qJ52;
        String strLJII2;
        C1549160qJ5 c1549160qJ53 = null;
        try {
            ISchemaModel kitModel = this.LIZ.getKitModel();
            if (kitModel instanceof C1549160qJ5) {
                c1549160qJ5 = (C1549160qJ5) kitModel;
            } else {
                c1549160qJ5 = null;
            }
            strLJIIIIZZ = "";
            if (c1549160qJ5 == null) {
                strLJII = "";
            } else {
                strLJII = c1549160qJ5.LJII();
            }
            if (!TextUtils.isEmpty(strLJII)) {
                ISchemaModel kitModel2 = this.LIZ.getKitModel();
                if (kitModel2 instanceof C1549160qJ5) {
                    c1549160qJ52 = (C1549160qJ5) kitModel2;
                } else {
                    c1549160qJ52 = null;
                }
                if (c1549160qJ52 == null) {
                    strLJII2 = "";
                } else {
                    strLJII2 = c1549160qJ52.LJII();
                }
                jSONObject = new JSONObject(strLJII2);
            } else {
                jSONObject = new JSONObject();
            }
        } catch (Exception e) {
            e = e;
            jSONObject = null;
        }
        try {
            ISchemaModel kitModel3 = this.LIZ.getKitModel();
            if (kitModel3 instanceof C1549160qJ5) {
                c1549160qJ53 = (C1549160qJ5) kitModel3;
            }
            if (c1549160qJ53 != null) {
                strLJIIIIZZ = c1549160qJ53.LJIIIIZZ();
            }
            jSONObject.put("log_extra", strLJIIIIZZ);
            return jSONObject;
        } catch (Exception e2) {
            e = e2;
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.bu.adw", "gjob", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    public final Bundle LJIIZILJ() {
        String strLJI;
        String strLJFF;
        StringParam stringParamLIZLLL;
        String string;
        Bundle bundle = new Bundle();
        AdExtraParamsBundle extraParams = this.LIZ.getExtraParams();
        String strLIZJ = "";
        if (extraParams == null) {
            strLJI = "";
        } else {
            strLJI = extraParams.LJI();
        }
        bundle.putString("bundle_download_app_log_extra", strLJI);
        AdExtraParamsBundle extraParams2 = this.LIZ.getExtraParams();
        if (extraParams2 != null) {
            strLIZJ = extraParams2.LIZJ();
        }
        bundle.putString("aweme_id", strLIZJ);
        AdExtraParamsBundle extraParams3 = this.LIZ.getExtraParams();
        String str = "0";
        if (extraParams3 == null) {
            strLJFF = "0";
        } else {
            strLJFF = extraParams3.LJFF();
        }
        bundle.putString("aweme_group_id", strLJFF);
        AdExtraParamsBundle extraParams4 = this.LIZ.getExtraParams();
        if (extraParams4 != null && (stringParamLIZLLL = extraParams4.LIZLLL()) != null && (string = stringParamLIZLLL.toString()) != null) {
            str = string;
        }
        bundle.putString("aweme_creative_id", str);
        return bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdWebStatBusiness(IBulletBusiness bulletBusiness) {
        super(bulletBusiness);
        Intrinsics.checkNotNullParameter(bulletBusiness, "bulletBusiness");
        this.LIZIZ = new C1549180qJ7();
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(bulletBusiness, 300));
    }

    public final void LJIJ(String eventName) {
        String str;
        C1548470qHy c1548470qHy;
        BooleanParam booleanParamLJIIIIZZ;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        AdExtraParamsBundle extraParams = this.LIZ.getExtraParams();
        if (extraParams != null && (booleanParamLJIIIIZZ = extraParams.LJIIIIZZ()) != null && Intrinsics.areEqual(booleanParamLJIIIIZZ.getValue(), Boolean.TRUE)) {
            return;
        }
        Bundle bundleLJIIZILJ = LJIIZILJ();
        ILandPageLogService iLandPageLogServiceLJ = LandPageLogServiceImpl.LJ();
        if (iLandPageLogServiceLJ != null && (str = (String) this.LJI.getValue()) != null) {
            HashMap map = new HashMap();
            map.put("container", "bullet");
            map.put("event_name", eventName);
            ISchemaModel kitModel = this.LIZ.getKitModel();
            String strLIZJ = null;
            if ((kitModel instanceof C1549160qJ5) && (c1548470qHy = (C1548470qHy) kitModel) != null) {
                strLIZJ = c1548470qHy.LIZJ();
            }
            map.put("enter_from", String.valueOf(strLIZJ));
            iLandPageLogServiceLJ.LIZ(bundleLJIIZILJ, str, map);
        }
    }

    public final void LJIJI(boolean z) throws JSONException {
        Activity activity = this.LIZ.getActivity();
        if (activity != null) {
            JSONObject jSONObjectLJIILIIL = LJIILIIL();
            long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZJ;
            this.LIZJ = 0L;
            if (LJIIL() > 0) {
                if (jCurrentTimeMillis > 0 && !this.LIZLLL) {
                    this.LIZIZ.LJ(jCurrentTimeMillis, LJIIL(), jSONObjectLJIILIIL, LJIIJJI(-1, null));
                    this.LIZLLL = true;
                }
                if (z || activity.isFinishing()) {
                    this.LIZIZ.LIZJ(activity, null, LJIIL(), jSONObjectLJIILIIL, LJIIJJI(-1, null));
                }
            }
        }
    }

    public final JSONObject LJIIJJI(int i, String str) throws JSONException {
        Integer numValueOf;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("is_web_url", LJIILL());
            if (!TextUtils.isEmpty(LJIILJJIL()) && LJIILL() == 1) {
                jSONObject.put("channel_name", LJIILJJIL());
                IAdLandPagePreloadService iAdLandPagePreloadServiceLJIILL = AdLandPagePreloadServiceImpl.LJIILL();
                if (iAdLandPagePreloadServiceLJIILL != null) {
                    numValueOf = Integer.valueOf(iAdLandPagePreloadServiceLJIILL.LJIIJJI(LJIILJJIL()));
                } else {
                    numValueOf = null;
                }
                jSONObject.put("landing_type", numValueOf);
            }
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("fail_reason", str);
                jSONObject.put("error_code", i);
                jSONObject.put(PushMessageHelper.ERROR_MESSAGE, str);
                return jSONObject;
            }
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.bu.adw", "gadex", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public final void LJIIIZ(SSWebView sSWebView, String str) {
        boolean z;
        C1549180qJ7 c1549180qJ7 = this.LIZIZ;
        long jLJIIL = LJIIL();
        JSONObject jSONObjectLJIILIIL = LJIILIIL();
        JSONObject jSONObjectLJIIJJI = LJIIJJI(-1, null);
        c1549180qJ7.getClass();
        if (sSWebView != null && !TextUtils.isEmpty(str)) {
            if (c1549180qJ7.LJII == null) {
                c1549180qJ7.LJII = c1549180qJ7.LJI;
            }
            if (!TextUtils.isEmpty(sSWebView.getOriginalUrl()) && !TextUtils.equals(sSWebView.getOriginalUrl(), str) && !c1549180qJ7.LJ) {
                z = true;
            } else {
                z = false;
            }
            c1549180qJ7.LIZLLL = z;
            if (jLJIIL > 0) {
                if (jSONObjectLJIILIIL == null) {
                    jSONObjectLJIILIIL = new JSONObject();
                }
                try {
                    jSONObjectLJIILIIL.put("is_ad_event", ProfileManager.VERSION);
                    jSONObjectLJIILIIL.put("tag", "draw_ad");
                    if (jSONObjectLJIIJJI == null) {
                        jSONObjectLJIIJJI = new JSONObject();
                    }
                    jSONObjectLJIIJJI.put("present_url", c1549180qJ7.LJII);
                    jSONObjectLJIIJJI.put("next_url", str);
                    jSONObjectLJIIJJI.put("container_type", "bullet");
                    jSONObjectLJIILIIL.put("ad_extra_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJIIJJI));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.bu.adw1.web17", "trySendJump", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
                if (iAppLogDepend != null) {
                    iAppLogDepend.onEventV1(AppContextManager.INSTANCE.getApplicationContext(), "ad_wap_stat", "umeng", "jump_page", String.valueOf(jLJIIL), 0L, jSONObjectLJIILIIL);
                }
            }
            c1549180qJ7.LJII = str;
        }
    }

    public final void LJIILLIIL(String str, int i, String str2) {
        this.LIZIZ.LIZIZ(str, LJIIL(), LJIILIIL(), LJIIJJI(i, str2));
    }
}
