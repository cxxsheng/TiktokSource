package com.bytedance.common.ultra.danmaku.features;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes54.dex */
public interface IDanmakuPlayback extends IDanmakuFeature {
    Object pause(Continuation<? super Unit> continuation);

    Object prepare(Continuation<? super Unit> continuation);

    Object reStart(Continuation<? super Unit> continuation);

    Object resume(Continuation<? super Unit> continuation);

    Object seek(long j, Continuation<? super Unit> continuation);

    Object speed(float f, Continuation<? super Unit> continuation);

    Object start(long j, Continuation<? super Unit> continuation);

    Object stop(Continuation<? super Unit> continuation);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes14.dex */
    public static final class State {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ State[] $VALUES;
        public static final State Init = new State("Init", 0);
        public static final State Prepared = new State("Prepared", 1);
        public static final State Started = new State("Started", 2);
        public static final State Paused = new State("Paused", 3);

        public static final /* synthetic */ State[] $values() {
            return new State[]{Init, Prepared, Started, Paused};
        }

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        static {
            State[] stateArr$values = $values();
            $VALUES = stateArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(stateArr$values);
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public State(String str, int i) {
        }
    }
}
