package com.bytedance.live.livelink.kmp.impl.extend;

import X.C0P27;
import X.C0P30;
import X.C0P4G;
import X.C0P4Q;
import X.C0P4R;
import X.C642660P2n;
import X.C642670P2o;
import com.bytedance.live.livelink.kmp.api.base.interceptor.InterceptModule;
import com.bytedance.revenue.platform.api.core.rx.Disposables;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS134S0400000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class InterceptorCallExtendKt {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [X.0P2n, X.0P4G] */
    public static final Disposable LIZ(C0P4R c0p4r, InterceptModule intcModule, C0P4Q intcStep, final Function1<? super C642670P2o, C0P27> scope) {
        Intrinsics.checkNotNullParameter(c0p4r, "<this>");
        Intrinsics.checkNotNullParameter(intcModule, "intcModule");
        Intrinsics.checkNotNullParameter(intcStep, "intcStep");
        Intrinsics.checkNotNullParameter(scope, "scope");
        ?? r5 = new C0P4G() { // from class: X.0P2n
            @Override // X.C0P4G
            public final C0P27 LIZ(C642590P2g intcCall) {
                Intrinsics.checkNotNullParameter(intcCall, "intcCall");
                return scope.invoke(new C642670P2o(intcCall));
            }
        };
        C0P30 c0p30 = c0p4r.LIZJ().LJII;
        if (c0p30 != 0) {
            c0p30.LIZ(intcModule, intcStep, r5);
        }
        return Disposables.INSTANCE.fromAction(new ALambdaS134S0400000_15(c0p4r, intcModule, intcStep, (C642660P2n) r5, 3));
    }
}
