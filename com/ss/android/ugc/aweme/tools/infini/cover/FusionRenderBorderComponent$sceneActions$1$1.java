package com.ss.android.ugc.aweme.tools.infini.cover;

import X.C762060To9;
import android.graphics.Rect;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public /* synthetic */ class FusionRenderBorderComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function2<Rect, Boolean, Unit> {
    public FusionRenderBorderComponent$sceneActions$1$1(Object obj) {
        super(2, obj, FusionRenderBorderComponent.class, "updateLocationInfo", "updateLocationInfo(Landroid/graphics/Rect;Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Rect rect, Boolean bool) {
        invoke(rect, bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Rect p0, boolean z) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((FusionRenderBorderComponent) this.receiver).d.setValue(new C762060To9(p0, z));
    }
}
