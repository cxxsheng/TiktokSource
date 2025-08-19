package com.ss.android.ugc.nimbleworker;

import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.nimbleworker.experiment.NimbleWorkerExperiment;

/* loaded from: classes21.dex */
public enum ScheduleType {
    IMMEDIATELY(0),
    NORMAL_HIGH(1),
    NORMAL_HIGH_TYPE_1(64),
    NORMAL_HIGH_TYPE_0(96),
    NORMAL_DEFAULT(128),
    NORMAL_LOW(BalanceExecutionNormalLow.ID),
    REMOTE_IO_LACK_DEFAULT(192);

    public final int level;

    public int getLevel() {
        return this.level;
    }

    public static class ScheduleTypeCache {
        public static final ScheduleType[] cache = ScheduleType.values();

        public static ScheduleType[] values() {
            if (NimbleWorkerExperiment.enableEnumCache) {
                return cache;
            }
            return ScheduleType.values();
        }
    }

    ScheduleType(int i) {
        this.level = i;
    }
}
