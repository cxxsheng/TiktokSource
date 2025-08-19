package com.ss.android.ugc.aweme.ml.video.channel.newarch.repository;

import X.C0LTQ;
import X.C1893840zH1;
import X.C18QS;
import X.C1B4Q;
import X.C21331418Td;
import X.C2203171B4m;
import X.C969220bDh;
import X.InterfaceC1665140tK9;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.local_test.services.IMLChannelDebugService;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelCacheCategoryOpt;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelFeedDataOpt;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.CacheSetting;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.ColdCacheUseSettings;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.PageLayoutSetting;
import com.ss.android.ugc.aweme.ml.video.channel.service.monitor.PageMonitor;
import com.ss.android.ugc.aweme.ml.video.channel.utils.CardUIUtilsKt;
import com.ss.android.ugc.aweme.ml.video.channel.utils.CoverUtil;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedJingxuanCacheManager;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Deferred;

/* loaded from: classes42.dex */
public class BaseCacheRepository {
    public String LIZ;
    public String LIZIZ;
    public volatile boolean LIZJ;
    public Deferred<C0LTQ> LJ;
    public C0LTQ LJIIIIZZ;
    public C0LTQ LJIIIZ;
    public boolean LJIIJJI;
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(372));
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(477));
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 638));
    public String LJII = "";
    public final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 639));

    public static Keva LJ() {
        Keva repo = Keva.getRepo("ml_video_channel_request_cache");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        return repo;
    }

    public static int LIZJ() {
        long j = LJ().getLong("last_response_time", -1L);
        if (j != -1) {
            return (int) ((System.currentTimeMillis() - j) / 1000);
        }
        return -1;
    }

    public static int LJFF() {
        long j = LJ().getLong("last_response_time", -1L);
        if (j != -1) {
            return (int) (j / 1000);
        }
        return -1;
    }

    public static boolean LIZ() {
        if (!MLChannelCacheCategoryOpt.LIZ().LJFF() || !MLChannelCacheCategoryOpt.LIZ().LIZ() || !LJ().getBoolean("last_response_has_used", false)) {
            return false;
        }
        return true;
    }

    public static boolean LJIIIIZZ() {
        long j = LJ().getLong("last_response_time", -1L);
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

    public final boolean LJIIIZ() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!CacheSetting.LIZ().LIZIZ()) {
            PageMonitor.LJJIIZI = 100;
            return false;
        }
        if (C2203171B4m.LIZ) {
            C2203171B4m.LIZ = false;
            PageMonitor.LJJIIZI = 502;
            return false;
        }
        if (!MLChannelCacheCategoryOpt.LIZ().LJIIIIZZ()) {
            if (LIZ()) {
                C21331418Td.LIZIZ("cache has uesd last launch");
                PageMonitor.LJJIIZI = 503;
                return false;
            }
            if (LJIIIIZZ()) {
                PageMonitor.LJJIIZI = 300;
                C21331418Td.LIZIZ("load cache,cache is expiration");
                return false;
            }
        }
        if (CacheSetting.LIZ().LJ() == 2) {
            PageMonitor.LJJIIZI = 400;
            return false;
        }
        if (LJ().getInt("last_layout_style", -1) != PageLayoutSetting.LIZLLL().LIZ() && ((Boolean) ColdCacheUseSettings.LIZ.getValue()).booleanValue()) {
            return false;
        }
        boolean z = LJ().getBoolean("jingxuan_has_cache", false);
        if (MLChannelFeedDataOpt.LIZ().LIZJ() == 3 && z && ((Boolean) ((C2FeedJingxuanCacheManager) this.LIZLLL.getValue()).LIZLLL.getValue()).booleanValue()) {
            return true;
        }
        String string = LJ().getString("last_response", "");
        if (string != null && string.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadCache 耗时耗时: ");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            C21331418Td.LIZIZ(StringBuilderCache.release(sb));
            return z;
        }
        PageMonitor.LJJIIZI = CameraPositionSearchWaitTime.DEFAULT;
        int i = LJ().getInt("last_response_error_code_key", -1);
        if (i != -1) {
            PageMonitor.LJJIIZI = i;
            LJ().storeInt("last_response_error_code_key", -1);
        }
        C21331418Td.LIZIZ("load cache,cache is empty");
        return false;
    }

    public static void LJIIJ(final List coverListData) {
        Intrinsics.checkNotNullParameter(coverListData, "coverListData");
        if (Fresco.hasBeenInitialized()) {
            C21331418Td.LIZIZ("预加载成功, Fresco.hasBeenInitialized()");
            CardUIUtilsKt.LJI(coverListData);
        } else {
            C1893840zH1.LIZ.add(new InterfaceC1665140tK9() { // from class: X.0zTm
                @Override // X.InterfaceC1665140tK9
                public final void hasInited() {
                    CardUIUtilsKt.LJI(coverListData);
                }
            });
        }
    }

    public static void LJIIJJI(final List awemes) {
        Intrinsics.checkNotNullParameter(awemes, "awemes");
        if (MLChannelCacheCategoryOpt.LIZ().LJFF() && MLChannelCacheCategoryOpt.LIZ().LJI()) {
            Lego.INSTANCE.commit(new LegoTask() { // from class: com.ss.android.ugc.aweme.ml.video.channel.newarch.repository.BaseCacheRepository$preloadCover$task$1
                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
                public final /* synthetic */ Worker.Result doWork() {
                    return LegoTask.CC.$default$doWork(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ Condition getCondition() {
                    return LegoTask.CC.$default$getCondition(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ int getPriority() {
                    return LegoTask.CC.$default$getPriority(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ ResourceType getResourceType() {
                    return LegoTask.CC.$default$getResourceType(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ ScheduleType getScheduleType() {
                    return LegoTask.CC.$default$getScheduleType(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask
                public final /* synthetic */ int getState() {
                    return LegoTask.CC.$default$getState(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ Worker getWorker() {
                    LegoComponent.CC.$default$getWorker(this);
                    return this;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                public final String key() {
                    return "MLFirstFeedCache_pic_save_LegoTask";
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask
                public final /* synthetic */ ProcessType process() {
                    return ProcessType.MAIN;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask
                public final /* synthetic */ boolean serialExecute() {
                    return LegoTask.CC.$default$serialExecute(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoComponent
                public final /* synthetic */ int targetProcess() {
                    return LegoComponent.CC.$default$targetProcess(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoComponent
                public final /* synthetic */ com.ss.android.ugc.aweme.lego.TriggerType triggerType() {
                    return com.ss.android.ugc.aweme.lego.TriggerType.TASK_BOOT_FINISH;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask
                public final WorkType type() {
                    int iLJ = MLChannelCacheCategoryOpt.LIZ().LJ();
                    if (iLJ != 2) {
                        if (iLJ != 3) {
                            return WorkType.IDLE;
                        }
                        return WorkType.BACKGROUND;
                    }
                    return WorkType.SPARSE;
                }

                /* JADX WARN: Removed duplicated region for block: B:15:0x0057  */
                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run(android.content.Context r6) {
                    /*
                        r5 = this;
                        java.lang.String r0 = "context"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                        java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "3,图片开始缓存timing: "
                        r2.append(r0)
                        long r0 = X.C21331418Td.LJ()
                        r2.append(r0)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
                        X.C21331418Td.LIZIZ(r0)
                        X.1B4l r0 = com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelCacheCategoryOpt.LIZ()
                        int r4 = r0.LIZIZ()
                        java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r0 = r1
                        java.util.Iterator r3 = r0.iterator()
                    L2a:
                        boolean r0 = r3.hasNext()
                        if (r0 == 0) goto L59
                        java.lang.Object r2 = r3.next()
                        com.ss.android.ugc.aweme.feed.model.Aweme r2 = (com.ss.android.ugc.aweme.feed.model.Aweme) r2
                        java.lang.String r1 = X.C1702050uHg.LIZIZ(r2)
                        java.lang.String r0 = "1"
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                        if (r0 == 0) goto L50
                        com.ss.ugc.aweme.ChanFeedVideoStruct r0 = r2.chanFeedVideo
                        if (r0 == 0) goto L57
                        com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.bigCardUrl
                    L48:
                        if (r4 <= 0) goto L2a
                        com.ss.android.ugc.aweme.ml.video.channel.utils.CardUIUtilsKt.LIZJ(r0, r2)
                        int r4 = r4 + (-1)
                        goto L2a
                    L50:
                        com.ss.ugc.aweme.ChanFeedVideoStruct r0 = r2.chanFeedVideo
                        if (r0 == 0) goto L57
                        com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.smallCardUrl
                        goto L48
                    L57:
                        r0 = 0
                        goto L48
                    L59:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.channel.newarch.repository.BaseCacheRepository$preloadCover$task$1.run(android.content.Context):void");
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LIZLLL(java.util.List r8) {
        /*
            java.lang.String r0 = "awemes"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            X.1B4l r0 = com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelCacheCategoryOpt.LIZ()
            int r7 = r0.LIZIZ()
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r6 = r8.iterator()
        L16:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L6c
            java.lang.Object r1 = r6.next()
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = (com.ss.android.ugc.aweme.feed.model.Aweme) r1
            java.lang.String r0 = X.C1702050uHg.LIZIZ(r1)
            java.lang.String r5 = "1"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
            if (r0 == 0) goto L63
            com.ss.ugc.aweme.ChanFeedVideoStruct r0 = r1.chanFeedVideo
            if (r0 == 0) goto L6a
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.bigCardUrl
        L34:
            if (r7 <= 0) goto L4b
            X.08hE r0 = X.C2227308hI.LIZ(r0)     // Catch: java.lang.Throwable -> L51
            java.util.List<java.lang.String> r1 = r0.LIZIZ     // Catch: java.lang.Throwable -> L51
            r0 = 0
            java.lang.Object r1 = r1.get(r0)     // Catch: java.lang.Throwable -> L51
            java.lang.String r0 = "get(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Throwable -> L51
            r4.add(r1)     // Catch: java.lang.Throwable -> L51
            int r7 = r7 + (-1)
        L4b:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L51
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L51
            goto L16
        L51:
            r3 = move-exception
            java.lang.String r2 = "java/lang/Throwable"
            java.lang.String r1 = "c.s.a.u.aw.ml.vi.cha1.new9.rep.BaseCacheRepository"
            java.lang.String r0 = "gcov3"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r1, r0, r2, r5)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r3)
            kotlin.Result.m1866constructorimpl(r0)
            goto L16
        L63:
            com.ss.ugc.aweme.ChanFeedVideoStruct r0 = r1.chanFeedVideo
            if (r0 == 0) goto L6a
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.smallCardUrl
            goto L34
        L6a:
            r0 = 0
            goto L34
        L6c:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.channel.newarch.repository.BaseCacheRepository.LIZLLL(java.util.List):java.util.List");
    }

    public final C0LTQ LJII(CacheReadFromTypeV2 cacheReadFromTypeV2) {
        boolean z;
        Intrinsics.checkNotNullParameter(cacheReadFromTypeV2, "cacheReadFromTypeV2");
        if (!((Boolean) this.LJIIJ.getValue()).booleanValue()) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (PageMonitor.LJJJIL == 0) {
            PageMonitor.LJJJIL = SystemClock.uptimeMillis();
        }
        Long lLIZJ = CacheSetting.LIZ().LIZJ();
        if (lLIZJ != null) {
            PageMonitor.LJJIJIIJIL = (int) (lLIZJ.longValue() / 1000);
        }
        PageMonitor.LJJIJIL = LJ().getInt("last_response_size", -1);
        PageMonitor.LJJIJLIJ = LJ().getLong("last_response_write_time", -1L);
        PageMonitor.LJJIJIIJI = LIZJ();
        PageMonitor.LJJLJLI = LJFF();
        if (this.LJIIIIZZ != null) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("读缓存类型V2, cacheReadFromType: ");
        sb.append(cacheReadFromTypeV2);
        sb.append(", hasPreload: ");
        sb.append(z);
        C21331418Td.LIZIZ(StringBuilderCache.release(sb));
        if (z) {
            return this.LJIIIIZZ;
        }
        String string = LJ().getString("last_response", "");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("loadCache 不包括gson解析1: ");
        sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
        C21331418Td.LIZIZ(StringBuilderCache.release(sb2));
        return LIZIZ(jCurrentTimeMillis, string);
    }

    public C0LTQ LJI(CacheReadFromTypeV2 cacheReadFromTypeV2) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(cacheReadFromTypeV2, "cacheReadFromTypeV2");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (PageMonitor.LJJJIL == 0) {
            PageMonitor.LJJJIL = SystemClock.uptimeMillis();
        }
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
        if (!MLChannelCacheCategoryOpt.LIZ().LJIIIIZZ()) {
            if (LIZ()) {
                C21331418Td.LIZIZ("cache has uesd last launch");
                PageMonitor.LJJIIZI = 503;
                return null;
            }
            if (LJIIIIZZ()) {
                PageMonitor.LJJIIZI = 300;
                C21331418Td.LIZIZ("load cache,cache is expiration");
                return null;
            }
        }
        Long lLIZJ = CacheSetting.LIZ().LIZJ();
        if (lLIZJ != null) {
            PageMonitor.LJJIJIIJIL = (int) (lLIZJ.longValue() / 1000);
        }
        PageMonitor.LJJIJIL = LJ().getInt("last_response_size", -1);
        PageMonitor.LJJIJLIJ = LJ().getLong("last_response_write_time", -1L);
        if (CacheSetting.LIZ().LJ() == 2) {
            PageMonitor.LJJIIZI = 400;
            return null;
        }
        if (LJ().getInt("last_layout_style", -1) != PageLayoutSetting.LIZLLL().LIZ()) {
            return null;
        }
        if (this.LJIIIIZZ != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("读缓存类型V2, cacheReadFromType: ");
        sb.append(cacheReadFromTypeV2);
        sb.append(", hasPreload: ");
        sb.append(z2);
        C21331418Td.LIZIZ(StringBuilderCache.release(sb));
        if (z2) {
            return this.LJIIIIZZ;
        }
        PageMonitor.LJJIJIIJI = LIZJ();
        PageMonitor.LJJLJLI = LJFF();
        String string = LJ().getString("last_response", "");
        if (string != null && string.length() != 0) {
            return LIZIZ(jCurrentTimeMillis, string);
        }
        PageMonitor.LJJIIZI = CameraPositionSearchWaitTime.DEFAULT;
        int i = LJ().getInt("last_response_error_code_key", -1);
        if (i != -1) {
            PageMonitor.LJJIIZI = i;
            LJ().storeInt("last_response_error_code_key", -1);
        }
        C21331418Td.LIZIZ("load cache,cache is empty");
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v43, types: [T, kotlin.Unit] */
    public final C0LTQ LIZIZ(long j, String str) {
        try {
            Lazy lazy = PageMonitor.LIZ;
            int i = LJ().getInt("last_from_save_cache_event", -1);
            PageMonitor.LJJIJ = i;
            if (i != -1) {
                LJ().storeInt("last_from_save_cache_event", -1);
            }
            PageMonitor.LJJIIZI = 0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadCache 不包括gson解析2: ");
            sb.append(System.currentTimeMillis() - j);
            C21331418Td.LIZIZ(StringBuilderCache.release(sb));
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Unit.INSTANCE;
            }
            callScope.getCallResult();
            C21331418Td.LIZIZ("开始解析AwemeList");
            if (MLChannelFeedDataOpt.LIZ().LIZJ() == 3) {
                List<Aweme> listLIZ = ((C2FeedJingxuanCacheManager) this.LIZLLL.getValue()).LIZ();
                PageMonitor.LJJIJL = System.currentTimeMillis() - j;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("loadCache Coast, pbfeed ");
                sb2.append(PageMonitor.LJJIJL);
                C21331418Td.LIZIZ(StringBuilderCache.release(sb2));
                C21331418Td.LIZIZ("1.cache 读取, pbfeed:");
                if (listLIZ != null && !listLIZ.isEmpty()) {
                    this.LJIIIIZZ = new C0LTQ(listLIZ);
                } else {
                    PageMonitor.LJJIIZI = 701;
                    C21331418Td.LIZIZ("load cache pbCache, cache is empty");
                    C0LTQ c0ltq = (C0LTQ) C18QS.LIZ(C18QS.LIZ).fromJson(str, C0LTQ.class);
                    PageMonitor.LJJIJL = System.currentTimeMillis() - j;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("loadCache Coast ");
                    sb3.append(PageMonitor.LJJIJL);
                    C21331418Td.LIZIZ(StringBuilderCache.release(sb3));
                    C21331418Td.LIZIZ("1.cache 读取:");
                    this.LJIIIIZZ = c0ltq;
                }
            } else {
                C0LTQ c0ltq2 = (C0LTQ) C18QS.LIZ(C18QS.LIZ).fromJson(str, C0LTQ.class);
                PageMonitor.LJJIJL = System.currentTimeMillis() - j;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("loadCache Coast ");
                sb4.append(PageMonitor.LJJIJL);
                C21331418Td.LIZIZ(StringBuilderCache.release(sb4));
                C21331418Td.LIZIZ("1.cache 读取:");
                this.LJIIIIZZ = c0ltq2;
            }
            return this.LJIIIIZZ;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.cha1.new9.rep.BaseCacheRepository", "getCacheModel", "java/lang/Throwable", ProfileManager.VERSION);
            PageMonitor.LJJIIZI = 204;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("loadCache,cache is error ");
            sb5.append(th);
            C21331418Td.LIZIZ(StringBuilderCache.release(sb5));
            return null;
        }
    }

    public void LJIIL(List<? extends Aweme> cards, CacheFromType fromType, String requestId) {
        Object objCreateFailure;
        int i;
        String aid;
        Intrinsics.checkNotNullParameter(cards, "cards");
        Intrinsics.checkNotNullParameter(fromType, "fromType");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        if (!CacheSetting.LIZ().LIZIZ()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        List<Aweme> listLJIIIZ = ((C1B4Q) this.LJFF.getValue()).LJIIIZ(cards, fromType);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("saveLastResponse : ----- cards  ");
        sb.append(listLJIIIZ.size());
        C21331418Td.LIZIZ(StringBuilderCache.release(sb));
        if (listLJIIIZ.isEmpty()) {
            PageMonitor.LJJIIZI = 203;
            LJ().storeInt("last_response_error_code_key", PageMonitor.LJJIIZI);
            return;
        }
        if (MLChannelCacheCategoryOpt.LIZ().LJIIIZ() != -1) {
            listLJIIIZ = CollectionsKt___CollectionsKt.take(listLJIIIZ, MLChannelCacheCategoryOpt.LIZ().LJIIIZ());
            if (listLJIIIZ.size() < MLChannelCacheCategoryOpt.LIZ().LJIIIZ()) {
                PageMonitor.LJJIIZI = 210;
                LJ().storeInt("last_response_error_code_key", PageMonitor.LJJIIZI);
                return;
            } else {
                PageMonitor.LJJIIZI = 211;
                LJ().storeInt("last_response_error_code_key", PageMonitor.LJJIIZI);
            }
        } else if (PageLayoutSetting.LIZLLL().LIZIZ() && PageLayoutSetting.LIZLLL().LIZJ() > 0) {
            if (listLJIIIZ.size() < PageLayoutSetting.LIZLLL().LIZJ()) {
                PageMonitor.LJJIIZI = 212;
                LJ().storeInt("last_response_error_code_key", PageMonitor.LJJIIZI);
                return;
            }
        } else if (listLJIIIZ.size() < ((C1B4Q) this.LJFF.getValue()).LJIIJJI()) {
            PageMonitor.LJJIIZI = 201;
            LJ().storeInt("last_response_error_code_key", PageMonitor.LJJIIZI);
            return;
        }
        if (requestId.length() > 0) {
            Iterator<T> it = listLJIIIZ.iterator();
            while (it.hasNext()) {
                ((Aweme) it.next()).setRequestId(requestId);
            }
        }
        LJIIJJI(listLJIIIZ);
        C969220bDh c969220bDh = new C969220bDh(LIZLLL(listLJIIIZ));
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(listLJIIIZ, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, (BaseCacheRepository$saveLastResponse$awemeIds$1) new Function1<Aweme, CharSequence>() { // from class: com.ss.android.ugc.aweme.ml.video.channel.newarch.repository.BaseCacheRepository$saveLastResponse$awemeIds$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ CharSequence invoke(Aweme aweme) {
                Aweme it2 = aweme;
                Intrinsics.checkNotNullParameter(it2, "it");
                String aid2 = it2.getAid();
                if (aid2 == null) {
                    return "";
                }
                return aid2;
            }
        }, 30, null);
        if (Intrinsics.areEqual(this.LJII, strJoinToString$default)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("cache has saved  awemeIds");
            sb2.append(strJoinToString$default);
            C21331418Td.LIZIZ(StringBuilderCache.release(sb2));
            return;
        }
        this.LJII = strJoinToString$default;
        this.LJIIIZ = new C0LTQ(listLJIIIZ);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("cache system:  saved  ");
        sb3.append(listLJIIIZ.size());
        C21331418Td.LIZIZ(StringBuilderCache.release(sb3));
        LJ().storeString("last_response_ids", strJoinToString$default);
        LJ().storeInt("last_response_size", listLJIIIZ.size());
        LJ().storeLong("last_response_time", System.currentTimeMillis());
        try {
            if ((!listLJIIIZ.isEmpty()) && MLChannelCacheCategoryOpt.LIZ().LJIL() == 4) {
                Aweme aweme = listLJIIIZ.get(0);
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                this.LIZIZ = aid;
            }
            Keva kevaLJ = LJ();
            C18QS.LIZ.getClass();
            String json = C18QS.LIZIZ().toJson(c969220bDh);
            String str = "";
            if (json == null) {
                json = "";
            }
            kevaLJ.storeString("last_cover_list", json);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("2,缓存数据存入timing: ");
            sb4.append(C21331418Td.LJ());
            C21331418Td.LIZIZ(StringBuilderCache.release(sb4));
            if (MLChannelFeedDataOpt.LIZ().LIZJ() == 3) {
                boolean zLIZJ = ((C2FeedJingxuanCacheManager) this.LIZLLL.getValue()).LIZJ(listLJIIIZ);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("pbCache success ? : ");
                sb5.append(zLIZJ);
                C21331418Td.LIZIZ(StringBuilderCache.release(sb5));
                if (!zLIZJ) {
                    throw new Exception("pbCache 存储失败 ");
                }
            } else {
                String json2 = C18QS.LIZIZ().toJson(this.LJIIIZ);
                Keva kevaLJ2 = LJ();
                if (json2 != null) {
                    str = json2;
                }
                kevaLJ2.storeString("last_response", str);
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            C21331418Td.LIZIZ("saveCache Coast " + jCurrentTimeMillis2);
            LJ().storeLong("last_response_write_time", jCurrentTimeMillis2);
            LJ().storeBoolean("jingxuan_has_cache", true);
            LJ().storeInt("last_response_error_code_key", 0);
            Keva kevaLJ3 = LJ();
            if (CacheFromType.UNCONSUMED == fromType) {
                i = 1;
            } else {
                i = 2;
            }
            kevaLJ3.storeInt("last_from_save_cache_event", i);
            C21331418Td.LIZ("save 缓存 updated了, 缓存来源 fromType: " + fromType, listLJIIIZ);
            if (MLChannelCacheCategoryOpt.LIZ().LIZ()) {
                LJ().storeBoolean("last_response_has_used", false);
                C21331418Td.LIZIZ("save: cache updated");
            }
            if (MLChannelCacheCategoryOpt.LIZ().LJIIJJI() == 2 && MLChannelCacheCategoryOpt.LIZ().LJIIL() == 1) {
                CoverUtil.LIZ.getClass();
                CoverUtil.LIZ();
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.cha1.new9.rep.BaseCacheRepository", "salasres1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            LJ().storeBoolean("jingxuan_has_cache", false);
            PageMonitor.LJJIIZI = 202;
            LJ().storeInt("last_response_error_code_key", PageMonitor.LJJIIZI);
            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl, "ml_video_channel save response cache error");
        }
        LJ().storeInt("last_layout_style", PageLayoutSetting.LIZLLL().LIZ());
    }
}
