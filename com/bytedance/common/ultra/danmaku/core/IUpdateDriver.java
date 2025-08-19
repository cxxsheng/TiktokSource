package com.bytedance.common.ultra.danmaku.core;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes14.dex */
public interface IUpdateDriver {

    public interface Listener {

        public static final class DefaultImpls {
            public static void onIdle(Listener listener) {
            }

            public static void onResume(Listener listener) {
            }

            public static void onStart(Listener listener) {
            }

            public static void onStop(Listener listener) {
            }
        }

        void onIdle();

        void onResume();

        void onStart();

        void onStop();

        void onUpdate(long j);
    }

    void addListener(Listener listener);

    void cancelIdle();

    void idle(long j);

    boolean isIdle();

    boolean isOpen();

    void release();

    void toggle(boolean z);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes54.dex */
    public static final class DriverState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DriverState[] $VALUES;
        public static final DriverState STOP = new DriverState("STOP", 0);
        public static final DriverState RUNNING = new DriverState("RUNNING", 1);
        public static final DriverState IDLE = new DriverState("IDLE", 2);

        public static final /* synthetic */ DriverState[] $values() {
            return new DriverState[]{STOP, RUNNING, IDLE};
        }

        public static EnumEntries<DriverState> getEntries() {
            return $ENTRIES;
        }

        public static DriverState[] values() {
            return (DriverState[]) $VALUES.clone();
        }

        static {
            DriverState[] driverStateArr$values = $values();
            $VALUES = driverStateArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(driverStateArr$values);
        }

        public static DriverState valueOf(String str) {
            return (DriverState) Enum.valueOf(DriverState.class, str);
        }

        public DriverState(String str, int i) {
        }
    }
}
