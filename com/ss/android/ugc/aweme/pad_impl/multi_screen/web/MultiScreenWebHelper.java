package com.ss.android.ugc.aweme.pad_impl.multi_screen.web;

import X.C1537690q0a;
import androidx.fragment.app.FragmentActivity;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class MultiScreenWebHelper {
    public final C1537690q0a LIZ;
    public final FragmentActivity LIZIZ;
    public final Lazy LIZJ;

    public final boolean LIZ() {
        if (!Intrinsics.areEqual(this.LIZ.LIZJ, "webcast_webview") && !Intrinsics.areEqual(this.LIZ.LIZJ, "webview")) {
            return false;
        }
        return true;
    }

    public MultiScreenWebHelper(C1537690q0a webData, FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(webData, "webData");
        this.LIZ = webData;
        this.LIZIZ = fragmentActivity;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(342));
    }
}
