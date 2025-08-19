package com.bytedance.kmp.image.painter;

import X.C386410Eyi;
import X.C387000Ezf;
import android.graphics.drawable.Drawable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

/* loaded from: classes54.dex */
public final class DrawablePainterKt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS300S0000000_4.get$arr$(123));

    public static final long LIZ(Drawable drawable) {
        if (drawable.getIntrinsicWidth() >= 0 && drawable.getIntrinsicHeight() >= 0) {
            return C386410Eyi.LIZ(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        }
        int i = C387000Ezf.LIZLLL;
        return C387000Ezf.LIZJ;
    }
}
