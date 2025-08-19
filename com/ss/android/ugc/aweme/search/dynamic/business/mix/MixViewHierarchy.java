package com.ss.android.ugc.aweme.search.dynamic.business.mix;

import android.view.View;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.dynamic.core.ui.GenericViewHierarchy;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class MixViewHierarchy extends GenericViewHierarchy {
    public final Lazy LIZLLL;

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ui.GenericViewHierarchy, X.InterfaceC889010YnQ
    public final View LIZIZ() {
        return (View) this.LIZLLL.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MixViewHierarchy(DynamicCardContext cardContext) {
        super(cardContext);
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 972));
    }
}
