package com.ss.android.ugc.aweme.account.utils;

import androidx.fragment.app.Fragment;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class HubbleLoginUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(49));

    /* JADX WARN: Type inference failed for: r0v3, types: [T, kotlin.Unit] */
    public static void LIZ(Fragment fragment, String tag) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(tag, "tag");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }
}
