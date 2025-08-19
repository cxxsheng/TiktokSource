package com.ss.android.ugc.aweme.commerce.sdk.mall.service;

import X.C583610Mo0;
import X.C583620Mo1;
import X.C802802y7;
import X.InterfaceC583640Mo3;
import X.InterfaceC583650Mo4;
import com.bytedance.android.shopping.api.mall.IECMallHomepageService;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commerce.service.mall.IECMallOpenService;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECMallOpenService implements IECMallOpenService {
    public static volatile ECMallOpenService LIZLLL;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(579));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((ECMallOpenService$viewConfigs$2) new Function0<List<? extends C802802y7>>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.mall.service.ECMallOpenService$viewConfigs$2
        /* JADX WARN: Type inference failed for: r0v4, types: [T, java.util.List] */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends C802802y7> invoke() {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = CollectionsKt__CollectionsKt.emptyList();
            }
            return (List) callScope.getCallResult().value;
        }
    });
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(580));

    public static ECMallOpenService LJI() {
        if (LIZLLL == null) {
            synchronized (ECMallOpenService.class) {
                if (LIZLLL == null) {
                    LIZLLL = new ECMallOpenService();
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.mall.IECMallOpenService
    public final List<C802802y7> LIZIZ() {
        return (List) this.LIZIZ.getValue();
    }

    public final IECMallHomepageService LJII() {
        return (IECMallHomepageService) this.LIZ.getValue();
    }

    public static IECMallOpenService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IECMallOpenService.class, false);
        if (serviceFromMap != null) {
            return (IECMallOpenService) serviceFromMap;
        }
        return LJI();
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.mall.IECMallOpenService
    public final void LIZJ(InterfaceC583640Mo3 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LJII().LIZ(new C583610Mo0(listener));
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.mall.IECMallOpenService
    public final void LIZLLL(InterfaceC583640Mo3 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LJII().LIZJ(new C583610Mo0(listener));
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.mall.IECMallOpenService
    public final void LJ(InterfaceC583650Mo4 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LJII().LIZLLL(new C583620Mo1(listener));
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.mall.IECMallOpenService
    public final void LJFF(InterfaceC583650Mo4 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LJII().LJ(new C583620Mo1(listener));
    }
}
