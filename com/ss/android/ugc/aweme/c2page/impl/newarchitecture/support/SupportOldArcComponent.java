package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.support;

import X.C1B63;
import X.C1B8J;
import X.C2205981BFh;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.C2FeedArguments;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS571S0200000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class SupportOldArcComponent extends C1B8J {
    public C2FeedArguments b;
    public final Lazy c;
    public C2Feed d;
    public C1B63 e;
    public final Lazy f;

    @Override // X.C1B8J
    public final void LJIILJJIL(C2FeedArguments arguments) {
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        this.b = arguments;
    }

    public SupportOldArcComponent(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.b = new C2FeedArguments();
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 250));
        new C2205981BFh();
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS571S0200000_46(this, fragment, 32));
    }
}
