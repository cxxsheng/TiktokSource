package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.filter;

import X.C725320SQl;
import X.InterfaceC720730S8u;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class NLEFilterTypeEffectsEditorImplRuntime extends NLEFilterTypeEffectsEditorImpl implements INLEFilterTypeEffectsEditorRuntime {
    public final Function0<C725320SQl> LJI;
    public final Lazy LJII;

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.filter.INLEFilterTypeEffectsEditorRuntime
    public final InterfaceC720730S8u LIZ() {
        return (InterfaceC720730S8u) this.LJII.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NLEFilterTypeEffectsEditorImplRuntime(Function0<? extends C725320SQl> nleSession) {
        Intrinsics.checkNotNullParameter(nleSession, "nleSession");
        this.LJI = nleSession;
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 477));
    }
}
