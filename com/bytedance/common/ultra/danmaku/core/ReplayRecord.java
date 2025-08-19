package com.bytedance.common.ultra.danmaku.core;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class ReplayRecord {
    public static final int $stable = 8;
    public final Function2<Integer, Long, Long> calculator;
    public long delayDuration;
    public final int startValue;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.startValue), this.calculator, Long.valueOf(this.delayDuration)};
    }

    public final ReplayRecord copy(int i, Function2<? super Integer, ? super Long, Long> calculator, long j) {
        Intrinsics.checkNotNullParameter(calculator, "calculator");
        return new ReplayRecord(i, calculator, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ReplayRecord) {
            return CheckNpe.checkEqual(((ReplayRecord) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ReplayRecord:%s,%s,%s", getObjects());
    }

    public final Function2<Integer, Long, Long> getCalculator() {
        return this.calculator;
    }

    public final long getDelayDuration() {
        return this.delayDuration;
    }

    public final int getStartValue() {
        return this.startValue;
    }

    public final void setDelayDuration(long j) {
        this.delayDuration = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ReplayRecord(int i, Function2<? super Integer, ? super Long, Long> calculator, long j) {
        Intrinsics.checkNotNullParameter(calculator, "calculator");
        this.startValue = i;
        this.calculator = calculator;
        this.delayDuration = j;
    }
}
