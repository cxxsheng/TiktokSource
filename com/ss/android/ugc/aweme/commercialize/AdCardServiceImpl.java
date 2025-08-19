package com.ss.android.ugc.aweme.commercialize;

import X.AbstractC1506330pC0;
import X.AnonymousClass1939;
import X.AnonymousClass1956;
import X.AnonymousClass1957;
import X.C146D;
import X.C1508560pFb;
import X.C1544540qBd;
import X.C1546420qEf;
import X.C1566420qkv;
import X.C1566440qkx;
import X.C1566490ql2;
import X.C1566660qlJ;
import X.C1567850qnE;
import X.C1570190qr0;
import X.C1573410qwC;
import X.C1573610qwW;
import X.C195K;
import X.C195O;
import X.C195Y;
import X.C21405218j1;
import X.C215288197b;
import X.C2330081G2p;
import X.C929230aBC;
import X.InterfaceC1555210qSq;
import X.InterfaceC21422818lr;
import X.InterfaceC215219194k;
import Y.ACallableS125S0200000_31;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.location.LocationManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.webkit.WebView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.livehostapi.business.IHostLiveAd;
import com.bytedance.android.livehostapi.business.depend.livead.ILiveAdService;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.crash.Npth;
import com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.bytedance.keva.Keva;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.sdk.webview.DMTJsBridge;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ForegroundActivityMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.ad.container.api.AdContainerServiceProvider;
import com.ss.android.ugc.aweme.ad.download.AppDownloadServiceDelegate;
import com.ss.android.ugc.aweme.app.services.CommerceService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.depend.AdCardDependManager;
import com.ss.android.ugc.aweme.commercialize.depend.CommercializeFeedDependImpl;
import com.ss.android.ugc.aweme.commercialize.event.AdCardClose;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.model.ChooseLogAdExtraData;
import com.ss.android.ugc.aweme.commercialize.service.AdRouterTaskFactoryServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeGlueService;
import com.ss.android.ugc.aweme.commercialize.service.ISendTrackService;
import com.ss.android.ugc.aweme.commercialize.utils.AdDataUtilsServiceImpl;
import com.ss.android.ugc.aweme.commercialize.utils.AdOpenUtilsService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.AdH5OptSlowMethodAB;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.experiment.AdBugFixExperiment;
import com.ss.android.ugc.aweme.feed.model.AdQpons;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.CardStruct;
import com.ss.android.ugc.aweme.live.IAdSupportService;
import com.ss.android.ugc.aweme.live.LiveAdSupportService;
import com.ss.android.ugc.aweme.live_ad.ILiveAdOuterService;
import com.ss.android.ugc.aweme.live_ad.LiveAdOuterService;
import com.ss.android.ugc.aweme.live_ad.model.LiveAdItem;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.permission.AwemePermissionUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.AFLambdaS389S0000000_31;
import kotlin.jvm.internal.ALambdaS46S0000100_31;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class AdCardServiceImpl implements IAdCardService {
    public static volatile AdCardServiceImpl LIZ;

    public static AdCardServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (AdCardServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new AdCardServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.IAdCardService
    public final Aweme getCardAweme() {
        return C1566440qkx.i;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.IAdCardService
    public final CardStruct getCardCouponDialogInfo() {
        return C1566440qkx.e;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.IAdCardService
    public final Map<String, String> getCardDataMap() {
        return C1566440qkx.j;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.IAdCardService
    public final CardStruct getCardInfo() {
        return C1566440qkx.d;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.IAdCardService
    public final CardStruct getCardMaskInfo() {
        return C1566440qkx.f;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.IAdCardService
    public final CardStruct getCloudGameCardInfo() {
        return C1566440qkx.g;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.IAdCardService
    public final AnonymousClass1939 getDepend() {
        return new AnonymousClass1939() { // from class: X.0ql9
            @Override // X.AnonymousClass1939
            public final void LJJIFFI() {
            }

            @Override // X.AnonymousClass1939
            public final boolean LJIILLIIL() {
                return C0Y1L.LIZIZ().LJII;
            }

            @Override // X.AnonymousClass1939
            public final boolean LJIJ() {
                return C0Y1L.LIZIZ().LJI;
            }

            @Override // X.AnonymousClass1939
            public final void LJJIJIIJI() {
                C0Y1L.LIZIZ().LJI = true;
            }

            @Override // X.AnonymousClass1939
            public final void LJIIIZ() {
                ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJIIIZ();
            }

            @Override // X.AnonymousClass1939
            public final boolean isLogin() {
                return AccountProxyService.userService().isLogin();
            }

            @Override // X.AnonymousClass1939
            public final void resumePlay() {
                ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).resumePlay();
            }

            @Override // X.AnonymousClass1939
            public final boolean LJJ() {
                String str;
                if (C1566570qlA.LIZIZ) {
                    return C1566570qlA.LIZ;
                }
                C1566570qlA.LIZ = true;
                HashMap map = new HashMap();
                if (C1566570qlA.LIZ) {
                    str = "true";
                } else {
                    str = "false";
                }
                map.put("webview_use_zorder", str);
                Npth.addTags(map);
                C1566570qlA.LIZIZ = true;
                return C1566570qlA.LIZ;
            }

            @Override // X.AnonymousClass1939
            public final void LJIIJJI(Aweme aweme) {
                AdDataUtilsServiceImpl.LJJ().LJIIJJI(aweme);
            }

            @Override // X.AnonymousClass1939
            public final boolean isAwesomeSplashAd(Aweme aweme) {
                return CommonAdDataBaseUtils.LJJJ(aweme);
            }

            @Override // X.AnonymousClass1939
            public final boolean LIZ(Aweme aweme) {
                return AdDataUtilsServiceImpl.LJJ().LIZ(aweme);
            }

            @Override // X.AnonymousClass1939
            public final boolean LJ(Aweme aweme) {
                return AdDataUtilsServiceImpl.LJJ().LJ(aweme);
            }

            @Override // X.AnonymousClass1939
            public final long LJIILIIL(Aweme aweme) {
                return AdDataUtilsServiceImpl.LJJ().LJIILIIL(aweme);
            }

            @Override // X.AnonymousClass1939
            public final String LJIILJJIL(Aweme aweme) {
                return AdDataUtilsServiceImpl.LJJ().LJIILJJIL(aweme);
            }

            @Override // X.AnonymousClass1939
            public final boolean LJIILL(Aweme aweme) {
                return AdDataUtilsServiceImpl.LJJ().LJIILL(aweme);
            }

            @Override // X.AnonymousClass1939
            public final void LJJI(Context context) {
                if (context != null) {
                    AdOpenUtilsService.LIZ().LJIJJLI(context, "click_ad_card", Boolean.TRUE);
                }
            }

            @Override // X.AnonymousClass1939
            public final Bundle LJJII(Aweme aweme) {
                return AdDataUtilsServiceImpl.LJJ().LJIIL(aweme);
            }

            @Override // X.AnonymousClass1939
            public final void LJJIIJ(Aweme aweme) {
                EventBusWrapper.post(new C1566580qlB(aweme, 2));
            }

            @Override // X.AnonymousClass1939
            public final String LIZJ(Aweme aweme) {
                if (aweme == null) {
                    EnsureManager.ensureNotReachHere("AdCardDependImpl: aweme is null");
                }
                String strLIZJ = AdDataUtilsServiceImpl.LJJ().LIZJ(aweme);
                if (strLIZJ == null) {
                    return "";
                }
                return strLIZJ;
            }

            @Override // X.AnonymousClass1939
            public final void LJIJJLI(boolean z) {
                if (z) {
                    EventBusWrapper.post(new C2209551BTa(true, "AdCardDependImpl"));
                } else {
                    EventBusWrapper.post(new C2209551BTa(false, "AdCardDependImpl"));
                }
            }

            @Override // X.AnonymousClass1939
            public final boolean LJJIIJZLJL(Aweme aweme) {
                return AppDownloadServiceDelegate.LJIIL().LJIIJ().isStarted(CommonAdDataBaseUtils.LJIILIIL(aweme));
            }

            @Override // X.AnonymousClass1939
            public final void LJJIII(Aweme aweme) {
                AwemeRawAd awemeRawAdLIZIZ;
                String microAppUrl;
                String schema;
                if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (microAppUrl = awemeRawAdLIZIZ.getMicroAppUrl()) != null) {
                    IMiniAppService service = MiniAppServiceProxy.inst().getService();
                    SchemaInfo.Builder builder = new SchemaInfo.Builder(microAppUrl);
                    String AD = MicroConstants.Scene.AD;
                    Intrinsics.checkNotNullExpressionValue(AD, "AD");
                    builder.scene(AD);
                    builder.bdpLogLaunchFrom("ad");
                    builder.bdpLogLocation("ad_40001_citie");
                    SchemaInfo schemaInfoBuild = builder.build();
                    if (schemaInfoBuild != null) {
                        schema = schemaInfoBuild.toSchema();
                    } else {
                        schema = null;
                    }
                    service.preloadMiniApp(schema);
                }
            }

            @Override // X.AnonymousClass1939
            public final void LJJIIZ(AwemeRawAd awemeRawAd) {
                if (awemeRawAd != null && Intrinsics.areEqual("click", "click")) {
                    ISendTrackService.LIZ.getClass();
                    C930390aD4.LIZ().LIZ("click", awemeRawAd.getClickTrackUrlList(), awemeRawAd.getCreativeId(), awemeRawAd.getLogExtra());
                }
            }

            @Override // X.AnonymousClass1939
            public final boolean LIZIZ(Context context, Aweme aweme) {
                return AdOpenUtilsService.LIZ().LIZIZ(context, aweme);
            }

            @Override // X.AnonymousClass1939
            public final boolean LJI(Context context, Aweme aweme) {
                return AdOpenUtilsService.LIZ().LJI(context, aweme);
            }

            @Override // X.AnonymousClass1939
            public final boolean LJIIJ(Context context, Aweme aweme) {
                return AdOpenUtilsService.LIZ().LJIIJ(context, aweme);
            }

            @Override // X.AnonymousClass1939
            public final Bundle LJIL(Aweme aweme, String cardType) {
                Intrinsics.checkNotNullParameter(cardType, "cardType");
                return AdDataUtilsServiceImpl.LJJ().LJIIIZ(aweme, cardType);
            }

            @Override // X.AnonymousClass1939
            public final boolean LJII(Context context, Aweme aweme) {
                return AdContainerServiceProvider.LIZ().LJIILIIL(new C1554280qRL(context, null, null, false, null, false, null, aweme, 2046));
            }

            @Override // X.AnonymousClass1939
            public final InterfaceC1555710qTe LJIJI(Activity activity, InterfaceC714370RtQ listener) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(listener, "listener");
                return CommercializeFeedDependImpl.LJFF().LJIILLIIL(activity, listener);
            }

            @Override // X.AnonymousClass1939
            public final JSONObject LJJIIZI(Context context, JSONObject params) throws JSONException {
                Intrinsics.checkNotNullParameter(params, "params");
                JSONObject jSONObjectLIZ = C1555440qTD.LIZ(context, params);
                if (jSONObjectLIZ == null) {
                    return new JSONObject();
                }
                return jSONObjectLIZ;
            }

            @Override // X.AnonymousClass1939
            public final void onEventV3(String label, Map<String, String> params) {
                Intrinsics.checkNotNullParameter(label, "label");
                Intrinsics.checkNotNullParameter(params, "params");
                TrackerAttributionWrapper.mobClickHelperOnEventV3(label, params, "com.ss.android.ugc.aweme.commercialize.AdCardDependImpl", "com.ss.android.ugc.aweme.commercialize.AdCardDependImpl", "onEventV3", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
            }

            @Override // X.AnonymousClass1939
            public final void LIZLLL(Context context, C215245195k c215245195k) {
                if (((Boolean) AdH5OptSlowMethodAB.LIZ.getValue()).booleanValue()) {
                    Task.callInBackground(new ACallableS125S0200000_31(context, c215245195k, 17));
                } else {
                    FeedRawAdLogServiceImpl.LJLLI().LIZLLL(context, c215245195k);
                }
            }

            @Override // X.AnonymousClass1939
            public final void LJJIJIL(UrlModel urlModel, Aweme aweme) {
                Long creativeId;
                if (aweme != null && AwemeRawAdExtensions.LIZIZ(aweme) != null && Intrinsics.areEqual("othershow", "othershow")) {
                    ISendTrackService.LIZ.getClass();
                    ISendTrackService iSendTrackServiceLIZ = C930390aD4.LIZ();
                    AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                    String logExtra = null;
                    if (awemeRawAdLIZIZ != null) {
                        creativeId = awemeRawAdLIZIZ.getCreativeId();
                    } else {
                        creativeId = null;
                    }
                    AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
                    if (awemeRawAdLIZIZ2 != null) {
                        logExtra = awemeRawAdLIZIZ2.getLogExtra();
                    }
                    iSendTrackServiceLIZ.LIZ("othershow", urlModel, creativeId, logExtra);
                }
            }

            @Override // X.AnonymousClass1939
            public final void LJJIJIIJIL(Aweme aweme, String cardType) {
                CardStruct cardStructLJJIJ;
                Intrinsics.checkNotNullParameter(cardType, "cardType");
                C1566440qkx.d = CommonAdDataBaseUtils.LJJIJ(aweme, cardType);
                C1566440qkx.e = CommonAdDataBaseUtils.LJIIZILJ(aweme);
                C1566440qkx.h = 1;
                C1566440qkx.i = aweme;
                if (((Number) AdBugFixExperiment.LIZ.getValue()).intValue() == 0) {
                    if (AdDataUtilsServiceImpl.LJJ().LJIL(aweme) == null && (cardStructLJJIJ = CommonAdDataBaseUtils.LJJIJ(aweme, cardType)) != null) {
                        C1566440qkx.j.put(cardType, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(cardStructLJJIJ.getCardData()));
                    }
                } else {
                    CardStruct cardStructLJJIJ2 = CommonAdDataBaseUtils.LJJIJ(aweme, cardType);
                    if (cardStructLJJIJ2 != null) {
                        C1566440qkx.j.put(cardType, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(cardStructLJJIJ2.getCardData()));
                    }
                }
                LJJIII(aweme);
            }

            @Override // X.AnonymousClass1939
            public final boolean LJFF(Context context, Aweme aweme, int i) {
                return AdOpenUtilsService.LIZ().LJFF(context, aweme, i);
            }

            @Override // X.AnonymousClass1939
            public final void LJIIL(Context context, Aweme aweme, int i) {
                Intrinsics.checkNotNullParameter(context, "context");
                if (aweme != null && AwemeRawAdExtensions.LIZIZ(aweme) != null) {
                    AdOpenUtilsService.LIZ().LJIIL(context, aweme, i);
                }
            }

            @Override // X.AnonymousClass1939
            public final void LJIIZILJ(Context context, Aweme aweme, String refer) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(refer, "refer");
                FeedRawAdLogServiceImpl.LJLLI().LJIJJLI(context, aweme);
                FeedRawAdLogServiceImpl.LJLLI().LJJIIJZLJL(context, aweme, refer, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("sub_refer", "button_native")));
            }

            /* JADX WARN: Removed duplicated region for block: B:12:0x002b A[PHI: r6
              0x002b: PHI (r6v5 java.lang.String) = (r6v0 java.lang.String), (r6v6 java.lang.String) binds: [B:11:0x0029, B:9:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:16:0x0037 A[PHI: r6
              0x0037: PHI (r6v1 java.lang.String) = (r6v0 java.lang.String), (r6v5 java.lang.String), (r6v5 java.lang.String) binds: [B:11:0x0029, B:13:0x002f, B:15:0x0035] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:18:0x003a A[PHI: r6 r7
              0x003a: PHI (r6v4 java.lang.String) = (r6v1 java.lang.String), (r6v5 java.lang.String) binds: [B:17:0x0038, B:15:0x0035] A[DONT_GENERATE, DONT_INLINE]
              0x003a: PHI (r7v3 java.lang.String) = (r7v0 java.lang.String), (r7v4 java.lang.String) binds: [B:17:0x0038, B:15:0x0035] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:24:0x004c A[PHI: r6 r7
              0x004c: PHI (r6v2 java.lang.String) = (r6v1 java.lang.String), (r6v4 java.lang.String), (r6v4 java.lang.String), (r6v4 java.lang.String) binds: [B:17:0x0038, B:19:0x003e, B:21:0x0044, B:23:0x004a] A[DONT_GENERATE, DONT_INLINE]
              0x004c: PHI (r7v1 java.lang.String) = (r7v0 java.lang.String), (r7v3 java.lang.String), (r7v3 java.lang.String), (r7v3 java.lang.String) binds: [B:17:0x0038, B:19:0x003e, B:21:0x0044, B:23:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // X.AnonymousClass1939
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJIJJ(android.content.Context r11, com.ss.android.ugc.aweme.feed.model.Aweme r12, java.lang.String r13) {
                /*
                    r10 = this;
                    java.lang.String r0 = "context"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
                    java.lang.String r1 = "refer"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r1)
                    com.ss.android.ugc.aweme.commercialize.log.IAdLogService r3 = com.ss.android.ugc.aweme.commercialize.log.AdLogService.LJI()
                    java.lang.String r4 = "draw_ad"
                    java.lang.String r5 = "click_call"
                    java.lang.String r2 = ""
                    if (r12 == 0) goto L28
                    com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r12)
                    if (r0 == 0) goto L28
                    java.lang.Long r0 = r0.getCreativeId()
                    if (r0 == 0) goto L28
                    java.lang.String r6 = r0.toString()
                    if (r6 != 0) goto L2b
                L28:
                    r6 = r2
                    if (r12 == 0) goto L37
                L2b:
                    com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r12)
                    if (r0 == 0) goto L37
                    java.lang.String r7 = r0.getLogExtra()
                    if (r7 != 0) goto L3a
                L37:
                    r7 = r2
                    if (r12 == 0) goto L4c
                L3a:
                    com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r12)
                    if (r0 == 0) goto L4c
                    java.lang.Long r0 = r0.getGroupId()
                    if (r0 == 0) goto L4c
                    java.lang.String r8 = r0.toString()
                    if (r8 != 0) goto L4d
                L4c:
                    r8 = r2
                L4d:
                    r9 = 0
                    X.12Zc r0 = r3.LIZ(r4, r5, r6, r7, r8, r9)
                    r0.LIZLLL(r13, r1)
                    r0.LJIIIZ()
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1566560ql9.LJIJJ(android.content.Context, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String):void");
            }

            @Override // X.AnonymousClass1939
            public final void LJJIJ(Context context, Aweme aweme, JSONObject params, JSONObject res) throws JSONException {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(res, "res");
                C1566420qkv.LIZ(context, params, res);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commercialize.IAdCardService
    public final void onLiveViewHolderSelected() {
        C1570190qr0.LIZ = SystemClock.elapsedRealtime();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.IAdCardService
    public final InterfaceC215219194k provideAdHalfWebPageControllerBuilder() {
        return new C195O();
    }

    public static IAdCardService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdCardService.class, false);
        if (serviceFromMap != null) {
            return (IAdCardService) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.IAdCardService
    public final void setCardAweme(Aweme aweme) {
        C1566440qkx.i = aweme;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.IAdCardService
    public final void setCardInfo(CardStruct cardStruct) {
        C1566440qkx.d = cardStruct;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.IAdCardService
    public final void setCardMaskInfo(CardStruct cardStruct) {
        C1566440qkx.f = cardStruct;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.IAdCardService
    public final void setCardType(int i) {
        C1566440qkx.h = i;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.IAdCardService
    public final void setCloudGameCardInfo(CardStruct cardStruct) {
        C1566440qkx.g = cardStruct;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.IAdCardService
    public final boolean useFadeInAnimImageCard(CardStruct cardStruct) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.IAdCardService
    public final InterfaceC1555210qSq createAdCardMethod(WeakReference<Context> contextRef) {
        Intrinsics.checkNotNullParameter(contextRef, "contextRef");
        return new C1566440qkx(contextRef, null);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.IAdCardService
    public final IBridgeMethod createGetLiveRoomInfoMethod(final ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new BaseBridgeMethod(providerFactory) { // from class: X.0qky
            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return "getLiveRoomInfo";
            }

            @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(providerFactory);
                Intrinsics.checkNotNullParameter(providerFactory, "contextProviderFactory");
            }

            @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod
            public final void handle(JSONObject params, BaseBridgeMethod.IReturn iReturn) throws JSONException {
                JSONObject currentRoomInfo;
                String strLJIILIIL;
                long creativeId;
                Map<String, C19FN> cardsInfo;
                C19FN c19fn;
                ILiveAdService iLiveAdService;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                Activity topActivity = ActivityStack.getTopActivity();
                if (topActivity instanceof FragmentActivity) {
                    JSONObject jSONObject = new JSONObject();
                    ILiveService liveService = TTLiveService.getLiveService();
                    LiveAdItem liveAdItemLJIIJ = null;
                    if (liveService != null && (iLiveAdService = (ILiveAdService) liveService.liveAdService(ILiveAdService.class)) != null) {
                        currentRoomInfo = iLiveAdService.getCurrentRoomInfo((FragmentActivity) topActivity);
                    } else {
                        currentRoomInfo = null;
                    }
                    if (currentRoomInfo == null) {
                        jSONObject.put("code", 0);
                        iReturn.onFailed(-1, "context is not FragmentActivity");
                        return;
                    }
                    jSONObject.put("code", 1);
                    try {
                        ILiveAdOuterService iLiveAdOuterServiceLJIIL = LiveAdOuterService.LJIIL();
                        String strOptString = currentRoomInfo.optString("room_id");
                        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                        liveAdItemLJIIJ = iLiveAdOuterServiceLJIIL.LJIIJ(Long.parseLong(strOptString));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.web.j.get80", "h", "java/lang/Exception", ProfileManager.VERSION);
                        AdALogHelper.LIZIZ("FE-getLiveRoomInfo", "room_id为空");
                    }
                    String strOptString2 = currentRoomInfo.optString("log_extra");
                    if (!TextUtils.isEmpty(strOptString2)) {
                        currentRoomInfo.putOpt("origin_log_extra", strOptString2);
                    }
                    if (liveAdItemLJIIJ == null || (cardsInfo = liveAdItemLJIIJ.getCardsInfo()) == null || (c19fn = cardsInfo.get("6")) == null || (strLJIILIIL = c19fn.LJIILIIL()) == null) {
                        strLJIILIIL = "";
                    }
                    currentRoomInfo.putOpt("log_extra", strLJIILIIL);
                    String strOptString3 = currentRoomInfo.optString("creative_id");
                    if (!TextUtils.isEmpty(strOptString3)) {
                        currentRoomInfo.putOpt("origin_creative_id", strOptString3);
                        currentRoomInfo.putOpt("origin_value", strOptString3);
                    }
                    long creativeId2 = 0;
                    if (liveAdItemLJIIJ != null) {
                        if (liveAdItemLJIIJ.getCreativeId() != 0) {
                            creativeId = liveAdItemLJIIJ.getCreativeId();
                        }
                        jSONObject.put("live_room_info", currentRoomInfo);
                        iReturn.onRawSuccess(jSONObject);
                    }
                    creativeId = 0;
                    currentRoomInfo.putOpt("creative_id", Long.valueOf(creativeId));
                    if (liveAdItemLJIIJ != null) {
                        creativeId2 = liveAdItemLJIIJ.getCreativeId();
                    }
                    currentRoomInfo.putOpt("value", Long.valueOf(creativeId2));
                    jSONObject.put("live_room_info", currentRoomInfo);
                    iReturn.onRawSuccess(jSONObject);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commercialize.IAdCardService
    public final IBridgeMethod createRequestPermissionMethod(final ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new AbstractC1506330pC0(providerFactory) { // from class: X.0qYR
            public final String a;

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(providerFactory);
                Intrinsics.checkNotNullParameter(providerFactory, "contextProviderFactory");
                this.a = "requestPermission";
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(final JSONObject params, final InterfaceC537170KvI iReturn) throws JSONException {
                Activity activity;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                Context context = getContext();
                if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                    JSONArray jSONArrayOptJSONArray = params.optJSONArray("permission_list");
                    if (jSONArrayOptJSONArray != null) {
                        ArrayList arrayList = new ArrayList();
                        int length = jSONArrayOptJSONArray.length();
                        for (int i = 0; i < length; i++) {
                            Object obj = jSONArrayOptJSONArray.get(i);
                            if (obj instanceof Integer) {
                                ArrayList<String> arrayList2 = C686002fH.LIZ.get(Integer.valueOf(((Number) obj).intValue()));
                                if (arrayList2 != null) {
                                    Iterator<String> it = arrayList2.iterator();
                                    while (it.hasNext()) {
                                        arrayList.add(it.next());
                                    }
                                }
                            }
                        }
                        int size = arrayList.size();
                        String[] strArr = new String[size];
                        for (int i2 = 0; i2 < size; i2++) {
                            strArr[i2] = "";
                        }
                        String[] strArr2 = (String[]) arrayList.toArray(strArr);
                        if (strArr2 != null) {
                            AwemePermissionUtils.LIZLLL(activity, strArr2, new C0L2B() { // from class: X.0qYS
                                @Override // X.C0L2B
                                public final void onPermissionDenied() throws JSONException {
                                    InterfaceC537170KvI interfaceC537170KvI = iReturn;
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("code", 0);
                                    interfaceC537170KvI.onSuccess(jSONObject);
                                }

                                @Override // X.C0L2B
                                public final void onPermissionGranted() throws JSONException {
                                    Object systemService;
                                    Context context2;
                                    InterfaceC537170KvI interfaceC537170KvI = iReturn;
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("code", 1);
                                    interfaceC537170KvI.onSuccess(jSONObject);
                                    C1558680qYR c1558680qYR = this;
                                    JSONObject jSONObject2 = params;
                                    c1558680qYR.getClass();
                                    JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("permission_list");
                                    if (jSONArrayOptJSONArray2 != null) {
                                        int length2 = jSONArrayOptJSONArray2.length();
                                        for (int i3 = 0; i3 < length2; i3++) {
                                            if (Intrinsics.areEqual(jSONArrayOptJSONArray2.get(i3), (Object) 1)) {
                                                Context context3 = c1558680qYR.getContext();
                                                if (context3 != null) {
                                                    systemService = context3.getSystemService("location");
                                                } else {
                                                    systemService = null;
                                                }
                                                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.location.LocationManager");
                                                if (!((LocationManager) systemService).isProviderEnabled("gps") && (context2 = c1558680qYR.getContext()) != null) {
                                                    Intent intent = new Intent("android.settings.LOCATION_SOURCE_SETTINGS");
                                                    intent.addFlags(268435456);
                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context2, intent);
                                                    return;
                                                }
                                                return;
                                            }
                                        }
                                    }
                                }
                            });
                            return;
                        }
                    }
                    iReturn.onFailed(0, "permission list is null");
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commercialize.IAdCardService
    public final BaseAdFeedComponent getV1CardComponent(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new AdV1CardComponent(provider);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.IAdCardService
    public final void registerIsRewardedMethod(DMTJsBridge dmtJsBridge) {
        Intrinsics.checkNotNullParameter(dmtJsBridge, "dmtJsBridge");
        dmtJsBridge.registerJavaMethod("isRewarded", new C2330081G2p(dmtJsBridge));
    }

    @Override // com.ss.android.ugc.aweme.commercialize.IAdCardService
    public final boolean isUseNoBackgroundCloseBtn(CardStruct cardStruct) {
        if (cardStruct == null || 2 != cardStruct.getCardStyle() || 4 == cardStruct.getCardType()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.IAdCardService
    public final void registerGetShakeSettingsStatusMethod(DMTJsBridge dmtJsBridge) {
        Intrinsics.checkNotNullParameter(dmtJsBridge, "dmtJsBridge");
        final IESJsBridge iesJsBridge = dmtJsBridge.getIesJsBridge();
        new BaseCommonJavaMethod(iesJsBridge) { // from class: X.0crO
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) throws JSONException {
                Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("shake_widget", 0);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("closeShakeIfNeed", kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getBoolean("closeShakeIfNeed", false));
                jSONObject2.put("isComplianceShakeEnabled", false);
                jSONObject2.put("stringWithShake", kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getString("stringWithShake", ""));
                if (iReturn != null) {
                    iReturn.onSuccess(jSONObject2);
                }
            }
        };
        final IESJsBridge iesJsBridge2 = dmtJsBridge.getIesJsBridge();
        dmtJsBridge.registerJavaMethod("getShakeComplianceParameters", new BaseCommonJavaMethod(iesJsBridge2) { // from class: X.0crO
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) throws JSONException {
                Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("shake_widget", 0);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("closeShakeIfNeed", kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getBoolean("closeShakeIfNeed", false));
                jSONObject2.put("isComplianceShakeEnabled", false);
                jSONObject2.put("stringWithShake", kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getString("stringWithShake", ""));
                if (iReturn != null) {
                    iReturn.onSuccess(jSONObject2);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.commercialize.IAdCardService
    public final void registerSetShakeComplianceParametersMethod(DMTJsBridge dmtJsBridge) {
        Intrinsics.checkNotNullParameter(dmtJsBridge, "dmtJsBridge");
        final IESJsBridge iesJsBridge = dmtJsBridge.getIesJsBridge();
        new BaseCommonJavaMethod(iesJsBridge) { // from class: X.0crJ
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) throws JSONException {
                Boolean boolValueOf;
                Keva repo = Keva.getRepo("shake_widget");
                if (jSONObject != null && (boolValueOf = Boolean.valueOf(JSONObjectProtectorUtils.getBoolean(jSONObject, "closeShakeIfNeed"))) != null && repo != null) {
                    repo.storeBoolean("closeShakeIfNeed", boolValueOf.booleanValue());
                    repo.storeLong("splash_shake_switch_time", System.currentTimeMillis());
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("success", 1);
                if (iReturn != null) {
                    iReturn.onSuccess(jSONObject2);
                }
            }
        };
        final IESJsBridge iesJsBridge2 = dmtJsBridge.getIesJsBridge();
        dmtJsBridge.registerJavaMethod("setShakeComplianceParameters", new BaseCommonJavaMethod(iesJsBridge2) { // from class: X.0crJ
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) throws JSONException {
                Boolean boolValueOf;
                Keva repo = Keva.getRepo("shake_widget");
                if (jSONObject != null && (boolValueOf = Boolean.valueOf(JSONObjectProtectorUtils.getBoolean(jSONObject, "closeShakeIfNeed"))) != null && repo != null) {
                    repo.storeBoolean("closeShakeIfNeed", boolValueOf.booleanValue());
                    repo.storeLong("splash_shake_switch_time", System.currentTimeMillis());
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("success", 1);
                if (iReturn != null) {
                    iReturn.onSuccess(jSONObject2);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.commercialize.IAdCardService
    public final Set<InterfaceC21422818lr> createShowStrategy(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        boolean zLJFF = CommerceService.LJIILLIIL().LJFF(provider.getAweme());
        if (!zLJFF) {
            linkedHashSet.add(C21405218j1.LIZ(new ALambdaS46S0000100_31(C1566660qlJ.LIZ(provider.getAweme()) * 1000, 1)));
        }
        if (CommonAdDataBaseUtils.LJJLIIIJJI(provider.getAweme())) {
            C1573410qwC c1573410qwC = new C1573410qwC();
            c1573410qwC.LIZJ = new ALambdaS862S0100000_31(provider, 307);
            linkedHashSet.add(c1573410qwC);
        }
        if (zLJFF) {
            C1573610qwW c1573610qwW = new C1573610qwW();
            c1573610qwW.LIZJ = AFLambdaS329S0000000_31.get$arr$(275);
            linkedHashSet.add(c1573610qwW);
        } else if (CommonAdDataBaseUtils.LJJLIIIJJI(provider.getAweme())) {
            C1573610qwW c1573610qwW2 = new C1573610qwW();
            c1573610qwW2.LIZJ = new ALambdaS862S0100000_31(provider, 308);
            linkedHashSet.add(c1573610qwW2);
            return linkedHashSet;
        }
        return linkedHashSet;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.commercialize.IAdCardService
    public final List<IBridgeMethod> getInjectBridgeForRifle(final ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        AFLambdaS389S0000000_31 aFLambdaS389S0000000_31 = AFLambdaS389S0000000_31.get$arr$(97);
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new BaseBridgeMethod(providerFactory) { // from class: X.14NR
            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return "openAdLiveLandingPage";
            }

            @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(providerFactory);
                Intrinsics.checkNotNullParameter(providerFactory, "contextProviderFactory");
            }

            @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod
            public final void handle(JSONObject params, BaseBridgeMethod.IReturn iReturn) throws JSONException {
                String strOptString;
                String strOptString2;
                String strOptString3;
                boolean zOptBoolean;
                FragmentActivity fragmentActivity;
                FragmentManager supportFragmentManager;
                long id;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                JSONObject jSONObject = new JSONObject();
                IAdSupportService iAdSupportServiceLJIJ = LiveAdSupportService.LJIJ();
                jSONObject.put("web_status", 0);
                String strOptString4 = params.optString("web_url");
                String strOptString5 = params.optString("lynx_url");
                String strOptString6 = params.optString("web_title");
                String str = iAdSupportServiceLJIJ.LJII().get(params.optString("card_data_type", "8"));
                boolean zOptBoolean2 = params.optBoolean("is_portrait", true);
                if (!TextUtils.isEmpty(str)) {
                    JSONObject jSONObject2 = new JSONObject(str);
                    zOptBoolean2 = jSONObject2.optBoolean("is_portrait", true);
                    zOptBoolean = jSONObject2.optBoolean("card_shown");
                    strOptString3 = jSONObject2.optString("enter_from_merge");
                    Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                    strOptString = jSONObject2.optString("enter_method");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    strOptString2 = jSONObject2.optString("card_id");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                } else {
                    strOptString = "";
                    strOptString2 = "";
                    strOptString3 = "";
                    zOptBoolean = false;
                }
                Activity activityLIZIZ = ForegroundActivityMonitor.LIZIZ();
                if (activityLIZIZ == null) {
                    return;
                }
                Intrinsics.checkNotNull(strOptString4);
                if (strOptString4.length() <= 0) {
                    Intrinsics.checkNotNull(strOptString5);
                    if (strOptString5.length() <= 0) {
                        iReturn.onFailed(-1, "webUrl is null");
                        return;
                    }
                }
                String ownerUserIdString = null;
                if ((activityLIZIZ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLIZIZ) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
                    IHostLiveAd iHostLiveAdLJIILIIL = C1606010rmm.LIZIZ.LJIILIIL();
                    if (iHostLiveAdLJIILIIL != null) {
                        Bundle bundle = new Bundle();
                        Room roomLJII = LiveAdOuterService.LJIIL().LJII();
                        if (roomLJII != null) {
                            id = roomLJII.getId();
                        } else {
                            id = 0;
                        }
                        bundle.putLong("room_id", id);
                        UserIdCompat.Companion companion = UserIdCompat.Companion;
                        Room roomLJII2 = LiveAdOuterService.LJIIL().LJII();
                        if (roomLJII2 != null) {
                            ownerUserIdString = roomLJII2.getOwnerUserIdString();
                        }
                        bundle.putLong("anchor_id", companion.toAwemeUserId(ownerUserIdString));
                        bundle.putString("lynx_url", strOptString5);
                        bundle.putString("url", strOptString4);
                        bundle.putString(MiPushMessage.KEY_TITLE, strOptString6);
                        bundle.putBoolean("is_portrait", zOptBoolean2);
                        bundle.putBoolean("card_shown", zOptBoolean);
                        bundle.putString("enter_from_merge", strOptString3);
                        bundle.putString("enter_method", strOptString);
                        bundle.putString("card_id", strOptString2);
                        InterfaceC1449520niN liveAdLandingPageDialogFragment = iHostLiveAdLJIILIIL.getLiveAdLandingPageDialogFragment(activityLIZIZ, bundle, supportFragmentManager);
                        if (liveAdLandingPageDialogFragment != null) {
                            liveAdLandingPageDialogFragment.show();
                        }
                    }
                    jSONObject.put("web_status", 1);
                    iReturn.onSuccess(jSONObject);
                }
            }
        });
        List<IBridgeMethod> listLIZ = C215288197b.LIZIZ.LIZ(providerFactory);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLIZ) {
            if (((Boolean) aFLambdaS389S0000000_31.invoke(((IGenericBridgeMethod) obj).getName())).booleanValue()) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt___CollectionsKt.plus((Collection) listMutableListOf, (Iterable) arrayList);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.IAdCardService
    public final List<IBridgeMethod> getNeedInjectJsBridge(ContextProviderFactory providerFactory) {
        IBulletContainer iBulletContainer;
        IKitViewService kitView;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        ArrayList arrayList = new ArrayList();
        Object objProvideInstance = providerFactory.provideInstance(IESJsBridge.class);
        if (objProvideInstance == null && ((iBulletContainer = (IBulletContainer) providerFactory.provideInstance(IBulletContainer.class)) == null || (kitView = iBulletContainer.getKitView()) == null || (objProvideInstance = kitView.realView()) == null || !(objProvideInstance instanceof WebView))) {
            objProvideInstance = null;
        }
        C1508560pFb c1508560pFb = new C1508560pFb(new WeakReference(providerFactory.provideInstance(Context.class)));
        if (objProvideInstance != null) {
            objProvideInstance.hashCode();
        }
        arrayList.add(C1544540qBd.LIZ(providerFactory, IBridgeMethod.Access.PRIVATE, c1508560pFb, "openAdLiveLandingPage"));
        arrayList.add(new C1566490ql2(providerFactory));
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.IAdCardService
    public final void registerAdCommonJsMethod(final WeakReference<Context> mContextRef, final DMTJsBridge dmtJsBridge) {
        Intrinsics.checkNotNullParameter(mContextRef, "mContextRef");
        Intrinsics.checkNotNullParameter(dmtJsBridge, "dmtJsBridge");
        new BaseCommonJavaMethod(mContextRef, dmtJsBridge) { // from class: X.0qTB
            public static final /* synthetic */ int b = 0;
            public final WeakReference<Context> a;

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            /* JADX WARN: Illegal instructions before constructor call */
            {
                IESJsBridge iesJsBridge;
                if (dmtJsBridge != null) {
                    iesJsBridge = dmtJsBridge.getIesJsBridge();
                } else {
                    iesJsBridge = null;
                }
                super(iesJsBridge);
                this.a = mContextRef;
                if (dmtJsBridge != null) {
                    IESJsBridge iesJsBridge2 = dmtJsBridge.getIesJsBridge();
                    if (iesJsBridge2 != null) {
                        iesJsBridge2.registerJavaMethod("sendAdLog", this);
                        iesJsBridge2.registerJavaMethod("messageTip", this);
                        iesJsBridge2.registerJavaMethod("openAdUrl", this);
                    }
                    dmtJsBridge.registerJavaMethod("sendAdLog", this);
                    dmtJsBridge.registerJavaMethod("messageTip", this);
                    dmtJsBridge.registerJavaMethod("openAdUrl", this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:112:0x02cd  */
            /* JADX WARN: Removed duplicated region for block: B:25:0x008a  */
            /* JADX WARN: Removed duplicated region for block: B:28:0x00a1 A[ADDED_TO_REGION] */
            /* JADX WARN: Removed duplicated region for block: B:34:0x00bb  */
            /* JADX WARN: Removed duplicated region for block: B:43:0x014a  */
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void handle(org.json.JSONObject r22, com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod.IReturn r23) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 802
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1555420qTB.handle(org.json.JSONObject, com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod$IReturn):void");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commercialize.IAdCardService
    public final void registerCommercePageMethod(final WeakReference<Context> mContextRef, DMTJsBridge dmtJsBridge) {
        Intrinsics.checkNotNullParameter(mContextRef, "mContextRef");
        Intrinsics.checkNotNullParameter(dmtJsBridge, "dmtJsBridge");
        dmtJsBridge.registerJavaMethod("ecommercePageToLive", new IJavaMethod(mContextRef) { // from class: X.0abr
            public final WeakReference<Context> a;

            {
                Intrinsics.checkNotNullParameter(mContextRef, "contextRef");
                this.a = mContextRef;
            }

            @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
            public final void call(JsMsg msg, JSONObject res) throws JSONException, NumberFormatException {
                String strOptString;
                String strOptString2;
                String strOptString3;
                String strOptString4;
                String strOptString5;
                String strOptString6;
                String strOptString7;
                Long lValueOf;
                String strOptString8;
                Long lValueOf2;
                String strOptString9;
                String queryParameter;
                String strOptString10;
                String strOptString11;
                String strOptString12;
                Intrinsics.checkNotNullParameter(msg, "msg");
                Intrinsics.checkNotNullParameter(res, "res");
                JSONObject jSONObject = msg.params;
                String strOptString13 = null;
                if (jSONObject != null) {
                    strOptString = jSONObject.optString("open_url");
                } else {
                    strOptString = null;
                }
                if (!TextUtils.isEmpty(strOptString)) {
                    Uri.Builder builderBuildUpon = Uri.parse(strOptString).buildUpon();
                    JSONObject jSONObject2 = msg.params;
                    if (jSONObject2 != null) {
                        strOptString2 = jSONObject2.optString("creative_id");
                    } else {
                        strOptString2 = null;
                    }
                    Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("creative_id", strOptString2);
                    JSONObject jSONObject3 = msg.params;
                    if (jSONObject3 != null) {
                        strOptString3 = jSONObject3.optString("log_extra");
                    } else {
                        strOptString3 = null;
                    }
                    Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("log_extra", strOptString3);
                    JSONObject jSONObject4 = msg.params;
                    if (jSONObject4 != null) {
                        strOptString4 = jSONObject4.optString("ad_id");
                    } else {
                        strOptString4 = null;
                    }
                    Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("ad_id", strOptString4);
                    JSONObject jSONObject5 = msg.params;
                    if (jSONObject5 != null) {
                        strOptString5 = jSONObject5.optString("aweme_id");
                    } else {
                        strOptString5 = null;
                    }
                    Uri.Builder builderAppendQueryParameter4 = builderAppendQueryParameter3.appendQueryParameter("live.intent.extra.ENTER_AWEME_ID", strOptString5);
                    JSONObject jSONObject6 = msg.params;
                    JSONObject jSONObject7 = new JSONObject();
                    if (jSONObject6 != null) {
                        try {
                            strOptString6 = jSONObject6.optString("log_extra");
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.web.j.com207", "giek", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    } else {
                        strOptString6 = null;
                    }
                    jSONObject7.put("logExtra", strOptString6);
                    if (jSONObject6 != null) {
                        strOptString12 = jSONObject6.optString("creative_id");
                    } else {
                        strOptString12 = null;
                    }
                    jSONObject7.put("creativeID", strOptString12);
                    Uri uriBuild = builderAppendQueryParameter4.appendQueryParameter("IESLiveEffectAdTrackExtraServiceKey", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject7)).appendQueryParameter("is_other_channel", "effective_ad").appendQueryParameter("live_ad_type", "0").build();
                    JSONObject jSONObject8 = msg.params;
                    if (jSONObject8 != null) {
                        strOptString7 = jSONObject8.optString("type");
                    } else {
                        strOptString7 = null;
                    }
                    if (TextUtils.equals("direct_live", strOptString7)) {
                        uriBuild = uriBuild.buildUpon().appendQueryParameter("direct_live_ad", "direct_live_ad").build();
                    }
                    String string = uriBuild.toString();
                    AwemeRawAd awemeRawAd = new AwemeRawAd();
                    JSONObject jSONObject9 = msg.params;
                    if (jSONObject9 != null && (strOptString11 = jSONObject9.optString("creative_id")) != null) {
                        lValueOf = Long.valueOf(Long.parseLong(strOptString11));
                    } else {
                        lValueOf = null;
                    }
                    awemeRawAd.setCreativeId(lValueOf);
                    JSONObject jSONObject10 = msg.params;
                    if (jSONObject10 != null) {
                        strOptString8 = jSONObject10.optString("log_extra");
                    } else {
                        strOptString8 = null;
                    }
                    awemeRawAd.setLogExtra(strOptString8);
                    JSONObject jSONObject11 = msg.params;
                    if (jSONObject11 != null && (strOptString10 = jSONObject11.optString("ad_id")) != null) {
                        lValueOf2 = Long.valueOf(Long.parseLong(strOptString10));
                    } else {
                        lValueOf2 = null;
                    }
                    awemeRawAd.setAdId(lValueOf2);
                    JSONObject jSONObject12 = msg.params;
                    if (jSONObject12 != null) {
                        strOptString9 = jSONObject12.optString("open_url");
                    } else {
                        strOptString9 = null;
                    }
                    awemeRawAd.setOpenUrl(strOptString9);
                    JSONObject jSONObject13 = msg.params;
                    if (jSONObject13 != null) {
                        strOptString13 = jSONObject13.optString("live_action_extra");
                    }
                    if (!TextUtils.isEmpty(strOptString13)) {
                        awemeRawAd.setActionExtra(strOptString13);
                    }
                    Intrinsics.checkNotNull(uriBuild);
                    C19GM c19gm = C928880aAd.LIZ;
                    if (c19gm.LIZIZ() != null && (queryParameter = uriBuild.getQueryParameter("room_id")) != null) {
                        long j = Long.parseLong(queryParameter);
                        InterfaceC927250a80 interfaceC927250a80LIZIZ = c19gm.LIZIZ();
                        if (interfaceC927250a80LIZIZ != null) {
                            interfaceC927250a80LIZIZ.putFeedRawAdStr(j, GsonUtil.toJson(awemeRawAd));
                        }
                    }
                    C215288197b.LIZIZ.startAdsAppActivity(this.a.get(), string);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.commercialize.IAdCardService
    public final void registerLiveAdBusinessMethod(WeakReference<Context> mContextRef, DMTJsBridge dmtJsBridge) {
        Intrinsics.checkNotNullParameter(mContextRef, "mContextRef");
        Intrinsics.checkNotNullParameter(dmtJsBridge, "dmtJsBridge");
        C1508560pFb c1508560pFb = new C1508560pFb(mContextRef);
        dmtJsBridge.registerJavaMethod("openAdLiveLandingPage", c1508560pFb);
        dmtJsBridge.registerJavaMethod("liveDownloadCardShowWidget", c1508560pFb);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.IAdCardService
    public final Pair<String, IJavaMethod> createOpenAdRouterMethod(DMTJsBridge dmtJsBridge, final IESJsBridge iESJsBridge, C1546420qEf c1546420qEf) {
        Intrinsics.checkNotNullParameter(dmtJsBridge, "dmtJsBridge");
        return new Pair<>("openAdRouter", new BaseCommonJavaMethod(iESJsBridge) { // from class: X.0qSw
            public boolean a;
            public String b = "";

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            public static C1554520qRj LJIIIIZZ(Aweme aweme, C1555150qSk c1555150qSk) {
                String strLIZLLL;
                String strLIZLLL2;
                String strLIZJ;
                String lynxRawData;
                Object objCreateFailure;
                String strOptString;
                Object objCreateFailure2;
                String strOptString2;
                if (c1555150qSk != null) {
                    strLIZLLL = c1555150qSk.LIZLLL();
                } else {
                    strLIZLLL = null;
                }
                if (strLIZLLL != null && strLIZLLL.length() != 0) {
                    if (c1555150qSk != null) {
                        strLIZLLL2 = c1555150qSk.LIZLLL();
                    } else {
                        strLIZLLL2 = null;
                    }
                } else {
                    strLIZLLL2 = "result_ad";
                }
                C21400218iD.LIZJ();
                C1554350qRS c1554350qRS = C1554350qRS.LIZ;
                if (c1555150qSk != null) {
                    strLIZJ = c1555150qSk.LIZJ();
                } else {
                    strLIZJ = null;
                }
                C1554520qRj c1554520qRjLIZ = c1554350qRS.LIZ(aweme, strLIZJ, strLIZLLL2);
                if (c1555150qSk != null) {
                    c1554520qRjLIZ.LIZJ.LIZJ = c1555150qSk.LIZ();
                    c1554520qRjLIZ.LJI.LIZIZ = c1555150qSk.LIZIZ();
                }
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ != null && (lynxRawData = awemeRawAdLIZIZ.getLynxRawData()) != null && lynxRawData.length() > 0) {
                    try {
                        objCreateFailure = new JSONObject(lynxRawData);
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.web.j.ope21", "gadrou1p", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                    JSONObject jSONObject = (JSONObject) objCreateFailure;
                    if (jSONObject != null && (strOptString = jSONObject.optString("card_data")) != null && strOptString.length() > 0) {
                        try {
                            objCreateFailure2 = new JSONObject(strOptString);
                            Result.m1866constructorimpl(objCreateFailure2);
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com1.web.j.ope21", "gadrou1p", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure2 = ResultKt.createFailure(th2);
                            Result.m1866constructorimpl(objCreateFailure2);
                        }
                        if (Result.m1872isFailureimpl(objCreateFailure2)) {
                            objCreateFailure2 = null;
                        }
                        JSONObject jSONObject2 = (JSONObject) objCreateFailure2;
                        if (jSONObject2 != null && (strOptString2 = jSONObject2.optString("compliance_data")) != null && strOptString2.length() > 0) {
                            c1554520qRjLIZ.LJFF.LJIILIIL = strOptString2;
                        }
                    }
                }
                return c1554520qRjLIZ;
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject params, BaseCommonJavaMethod.IReturn iReturn) {
                String strOptString;
                C1555150qSk c1555150qSk;
                Context actContext;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                AwemeRawAd awemeRawAd = null;
                if (params.has("raw_ad_data")) {
                    strOptString = params.optString("raw_ad_data");
                } else {
                    strOptString = null;
                }
                try {
                    c1555150qSk = (C1555150qSk) GsonUtil.fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params), C1555150qSk.class);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.web.j.ope21", "h", "java/lang/Exception", ProfileManager.VERSION);
                    c1555150qSk = null;
                }
                this.a = params.optBoolean("slideable");
                String strOptString2 = params.optString("product_id");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                this.b = strOptString2;
                if (strOptString != null && (actContext = getActContext()) != null) {
                    try {
                        try {
                            awemeRawAd = (AwemeRawAd) GsonUtil.fromJson(strOptString, AwemeRawAd.class);
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com1.web.j.ope21", "opadlan1pag", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        Aweme aweme = new Aweme();
                        AwemeRawAdExtensions.LJIJI(aweme, awemeRawAd);
                        aweme.setAd(true);
                        if (awemeRawAd != null && awemeRawAd.getAdStyleType() == 11) {
                            if (!C1555220qSr.LIZ.LIZJ(actContext, aweme)) {
                                AdOpenUtilsService.LIZ().LIZIZ(actContext, aweme);
                            }
                        } else if (this.a || (awemeRawAd != null && awemeRawAd.isEnterRoom())) {
                            EventBus.getDefault().post(new C2049507ti(awemeRawAd, this.b, false));
                        } else {
                            CommercializeGlueService.LJJIFFI().LIZLLL(LJIIIIZZ(aweme, c1555150qSk), actContext).execute();
                        }
                    } catch (Exception e3) {
                        CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.com1.web.j.ope21", "opadlan1pag", "java/lang/Exception", ProfileManager.VERSION);
                        e3.getLocalizedMessage();
                    }
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.commercialize.IAdCardService
    public final void callCardStatus(JsMsg msg, JSONObject res, int i, Context context) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(res, "res");
        C1567850qnE.LIZ(msg, res, i, context, null);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.IAdCardService
    public final void route(Context context, String openUrl, JSONObject jsbParams, JSONObject res) {
        Intrinsics.checkNotNullParameter(openUrl, "openUrl");
        Intrinsics.checkNotNullParameter(jsbParams, "jsbParams");
        Intrinsics.checkNotNullParameter(res, "res");
        C1566420qkv.LIZIZ(context, openUrl, jsbParams, res);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.IAdCardService
    public final C195Y generateHalfWebPageAction(Integer num, final Context context, final Aweme aweme, final C195K adHalfWebPage, final String str) {
        AwemeRawAd awemeRawAdLIZIZ;
        Map<String, CardStruct> cardInfos;
        CardStruct cardStruct;
        JSONObject cardData;
        AwemeRawAd awemeRawAdLIZIZ2;
        Map<String, CardStruct> cardInfos2;
        CardStruct cardStruct2;
        JSONObject cardData2;
        Intrinsics.checkNotNullParameter(adHalfWebPage, "adHalfWebPage");
        if (num != null) {
            if (num.intValue() == 2) {
                return new AnonymousClass1957(context, aweme, adHalfWebPage) { // from class: X.0qwj
                    public boolean w = true;

                    @Override // X.AnonymousClass1956
                    public final String LIZJ() {
                        return "download_ad_card";
                    }

                    @Override // X.AnonymousClass1957, X.AnonymousClass1956, androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        super.onStateChanged(lifecycleOwner, event);
                    }

                    @Override // X.AnonymousClass1956
                    public final Map<String, Object> LIZLLL() {
                        Map<String, Object> mapLIZLLL = super.LIZLLL();
                        Aweme aweme2 = this.b;
                        if (aweme2 != null && AwemeRawAdExtensions.LIZIZ(aweme2) != null && !CollectionUtils.isEmpty(AwemeRawAdExtensions.LIZIZ(this.b).getAdQpons())) {
                            ((HashMap) mapLIZLLL).put("click_type", "bonus");
                        }
                        return mapLIZLLL;
                    }

                    @Override // X.AnonymousClass1956, X.C195Y
                    public final void LIZ(Boolean bool) {
                        if (this.w) {
                            super.LIZ(bool);
                        }
                    }

                    @Subscribe
                    public void onEvent(AdCardClose adCardClose) {
                        if (AwemeRawAdExtensions.LIZIZ(this.b) != null && !AwemeRawAdExtensions.LIZIZ(this.b).isCardOnceClick()) {
                            this.w = false;
                            AwemeRawAdExtensions.LIZIZ(this.b).setCardOnceClick(true);
                            C195J c195j = this.e;
                            if (c195j != null) {
                                c195j.c.postValue(null);
                                return;
                            }
                            return;
                        }
                        if (adCardClose == null || !adCardClose.isForceCloseCard()) {
                            return;
                        }
                        C195J c195j2 = this.e;
                        if (c195j2 != null) {
                            c195j2.c.postValue(null);
                        }
                        if (this.w) {
                            return;
                        }
                        super.LIZ(Boolean.FALSE);
                    }

                    {
                        this.v = R.drawable.__res_0x7f083230;
                    }
                };
            }
            if (num.intValue() == 3) {
                return new AnonymousClass1957(context, aweme, adHalfWebPage) { // from class: X.195C
                    public final int w;

                    @Override // X.AnonymousClass1956
                    public final String LIZJ() {
                        return "shop_ad_card";
                    }

                    @Override // X.AnonymousClass1957, X.AnonymousClass1956, androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        super.onStateChanged(lifecycleOwner, event);
                    }

                    @Override // X.AnonymousClass1956
                    public final Map<String, Object> LIZLLL() {
                        HashMap map = new HashMap();
                        Aweme aweme2 = this.b;
                        if (aweme2 != null && AwemeRawAdExtensions.LIZIZ(aweme2) != null && !CollectionUtils.isEmpty(AwemeRawAdExtensions.LIZIZ(this.b).getAdQpons())) {
                            map.put("click_type", "bonus");
                        }
                        return map;
                    }

                    @Override // X.AnonymousClass1956
                    public final void LJI() {
                        if (AdCardDependManager.LIZIZ.LIZ() == null) {
                            return;
                        }
                        super.LJI();
                        if (this.w == 0) {
                            AnonymousClass1922 anonymousClass1922 = new AnonymousClass1922();
                            anonymousClass1922.LIZIZ = "click";
                            anonymousClass1922.LIZJ = "card";
                            anonymousClass1922.LIZJ(this.b);
                            LJIIL(anonymousClass1922.LIZLLL());
                            C1554520qRj c1554520qRjLJIIIIZZ = ((AdRouterTaskFactoryServiceImpl) C21400218iD.LIZLLL()).LJIIIIZZ(this.b, "draw_ad");
                            c1554520qRjLJIIIIZZ.LIZ.LJI = 2;
                            c1554520qRjLJIIIIZZ.LIZIZ.LJIILL = "click_ad_card";
                            ((AdRouterTaskFactoryServiceImpl) C21400218iD.LIZLLL()).LJ(c1554520qRjLJIIIIZZ, this.a).execute();
                        }
                    }

                    {
                        boolean z;
                        CardStruct cardStructLJIJJ = CommonAdDataBaseUtils.LJIJJ(aweme);
                        if (cardStructLJIJJ != null) {
                            this.w = cardStructLJIJJ.getCardStyle();
                        }
                        if (this.w == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        this.f = z;
                    }
                };
            }
            if (num != null) {
                if (num.intValue() == 1) {
                    return new AnonymousClass1957(context, aweme, adHalfWebPage) { // from class: X.1958
                        public boolean w;
                        public String x = "";

                        @Override // X.AnonymousClass1956
                        public final String LIZJ() {
                            return "form_ad_card";
                        }

                        @Override // X.AnonymousClass1957, X.AnonymousClass1956, androidx.lifecycle.LifecycleEventObserver
                        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                            super.onStateChanged(lifecycleOwner, event);
                        }

                        @Override // X.AnonymousClass1956
                        public final void LJII() {
                            super.LJII();
                            if (!this.w) {
                                C12YX.LIZ(this.a, this.b);
                            }
                        }

                        @Override // X.AnonymousClass1956
                        public final void LJIIIIZZ() {
                            super.LJIIIIZZ();
                            this.c.loadUrl("javascript:window.dialogPopUp()");
                            this.c.sendJsEvent("dialogPopUp", null);
                        }

                        @Override // X.AnonymousClass1956
                        public final void LJI() {
                            super.LJI();
                            AnonymousClass1922 anonymousClass1922 = new AnonymousClass1922();
                            anonymousClass1922.LIZIZ = "click";
                            anonymousClass1922.LIZJ = "card";
                            anonymousClass1922.LIZJ(this.b);
                            LJIIL(anonymousClass1922.LIZLLL());
                            AdCardDependManager adCardDependManager = AdCardDependManager.LIZIZ;
                            if (adCardDependManager.LIZ() != null && adCardDependManager.LIZ().LJIIJ(this.a, this.b)) {
                                this.w = false;
                                LIZ(Boolean.TRUE);
                            } else if (adCardDependManager.LIZ() != null) {
                                adCardDependManager.LIZ().LJJIIJ(this.b);
                            }
                        }

                        @Override // X.AnonymousClass1956
                        public final void LJIIIZ(String str2) {
                            super.LJIIIZ(str2);
                            C12YX.LIZIZ(this.a, this.b);
                        }

                        @Override // X.AnonymousClass1957
                        public final void LJIILJJIL(C1567880qnH c1567880qnH) {
                            super.LJIILJJIL(c1567880qnH);
                            if (c1567880qnH.LIZJ) {
                                this.f = false;
                                this.c.enableTouchWebViewInside(true);
                            }
                            this.x = c1567880qnH.LIZLLL;
                        }

                        @Subscribe
                        public void onEvent(AdCardClose adCardClose) {
                            int iHashCode;
                            int i;
                            C195K c195k = this.c;
                            if (c195k != null && c195k.getWebView() != null) {
                                iHashCode = this.c.getWebView().hashCode();
                            } else {
                                iHashCode = 0;
                            }
                            if (adCardClose != null && (i = adCardClose.webViewHashCode) > 0 && iHashCode > 0 && iHashCode != i) {
                                return;
                            }
                            this.w = true;
                            C195J c195j = this.e;
                            if (c195j != null) {
                                c195j.d.postValue(Boolean.TRUE);
                            }
                        }

                        @Override // X.AnonymousClass1956, X.C195Y
                        public final void LIZ(Boolean bool) {
                            String strLIZJ;
                            long jLJIILIIL;
                            if (this.w || this.g) {
                                return;
                            }
                            LJ("close");
                            AdCardDependManager adCardDependManager = AdCardDependManager.LIZIZ;
                            if (adCardDependManager.LIZ() != null) {
                                strLIZJ = adCardDependManager.LIZ().LIZJ(this.b);
                                jLJIILIIL = adCardDependManager.LIZ().LJIILIIL(this.b);
                            } else {
                                strLIZJ = "";
                                jLJIILIIL = 0;
                            }
                            Map<String, ? extends Object> adExtraData = LIZLLL();
                            if (!TextUtils.isEmpty(this.x)) {
                                ((HashMap) adExtraData).put("form_type", this.x);
                            }
                            AnonymousClass1922 anonymousClass1922 = new AnonymousClass1922();
                            anonymousClass1922.LIZIZ = "close";
                            anonymousClass1922.LIZJ = "card";
                            anonymousClass1922.LIZJ(this.b);
                            anonymousClass1922.LIZIZ(strLIZJ);
                            anonymousClass1922.LJIIIIZZ = jLJIILIIL;
                            Intrinsics.checkNotNullParameter(adExtraData, "adExtraData");
                            anonymousClass1922.LJIIJ = adExtraData;
                            LJIIL(anonymousClass1922.LIZLLL());
                        }

                        {
                            this.f = true;
                        }
                    };
                }
                if (num.intValue() == 4) {
                    return new AnonymousClass1957(context, aweme, adHalfWebPage) { // from class: X.195D
                        @Override // X.AnonymousClass1956
                        public final String LIZJ() {
                            return "image_ad_card";
                        }

                        @Override // X.AnonymousClass1957, X.AnonymousClass1956, androidx.lifecycle.LifecycleEventObserver
                        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                            super.onStateChanged(lifecycleOwner, event);
                        }

                        @Override // X.AnonymousClass1956
                        public final void LJI() {
                            if (AdCardDependManager.LIZIZ.LIZ() == null) {
                                return;
                            }
                            super.LJI();
                            AnonymousClass1922 anonymousClass1922 = new AnonymousClass1922();
                            anonymousClass1922.LIZIZ = "click";
                            anonymousClass1922.LIZJ = "card";
                            Map<String, ? extends Object> adExtraData = LIZLLL();
                            Intrinsics.checkNotNullParameter(adExtraData, "adExtraData");
                            anonymousClass1922.LJIIJ = adExtraData;
                            anonymousClass1922.LIZJ(this.b);
                            LJIIL(anonymousClass1922.LIZLLL());
                            Aweme aweme2 = this.b;
                            if (aweme2 != null && aweme2.isAd() && this.b.getAuthor() != null && this.b.getAuthor().isLive()) {
                                C196Y.LIZIZ.LJIIIIZZ(this.b, "homepage_hot");
                            }
                            C1554520qRj c1554520qRjLJIIIIZZ = ((AdRouterTaskFactoryServiceImpl) C21400218iD.LIZLLL()).LJIIIIZZ(this.b, "draw_ad");
                            c1554520qRjLJIIIIZZ.LIZ.LJI = 33;
                            c1554520qRjLJIIIIZZ.LIZIZ.LJIILL = "click_ad_card";
                            ((AdRouterTaskFactoryServiceImpl) C21400218iD.LIZLLL()).LJ(c1554520qRjLJIIIIZZ, this.a).execute();
                        }

                        {
                            this.v = R.drawable.__res_0x7f083234;
                            this.f = true;
                        }
                    };
                }
                if (num.intValue() == 5) {
                    return new AnonymousClass1957(context, aweme, adHalfWebPage) { // from class: X.0qwh
                        @Override // X.AnonymousClass1956
                        public final String LIZJ() {
                            return "interact_ad_card";
                        }

                        @Override // X.AnonymousClass1957, X.AnonymousClass1956, androidx.lifecycle.LifecycleEventObserver
                        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                            super.onStateChanged(lifecycleOwner, event);
                        }
                    };
                }
                if (num.intValue() == 6) {
                    return new AnonymousClass1957(context, aweme, adHalfWebPage) { // from class: X.195F
                        public ChooseLogAdExtraData w;

                        @Override // X.AnonymousClass1956
                        public final String LIZJ() {
                            return "poll_ad_card";
                        }

                        @Override // X.AnonymousClass1957, X.AnonymousClass1956, androidx.lifecycle.LifecycleEventObserver
                        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                            super.onStateChanged(lifecycleOwner, event);
                        }

                        /* JADX WARN: Removed duplicated region for block: B:17:0x0062  */
                        @Override // X.AnonymousClass1956
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void LJIIJ() {
                            /*
                                r4 = this;
                                java.lang.String r0 = "show"
                                r4.LJ(r0)
                                X.1922 r3 = new X.1922
                                r3.<init>()
                                java.lang.String r0 = "othershow"
                                r3.LIZIZ = r0
                                java.lang.String r0 = "card"
                                r3.LIZJ = r0
                                java.lang.String r0 = "vote"
                                r3.LJ = r0
                                java.lang.String r0 = "before"
                                r3.LJFF = r0
                                com.ss.android.ugc.aweme.feed.model.Aweme r1 = r4.b
                                java.lang.String r0 = "mAweme"
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                                r3.LIZJ(r1)
                                com.ss.android.ugc.aweme.commercialize.depend.AdCardDependManager r2 = com.ss.android.ugc.aweme.commercialize.depend.AdCardDependManager.LIZIZ
                                X.1939 r1 = r2.LIZ()
                                if (r1 == 0) goto L62
                                com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.b
                                boolean r1 = r1.LJIILL(r0)
                                r0 = 1
                                if (r1 != r0) goto L62
                            L35:
                                r3.LJI = r0
                                X.1939 r1 = r2.LIZ()
                                if (r1 == 0) goto L45
                                com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.b
                                java.lang.String r0 = r1.LIZJ(r0)
                                if (r0 != 0) goto L47
                            L45:
                                java.lang.String r0 = ""
                            L47:
                                r3.LJII = r0
                                X.1939 r1 = r2.LIZ()
                                if (r1 == 0) goto L5f
                                com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.b
                                long r0 = r1.LJIILIIL(r0)
                            L55:
                                r3.LJIIIIZZ = r0
                                X.195k r0 = r3.LIZLLL()
                                r4.LJIIL(r0)
                                return
                            L5f:
                                r0 = 0
                                goto L55
                            L62:
                                r0 = 0
                                goto L35
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C195F.LJIIJ():void");
                        }

                        @Subscribe
                        public final void userChooseEvent(ChooseLogAdExtraData chooseLogAdExtraData) {
                            Intrinsics.checkNotNullParameter(chooseLogAdExtraData, "chooseLogAdExtraData");
                            this.w = chooseLogAdExtraData;
                        }

                        @Override // X.AnonymousClass1956, X.C195Y
                        public final void LIZ(Boolean bool) {
                            String strLIZJ;
                            long jLJIILIIL;
                            JSONObject adExtraData;
                            String strOptString;
                            bool.booleanValue();
                            LJ("close");
                            AnonymousClass1922 anonymousClass1922 = new AnonymousClass1922();
                            anonymousClass1922.LIZIZ = "close";
                            anonymousClass1922.LIZJ = "card";
                            anonymousClass1922.LJ = "vote";
                            ChooseLogAdExtraData chooseLogAdExtraData = this.w;
                            String str2 = "before";
                            if (chooseLogAdExtraData != null && (adExtraData = chooseLogAdExtraData.getAdExtraData()) != null && (strOptString = adExtraData.optString("status", "before")) != null) {
                                str2 = strOptString;
                            }
                            anonymousClass1922.LJFF = str2;
                            Aweme mAweme = this.b;
                            Intrinsics.checkNotNullExpressionValue(mAweme, "mAweme");
                            anonymousClass1922.LIZJ(mAweme);
                            AdCardDependManager adCardDependManager = AdCardDependManager.LIZIZ;
                            AnonymousClass1939 anonymousClass1939LIZ = adCardDependManager.LIZ();
                            if (anonymousClass1939LIZ == null || (strLIZJ = anonymousClass1939LIZ.LIZJ(this.b)) == null) {
                                strLIZJ = "";
                            }
                            anonymousClass1922.LJII = strLIZJ;
                            AnonymousClass1939 anonymousClass1939LIZ2 = adCardDependManager.LIZ();
                            if (anonymousClass1939LIZ2 != null) {
                                jLJIILIIL = anonymousClass1939LIZ2.LJIILIIL(this.b);
                            } else {
                                jLJIILIIL = 0;
                            }
                            anonymousClass1922.LJIIIIZZ = jLJIILIIL;
                            LJIIL(anonymousClass1922.LIZLLL());
                        }

                        /* JADX WARN: Removed duplicated region for block: B:17:0x0077  */
                        @Override // X.AnonymousClass1956
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void LJIIJJI(java.lang.String r5) {
                            /*
                                r4 = this;
                                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                                java.lang.String r0 = "show fail: "
                                r1.append(r0)
                                r1.append(r5)
                                java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                                r4.LJ(r0)
                                X.1922 r3 = new X.1922
                                r3.<init>()
                                java.lang.String r0 = "othershow_fail"
                                r3.LIZIZ = r0
                                java.lang.String r0 = "card"
                                r3.LIZJ = r0
                                java.lang.String r1 = java.lang.String.valueOf(r5)
                                java.lang.String r0 = "showFailReason"
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                                r3.LIZLLL = r1
                                java.lang.String r0 = "vote"
                                r3.LJ = r0
                                com.ss.android.ugc.aweme.feed.model.Aweme r1 = r4.b
                                java.lang.String r0 = "mAweme"
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                                r3.LIZJ(r1)
                                com.ss.android.ugc.aweme.commercialize.depend.AdCardDependManager r2 = com.ss.android.ugc.aweme.commercialize.depend.AdCardDependManager.LIZIZ
                                X.1939 r1 = r2.LIZ()
                                if (r1 == 0) goto L77
                                com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.b
                                boolean r1 = r1.LJIILL(r0)
                                r0 = 1
                                if (r1 != r0) goto L77
                            L4a:
                                r3.LJI = r0
                                X.1939 r1 = r2.LIZ()
                                if (r1 == 0) goto L5a
                                com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.b
                                java.lang.String r0 = r1.LIZJ(r0)
                                if (r0 != 0) goto L5c
                            L5a:
                                java.lang.String r0 = ""
                            L5c:
                                r3.LJII = r0
                                X.1939 r1 = r2.LIZ()
                                if (r1 == 0) goto L74
                                com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.b
                                long r0 = r1.LJIILIIL(r0)
                            L6a:
                                r3.LJIIIIZZ = r0
                                X.195k r0 = r3.LIZLLL()
                                r4.LJIIL(r0)
                                return
                            L74:
                                r0 = 0
                                goto L6a
                            L77:
                                r0 = 0
                                goto L4a
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C195F.LJIIJJI(java.lang.String):void");
                        }

                        {
                            Intrinsics.checkNotNullParameter(adHalfWebPage, "adHalfWebPage");
                            this.v = R.drawable.__res_0x7f083237;
                        }
                    };
                }
                if (num.intValue() == 7) {
                    return new AnonymousClass1957(context, aweme, adHalfWebPage) { // from class: X.0qwi
                        @Override // X.AnonymousClass1956
                        public final String LIZJ() {
                            return "survey_ad_card";
                        }

                        @Override // X.AnonymousClass1957, X.AnonymousClass1956, androidx.lifecycle.LifecycleEventObserver
                        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                            super.onStateChanged(lifecycleOwner, event);
                        }
                    };
                }
                if (num.intValue() != 8 && num.intValue() != 9) {
                    if (num.intValue() == 10) {
                        return new AnonymousClass1957(context, aweme, adHalfWebPage) { // from class: X.0qwg
                            @Override // X.AnonymousClass1956
                            public final String LIZJ() {
                                return "poi_ad_card";
                            }

                            @Override // X.AnonymousClass1957, X.AnonymousClass1956, androidx.lifecycle.LifecycleEventObserver
                            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                                super.onStateChanged(lifecycleOwner, event);
                            }

                            {
                                Intrinsics.checkNotNullParameter(adHalfWebPage, "adHalfWebPage");
                            }
                        };
                    }
                    if (num.intValue() == 11) {
                        return new AnonymousClass1957(context, aweme, adHalfWebPage) { // from class: X.195G
                            public ChooseLogAdExtraData w;

                            @Override // X.AnonymousClass1956
                            public final String LIZJ() {
                                return "select_ad_card";
                            }

                            @Override // X.AnonymousClass1957, X.AnonymousClass1956, androidx.lifecycle.LifecycleEventObserver
                            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                                super.onStateChanged(lifecycleOwner, event);
                            }

                            /* JADX WARN: Removed duplicated region for block: B:17:0x005e  */
                            @Override // X.AnonymousClass1956
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void LJIIJ() {
                                /*
                                    r4 = this;
                                    java.lang.String r0 = "show"
                                    r4.LJ(r0)
                                    X.1922 r3 = new X.1922
                                    r3.<init>()
                                    java.lang.String r0 = "othershow"
                                    r3.LIZIZ = r0
                                    java.lang.String r0 = "card"
                                    r3.LIZJ = r0
                                    java.lang.String r0 = "choose"
                                    r3.LJ = r0
                                    com.ss.android.ugc.aweme.feed.model.Aweme r1 = r4.b
                                    java.lang.String r0 = "mAweme"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                                    r3.LIZJ(r1)
                                    com.ss.android.ugc.aweme.commercialize.depend.AdCardDependManager r2 = com.ss.android.ugc.aweme.commercialize.depend.AdCardDependManager.LIZIZ
                                    X.1939 r1 = r2.LIZ()
                                    if (r1 == 0) goto L5e
                                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.b
                                    boolean r1 = r1.LJIILL(r0)
                                    r0 = 1
                                    if (r1 != r0) goto L5e
                                L31:
                                    r3.LJI = r0
                                    X.1939 r1 = r2.LIZ()
                                    if (r1 == 0) goto L41
                                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.b
                                    java.lang.String r0 = r1.LIZJ(r0)
                                    if (r0 != 0) goto L43
                                L41:
                                    java.lang.String r0 = ""
                                L43:
                                    r3.LJII = r0
                                    X.1939 r1 = r2.LIZ()
                                    if (r1 == 0) goto L5b
                                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.b
                                    long r0 = r1.LJIILIIL(r0)
                                L51:
                                    r3.LJIIIIZZ = r0
                                    X.195k r0 = r3.LIZLLL()
                                    r4.LJIIL(r0)
                                    return
                                L5b:
                                    r0 = 0
                                    goto L51
                                L5e:
                                    r0 = 0
                                    goto L31
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C195G.LJIIJ():void");
                            }

                            @Subscribe
                            public final void userChooseEvent(ChooseLogAdExtraData chooseLogAdExtraData) {
                                Intrinsics.checkNotNullParameter(chooseLogAdExtraData, "chooseLogAdExtraData");
                                this.w = chooseLogAdExtraData;
                            }

                            @Override // X.AnonymousClass1956, X.C195Y
                            public final void LIZ(Boolean bool) {
                                String strLIZJ;
                                long jLJIILIIL;
                                JSONObject adExtraData;
                                String strOptString;
                                bool.booleanValue();
                                LJ("close");
                                AnonymousClass1922 anonymousClass1922 = new AnonymousClass1922();
                                Aweme mAweme = this.b;
                                Intrinsics.checkNotNullExpressionValue(mAweme, "mAweme");
                                anonymousClass1922.LIZJ(mAweme);
                                anonymousClass1922.LIZIZ = "close";
                                anonymousClass1922.LIZJ = "card";
                                ChooseLogAdExtraData chooseLogAdExtraData = this.w;
                                String str2 = "choose";
                                if (chooseLogAdExtraData != null && (adExtraData = chooseLogAdExtraData.getAdExtraData()) != null && (strOptString = adExtraData.optString("card_type", "choose")) != null) {
                                    str2 = strOptString;
                                }
                                anonymousClass1922.LJ = str2;
                                AdCardDependManager adCardDependManager = AdCardDependManager.LIZIZ;
                                AnonymousClass1939 anonymousClass1939LIZ = adCardDependManager.LIZ();
                                if (anonymousClass1939LIZ == null || (strLIZJ = anonymousClass1939LIZ.LIZJ(this.b)) == null) {
                                    strLIZJ = "";
                                }
                                anonymousClass1922.LJII = strLIZJ;
                                AnonymousClass1939 anonymousClass1939LIZ2 = adCardDependManager.LIZ();
                                if (anonymousClass1939LIZ2 != null) {
                                    jLJIILIIL = anonymousClass1939LIZ2.LJIILIIL(this.b);
                                } else {
                                    jLJIILIIL = 0;
                                }
                                anonymousClass1922.LJIIIIZZ = jLJIILIIL;
                                LJIIL(anonymousClass1922.LIZLLL());
                            }

                            /* JADX WARN: Removed duplicated region for block: B:17:0x0077  */
                            @Override // X.AnonymousClass1956
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void LJIIJJI(java.lang.String r5) {
                                /*
                                    r4 = this;
                                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                                    java.lang.String r0 = "show fail: "
                                    r1.append(r0)
                                    r1.append(r5)
                                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                                    r4.LJ(r0)
                                    X.1922 r3 = new X.1922
                                    r3.<init>()
                                    java.lang.String r0 = "othershow_fail"
                                    r3.LIZIZ = r0
                                    java.lang.String r0 = "card"
                                    r3.LIZJ = r0
                                    java.lang.String r1 = java.lang.String.valueOf(r5)
                                    java.lang.String r0 = "showFailReason"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                                    r3.LIZLLL = r1
                                    java.lang.String r0 = "choose"
                                    r3.LJ = r0
                                    com.ss.android.ugc.aweme.feed.model.Aweme r1 = r4.b
                                    java.lang.String r0 = "mAweme"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                                    r3.LIZJ(r1)
                                    com.ss.android.ugc.aweme.commercialize.depend.AdCardDependManager r2 = com.ss.android.ugc.aweme.commercialize.depend.AdCardDependManager.LIZIZ
                                    X.1939 r1 = r2.LIZ()
                                    if (r1 == 0) goto L77
                                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.b
                                    boolean r1 = r1.LJIILL(r0)
                                    r0 = 1
                                    if (r1 != r0) goto L77
                                L4a:
                                    r3.LJI = r0
                                    X.1939 r1 = r2.LIZ()
                                    if (r1 == 0) goto L5a
                                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.b
                                    java.lang.String r0 = r1.LIZJ(r0)
                                    if (r0 != 0) goto L5c
                                L5a:
                                    java.lang.String r0 = ""
                                L5c:
                                    r3.LJII = r0
                                    X.1939 r1 = r2.LIZ()
                                    if (r1 == 0) goto L74
                                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.b
                                    long r0 = r1.LJIILIIL(r0)
                                L6a:
                                    r3.LJIIIIZZ = r0
                                    X.195k r0 = r3.LIZLLL()
                                    r4.LJIIL(r0)
                                    return
                                L74:
                                    r0 = 0
                                    goto L6a
                                L77:
                                    r0 = 0
                                    goto L4a
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C195G.LJIIJJI(java.lang.String):void");
                            }

                            {
                                Intrinsics.checkNotNullParameter(adHalfWebPage, "adHalfWebPage");
                                this.v = R.drawable.__res_0x7f083237;
                            }
                        };
                    }
                    if (num.intValue() == 12) {
                        if (aweme != null && aweme.isAd() && (aweme.isLive() || ((aweme.isAd() && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (cardInfos2 = awemeRawAdLIZIZ2.getCardInfos()) != null && (cardStruct2 = cardInfos2.get("3")) != null && (cardData2 = cardStruct2.getCardData()) != null && C929230aBC.LJ(cardData2.optString("enter_room_type"))) || (aweme.isAd() && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (cardInfos = awemeRawAdLIZIZ.getCardInfos()) != null && (cardStruct = cardInfos.get("3")) != null && (cardData = cardStruct.getCardData()) != null && C929230aBC.LJFF(cardData.optString("enter_room_type")))))) {
                            return new AnonymousClass1957(context, aweme, adHalfWebPage, str) { // from class: X.12gx
                                public final Context w;
                                public final String x;

                                @Override // X.AnonymousClass1956
                                public final String LIZJ() {
                                    return "feed_live_ad_card";
                                }

                                @Override // X.AnonymousClass1957, X.AnonymousClass1956, androidx.lifecycle.LifecycleEventObserver
                                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                                    super.onStateChanged(lifecycleOwner, event);
                                }

                                @Override // X.AnonymousClass1956
                                public final Map<String, Object> LIZLLL() {
                                    Map<String, String> trackParams;
                                    AwemeRawAd awemeRawAdLIZIZ3;
                                    Map<String, Object> mapLIZLLL = super.LIZLLL();
                                    Intrinsics.checkNotNullExpressionValue(mapLIZLLL, "getAdExtraDataMap(...)");
                                    Aweme aweme2 = this.b;
                                    List<AdQpons> adQpons = null;
                                    if (aweme2 != null && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null) {
                                        adQpons = awemeRawAdLIZIZ3.getAdQpons();
                                    }
                                    if (adQpons != null && !adQpons.isEmpty()) {
                                        ((HashMap) mapLIZLLL).put("click_type", "bonus");
                                    }
                                    HashMap map = (HashMap) mapLIZLLL;
                                    map.put("card_show_duration", Long.valueOf(SystemClock.elapsedRealtime() - C1570190qr0.LIZ));
                                    CardStruct cardStructLIZJ = AnonymousClass1938.LIZJ(this.b, this.x);
                                    if (cardStructLIZJ != null && (trackParams = cardStructLIZJ.getTrackParams()) != null && !trackParams.isEmpty()) {
                                        for (Map.Entry<String, String> entry : trackParams.entrySet()) {
                                            map.put(entry.getKey(), entry.getValue());
                                        }
                                    }
                                    return mapLIZLLL;
                                }

                                @Override // X.AnonymousClass1956
                                public final void LJI() throws JSONException {
                                    String strLIZJ;
                                    Long lValueOf;
                                    AwemeRawAd awemeRawAdLIZIZ3;
                                    super.LJI();
                                    AdCardDependManager adCardDependManager = AdCardDependManager.LIZIZ;
                                    AnonymousClass1939 anonymousClass1939LIZ = adCardDependManager.LIZ();
                                    String logExtra = null;
                                    if (anonymousClass1939LIZ != null) {
                                        strLIZJ = anonymousClass1939LIZ.LIZJ(this.b);
                                    } else {
                                        strLIZJ = null;
                                    }
                                    AnonymousClass1939 anonymousClass1939LIZ2 = adCardDependManager.LIZ();
                                    if (anonymousClass1939LIZ2 != null) {
                                        lValueOf = Long.valueOf(anonymousClass1939LIZ2.LJIILIIL(this.b));
                                    } else {
                                        lValueOf = null;
                                    }
                                    Context context2 = this.w;
                                    if (context2 != null) {
                                        C19863412gv c19863412gvLIZ = C19863512gw.LIZ();
                                        c19863412gvLIZ.LIZ = "draw_ad";
                                        c19863412gvLIZ.LIZJ = "live_card_click";
                                        c19863412gvLIZ.LIZ();
                                        Aweme aweme2 = this.b;
                                        if (aweme2 != null && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null) {
                                            logExtra = awemeRawAdLIZIZ3.getLogExtra();
                                        }
                                        c19863412gvLIZ.LIZIZ.LIZ("log_extra", logExtra);
                                        JSONObject jSONObject = new JSONObject();
                                        jSONObject.put("anchor_id", strLIZJ);
                                        jSONObject.put("room_id", lValueOf);
                                        c19863412gvLIZ.LIZIZ.LIZ("ad_extra_data", jSONObject);
                                        c19863412gvLIZ.LIZLLL = ProfileManager.VERSION;
                                        c19863412gvLIZ.LIZIZ(context2);
                                    }
                                }

                                @Override // X.AnonymousClass1956
                                public final void LJIIJ() throws JSONException {
                                    String strLIZJ;
                                    Long lValueOf;
                                    AwemeRawAd awemeRawAdLIZIZ3;
                                    super.LJIIJ();
                                    AdCardDependManager adCardDependManager = AdCardDependManager.LIZIZ;
                                    AnonymousClass1939 anonymousClass1939LIZ = adCardDependManager.LIZ();
                                    String logExtra = null;
                                    if (anonymousClass1939LIZ != null) {
                                        strLIZJ = anonymousClass1939LIZ.LIZJ(this.b);
                                    } else {
                                        strLIZJ = null;
                                    }
                                    AnonymousClass1939 anonymousClass1939LIZ2 = adCardDependManager.LIZ();
                                    if (anonymousClass1939LIZ2 != null) {
                                        lValueOf = Long.valueOf(anonymousClass1939LIZ2.LJIILIIL(this.b));
                                    } else {
                                        lValueOf = null;
                                    }
                                    Context context2 = this.w;
                                    if (context2 != null) {
                                        C19863412gv c19863412gvLIZ = C19863512gw.LIZ();
                                        c19863412gvLIZ.LIZ = "draw_ad";
                                        c19863412gvLIZ.LIZJ = "live_card_show";
                                        c19863412gvLIZ.LIZ();
                                        Aweme aweme2 = this.b;
                                        if (aweme2 != null && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null) {
                                            logExtra = awemeRawAdLIZIZ3.getLogExtra();
                                        }
                                        c19863412gvLIZ.LIZIZ.LIZ("log_extra", logExtra);
                                        JSONObject jSONObject = new JSONObject();
                                        jSONObject.put("anchor_id", strLIZJ);
                                        jSONObject.put("room_id", lValueOf);
                                        c19863412gvLIZ.LIZIZ.LIZ("ad_extra_data", jSONObject);
                                        c19863412gvLIZ.LIZLLL = ProfileManager.VERSION;
                                        c19863412gvLIZ.LIZIZ(context2);
                                    }
                                }

                                @Override // X.AnonymousClass1956, X.C195Y
                                public final void LIZ(Boolean bool) throws JSONException {
                                    String strLIZJ;
                                    Long lValueOf;
                                    AwemeRawAd awemeRawAdLIZIZ3;
                                    super.LIZ(Boolean.valueOf(bool.booleanValue()));
                                    AdCardDependManager adCardDependManager = AdCardDependManager.LIZIZ;
                                    AnonymousClass1939 anonymousClass1939LIZ = adCardDependManager.LIZ();
                                    String logExtra = null;
                                    if (anonymousClass1939LIZ != null) {
                                        strLIZJ = anonymousClass1939LIZ.LIZJ(this.b);
                                    } else {
                                        strLIZJ = null;
                                    }
                                    AnonymousClass1939 anonymousClass1939LIZ2 = adCardDependManager.LIZ();
                                    if (anonymousClass1939LIZ2 != null) {
                                        lValueOf = Long.valueOf(anonymousClass1939LIZ2.LJIILIIL(this.b));
                                    } else {
                                        lValueOf = null;
                                    }
                                    Context context2 = this.w;
                                    if (context2 != null) {
                                        C19863412gv c19863412gvLIZ = C19863512gw.LIZ();
                                        c19863412gvLIZ.LIZ = "draw_ad";
                                        c19863412gvLIZ.LIZJ = "live_card_close";
                                        c19863412gvLIZ.LIZ();
                                        Aweme aweme2 = this.b;
                                        if (aweme2 != null && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null) {
                                            logExtra = awemeRawAdLIZIZ3.getLogExtra();
                                        }
                                        c19863412gvLIZ.LIZIZ.LIZ("log_extra", logExtra);
                                        JSONObject jSONObject = new JSONObject();
                                        jSONObject.put("anchor_id", strLIZJ);
                                        jSONObject.put("room_id", lValueOf);
                                        c19863412gvLIZ.LIZIZ.LIZ("ad_extra_data", jSONObject);
                                        c19863412gvLIZ.LIZLLL = ProfileManager.VERSION;
                                        c19863412gvLIZ.LIZIZ(context2);
                                    }
                                }

                                @Override // X.AnonymousClass1956
                                public final void LJIIJJI(String str2) throws JSONException {
                                    String strLIZJ;
                                    Long lValueOf;
                                    AwemeRawAd awemeRawAdLIZIZ3;
                                    super.LJIIJJI(str2);
                                    AdCardDependManager adCardDependManager = AdCardDependManager.LIZIZ;
                                    AnonymousClass1939 anonymousClass1939LIZ = adCardDependManager.LIZ();
                                    String logExtra = null;
                                    if (anonymousClass1939LIZ != null) {
                                        strLIZJ = anonymousClass1939LIZ.LIZJ(this.b);
                                    } else {
                                        strLIZJ = null;
                                    }
                                    AnonymousClass1939 anonymousClass1939LIZ2 = adCardDependManager.LIZ();
                                    if (anonymousClass1939LIZ2 != null) {
                                        lValueOf = Long.valueOf(anonymousClass1939LIZ2.LJIILIIL(this.b));
                                    } else {
                                        lValueOf = null;
                                    }
                                    Context context2 = this.w;
                                    if (context2 != null) {
                                        C19863412gv c19863412gvLIZ = C19863512gw.LIZ();
                                        c19863412gvLIZ.LIZ = "draw_ad";
                                        c19863412gvLIZ.LIZJ = "live_card_showfail";
                                        c19863412gvLIZ.LIZ();
                                        Aweme aweme2 = this.b;
                                        if (aweme2 != null && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null) {
                                            logExtra = awemeRawAdLIZIZ3.getLogExtra();
                                        }
                                        c19863412gvLIZ.LIZIZ.LIZ("log_extra", logExtra);
                                        JSONObject jSONObject = new JSONObject();
                                        jSONObject.put("anchor_id", strLIZJ);
                                        jSONObject.put("room_id", lValueOf);
                                        jSONObject.put("fail_reason", str2);
                                        c19863412gvLIZ.LIZIZ.LIZ("ad_extra_data", jSONObject);
                                        c19863412gvLIZ.LIZLLL = ProfileManager.VERSION;
                                        c19863412gvLIZ.LIZIZ(context2);
                                    }
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(context, aweme, adHalfWebPage);
                                    Intrinsics.checkNotNullParameter(adHalfWebPage, "adHalfWebPage");
                                    this.w = context;
                                    this.x = str;
                                }
                            };
                        }
                        return new AnonymousClass1957(context, aweme, adHalfWebPage) { // from class: X.0qwf
                            @Override // X.AnonymousClass1956
                            public final String LIZJ() {
                                return "general_ad_card";
                            }

                            @Override // X.AnonymousClass1957, X.AnonymousClass1956, androidx.lifecycle.LifecycleEventObserver
                            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                                super.onStateChanged(lifecycleOwner, event);
                            }

                            @Subscribe
                            public final void onEvent(AdCardClose adCardClose) {
                                if (AwemeRawAdExtensions.LIZIZ(this.b) != null) {
                                    AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(this.b);
                                    Intrinsics.checkNotNull(awemeRawAdLIZIZ3);
                                    if (!awemeRawAdLIZIZ3.isCardOnceClick()) {
                                        AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(this.b);
                                        Intrinsics.checkNotNull(awemeRawAdLIZIZ4);
                                        awemeRawAdLIZIZ4.setCardOnceClick(true);
                                        C1556310qUc c1556310qUc = new C1556310qUc();
                                        c1556310qUc.LIZIZ = false;
                                        C1556320qUd c1556320qUdLIZ = c1556310qUc.LIZ();
                                        C195J c195j = this.e;
                                        if (c195j != null) {
                                            c195j.c.postValue(c1556320qUdLIZ);
                                        }
                                    }
                                }
                            }

                            {
                                Intrinsics.checkNotNullParameter(adHalfWebPage, "adHalfWebPage");
                            }
                        };
                    }
                    if (num.intValue() == 18) {
                        return new AnonymousClass1957(context, aweme, adHalfWebPage, str) { // from class: X.12gx
                            public final Context w;
                            public final String x;

                            @Override // X.AnonymousClass1956
                            public final String LIZJ() {
                                return "feed_live_ad_card";
                            }

                            @Override // X.AnonymousClass1957, X.AnonymousClass1956, androidx.lifecycle.LifecycleEventObserver
                            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                                super.onStateChanged(lifecycleOwner, event);
                            }

                            @Override // X.AnonymousClass1956
                            public final Map<String, Object> LIZLLL() {
                                Map<String, String> trackParams;
                                AwemeRawAd awemeRawAdLIZIZ3;
                                Map<String, Object> mapLIZLLL = super.LIZLLL();
                                Intrinsics.checkNotNullExpressionValue(mapLIZLLL, "getAdExtraDataMap(...)");
                                Aweme aweme2 = this.b;
                                List<AdQpons> adQpons = null;
                                if (aweme2 != null && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null) {
                                    adQpons = awemeRawAdLIZIZ3.getAdQpons();
                                }
                                if (adQpons != null && !adQpons.isEmpty()) {
                                    ((HashMap) mapLIZLLL).put("click_type", "bonus");
                                }
                                HashMap map = (HashMap) mapLIZLLL;
                                map.put("card_show_duration", Long.valueOf(SystemClock.elapsedRealtime() - C1570190qr0.LIZ));
                                CardStruct cardStructLIZJ = AnonymousClass1938.LIZJ(this.b, this.x);
                                if (cardStructLIZJ != null && (trackParams = cardStructLIZJ.getTrackParams()) != null && !trackParams.isEmpty()) {
                                    for (Map.Entry<String, String> entry : trackParams.entrySet()) {
                                        map.put(entry.getKey(), entry.getValue());
                                    }
                                }
                                return mapLIZLLL;
                            }

                            @Override // X.AnonymousClass1956
                            public final void LJI() throws JSONException {
                                String strLIZJ;
                                Long lValueOf;
                                AwemeRawAd awemeRawAdLIZIZ3;
                                super.LJI();
                                AdCardDependManager adCardDependManager = AdCardDependManager.LIZIZ;
                                AnonymousClass1939 anonymousClass1939LIZ = adCardDependManager.LIZ();
                                String logExtra = null;
                                if (anonymousClass1939LIZ != null) {
                                    strLIZJ = anonymousClass1939LIZ.LIZJ(this.b);
                                } else {
                                    strLIZJ = null;
                                }
                                AnonymousClass1939 anonymousClass1939LIZ2 = adCardDependManager.LIZ();
                                if (anonymousClass1939LIZ2 != null) {
                                    lValueOf = Long.valueOf(anonymousClass1939LIZ2.LJIILIIL(this.b));
                                } else {
                                    lValueOf = null;
                                }
                                Context context2 = this.w;
                                if (context2 != null) {
                                    C19863412gv c19863412gvLIZ = C19863512gw.LIZ();
                                    c19863412gvLIZ.LIZ = "draw_ad";
                                    c19863412gvLIZ.LIZJ = "live_card_click";
                                    c19863412gvLIZ.LIZ();
                                    Aweme aweme2 = this.b;
                                    if (aweme2 != null && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null) {
                                        logExtra = awemeRawAdLIZIZ3.getLogExtra();
                                    }
                                    c19863412gvLIZ.LIZIZ.LIZ("log_extra", logExtra);
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("anchor_id", strLIZJ);
                                    jSONObject.put("room_id", lValueOf);
                                    c19863412gvLIZ.LIZIZ.LIZ("ad_extra_data", jSONObject);
                                    c19863412gvLIZ.LIZLLL = ProfileManager.VERSION;
                                    c19863412gvLIZ.LIZIZ(context2);
                                }
                            }

                            @Override // X.AnonymousClass1956
                            public final void LJIIJ() throws JSONException {
                                String strLIZJ;
                                Long lValueOf;
                                AwemeRawAd awemeRawAdLIZIZ3;
                                super.LJIIJ();
                                AdCardDependManager adCardDependManager = AdCardDependManager.LIZIZ;
                                AnonymousClass1939 anonymousClass1939LIZ = adCardDependManager.LIZ();
                                String logExtra = null;
                                if (anonymousClass1939LIZ != null) {
                                    strLIZJ = anonymousClass1939LIZ.LIZJ(this.b);
                                } else {
                                    strLIZJ = null;
                                }
                                AnonymousClass1939 anonymousClass1939LIZ2 = adCardDependManager.LIZ();
                                if (anonymousClass1939LIZ2 != null) {
                                    lValueOf = Long.valueOf(anonymousClass1939LIZ2.LJIILIIL(this.b));
                                } else {
                                    lValueOf = null;
                                }
                                Context context2 = this.w;
                                if (context2 != null) {
                                    C19863412gv c19863412gvLIZ = C19863512gw.LIZ();
                                    c19863412gvLIZ.LIZ = "draw_ad";
                                    c19863412gvLIZ.LIZJ = "live_card_show";
                                    c19863412gvLIZ.LIZ();
                                    Aweme aweme2 = this.b;
                                    if (aweme2 != null && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null) {
                                        logExtra = awemeRawAdLIZIZ3.getLogExtra();
                                    }
                                    c19863412gvLIZ.LIZIZ.LIZ("log_extra", logExtra);
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("anchor_id", strLIZJ);
                                    jSONObject.put("room_id", lValueOf);
                                    c19863412gvLIZ.LIZIZ.LIZ("ad_extra_data", jSONObject);
                                    c19863412gvLIZ.LIZLLL = ProfileManager.VERSION;
                                    c19863412gvLIZ.LIZIZ(context2);
                                }
                            }

                            @Override // X.AnonymousClass1956, X.C195Y
                            public final void LIZ(Boolean bool) throws JSONException {
                                String strLIZJ;
                                Long lValueOf;
                                AwemeRawAd awemeRawAdLIZIZ3;
                                super.LIZ(Boolean.valueOf(bool.booleanValue()));
                                AdCardDependManager adCardDependManager = AdCardDependManager.LIZIZ;
                                AnonymousClass1939 anonymousClass1939LIZ = adCardDependManager.LIZ();
                                String logExtra = null;
                                if (anonymousClass1939LIZ != null) {
                                    strLIZJ = anonymousClass1939LIZ.LIZJ(this.b);
                                } else {
                                    strLIZJ = null;
                                }
                                AnonymousClass1939 anonymousClass1939LIZ2 = adCardDependManager.LIZ();
                                if (anonymousClass1939LIZ2 != null) {
                                    lValueOf = Long.valueOf(anonymousClass1939LIZ2.LJIILIIL(this.b));
                                } else {
                                    lValueOf = null;
                                }
                                Context context2 = this.w;
                                if (context2 != null) {
                                    C19863412gv c19863412gvLIZ = C19863512gw.LIZ();
                                    c19863412gvLIZ.LIZ = "draw_ad";
                                    c19863412gvLIZ.LIZJ = "live_card_close";
                                    c19863412gvLIZ.LIZ();
                                    Aweme aweme2 = this.b;
                                    if (aweme2 != null && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null) {
                                        logExtra = awemeRawAdLIZIZ3.getLogExtra();
                                    }
                                    c19863412gvLIZ.LIZIZ.LIZ("log_extra", logExtra);
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("anchor_id", strLIZJ);
                                    jSONObject.put("room_id", lValueOf);
                                    c19863412gvLIZ.LIZIZ.LIZ("ad_extra_data", jSONObject);
                                    c19863412gvLIZ.LIZLLL = ProfileManager.VERSION;
                                    c19863412gvLIZ.LIZIZ(context2);
                                }
                            }

                            @Override // X.AnonymousClass1956
                            public final void LJIIJJI(String str2) throws JSONException {
                                String strLIZJ;
                                Long lValueOf;
                                AwemeRawAd awemeRawAdLIZIZ3;
                                super.LJIIJJI(str2);
                                AdCardDependManager adCardDependManager = AdCardDependManager.LIZIZ;
                                AnonymousClass1939 anonymousClass1939LIZ = adCardDependManager.LIZ();
                                String logExtra = null;
                                if (anonymousClass1939LIZ != null) {
                                    strLIZJ = anonymousClass1939LIZ.LIZJ(this.b);
                                } else {
                                    strLIZJ = null;
                                }
                                AnonymousClass1939 anonymousClass1939LIZ2 = adCardDependManager.LIZ();
                                if (anonymousClass1939LIZ2 != null) {
                                    lValueOf = Long.valueOf(anonymousClass1939LIZ2.LJIILIIL(this.b));
                                } else {
                                    lValueOf = null;
                                }
                                Context context2 = this.w;
                                if (context2 != null) {
                                    C19863412gv c19863412gvLIZ = C19863512gw.LIZ();
                                    c19863412gvLIZ.LIZ = "draw_ad";
                                    c19863412gvLIZ.LIZJ = "live_card_showfail";
                                    c19863412gvLIZ.LIZ();
                                    Aweme aweme2 = this.b;
                                    if (aweme2 != null && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null) {
                                        logExtra = awemeRawAdLIZIZ3.getLogExtra();
                                    }
                                    c19863412gvLIZ.LIZIZ.LIZ("log_extra", logExtra);
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("anchor_id", strLIZJ);
                                    jSONObject.put("room_id", lValueOf);
                                    jSONObject.put("fail_reason", str2);
                                    c19863412gvLIZ.LIZIZ.LIZ("ad_extra_data", jSONObject);
                                    c19863412gvLIZ.LIZLLL = ProfileManager.VERSION;
                                    c19863412gvLIZ.LIZIZ(context2);
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context, aweme, adHalfWebPage);
                                Intrinsics.checkNotNullParameter(adHalfWebPage, "adHalfWebPage");
                                this.w = context;
                                this.x = str;
                            }
                        };
                    }
                } else {
                    return new AnonymousClass1957(context, aweme, adHalfWebPage) { // from class: X.195I
                        @Override // X.AnonymousClass1956
                        public final String LIZJ() {
                            return "coupon_ad_card";
                        }

                        @Override // X.AnonymousClass1957, X.AnonymousClass1956, androidx.lifecycle.LifecycleEventObserver
                        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                            super.onStateChanged(lifecycleOwner, event);
                        }

                        @Override // X.AnonymousClass1956
                        public final void LJI() {
                            super.LJI();
                            AnonymousClass1922 anonymousClass1922 = new AnonymousClass1922();
                            anonymousClass1922.LIZIZ = "click";
                            anonymousClass1922.LIZJ = "card";
                            anonymousClass1922.LIZJ(this.b);
                            LJIIL(anonymousClass1922.LIZLLL());
                            if (AdCardDependManager.LIZIZ.LIZ() != null) {
                                EventBusWrapper.post(new C1565510qjS(this.b, 17));
                            }
                        }

                        @Override // X.AnonymousClass1956
                        public final void LJIIJ() {
                            CardStruct cardStructLJIJJ;
                            super.LJIIJ();
                            if (AdCardDependManager.LIZIZ.LIZ() != null && (cardStructLJIJJ = CommonAdDataBaseUtils.LJIJJ(this.b)) != null && cardStructLJIJJ.getCardStyle() != 2 && this.c.getWebView() != null) {
                                this.c.getWebView().setBackgroundResource(R.drawable.__res_0x7f080a15);
                            }
                        }

                        {
                            this.v = R.drawable.__res_0x7f083237;
                            this.f = true;
                        }
                    };
                }
            }
        }
        return new AnonymousClass1956(context, aweme, adHalfWebPage) { // from class: X.195E
            @Override // X.AnonymousClass1956
            public final String LIZJ() {
                return "landing_page_ad_card";
            }

            @Override // X.AnonymousClass1956, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // X.AnonymousClass1956
            public final boolean LJIILIIL() {
                return !C1570190qr0.LIZ(this.b);
            }

            @Override // X.AnonymousClass1956, X.C195Y
            public final void release() {
                super.release();
                if (C1570190qr0.LIZ(this.b) && this.h) {
                    AnonymousClass1922 anonymousClass1922 = new AnonymousClass1922();
                    anonymousClass1922.LIZIZ = "othershow_over";
                    anonymousClass1922.LIZJ = "coupon";
                    anonymousClass1922.LIZJ(this.b);
                    LJIIL(anonymousClass1922.LIZLLL());
                }
            }

            @Override // X.AnonymousClass1956
            public final void LJI() {
                if (AdCardDependManager.LIZIZ.LIZ() == null) {
                    return;
                }
                super.LJI();
                AnonymousClass1922 anonymousClass1922 = new AnonymousClass1922();
                anonymousClass1922.LIZIZ = "otherclick";
                anonymousClass1922.LIZJ = "card";
                anonymousClass1922.LIZJ(this.b);
                LJIIL(anonymousClass1922.LIZLLL());
                C1554520qRj c1554520qRjLJIIIIZZ = ((AdRouterTaskFactoryServiceImpl) C21400218iD.LIZLLL()).LJIIIIZZ(this.b, "draw_ad");
                c1554520qRjLJIIIIZZ.LIZ.LJI = 33;
                c1554520qRjLJIIIIZZ.LIZIZ.LJIILL = "click_ad_card";
                ((AdRouterTaskFactoryServiceImpl) C21400218iD.LIZLLL()).LJ(c1554520qRjLJIIIIZZ, this.a).execute();
                if (AwemeRawAdExtensions.LIZIZ(this.b) != null && AwemeRawAdExtensions.LIZIZ(this.b).getDisableAutoTrackClick()) {
                    AnonymousClass1922 anonymousClass19222 = new AnonymousClass1922();
                    anonymousClass19222.LIZIZ = "click";
                    anonymousClass19222.LIZJ = "card";
                    anonymousClass19222.LIZJ(this.b);
                    LJIIL(anonymousClass19222.LIZLLL());
                }
            }

            @Override // X.AnonymousClass1956
            public final void LJIIJ() {
                boolean zLJIILL;
                super.LJIIJ();
                AdCardDependManager adCardDependManager = AdCardDependManager.LIZIZ;
                if (adCardDependManager.LIZ() != null) {
                    zLJIILL = adCardDependManager.LIZ().LJIILL(this.b);
                } else {
                    zLJIILL = false;
                }
                if (AwemeRawAdExtensions.LIZIZ(this.b) != null) {
                    if (LJIILIIL() && !AwemeRawAdExtensions.LIZIZ(this.b).getDisableAutoTrackClick()) {
                        AnonymousClass1922 anonymousClass1922 = new AnonymousClass1922();
                        anonymousClass1922.LIZIZ = "click";
                        anonymousClass1922.LIZJ = "card";
                        anonymousClass1922.LIZJ(this.b);
                        anonymousClass1922.LJI = zLJIILL;
                        LJIIL(anonymousClass1922.LIZLLL());
                    }
                    if (adCardDependManager.LIZ() != null) {
                        adCardDependManager.LIZ().LJJIII(this.b);
                    }
                }
            }

            {
                this.f = true;
            }
        };
    }
}
