package com.ss.android.ugc.aweme.im.sdk.module.session.rips.preload;

import X.AbstractC1852350yC6;
import X.InterfaceC1852290yC0;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ImSkylightPreloader {
    public static volatile boolean LIZ;
    public static final ArrayList<Iterable<AbstractC1852350yC6<? extends InterfaceC1852290yC0>>> LIZIZ = new ArrayList<>();
    public static Disposable LIZJ;

    public static void LIZ() {
        AFLambdaS334S0000000_36 block = AFLambdaS334S0000000_36.get$arr$(591);
        Intrinsics.checkNotNullParameter(block, "block");
        if (!LIZ) {
            LIZ = true;
            block.invoke();
        }
    }
}
