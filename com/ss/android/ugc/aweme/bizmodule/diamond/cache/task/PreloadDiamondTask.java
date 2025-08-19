package com.ss.android.ugc.aweme.bizmodule.diamond.cache.task;

import X.C1224850hs0;
import X.C972830bJW;
import X.C974970bMy;
import X.C983940bbR;
import X.C989070bji;
import X.C989920bl5;
import X.C989930bl6;
import X.C990330blk;
import X.C990350blm;
import X.C990380blp;
import X.C990390blq;
import X.C992270bos;
import android.app.Activity;
import android.content.Context;
import com.bytedance.android.ug.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2MultiTabOptExperiment;
import com.ss.android.ugc.aweme.bizmodule.c2feed.preload.NearbyC2FeedCacheManager;
import com.ss.android.ugc.aweme.bizmodule.diamond.cache.NearbyDiamondCacheManager;
import com.ss.android.ugc.aweme.bizmodule.diamond.cache.experiment.NearbyDiamondPreloadConfig;
import com.ss.android.ugc.aweme.bizmodule.diamond.cache.experiment.NearbyGeckoPreloadOptExperiment;
import com.ss.android.ugc.aweme.bizmodule.diamond.cache.helper.DiamondDebugToast;
import com.ss.android.ugc.aweme.bizmodule.diamond.cache.model.CacheScene;
import com.ss.android.ugc.aweme.bizmodule.diamond.cache.model.CacheStrategy;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class PreloadDiamondTask implements LegoTask {
    public static final C990330blk a = new C990330blk();
    public static final AtomicBoolean b = new AtomicBoolean();
    public static boolean c;
    public static boolean d;
    public static boolean e;
    public static boolean f;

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
    public final /* synthetic */ String key() {
        return getClass().getSimpleName();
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
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        Integer numLJIIIIZZ;
        Unit unit;
        if (b.compareAndSet(false, true) && context != null) {
            a.getClass();
            try {
                Activity mainActivity = ActivityStack.getMainActivity();
                if (C989930bl6.LIZIZ() && mainActivity != null && !f) {
                    C1224850hs0.LIZ(mainActivity, "diamond_loading_view", CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(R.layout.__res_0x7f0d268d)), 1);
                    C1224850hs0.LIZ(mainActivity, "diamond_loading_view", CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(R.layout.__res_0x7f0d268e)), 5);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.dia.ca.ta.pre35", "predia1v", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            try {
                C989920bl5 c989920bl5 = C989930bl6.LIZ;
                if (c989920bl5 != null && (numLJIIIIZZ = c989920bl5.LJIIIIZZ()) != null && numLJIIIIZZ.intValue() == 1 && !f) {
                    C972830bJW<NearbyC2FeedCacheManager> c972830bJW = NearbyC2FeedCacheManager.LJIJ;
                    NearbyPageType nearbyPageType = NearbyPageType.TAB_GROUP_BUY;
                    NearbyC2FeedCacheManager nearbyC2FeedCacheManagerLIZ = C974970bMy.LIZ(nearbyPageType);
                    if (nearbyC2FeedCacheManagerLIZ != null && nearbyC2FeedCacheManagerLIZ.LIZJ()) {
                        C972830bJW<NearbyDiamondCacheManager> c972830bJW2 = NearbyDiamondCacheManager.LJ;
                        NearbyDiamondCacheManager nearbyDiamondCacheManagerLIZ = C989070bji.LIZ(nearbyPageType);
                        if (nearbyDiamondCacheManagerLIZ != null) {
                            nearbyDiamondCacheManagerLIZ.LJFF(new C990350blm(CacheScene.DUAL, ((Number) nearbyC2FeedCacheManagerLIZ.LJI.getValue()).longValue(), CacheStrategy.STRICT));
                            unit = Unit.INSTANCE;
                        } else {
                            unit = null;
                        }
                        Result.m1866constructorimpl(unit);
                    }
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.bi.dia.ca.ta.pre35", "predia1ca", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th2));
            }
            if (PoiServiceImpl.LLJJJJLIIL().LJJLIIIJJIZ() && !((Boolean) NearbyGeckoPreloadOptExperiment.LIZ.getValue()).booleanValue()) {
                C990330blk.LIZLLL(TriggerAction.COLD_START);
            }
            CacheScene cacheScene = CacheScene.FULL;
            C990390blq c990390blqLIZIZ = NearbyDiamondPreloadConfig.LIZ().LIZIZ();
            if (c990390blqLIZIZ != null && Intrinsics.areEqual(c990390blqLIZIZ.LIZIZ(), Boolean.TRUE)) {
                List<C990380blp> listLIZJ = NearbyDiamondPreloadConfig.LIZ().LIZJ();
                if (listLIZJ != null) {
                    Iterator<T> it = listLIZJ.iterator();
                    while (it.hasNext()) {
                        C992270bos.LIZ(cacheScene, (C990380blp) it.next(), context);
                    }
                }
                Log.d("PreloadDiamondTask", "金刚位LynxView预加载触发");
                Lazy lazy = DiamondDebugToast.LIZ;
            }
            C990330blk.LIZIZ(false);
            C990330blk.LIZ(false);
            try {
                Activity mainActivity2 = ActivityStack.getMainActivity();
                C983940bbR c983940bbR = NearbyC2MultiTabOptExperiment.LIZ;
                if (NearbyC2MultiTabOptExperiment.LIZIZ(NearbyPageType.TAB_GROUP_BUY) && mainActivity2 != null && !f) {
                    C1224850hs0.LIZ(mainActivity2, "groupon_fragment_view", CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.layout.__res_0x7f0d2672), Integer.valueOf(R.layout.__res_0x7f0d269a)}), 1);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                }
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.bi.dia.ca.ta.pre35", "pregro1frv", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th3));
            }
        }
    }
}
