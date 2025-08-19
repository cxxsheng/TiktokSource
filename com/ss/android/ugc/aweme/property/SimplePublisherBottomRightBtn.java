package com.ss.android.ugc.aweme.property;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;

@ABKey("simple_publisher_bottom_right_btn")
/* loaded from: classes11.dex */
public final class SimplePublisherBottomRightBtn {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(269));

    @JvmStatic
    public static final boolean LIZ() {
        if (EnableSimplePublisher.LIZLLL() && ((Boolean) LIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }
}
