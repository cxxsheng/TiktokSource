package com.ss.android.ugc.aweme.feed.pioneer.component.childfragment;

import X.C1B2O;
import X.C202375140k;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS871S0100000_40;

/* loaded from: classes36.dex */
public abstract class ChildFragmentVO {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 111));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 112));

    public abstract C202375140k LIZ();

    public abstract C1B2O LIZIZ();

    public final C202375140k LIZJ() {
        return (C202375140k) this.LIZ.getValue();
    }

    public final C1B2O LIZLLL() {
        return (C1B2O) this.LIZIZ.getValue();
    }
}
