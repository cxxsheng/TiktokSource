package com.ss.android.ugc.aweme.sticker.text;

import X.C0GU1;
import X.C0T12;
import X.C0T1T;
import X.C2268221DjV;
import android.app.Application;
import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.aweme.experiment.StoryOptimizeSwitch;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class DMTEditTextStickerMgr {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(167));
    public static boolean LIZIZ;

    @JvmStatic
    public static final void LIZ() {
        LIZ.getValue();
    }

    @JvmStatic
    public static final void LIZIZ() {
        C0GU1 c0gu1LIZIZ;
        if (LIZIZ) {
            return;
        }
        C0T1T c0t1t = (C0T1T) LIZ.getValue();
        C0T12 c0t12 = new C0T12();
        if (StoryOptimizeSwitch.LJII()) {
            c0gu1LIZIZ = EffectPlatformExtension.LIZLLL();
        } else {
            Application applicationLIZIZ = C2268221DjV.LIZIZ();
            Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
            c0gu1LIZIZ = EffectPlatformExtension.LIZIZ(applicationLIZIZ, true, null);
        }
        C2268221DjV.LIZ().getUiService().getClass();
        c0t1t.LIZ(c0t12, c0gu1LIZIZ);
        LIZIZ = true;
    }
}
