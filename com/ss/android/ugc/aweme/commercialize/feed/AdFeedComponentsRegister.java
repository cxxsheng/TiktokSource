package com.ss.android.ugc.aweme.commercialize.feed;

import X.C146D;
import X.InterfaceC944310aZW;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.commercialize.service.FeedComponentService;
import com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.AFLambdaS403S0000000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class AdFeedComponentsRegister {
    public static final IFeedComponentService LIZ;
    public static final Lazy LIZIZ;
    public static final LinkedHashMap<InterfaceC944310aZW, Function1<C146D, BaseAdFeedComponent>> LIZJ;
    public static final Lazy LIZLLL;

    /* JADX WARN: Type inference failed for: r0v37, types: [T, kotlin.Unit] */
    static {
        IFeedComponentService iFeedComponentServiceLJJZZIII;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFeedComponentService.class, false);
        if (serviceFromMap != null) {
            iFeedComponentServiceLJJZZIII = (IFeedComponentService) serviceFromMap;
        } else {
            iFeedComponentServiceLJJZZIII = FeedComponentService.LJJZZIII();
        }
        Intrinsics.checkNotNullExpressionValue(iFeedComponentServiceLJJZZIII, "getService(...)");
        LIZ = iFeedComponentServiceLJJZZIII;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(314));
        LinkedHashMap<InterfaceC944310aZW, Function1<C146D, BaseAdFeedComponent>> linkedHashMapLinkedMapOf = MapsKt__MapsKt.linkedMapOf(TuplesKt.to(CommonFeedComponentEnum.DisplayScheduler, AFLambdaS403S0000000_44.get$arr$(115)), TuplesKt.to(CommonFeedComponentEnum.LokiComponent, AFLambdaS403S0000000_44.get$arr$(116)), TuplesKt.to(CommonFeedComponentEnum.PERFECT_3D_VIDEO, AFLambdaS403S0000000_44.get$arr$(117)), TuplesKt.to(CommonFeedComponentEnum.CNYLikeEgg, AFLambdaS403S0000000_44.get$arr$(118)), TuplesKt.to(CommonFeedComponentEnum.CommonPTYTaskComponent, AFLambdaS403S0000000_44.get$arr$(119)), TuplesKt.to(CommonFeedComponentEnum.CommonExtendLifecycleComponent, AFLambdaS403S0000000_44.get$arr$(120)));
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        LIZJ = linkedHashMapLinkedMapOf;
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(313));
    }
}
