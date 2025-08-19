package com.ss.android.ugc.aweme.inspire.model;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

@ABKey("tool_record_inspire_vimo_template_use_preset")
/* loaded from: classes2.dex */
public final class RecordInspireVimoTemplateUsePreset {
    public static final RecordInspireVimoTemplateUsePreset INSTANCE = new RecordInspireVimoTemplateUsePreset();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(312));

    public final boolean isEnable() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
