package com.ss.android.ugc.aweme.feed.plato.business.experience.restore.impl;

import X.C1240540iHJ;
import X.C1240590iHO;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.feed.experiment.FeedRestoreConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.RestoreChooseFirstFeedFilterChargeContent;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.UnconsumedFeedCacheDuplicateSaveConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.restore.IRecommendFeedRestoreService;
import com.ss.android.ugc.aweme.feed.plato.business.experience.restore.bean.RestoreScene;
import com.ss.android.ugc.aweme.feed.plato.business.experience.restore.util.FeedRestoreManager;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class RecommendFeedRestoreService implements IRecommendFeedRestoreService {
    public static volatile RecommendFeedRestoreService LIZIZ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy((RecommendFeedRestoreService$feedLoader$2) new Function0<C1240590iHO>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.experience.restore.impl.RecommendFeedRestoreService$feedLoader$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C1240590iHO invoke() {
            return new C1240590iHO();
        }
    });

    public static RecommendFeedRestoreService LJIIIIZZ() {
        if (LIZIZ == null) {
            synchronized (RecommendFeedRestoreService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new RecommendFeedRestoreService();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.restore.IRecommendFeedRestoreService
    public final RestoreScene LIZJ() {
        if (!LJFF()) {
            return null;
        }
        return C1240540iHJ.LIZ();
    }

    public static IRecommendFeedRestoreService LJII() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IRecommendFeedRestoreService.class, false);
        if (serviceFromMap != null) {
            return (IRecommendFeedRestoreService) serviceFromMap;
        }
        return LJIIIIZZ();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.restore.IRecommendFeedRestoreService
    public final FeedItemList LJ() {
        if (!LJFF()) {
            return null;
        }
        return ((C1240590iHO) this.LIZ.getValue()).LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.restore.IRecommendFeedRestoreService
    public final boolean LJFF() {
        if (!FeedRestoreConfig.LIZ() || C1240540iHJ.LIZIZ() || !((C1240590iHO) this.LIZ.getValue()).LIZLLL()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.restore.IRecommendFeedRestoreService
    public final String LJI() {
        if (!LJFF()) {
            return null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_cold_boot", 1).getString("restore_aweme_id", "");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.restore.IRecommendFeedRestoreService
    public final void LIZ() {
        if (!FeedRestoreConfig.LIZ()) {
            return;
        }
        FeedRestoreManager.e = null;
        FeedRestoreManager.g = null;
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_cold_boot", 1);
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeLong("restore_feed_video_time", 0L);
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeString("restore_feed_video_scene", "");
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeString("restore_aweme_id", "");
        ((C1240590iHO) this.LIZ.getValue()).LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.restore.IRecommendFeedRestoreService
    public final boolean LIZLLL(RestoreScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return LIZIZ(scene, AFLambdaS297S0000000_1.get$arr$(427));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.restore.IRecommendFeedRestoreService
    public final boolean LIZIZ(RestoreScene scene, Function0<? extends Aweme> dataGetter) {
        Aweme awemeInvoke;
        IAwemeService iAwemeServiceLJIJI;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(dataGetter, "dataGetter");
        if (!FeedRestoreConfig.LIZ() || (awemeInvoke = dataGetter.invoke()) == null || !((Set) FeedRestoreConfig.LIZJ.getValue()).contains(Integer.valueOf(awemeInvoke.getAwemeType()))) {
            return false;
        }
        if (RestoreChooseFirstFeedFilterChargeContent.LIZ() > 0 && (iAwemeServiceLJIJI = AwemeService.LJIJI()) != null && iAwemeServiceLJIJI.LJ(awemeInvoke)) {
            return false;
        }
        RestoreScene restoreSceneLIZ = C1240540iHJ.LIZ();
        if (restoreSceneLIZ != null && scene.getPriority() < restoreSceneLIZ.getPriority() && !C1240540iHJ.LIZIZ()) {
            return false;
        }
        Lazy lazy = UnconsumedFeedCacheDuplicateSaveConfig.LIZ;
        if (((Number) lazy.getValue()).intValue() > 0 && Intrinsics.areEqual(LJI(), awemeInvoke.getAid())) {
            if (restoreSceneLIZ != scene) {
                C1240540iHJ.LIZJ(scene, awemeInvoke.getAid());
            }
            if (((Number) lazy.getValue()).intValue() != 1) {
                return false;
            }
            return true;
        }
        if (!((C1240590iHO) this.LIZ.getValue()).LIZ(awemeInvoke)) {
            return false;
        }
        C1240540iHJ.LIZJ(scene, awemeInvoke.getAid());
        FeedRestoreManager.d = false;
        FeedRestoreManager.e = awemeInvoke;
        FeedRestoreManager.g = scene;
        return true;
    }
}
