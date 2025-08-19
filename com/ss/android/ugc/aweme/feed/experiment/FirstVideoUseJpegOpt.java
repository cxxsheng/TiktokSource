package com.ss.android.ugc.aweme.feed.experiment;

import X.C20058113Tk;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

@ABKey("first_video_use_jpeg")
/* loaded from: classes28.dex */
public final class FirstVideoUseJpegOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(259));

    public static boolean LIZ() {
        if (((Boolean) LIZ.getValue()).booleanValue() && C20058113Tk.LIZLLL < 1) {
            return true;
        }
        return false;
    }
}
