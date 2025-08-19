package com.bytedance.apimetric;

import android.view.WindowManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes32.dex */
public final class WindowCallback$windowAttr$1 extends Lambda implements Function1<WindowManager.LayoutParams, Unit> {
    public WindowCallback$windowAttr$1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(WindowManager.LayoutParams layoutParams) {
        WindowManager.LayoutParams it = layoutParams;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }
}
