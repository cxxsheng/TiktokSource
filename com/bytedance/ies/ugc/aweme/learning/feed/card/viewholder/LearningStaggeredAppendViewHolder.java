package com.bytedance.ies.ugc.aweme.learning.feed.card.viewholder;

import X.C1ADF;
import X.C1ADX;
import X.C1AGN;
import X.C1AHP;
import X.C1AIX;
import X.C2180391AEw;
import X.InterfaceC2180361AEt;
import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class LearningStaggeredAppendViewHolder extends C1AGN<Aweme> implements InterfaceC2180361AEt {
    public final Function0<Unit> d;
    public boolean e;
    public final Lazy f;

    @Override // X.InterfaceC2180361AEt
    public final void detach() {
        Intrinsics.checkNotNullParameter(this, "this");
    }

    @Override // X.InterfaceC2180361AEt
    public final void LIZIZ() {
        AtomicBoolean atomicBoolean;
        if (this.e) {
            C1AHP c1ahp = (C1AHP) this.f.getValue();
            if (c1ahp != null && (atomicBoolean = c1ahp.n) != null) {
                atomicBoolean.set(true);
            }
            Function0<Unit> function0 = this.d;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    @Override // X.C1AGN
    public final void h2(C1ADX c1adx) {
        super.h2(c1adx);
        this.e = c1adx instanceof C1ADF;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LearningStaggeredAppendViewHolder(View view, C2180391AEw<Aweme, ?, ?> manager, C1AIX c1aix, Function0<Unit> function0) {
        super(view, manager);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.d = function0;
        this.f = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS877S0100000_46(c1aix, 67));
    }
}
