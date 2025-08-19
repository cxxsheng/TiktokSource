package com.ss.android.ugc.aweme.ml.video.channel.repository.cache;

import X.C0LTQ;
import X.C21331418Td;
import X.C2202831B3e;
import X.C2203141B4j;
import X.C2203171B4m;
import X.C803602yF;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.local_test.services.IMLChannelDebugService;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelCacheCategoryOpt;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.CacheSetting;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.PageLayoutSetting;
import com.ss.android.ugc.aweme.ml.video.channel.network.api.MLVideoChannelApi;
import com.ss.android.ugc.aweme.ml.video.channel.network.response.MLViewChannelResponse;
import com.ss.android.ugc.aweme.ml.video.channel.repository.params.OutFlowParams;
import com.ss.android.ugc.aweme.ml.video.channel.repository.params.PullType;
import com.ss.android.ugc.aweme.ml.video.channel.repository.strategy.PageLayoutStrategy;
import com.ss.android.ugc.aweme.ml.video.channel.service.monitor.PageMonitor;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.DouyinSelectRelatedFeedExtra;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;

/* loaded from: classes42.dex */
public final class MLVideoChannelCacheManager {
    public static volatile boolean LIZIZ;
    public static boolean LIZJ;
    public static DouyinSelectRelatedFeedExtra LJ;
    public static PullType LJFF;
    public static Deferred<MLViewChannelResponse> LJI;
    public static C0LTQ LJIIIIZZ;
    public static C0LTQ LJIIIZ;
    public static boolean LJIILIIL;
    public static final MLVideoChannelCacheManager LIZ = new MLVideoChannelCacheManager();
    public static String LIZLLL = "";
    public static int LJII = -1;
    public static final ArrayList<String> LJIIJ = new ArrayList<>();
    public static long LJIIJJI = MLChannelCacheCategoryOpt.LIZ().LJIJJ();
    public static final Lazy LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(486));

    public static Keva LIZIZ() {
        Keva repo = Keva.getRepo("ml_video_channel_request_cache");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        return repo;
    }

    public static PageLayoutStrategy LIZLLL() {
        return (PageLayoutStrategy) LJIIL.getValue();
    }

    public static boolean LJ() {
        long j = LIZIZ().getLong("last_response_time", -1L);
        long jLongValue = 0;
        if (j > 0) {
            Long lLIZJ = CacheSetting.LIZ().LIZJ();
            if (lLIZJ != null) {
                jLongValue = lLIZJ.longValue();
            }
            if (jLongValue < System.currentTimeMillis() - j) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void LJFF() {
        if (!CacheSetting.LIZ().LIZIZ() || !MLChannelCacheCategoryOpt.LIZ().LJFF() || LIZIZ) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new MLVideoChannelCacheManager$requestUpdateCacheTask$1(null), 3, null);
    }

    public static void LJIIIIZZ() {
        String imprId;
        try {
            String strTryGetDeviceId = DeviceidManager.INSTANCE.tryGetDeviceId();
            int i = 0;
            if (strTryGetDeviceId != null && strTryGetDeviceId.length() != 0) {
                OutFlowParams outFlowParams = new OutFlowParams(i);
                outFlowParams.LIZIZ = 100;
                outFlowParams.LJ(PullType.FIRST_PAGE_PRELOAD);
                C2202831B3e c2202831B3eLIZIZ = outFlowParams.LIZIZ();
                C803602yF.LIZ();
                long jCurrentTimeMillis = System.currentTimeMillis();
                MLVideoChannelApi.LIZ.getClass();
                SsResponse<MLViewChannelResponse> ssResponseExecute = MLVideoChannelApi.Companion.LIZJ.getMediumFeed(c2202831B3eLIZIZ.LIZ, c2202831B3eLIZIZ.LIZIZ).execute();
                long jLJIJJ = (MLChannelCacheCategoryOpt.LIZ().LJIJJ() - LJIIJJI) + 1;
                Intrinsics.checkNotNull(ssResponseExecute);
                C2203141B4j.LIZ(ssResponseExecute, jCurrentTimeMillis, outFlowParams, jLJIJJ, C21331418Td.LJ());
                MLViewChannelResponse mLViewChannelResponseBody = ssResponseExecute.body();
                List<Aweme> feedList = mLViewChannelResponseBody.getFeedList();
                if (feedList == null) {
                    feedList = CollectionsKt__CollectionsKt.emptyList();
                }
                LogPbBean logPb = mLViewChannelResponseBody.getLogPb();
                if (logPb == null || (imprId = logPb.getImprId()) == null) {
                    imprId = "";
                }
                MLVideoChannelCacheManager mLVideoChannelCacheManager = LIZ;
                mLVideoChannelCacheManager.getClass();
                List<C2Model> listLJ = LIZLLL().LJ(LIZLLL().LIZIZ(feedList));
                mLVideoChannelCacheManager.getClass();
                LJI(imprId, false, false, listLJ);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.cha1.rep.ca.mlv", "ucanet", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LIZ(List list) {
        if (!CacheSetting.LIZ().LIZIZ() || !MLChannelCacheCategoryOpt.LIZ().LJFF() || MLChannelCacheCategoryOpt.LIZ().LJIL() == 4) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new MLVideoChannelCacheManager$checkRepeatAids$1(list, null), 3, null);
    }

    /* JADX WARN: Type inference failed for: r0v44, types: [T, kotlin.Unit] */
    public static C0LTQ LIZJ(CacheReadFromType cacheReadFromType) {
        boolean z;
        boolean z2;
        int iCurrentTimeMillis;
        int i;
        Intrinsics.checkNotNullParameter(cacheReadFromType, "cacheReadFromType");
        IMLChannelDebugService mLChannelDebugService = LocalTest.get().getMLChannelDebugService();
        if (mLChannelDebugService != null && mLChannelDebugService.isMissCache()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        if (!CacheSetting.LIZ().LIZIZ()) {
            PageMonitor.LJJIIZI = 100;
            return null;
        }
        if (C2203171B4m.LIZ) {
            C2203171B4m.LIZ = false;
            PageMonitor.LJJIIZI = 502;
            return null;
        }
        if (MLChannelCacheCategoryOpt.LIZ().LJFF() && MLChannelCacheCategoryOpt.LIZ().LIZ() && LIZIZ().getBoolean("last_response_has_used", false)) {
            C21331418Td.LIZIZ("cache has uesd last launch");
            PageMonitor.LJJIIZI = 503;
            return null;
        }
        Long lLIZJ = CacheSetting.LIZ().LIZJ();
        if (lLIZJ != null) {
            long jLongValue = lLIZJ.longValue();
            Lazy lazy = PageMonitor.LIZ;
            PageMonitor.LJJIJIIJIL = (int) (jLongValue / 1000);
        }
        Lazy lazy2 = PageMonitor.LIZ;
        PageMonitor.LJJIJIL = LIZIZ().getInt("last_response_size", -1);
        PageMonitor.LJJIJLIJ = LIZIZ().getLong("last_response_write_time", -1L);
        if (CacheSetting.LIZ().LJ() == 2) {
            PageMonitor.LJJIIZI = 400;
            return null;
        }
        if (LIZIZ().getInt("last_layout_style", -1) != PageLayoutSetting.LIZLLL().LIZ()) {
            return null;
        }
        if (LJIIIIZZ != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("读缓存类型, cacheReadFromType: ");
        sb.append(cacheReadFromType);
        sb.append(", hasPreload: ");
        sb.append(z2);
        C21331418Td.LIZIZ(StringBuilderCache.release(sb));
        if (z2) {
            return LJIIIIZZ;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = LIZIZ().getLong("last_response_time", -1L);
        if (j != -1) {
            iCurrentTimeMillis = (int) ((System.currentTimeMillis() - j) / 1000);
        } else {
            iCurrentTimeMillis = -1;
        }
        PageMonitor.LJJIJIIJI = iCurrentTimeMillis;
        long j2 = LIZIZ().getLong("last_response_time", -1L);
        if (j2 != -1) {
            i = (int) (j2 / 1000);
        } else {
            i = -1;
        }
        PageMonitor.LJJLJLI = i;
        if (LJ()) {
            PageMonitor.LJJIIZI = 300;
            C21331418Td.LIZIZ("load cache,cache is expiration");
            return null;
        }
        String string = LIZIZ().getString("last_response", "");
        if (string != null && string.length() != 0) {
            try {
                int i2 = LIZIZ().getInt("last_from_save_cache_event", -1);
                PageMonitor.LJJIJ = i2;
                if (i2 != -1) {
                    LIZIZ().storeInt("last_from_save_cache_event", -1);
                }
                PageMonitor.LJJIIZI = 0;
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = Unit.INSTANCE;
                }
                callScope.getCallResult();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("loadCache 不包括gson解析: ");
                sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                C21331418Td.LIZIZ(StringBuilderCache.release(sb2));
                Object objFromJson = GsonUtil.getGson().fromJson(string, C0LTQ.class);
                C0LTQ c0ltq = (C0LTQ) objFromJson;
                PageMonitor.LJJIJL = System.currentTimeMillis() - jCurrentTimeMillis;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("loadCache Coast ");
                sb3.append(PageMonitor.LJJIJL);
                C21331418Td.LIZIZ(StringBuilderCache.release(sb3));
                C21331418Td.LIZ("读取缓存:", c0ltq.LIZ());
                LJIIIIZZ = c0ltq;
                return (C0LTQ) objFromJson;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.cha1.rep.ca.mlv", "glasres1", "java/lang/Throwable", ProfileManager.VERSION);
                PageMonitor.LJJIIZI = 204;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("loadCache,cache is error ");
                sb4.append(th);
                C21331418Td.LIZIZ(StringBuilderCache.release(sb4));
                return null;
            }
        }
        PageMonitor.LJJIIZI = CameraPositionSearchWaitTime.DEFAULT;
        int i3 = LIZIZ().getInt("last_response_error_code_key", -1);
        if (i3 != -1) {
            PageMonitor.LJJIIZI = i3;
            LIZIZ().storeInt("last_response_error_code_key", -1);
        }
        C21331418Td.LIZIZ("load cache,cache is empty");
        return null;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(22:8|(4:10|(4:13|(3:106|15|109)(1:108)|107|11)|105|16)|17|(1:19)(18:24|(1:26)|29|(3:31|(2:34|32)|110)|35|(1:39)|40|(5:44|(1:46)|47|(1:49)|111)|50|99|51|(4:54|(3:113|56|116)(1:115)|114|52)|112|57|(4:60|(1:120)(5:118|62|(4:64|103|65|68)|69|121)|119|58)|117|72|(2:74|75)(16:76|101|77|78|(1:80)|81|(1:83)|84|(1:86)(1:87)|88|(1:90)|91|94|(1:96)|97|98))|20|(1:(1:23)(2:27|28))|29|(0)|35|(2:37|39)|40|(6:42|44|(0)|47|(0)|111)|50|99|51|(1:52)|112|57|(1:58)|117|72|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01b0, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x01b1, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, "c.s.a.u.aw.ml.vi.cha1.rep.ca.mlv", "gcov3", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        X.C21331418Td.LIZIZ("old arch, GetCoverList, error, " + r6);
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0127 A[LOOP:2: B:48:0x0125->B:49:0x0127, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0160 A[Catch: all -> 0x01b0, TryCatch #0 {all -> 0x01b0, blocks: (B:51:0x0151, B:52:0x015a, B:54:0x0160, B:56:0x0168, B:57:0x016c, B:58:0x0170, B:60:0x0176, B:62:0x017e, B:64:0x0184, B:68:0x01aa, B:67:0x01a0, B:69:0x01ad, B:65:0x0188), top: B:99:0x0151, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0176 A[Catch: all -> 0x01b0, TryCatch #0 {all -> 0x01b0, blocks: (B:51:0x0151, B:52:0x015a, B:54:0x0160, B:56:0x0168, B:57:0x016c, B:58:0x0170, B:60:0x0176, B:62:0x017e, B:64:0x0184, B:68:0x01aa, B:67:0x01a0, B:69:0x01ad, B:65:0x0188), top: B:99:0x0151, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0203  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJI(java.lang.String r22, boolean r23, boolean r24, java.util.List r25) {
        /*
            Method dump skipped, instructions count: 846
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.channel.repository.cache.MLVideoChannelCacheManager.LJI(java.lang.String, boolean, boolean, java.util.List):void");
    }
}
