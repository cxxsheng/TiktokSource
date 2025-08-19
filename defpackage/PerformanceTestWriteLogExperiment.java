package defpackage;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;

@ABKey("creative_video_performance_test_write_log_enabled")
/* loaded from: classes9.dex */
public final class PerformanceTestWriteLogExperiment {

    @Group(isDefault = true, value = "性能测试写入log测试开关：关")
    public static final boolean CLOSE = false;

    @Group("性能测试写入log测试开关：开")
    public static final boolean OPEN = true;
    public static final PerformanceTestWriteLogExperiment INSTANCE = new PerformanceTestWriteLogExperiment();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(0));

    @JvmStatic
    public static final boolean enabled() {
        return INSTANCE.getValue();
    }

    private final boolean getValue() {
        return ((Boolean) value$delegate.getValue()).booleanValue();
    }
}
