package com.ss.android.ugc.aweme.rewarded_ad;

import X.AbstractC21469718tQ;
import X.C21467918t8;
import X.C21468018t9;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.ss.android.excitingvideo.sdk.InnerVideoAd;
import com.ss.android.excitingvideo.utils.RewardLogUtils;
import com.ss.android.sdk.webview.DMTJsBridge;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.bullet.ui.BulletContainerActivity;
import com.ss.android.ugc.aweme.rewarded_ad.api.IRewardedAdHostService;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class RewardedAdHostService implements IRewardedAdHostService {
    public static volatile RewardedAdHostService LIZ;

    public static RewardedAdHostService LJIIIIZZ() {
        if (LIZ == null) {
            synchronized (RewardedAdHostService.class) {
                if (LIZ == null) {
                    LIZ = new RewardedAdHostService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.rewarded_ad.api.IRewardedAdHostService
    public final void LJI() {
    }

    @Override // com.ss.android.ugc.aweme.rewarded_ad.api.IRewardedAdHostService
    public final RewardedAdSdkInitTask LIZ() {
        return new RewardedAdSdkInitTask();
    }

    public static IRewardedAdHostService LJII() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IRewardedAdHostService.class, false);
        if (serviceFromMap != null) {
            return (IRewardedAdHostService) serviceFromMap;
        }
        return LJIIIIZZ();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.rewarded_ad.api.IRewardedAdHostService
    public final void LIZJ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            RewardLogUtils.debug("current AP not support AdShopping");
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    @Override // com.ss.android.ugc.aweme.rewarded_ad.api.IRewardedAdHostService
    public final void LJ(DMTJsBridge dmtJsBridge) {
        Intrinsics.checkNotNullParameter(dmtJsBridge, "dmtJsBridge");
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.rewarded_ad.api.IRewardedAdHostService
    public final void LIZIZ(BulletContainerActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            RewardLogUtils.debug("current AP not support AdShopping and AdTask Pendant");
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.util.List] */
    @Override // com.ss.android.ugc.aweme.rewarded_ad.api.IRewardedAdHostService
    public final List<IBridgeMethod> LIZLLL(ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC21469718tQ[]{new C21468018t9(contextProviderFactory), new C21467918t8(contextProviderFactory)});
        }
        return (List) callScope.getCallResult().value;
    }

    @Override // com.ss.android.ugc.aweme.rewarded_ad.api.IRewardedAdHostService
    public final boolean LJFF(String str, String str2) {
        return InnerVideoAd.inst().hasVideoCacheModel(str, str2);
    }
}
