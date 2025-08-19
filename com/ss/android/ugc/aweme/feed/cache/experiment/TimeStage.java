package com.ss.android.ugc.aweme.feed.cache.experiment;

import X.C393201Xz;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Calendar;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes13.dex */
public final class TimeStage {
    public final float flowRatio;
    public final int migrateRange;
    public final String timeRange;
    public final String updateStrategy;

    private Object[] getObjects() {
        return new Object[]{this.timeRange, Float.valueOf(this.flowRatio), Integer.valueOf(this.migrateRange), this.updateStrategy};
    }

    public final TimeStage copy(String timeRange, float f, int i, String updateStrategy) {
        Intrinsics.checkNotNullParameter(timeRange, "timeRange");
        Intrinsics.checkNotNullParameter(updateStrategy, "updateStrategy");
        return new TimeStage(timeRange, f, i, updateStrategy);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TimeStage) {
            return CheckNpe.checkEqual(((TimeStage) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("TimeStage:%s,%s,%s,%s", getObjects());
    }

    public final float getFlowRatio() {
        return this.flowRatio;
    }

    public final int getMigrateRange() {
        return this.migrateRange;
    }

    public final String getTimeRange() {
        return this.timeRange;
    }

    public final String getUpdateStrategy() {
        return this.updateStrategy;
    }

    public final long nextStageTime() throws NumberFormatException {
        Calendar calendar = Calendar.getInstance();
        Intrinsics.checkNotNullExpressionValue(calendar, "getInstance(...)");
        int i = calendar.get(11);
        int i2 = calendar.get(12);
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) StringsKt__StringsKt.split$default((CharSequence) this.timeRange, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SERVER}, false, 0, 6, (Object) null).get(1), new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null);
        return (((Integer.parseInt((String) listSplit$default.get(0)) - i) * 60) + (Integer.parseInt((String) listSplit$default.get(1)) - i2) + 60 + RangesKt___RangesKt.random(new IntRange(0, this.migrateRange * 60), Random.Default)) * 1000;
    }

    public final boolean isCurrent(int i, int i2) {
        return C393201Xz.LIZ(i, i2, this.timeRange);
    }

    public TimeStage(String timeRange, float f, int i, String updateStrategy) {
        Intrinsics.checkNotNullParameter(timeRange, "timeRange");
        Intrinsics.checkNotNullParameter(updateStrategy, "updateStrategy");
        this.timeRange = timeRange;
        this.flowRatio = f;
        this.migrateRange = i;
        this.updateStrategy = updateStrategy;
    }
}
