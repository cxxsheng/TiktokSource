package com.ss.android.ugc.aweme.shortvideo;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;

@ABKey("tool_disable_button_after_click")
/* loaded from: classes11.dex */
public final class EditButtonClickDisable {
    public static final Lazy LIZ;

    public static final boolean getEnable() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }

    static {
        new EditButtonClickDisable();
        LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(387));
    }
}
