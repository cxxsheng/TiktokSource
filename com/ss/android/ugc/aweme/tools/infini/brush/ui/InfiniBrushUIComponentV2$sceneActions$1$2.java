package com.ss.android.ugc.aweme.tools.infini.brush.ui;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.reflect.KProperty;

/* loaded from: classes24.dex */
public /* synthetic */ class InfiniBrushUIComponentV2$sceneActions$1$2 extends AdaptedFunctionReference implements Function0<Unit> {
    public InfiniBrushUIComponentV2$sceneActions$1$2(Object obj) {
        super(0, obj, InfiniBrushUIComponentV2.class, "cancel", "cancel(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        InfiniBrushUIComponentV2 infiniBrushUIComponentV2 = (InfiniBrushUIComponentV2) this.receiver;
        KProperty<Object>[] kPropertyArr = InfiniBrushUIComponentV2.G;
        infiniBrushUIComponentV2.s0(false);
    }
}
