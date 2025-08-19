package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide.model;

import X.C14EZ;
import X.C20274214En;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class AwemeFeedTabGuideModel {
    public final String LIZ;
    public C14EZ LIZIZ;
    public C20274214En LIZJ;
    public AwemeStatistics LIZLLL;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class State {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ State[] $VALUES;
        public static final State AFTER_CHECK;
        public static final State AFTER_SHOW;
        public static final State CHECKING;
        public static final State DEFAULT;
        public static final State SHOWING;

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        static {
            State state = new State("DEFAULT", 0);
            DEFAULT = state;
            State state2 = new State("CHECKING", 1);
            CHECKING = state2;
            State state3 = new State("AFTER_CHECK", 2);
            AFTER_CHECK = state3;
            State state4 = new State("SHOWING", 3);
            SHOWING = state4;
            State state5 = new State("AFTER_SHOW", 4);
            AFTER_SHOW = state5;
            State[] stateArr = {state, state2, state3, state4, state5};
            $VALUES = stateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(stateArr);
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public State(String str, int i) {
        }
    }

    public AwemeFeedTabGuideModel(String awemeId, String enterFrom) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = awemeId;
    }
}
