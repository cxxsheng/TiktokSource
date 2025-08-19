package com.ss.android.ugc.aweme.bullet.transcode;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.toast.DuxToastLocation;
import com.ss.android.ugc.aweme.im.extension.ThreadExtensionKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;
import kotlin.jvm.internal.ALambdaS133S1200000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class TranscodeLog {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(77));

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }

    public static void LIZIZ(FragmentActivity fragmentActivity, String msg, DuxToastLocation position) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(position, "position");
        if (!LIZ() || fragmentActivity == null) {
            return;
        }
        ThreadExtensionKt.LIZ(new ALambdaS133S1200000_1(fragmentActivity, msg, position, 3));
    }
}
