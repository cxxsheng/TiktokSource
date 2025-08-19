package com.ss.android.ugc.aweme.tools.infini.core.window;

import X.C2276551Dww;
import X.C736460Snx;
import X.C736530So4;
import X.C736570So8;
import X.InterfaceC736660SoH;
import Y.AObjectS282S0000000_17;
import android.app.Activity;
import android.app.Application;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class InfiniPreviewWindowSizeManager {
    public static final /* synthetic */ int LJFF = 0;
    public final Activity LIZ;
    public InterfaceC736660SoH LIZIZ;
    public final C736570So8 LIZJ;
    public final C736570So8 LIZLLL;
    public final Lazy LJ;

    public InfiniPreviewWindowSizeManager(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZIZ = C2276551Dww.LIZ;
        C736460Snx c736460Snx = C736460Snx.LJIIIIZZ;
        this.LIZJ = new C736570So8(c736460Snx);
        this.LIZLLL = new C736570So8(c736460Snx);
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 522));
        new AObjectS282S0000000_17(0);
        new AObjectS282S0000000_17(1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        Application application = this.LIZ.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        C736530So4 c736530So4 = new C736530So4(application, from, (C736460Snx) this.LIZJ.getValue(), (C736460Snx) this.LIZLLL.getValue());
        this.LIZJ.LIZ(this.LIZIZ.LIZ(c736530So4));
        this.LIZLLL.LIZ(this.LIZIZ.LIZIZ(C736530So4.LIZ(c736530So4, (C736460Snx) this.LIZJ.getValue(), null, 11)));
    }
}
