package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;

@ABKey("dyeh_ai_real_camera_full_speed_record_config")
/* loaded from: classes9.dex */
public final class RecordAIGCEffectSpeedRecordConfig {
    public static final RecordAIGCEffectSpeedRecordConfig INSTANCE = new RecordAIGCEffectSpeedRecordConfig();

    /* renamed from: default, reason: not valid java name */
    @Group(isDefault = true, value = "default")
    public static final SpeedRecordConfig f64default = new SpeedRecordConfig();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(452));

    public final SpeedRecordConfig getDefault() {
        return f64default;
    }

    public final SpeedRecordConfig getValue() {
        return (SpeedRecordConfig) value$delegate.getValue();
    }
}
