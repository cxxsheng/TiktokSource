package com.ss.android.ugc.aweme.bullet.module.ad;

import X.C0LYW;
import X.C0W9Z;
import X.C1033090csi;
import X.C1504660p9J;
import X.C1543710qAI;
import X.C1544440qBT;
import X.C1544500qBZ;
import X.C1548470qHy;
import X.C1549090qIy;
import X.C1549140qJ3;
import X.C1549160qJ5;
import X.C1549300qJJ;
import X.C1552100qNp;
import X.C814080Vpr;
import X.C814090Vps;
import X.InterfaceC1547780qGr;
import X.InterfaceC1549190qJ8;
import X.InterfaceC1550590qLO;
import X.InterfaceC1658806Ut;
import X.InterfaceC537170KvI;
import X.InterfaceC895170YxM;
import Y.ACallableS418S0100000_31;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.ies.android.rifle.Rifle;
import com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod;
import com.bytedance.ies.android.rifle.initializer.bridge.EventType;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderService;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.ILoadingView;
import com.bytedance.ies.bullet.service.base.resourceloader.config.CustomLoaderConfig;
import com.bytedance.ies.bullet.service.base.resourceloader.config.GeckoConfig;
import com.bytedance.ies.bullet.service.base.web.IWebKitViewService;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.schema.model.BDXContainerModel;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.IntegerParam;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.ies.bullet.service.sdk.param.UIColorParam;
import com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.hybrid.api.ILandPageLogService;
import com.ss.android.ugc.aweme.ad.model.AdExtraParamsBundle;
import com.ss.android.ugc.aweme.ad.preload.AdLandPagePreloadServiceImpl;
import com.ss.android.ugc.aweme.ad.preload.IAdLandPagePreloadService;
import com.ss.android.ugc.aweme.bullet.business.AdLynxStatBusiness;
import com.ss.android.ugc.aweme.bullet.business.AdWebStatBusiness;
import com.ss.android.ugc.aweme.bullet.business.PassBackWebInfoBusiness;
import com.ss.android.ugc.aweme.bullet.business.PlayableBusiness;
import com.ss.android.ugc.aweme.bullet.business.PreRenderWebViewBusiness;
import com.ss.android.ugc.aweme.bullet.business.QuickShopBusiness;
import com.ss.android.ugc.aweme.bullet.module.ad.AdBulletRootContainer;
import com.ss.android.ugc.aweme.bullet.module.ad.ui.GradualChangeLinearLayout;
import com.ss.android.ugc.aweme.bullet.views.BulletCommonTitleBar;
import com.ss.android.ugc.aweme.commercialize.log.LandPageLogServiceImpl;
import com.ss.android.ugc.aweme.setting.AdFormPauseRmSettings;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class AdBulletRootContainer extends C1549300qJJ implements InterfaceC1547780qGr {
    public static final /* synthetic */ int P0 = 0;
    public IBulletContainer H0;
    public InterfaceC1550590qLO L0;
    public long T;
    public long U;
    public long V;
    public GradualChangeLinearLayout W;

    /* renamed from: X, reason: collision with root package name */
    public int f8778X;

    /* renamed from: Y, reason: collision with root package name */
    public C0W9Z f8779Y;
    public C0LYW Z;

    @Override // X.AbstractC1549270qJG
    public final int LJII() {
        return R.layout.__res_0x7f0d01ab;
    }

    @Override // X.InterfaceC1547780qGr
    public final void LIZ() {
        InterfaceC1658806Ut titleWrap;
        BulletCommonTitleBar bulletCommonTitleBar = this.d;
        if (bulletCommonTitleBar != null && (titleWrap = bulletCommonTitleBar.getTitleWrap()) != null) {
            titleWrap.LIZ();
        }
    }

    @Override // X.AbstractC1549270qJG
    public final void LJ() {
        super.LJ();
        GradualChangeLinearLayout gradualChangeLinearLayout = this.W;
        if (gradualChangeLinearLayout != null) {
            gradualChangeLinearLayout.setGradualChangeMode(false);
        }
    }

    @Override // X.AbstractC1549270qJG
    public final void LJFF() {
        super.LJFF();
        GradualChangeLinearLayout gradualChangeLinearLayout = this.W;
        if (gradualChangeLinearLayout != null) {
            gradualChangeLinearLayout.setGradualChangeMode(false);
        }
    }

    @Override // X.InterfaceC1547780qGr
    public final void LIZIZ() {
        InterfaceC1550590qLO interfaceC1550590qLO;
        View view;
        ViewGroup viewGroup;
        View view2 = this.c;
        if ((view2 == null || GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.u_6_res_0x7f0a8b58) == null) && (interfaceC1550590qLO = this.L0) != null && (view = interfaceC1550590qLO.getView()) != null) {
            View view3 = this.c;
            if ((view3 instanceof ViewGroup) && (viewGroup = (ViewGroup) view3) != null) {
                viewGroup.addView(view);
            }
        }
    }

    @Override // X.AbstractC1549270qJG
    public final boolean LIZLLL() {
        String strLJ;
        boolean zLIZLLL = super.LIZLLL();
        C1548470qHy c1548470qHy = this.p;
        if (!(c1548470qHy instanceof C1549160qJ5)) {
            zLIZLLL = false;
        }
        if (c1548470qHy == null || (strLJ = c1548470qHy.LJ()) == null || TextUtils.isEmpty(strLJ)) {
            return false;
        }
        String lowerCase = strLJ.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (!StringsKt__StringsJVMKt.startsWith$default(lowerCase, "http://", false, 2, null)) {
            String lowerCase2 = strLJ.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            if (!StringsKt__StringsJVMKt.startsWith$default(lowerCase2, "https://", false, 2, null)) {
                return false;
            }
        }
        return zLIZLLL;
    }

    @Override // X.AbstractC1549270qJG
    public final void LJIIZILJ() {
        C1549160qJ5 c1549160qJ5;
        JSONObject jSONObject;
        String bid;
        BulletContext bulletContext;
        super.LJIIZILJ();
        C1548470qHy c1548470qHy = this.p;
        StringParam stringParam = null;
        if (!(c1548470qHy instanceof C1549160qJ5) && c1548470qHy != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mWebParams is not AdWebKitParamsBundle mWebParams = :");
            sb.append(this.p);
            sb.append(", bid = :");
            IBulletContainer iBulletContainer = this.H0;
            if (iBulletContainer != null && (bulletContext = iBulletContainer.getBulletContext()) != null) {
                bid = bulletContext.getBid();
            } else {
                bid = null;
            }
            sb.append(bid);
            EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
        }
        C1548470qHy c1548470qHy2 = this.p;
        if ((c1548470qHy2 instanceof C1549160qJ5) && (c1549160qJ5 = (C1549160qJ5) c1548470qHy2) != null) {
            if (!TextUtils.isEmpty(c1549160qJ5.LJII())) {
                try {
                    jSONObject = new JSONObject(c1549160qJ5.LJII());
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.mod.ad.adb3", "opch", "java/lang/Exception", ProfileManager.VERSION);
                }
            } else {
                jSONObject = null;
            }
            IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
            if (iAppLogDepend != null) {
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                StringParam stringParam2 = c1549160qJ5.LJJLIIIJLJLI;
                if (stringParam2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("gdLabel");
                } else {
                    stringParam = stringParam2;
                }
                String value = stringParam.getValue();
                if (value == null) {
                    value = "";
                }
                iAppLogDepend.onEventV1(applicationContext, "wap_enter", "wap_stat", value, "0", 0L, jSONObject);
            }
        }
    }

    @Override // X.InterfaceC1547780qGr
    public final void LIZJ(InterfaceC1550590qLO qponPopUpView) {
        Intrinsics.checkNotNullParameter(qponPopUpView, "qponPopUpView");
        this.L0 = qponPopUpView;
    }

    @Override // X.AbstractC1549270qJG
    public final void LJIIJJI(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        QuickShopBusiness quickShopBusiness = (QuickShopBusiness) this.b.get(QuickShopBusiness.class);
        if (quickShopBusiness != null && quickShopBusiness.LJIIIZ()) {
            quickShopBusiness.LIZIZ = false;
            quickShopBusiness.LIZJ = false;
            quickShopBusiness.LIZLLL = false;
        }
    }

    @Subscribe
    public final void onEvent(C814090Vps c814090Vps) {
        IKitViewService iKitViewService;
        if (c814090Vps != null && (iKitViewService = this.l) != null) {
            iKitViewService.sendEvent("notifyNativeItemChange", C814080Vpr.LIZ(c814090Vps.LIZIZ, c814090Vps.LIZJ, c814090Vps.LIZ));
        }
    }

    @Override // X.AbstractC1549270qJG
    public final void LJIIL(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        PassBackWebInfoBusiness passBackWebInfoBusiness = (PassBackWebInfoBusiness) this.b.get(PassBackWebInfoBusiness.class);
        if (passBackWebInfoBusiness != null) {
            if (passBackWebInfoBusiness.LJIIIZ()) {
                Task.callInBackground(new ACallableS418S0100000_31(passBackWebInfoBusiness, 15));
            }
            QmiHandler.removeCallbacksAndMessages2((Handler) passBackWebInfoBusiness.LIZIZ.getValue(), null);
        }
        C0W9Z c0w9z = this.f8779Y;
        if (c0w9z != null) {
            c0w9z.LIZ();
        }
    }

    public final void LJIJ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        AdWebStatBusiness adWebStatBusiness = (AdWebStatBusiness) this.b.get(AdWebStatBusiness.class);
        if (adWebStatBusiness != null) {
            adWebStatBusiness.LJIJ(eventName);
        }
        AdLynxStatBusiness adLynxStatBusiness = (AdLynxStatBusiness) this.b.get(AdLynxStatBusiness.class);
        if (adLynxStatBusiness != null) {
            adLynxStatBusiness.LJIIL(eventName, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003c  */
    @Override // X.AbstractC1549270qJG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILIIL(android.app.Activity r5) throws org.json.JSONException {
        /*
            r4 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            int r1 = r4.f8778X
            if (r1 == 0) goto Ld
            r0 = 5
            if (r1 != r0) goto Ld
            return
        Ld:
            super.LJIILIIL(r5)
            X.0qHy r3 = r4.p
            boolean r1 = r3 instanceof X.C1549160qJ5
            r0 = 0
            if (r1 == 0) goto L69
            X.0qJ5 r3 = (X.C1549160qJ5) r3
        L19:
            r2 = 0
            if (r3 == 0) goto L30
            com.bytedance.ies.bullet.service.sdk.param.IntegerParam r0 = r3.LJJZ
            if (r0 == 0) goto L63
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L30
            int r1 = r0.intValue()
            r0 = 8
            if (r1 == r0) goto L3f
        L30:
            com.ss.android.ugc.aweme.zhima.IBulletBusiness r1 = r4.b
            java.lang.Class<com.ss.android.ugc.aweme.bullet.business.AdWebStatBusiness> r0 = com.ss.android.ugc.aweme.bullet.business.AdWebStatBusiness.class
            java.lang.Object r0 = r1.get(r0)
            com.ss.android.ugc.aweme.bullet.business.AdWebStatBusiness r0 = (com.ss.android.ugc.aweme.bullet.business.AdWebStatBusiness) r0
            if (r0 == 0) goto L3f
            r0.LJIJI(r2)
        L3f:
            com.ss.android.ugc.aweme.zhima.IBulletBusiness r1 = r4.b
            java.lang.Class<com.ss.android.ugc.aweme.bullet.business.AdLynxStatBusiness> r0 = com.ss.android.ugc.aweme.bullet.business.AdLynxStatBusiness.class
            java.lang.Object r0 = r1.get(r0)
            com.ss.android.ugc.aweme.bullet.business.AdLynxStatBusiness r0 = (com.ss.android.ugc.aweme.bullet.business.AdLynxStatBusiness) r0
            if (r0 == 0) goto L4e
            r0.LJIILJJIL(r2)
        L4e:
            com.ss.android.ugc.aweme.zhima.IBulletBusiness r1 = r4.b
            java.lang.Class<com.ss.android.ugc.aweme.bullet.business.PlayableBusiness> r0 = com.ss.android.ugc.aweme.bullet.business.PlayableBusiness.class
            java.lang.Object r1 = r1.get(r0)
            com.ss.android.ugc.aweme.bullet.business.PlayableBusiness r1 = (com.ss.android.ugc.aweme.bullet.business.PlayableBusiness) r1
            if (r1 == 0) goto L62
            boolean r0 = r1.LIZIZ
            if (r0 != 0) goto L62
            r0 = 1
            r1.LJIIIZ(r0, r2)
        L62:
            return
        L63:
            java.lang.String r0 = "appAdFrom"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            goto L30
        L69:
            r3 = r0
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bullet.module.ad.AdBulletRootContainer.LJIILIIL(android.app.Activity):void");
    }

    @Override // X.AbstractC1549270qJG
    public final void LJIILJJIL(Activity activity) {
        WebView webView;
        Intrinsics.checkNotNullParameter(activity, "activity");
        int i = this.f8778X;
        if (i != 0 && i == 5) {
            return;
        }
        super.LJIILJJIL(activity);
        AdWebStatBusiness adWebStatBusiness = (AdWebStatBusiness) this.b.get(AdWebStatBusiness.class);
        if (adWebStatBusiness != null) {
            adWebStatBusiness.LJIIJ();
        }
        AdLynxStatBusiness adLynxStatBusiness = (AdLynxStatBusiness) this.b.get(AdLynxStatBusiness.class);
        if (adLynxStatBusiness != null) {
            adLynxStatBusiness.LJFF = false;
            adLynxStatBusiness.LJI = System.currentTimeMillis();
        }
        PlayableBusiness playableBusiness = (PlayableBusiness) this.b.get(PlayableBusiness.class);
        if (playableBusiness != null && !playableBusiness.LIZIZ) {
            playableBusiness.LJIIIZ(false, true);
        }
        if (!AdFormPauseRmSettings.getEnable() && (webView = this.b.getWebView()) != null) {
            Rect rect = new Rect();
            if (webView.getGlobalVisibleRect(rect) && !rect.isEmpty()) {
                webView.onResume();
            } else {
                webView.onPause();
            }
        }
        InterfaceC1550590qLO interfaceC1550590qLO = this.L0;
        if (interfaceC1550590qLO != null) {
            interfaceC1550590qLO.onResume();
        }
    }

    @Subscribe
    public final void onEvent(C1504660p9J c1504660p9J) throws JSONException {
        SSWebView sSWebView;
        Map<Integer, String> map = PreRenderWebViewBusiness.LIZLLL;
        PreRenderWebViewBusiness preRenderWebViewBusinessLIZ = C1549140qJ3.LIZ(this.b);
        if (preRenderWebViewBusinessLIZ != null) {
            preRenderWebViewBusinessLIZ.LJIIJJI(c1504660p9J);
            return;
        }
        if (c1504660p9J == null || c1504660p9J.LIZIZ == null || c1504660p9J.LIZ == 0 || (sSWebView = this.k) == null || sSWebView.hashCode() != c1504660p9J.LIZ) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("code", 1);
            jSONObject.put("preloadType", 0);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.mod.ad.adb3", "oe", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        BaseBridgeMethod.IReturn iReturn = c1504660p9J.LIZIZ;
        if (iReturn == null) {
            return;
        }
        iReturn.onRawSuccess(jSONObject);
    }

    @Override // X.AbstractC1549270qJG, com.ss.android.ugc.aweme.ad.bullet.container.IBulletRootContainer
    public final ViewGroup provideRootContainer(Context context) {
        GradualChangeLinearLayout gradualChangeLinearLayout;
        Intrinsics.checkNotNullParameter(context, "context");
        ViewGroup viewGroupProvideRootContainer = super.provideRootContainer(context);
        View view = this.c;
        if (view != null) {
            gradualChangeLinearLayout = (GradualChangeLinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pi9);
        } else {
            gradualChangeLinearLayout = null;
        }
        this.W = gradualChangeLinearLayout;
        C0LYW c0lyw = new C0LYW(context);
        c0lyw.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(c0lyw.getResources(), R.color.__res_0x7f0616e6));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c0lyw, new FrameLayout.LayoutParams(-1, (int) UIUtils.dip2Px(context, 2.0f)));
        this.Z = c0lyw;
        LIZIZ();
        LJIJI("container_create");
        return viewGroupProvideRootContainer;
    }

    public final void LJIJI(String eventName) {
        AdExtraParamsBundle extraParams;
        BooleanParam booleanParamLJIIIIZZ;
        String str;
        String value;
        StringParam stringParamLJII;
        AdExtraParamsBundle extraParams2;
        String str2;
        String strLIZJ;
        C1548470qHy c1548470qHy;
        BooleanParam booleanParamLJIIIIZZ2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        AdWebStatBusiness adWebStatBusiness = (AdWebStatBusiness) this.b.get(AdWebStatBusiness.class);
        IntegerParam integerParam = null;
        if (adWebStatBusiness != null && ((extraParams2 = adWebStatBusiness.LIZ.getExtraParams()) == null || (booleanParamLJIIIIZZ2 = extraParams2.LJIIIIZZ()) == null || !Intrinsics.areEqual(booleanParamLJIIIIZZ2.getValue(), Boolean.TRUE))) {
            Bundle bundleLJIIZILJ = adWebStatBusiness.LJIIZILJ();
            ILandPageLogService iLandPageLogServiceLJ = LandPageLogServiceImpl.LJ();
            if (iLandPageLogServiceLJ != null && (str2 = (String) adWebStatBusiness.LJI.getValue()) != null) {
                HashMap map = new HashMap();
                map.put("container", "bullet");
                map.put("event_name", eventName);
                ISchemaModel kitModel = adWebStatBusiness.LIZ.getKitModel();
                if ((kitModel instanceof C1549160qJ5) && (c1548470qHy = (C1548470qHy) kitModel) != null) {
                    strLIZJ = c1548470qHy.LIZJ();
                } else {
                    strLIZJ = null;
                }
                map.put("enter_from", String.valueOf(strLIZJ));
                iLandPageLogServiceLJ.LIZJ(bundleLJIIZILJ, str2, map);
            }
        }
        AdLynxStatBusiness adLynxStatBusiness = (AdLynxStatBusiness) this.b.get(AdLynxStatBusiness.class);
        if (adLynxStatBusiness != null && (extraParams = adLynxStatBusiness.LIZ.getExtraParams()) != null && (booleanParamLJIIIIZZ = extraParams.LJIIIIZZ()) != null && Intrinsics.areEqual(booleanParamLJIIIIZZ.getValue(), Boolean.TRUE)) {
            Bundle bundleLJIIJ = adLynxStatBusiness.LJIIJ();
            ILandPageLogService iLandPageLogServiceLJ2 = LandPageLogServiceImpl.LJ();
            if (iLandPageLogServiceLJ2 != null && (str = (String) adLynxStatBusiness.LJII.getValue()) != null) {
                HashMap map2 = new HashMap();
                map2.put("container", "bullet");
                AdExtraParamsBundle adExtraParamsBundleLJIIIZ = adLynxStatBusiness.LJIIIZ();
                if (adExtraParamsBundleLJIIIZ == null || (stringParamLJII = adExtraParamsBundleLJIIIZ.LJII()) == null || (value = stringParamLJII.getValue()) == null) {
                    value = "";
                }
                map2.put("channel_name", value);
                AdExtraParamsBundle extraParams3 = adLynxStatBusiness.LIZ.getExtraParams();
                if (extraParams3 != null) {
                    IntegerParam integerParam2 = extraParams3.LJIIL;
                    if (integerParam2 != null) {
                        integerParam = integerParam2;
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("appAdFrom");
                    }
                }
                map2.put("enter_from", String.valueOf(integerParam));
                map2.put("event_name", eventName);
                iLandPageLogServiceLJ2.LIZIZ(bundleLJIIJ, str, map2);
            }
        }
    }

    @Subscribe
    public final void onEvent(C1552100qNp event) {
        String strOptString;
        String strOptString2;
        InterfaceC537170KvI interfaceC537170KvI;
        InterfaceC537170KvI interfaceC537170KvI2;
        Intrinsics.checkNotNullParameter(event, "event");
        if ((this.z instanceof AbsBulletContainerActivity) && Intrinsics.areEqual(event.LIZ, "openLightLandingPage")) {
            JSONObject jSONObject = event.LIZIZ;
            Boolean boolValueOf = null;
            if (jSONObject != null) {
                strOptString = jSONObject.optString("lightWebUrl");
            } else {
                strOptString = null;
            }
            JSONObject jSONObject2 = event.LIZIZ;
            if (jSONObject2 != null) {
                strOptString2 = jSONObject2.optString("clickFrom");
            } else {
                strOptString2 = null;
            }
            InterfaceC1549190qJ8 interfaceC1549190qJ8LIZ = C1033090csi.LIZ.LIZ();
            if (interfaceC1549190qJ8LIZ != null) {
                boolValueOf = Boolean.valueOf(interfaceC1549190qJ8LIZ.LJIIJ(this.z, strOptString, strOptString2));
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                Object obj = event.LJ;
                if ((obj instanceof InterfaceC537170KvI) && (interfaceC537170KvI2 = (InterfaceC537170KvI) obj) != null) {
                    interfaceC537170KvI2.onSuccess(new JSONObject().put("code", 1));
                    return;
                }
                return;
            }
            Object obj2 = event.LJ;
            if (!(obj2 instanceof InterfaceC537170KvI) || (interfaceC537170KvI = (InterfaceC537170KvI) obj2) == null) {
                return;
            }
            interfaceC537170KvI.onSuccess(new JSONObject().put("code", 0));
        }
    }

    @Override // X.AbstractC1549270qJG, com.ss.android.ugc.aweme.ad.bullet.container.IBulletRootContainer
    public final ContextProviderFactory provideContextProviderFactory(Context context) {
        Activity activity;
        Intent intent;
        String strLJIILJJIL;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!(context instanceof Activity) || (activity = (Activity) context) == null || (intent = activity.getIntent()) == null || !intent.getBooleanExtra("is_lynx_landing_page", false)) {
            return null;
        }
        ResourceLoaderService resourceLoaderServiceWith = ResourceLoader.INSTANCE.with("default_bid", "default_bid");
        IAdLandPagePreloadService iAdLandPagePreloadServiceLJIILL = AdLandPagePreloadServiceImpl.LJIILL();
        if (iAdLandPagePreloadServiceLJIILL == null || (strLJIILJJIL = iAdLandPagePreloadServiceLJIILL.LJIILJJIL("lynx_feed")) == null) {
            strLJIILJJIL = "";
        }
        GeckoConfig geckoConfig = resourceLoaderServiceWith.getResourceConfig().getGeckoConfig(strLJIILJJIL);
        GeckoConfig geckoConfig2 = new GeckoConfig(strLJIILJJIL, geckoConfig.getOfflineDir(), geckoConfig.getLoaderDepender(), true, false);
        geckoConfig2.setAccessKey(strLJIILJJIL);
        geckoConfig2.setOfflineDir(geckoConfig.getOfflineDir());
        geckoConfig2.setLoaderDepender(geckoConfig.getLoaderDepender());
        geckoConfig2.setUseGeckoXV4(geckoConfig.getUseGeckoXV4());
        geckoConfig2.setServerMonitor(geckoConfig.getServerMonitor());
        geckoConfig2.setUpdateWhenInit(geckoConfig.getUpdateWhenInit());
        geckoConfig2.setAppLogMonitor(geckoConfig.getAppLogMonitor());
        geckoConfig2.setLocalInfo(geckoConfig.getLocalInfo());
        resourceLoaderServiceWith.registerGeckoConfig(strLJIILJJIL, geckoConfig2);
        ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
        contextProviderFactory.registerProvider(CustomLoaderConfig.class, AFLambdaS329S0000000_31.get$arr$(264));
        return contextProviderFactory;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00c3  */
    @org.greenrobot.eventbus.Subscribe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onEvent(X.C1513630pNm r11) {
        /*
            Method dump skipped, instructions count: 302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bullet.module.ad.AdBulletRootContainer.onEvent(X.0pNm):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdBulletRootContainer(ContextProviderFactory providerFactory, C1549090qIy bulletBusiness) {
        super(providerFactory, bulletBusiness);
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        Intrinsics.checkNotNullParameter(bulletBusiness, "bulletBusiness");
    }

    @Override // X.AbstractC1549270qJG, com.ss.android.ugc.aweme.ad.bullet.container.IBulletRootContainer, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadFail(Uri uri, Throwable e) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
        LJIJ("load_failed");
        super.onLoadFail(uri, e);
    }

    @Override // X.AbstractC1549270qJG, com.ss.android.ugc.aweme.ad.bullet.container.IBulletRootContainer, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        super.onLoadStart(uri, iBulletContainer);
        LJIJI("load_start");
        this.H0 = iBulletContainer;
        this.T = System.currentTimeMillis();
    }

    @Override // X.AbstractC1549270qJG, com.ss.android.ugc.aweme.ad.bullet.container.IBulletRootContainer, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
        UIColorParam uIColorParamLIZJ;
        Integer value;
        Intrinsics.checkNotNullParameter(uri, "uri");
        super.onLoadUriSuccess(uri, iKitViewService);
        LJIJ("load_success");
        SSWebView sSWebView = this.k;
        if (sSWebView != null) {
            sSWebView.setWebScrollListener(new SSWebView.WebScrollListener() { // from class: X.0qIv
                @Override // com.bytedance.ies.bullet.kit.web.SSWebView.WebScrollListener
                public final void onScrollChanged(int i, int i2, int i3, int i4) throws JSONException {
                    GradualChangeLinearLayout gradualChangeLinearLayout = this.a.W;
                    if (gradualChangeLinearLayout != null) {
                        gradualChangeLinearLayout.onScrollChanged(i, i2, i3, i4);
                    }
                    AdBulletRootContainer adBulletRootContainer = this.a;
                    adBulletRootContainer.getClass();
                    if (System.currentTimeMillis() - adBulletRootContainer.V > 1000) {
                        Rifle companion = Rifle.Companion.getInstance();
                        EventType eventType = EventType.BROADCAST;
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("eventName", "scroll");
                        companion.dispatchEvent(eventType, new C1543970qAi(jSONObject, true));
                        adBulletRootContainer.V = System.currentTimeMillis();
                    }
                }
            });
        }
        BDXContainerModel bDXContainerModel = this.n;
        if (bDXContainerModel != null && (uIColorParamLIZJ = bDXContainerModel.LIZJ()) != null && (value = uIColorParamLIZJ.getValue()) != null) {
            int iIntValue = value.intValue();
            GradualChangeLinearLayout gradualChangeLinearLayout = this.W;
            if (gradualChangeLinearLayout != null) {
                gradualChangeLinearLayout.setBackgroundColor(iIntValue);
            }
        }
    }

    @Override // X.AbstractC1549270qJG, com.ss.android.ugc.aweme.ad.bullet.container.IBulletRootContainer, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) throws JSONException {
        ContextProviderFactory contextProviderFactory;
        Intrinsics.checkNotNullParameter(uri, "uri");
        super.onKitViewCreate(uri, iKitViewService);
        if (iKitViewService instanceof IWebKitViewService) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.U = jCurrentTimeMillis;
            C0W9Z c0w9zLIZ = null;
            if (this.p instanceof C1549160qJ5) {
                if (this.T > 0 && jCurrentTimeMillis > 0) {
                    AdWebStatBusiness adWebStatBusiness = (AdWebStatBusiness) this.b.get(AdWebStatBusiness.class);
                    if (adWebStatBusiness != null) {
                        Long lValueOf = Long.valueOf(this.T);
                        Long lValueOf2 = Long.valueOf(this.U);
                        ISchemaModel kitModel = adWebStatBusiness.LIZ.getKitModel();
                        if (kitModel != null && (kitModel instanceof C1549160qJ5) && !adWebStatBusiness.LJFF) {
                            InterfaceC1549190qJ8 interfaceC1549190qJ8LIZ = C1033090csi.LIZ.LIZ();
                            if (interfaceC1549190qJ8LIZ != null) {
                                C1549160qJ5 c1549160qJ5 = (C1549160qJ5) kitModel;
                                String strLJFF = c1549160qJ5.LJFF();
                                int iLJI = c1549160qJ5.LJI();
                                int iLJIILL = adWebStatBusiness.LJIILL();
                                String strLJIIIIZZ = c1549160qJ5.LJIIIIZZ();
                                String value = c1549160qJ5.LJJLIL.getValue();
                                if (TextUtils.isEmpty(value)) {
                                    Long value2 = c1549160qJ5.LJJJJIZL.getValue();
                                    if (value2 != null) {
                                        value = value2.toString();
                                    } else {
                                        value = null;
                                    }
                                }
                                interfaceC1549190qJ8LIZ.LJI(strLJFF, strLJIIIIZZ, iLJI, value, lValueOf, iLJIILL, lValueOf2);
                            }
                            adWebStatBusiness.LJFF = true;
                        }
                    }
                    this.T = 0L;
                    this.U = 0L;
                }
                C1548470qHy c1548470qHy = this.p;
                Intrinsics.checkNotNull(c1548470qHy, "null cannot be cast to non-null type com.ss.android.ugc.aweme.bullet.module.ad.AdWebKitParamsBundle");
                C1549160qJ5 c1549160qJ52 = (C1549160qJ5) c1548470qHy;
                Activity activity = this.z;
                if (activity != null) {
                    C1544440qBT.LIZIZ(activity);
                }
                SSWebView sSWebView = this.k;
                if (sSWebView != null) {
                    C1543710qAI c1543710qAI = new C1543710qAI();
                    c1543710qAI.LIZIZ = String.valueOf(c1549160qJ52.LJJJJIZL.getValue());
                    String value3 = c1549160qJ52.LJJLIIIJL.getValue();
                    if (value3 == null) {
                        value3 = "";
                    }
                    c1543710qAI.LIZJ = value3;
                    c1543710qAI.LIZLLL = c1549160qJ52.LJ();
                    c1543710qAI.LIZ = sSWebView;
                    c0w9zLIZ = C1544440qBT.LIZ(c1543710qAI);
                }
                this.f8779Y = c0w9zLIZ;
            }
            C0LYW c0lyw = this.Z;
            if (c0lyw != null) {
                InterfaceC895170YxM contextProviderFactory2 = iKitViewService.getContextProviderFactory();
                if ((contextProviderFactory2 instanceof ContextProviderFactory) && (contextProviderFactory = (ContextProviderFactory) contextProviderFactory2) != null) {
                    contextProviderFactory.registerHolder(ILoadingView.class, c0lyw);
                }
            }
            C1033090csi.LIZ.LIZ().LJJII(this.H0);
        }
        InterfaceC1550590qLO interfaceC1550590qLO = this.L0;
        if (interfaceC1550590qLO != null) {
            interfaceC1550590qLO.setKitInstanceApi(iKitViewService);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:151:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02de A[Catch: Exception -> 0x02f1, LOOP:0: B:164:0x02d8->B:166:0x02de, LOOP_END, TRY_LEAVE, TryCatch #1 {Exception -> 0x02f1, blocks: (B:155:0x02b2, B:157:0x02b8, B:159:0x02be, B:161:0x02c4, B:163:0x02d4, B:164:0x02d8, B:166:0x02de), top: B:267:0x02b2 }] */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x04fb  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009f  */
    @Override // X.AbstractC1549270qJG, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLoadModelSuccess(android.net.Uri r13, com.bytedance.ies.bullet.service.base.IKitViewService r14, com.bytedance.ies.bullet.service.schema.SchemaModelUnion r15) {
        /*
            Method dump skipped, instructions count: 1306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bullet.module.ad.AdBulletRootContainer.onLoadModelSuccess(android.net.Uri, com.bytedance.ies.bullet.service.base.IKitViewService, com.bytedance.ies.bullet.service.schema.SchemaModelUnion):void");
    }
}
