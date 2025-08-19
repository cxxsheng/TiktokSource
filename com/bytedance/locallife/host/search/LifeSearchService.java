package com.bytedance.locallife.host.search;

import X.C1189600gx9;
import X.C1189710gxK;
import X.C1189720gxL;
import X.C1IUN;
import X.InterfaceC1189740gxN;
import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.locallife.ability.model.AbilityEnum;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.search.ILifeSearchService;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.ParamsBundle;
import com.ss.android.ugc.aweme.search.entrance.poi.search.searchbar.SearchLifeService;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS55S1300000_26;
import kotlin.jvm.internal.ALambdaS959S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class LifeSearchService implements InterfaceC1189740gxN {
    public static final LifeSearchService LIZ = new LifeSearchService();

    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.util.List] */
    @Override // X.InterfaceC1189740gxN, X.InterfaceC1019070cW6
    public final List<String> LJI() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = CollectionsKt__CollectionsJVMKt.listOf(AbilityEnum.SEARCH_SERVICE.getValues());
        }
        return (List) callScope.getCallResult().value;
    }

    @Override // X.InterfaceC1189740gxN
    public final Map LJJIFFI(Activity activity) {
        return C1IUN.LIZJ.F().LIZIZ(activity, "favourite_poi", new ParamsBundle());
    }

    @Override // X.InterfaceC1189740gxN
    public final void LJJIIJZLJL(Context context, String str, C1189720gxL params, Function1<? super C1189720gxL, Unit> routeCallback) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(routeCallback, "routeCallback");
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            AsyncService asyncServiceFrom = AsyncService.Companion.from(ISearchService.class);
            asyncServiceFrom.withDialog(fragmentActivity);
            asyncServiceFrom.execute(new ALambdaS55S1300000_26((Function1) routeCallback, (Function1<? super C1189720gxL, Unit>) params, (C1189720gxL) fragmentActivity, (FragmentActivity) str, (String) 0)).onFailure(AFLambdaS383S0000000_25.get$arr$(217));
        }
    }

    @Override // X.InterfaceC1189740gxN
    public final void LJIIL(FragmentActivity fragmentActivity, C1189710gxK lifeSearchParams, Function2<? super List<Word>, ? super String, Unit> consumer, Function1<? super Exception, Unit> onFailed) {
        ILifeSearchService iLifeSearchServiceLIZIZ;
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        Intrinsics.checkNotNullParameter(lifeSearchParams, "lifeSearchParams");
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILifeSearchService.class, false);
        if (serviceFromMap != null) {
            iLifeSearchServiceLIZIZ = (ILifeSearchService) serviceFromMap;
        } else {
            iLifeSearchServiceLIZIZ = SearchLifeService.LIZIZ();
        }
        C1189600gx9 c1189600gx9 = new C1189600gx9();
        c1189600gx9.LIZ = lifeSearchParams.LIZ;
        c1189600gx9.LIZIZ = lifeSearchParams.LIZIZ;
        c1189600gx9.LIZJ = lifeSearchParams.LIZJ;
        c1189600gx9.LIZLLL = lifeSearchParams.LIZLLL;
        c1189600gx9.LJ = lifeSearchParams.LJFF;
        iLifeSearchServiceLIZIZ.LIZ(fragmentActivity, c1189600gx9, new ALambdaS959S0100000_22((Function2) consumer, 25), onFailed);
    }
}
