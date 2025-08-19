package com.ss.android.ugc.aweme.port.internal;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes5.dex */
public interface Task<P, R> extends Runnable {
    boolean cancel();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Status {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Status[] $VALUES;
        public static final Status FINISHED;
        public static final Status INITIALED;
        public static final Status PENDING;
        public static final Status RUNNING;

        public static EnumEntries<Status> getEntries() {
            return $ENTRIES;
        }

        public static Status[] values() {
            return (Status[]) $VALUES.clone();
        }

        static {
            Status status = new Status("INITIALED", 0);
            INITIALED = status;
            Status status2 = new Status("PENDING", 1);
            PENDING = status2;
            Status status3 = new Status("RUNNING", 2);
            RUNNING = status3;
            Status status4 = new Status("FINISHED", 3);
            FINISHED = status4;
            Status[] statusArr = {status, status2, status3, status4};
            $VALUES = statusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(statusArr);
        }

        public static Status valueOf(String str) {
            return (Status) Enum.valueOf(Status.class, str);
        }

        public Status(String str, int i) {
        }
    }
}
