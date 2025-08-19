package com.ss.android.ugc.aweme.c2feed.helper;

import X.C10K4;
import X.C565840M1b;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.c2feed.exp.C2RecShrinkCoverOpt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;

/* loaded from: classes20.dex */
public abstract class AbsVideoCoverShrinkUtil {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 27));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 26));

    public abstract void LIZIZ();

    public static String LIZ(C565840M1b c565840M1b) {
        int[] iArrLIZ;
        c565840M1b.getClass();
        int iIntValue = ((Number) C2RecShrinkCoverOpt.LIZ.getValue()).intValue();
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                iArrLIZ = C10K4.LIZ(201);
            } else {
                iArrLIZ = (int[]) c565840M1b.LIZ.getValue();
            }
        } else {
            iArrLIZ = (int[]) c565840M1b.LIZIZ.getValue();
        }
        if (iArrLIZ != null && iArrLIZ.length >= 2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(iArrLIZ[0]);
            sb.append('_');
            sb.append(iArrLIZ[1]);
            return StringBuilderCache.release(sb);
        }
        return "";
    }
}
