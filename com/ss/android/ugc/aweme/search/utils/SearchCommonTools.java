package com.ss.android.ugc.aweme.search.utils;

import X.C1178580gfN;
import X.C877210YMq;
import android.os.Handler;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.framework.tabfeed.TabFeedManager;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchCommonTools {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(462));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(552));
    public static boolean LIZJ;

    public static void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (((Boolean) LIZIZ.getValue()).booleanValue()) {
            final RuntimeException runtimeException = new RuntimeException(msg);
            ((Handler) LIZ.getValue()).post(new Runnable() { // from class: X.0YRE
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    throw runtimeException;
                }
            });
        }
    }

    public static TabFeedModel LIZIZ(FragmentActivity fragmentActivity) {
        TabFeedManager tabFeedManagerLJJJI;
        int iLJJIJIIJIL;
        if (fragmentActivity != null) {
            ISearchBusinessService.LIZ.getClass();
            ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
            if (iSearchBusinessServiceLIZIZ != null && (tabFeedManagerLJJJI = iSearchBusinessServiceLIZIZ.LJJJI(fragmentActivity)) != null) {
                ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
                if (iSearchCommonMobParamProviderLIZ != null) {
                    iLJJIJIIJIL = iSearchCommonMobParamProviderLIZ.LJJIJIIJIL();
                } else {
                    iLJJIJIIJIL = -1;
                }
                return tabFeedManagerLJJJI.Zk1(iLJJIJIIJIL);
            }
            return null;
        }
        return null;
    }
}
