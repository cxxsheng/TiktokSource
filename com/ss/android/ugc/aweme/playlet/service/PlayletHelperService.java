package com.ss.android.ugc.aweme.playlet.service;

import O.O;
import X.C0XEQ;
import X.C1025120cfr;
import X.C1398170mNY;
import X.C1672810tWW;
import X.C1692520u2J;
import X.C1694090u4q;
import X.C1694610u5g;
import X.C1695220u6f;
import X.C1696930u9Q;
import X.C1696980u9V;
import X.C1697090u9g;
import X.C1697130u9k;
import X.C1697550uAQ;
import X.C1697990uB8;
import X.C1699130uCy;
import X.C281310Ata;
import X.C281320Atb;
import X.C372301Py;
import X.C8398039t;
import X.C857520Xdj;
import X.InterfaceC1255000ied;
import X.InterfaceC1398180mNZ;
import X.InterfaceC1693070u3C;
import X.InterfaceC1992507kW;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.paas.HostInfoPresenter;
import com.bytedance.android.ug.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.ies.ugc.nunki.utils.NunkiKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.PushBody;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.entertainment.ab.PlayletStartOptExp;
import com.ss.android.ugc.aweme.exp.PlayletPerfExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.longvideo.VideoHighLightIds;
import com.ss.android.ugc.aweme.feed.model.longvideo.VideoHighLightIdsKt;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedEmptyUIModule;
import com.ss.android.ugc.aweme.feed.utils.JsonUtils;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.metrics.MobClickHelperV3$TrickEvent;
import com.ss.android.ugc.aweme.playlet.center.activity.PlayletCenterActivity;
import com.ss.android.ugc.aweme.playlet.cinema.PlayletCinemaActivity;
import com.ss.android.ugc.aweme.playlet.commonfeed.PlaySelectPresenter;
import com.ss.android.ugc.aweme.playlet.exp.PlayletCleanModeForNoPreviewExp;
import com.ss.android.ugc.aweme.playlet.exp.PlayletOutPlayExp;
import com.ss.android.ugc.aweme.playlet.experiment.SeriesHistoryTimeTypeExperiment;
import com.ss.android.ugc.aweme.playlet.experiment.SeriesInnerFirstFrameOptimizeExperiment;
import com.ss.android.ugc.aweme.playlet.experiment.SeriesTabControlByServer;
import com.ss.android.ugc.aweme.playlet.feed.bottom.FeedBottomSeriesModule;
import com.ss.android.ugc.aweme.playlet.feed.bottom.PlayletBarExp;
import com.ss.android.ugc.aweme.playlet.feed.bottom.SeriesBottomBarNativeExp;
import com.ss.android.ugc.aweme.playlet.feed.bottom.VideoPlayletBottomModule;
import com.ss.android.ugc.aweme.playlet.guide_dialog.PlayletTabGuideUtil;
import com.ss.android.ugc.aweme.playlet.mob.MobTracker;
import com.ss.android.ugc.aweme.playlet.optimize.ColdStartManager;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesViewModel;
import com.ss.android.ugc.aweme.playlet.preload.FeedFreeBtnPreload;
import com.ss.android.ugc.aweme.playlet.preload.SeriesDataPrefetchManager;
import com.ss.android.ugc.aweme.playlet.push.PlayletCustomPushUtil;
import com.ss.android.ugc.aweme.playlet.push.PletletPushResponse;
import com.ss.android.ugc.aweme.playlet.related.RelatedSeriesFlow;
import com.ss.android.ugc.aweme.playlet.schedule.PlayletBootSchedule;
import com.ss.android.ugc.aweme.playlet.setting.EnableMobPlaylet;
import com.ss.android.ugc.aweme.playlet.setting.PlayletAllowInheritSpeed;
import com.ss.android.ugc.aweme.playlet.setting.PlayletEnterPagePreloadExpV2;
import com.ss.android.ugc.aweme.playlet.setting.PlayletPageCleanInfoAreaExperiment;
import com.ss.android.ugc.aweme.playlet.setting.PlayletPageMaskLayerImmersiveExperiment;
import com.ss.android.ugc.aweme.playlet.setting.PlayletPinchModeExperiment;
import com.ss.android.ugc.aweme.playlet.tab.PlayletOfflineCacheLoader;
import com.ss.android.ugc.aweme.playlet.videodetail.PlayletVideoPlayActivity;
import com.ss.android.ugc.aweme.playlet.videodetail.enter.PlayletSearchEnterOptExperiment;
import com.ss.android.ugc.aweme.playlet.videodetail.reportapi.ReportHistoryApi;
import com.ss.android.ugc.aweme.playlet.videodetail.reportapi.ReportHistoryResponse;
import com.ss.android.ugc.aweme.profile.model.ProfileTabItem;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.GrantByStrategyConfig;
import com.ss.ugc.aweme.SeriesMaterialInfo;
import com.ss.ugc.aweme.SeriesStructV2;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public class PlayletHelperService implements IPlayletHelperService {
    public static volatile PlayletHelperService LIZLLL;
    public String LIZ;
    public Pair<String, Long> LIZIZ;
    public int LIZJ = -1;

    public static PlayletHelperService LJJJIL() {
        if (LIZLLL == null) {
            synchronized (PlayletHelperService.class) {
                if (LIZLLL == null) {
                    LIZLLL = new PlayletHelperService();
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final boolean LJJIIZI(Aweme aweme, String str) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final Object LJJIIJ() {
        return new InterfaceC1255000ied() { // from class: X.0ifD
            @Override // X.InterfaceC1255000ied
            public final String getId() {
                return "PlayletPreloadTaskMatcher";
            }

            /* JADX WARN: Removed duplicated region for block: B:28:0x0058  */
            @Override // X.InterfaceC1255000ied
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.AbstractC2276421Dwj<?> LIZ(X.InterfaceC1255020ief r7) {
                /*
                    r6 = this;
                    java.lang.String r0 = "preloadContext"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                    com.ss.android.ugc.aweme.route_preload.PreloadScene r2 = r7.getScene()
                    r5 = 1
                    r1 = 0
                    if (r2 == 0) goto L5c
                    com.ss.android.ugc.aweme.route_preload.PreloadScene r0 = com.ss.android.ugc.aweme.route_preload.PreloadScene.PUSH
                    if (r0 == r2) goto L15
                    com.ss.android.ugc.aweme.route_preload.PreloadScene r0 = com.ss.android.ugc.aweme.route_preload.PreloadScene.DEEPLINK_EXTERNAL
                    if (r2 != r0) goto L5c
                L15:
                    r4 = 1
                L16:
                    java.lang.String r0 = r7.LIZIZ()
                    r3 = 0
                    if (r0 == 0) goto L3e
                    android.net.Uri r2 = android.net.Uri.parse(r0)
                    if (r2 == 0) goto L5a
                    java.lang.String r1 = r2.getHost()
                L27:
                    java.lang.String r0 = "playlet"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto L58
                    if (r2 == 0) goto L56
                    java.lang.String r1 = r2.getPath()
                L35:
                    java.lang.String r0 = "/detail"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 != 0) goto L58
                L3d:
                    r1 = r5
                L3e:
                    if (r4 == 0) goto L5e
                    if (r1 == 0) goto L5e
                    kotlin.Lazy r0 = com.ss.android.ugc.aweme.playlet.setting.PlayletOuterPreloadExp.LIZ
                    java.lang.Object r0 = r0.getValue()
                    java.lang.Boolean r0 = (java.lang.Boolean) r0
                    boolean r0 = r0.booleanValue()
                    if (r0 == 0) goto L5e
                    X.0u9P r0 = new X.0u9P
                    r0.<init>(r7)
                    return r0
                L56:
                    r1 = r3
                    goto L35
                L58:
                    r5 = 0
                    goto L3d
                L5a:
                    r1 = r3
                    goto L27
                L5c:
                    r4 = 0
                    goto L16
                L5e:
                    return r3
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1255360ifD.LIZ(X.0ief):X.1Dwj");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final int LJJIJLIJ() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final void LJIIJ() {
        PlayletTabGuideUtil.INSTANCE.preloadCollectGuideConfigData();
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final QIPresenter LJIIJJI() {
        return new PlaySelectPresenter();
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final boolean LJIJ() {
        return PlayletEnterPagePreloadExpV2.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final boolean LJJIII() {
        return SeriesInnerFirstFrameOptimizeExperiment.LIZ().LJIIJJI();
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final boolean LJJIZ() {
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity == null || !(topActivity instanceof PlayletVideoPlayActivity)) {
            return false;
        }
        return true;
    }

    public static IPlayletHelperService LJJJI() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPlayletHelperService.class, false);
        if (serviceFromMap != null) {
            return (IPlayletHelperService) serviceFromMap;
        }
        return LJJJIL();
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final boolean LJJIFFI() {
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity == null) {
            return false;
        }
        if (!(topActivity instanceof PlayletCenterActivity) && !(topActivity instanceof PlayletCinemaActivity)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final void LIZLLL(VideoItemParams videoItemParams) {
        C1696930u9Q.LIZJ(videoItemParams);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final void LJJ(int i) {
        this.LIZJ = i;
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final void LJJIJIIJIL(Pair<String, Long> pair) {
        this.LIZIZ = pair;
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final void setPreviousPage(String str) {
        this.LIZ = str;
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final boolean LJ(String str) {
        return C1697990uB8.LIZ(str);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final void LJIILIIL(VideoItemParams videoItemParams) {
        if (videoItemParams instanceof VideoItemParams) {
            FeedFreeBtnPreload.LIZJ(videoItemParams);
        }
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final void LJIILLIIL(C0XEQ c0xeq) {
        CopyOnWriteArrayList<InterfaceC1398180mNZ> copyOnWriteArrayList = C1398170mNY.LIZ;
        if (c0xeq != null) {
            C1398170mNY.LIZ.remove(c0xeq);
        }
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final void LJIJI(C0XEQ c0xeq) {
        CopyOnWriteArrayList<InterfaceC1398180mNZ> copyOnWriteArrayList = C1398170mNY.LIZ;
        if (c0xeq != null) {
            C1398170mNY.LIZ.add(c0xeq);
        }
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final InterfaceC1693070u3C LIZJ(FragmentActivity fragmentActivity) {
        C857520Xdj.LIZ.getClass();
        return new C1694090u4q((SeriesViewModel) C857520Xdj.LJ(fragmentActivity, null, false).get(SeriesViewModel.class));
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final String LJII(String str) {
        HashMap<String, String> map = SeriesDataPrefetchManager.LIZ;
        if (StringExtKt.isNotNullOrEmpty(str)) {
            HashMap<String, String> map2 = SeriesDataPrefetchManager.LIZ;
            if (map2.containsKey(str)) {
                return map2.get(str);
            }
            return null;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final boolean LJIIIZ(Aweme aweme) {
        if ((aweme.entertainmentUiConfig == null || aweme.playletCardType <= 0) && aweme.getAwemeType() != 191) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final boolean LJIJJLI(String str) {
        if (TextUtils.equals(str, "playlet")) {
            Lazy lazy = PlayletPageCleanInfoAreaExperiment.LIZ;
            if (((Boolean) PlayletPageCleanInfoAreaExperiment.LIZ.getValue()).booleanValue()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final boolean LJJIJIL(FragmentActivity fragmentActivity) {
        if ((fragmentActivity instanceof PlayletVideoPlayActivity) && ((Boolean) PlayletAllowInheritSpeed.LIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }

    public static String LJJJJ(Aweme aweme) {
        try {
            String strOptString = new JSONObject(aweme.seriesInfo.extra).optString("log_extra");
            if (TextUtils.isEmpty(strOptString)) {
                return "";
            }
            return GsonUtil.toJson((C372301Py) GsonUtil.fromJson(strOptString, C372301Py.class));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.se.PlayletHelperService", "gadp", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final boolean LJIILL(String str) {
        if (!TextUtils.equals(str, "playlet") && !TextUtils.equals(str, "playlet_center_page_stream")) {
            return false;
        }
        Lazy lazy = PlayletPageMaskLayerImmersiveExperiment.LIZ;
        return ((Boolean) PlayletPageMaskLayerImmersiveExperiment.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final boolean LJIIZILJ(Aweme aweme) {
        if (aweme != null) {
            if ((aweme.isSeriesAweme() || aweme.isMixAweme()) && ((Boolean) PlayletPinchModeExperiment.LIZ.getValue()).booleanValue()) {
                if (C1692520u2J.LIZIZ.LJFF(aweme)) {
                    return ((Boolean) PlayletCleanModeForNoPreviewExp.LIZ.getValue()).booleanValue();
                }
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final QUIModule LJJIIZ(boolean z) {
        if (PlayletBarExp.LIZ() && !z) {
            return new FeedEmptyUIModule();
        }
        if (((Boolean) SeriesBottomBarNativeExp.LIZ.getValue()).booleanValue()) {
            return new FeedBottomSeriesModule();
        }
        return (QUIModule) NunkiKt.LJ(new VideoPlayletBottomModule(), "VideoPlayletBottomModule");
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final boolean LJJIJL(Object obj) {
        PushBody pushBody;
        JSONObject jSONObject;
        String str;
        Object objCreateFailure;
        if ((obj instanceof PushBody) && (pushBody = (PushBody) obj) != null && (jSONObject = pushBody.f8107t) != null && (str = pushBody.h) != null) {
            try {
                if (TextUtils.equals(jSONObject.optString("event_type"), "playlet_exist_app__")) {
                    String strOptString = new JSONObject(str).optString(MiPushMessage.KEY_EXTRA);
                    ALog.i("PlayletCustomPushUtil", O.C("receive playlet push info = ", strOptString));
                    PletletPushResponse pletletPushResponse = (PletletPushResponse) GsonUtil.fromJson(strOptString, PletletPushResponse.class);
                    if (pletletPushResponse.isValid()) {
                        Intrinsics.checkNotNull(pletletPushResponse);
                        PlayletCustomPushUtil.LJI(pletletPushResponse, pushBody);
                        return true;
                    }
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pla2.pus.PlayletCustomPushUtil", "handlePushMsg", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                ALog.i("PlayletCustomPushUtil", O.C("parse playlet push error = ", thM1869exceptionOrNullimpl.getMessage()));
                return false;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final Boolean LJJIL(User user) {
        Boolean bool;
        boolean z;
        if (SeriesTabControlByServer.LIZ()) {
            if (user != null && user.getProfileTabInfoStruct() != null && user.getProfileTabInfoStruct().getProfileTabList() != null) {
                for (ProfileTabItem profileTabItem : user.getProfileTabInfoStruct().getProfileTabList()) {
                    if (profileTabItem.getId() == 17 || profileTabItem.getId() == 41) {
                        z = true;
                        break;
                    }
                }
            }
            z = false;
        } else {
            if (user != null && (bool = user.isSeriesUser) != null && bool.booleanValue() && user.getVerificationType() == 4) {
                z = true;
                break;
            }
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final void LJIILJJIL(FragmentActivity fragmentActivity, HashMap<String, String> map) {
        C857520Xdj.LIZ.getClass();
        SeriesViewModel seriesViewModel = (SeriesViewModel) C857520Xdj.LJ(fragmentActivity, null, false).get(SeriesViewModel.class);
        if (seriesViewModel != null) {
            seriesViewModel.y1.postValue(map);
        }
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final boolean LJJIJ(Aweme aweme, String str) {
        if (aweme.isSeriesAweme() && TextUtils.equals(str, "homepage_hot") && ((Boolean) PlayletOutPlayExp.LIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final Map LJJIJIIJI(Aweme aweme, String str) {
        if (!((Boolean) EnableMobPlaylet.LIZ.getValue()).booleanValue()) {
            return new HashMap();
        }
        C1695220u6f c1695220u6f = new C1695220u6f(str, "");
        c1695220u6f.LIZLLL(aweme);
        return C1697130u9k.LIZ(c1695220u6f.LIZIZ(false, true), true, null, 6);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final void LJJII(View view, Aweme aweme) {
        String aid;
        if (((Boolean) PlayletSearchEnterOptExperiment.LIZ.getValue()).booleanValue() && !C1696930u9Q.LIZIZ(aweme) && view != null && aweme != null && (aid = aweme.getAid()) != null) {
            C1696980u9V.LJFF = aid;
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
            C1696980u9V.LIZ = Integer.valueOf(iArr[0]);
            C1696980u9V.LIZIZ = Integer.valueOf(iArr[1]);
            C1696980u9V.LIZJ = Integer.valueOf(view.getWidth());
            C1696980u9V.LIZLLL = Integer.valueOf(view.getHeight());
            C1696980u9V.LJ = true;
        }
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final void LJJJ(final Context context, String str) {
        if (context != null && str != null) {
            try {
                Uri uri = Uri.parse(str);
                String queryParameter = uri.getQueryParameter("from");
                if (queryParameter != null) {
                    if (TextUtils.equals(queryParameter, "micro_end")) {
                        final String queryParameter2 = uri.getQueryParameter("playlet_widget_back_dest");
                        if (queryParameter2 != null) {
                            if (!TextUtils.isEmpty(queryParameter2)) {
                                if (HostInfoPresenter.INSTANCE.isDouyinLite()) {
                                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                                    QmiHandler.setName2(transmitHandler, "SeriesCommonUtils_tryJumpFromWidgetRecord");
                                    transmitHandler.post(new Runnable() { // from class: X.03Ag
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            SmartRouter.buildRoute(context, queryParameter2).open();
                                        }
                                    });
                                } else {
                                    SmartRouter.buildRoute(context, queryParameter2).open();
                                }
                            }
                        } else {
                            return;
                        }
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pla2.uti.SeriesCommonUtils", "tryJumpFromWidgetRecord", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final void LIZ(Long l, Aweme aweme) {
        SeriesStructV2 seriesStructV2;
        String parentAid;
        int i;
        ReportHistoryApi value;
        if (AccountProxyService.userService().isLogin() && aweme != null && aweme.isSeriesAweme() && l != null && l.longValue() > 0) {
            if ((((Boolean) SeriesHistoryTimeTypeExperiment.LIZ.getValue()).booleanValue() || l.longValue() >= SettingsManager.getInstance().getIntValue("playlet_save_history_limit_second ", 10) * 1000) && (seriesStructV2 = aweme.seriesInfo) != null && seriesStructV2.stats != null) {
                String seriesId = "";
                if (aweme.getAid() == null) {
                    parentAid = "";
                } else {
                    parentAid = aweme.getAid();
                }
                if (aweme.getSeriesId() != null) {
                    seriesId = aweme.getSeriesId();
                }
                VideoHighLightIds videoHighLightIdsLIZ = VideoHighLightIdsKt.LIZ(aweme);
                if (videoHighLightIdsLIZ != null) {
                    parentAid = videoHighLightIdsLIZ.getParentAid();
                }
                SeriesMaterialInfo seriesMaterialInfo = aweme.seriesMaterialInfo;
                if (seriesMaterialInfo != null) {
                    i = seriesMaterialInfo.materialType;
                } else {
                    i = 0;
                }
                ReportHistoryApi.LIZ.getClass();
                if (PlayletPerfExp.LIZ().LJ()) {
                    value = ReportHistoryApi.Companion.LIZIZ.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "<get-INSTANCE>(...)");
                } else {
                    value = (ReportHistoryApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(ReportHistoryApi.class);
                    Intrinsics.checkNotNullExpressionValue(value, "createInternal(...)");
                }
                value.reportPlayletPlayedHistoryWithPosition(aweme.seriesInfo.stats.currentEpisode, seriesId, parentAid, l.longValue(), i).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<ReportHistoryResponse>() { // from class: X.0u9b
                    @Override // io.reactivex.Observer
                    public final void onComplete() {
                    }

                    @Override // io.reactivex.Observer
                    public final void onError(Throwable th) {
                    }

                    @Override // io.reactivex.Observer
                    public final void onSubscribe(Disposable disposable) {
                    }

                    @Override // io.reactivex.Observer
                    public final /* bridge */ /* synthetic */ void onNext(ReportHistoryResponse reportHistoryResponse) {
                    }
                });
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final Aweme LJFF(FragmentActivity fragmentActivity, String str) {
        Object next;
        if (fragmentActivity instanceof FragmentActivity) {
            C857520Xdj.LIZ.getClass();
            SeriesViewModel seriesViewModel = (SeriesViewModel) C857520Xdj.LJ(fragmentActivity, null, false).get(SeriesViewModel.class);
            if (str == null) {
                seriesViewModel.getClass();
            } else {
                Aweme awemeNl1 = seriesViewModel.Nl1(str);
                if (awemeNl1 != null) {
                    return awemeNl1;
                }
                Iterator<Map.Entry<String, HashMap<Integer, RelatedSeriesFlow>>> it = seriesViewModel.C.entrySet().iterator();
                while (it.hasNext()) {
                    Iterator<Map.Entry<Integer, RelatedSeriesFlow>> it2 = it.next().getValue().entrySet().iterator();
                    while (it2.hasNext()) {
                        Iterator it3 = ((ArrayList) it2.next().getValue().nl1()).iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                next = it3.next();
                                if (Intrinsics.areEqual(((Aweme) next).getAid(), str)) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        Aweme aweme = (Aweme) next;
                        if (aweme != null) {
                            return aweme;
                        }
                    }
                }
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final Map<String, String> LJIIL(Aweme aweme, String str) {
        HashMap map = new HashMap();
        if (aweme == null) {
            return map;
        }
        if (aweme.isSeriesAweme() || ((aweme.isMixAweme() && C1699130uCy.LJIJ(aweme.getMixInfo())) || aweme.isCopyRightLongVideo() || aweme.chargeInfo != null)) {
            try {
                MobTracker.INSTANCE.getClass();
                Map mapLJII = MobTracker.LJII(aweme, str, false);
                if (mapLJII != null) {
                    map.putAll(mapLJII);
                    map.remove("enter_from");
                    map.remove("author_id");
                }
                map.put("playlet_id", aweme.getSeriesId());
                if (!TextUtils.isEmpty(this.LIZ)) {
                    map.put("previous_page", this.LIZ);
                }
                C1694610u5g c1694610u5g = C1694610u5g.LIZIZ;
                map.put("ce_content_id", c1694610u5g.LJJIII(aweme));
                map.put("ce_content_type", c1694610u5g.LJ(aweme));
                map.put("ce_content_pany_type", c1694610u5g.LJJIIJ(aweme));
                map.put("ce_item_pany_type", c1694610u5g.LJIIIZ(aweme));
                map.put("ce_current_group_id", aweme.getAid());
                return map;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.se.PlayletHelperService", "getEntertainmentVideoCollectMobParams", "java/lang/Exception", ProfileManager.VERSION);
                Log.e("PlayletHelperService", e.getMessage());
            }
        }
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0057  */
    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJJIIJZLJL(com.ss.android.ugc.aweme.feed.model.Aweme r7, java.lang.String r8) {
        /*
            r6 = this;
            java.lang.String r0 = "url"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            if (r7 == 0) goto Lbb
            android.net.Uri r5 = android.net.Uri.parse(r8)     // Catch: java.lang.Throwable -> La8
            android.net.Uri$Builder r4 = r5.buildUpon()     // Catch: java.lang.Throwable -> La8
            r0 = 2
            kotlin.Pair[] r2 = new kotlin.Pair[r0]     // Catch: java.lang.Throwable -> La8
            java.lang.String r1 = "from"
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r7)     // Catch: java.lang.Throwable -> La8
            if (r0 == 0) goto L20
            java.lang.String r0 = r0.getPageFrom()     // Catch: java.lang.Throwable -> La8
            if (r0 != 0) goto L22
        L20:
            java.lang.String r0 = ""
        L22:
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)     // Catch: java.lang.Throwable -> La8
            r0 = 0
            r2[r0] = r1     // Catch: java.lang.Throwable -> La8
            java.lang.String r1 = "enter_method_for_performance"
            java.lang.String r0 = "playlet_ad"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)     // Catch: java.lang.Throwable -> La8
            r0 = 1
            r2[r0] = r1     // Catch: java.lang.Throwable -> La8
            java.util.Map r3 = kotlin.collections.MapsKt.mutableMapOf(r2)     // Catch: java.lang.Throwable -> La8
            java.lang.String r0 = "playlet_id"
            java.lang.String r2 = r5.getQueryParameter(r0)     // Catch: java.lang.Throwable -> La8
            if (r2 == 0) goto L5f
            java.util.HashMap<java.lang.String, java.lang.String> r0 = com.ss.android.ugc.aweme.playlet.preload.SeriesDataPrefetchManager.LIZ     // Catch: java.lang.Throwable -> La8
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r2)     // Catch: java.lang.Throwable -> La8
            if (r0 == 0) goto L57
            java.util.HashMap<java.lang.String, java.lang.String> r1 = com.ss.android.ugc.aweme.playlet.preload.SeriesDataPrefetchManager.LIZ     // Catch: java.lang.Throwable -> La8
            boolean r0 = r1.containsKey(r2)     // Catch: java.lang.Throwable -> La8
            if (r0 == 0) goto L57
            java.lang.Object r1 = r1.get(r2)     // Catch: java.lang.Throwable -> La8
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> La8
            goto L58
        L57:
            r1 = 0
        L58:
            if (r1 == 0) goto L5f
            java.lang.String r0 = "aid"
            r3.put(r0, r1)     // Catch: java.lang.Throwable -> La8
        L5f:
            java.util.Set r0 = r3.entrySet()     // Catch: java.lang.Throwable -> La8
            java.util.Iterator r3 = r0.iterator()     // Catch: java.lang.Throwable -> La8
        L67:
            boolean r0 = r3.hasNext()     // Catch: java.lang.Throwable -> La8
            if (r0 == 0) goto L9a
            java.lang.Object r2 = r3.next()     // Catch: java.lang.Throwable -> La8
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2     // Catch: java.lang.Throwable -> La8
            java.lang.Object r0 = r2.getKey()     // Catch: java.lang.Throwable -> La8
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> La8
            java.lang.String r0 = r5.getQueryParameter(r0)     // Catch: java.lang.Throwable -> La8
            if (r0 == 0) goto L87
            int r0 = r0.length()     // Catch: java.lang.Throwable -> La8
            if (r0 == 0) goto L87
            r0 = 0
            goto L88
        L87:
            r0 = 1
        L88:
            if (r0 == 0) goto L67
            java.lang.Object r1 = r2.getKey()     // Catch: java.lang.Throwable -> La8
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> La8
            java.lang.Object r0 = r2.getValue()     // Catch: java.lang.Throwable -> La8
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> La8
            r4.appendQueryParameter(r1, r0)     // Catch: java.lang.Throwable -> La8
            goto L67
        L9a:
            android.net.Uri r0 = r4.build()     // Catch: java.lang.Throwable -> La8
            java.lang.String r1 = r0.toString()     // Catch: java.lang.Throwable -> La8
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Throwable -> La8
            return r1
        La8:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.pla2.uti.SeriesCommonUtils"
            java.lang.String r0 = "appendParamsForPlayletAd"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        Lbb:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.service.PlayletHelperService.LJJIIJZLJL(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String):java.lang.String");
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final void LJIJJ(Aweme aweme, Long l, boolean z) {
        PlayletOfflineCacheLoader.updateCache(aweme, l, z);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final Object LIZIZ(final Fragment fragment, final C1025120cfr c1025120cfr, final VideoItemParams videoItemParams) {
        return new C1672810tWW(fragment, c1025120cfr, videoItemParams) { // from class: X.0tWb
            public final VideoItemParams LJIIJJI;

            @Override // X.C1672810tWW
            public final boolean LJIIJ(int i) {
                return true;
            }

            @Override // X.C1672810tWW
            public final void LJIIIZ() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("immediatelyRunTask ");
                sb.append("forceExecuteInitAndBind");
                ColdStartManager.LJII(StringBuilderCache.release(sb));
                PlayletBootSchedule.LIZIZ();
                QLiveData.Companion.getClass();
                QLiveData.sExecutor = null;
            }

            @Override // X.C1672810tWW, X.InterfaceC816400Vtb
            public final boolean LJFF() {
                if (((Boolean) PlayletStartOptExp.LJFF.getValue()).booleanValue() && this.LJFF && Intrinsics.areEqual(this.LJIIJJI.getEventType(), "playlet") && Intrinsics.areEqual(this.LJIIJJI.LJJ().getPreviousPage(), "toufanglahuo")) {
                    int i = this.LIZLLL;
                    if ((i == 1 || i == 2) && !this.LJ) {
                        return true;
                    }
                    return false;
                }
                return false;
            }

            @Override // X.C1672810tWW
            public final void LJI(Runnable task) {
                Intrinsics.checkNotNullParameter(task, "task");
                CopyOnWriteArrayList<AbstractC1698820uCT> copyOnWriteArrayList = PlayletBootSchedule.LIZ;
                PlayletBootSchedule.LIZ(new C1672890tWe(task));
            }

            @Override // X.C1672810tWW
            public final void LJII(final Runnable task) {
                Intrinsics.checkNotNullParameter(task, "task");
                CopyOnWriteArrayList<AbstractC1698820uCT> copyOnWriteArrayList = PlayletBootSchedule.LIZ;
                PlayletBootSchedule.LIZ(new AbstractC1672880tWd() { // from class: X.0tWc
                    @Override // X.AbstractC1698820uCT
                    public final void LIZ() {
                        task.run();
                    }
                });
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(fragment, c1025120cfr, videoItemParams);
                Intrinsics.checkNotNullParameter(fragment, "lifecycleOwner");
                Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
                this.LJIIJJI = videoItemParams;
            }
        };
    }

    public final String LJJJJI(Aweme aweme, String str, String str2) throws JSONException {
        String str3;
        JSONObject jSONObject = new JSONObject();
        try {
            Pair<String, Long> pair = this.LIZIZ;
            if (pair != null && TextUtils.equals((CharSequence) pair.first, str)) {
                jSONObject.put("pre_current_episode", this.LIZIZ.second);
            }
            GrantByStrategyConfig grantByStrategyConfig = aweme.grantByStrategyConfig;
            if (grantByStrategyConfig != null && (str3 = grantByStrategyConfig.grantStrategyType) != null) {
                jSONObject.put("strategy_type", str3);
            }
            if (!TextUtils.isEmpty(str2)) {
                JsonUtils.LIZ(jSONObject, new JSONObject(str2));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.se.PlayletHelperService", "getLogExtraWithPersonalizedFreeParams", "java/lang/Exception", ProfileManager.VERSION);
            Log.e("PlayletHelperService", O.C("getLogExtraWithPersonalizedFreeParams, ", e.getMessage()));
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final String LJI(Fragment fragment, String str, Aweme aweme, FeedParam feedParam) {
        return C1697550uAQ.LIZ(fragment, str, aweme, feedParam, "comment_bar");
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final void LJIIIIZZ(Aweme aweme, String str, String str2, String str3) {
        String str4;
        String mixId;
        if (aweme != null) {
            if (aweme.isSeriesAweme() || aweme.isMixAweme()) {
                if (TextUtils.equals(str2, "pinch")) {
                    str4 = ProfileManager.VERSION;
                } else {
                    str4 = "2";
                }
                String str5 = "";
                if (aweme.isSeriesAweme()) {
                    mixId = aweme.getSeriesId();
                } else if (!aweme.isMixAweme()) {
                    mixId = "";
                } else {
                    mixId = aweme.getMixId();
                }
                if (aweme.isSeriesAweme()) {
                    str5 = "playlet";
                } else if (aweme.isMixAweme()) {
                    str5 = "compilation";
                }
                MobClickHelperV3$TrickEvent mobClickHelperV3$TrickEvent = new MobClickHelperV3$TrickEvent("switch_to_next_video");
                C8398039t c8398039t = InterfaceC1992507kW.LIZ;
                mobClickHelperV3$TrickEvent.LJ("enter_from", str, c8398039t);
                mobClickHelperV3$TrickEvent.LJ("group_id", aweme.getAid(), c8398039t);
                mobClickHelperV3$TrickEvent.LJ("author_id", aweme.getAuthorUid(), c8398039t);
                mobClickHelperV3$TrickEvent.LJ("enter_method", str2, c8398039t);
                mobClickHelperV3$TrickEvent.LJ("clear_mode", str4, c8398039t);
                mobClickHelperV3$TrickEvent.LJ("ce_content_id", mixId, c8398039t);
                mobClickHelperV3$TrickEvent.LJ("ce_content_type", str5, c8398039t);
                mobClickHelperV3$TrickEvent.LJ("ce_contentsale_type", C1694610u5g.LIZIZ.LJIIL(aweme), c8398039t);
                mobClickHelperV3$TrickEvent.LJ("play_video_method", str3, c8398039t);
                mobClickHelperV3$TrickEvent.post();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final void LJJI(Context context, Aweme aweme, String str, String str2) {
        String aid;
        String str3 = str;
        if (context != null && !TextUtils.isEmpty(str2)) {
            try {
                if (TextUtils.isEmpty(str3)) {
                    str3 = UGCMonitor.EVENT_COMMENT;
                }
                C281320Atb c281320AtbLIZ = C281310Ata.LIZ(str2);
                c281320AtbLIZ.LIZIZ("from", str3);
                c281320AtbLIZ.LIZIZ("previous_page", str3);
                c281320AtbLIZ.LIZIZ("playlet_id", aweme.getSeriesId());
                String aid2 = "";
                if (TextUtils.isEmpty(aweme.getAid())) {
                    aid = "";
                } else {
                    aid = aweme.getAid();
                }
                c281320AtbLIZ.LIZIZ("group_id", aid);
                if (!TextUtils.isEmpty(aweme.getAid())) {
                    aid2 = aweme.getAid();
                }
                c281320AtbLIZ.LIZIZ("aid", aid2);
                c281320AtbLIZ.LIZIZ("from_order", String.valueOf(Math.max(aweme.getSeriesCurrentEpisode(), 1L)));
                c281320AtbLIZ.LIZIZ("enter_method", UGCMonitor.EVENT_COMMENT);
                c281320AtbLIZ.LIZIZ("is_feed_playlet", ProfileManager.VERSION);
                c281320AtbLIZ.LIZIZ("track_params", LJJJJ(aweme));
                MobTracker.INSTANCE.getClass();
                Map mapLJII = MobTracker.LJII(aweme, str3, true);
                if (mapLJII != null) {
                    for (Map.Entry entry : mapLJII.entrySet()) {
                        c281320AtbLIZ.LIZIZ((String) entry.getKey(), (String) entry.getValue());
                    }
                }
                c281320AtbLIZ.LIZ("log_extra", LJJJJI(aweme, str3, Uri.parse(str2).getQueryParameter("log_extra")));
                SmartRouter.buildRoute(context, Uri.decode(C1697090u9g.LJIL(aweme, c281320AtbLIZ.LIZLLL().toString(), str3, UGCMonitor.EVENT_COMMENT, null, null))).open();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.se.PlayletHelperService", "handleSaiYanLinkClick", "java/lang/Exception", ProfileManager.VERSION);
                SmartRouter.buildRoute(context, Uri.decode(str2)).open();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService
    public final void LJIL(Boolean bool, Long l, String str, String str2, String str3) {
        SeriesDataPrefetchManager.LIZ(str, l.longValue(), str2, bool.booleanValue(), str3, null);
    }
}
