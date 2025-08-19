package com.bytedance.ies.ugc.aweme.commercialize.splash.service;

import X.C017D;
import X.C03HC;
import X.C1232730i4i;
import X.C1232760i4l;
import X.C1238570iE8;
import X.C1271380j53;
import X.C1279030jHO;
import X.C18NE;
import X.C18U7;
import X.C18UD;
import X.C18VN;
import X.C18WQ;
import X.C19818112Zc;
import X.C19893412ll;
import X.C21332718Tq;
import X.C21337418Vl;
import X.C21339218Wd;
import X.C21340718Ws;
import X.C21340918Wu;
import X.C21341018Wv;
import X.C304500zw;
import X.C411570FyC;
import X.C777590UVm;
import X.InterfaceC1271930j5w;
import X.InterfaceC1569450qpo;
import X.InterfaceC19810412Wd;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.android.base.runtime.depend.IALogDepend;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.SplashPublicLifecycleVM;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.AdSlidesProgressAnimeIntervalExperiment;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.TopViewDoubleSurfaceAB;
import com.bytedance.ies.ugc.aweme.commercialize.splash.component.MFPageChangeComponent;
import com.bytedance.ies.ugc.aweme.commercialize.splash.component.MPFPageChangeComponent;
import com.bytedance.ies.ugc.aweme.commercialize.splash.constant.TopViewSlideType;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.SplashStateMachine;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.common.SplashSDKManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.init.SplashAdInitParamsDependManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.init.interceptor.SplashAdInterceptorManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.monitor.SplashAdBootMonitorTask;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.ies.ugc.aweme.commercialize.splash.show.SplashAdActivity;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdRealtimeHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.splash.api.SplashLiveEnum;
import com.ss.android.ad.splash.core.realtime.SplashAdRealtimeManager;
import com.ss.android.ad.splash.monitor.NormalSplashAdBootMonitor;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.tetris.BaseComponentGroup;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.subjects.BehaviorSubject;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes40.dex */
public final class SplashAdServiceImpl implements ISplashAdService {
    public static volatile SplashAdServiceImpl LIZ;

