package com.ss.android.ugc.aweme.comment.commentinputmanager;

import X.C1049860dJl;
import X.C1690690tzM;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.AFLambdaS437S0000000_24;

/* loaded from: classes18.dex */
public final class DanmakuMarkHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(73));

    @JvmStatic
    public static final void LIZ() {
        LIZJ(AFLambdaS437S0000000_24.get$arr$(1));
    }

    @JvmStatic
    public static final C1049860dJl LIZIZ() {
        LIZJ(AFLambdaS437S0000000_24.get$arr$(2));
        return (C1049860dJl) LIZ.getValue();
    }

    public static void LIZJ(Function2 function2) {
        long duration = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getDuration();
        if (duration > 0) {
            long currentPosition = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition();
            function2.invoke(Long.valueOf(currentPosition), Float.valueOf(((currentPosition * 1.0f) / duration) + ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJIILJJIL()));
            return;
        }
        function2.invoke(0L, Float.valueOf(0.0f));
    }
}
