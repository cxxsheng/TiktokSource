package com.ss.android.ugc.aweme.familiar.tab.framework.factory;

import X.C1D1E;
import X.C2253121D0p;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class SocialTabStatusViewProxy {
    public final C2253121D0p LIZ;
    public final C1D1E LIZIZ;
    public final Function1<Boolean, Unit> LIZJ;
    public final Lazy LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    public SocialTabStatusViewProxy(C2253121D0p socialTabContext, C1D1E delegate, Function1<? super Boolean, Unit> showOrHideContent) {
        Intrinsics.checkNotNullParameter(socialTabContext, "socialTabContext");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(showOrHideContent, "showOrHideContent");
        this.LIZ = socialTabContext;
        this.LIZIZ = delegate;
        this.LIZJ = showOrHideContent;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 122));
    }
}
