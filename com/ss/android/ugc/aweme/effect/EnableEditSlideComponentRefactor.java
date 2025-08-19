package com.ss.android.ugc.aweme.effect;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

@ABKey("tools_enable_editor_sideslip_panel_refactor")
/* loaded from: classes2.dex */
public final class EnableEditSlideComponentRefactor {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(CameraPositionSearchWaitTime.DEFAULT));

    public static final boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
