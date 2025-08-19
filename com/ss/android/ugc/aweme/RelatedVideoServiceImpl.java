package com.ss.android.ugc.aweme;

import X.AnonymousClass0923;
import X.AnonymousClass0945;
import X.C09GF;
import X.C1349340l6n;
import X.C1349660l7J;
import X.C1605980rmj;
import X.C1680110tiI;
import X.C1690690tzM;
import X.C1693600u43;
import X.C1695730u7U;
import X.C20055213Sh;
import X.C20073313Zg;
import X.C20186113rs;
import X.C2198008cZ;
import X.C2202008dD;
import X.C2202108dE;
import X.C23613096y;
import X.C2384709Fy;
import X.C2386509Gq;
import X.C2386609Gr;
import X.C454070HkY;
import X.InterfaceC23475091q;
import Y.AConsumerS127S0100000_40;
import Y.AFunctionS472S0100000_40;
import Y.AOSubscribeS763S0100000_12;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.text.style.StyleSpan;
import android.util.LruCache;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.IBuilder;
import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.abtest.LongVideoStoreResolutionExp;
import com.ss.android.ugc.aweme.abtest.RelatedEnterTwoColumnExperiment;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.longvideo.utils.LongVideoNetUtils;
import com.ss.android.ugc.aweme.lvideo.theater.LVTServiceImpl;
import com.ss.android.ugc.aweme.lynx.LynxLongVideoPlayer;
import com.ss.android.ugc.aweme.ml.video.api.LongVideoApi;
import com.ss.android.ugc.aweme.model.AwemeDetail;
import com.ss.android.ugc.aweme.model.router.RelatedVideoPlaySharedInfo;
import com.ss.android.ugc.aweme.modules.relatedList.preload.RVListPreloadManager;
import com.ss.android.ugc.aweme.modules.topBar.more.RelatedDislikeModule;
import com.ss.android.ugc.aweme.modules.topBar.more.RelatedReportModule;
import com.ss.android.ugc.aweme.modules.topBar.more.RelatedShareMoreModule;
import com.ss.android.ugc.aweme.network.RecommendRelatedDataSource;
import com.ss.android.ugc.aweme.pay.PayViewModel;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.utils.LvVideoAwemeLoader;
import com.ss.android.ugc.aweme.video.PlayRequest;
import com.ss.android.ugc.aweme.video.resolution.ResolutionWrapper;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideo;
import com.ss.ugc.aweme.RelatedVideoStruct;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS389S0000000_31;
import kotlin.jvm.internal.ALambdaS16S1201000_9;
import kotlin.jvm.internal.ALambdaS18S2000000_4;
import kotlin.jvm.internal.ALambdaS2S3000000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes36.dex */
public final class RelatedVideoServiceImpl implements IRelatedVideoService {
    public static volatile RelatedVideoServiceImpl LIZ;

