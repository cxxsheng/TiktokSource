package com.bytedance.ies.ugc.aweme.learning.manager;

import X.AnonymousClass1047;
import X.C1AHP;
import X.C1AHU;
import Y.AContinuationS322S0200000_46;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.learning.cache.LearningNewFeedCacheData;
import com.bytedance.ies.ugc.aweme.learning.model.FeedLearningApi;
import com.bytedance.ies.ugc.aweme.learning.model.FeedLearningResponse;
import com.bytedance.ies.ugc.aweme.learning.model.LearnAssembleResponse;
import com.bytedance.ies.ugc.aweme.learning.utils.mob.ILearningLaunchStatistics;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import io.reactivex.subjects.BehaviorSubject;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes42.dex */
public final class LearningFeedFirstDataManager {
    public static volatile boolean LIZIZ;
    public static volatile boolean LIZJ;
    public static volatile boolean LIZLLL;
    public static volatile LearnAssembleResponse LJ;
    public static Long LJI;
    public static final BehaviorSubject<LearnAssembleResponse> LJIIIZ;
    public static final Set<String> LJIIJ;
    public static final Lazy LJIIJJI;
    public static LearnAssembleResponse LJIIL;
    public static final LearningFeedFirstDataManager LIZ = new LearningFeedFirstDataManager();
    public static final AtomicInteger LJFF = new AtomicInteger(0);
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(37));
    public static final AtomicBoolean LJIIIIZZ = new AtomicBoolean(false);

    public static ILearningLaunchStatistics LIZIZ() {
        return (ILearningLaunchStatistics) LJII.getValue();
    }

    public final synchronized void LIZ() {
        LJ = null;
    }

    static {
        BehaviorSubject<LearnAssembleResponse> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        LJIIIZ = behaviorSubjectCreate;
        LJIIJ = new LinkedHashSet();
        LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(36));
    }

    public final synchronized void LJFF() {
        FeedLearningResponse feedLearningResponseLIZIZ;
        if (!LIZIZ && !LIZLLL && !LIZJ) {
            LIZJ = true;
            LearnAssembleResponse didResponse = null;
            LearningNewFeedCacheData learningNewFeedCacheDataLJ = LJ(((Keva) LJIIJJI.getValue()).getStringJustDisk("learning_feed_cache_data", null));
            if (learningNewFeedCacheDataLJ != null) {
                String uid = AccountProxyService.userService().getCurUser().getUid();
                LIZIZ = true;
                LJI = learningNewFeedCacheDataLJ.getLastTime();
                if (Intrinsics.areEqual(learningNewFeedCacheDataLJ.getCurUserId(), uid)) {
                    didResponse = learningNewFeedCacheDataLJ.getUidResponse();
                } else {
                    didResponse = learningNewFeedCacheDataLJ.getDidResponse();
                }
            }
            LJ = didResponse;
            LearnAssembleResponse learnAssembleResponse = LJ;
            if (!LJIIIIZZ.get() && learnAssembleResponse != null) {
                LJFF.set(1);
                LIZLLL = true;
                LearnAssembleResponse.AssembleData assembleDataLJJLIIIJLJLI = learnAssembleResponse.LJJLIIIJLJLI();
                if (assembleDataLJJLIIIJLJLI != null && (feedLearningResponseLIZIZ = assembleDataLJJLIIIJLJLI.LIZIZ()) != null) {
                    feedLearningResponseLIZIZ.b = true;
                }
                LJIIIZ.onNext(learnAssembleResponse);
            }
            LIZ();
        }
    }

    public static LearningNewFeedCacheData LJ(String str) {
        boolean z;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        try {
            return (LearningNewFeedCacheData) GsonProvider.CC.get().getGson().fromJson(str, LearningNewFeedCacheData.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.lea.man.LearningFeedFirstDataManager", "jsoobj", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static LearnAssembleResponse LIZJ(C1AHP c1ahp, boolean z) {
        C1AHU c1ahu = new C1AHU(null, null, 0, null, false, null, 1, c1ahp.Yk1(), z, Integer.valueOf(c1ahp.i.getAndIncrement()), 63);
        FeedLearningApi.LIZ.getClass();
        return AnonymousClass1047.LIZ().fetchLearningAssembleFeed(c1ahu.LIZJ, c1ahu.LIZIZ.getType(), c1ahu.LIZLLL, c1ahu.LJ, c1ahu.LIZ.getType(), c1ahu.LJFF.getType(), Integer.valueOf(c1ahu.LJI), c1ahu.LJII, Boolean.valueOf(c1ahu.LJIIIIZZ), c1ahu.LJIIIZ).get();
    }

    public static LearnAssembleResponse LIZLLL(C1AHP c1ahp, boolean z) throws InterruptedException {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        c1ahp.o = new CountDownLatch(1);
        C1AHU c1ahu = new C1AHU(null, null, 0, null, false, null, 1, c1ahp.Yk1(), z, Integer.valueOf(c1ahp.i.getAndIncrement()), 63);
        FeedLearningApi.LIZ.getClass();
        if (AnonymousClass1047.LIZ().fetchLearningAssembleFeedWithChunk(c1ahu.LIZJ, c1ahu.LIZIZ.getType(), c1ahu.LIZLLL, c1ahu.LJ, c1ahu.LIZ.getType(), c1ahu.LJFF.getType(), Integer.valueOf(c1ahu.LJI), c1ahu.LJII, Boolean.valueOf(c1ahu.LJIIIIZZ), c1ahu.LJIIIZ, 1).continueWith(new AContinuationS322S0200000_46(countDownLatch, c1ahp, 0)) != null) {
            countDownLatch.await();
            LearnAssembleResponse learnAssembleResponse = LJIIL;
            if (learnAssembleResponse != null) {
                Intrinsics.checkNotNull(learnAssembleResponse);
                return learnAssembleResponse;
            }
            throw new IllegalStateException("firstResponse can not be null");
        }
        throw new IllegalStateException("task can not be null");
    }
}
