package com.ss.android.ugc.aweme.lego.business.execution;

import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.scheduler.Instrumentation;
import com.ss.android.ugc.nimbleworker.scheduler.config.SchedulerDynamic;
import com.ss.android.ugc.nimbleworker.scheduler.config.SchedulerResult;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class SchedulerBalanceImpl implements SchedulerDynamic {
    public volatile int currentLevel;
    public final Lazy expiration$delegate;
    public final String id;
    public volatile double immediately;
    public final Lazy immediatelyWeightHigh$delegate;
    public final Lazy immediatelyWeightLow$delegate;
    public final Lazy immediatelyWeightNormal$delegate;
    public final Lazy max$delegate;
    public final Lazy min$delegate;
    public volatile double normalDefault;
    public final Lazy normalDefaultWeightHigh$delegate;
    public final Lazy normalDefaultWeightLow$delegate;
    public final Lazy normalDefaultWeightNormal$delegate;
    public volatile double normalHigh;
    public volatile double normalHighType0;
    public final Lazy normalHighType0WeightHigh$delegate;
    public final Lazy normalHighType0WeightLow$delegate;
    public final Lazy normalHighType0WeightNormal$delegate;
    public volatile double normalHighType1;
    public final Lazy normalHighType1WeightHigh$delegate;
    public final Lazy normalHighType1WeightLow$delegate;
    public final Lazy normalHighType1WeightNormal$delegate;
    public final Lazy normalHighWeightHigh$delegate;
    public final Lazy normalHighWeightLow$delegate;
    public final Lazy normalHighWeightNormal$delegate;
    public volatile double normalLow;
    public final Lazy normalLowWeightHigh$delegate;
    public final Lazy normalLowWeightLow$delegate;
    public final Lazy normalLowWeightNormal$delegate;
    public volatile double weight;
    public final Lazy weightHigh$delegate;
    public final Lazy weightLow$delegate;
    public final Lazy weightNormal$delegate;

    private final long getExpiration() {
        return ((Number) this.expiration$delegate.getValue()).longValue();
    }

    private final double getImmediatelyWeightHigh() {
        return ((Number) this.immediatelyWeightHigh$delegate.getValue()).doubleValue();
    }

    private final double getImmediatelyWeightLow() {
        return ((Number) this.immediatelyWeightLow$delegate.getValue()).doubleValue();
    }

    private final double getImmediatelyWeightNormal() {
        return ((Number) this.immediatelyWeightNormal$delegate.getValue()).doubleValue();
    }

    private final long getMax() {
        return ((Number) this.max$delegate.getValue()).longValue();
    }

    private final long getMin() {
        return ((Number) this.min$delegate.getValue()).longValue();
    }

    private final double getNormalDefaultWeightHigh() {
        return ((Number) this.normalDefaultWeightHigh$delegate.getValue()).doubleValue();
    }

    private final double getNormalDefaultWeightLow() {
        return ((Number) this.normalDefaultWeightLow$delegate.getValue()).doubleValue();
    }

    private final double getNormalDefaultWeightNormal() {
        return ((Number) this.normalDefaultWeightNormal$delegate.getValue()).doubleValue();
    }

    private final double getNormalHighType0WeightHigh() {
        return ((Number) this.normalHighType0WeightHigh$delegate.getValue()).doubleValue();
    }

    private final double getNormalHighType0WeightLow() {
        return ((Number) this.normalHighType0WeightLow$delegate.getValue()).doubleValue();
    }

    private final double getNormalHighType0WeightNormal() {
        return ((Number) this.normalHighType0WeightNormal$delegate.getValue()).doubleValue();
    }

    private final double getNormalHighType1WeightHigh() {
        return ((Number) this.normalHighType1WeightHigh$delegate.getValue()).doubleValue();
    }

    private final double getNormalHighType1WeightLow() {
        return ((Number) this.normalHighType1WeightLow$delegate.getValue()).doubleValue();
    }

    private final double getNormalHighType1WeightNormal() {
        return ((Number) this.normalHighType1WeightNormal$delegate.getValue()).doubleValue();
    }

    private final double getNormalHighWeightHigh() {
        return ((Number) this.normalHighWeightHigh$delegate.getValue()).doubleValue();
    }

    private final double getNormalHighWeightLow() {
        return ((Number) this.normalHighWeightLow$delegate.getValue()).doubleValue();
    }

    private final double getNormalHighWeightNormal() {
        return ((Number) this.normalHighWeightNormal$delegate.getValue()).doubleValue();
    }

    private final double getNormalLowWeightHigh() {
        return ((Number) this.normalLowWeightHigh$delegate.getValue()).doubleValue();
    }

    private final double getNormalLowWeightLow() {
        return ((Number) this.normalLowWeightLow$delegate.getValue()).doubleValue();
    }

    private final double getNormalLowWeightNormal() {
        return ((Number) this.normalLowWeightNormal$delegate.getValue()).doubleValue();
    }

    private final double getWeightHigh() {
        return ((Number) this.weightHigh$delegate.getValue()).doubleValue();
    }

    private final double getWeightLow() {
        return ((Number) this.weightLow$delegate.getValue()).doubleValue();
    }

    private final double getWeightNormal() {
        return ((Number) this.weightNormal$delegate.getValue()).doubleValue();
    }

    public SchedulerBalanceImpl(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.id = id;
        this.immediatelyWeightHigh$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 178));
        this.immediatelyWeightNormal$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 180));
        this.immediatelyWeightLow$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 179));
        this.normalHighWeightHigh$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 192));
        this.normalHighWeightNormal$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 194));
        this.normalHighWeightLow$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 193));
        this.normalHighType1WeightHigh$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 189));
        this.normalHighType1WeightNormal$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 191));
        this.normalHighType1WeightLow$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, BuildConfig.VERSION_CODE));
        this.normalHighType0WeightHigh$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 186));
        this.normalHighType0WeightNormal$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 188));
        this.normalHighType0WeightLow$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 187));
        this.normalDefaultWeightHigh$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 183));
        this.normalDefaultWeightNormal$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 185));
        this.normalDefaultWeightLow$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 184));
        this.normalLowWeightHigh$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 195));
        this.normalLowWeightNormal$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 197));
        this.normalLowWeightLow$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 196));
        this.weightHigh$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 198));
        this.weightNormal$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, CameraPositionSearchWaitTime.DEFAULT));
        this.weightLow$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 199));
        this.min$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 182));
        this.max$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 181));
        this.expiration$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 177));
        this.currentLevel = UserPublishActiveness.INVALID_VALUE;
    }

    @Override // com.ss.android.ugc.nimbleworker.scheduler.config.SchedulerDynamic
    public void transform(long j, SchedulerResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (j < 0) {
            return;
        }
        int runningLevel = EnvInstrumentation.INSTANCE.getRunningLevel();
        if (this.currentLevel != runningLevel) {
            this.currentLevel = runningLevel;
            if (runningLevel != -1) {
                if (runningLevel != 0) {
                    if (runningLevel == 1) {
                        this.immediately = getImmediatelyWeightLow();
                        this.normalHigh = getNormalHighWeightLow();
                        this.normalHighType1 = getNormalHighType1WeightLow();
                        this.normalHighType0 = getNormalHighType0WeightLow();
                        this.normalDefault = getNormalDefaultWeightLow();
                        this.normalLow = getNormalLowWeightLow();
                        this.weight = getWeightLow();
                    }
                } else {
                    this.immediately = getImmediatelyWeightNormal();
                    this.normalHigh = getNormalHighWeightNormal();
                    this.normalHighType1 = getNormalHighType1WeightNormal();
                    this.normalHighType0 = getNormalHighType0WeightNormal();
                    this.normalDefault = getNormalDefaultWeightNormal();
                    this.normalLow = getNormalLowWeightNormal();
                    this.weight = getWeightNormal();
                }
            } else {
                this.immediately = getImmediatelyWeightHigh();
                this.normalHigh = getNormalHighWeightHigh();
                this.normalHighType1 = getNormalHighType1WeightHigh();
                this.normalHighType0 = getNormalHighType0WeightHigh();
                this.normalDefault = getNormalDefaultWeightHigh();
                this.normalLow = getNormalLowWeightHigh();
                this.weight = getWeightHigh();
            }
        }
        result.interval = Math.min(getMin() + ((long) ((Instrumentation.get().getCost(ScheduleType.IMMEDIATELY) * this.immediately) + (Instrumentation.get().getCost(ScheduleType.NORMAL_HIGH) * this.normalHigh) + (Instrumentation.get().getCost(ScheduleType.NORMAL_HIGH_TYPE_1) * this.normalHighType1) + (Instrumentation.get().getCost(ScheduleType.NORMAL_HIGH_TYPE_0) * this.normalHighType0) + (Instrumentation.get().getCost(ScheduleType.NORMAL_DEFAULT) * this.normalDefault) + (Instrumentation.get().getCost(ScheduleType.NORMAL_LOW) * this.normalLow) + (j * this.weight))), getMax());
        result.expiration = getExpiration();
    }
}
