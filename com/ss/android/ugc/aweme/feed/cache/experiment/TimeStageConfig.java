package com.ss.android.ugc.aweme.feed.cache.experiment;

import X.C393201Xz;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class TimeStageConfig {
    public final List<String> frontFetchState;
    public final List<TimeStage> stage;

    public final TimeStageConfig copy(List<TimeStage> list, List<String> list2) {
        return new TimeStageConfig(list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TimeStageConfig)) {
            return false;
        }
        TimeStageConfig timeStageConfig = (TimeStageConfig) obj;
        return Intrinsics.areEqual(this.stage, timeStageConfig.stage) && Intrinsics.areEqual(this.frontFetchState, timeStageConfig.frontFetchState);
    }

    public int hashCode() {
        List<TimeStage> list = this.stage;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.frontFetchState;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TimeStageConfig(stage=");
        sb.append(this.stage);
        sb.append(", frontFetchState=");
        sb.append(this.frontFetchState);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getFrontFetchState() {
        return this.frontFetchState;
    }

    public final List<TimeStage> getStage() {
        return this.stage;
    }

    public TimeStageConfig() {
        this(null, null);
    }

    public final boolean isSupportFrontFetch() {
        List<String> list = this.frontFetchState;
        if (list == null || list.isEmpty()) {
            return false;
        }
        Calendar calendar = Calendar.getInstance();
        Intrinsics.checkNotNullExpressionValue(calendar, "getInstance(...)");
        int i = calendar.get(11);
        int i2 = calendar.get(12);
        List<String> list2 = this.frontFetchState;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            if (C393201Xz.LIZ(i, i2, (String) it.next())) {
                return true;
            }
        }
        return false;
    }

    public TimeStageConfig(List<TimeStage> list, List<String> list2) {
        this.stage = list;
        this.frontFetchState = list2;
    }
}
