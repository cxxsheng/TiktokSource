package com.ss.android.ugc.aweme.tools.infini.core.window;

import X.C736460Snx;
import X.C736530So4;
import X.InterfaceC736660SoH;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class ImagePreviewWindowSizeStrategy implements InterfaceC736660SoH {
    public static final ImagePreviewWindowSizeStrategy LIZ = new ImagePreviewWindowSizeStrategy();

    @Override // X.InterfaceC736660SoH
    public final C736460Snx LIZ(C736530So4 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (C736460Snx) new ALambdaS880S0100000_49(context, 227).invoke();
    }

    @Override // X.InterfaceC736660SoH
    public final C736460Snx LIZIZ(C736530So4 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C736460Snx c736460Snx = context.LIZJ;
        return new C736460Snx(c736460Snx.LIZJ, c736460Snx.LIZLLL, 0, 0, 0, context.LIZIZ, "NoteStructUpdateStrategySurfaceView", 0);
    }
}
