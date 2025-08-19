package com.ss.android.ugc.aweme.feed.bottombar.provider;

import O.O;
import X.C1080210e6i;
import X.C1298800jnH;
import X.C1697090u9g;
import X.C193I;
import X.C960290azI;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.router.RouterServiceKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ad.log.AdAppendLogUtils;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.entertainment.ab.MobExp;
import com.ss.android.ugc.aweme.entertainment.mob.spi.IEntertainApiMobService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.BottomBarContent;
import com.ss.android.ugc.aweme.feed.model.BottomBarInfo;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIAction;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.playlet.experiment.RelatedBarIntoPlayletInnerOptExperiment;
import com.ss.android.ugc.aweme.playlet.mob.MobTracker;
import com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import com.ss.android.ugc.aweme.playlet.setting.RelatedBarIntoPlayletInnerOptSetting;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes28.dex */
public final class FeedMixOrPlayletBarProvider implements IBottomBarProvider {
    public static volatile FeedMixOrPlayletBarProvider c;
    public final TransmitHandler a;
    public long b;

    public static FeedMixOrPlayletBarProvider LJIIZILJ() {
        if (c == null) {
            synchronized (FeedMixOrPlayletBarProvider.class) {
                if (c == null) {
                    c = new FeedMixOrPlayletBarProvider();
                }
            }
        }
        return c;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean LJIIIIZZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final List<String> LJIILJJIL() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean LJIJI() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final String LJIJJLI() {
        return "common_mix_bar";
    }

    public FeedMixOrPlayletBarProvider() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FeedMixOrPlayletBarProvider_<init>_mHandler");
        this.a = transmitHandler;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean LIZIZ(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final BottomBarContent LJI(BottomBarInfo bottomBarInfo) {
        return C1080210e6i.LJ(bottomBarInfo);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean LJIILIIL(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final HashMap<String, String> LIZJ(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return LJIJJ(videoItemParams);
    }

    public final HashMap<String, String> LJIIIZ(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return LJIJJ(videoItemParams);
    }

    public final HashMap<String, String> LJJIII(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return LJIJJ(videoItemParams);
    }

    public final void LJJII(String str) {
        if (this.b != 0) {
            HashMap map = new HashMap();
            map.put("bar_name", "common_mix_bar");
            map.put("bar_type", "playlet");
            if (str == null) {
                str = "";
            }
            map.put("series_id", str);
            map.put("duration", String.valueOf(System.currentTimeMillis() - this.b));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("bar_show_to_click_stay_time", map, "com.ss.android.ugc.aweme.feed.bottombar.provider.FeedMixOrPlayletBarProvider", "com.ss.android.ugc.aweme.feed.bottombar.provider.FeedMixOrPlayletBarProvider", "mobBarShowToClickDuration", "(Ljava/lang/String;)V", "0");
            this.b = 0L;
        }
    }

    public static HashMap LJIJJ(VideoItemParams videoItemParams) {
        Aweme aweme;
        Object obj;
        AwemeRawAd awemeRawAdLIZIZ;
        Object obj2;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            HashMap map = new HashMap();
            boolean zIsAd = aweme.isAd();
            String str = ProfileManager.VERSION;
            if (!zIsAd) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            map.put("is_ad", obj);
            if (zIsAd && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
                if (awemeRawAdLIZIZ.isHardAd()) {
                    obj2 = "0";
                } else {
                    obj2 = ProfileManager.VERSION;
                }
                map.put("is_soft_ad", obj2);
                if (!awemeRawAdLIZIZ.isDoubleStock()) {
                    str = "0";
                }
                map.put("is_double_stock", str);
            }
            Map<String, String> mapLIZ = AdAppendLogUtils.LJIIIIZZ().LIZ(aweme);
            if (mapLIZ != null) {
                map.putAll(mapLIZ);
            }
            if (MobExp.LIZ()) {
                MobTracker mobTracker = MobTracker.INSTANCE;
                String eventType = videoItemParams.getEventType();
                Aweme aweme2 = videoItemParams.getAweme();
                mobTracker.getClass();
                Map mapLJII = MobTracker.LJII(aweme2, eventType, true);
                if (mapLJII != null) {
                    for (Map.Entry entry : mapLJII.entrySet()) {
                        Object value = entry.getValue();
                        if (value != null) {
                            map.put(entry.getKey(), value);
                        }
                    }
                }
            }
            return map;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final String LJIILL(VideoItemParams videoItemParams, String str) {
        C1080210e6i.LJI(str, videoItemParams);
        return str;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean LJIIJ(BottomBarInfo bottomBarInfo, VideoItemParams videoItemParams) {
        C1080210e6i.LIZ(videoItemParams, bottomBarInfo);
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final BottomBarContent LJIIL(View view, BottomBarInfo bottomBarInfo) {
        return C1080210e6i.LIZLLL(view, bottomBarInfo);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LJIJ(View view, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final int LJIL(int i, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return i;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LJJIFFI(View view, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final HashMap LIZ(BottomBarInfo bottomBarInfo, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return LJJIII(videoItemParams);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final HashMap LJIILLIIL(BottomBarInfo bottomBarInfo, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return LJIIIZ(videoItemParams);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LJFF(VideoItemParams videoItemParams, View view, BottomBarInfo bottomBarInfo) {
        C1080210e6i.LJIIJ(videoItemParams, view, bottomBarInfo);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LJJ(VideoItemParams videoItemParams, View view, BottomBarInfo bottomBarInfo) {
        C1080210e6i.LJIIL(videoItemParams, view);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LJJI(ArrayList<QUIModule> arrayList, QModel qModel, QUIAction qUIAction) {
        C1080210e6i.LJFF(arrayList, qUIAction);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LIZLLL(VideoItemParams videoItemParams, View bar, BottomBarInfo bottomBarInfo) {
        IEntertainApiMobService iEntertainApiMobService;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(bar, "bar");
        C1080210e6i.LJIIJJI(videoItemParams, bar);
        QmiHandler.removeCallbacksAndMessages2(this.a, null);
        String eventType = videoItemParams.getEventType();
        if (eventType == null) {
            eventType = "";
        }
        ServiceManager serviceManager = ServiceManager.get();
        if (serviceManager != null && (iEntertainApiMobService = (IEntertainApiMobService) serviceManager.getService(IEntertainApiMobService.class)) != null) {
            iEntertainApiMobService.LJIIJ(eventType, "play_video_type");
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final HashMap<String, String> LJII(VideoItemParams videoItemParams, Aweme aweme, int i) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        HashMap<String, String> map = new HashMap<>();
        map.put("from", videoItemParams.getEventType());
        map.put("previous_page", videoItemParams.getEventType());
        return map;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void onBarShow(VideoItemParams videoItemParams, View bar, BottomBarInfo barInfo) {
        AwemeRawAd awemeRawAdLIZIZ;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(bar, "bar");
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
        C1080210e6i.LJIIIZ(videoItemParams, bar, barInfo);
        Aweme aweme = videoItemParams.getAweme();
        if ((aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.isPlaylet()) || C193I.LJIIIIZZ(videoItemParams.getAweme())) {
            FeedRawAdLogServiceImpl.LJLLI().LJJLI(bar.getContext(), videoItemParams.getAweme(), "othershow", "bar", null);
        }
        this.b = System.currentTimeMillis();
    }

    public static String LJ(Uri uri, String str, String str2) {
        Object objCreateFailure;
        try {
            Uri.Builder builderBuildUpon = uri.buildUpon();
            if (((Boolean) RelatedBarIntoPlayletInnerOptExperiment.LIZIZ.getValue()).booleanValue()) {
                String strLJII = PlayletServiceProvider.INSTANCE.getPlayletHelper().LJII(str);
                if (StringExtKt.isNotNullOrEmpty(strLJII)) {
                    String queryParameter = uri.getQueryParameter("group_id");
                    if (queryParameter == null) {
                        queryParameter = "";
                    }
                    String queryParameter2 = uri.getQueryParameter("aid");
                    if (queryParameter2 != null) {
                        queryParameter = queryParameter2;
                    }
                    if (StringExtKt.isNotNullOrEmpty(queryParameter) && !TextUtils.equals(queryParameter, strLJII)) {
                        ALog.i("FeedMixOrPlayletBarProvider", O.C("replace, originAwemeId: ", queryParameter, ", newAwemeId: ", strLJII));
                    }
                    builderBuildUpon.appendQueryParameter("aid", strLJII);
                }
            }
            if (str2 != null) {
                builderBuildUpon.appendQueryParameter("advertise_param", str2);
            }
            objCreateFailure = builderBuildUpon.build().toString();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.bo.pro4.fee75", "bunesc", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (String) objCreateFailure;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean onBarClick(VideoItemParams videoItemParams, View bar, BottomBarInfo barInfo) {
        String str;
        IEntertainApiMobService iEntertainApiMobService;
        AwemeRawAd awemeRawAdLIZIZ;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(bar, "bar");
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
        Aweme aweme = videoItemParams.getAweme();
        if ((aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.isPlaylet()) || C193I.LJIIIIZZ(videoItemParams.getAweme())) {
            FeedRawAdLogServiceImpl.LJLLI().LJJLI(bar.getContext(), videoItemParams.getAweme(), "click", "bar", null);
        }
        if (!TextUtils.isEmpty(barInfo.schema)) {
            try {
                Uri uri = Uri.parse(barInfo.schema);
                String host = uri.getHost();
                String path = uri.getPath();
                String queryParameter = uri.getQueryParameter("playlet_id");
                Intrinsics.checkNotNull(uri);
                String queryParameterSafely = RouterServiceKt.getQueryParameterSafely(uri, "advertise_param");
                if (TextUtils.equals(host, "playlet") && !TextUtils.equals(path, "/detail") && !TextUtils.isEmpty(queryParameter)) {
                    C1298800jnH.LIZ(queryParameter, "series_play_page").LJIIJJI("relate_bar", videoItemParams.getEventType());
                    String strLJ = LJ(uri, queryParameter, queryParameterSafely);
                    String str2 = "";
                    if (strLJ != null) {
                        String eventType = videoItemParams.getEventType();
                        if (eventType == null) {
                            eventType = "";
                        }
                        String strLJIL = C1697090u9g.LJIL(null, strLJ, eventType, "relate_debar", null, null);
                        if (strLJIL != null) {
                            barInfo.schema = strLJIL;
                        }
                    }
                    String eventType2 = videoItemParams.getEventType();
                    if (eventType2 != null) {
                        str2 = eventType2;
                    }
                    HashMap<String, String> map = barInfo.tracerInfo;
                    if (map == null) {
                        str = null;
                    } else {
                        str = map.get("play_video_type");
                    }
                    ServiceManager serviceManager = ServiceManager.get();
                    if (serviceManager != null && (iEntertainApiMobService = (IEntertainApiMobService) serviceManager.getService(IEntertainApiMobService.class)) != null) {
                        iEntertainApiMobService.LJIJJ(str2, "play_video_type", str);
                    }
                    try {
                        LJJII(queryParameter);
                        return false;
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.bo.pro4.fee75", "obarcl", "java/lang/Exception", ProfileManager.VERSION);
                        return false;
                    }
                }
            } catch (Exception e2) {
                e = e2;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v23, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v9, types: [T, java.lang.String] */
    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LJIIJJI(VideoItemParams videoItemParams, View bar, BottomBarInfo barInfo) {
        final String strRelease;
        Object objCreateFailure;
        boolean z;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(bar, "bar");
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
        C1080210e6i.LJII(videoItemParams, bar, barInfo);
        FeedParam feedParamLJJ = videoItemParams.LJJ();
        String previousPage = null;
        if (feedParamLJJ != null) {
            strRelease = feedParamLJJ.getEventType();
        } else {
            strRelease = null;
        }
        FeedParam feedParamLJJ2 = videoItemParams.LJJ();
        if (feedParamLJJ2 != null) {
            previousPage = feedParamLJJ2.getPreviousPage();
        }
        String str = barInfo.schema;
        if (str != null && str.length() != 0 && ((Boolean) RelatedBarIntoPlayletInnerOptExperiment.LIZIZ.getValue()).booleanValue()) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            final Ref.LongRef longRef = new Ref.LongRef();
            long j = 1;
            longRef.element = 1L;
            final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            try {
                Uri uri = Uri.parse(barInfo.schema);
                String host = uri.getHost();
                String path = uri.getPath();
                objectRef.element = uri.getQueryParameter("playlet_id");
                String queryParameter = uri.getQueryParameter("from_order");
                if (queryParameter != null) {
                    j = Long.parseLong(queryParameter);
                }
                longRef.element = j;
                Intrinsics.checkNotNull(uri);
                objectRef2.element = RouterServiceKt.getQueryParameterSafely(uri, "advertise_param");
                if (TextUtils.equals(host, "playlet") && !TextUtils.equals(path, "/detail") && StringExtKt.isNotNullOrEmpty((String) objectRef.element)) {
                    z = true;
                } else {
                    z = false;
                }
                objCreateFailure = Boolean.valueOf(z);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.bo.pro4.fee75", "pre3ser2d", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Boolean bool = Boolean.FALSE;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = bool;
            }
            if (((Boolean) objCreateFailure).booleanValue()) {
                if (previousPage != null && previousPage.length() > 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strRelease);
                    sb.append('_');
                    sb.append(previousPage);
                    strRelease = StringBuilderCache.release(sb);
                }
                this.a.postDelayed(new Runnable() { // from class: X.0Eco
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        IPlayletHelperService playletHelper = PlayletServiceProvider.INSTANCE.getPlayletHelper();
                        String str2 = objectRef.element;
                        playletHelper.LJIL(Boolean.TRUE, Long.valueOf(longRef.element), str2, strRelease, objectRef2.element);
                    }
                }, ((C960290azI) RelatedBarIntoPlayletInnerOptSetting.LIZIZ.getValue()).LIZIZ() * 1000);
            }
        }
    }
}
