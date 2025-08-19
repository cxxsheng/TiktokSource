package com.ss.android.ugc.aweme.tools.infini.flow;

import com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt;
import kotlin.jvm.internal.ALambdaS110S1000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ImShootEditFlowControlKt {
    public static final void LIZ(String callbackTag) {
        Intrinsics.checkNotNullParameter(callbackTag, "callbackTag");
        ThreadUtilsKt.runOnMainThread(new ALambdaS110S1000000_12(callbackTag, 8));
    }
}
