package com.ss.android.ugc.aweme.shortvideo;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;

@ABKey("tool_disable_button_after_click_time")
/* loaded from: classes11.dex */
public final class EditButtonClickDisableTime {
    public static final Lazy LIZ;

    public static final int getTime() {
        return ((Number) LIZ.getValue()).intValue();
    }

    static {
        new EditButtonClickDisableTime();
        LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(388));
    }
}
