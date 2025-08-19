package com.ss.android.ugc.aweme.feed.cache.loader.store.provider;

import X.InterfaceC1240400iH5;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.plato.business.experience.restore.IRecommendFeedRestoreService;
import com.ss.android.ugc.aweme.feed.plato.business.experience.restore.bean.RestoreScene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

/* loaded from: classes21.dex */
public final class RestoreDataProvider implements InterfaceC1240400iH5 {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(838));

    @Override // X.InterfaceC1240400iH5
    public final String LIZIZ() {
        return "RestoreData";
    }

    @Override // X.InterfaceC1240400iH5
    public final void LJIILIIL(String str) {
    }

    @Override // X.InterfaceC1240400iH5
    public final ProviderDataChannel LJIIIZ() {
        return ProviderDataChannel.RESTORE_DATA;
    }

    @Override // X.InterfaceC1240400iH5
    public final String LJIIL() {
        if (LIZLLL()) {
            return "";
        }
        return null;
    }

    @Override // X.InterfaceC1240400iH5
    public final boolean LIZLLL() {
        long j;
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
        if (!((IRecommendFeedRestoreService) this.LIZ.getValue()).LJFF()) {
            return false;
        }
        RestoreScene restoreSceneLIZJ = ((IRecommendFeedRestoreService) this.LIZ.getValue()).LIZJ();
        if (restoreSceneLIZJ == RestoreScene.SCENE_UPDATE_APK) {
            try {
                kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_cold_boot", 1);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ca.loa.sto.pro4.RestoreDataProvider", "isSceneUpdateReady", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
            }
            if (kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo != null) {
                j = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getInt("NEW_UPDATE_VERSION_CODE", 0);
            } else {
                j = 0;
            }
            if (j == AppContextManager.INSTANCE.getUpdateVersionCode()) {
                return true;
            }
        }
        if (restoreSceneLIZJ == null || restoreSceneLIZJ.getPriority() < 200) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1240400iH5
    public final FeedItemList LJIIJ(String str) {
        return ((IRecommendFeedRestoreService) this.LIZ.getValue()).LJ();
    }
}
