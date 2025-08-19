package com.ss.android.ugc.aweme.effect;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.vcloud.vctrace.BuildConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;

@ABKey("tools_enable_record_sideslip_panel_refactor")
/* loaded from: classes9.dex */
public final class EnableRecordSlideComponentRefactor {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(BuildConfig.VERSION_CODE));

    public static final boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
