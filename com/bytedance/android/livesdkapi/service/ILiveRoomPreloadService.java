package com.bytedance.android.livesdkapi.service;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes52.dex */
public interface ILiveRoomPreloadService {
    void onPreviewState(IRoom iRoom, TriggerState triggerState);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class TriggerState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ TriggerState[] $VALUES;
        public static final TriggerState FIRST_FRAME_TRIGGER;
        public static final TriggerState SELECTED_TRIGGER;
        public static final TriggerState UNSELECT_TRIGGER;

        public static EnumEntries<TriggerState> getEntries() {
            return $ENTRIES;
        }

        public static TriggerState[] values() {
            return (TriggerState[]) $VALUES.clone();
        }

        static {
            TriggerState triggerState = new TriggerState("SELECTED_TRIGGER", 0);
            SELECTED_TRIGGER = triggerState;
            TriggerState triggerState2 = new TriggerState("UNSELECT_TRIGGER", 1);
            UNSELECT_TRIGGER = triggerState2;
            TriggerState triggerState3 = new TriggerState("FIRST_FRAME_TRIGGER", 2);
            FIRST_FRAME_TRIGGER = triggerState3;
            TriggerState[] triggerStateArr = {triggerState, triggerState2, triggerState3};
            $VALUES = triggerStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(triggerStateArr);
        }

        public static TriggerState valueOf(String str) {
            return (TriggerState) Enum.valueOf(TriggerState.class, str);
        }

        public TriggerState(String str, int i) {
        }
    }
}
