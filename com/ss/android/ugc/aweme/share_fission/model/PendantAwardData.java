package com.ss.android.ugc.aweme.share_fission.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PendantAwardData {
    public final TaskStatus LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final boolean LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PendantAwardData) {
            return CheckNpe.checkEqual(((PendantAwardData) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PendantAwardData:%s,%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class TaskStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ TaskStatus[] $VALUES;
        public static final TaskStatus DOING;
        public static final TaskStatus DONE;

        public static EnumEntries<TaskStatus> getEntries() {
            return $ENTRIES;
        }

        public static TaskStatus[] values() {
            return (TaskStatus[]) $VALUES.clone();
        }

        static {
            TaskStatus taskStatus = new TaskStatus("DOING", 0);
            DOING = taskStatus;
            TaskStatus taskStatus2 = new TaskStatus("DONE", 1);
            DONE = taskStatus2;
            TaskStatus[] taskStatusArr = {taskStatus, taskStatus2};
            $VALUES = taskStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(taskStatusArr);
        }

        public static TaskStatus valueOf(String str) {
            return (TaskStatus) Enum.valueOf(TaskStatus.class, str);
        }

        public TaskStatus(String str, int i) {
        }
    }

    public PendantAwardData() {
        this(TaskStatus.DOING, 0, 0, 0, false);
    }

    public PendantAwardData(TaskStatus taskStatus, int i, int i2, int i3, boolean z) {
        Intrinsics.checkNotNullParameter(taskStatus, "taskStatus");
        this.LIZ = taskStatus;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = z;
    }
}
