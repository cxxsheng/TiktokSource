package com.ss.android.ugc.aweme.trade.goods.search;

import X.C1189730gxM;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.search.ISearchService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS55S1300000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchPageRouter {
    public static final /* synthetic */ int LIZ = 0;

    public static final class Companion {
        public static void LIZ(Context context, String str, C1189730gxM params, Function1 routeCallback) {
            FragmentActivity fragmentActivity;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(routeCallback, "routeCallback");
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                AsyncService asyncServiceFrom = AsyncService.Companion.from(ISearchService.class);
                asyncServiceFrom.withDialog(fragmentActivity);
                asyncServiceFrom.execute(new ALambdaS55S1300000_26(routeCallback, (Function1<? super C1189730gxM, Unit>) params, (C1189730gxM) fragmentActivity, (FragmentActivity) str, (String) 4)).onFailure(AFLambdaS383S0000000_25.get$arr$(587));
            }
        }
    }
}
