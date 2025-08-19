package com.ss.android.ugc.aweme.commerce_challenge_impl.duet;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ChallengeTaskDuetSelectEvent {
    public final SelectState LIZ;
    public final Producer LIZIZ;
    public final int LIZJ;
    public final float LIZLLL;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Producer {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Producer[] $VALUES;
        public static final Producer ICON_LIST;
        public static final Producer MAIN_DUET;

        public static EnumEntries<Producer> getEntries() {
            return $ENTRIES;
        }

        public static Producer[] values() {
            return (Producer[]) $VALUES.clone();
        }

        static {
            Producer producer = new Producer("MAIN_DUET", 0);
            MAIN_DUET = producer;
            Producer producer2 = new Producer("ICON_LIST", 1);
            ICON_LIST = producer2;
            Producer[] producerArr = {producer, producer2};
            $VALUES = producerArr;
            $ENTRIES = EnumEntriesKt.enumEntries(producerArr);
        }

        public static Producer valueOf(String str) {
            return (Producer) Enum.valueOf(Producer.class, str);
        }

        public Producer(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class SelectState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SelectState[] $VALUES;
        public static final SelectState SCROLL;
        public static final SelectState START;

        public static EnumEntries<SelectState> getEntries() {
            return $ENTRIES;
        }

        public static SelectState[] values() {
            return (SelectState[]) $VALUES.clone();
        }

        static {
            SelectState selectState = new SelectState("START", 0);
            START = selectState;
            SelectState selectState2 = new SelectState("SCROLL", 1);
            SCROLL = selectState2;
            SelectState[] selectStateArr = {selectState, selectState2};
            $VALUES = selectStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(selectStateArr);
        }

        public static SelectState valueOf(String str) {
            return (SelectState) Enum.valueOf(SelectState.class, str);
        }

        public SelectState(String str, int i) {
        }
    }

    public ChallengeTaskDuetSelectEvent(SelectState state, Producer producer, int i, float f) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(producer, "producer");
        this.LIZ = state;
        this.LIZIZ = producer;
        this.LIZJ = i;
        this.LIZLLL = f;
    }
}
