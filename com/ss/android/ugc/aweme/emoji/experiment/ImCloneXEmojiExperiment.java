package com.ss.android.ugc.aweme.emoji.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.im.platform.PlatformAbility;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@ABKey("im_vmoji")
/* loaded from: classes29.dex */
public final class ImCloneXEmojiExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(46));
    public static final boolean LIZIZ = PlatformAbility.LIZIZ.getProfile().LIZ();
    public static final boolean LIZJ = true;

    public static boolean LIZ() {
        if (!LIZIZ || !LIZJ || (((Number) LIZ.getValue()).intValue() & 2) != 2) {
            return false;
        }
        return true;
    }
}
