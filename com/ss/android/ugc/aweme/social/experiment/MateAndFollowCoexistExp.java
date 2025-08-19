package com.ss.android.ugc.aweme.social.experiment;

import X.C10YQ;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@ABKey("profile_split_mate_and_follow")
/* loaded from: classes33.dex */
public final class MateAndFollowCoexistExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(679));

    public static boolean LIZ() {
        if (((Boolean) LIZ.getValue()).booleanValue() && C10YQ.LIZ()) {
            return true;
        }
        return false;
    }
}
