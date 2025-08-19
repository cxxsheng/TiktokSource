package com.ss.android.ugc.aweme.im.sdk.relations.fastreply;

import X.InterfaceC1849890y88;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.IconConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class AnimatorHelper {
    public static final int LIZLLL = (int) Math.rint(UExKt.dp(36));
    public static final int LJ = (int) Math.rint(UExKt.dp(4));
    public final InterfaceC1849890y88 LIZ;
    public final IconConfig LIZIZ;
    public final Lazy LIZJ;

    public AnimatorHelper(InterfaceC1849890y88 compatible, IconConfig icon) {
        Intrinsics.checkNotNullParameter(compatible, "compatible");
        Intrinsics.checkNotNullParameter(icon, "icon");
        this.LIZ = compatible;
        this.LIZIZ = icon;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 708));
    }
}
