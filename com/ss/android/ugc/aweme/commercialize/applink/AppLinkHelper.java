package com.ss.android.ugc.aweme.commercialize.applink;

import X.C0W9R;
import X.C12VK;
import X.C12VO;
import X.C12VQ;
import X.C12W1;
import X.C12W2;
import X.C12W4;
import X.C12W6;
import X.C12W7;
import X.C12W9;
import X.C12WH;
import X.C12WI;
import X.C12WK;
import X.C12WP;
import X.C12WQ;
import X.C12WT;
import X.C12WU;
import X.C12WZ;
import X.C1550150qKg;
import X.C19808412Vj;
import X.C19810012Vz;
import X.C19818012Zb;
import X.C19818112Zc;
import X.C787810Uoa;
import X.InterfaceC1544520qBb;
import X.InterfaceC1553840qQd;
import X.InterfaceC19810112Wa;
import X.InterfaceC19810312Wc;
import Y.AConsumerS126S0100000_39;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.api.IAdEventDepend;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.appjump.AppJumpEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.rifle.settings.RifleAdSettingManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.ies.ugc.aweme.network.ext.RetrofitFactoryExtKt;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ad.applinksdk.model.AppLinkEventConfig;
import com.ss.android.ad.applinksdk.model.AppLinkResult;
import com.ss.android.ad.applinksdk.model.BizLineType;
import com.ss.android.ugc.aweme.ad.base.ConvertPageType;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.commercialize.ab.AdRouteOutCertExp;
import com.ss.android.ugc.aweme.commercialize.applink.AppLinkHelper;
import com.ss.android.ugc.aweme.commercialize.applink.WeChatApi;
import com.ss.android.ugc.aweme.commercialize.setting.AppLinkEnableInitOptimizeV2;
import com.ss.android.ugc.aweme.commercialize.setting.AppLinkEnableRetrofitInitOptimize;
import com.ss.android.ugc.aweme.commercialize.setting.AppLinkSdkSettings;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper;
import com.tencent.mm.opensdk.modelbiz.WXLaunchMiniProgram;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class AppLinkHelper {
    public static volatile boolean LIZ;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((AppLinkHelper$setting$2) new Function0<JSONObject>() { // from class: com.ss.android.ugc.aweme.commercialize.applink.AppLinkHelper$setting$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ JSONObject invoke() {
            JsonObject jsonObject = AppLinkSdkSettings.LIZ;
            return FormatExtensionKtKt.toJSONObject(AppLinkSdkSettings.LIZIZ.getValue());
        }
    });
    public static final IRetrofit LIZJ;
    public static Disposable LIZLLL;
    public static final Lazy LJ;

    static {
        IRetrofit iRetrofitBuild;
        if (((Number) AppLinkEnableRetrofitInitOptimize.LIZIZ.getValue()).intValue() == 1) {
            iRetrofitBuild = null;
        } else {
            iRetrofitBuild = RetrofitFactoryExtKt.createRetrofitBuilder("https://clue.oceanengine.com").build();
        }
        LIZJ = iRetrofitBuild;
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(425));
    }

    public static Map LJ(Object obj) {
        if (!(obj instanceof JSONObject)) {
            return null;
        }
        HashMap map = new HashMap();
        JSONObject jSONObject = (JSONObject) obj;
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, JSONObjectProtectorUtils.getString(jSONObject, next));
        }
        return map;
    }

    public static C12VQ LIZ(C1550150qKg c1550150qKg) throws JSONException {
        String str;
        if (AdRouteOutCertExp.LIZ()) {
            if (c1550150qKg.LJI == null) {
                c1550150qKg.LJI = new JSONObject();
            }
            JSONObject jSONObject = c1550150qKg.LJI;
            if (jSONObject != null) {
                if (c1550150qKg.LJII && Intrinsics.areEqual(c1550150qKg.LJIILL, "starmap_link")) {
                    str = "1026678786";
                } else {
                    str = "69289730";
                }
                jSONObject.put("ticket", str);
            }
        }
        C12VQ c12vq = new C12VQ();
        String str2 = c1550150qKg.LJ;
        AppLinkEventConfig appLinkEventConfig = c12vq.LIZ;
        appLinkEventConfig.LIZLLL = str2;
        appLinkEventConfig.LJ = c1550150qKg.LJFF;
        appLinkEventConfig.LJII = c1550150qKg.LJI;
        appLinkEventConfig.LJIIJ = c1550150qKg.LJIIIZ;
        if (c1550150qKg.LJII) {
            appLinkEventConfig.LIZJ = "landing_open_url_app";
            appLinkEventConfig.LIZ = "landing_deeplink_success";
            appLinkEventConfig.LIZIZ = "landing_deeplink_failed";
        }
        return c12vq;
    }

    public static C12VO LIZIZ(final C1550150qKg c1550150qKg) {
        long jLongValue;
        C12VO c12vo = new C12VO();
        long j = c1550150qKg.LIZ;
        C12VK c12vk = c12vo.LIZ;
        c12vk.LIZIZ = j;
        c12vk.LIZLLL = true;
        c12vk.LJIIIIZZ = c1550150qKg.LJII;
        Long l = c1550150qKg.LJIIIIZZ;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        C12VK c12vk2 = c12vo.LIZ;
        c12vk2.LIZJ = jLongValue;
        c12vk2.LJIIIZ = c1550150qKg.LJIIJ;
        c12vk2.LJIL = c1550150qKg.LJIIJJI;
        c12vk2.LJIJJLI = c1550150qKg.LJIIL;
        c12vo.LIZ.LJIIL = new C12WZ() { // from class: X.12WM
            @Override // X.C12WZ
            public final void onIntercept() {
                Function0<Unit> function0 = c1550150qKg.LJIILIIL;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        };
        if (Intrinsics.areEqual(c1550150qKg.LJIILL, "starmap_link")) {
            c12vo.LIZIZ(BizLineType.STAR_MAP);
        }
        String str = c1550150qKg.LIZIZ;
        if (str != null) {
            c12vo.LJFF(str);
        }
        String str2 = c1550150qKg.LIZJ;
        if (str2 != null) {
            c12vo.LIZ.LJFF = str2;
        }
        c12vo.LJI("");
        String str3 = c1550150qKg.LIZLLL;
        if (str3 != null) {
            c12vo.LIZ.LJII = str3;
        }
        return c12vo;
    }

    public static void LJI(C12W4 c12w4) {
        if ((Intrinsics.areEqual("comment_ad", c12w4.LIZIZ) && Intrinsics.areEqual("open_url_appback", c12w4.LIZJ)) || !c12w4.LIZLLL) {
            return;
        }
        String str = c12w4.LIZIZ;
        String str2 = c12w4.LIZJ;
        long j = c12w4.LJ;
        if (str != null && str2 != null) {
            C19818112Zc c19818112ZcLIZJ = C19818012Zb.LIZJ(str, str2, String.valueOf(j), c12w4.LJI, String.valueOf(c12w4.LJFF), null, Boolean.FALSE, null);
            c19818112ZcLIZJ.LIZLLL(c12w4.LJIIIZ, "refer");
            c19818112ZcLIZJ.LJ(LJ(c12w4.LJIIIIZZ));
            c19818112ZcLIZJ.LIZ(LJ(c12w4.LJII));
            c19818112ZcLIZJ.LJIIIZ();
        }
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [X.12W8] */
    /* JADX WARN: Type inference failed for: r4v4, types: [X.0qBa] */
    public static void LIZLLL(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        if (LIZ) {
            return;
        }
        C12W2 c12w2 = new C12W2();
        c12w2.LJII = application;
        String ADX_DEEP_LINK = InterfaceC1553840qQd.LIZ;
        Intrinsics.checkNotNullExpressionValue(ADX_DEEP_LINK, "ADX_DEEP_LINK");
        c12w2.LJI = ADX_DEEP_LINK;
        C12W6.a.registerService(IAdEventDepend.class, new C12W9(new C12WH() { // from class: X.12W8
            @Override // X.C12WH
            public void onV1Event(C12W4 eventModel) {
                Intrinsics.checkNotNullParameter(eventModel, "eventModel");
                AppLinkHelper.LJI(eventModel);
            }

            @Override // X.C12WH
            public void onV3Event(C12W4 eventModel) {
                Intrinsics.checkNotNullParameter(eventModel, "eventModel");
                AppLinkHelper.LJI(eventModel);
            }

            @Override // X.C12WH
            public void onSendUserEvent(String label, JSONObject jsonObject) {
                Intrinsics.checkNotNullParameter(label, "label");
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                TrackerAttributionWrapper.mobClickHelperOnEventV3(label, jsonObject, "com.ss.android.ugc.aweme.commercialize.applink.AppLinkHelper", "com.ss.android.ugc.aweme.commercialize.applink.AppLinkHelper$initAppLinkSdk$appLinkInitializer$1", "onSendUserEvent", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
            }
        }));
        c12w2.LIZIZ = new C12WK() { // from class: X.12VU
            @Override // X.C12WK
            public final JSONObject LIZ(C12VK appLinkModel) {
                Intrinsics.checkNotNullParameter(appLinkModel, "appLinkModel");
                return new JSONObject();
            }

            @Override // X.C12WK
            public final JSONObject LIZIZ(C12VK appLinkModel) throws JSONException {
                Intrinsics.checkNotNullParameter(appLinkModel, "appLinkModel");
                JSONObject jSONObject = new JSONObject();
                BizLineType bizLineType = appLinkModel.LJIIZILJ;
                BizLineType bizLineType2 = BizLineType.GAME;
                if (bizLineType == bizLineType2) {
                    jSONObject.put("ticket", appLinkModel.LJIJ);
                } else {
                    if (bizLineType == bizLineType2) {
                        jSONObject.put("ticket", "1026678786");
                        return jSONObject;
                    }
                    if (AdRouteOutCertExp.LIZ()) {
                        jSONObject.put("ticket", C12VS.LIZ(appLinkModel));
                        return jSONObject;
                    }
                }
                return jSONObject;
            }
        };
        c12w2.LJIIIIZZ = new C12WT() { // from class: X.12WE
            @Override // X.C12WT
            public final JSONObject getSetting() {
                return (JSONObject) AppLinkHelper.LIZIZ.getValue();
            }
        };
        c12w2.LJFF = new C12WQ() { // from class: X.12WD
            @Override // X.C12WQ
            public final void LIZIZ() {
            }

            @Override // X.C12WQ
            public final void LIZ(Integer num, String str) {
                if (num != null) {
                    if (num.intValue() == 6) {
                        AdALogHelper.LIZJ("AppLinkInterceptor", str);
                        return;
                    } else if (num.intValue() == 3) {
                        AdALogHelper.LIZIZ("AppLinkInterceptor", str);
                        return;
                    }
                }
                AdALogHelper.LJIIJ("AppLinkInterceptor", str);
            }
        };
        c12w2.LJ = new InterfaceC19810312Wc() { // from class: X.12WX
        };
        c12w2.LJIIIZ = new C12WI() { // from class: X.12Vc
            @Override // X.C12WI
            public final void LIZ(String str, C12VM wechatLinkModel, C19808112Vg c19808112Vg) throws JSONException {
                Intrinsics.checkNotNullParameter(wechatLinkModel, "wechatLinkModel");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("adv_id", wechatLinkModel.LIZ);
                jSONObject.put("site_id", wechatLinkModel.LIZJ);
                jSONObject.put("page_url", wechatLinkModel.LIZIZ);
                jSONObject.put("log_extra", wechatLinkModel.LJII);
                RequestBody requestBodyCreate = RequestBody.create(MediaType.parse("Content-Type, application/json"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                Object value = AppLinkHelper.LJ.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                AppLinkHelper.LIZLLL = ((WeChatApi) value).getWeChatInfo(str, requestBodyCreate).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(c19808112Vg, 459), 124), new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(c19808112Vg, 460), 124));
            }

            @Override // X.C12WI
            public final boolean LIZIZ(Context context, C12VK appLinkModel, C12VM wechatLinkModel) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(appLinkModel, "appLinkModel");
                Intrinsics.checkNotNullParameter(wechatLinkModel, "wechatLinkModel");
                if (AdRouteOutCertExp.LIZ()) {
                    try {
                        RouteOutCertDataHelper routeOutCertDataHelper = RouteOutCertDataHelper.INSTANCE;
                        String strLIZ = C12VS.LIZ(appLinkModel);
                        Pair[] pairArr = new Pair[2];
                        pairArr[0] = TuplesKt.to("is_ad", Boolean.valueOf(appLinkModel.LIZLLL));
                        String str = appLinkModel.LJ;
                        if (str == null) {
                            str = "{}";
                        }
                        pairArr[1] = TuplesKt.to("req_id", new JSONObject(str).optString("req_id"));
                        routeOutCertDataHelper.notifyRouteOutCertId(strLIZ, MapsKt__MapsKt.mutableMapOf(pairArr), (Activity) null, (Map<String, ? extends Object>) null);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.applink.AppLinkHelper$initAppLinkSdk$appLinkInitializer$6", "openWechatByOpenSdk", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                String str2 = C19808012Vf.LIZ;
                IWXAPI iwxapiCreateWXAPI = WXAPIFactory.createWXAPI(context, str2);
                iwxapiCreateWXAPI.registerApp(str2);
                WXLaunchMiniProgram.Req req = new WXLaunchMiniProgram.Req();
                req.userName = wechatLinkModel.LJIIIIZZ;
                req.path = wechatLinkModel.LJIIIZ;
                req.miniprogramType = wechatLinkModel.LJIIJ;
                iwxapiCreateWXAPI.sendReq(req);
                if (AdRouteOutCertExp.LIZ()) {
                    RouteOutCertDataHelper.INSTANCE.removeNotifiedRouteOutCertId("69289730");
                }
                return true;
            }
        };
        c12w2.LIZLLL = new InterfaceC19810112Wa() { // from class: X.12WG
            @Override // X.InterfaceC19810112Wa
            public final String getAppId() {
                return String.valueOf(AppContextManager.INSTANCE.getAppId());
            }
        };
        c12w2.LIZ = new C12WP() { // from class: X.12VT
            @Override // X.C12WP
            public final void LIZ(Intent intent, C12VK model, Context context) {
                Unit unit;
                Intrinsics.checkNotNullParameter(intent, "intent");
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(context, "context");
                TokenCert tokenCertWith = TokenCert.Companion.with("bpea-bda_app_link_sdk");
                if (model.LJIIZILJ == BizLineType.GAME) {
                    RouteOutCertDataHelper routeOutCertDataHelper = RouteOutCertDataHelper.INSTANCE;
                    routeOutCertDataHelper.injectRouteOutCertIdToIntent(model.LJIJ, intent);
                    boolean z = AppLinkHelper.LIZ;
                    String str = model.LJIJI;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        Iterator<String> itKeys = jSONObject.keys();
                        if (itKeys == null) {
                            unit = null;
                        } else {
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                linkedHashMap.put(next, jSONObject.optString(next));
                            }
                            unit = Unit.INSTANCE;
                        }
                        Result.m1866constructorimpl(unit);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.applink.AppLinkHelper", "createGameCPReportParams", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                    linkedHashMap.put("jump_reason", "open_game");
                    routeOutCertDataHelper.injectBizReportParamsToIntent(intent, linkedHashMap);
                } else if (AdRouteOutCertExp.LIZ()) {
                    RouteOutCertDataHelper routeOutCertDataHelper2 = RouteOutCertDataHelper.INSTANCE;
                    routeOutCertDataHelper2.injectRouteOutCertIdToIntent(C12VS.LIZ(model), intent);
                    try {
                        Pair[] pairArr = new Pair[2];
                        pairArr[0] = TuplesKt.to("is_ad", Boolean.valueOf(model.LIZLLL));
                        String str2 = model.LJ;
                        if (str2 == null) {
                            str2 = "{}";
                        }
                        pairArr[1] = TuplesKt.to("req_id", new JSONObject(str2).optString("req_id"));
                        routeOutCertDataHelper2.injectBizReportParamsToIntent(intent, MapsKt__MapsKt.mutableMapOf(pairArr));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.applink.AppLinkHelper$initAppLinkSdk$appLinkInitializer$8", "startActivityWithBpea", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                AppJumpEntry.startActivity(context, intent, tokenCertWith);
            }
        };
        c12w2.LIZJ = new C12WU() { // from class: X.12WF
            @Override // X.C12WU
            public final void LIZ(Context context, C19807512Va nativeAppLinkModel) {
                Activity activity;
                Intrinsics.checkNotNullParameter(nativeAppLinkModel, "nativeAppLinkModel");
                if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                    C1033090csi.LIZ.LIZ().LJJJJL(activity, new ALambdaS512S0200000_39(activity, nativeAppLinkModel, 172));
                }
            }
        };
        if (((Number) AppLinkEnableInitOptimizeV2.LIZIZ.getValue()).intValue() != 1 && ((JSONObject) LIZIZ.getValue()).optInt("applink_enable_init_optimize", 0) != 1) {
            ?? r4 = new InterfaceC1544520qBb() { // from class: X.0qBa
                public final List<String> LIZ() {
                    List<String> listLIZIZ;
                    RifleAdSettingManager.LIZLLL.getClass();
                    C1544470qBW c1544470qBWLIZ = C1515010pQ0.LIZ().LIZ();
                    if (c1544470qBWLIZ == null || (listLIZIZ = c1544470qBWLIZ.LIZIZ()) == null) {
                        return new ArrayList();
                    }
                    return listLIZIZ;
                }
            };
            ((ArrayList) c12w2.LJIIJ).clear();
            ((ArrayList) c12w2.LJIIJ).addAll(r4.LIZ());
        } else {
            c12w2.LJIIJJI = new InterfaceC1544520qBb() { // from class: X.12WW
            };
        }
        C12W7.LIZ("AdLinkSdk init error ");
        synchronized (C12W1.LIZ) {
            if (!C12W1.LJIILJJIL) {
                C12W1.LJIIL = c12w2.LJII;
                C12W1.LJIILIIL = c12w2.LJI;
                C12W1.LJFF = c12w2.LJFF;
                C12W1.LJ = c12w2.LJIIIIZZ;
                C12W1.LJI = null;
                C12W1.LJII = c12w2.LJIIIZ;
                C12W1.LJIIIIZZ = c12w2.LJIIJ;
                C12W1.LJIIIZ = c12w2.LIZLLL;
                C12W1.LIZIZ = c12w2.LIZ;
                C12W1.LIZJ = c12w2.LIZIZ;
                C12W1.LIZLLL = c12w2.LIZJ;
                C19810012Vz c19810012Vz = C19810012Vz.LIZ;
                if (c19810012Vz.LIZLLL(C12W1.LJIIL)) {
                    c19810012Vz.LJFF();
                }
                C12W1.LJIILJJIL = true;
            }
        }
        Application application2 = c12w2.LJII;
        if (application2 != null) {
            C0W9R c0w9r = C0W9R.LJI;
            if (c0w9r.LIZJ == null) {
                c0w9r.LIZJ = application2.getApplicationContext();
            }
            c0w9r.LIZ();
        }
        LIZ = true;
    }

    public static boolean LJFF(Context context, C1550150qKg c1550150qKg) throws JSONException {
        if (!LIZ) {
            Application application = ApplicationHolder.getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
            LIZLLL(application);
        }
        C12VK c12vkLIZ = LIZIZ(c1550150qKg).LIZ();
        c12vkLIZ.LJJ = c1550150qKg.LJIILJJIL;
        C12VQ c12vqLIZ = LIZ(c1550150qKg);
        C19808412Vj c19808412Vj = C19808412Vj.LIZ;
        AppLinkEventConfig appLinkEventConfigLIZ = c12vqLIZ.LIZ();
        c19808412Vj.getClass();
        AppLinkResult appLinkResultLIZ = C19808412Vj.LIZ(context, c12vkLIZ, appLinkEventConfigLIZ);
        LIZJ(appLinkResultLIZ, c1550150qKg.LIZ, "");
        return appLinkResultLIZ.LIZ();
    }

    public static void LIZJ(AppLinkResult appLinkResult, long j, String str) {
        if (appLinkResult.LIZ()) {
            int i = (int) (j ^ (j >>> 32));
            ConvertPageType convertPageType = ConvertPageType.OTHER_APP_PAGE;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(Constants.PACKAGE_NAME, str);
            C787810Uoa.LIZLLL(i, convertPageType, jSONObject);
            C787810Uoa.LIZIZ(i);
        }
    }
}
