package com.ss.android.ugc.aweme.swipe;

import android.view.MotionEvent;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes20.dex */
public interface ISwipeBackListener {
    void LIZ(SwipeState swipeState);

    boolean LIZIZ(MotionEvent motionEvent);

    void LIZJ(float f);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class SwipeState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SwipeState[] $VALUES;
        public static final SwipeState DRAGGING;
        public static final SwipeState FINISHED;
        public static final SwipeState IDLE;
        public static final SwipeState SETTLING_TO_CANCEL;
        public static final SwipeState SETTLING_TO_FINISH;
        public static final SwipeState START;

        public static EnumEntries<SwipeState> getEntries() {
            return $ENTRIES;
        }

        public static SwipeState[] values() {
            return (SwipeState[]) $VALUES.clone();
        }

        static {
            SwipeState swipeState = new SwipeState("IDLE", 0);
            IDLE = swipeState;
            SwipeState swipeState2 = new SwipeState("START", 1);
            START = swipeState2;
            SwipeState swipeState3 = new SwipeState("DRAGGING", 2);
            DRAGGING = swipeState3;
            SwipeState swipeState4 = new SwipeState("SETTLING_TO_CANCEL", 3);
            SETTLING_TO_CANCEL = swipeState4;
            SwipeState swipeState5 = new SwipeState("SETTLING_TO_FINISH", 4);
            SETTLING_TO_FINISH = swipeState5;
            SwipeState swipeState6 = new SwipeState("FINISHED", 5);
            FINISHED = swipeState6;
            SwipeState[] swipeStateArr = {swipeState, swipeState2, swipeState3, swipeState4, swipeState5, swipeState6};
            $VALUES = swipeStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(swipeStateArr);
        }

        public static SwipeState valueOf(String str) {
            return (SwipeState) Enum.valueOf(SwipeState.class, str);
        }

        public SwipeState(String str, int i) {
        }
    }
}