    public static RelatedVideoServiceImpl LJJJI() {
        if (LIZ == null) {
            synchronized (RelatedVideoServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new RelatedVideoServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.IRelatedVideoService
    public final void LJJIIZ() {
    }

    @Override // com.ss.android.ugc.aweme.IRelatedVideoService
    public final void LJIJJ() {
        C2384709Fy c2384709Fy = C2384709Fy.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.IRelatedVideoService
    public final void LJJIIJZLJL() {
        LongVideoApi longVideoApi = LongVideoApi.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.IRelatedVideoService
    public final void LJJIJIL() {
    }

    @Override // com.ss.android.ugc.aweme.IRelatedVideoService
    public final List<Behavior> LIZIZ() {
        return CollectionsKt__CollectionsJVMKt.listOf(new Behavior() { // from class: X.0aYL
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new LynxLongVideoPlayer(context);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.IRelatedVideoService
    public final boolean LJJII() {
        return ((Boolean) RelatedEnterTwoColumnExperiment.LIZIZ.getValue()).booleanValue();
    }

    public static IRelatedVideoService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IRelatedVideoService.class, false);
        if (serviceFromMap != null) {
            return (IRelatedVideoService) serviceFromMap;
        }
        return LJJJI();
    }

    @Override // com.ss.android.ugc.aweme.IRelatedVideoService
    public final List<QUIModule> LJ() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new RelatedShareMoreModule());
        arrayList.add(new RelatedDislikeModule());
        arrayList.add(new RelatedReportModule());
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.IRelatedVideoService
    public final void LJIIIIZZ() {
        Keva repo = Keva.getRepo("related_inner_flow_tips_guide");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        repo.storeBoolean("swipe_up_guide", true);
    }

    @Override // com.ss.android.ugc.aweme.IRelatedVideoService
    public final boolean LJIIL() {
        Intrinsics.checkNotNullExpressionValue(Keva.getRepo("related_inner_flow_tips_guide"), "getRepo(...)");
        return !r2.getBoolean("swipe_up_guide", false);
    }

    @Override // com.ss.android.ugc.aweme.IRelatedVideoService
    public final IRetrofit LJIIJ() {
        IBuilder iBuilderCreateBuilder = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ);
        Intrinsics.checkNotNullExpressionValue(iBuilderCreateBuilder, "createBuilder(...)");
        C1349660l7J.LIZ(iBuilderCreateBuilder, C09GF.LIZ);
        C1349660l7J.LIZIZ(iBuilderCreateBuilder, ReportExperiment.REPORT_RANDOM_MAX);
        IRetrofit iRetrofitBuild = iBuilderCreateBuilder.build();
        Intrinsics.checkNotNullExpressionValue(iRetrofitBuild, "build(...)");
        return iRetrofitBuild;
    }

    @Override // com.ss.android.ugc.aweme.IRelatedVideoService
    public final boolean LJIIJJI(String str) {
        return TextUtils.equals(str, "related_video_page");
    }

    @Override // com.ss.android.ugc.aweme.IRelatedVideoService
    public final void LJFF(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        C1680110tiI.LIZ(aweme, null);
    }

    @Override // com.ss.android.ugc.aweme.IRelatedVideoService
    public final RecommendRelatedDataSource LJIILLIIL(int i) {
        return new RecommendRelatedDataSource(Integer.valueOf(i));
    }

    @Override // com.ss.android.ugc.aweme.IRelatedVideoService
    public final void LJJIIJ(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        RVListPreloadManager.LIZIZ.LIZ.clear();
    }

    @Override // com.ss.android.ugc.aweme.IRelatedVideoService
    public final PayViewModel LIZLLL(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (fragment.isAdded()) {
            PayViewModel payViewModel = (PayViewModel) ViewModelProviders.of(fragment).get(C1693600u43.class);
            payViewModel.getClass();
            payViewModel.a = fragment;
            return payViewModel;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.IRelatedVideoService
    public final boolean LJII(RelatedVideoStruct relatedVideoStruct) {
        String str;
        IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
        if (relatedVideoStruct != null) {
            str = relatedVideoStruct.awemeId;
        } else {
            str = null;
        }
        if (iAwemeServiceLJIJI.getAwemeById(str) != null) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.IRelatedVideoService
    public final C2386609Gr LJIILL(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        LruCache<String, C2386609Gr> lruCache = C2386509Gq.LIZ;
        Intrinsics.checkNotNull(str);
        return C2386509Gq.LIZ(str);
    }

    @Override // com.ss.android.ugc.aweme.IRelatedVideoService
    public final Map<String, String> LJJ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (HashMap) AnonymousClass0923.LIZ(activity).c.getValue();
    }

    @Override // com.ss.android.ugc.aweme.IRelatedVideoService
    public final boolean LJJIIZI(Aweme aweme) {
        String aid;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            return RVListPreloadManager.LIZIZ.LIZ(aid);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.IRelatedVideoService
    public final void LJIL(IResolution iResolution) {
        if (iResolution == null) {
            return;
        }
        String string = iResolution.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (!TextUtils.isEmpty(string) && ((Boolean) LongVideoStoreResolutionExp.LIZ.getValue()).booleanValue()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("long_video_last_select_resolution", 1).storeString("last_resolution", string);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0007  */
    @Override // com.ss.android.ugc.aweme.IRelatedVideoService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.player.sdk.model.IResolution getLastSelectResolution(com.ss.android.ugc.aweme.player.sdk.model.IResolution[] r5) {
        /*
            r4 = this;
            r2 = 1
            if (r5 == 0) goto L7
            int r1 = r5.length
            r0 = 0
            if (r1 != 0) goto L8
        L7:
            r0 = 1
        L8:
            r3 = 0
            if (r0 == 0) goto Lc
            return r3
        Lc:
            java.lang.String r0 = "long_video_last_select_resolution"
            com.bytedance.keva.Keva r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(r0, r2)
            java.lang.String r1 = "last_resolution"
            java.lang.String r0 = ""
            java.lang.String r1 = r2.getString(r1, r0)
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 == 0) goto L21
            return r3
        L21:
            com.ss.android.ugc.aweme.player.sdk.model.IResolution r1 = com.ss.android.ugc.aweme.player.sdk.model.IResolution.fromStr(r1)
            boolean r0 = kotlin.collections.ArraysKt.contains(r5, r1)
            if (r0 == 0) goto L2c
            return r1
        L2c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.RelatedVideoServiceImpl.getLastSelectResolution(com.ss.android.ugc.aweme.player.sdk.model.IResolution[]):com.ss.android.ugc.aweme.player.sdk.model.IResolution");
    }

    @Override // com.ss.android.ugc.aweme.IRelatedVideoService
    public final void LJIIIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (aweme.getAid() != null && aweme.getVideo() != null) {
            Video video = aweme.getVideo();
            if (video != null) {
                video.setSourceId(aweme.getAid());
            }
            C20073313Zg c20073313Zg = new C20073313Zg();
            SimVideo simVideoLJIIIZ = C20055213Sh.LJIIIZ(aweme.getVideo());
            PlayRequest playRequest = c20073313Zg.LIZ;
            playRequest.LIZJ = simVideoLJIIIZ;
            playRequest.setLoop(false);
            c20073313Zg.LIZ.setRequireSurface(false);
            c20073313Zg.LIZ.setInitialStartTimeMs(0);
            c20073313Zg.LIZ.LJ = ResolutionWrapper.SuperHigh.getResolution();
            c20073313Zg.LJFF("related_video_page");
            c20073313Zg.LJ("related_video_page");
            C1690690tzM.LIZJ().getClass();
            DPlayerFeedUtilsKt.LJI().prepareNext(c20073313Zg.LIZ());
        }
    }

    @Override // com.ss.android.ugc.aweme.IRelatedVideoService
    public final AwemeDetail LJJJ(String aid) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(aid, "aid");
        AwemeDetail awemeDetail = null;
        if (AwemeService.LJIJI().getAwemeById(aid) != null) {
            return null;
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            boolean z = C454070HkY.LIZ().getDislikeBarData().LIZ;
            LongVideoApi longVideoApi = LongVideoApi.LIZ;
            LongVideoApi.Api apiLIZ = LongVideoApi.LIZ();
            if (SimpleLocationHelper.Companion.isLocationEnabled()) {
                i = 1;
            } else {
                i = 0;
            }
            if (z) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            AwemeDetail awemeDetailBody = apiLIZ.queryAlbumByAid(aid, "related_long_video", 22, 0, "0", i, ProfileManager.VERSION, -1, i2, 0).execute().body();
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("AwemeDetailLoader");
                sb.append(" preloadAlbumByAid method end! cost: ");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                StringBuilderCache.release(sb);
                return awemeDetailBody;
            } catch (Throwable th) {
                th = th;
                awemeDetail = awemeDetailBody;
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lon10.pre1.lon52", "loalbbaid", "java/lang/Throwable", ProfileManager.VERSION);
                return awemeDetail;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // com.ss.android.ugc.aweme.IRelatedVideoService
    public final InterfaceC23475091q LJIILIIL(FragmentActivity fragmentActivity, String str) {
        return C2202108dE.LIZ(fragmentActivity, str);
    }

    @Override // com.ss.android.ugc.aweme.IRelatedVideoService
    public final Object LJJIFFI(AnonymousClass0945 anonymousClass0945, Continuation<? super Aweme> continuation) {
        return LongVideoNetUtils.LIZ.LIZ(anonymousClass0945, 0, continuation);
    }

    @Override // com.ss.android.ugc.aweme.IRelatedVideoService
    public final void LJIJI(Aweme aweme, RelatedVideoPlaySharedInfo info) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(info, "info");
        C1680110tiI.LIZ(aweme, info);
    }

    @Override // com.ss.android.ugc.aweme.IRelatedVideoService
    public final void LJIJJLI(String aid, String str) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        LvVideoAwemeLoader.LIZ(aid, str);
    }

    @Override // com.ss.android.ugc.aweme.IRelatedVideoService
    public final C2386609Gr LJI(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            LruCache<String, C2386609Gr> lruCache = C2386509Gq.LIZ;
            Intrinsics.checkNotNull(str);
            Intrinsics.checkNotNull(str2);
            return C2386509Gq.LIZIZ(str, str2);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.IRelatedVideoService
    public final View LJIILJJIL(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2c7e, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.android.ugc.aweme.IRelatedVideoService
    public final boolean LJIJ(FragmentActivity activity, String eventType) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        C2198008cZ c2198008cZLIZ = C2202008dD.LIZ(activity, eventType);
        if (c2198008cZLIZ != null) {
            return c2198008cZLIZ.b;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.IRelatedVideoService
    public final void LJJIII(Context context, RelatedVideoEnterParams params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        LVTServiceImpl.LJJI().LIZJ(context, params);
    }

    @Override // com.ss.android.ugc.aweme.IRelatedVideoService
    public final void LJJIJLIJ(Aweme aweme, Map extra) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(extra, "extra");
        RVListPreloadManager.LIZ(aweme, aweme, extra, "medium_video", 2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start preloadRelatedVideoList, client ai, feed aid: ");
        sb.append(aweme.getAid());
        sb.append(", scence: ");
        sb.append("medium_video");
        CrashlyticsWrapper.log(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.IRelatedVideoService
    public final void LJJIL(DuxTextView tagView, int i) {
        Intrinsics.checkNotNullParameter(tagView, "tagView");
        C23613096y.LIZ(tagView, Integer.valueOf(i), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), false);
    }

    @Override // com.ss.android.ugc.aweme.IRelatedVideoService
    public final void LJJIJ(Aweme aweme, Map extra) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(extra, "extra");
        RelatedVideoStruct relatedVideoStruct = aweme.relatedVideo;
        if (relatedVideoStruct != null && (str = relatedVideoStruct.awemeId) != null && (str2 = relatedVideoStruct.source) != null && Integer.valueOf(relatedVideoStruct.type).toString() != null) {
            C1349340l6n.LIZIZ(str, str2, "medium_video").observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS16S1201000_9(aweme, (Aweme) extra, (Map<String, ? extends Object>) "medium_video", (String) 1, 1), 10), new AConsumerS127S0100000_40((Function1) AFLambdaS389S0000000_31.get$arr$(46), 10), new Action() { // from class: X.13xy
                @Override // io.reactivex.functions.Action
                public final void run() {
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.IRelatedVideoService
    public final Object LJJI(Aweme aweme, int i, Continuation<? super Aweme> continuation) {
        return LongVideoNetUtils.LIZ.LIZJ(aweme, i, continuation);
    }

    @Override // com.ss.android.ugc.aweme.IRelatedVideoService
    public final long LIZJ(String str, String albumId, String episodeId) {
        Intrinsics.checkNotNullParameter(albumId, "albumId");
        Intrinsics.checkNotNullParameter(episodeId, "episodeId");
        if (!TextUtils.isEmpty(str)) {
            LruCache<String, C2386609Gr> lruCache = C2386509Gq.LIZ;
            Intrinsics.checkNotNull(str);
            C2386609Gr c2386609GrLIZ = C2386509Gq.LIZ(str);
            if (c2386609GrLIZ == null) {
                return 0L;
            }
            return c2386609GrLIZ.LIZIZ;
        }
        C2386609Gr c2386609GrLIZIZ = C2386509Gq.LIZIZ(albumId, episodeId);
        if (c2386609GrLIZIZ == null) {
            return 0L;
        }
        return c2386609GrLIZIZ.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.IRelatedVideoService
    public final void LJJIZ(long j, Aweme aweme, String awemeId) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        LruCache<String, C2386609Gr> lruCache = C2386509Gq.LIZ;
        LruCache<String, C2386609Gr> lruCache2 = C2386509Gq.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("awemeId:");
        sb.append(awemeId);
        lruCache2.put(StringBuilderCache.release(sb), new C2386609Gr(j, aweme, false));
        C2386509Gq.LIZIZ.setValue(new Pair<>(awemeId, awemeId));
    }

    @Override // com.ss.android.ugc.aweme.IRelatedVideoService
    public final void LJIIZILJ(Aweme aweme, String scene, Map extra) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(extra, "extra");
        new Object() { // from class: X.13xw
        }.getClass();
        try {
            if (!SettingsManager.getInstance().getBooleanValue("related_video_preload", true)) {
                return;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ab.pre175", "isena2", "java/lang/Exception", ProfileManager.VERSION);
        }
        RelatedVideoStruct relatedVideoStruct = aweme.relatedVideo;
        if (relatedVideoStruct != null && (str = relatedVideoStruct.awemeId) != null && (str2 = relatedVideoStruct.source) != null && Integer.valueOf(relatedVideoStruct.type).toString() != null) {
            C1349340l6n.LIZIZ(str, str2, scene).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS16S1201000_9(aweme, (Aweme) extra, (Map<String, ? extends Object>) scene, (String) 1, 0), 10), new AConsumerS127S0100000_40((Function1) AFLambdaS389S0000000_31.get$arr$(45), 10), new Action() { // from class: X.13xx
                @Override // io.reactivex.functions.Action
                public final void run() {
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.IRelatedVideoService
    public final CharSequence LJJIJIIJI(String prefix, String suffix, final Function0<Unit> onClick) {
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        final Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        ClickableSpan clickableSpan = new ClickableSpan() { // from class: X.0535
            @Override // android.text.style.ClickableSpan
            public final void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                if (NoDoubleClickUtils.isDoubleClick(widget)) {
                    return;
                }
                onClick.invoke();
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(applicationContext, R.color.__res_0x7f0616b1));
                ds.setUnderlineText(false);
            }
        };
        C1605980rmj c1605980rmj = new C1605980rmj(applicationContext);
        StyleSpan styleSpan = new StyleSpan(1);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) prefix).append((CharSequence) suffix).append((CharSequence) " ");
        spannableStringBuilder.setSpan(styleSpan, 0, prefix.length() + suffix.length(), 33);
        spannableStringBuilder.setSpan(c1605980rmj, prefix.length() + suffix.length(), prefix.length() + suffix.length() + 1, 33);
        spannableStringBuilder.setSpan(clickableSpan, prefix.length(), prefix.length() + suffix.length(), 33);
        return spannableStringBuilder;
    }

    @Override // com.ss.android.ugc.aweme.IRelatedVideoService
    public final void LJJIJIIJIL(String albumId, Aweme aweme, String episodeId, long j) {
        Intrinsics.checkNotNullParameter(albumId, "albumId");
        Intrinsics.checkNotNullParameter(episodeId, "episodeId");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        C2386509Gq.LIZJ(j, aweme, albumId, episodeId, false);
    }

    @Override // com.ss.android.ugc.aweme.IRelatedVideoService
    public final Observable LJJIJL(String awemeId, String albumId, String episodeId, String str) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(albumId, "albumId");
        Intrinsics.checkNotNullParameter(episodeId, "episodeId");
        C2386609Gr c2386609GrLIZIZ = C2386509Gq.LIZIZ(albumId, episodeId);
        if (c2386609GrLIZIZ != null) {
            Observable observableCreate = Observable.create(new AOSubscribeS763S0100000_12(c2386609GrLIZIZ, 15));
            Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
            return observableCreate;
        }
        int intValue = 5;
        try {
            intValue = SettingsManager.getInstance().getIntValue("long_video_preload_aweme_delay", 5);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ab.lon48", "gdel1", "java/lang/Exception", ProfileManager.VERSION);
        }
        long j = intValue;
        if (j > 0) {
            LongVideoApi longVideoApi = LongVideoApi.LIZ;
            Observable observableDoOnError = LongVideoApi.LIZ().queryLVideo(albumId, episodeId, 0, 1, 0, "", "", awemeId, true, "", str, "bottom_bar", "bottom_bar").delay(j, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).map(new AFunctionS472S0100000_40(new ALambdaS18S2000000_4(albumId, episodeId, 0), 4)).doOnNext(new AConsumerS127S0100000_40((Function1) new ALambdaS2S3000000_9(awemeId, albumId, episodeId, 0), 10)).doOnError(new AConsumerS127S0100000_40((Function1) new ALambdaS2S3000000_9(awemeId, albumId, episodeId, 1), 10));
            Intrinsics.checkNotNullExpressionValue(observableDoOnError, "doOnError(...)");
            return observableDoOnError;
        }
        Observable observableEmpty = Observable.empty();
        Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty(...)");
        return observableEmpty;
    }

    @Override // com.ss.android.ugc.aweme.IRelatedVideoService
    public final void logChangeResolutionByRecord(Aweme aweme, IResolution iResolution, IResolution iResolution2, String str, String str2) {
        String authorUid;
        String str3 = str;
        String str4 = str2;
        String strLIZ = C20186113rs.LIZ(iResolution);
        String strLIZ2 = C20186113rs.LIZ(iResolution2);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("status", strLIZ);
        eventMapBuilderNewBuilder.appendParam("to_status", strLIZ2);
        eventMapBuilderNewBuilder.appendParam("change_type", "manual");
        if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
            authorUid = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        if (str3 == null) {
            str3 = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str3);
        if (str4 == null) {
            str4 = "";
        }
        eventMapBuilderNewBuilder.appendParam("previous_page", str4);
        eventMapBuilderNewBuilder.appendParam("group_id", C1695730u7U.LJJI(aweme));
        eventMapBuilderNewBuilder.appendParam("group_source", C1695730u7U.LJJIFFI(aweme));
        eventMapBuilderNewBuilder.appendParam("album_id", C1695730u7U.LJIIZILJ(aweme));
        eventMapBuilderNewBuilder.appendParam("episode_id", C1695730u7U.LJIJJLI(aweme));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("change_clarity", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.RelatedVideoServiceImpl", "com.ss.android.ugc.aweme.RelatedVideoServiceImpl", "logChangeResolutionByRecord", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/player/sdk/model/IResolution;Lcom/ss/android/ugc/aweme/player/sdk/model/IResolution;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