    public static SplashAdServiceImpl LIZLLL() {
        if (LIZ == null) {
            synchronized (SplashAdServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new SplashAdServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdService
    public final InterfaceC1271930j5w getPreloadManager() {
        return C21332718Tq.LIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdService
    public final BaseComponentGroup<? extends ViewModel> LJIIJJI() {
        return new BaseComponentGroup<ViewModel>() { // from class: X.034j
            @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
            public final String LIZLLL() {
                return "MPFSplashAdGroup";
            }

            @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
            @Deprecated(message = "存在重构实验，新增component需要在该方法add，也要实现IBaseComponentFactory")
            public final void LIZJ() {
                LIZ(new MPFPageChangeComponent());
            }
        };
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdService
    public final void LJIILLIIL() {
        SplashAdInitParamsDependManager.LIZ.LIZ("Preload");
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdService
    public final BaseComponentGroup<? extends ViewModel> LJIIZILJ() {
        return new BaseComponentGroup<ViewModel>() { // from class: X.034i
            @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
            public final String LIZLLL() {
                return "MFSplashAdGroup";
            }

            @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
            @Deprecated(message = "存在重构实验，新增component需要在该方法add，也要实现IBaseComponentFactory")
            public final void LIZJ() {
                LIZ(new MFPageChangeComponent());
            }
        };
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdService
    public final InterfaceC19810412Wd LJJIIJZLJL() {
        return new InterfaceC19810412Wd() { // from class: X.18OZ
            @Override // X.InterfaceC19810412Wd
            public final void LIZIZ(Aweme aweme) {
                String creativeIdStr;
                Long creativeId;
                if (SplashAdServices.getSplashAdService().LJIIIIZZ(aweme)) {
                    IALogDepend iALogDepend = C1544500qBZ.LJIIJJI;
                    if (iALogDepend != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("cid:");
                        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                        if (awemeRawAdLIZIZ != null) {
                            creativeId = awemeRawAdLIZIZ.getCreativeId();
                        } else {
                            creativeId = null;
                        }
                        sb.append(creativeId);
                        sb.append(", errorCode:");
                        sb.append(1);
                        iALogDepend.d("TopViewTrace", StringBuilderCache.release(sb));
                    }
                    IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
                    if (iAppLogDepend != null) {
                        Bundle bundle = new Bundle();
                        bundle.putInt("loadmore_error_code", 1);
                        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
                        if (awemeRawAdLIZIZ2 == null || (creativeIdStr = awemeRawAdLIZIZ2.getCreativeIdStr()) == null) {
                            creativeIdStr = "0";
                        }
                        bundle.putString("cid", creativeIdStr);
                        iAppLogDepend.onEventV3Bundle("topview_loadmore_fail", bundle);
                    }
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:27:0x0058  */
            @Override // X.InterfaceC19810412Wd
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(com.ss.android.ugc.aweme.feed.model.AwemeRawAd r8, org.json.JSONObject r9) throws org.json.JSONException {
                /*
                    r7 = this;
                    java.lang.String r2 = "ad_extra_data"
                    if (r8 == 0) goto Lcb
                    com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo r0 = r8.getSplashInfo()
                    r5 = 0
                    if (r0 == 0) goto L18
                    java.lang.String r0 = r0.getAwesomeSplashId()
                Lf:
                    boolean r0 = android.text.TextUtils.isEmpty(r0)
                    if (r0 != 0) goto Lcb
                    if (r9 == 0) goto Lcb
                    goto L1a
                L18:
                    r0 = r5
                    goto Lf
                L1a:
                    java.lang.String r1 = r9.optString(r2)     // Catch: org.json.JSONException -> Lbc
                    java.lang.String r0 = "optString(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: org.json.JSONException -> Lbc
                    boolean r0 = android.text.TextUtils.isEmpty(r1)     // Catch: org.json.JSONException -> Lbc
                    if (r0 == 0) goto L3d
                    org.json.JSONObject r3 = new org.json.JSONObject     // Catch: org.json.JSONException -> Lbc
                    r3.<init>()     // Catch: org.json.JSONException -> Lbc
                L2e:
                    com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo r0 = r8.getSplashInfo()     // Catch: org.json.JSONException -> Lbc
                    if (r0 == 0) goto L43
                    int r0 = r0.getSplashFeedType()     // Catch: org.json.JSONException -> Lbc
                    java.lang.Integer r5 = java.lang.Integer.valueOf(r0)     // Catch: org.json.JSONException -> Lbc
                    goto L43
                L3d:
                    org.json.JSONObject r3 = new org.json.JSONObject     // Catch: org.json.JSONException -> Lbc
                    r3.<init>(r1)     // Catch: org.json.JSONException -> Lbc
                    goto L2e
                L43:
                    r4 = 1
                    if (r5 == 0) goto L58
                    int r0 = r5.intValue()     // Catch: org.json.JSONException -> Lbc
                    if (r0 != r4) goto L4f
                    java.lang.String r6 = "top_live"
                    goto L5a
                L4f:
                    int r0 = r5.intValue()     // Catch: org.json.JSONException -> Lbc
                    if (r0 != 0) goto L58
                    java.lang.String r6 = "top_view"
                    goto L5a
                L58:
                    java.lang.String r6 = ""
                L5a:
                    com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo r0 = r8.getSplashInfo()     // Catch: org.json.JSONException -> Lbc
                    if (r0 == 0) goto L64
                    java.lang.String r5 = r0.awemeSource     // Catch: org.json.JSONException -> Lbc
                    if (r5 != 0) goto L66
                L64:
                    java.lang.String r5 = "feed"
                L66:
                    com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo r0 = r8.getSplashInfo()     // Catch: org.json.JSONException -> Lbc
                    if (r0 == 0) goto La1
                    int r1 = r0.getTopviewType()     // Catch: org.json.JSONException -> Lbc
                L70:
                    java.lang.String r0 = "source"
                    r3.put(r0, r5)     // Catch: org.json.JSONException -> Lbc
                    java.lang.String r0 = "splash_ad_type"
                    r3.put(r0, r1)     // Catch: org.json.JSONException -> Lbc
                    boolean r0 = android.text.TextUtils.isEmpty(r6)     // Catch: org.json.JSONException -> Lbc
                    if (r0 != 0) goto L85
                    java.lang.String r0 = "scene"
                    r3.put(r0, r6)     // Catch: org.json.JSONException -> Lbc
                L85:
                    java.lang.String r0 = r8.getLogExtra()     // Catch: org.json.JSONException -> Lbc
                    java.lang.Integer r0 = X.C18UY.LIZ(r0)     // Catch: org.json.JSONException -> Lbc
                    if (r0 == 0) goto L98
                    int r1 = r0.intValue()     // Catch: org.json.JSONException -> Lbc
                    java.lang.String r0 = "ad_rit"
                    r3.put(r0, r1)     // Catch: org.json.JSONException -> Lbc
                L98:
                    java.lang.String r1 = "pricing_type"
                    int r0 = r8.getAdType()     // Catch: org.json.JSONException -> Lbc
                    if (r0 != r4) goto La5
                    goto La3
                La1:
                    r1 = -1
                    goto L70
                La3:
                    r4 = 3
                    goto Laa
                La5:
                    int r0 = r8.pricingType     // Catch: org.json.JSONException -> Lbc
                    if (r0 == r4) goto Laa
                    r4 = 2
                Laa:
                    r3.put(r1, r4)     // Catch: org.json.JSONException -> Lbc
                    java.lang.String r1 = "business_type"
                    java.lang.String r0 = "top_ad"
                    r3.put(r1, r0)     // Catch: org.json.JSONException -> Lbc
                    java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r3)     // Catch: org.json.JSONException -> Lbc
                    r9.put(r2, r0)     // Catch: org.json.JSONException -> Lbc
                    return
                Lbc:
                    r4 = move-exception
                    java.lang.String r3 = "org/json/JSONException"
                    java.lang.String r2 = "1"
                    java.lang.String r1 = "c.b.ie.u.aw.com1.spl.log.spl31"
                    java.lang.String r0 = "wraadexd"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
                Lcb:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C18OZ.LIZ(com.ss.android.ugc.aweme.feed.model.AwemeRawAd, org.json.JSONObject):void");
            }
        };
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdService
    public final long LJIILJJIL() {
        return ((Number) AdSlidesProgressAnimeIntervalExperiment.LIZ.getValue()).longValue();
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdService
    public final void LJIJJ() {
        AppContextManager.INSTANCE.getApplicationContext();
        C18WQ c18wq = C18VN.LIZLLL;
        if (c18wq != null) {
            c18wq.LJIIIIZZ();
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdService
    public final BehaviorSubject<TopViewSlideType> LJJIJ() {
        Lazy<SplashPublicLifecycleVM> lazy = SplashPublicLifecycleVM.LJFF;
        return C03HC.LIZ().LIZLLL;
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdService
    public final boolean LIZIZ() {
        Lazy<SplashPublicLifecycleVM> lazy = SplashPublicLifecycleVM.LJFF;
        C21337418Vl value = C03HC.LIZ().LIZIZ.getValue();
        if (value != null) {
            return value.LIZ;
        }
        return false;
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdService
    public final boolean LIZJ() {
        boolean z;
        String strLJII = C21332718Tq.LIZ.LJII();
        if (strLJII != null && strLJII.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdService
    public final int LJFF() {
        InterfaceC1569450qpo interfaceC1569450qpo;
        if (!SplashAdInterceptorManager.LJIIIZ(false) || (interfaceC1569450qpo = C21332718Tq.LIZLLL) == null) {
            return -1;
        }
        return interfaceC1569450qpo.LIZJ();
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdService
    public final int LJII() {
        C18UD c18udLJIJJ = SplashAdServices.getSplashServiceV2().LJIJJ();
        if (c18udLJIJJ != null) {
            return c18udLJIJJ.LJII();
        }
        return -1;
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdService
    public final long LJIL() {
        return (long) (ABManager.getInstance().getFloatValue(true, "ad_slides_animation_duration", 31744, 0.7f) * 1000);
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdService
    public final void LJI() {
        C18U7 c18u7 = NormalSplashAdBootMonitor.LIZ;
        c18u7.LIZJ(SystemClock.uptimeMillis(), "splash_show_dutation");
        c18u7.LIZJ = true;
        Lego.Transaction transaction = Lego.INSTANCE.transaction();
        transaction.add((LegoTask) new SplashAdBootMonitorTask());
        transaction.commit();
        if (SplashAdRealtimeHelper.LIZJ()) {
            SplashAdRealtimeManager.LIZ.getValue().getClass();
            C21340918Wu.LIZ("onFeedFirstView");
            C21339218Wd c21339218WdLIZ = C21341018Wv.LIZ();
            if (c21339218WdLIZ != null) {
                c21339218WdLIZ.LJII = C21340718Ws.LIZ();
            }
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdService
    public final String LJJIFFI() {
        String string;
        String str = "";
        if (!SplashAdInterceptorManager.LJIIIZ(false)) {
            return "";
        }
        InterfaceC1569450qpo interfaceC1569450qpo = C21332718Tq.LIZLLL;
        if (interfaceC1569450qpo != null && (string = Long.valueOf(interfaceC1569450qpo.getId()).toString()) != null) {
            str = string;
        }
        boolean z = SplashStateMachine.LIZLLL.getValue().LIZ.LIZIZ.LIZLLL;
        C1279030jHO c1279030jHO = SplashSDKManager.LIZJ;
        boolean z2 = C777590UVm.LIZ.LIZIZ;
        if (interfaceC1569450qpo == null) {
            if (!z) {
                return "-3";
            }
            if (z2) {
                return str;
            }
            return "-2";
        }
        return str;
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdService
    public final boolean isSplashAdActivity(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return activity instanceof SplashAdActivity;
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdService
    public final void LJJIIJ(boolean z) {
        if (z) {
            SplashAdInterceptorManager.LIZ(5, 5, "from_notification");
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdService
    public final void LIZ(String str) {
        C18UD c18udLJIJJ;
        if (!TextUtils.isEmpty(str) && !C017D.LIZ() && (c18udLJIJJ = SplashAdServices.getSplashServiceV2().LJIJJ()) != null) {
            c18udLJIJJ.LIZ(str);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdService
    public final boolean LJIIIIZZ(Aweme aweme) {
        String awesomeSplashId;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeSplashInfo splashInfo;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (splashInfo = awemeRawAdLIZIZ.getSplashInfo()) != null) {
            awesomeSplashId = splashInfo.getAwesomeSplashId();
        } else {
            awesomeSplashId = null;
        }
        return !TextUtils.isEmpty(awesomeSplashId);
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdService
    public final void LJIJI(Context context) {
        Activity activity;
        if ((context instanceof FragmentActivity) && (activity = (Activity) context) != null && !C1238570iE8.LIZ(activity.getIntent())) {
            SplashAdInterceptorManager.LIZ(1000, 6, "filter_launcher");
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdService
    public final boolean LJJ(AwemeRawAd awemeRawAd) {
        String awesomeSplashId;
        AwemeSplashInfo splashInfo;
        if (awemeRawAd != null && (splashInfo = awemeRawAd.getSplashInfo()) != null) {
            awesomeSplashId = splashInfo.getAwesomeSplashId();
        } else {
            awesomeSplashId = null;
        }
        return !TextUtils.isEmpty(awesomeSplashId);
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdService
    public final boolean LJIIIZ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeSplashInfo splashInfo;
        SplashAdLogger.SHOW.d("TopViewFrameStyleHelper", "resizeVideoView");
        if (!CommonAdDataBaseUtils.LJJJLZIJ(aweme) || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (splashInfo = awemeRawAdLIZIZ.getSplashInfo()) == null || !splashInfo.isShouldResizeVideoView()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdService
    public final boolean LJIILIIL(Aweme aweme) {
        String awesomeSplashId;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeSplashInfo splashInfo;
        AwemeRawAd awemeRawAdLIZIZ2;
        AwemeSplashInfo splashInfo2;
        if (aweme != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (splashInfo2 = awemeRawAdLIZIZ2.getSplashInfo()) != null) {
            awesomeSplashId = splashInfo2.getAwesomeSplashId();
        } else {
            awesomeSplashId = null;
        }
        if (TextUtils.isEmpty(awesomeSplashId) || aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (splashInfo = awemeRawAdLIZIZ.getSplashInfo()) == null || splashInfo.getSplashFeedType() != 0) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdService
    public final boolean LJIILL(Aweme aweme) {
        String awesomeSplashId;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeSplashInfo splashInfo;
        AwemeRawAd awemeRawAdLIZIZ2;
        AwemeSplashInfo splashInfo2;
        if (aweme != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (splashInfo2 = awemeRawAdLIZIZ2.getSplashInfo()) != null) {
            awesomeSplashId = splashInfo2.getAwesomeSplashId();
        } else {
            awesomeSplashId = null;
        }
        if (TextUtils.isEmpty(awesomeSplashId) || aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (splashInfo = awemeRawAdLIZIZ.getSplashInfo()) == null || splashInfo.getSplashFeedType() != 1) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdService
    public final SplashLiveEnum LJIJ(Aweme aweme) {
        AwemeSplashInfo splashInfo;
        if (aweme == null) {
            return SplashLiveEnum.LIVE_STATUS_DEFAULT;
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null && (splashInfo = awemeRawAdLIZIZ.getSplashInfo()) != null) {
            if (splashInfo.hasUpdateLiving) {
                User author = aweme.getAuthor();
                if (author != null && author.isLive()) {
                    return SplashLiveEnum.LIVE_STATUS_LIVING;
                }
                return SplashLiveEnum.LIVE_STATUS_CLOSED;
            }
            return SplashLiveEnum.LIVE_STATUS_DEFAULT;
        }
        return SplashLiveEnum.LIVE_STATUS_DEFAULT;
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdService
    public final boolean LJJII(Aweme aweme) {
        if (((CommonAdDataBaseUtils.LJJJLZIJ(aweme) && ((Boolean) TopViewDoubleSurfaceAB.LIZ.getValue()).booleanValue()) || CommonAdDataBaseUtils.LJJJJJ(aweme)) && !CommonAdDataBaseUtils.LJJJI(aweme)) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdService
    public final boolean LJJIIZI(Intent intent) {
        C21332718Tq c21332718Tq;
        String strLJII;
        Aweme awemeLJIIIIZZ;
        if (!C1238570iE8.LIZ(intent) || (strLJII = (c21332718Tq = C21332718Tq.LIZ).LJII()) == null || strLJII.length() == 0 || (awemeLJIIIIZZ = c21332718Tq.LJIIIIZZ(strLJII)) == null || !awemeLJIIIIZZ.isAd()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdService
    public final void LJIIL(Uri uri) {
        Object objCreateFailure;
        List listAsList;
        Intrinsics.checkNotNullParameter(uri, "uri");
        final String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        ThreadUtils.LIZIZ(new Runnable() { // from class: X.0Jgr
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Unit unit;
                List<WeakReference<InterfaceC502750Jgs>> list = C502780Jgv.LIZIZ;
                String str = string;
                Iterator<WeakReference<InterfaceC502750Jgs>> it = list.iterator();
                while (it.hasNext()) {
                    try {
                        InterfaceC502750Jgs interfaceC502750Jgs = it.next().get();
                        if (interfaceC502750Jgs != null) {
                            interfaceC502750Jgs.LIZIZ(str);
                            unit = Unit.INSTANCE;
                        } else {
                            unit = null;
                        }
                        Result.m1866constructorimpl(unit);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.ut.adr.AdRouterEventMonitor$onHandleDeeplink$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
            }
        });
        String[] strArr = C1271380j53.LIZ;
        try {
            objCreateFailure = (String[]) SettingsManager.getInstance().getValueSafely("splash_deeplink_avoid_key", String[].class, strArr);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.com1.spl.ab.spl52", "g", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Object[] objArr = (Object[]) objCreateFailure;
        if (objArr == null || (listAsList = ArraysKt___ArraysJvmKt.asList(objArr)) == null) {
            listAsList = ArraysKt___ArraysJvmKt.asList(strArr);
        }
        for (Object obj : listAsList) {
            if (StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) obj, false, 2, (Object) null)) {
                if (obj != null) {
                    SplashAdLogger.COMMON.d("handleDeepLink block");
                    SplashAdInterceptorManager.LIZ(20000, 10013, "from_adunion");
                    return;
                }
                return;
            }
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdService
    public final boolean LJJIII(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeSplashInfo splashInfo;
        AwemeSplashInfo.ClickArea clickArea;
        AwemeSplashInfo.LiveParam liveParam;
        List<AwemeSplashInfo.LiveTimeInfo> timeList;
        boolean z = false;
        if (aweme != null && C304500zw.LIZ() > 0 && CommonAdDataBaseUtils.LJJLJ(aweme) && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (splashInfo = awemeRawAdLIZIZ.getSplashInfo()) != null && (clickArea = splashInfo.getClickArea()) != null && (liveParam = clickArea.getLiveParam()) != null && (timeList = liveParam.getTimeList()) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(timeList, 10));
            for (AwemeSplashInfo.LiveTimeInfo liveTimeInfo : timeList) {
                arrayList.add(TuplesKt.to(Long.valueOf(liveTimeInfo.getStart()), Long.valueOf(liveTimeInfo.getEnd())));
            }
            if (arrayList != null && !arrayList.isEmpty()) {
                long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    Pair pair = (Pair) next;
                    if (jCurrentTimeMillis >= ((Number) pair.getFirst()).longValue() && jCurrentTimeMillis <= ((Number) pair.getSecond()).longValue()) {
                        if (next != null) {
                            z = true;
                        }
                    }
                }
                return true ^ z;
            }
        }
        return false;
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdService
    public final void LJIJJLI(Context context, Aweme aweme, long j, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (LJIIIIZZ(aweme)) {
            HashMap map = new HashMap();
            map.put("duration", String.valueOf(j));
            LJIIJ(aweme, "draw_ad", "topview_splash_break", map, null);
            SplashAdServices.LJ().LIZJ(context, aweme, j, i);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdService
    public final boolean LJJI(FragmentActivity activity, Aweme aweme, String eventType, boolean z) {
        String aid;
        String aid2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (z) {
            C1232760i4l c1232760i4lLIZ = C1232730i4i.LIZ(activity);
            c1232760i4lLIZ.getClass();
            c1232760i4lLIZ.b.setValue(eventType);
        }
        C1232760i4l c1232760i4lLIZ2 = C1232730i4i.LIZ(activity);
        String str = "";
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        c1232760i4lLIZ2.getClass();
        c1232760i4lLIZ2.c = true;
        SplashAdLogger splashAdLogger = SplashAdLogger.COMMON;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("shouldIntercept: ");
        sb.append(aid);
        sb.append(' ');
        sb.append(c1232760i4lLIZ2.a.getValue());
        sb.append(' ');
        sb.append(z);
        splashAdLogger.i("InterceptVideoPlay", StringBuilderCache.release(sb));
        boolean zAreEqual = Intrinsics.areEqual(c1232760i4lLIZ2.a.getValue(), Boolean.TRUE);
        if (zAreEqual && C411570FyC.LIZJ) {
            Map<String, Long> map = C411570FyC.LIZ;
            if (aweme != null && (aid2 = aweme.getAid()) != null) {
                str = aid2;
            }
            map.put(str, Long.valueOf(System.currentTimeMillis()));
            C18NE.LIZ(new C19893412ll("intercept_play"));
        }
        return zAreEqual;
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdService
    public final void LJIIJ(Aweme aweme, String tag, String label, Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
        String string;
        AwemeRawAd awemeRawAdLIZIZ;
        Long groupId;
        AwemeRawAd awemeRawAdLIZIZ2;
        AwemeSplashInfo splashInfo;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(label, "label");
        if (LJIIIIZZ(aweme)) {
            if (aweme != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (splashInfo = awemeRawAdLIZIZ2.getSplashInfo()) != null && splashInfo.isTopViewPro()) {
                return;
            }
            InterfaceC1271930j5w preloadManager = SplashAdServices.getSplashAdService().getPreloadManager();
            String string2 = preloadManager.LJIILIIL(AwemeRawAdExtensions.LIZIZ(aweme)).toString();
            String strLJ = preloadManager.LJ(AwemeRawAdExtensions.LIZIZ(aweme));
            Intrinsics.checkNotNullExpressionValue(strLJ, "getSplashAdLogExtra(...)");
            if (aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (groupId = awemeRawAdLIZIZ.getGroupId()) == null || (string = groupId.toString()) == null) {
                string = "0";
            }
            C19818112Zc c19818112ZcLIZ = AdLogService.LJI().LIZ(tag, label, string2, strLJ, string, null);
            c19818112ZcLIZ.LJ(map);
            c19818112ZcLIZ.LIZ(map2);
            c19818112ZcLIZ.LJIIIZ();
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdService
    public final void LJJIIZ(AwemeRawAd awemeRawAd, String tag, String label, Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
        String string;
        Long groupId;
        AwemeSplashInfo splashInfo;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(label, "label");
        if (LJJ(awemeRawAd)) {
            if (awemeRawAd != null && (splashInfo = awemeRawAd.getSplashInfo()) != null && splashInfo.isTopViewPro()) {
                return;
            }
            InterfaceC1271930j5w preloadManager = SplashAdServices.getSplashAdService().getPreloadManager();
            String string2 = preloadManager.LJIILIIL(awemeRawAd).toString();
            String strLJ = preloadManager.LJ(awemeRawAd);
            Intrinsics.checkNotNullExpressionValue(strLJ, "getSplashAdLogExtra(...)");
            if (awemeRawAd == null || (groupId = awemeRawAd.getGroupId()) == null || (string = groupId.toString()) == null) {
                string = "0";
            }
            C19818112Zc c19818112ZcLIZ = AdLogService.LJI().LIZ(tag, label, string2, strLJ, string, null);
            c19818112ZcLIZ.LJ(map);
            c19818112ZcLIZ.LIZ(map2);
            c19818112ZcLIZ.LJIIIZ();
        }
    }
}
