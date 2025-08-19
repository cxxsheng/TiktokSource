package com.ss.android.ugc.aweme.publish.feedpreview;

import X.C0S9H;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.publish.PublishPageAnimation;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;

@ABKey("publish_preview_page_animation_experiment")
/* loaded from: classes10.dex */
public final class PublishPreviewPageAnimationExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(107));

    @JvmStatic
    public static final PublishPageAnimation LIZ() {
        if (((Boolean) LIZ.getValue()).booleanValue()) {
            return C0S9H.LIZJ();
        }
        return null;
    }
}
