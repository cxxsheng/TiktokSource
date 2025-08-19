package com.ss.android.ugc.aweme.discover.presenter.prefetch;

import X.C19948512ue;
import X.C21579419Qn;
import X.InterfaceC19936012sd;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchRelatedSmartPrefetchHelper implements InterfaceC19936012sd {
    public static String b;
    public static boolean c;
    public static final SearchRelatedSmartPrefetchHelper a = new SearchRelatedSmartPrefetchHelper();
    public static final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(213));

    @Override // X.InterfaceC19936012sd
    public void onSmartCommonEvent(String event, C19948512ue c19948512ue) {
        String strLJIIIZ;
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event, "close_comment")) {
            if (c19948512ue != null) {
                strLJIIIZ = c19948512ue.LJIIIZ("enter_from");
            } else {
                strLJIIIZ = null;
            }
            if (Intrinsics.areEqual(strLJIIIZ, "homepage_hot")) {
                String str = b;
                if (str != null) {
                    C21579419Qn.LIZ(str, "exit_comment");
                }
                b = null;
            }
        }
    }
}
