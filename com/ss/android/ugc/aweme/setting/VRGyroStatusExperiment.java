package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;

@ABKey("gyro_default_status")
/* loaded from: classes16.dex */
public final class VRGyroStatusExperiment {
    public static final int LIVE_VR_GYRO_STATUS_CLOSE_DEFAULT = 1;
    public static final int LIVE_VR_GYRO_STATUS_DISABLE = 2;
    public static final int LIVE_VR_GYRO_STATUS_OPEN_DEFAULT = 0;

    @Group(isDefault = true, value = "默认配置")
    public static final int VALUE = 0;
    public static final VRGyroStatusExperiment INSTANCE = new VRGyroStatusExperiment();
    public static final Lazy vrGyroStatus$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(981));

    public final int getVrGyroStatus() {
        return ((Number) vrGyroStatus$delegate.getValue()).intValue();
    }
}
