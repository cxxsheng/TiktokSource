package com.bytedance.ies.im.core.exp;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.im.core.abtest.DiskCleanAndRetryConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@ABKey("im_sdk_disk_full_opt")
/* loaded from: classes13.dex */
public final class IMSDKDiskCleanABExperiment {
    public static final IMSDKDiskCleanABExperiment INSTANCE = new IMSDKDiskCleanABExperiment();

    @Group(isDefault = true, value = "默认为线上状态")
    public static final DiskCleanAndRetryConfig DEFAULT = new DiskCleanAndRetryConfig(0, false);

    @Group(isDefault = false, value = "开启磁盘清理优化")
    public static final DiskCleanAndRetryConfig ENABLE = new DiskCleanAndRetryConfig(10, true);
    public static final Lazy config$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(122));

    public final DiskCleanAndRetryConfig getConfig() {
        return (DiskCleanAndRetryConfig) config$delegate.getValue();
    }

    public final int getMaxRetryCount() {
        return getConfig().LIZIZ();
    }

    public final boolean isEnable() {
        return getConfig().LIZ();
    }
}
