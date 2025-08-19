package com.ss.android.ugc.aweme.publish.feedpreview;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.Intrinsics;

@ABKey("publish_preview_feed_components_style_experiment")
/* loaded from: classes10.dex */
public final class PublishPreviewFeedComponentsStyleExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(106));

    public static boolean LIZ() {
        if (((Number) LIZ.getValue()).intValue() != 0) {
            return true;
        }
        return false;
    }

    public static Object LIZIZ(Function0 action, boolean z) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (LIZ()) {
            return action.invoke();
        }
        return null;
    }
}
