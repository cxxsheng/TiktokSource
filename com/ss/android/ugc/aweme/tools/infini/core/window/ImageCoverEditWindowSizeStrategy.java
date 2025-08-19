package com.ss.android.ugc.aweme.tools.infini.core.window;

import X.C706770RhA;
import X.C736460Snx;
import X.C736530So4;
import X.C738060SqX;
import X.C846120X1b;
import X.InterfaceC1372730liW;
import X.InterfaceC736660SoH;
import android.app.Application;
import com.ss.android.ugc.aweme.tools.infini.cover.CoverExtKt;
import com.ss.android.ugc.aweme.tools.infini.cover.util.KeyboardWatcher;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class ImageCoverEditWindowSizeStrategy implements InterfaceC736660SoH {
    public static final ImageCoverEditWindowSizeStrategy LIZ = new ImageCoverEditWindowSizeStrategy();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(176));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(177));
    public static final Lazy LIZLLL;
    public static final Lazy LJ;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(178));
        LIZLLL = lazy;
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(175));
        LJ = lazy2;
        KeyboardWatcher keyboardWatcher = (KeyboardWatcher) lazy.getValue();
        if (keyboardWatcher != null) {
            keyboardWatcher.LIZ((InterfaceC1372730liW) lazy2.getValue());
        }
    }

    @Override // X.InterfaceC736660SoH
    public final C736460Snx LIZIZ(C736530So4 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C736460Snx c736460Snx = context.LIZJ;
        return new C736460Snx(c736460Snx.LIZJ, c736460Snx.LIZLLL, 0, 0, 0, context.LIZIZ, "CoverEditWindowSizeStrategy-SurfaceView", 0);
    }

    @Override // X.InterfaceC736660SoH
    public final C736460Snx LIZ(C736530So4 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Application application = context.LIZ;
        int iLJIIIZ = C706770RhA.LJIIIZ(application);
        int iLIZ = C846120X1b.LIZ(application);
        int iLJII = CoverExtKt.LJII(application, false) + C706770RhA.LJIILIIL(application);
        int iLJI = CoverExtKt.LJI(application, (C738060SqX) LIZIZ.getValue());
        return new C736460Snx(iLJIIIZ, (iLIZ - iLJII) - iLJI, 0, iLJII, 0, context.LIZIZ, "CoverEditWindowSizeStrategy-DealerView", iLJI);
    }
}
