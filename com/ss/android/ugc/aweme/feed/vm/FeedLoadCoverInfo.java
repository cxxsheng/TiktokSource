package com.ss.android.ugc.aweme.feed.vm;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class FeedLoadCoverInfo {
    public static final FeedLoadCoverInfo LIZJ = new FeedLoadCoverInfo(null, State.DEFAULT);
    public final String LIZ;
    public final State LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeedLoadCoverInfo)) {
            return false;
        }
        FeedLoadCoverInfo feedLoadCoverInfo = (FeedLoadCoverInfo) obj;
        return Intrinsics.areEqual(this.LIZ, feedLoadCoverInfo.LIZ) && this.LIZIZ == feedLoadCoverInfo.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedLoadCoverInfo(aid=");
        sb.append(this.LIZ);
        sb.append(", state=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class State {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ State[] $VALUES;
        public static final State DEFAULT;
        public static final State SHOW;
        public static final State START_LOAD;

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        static {
            State state = new State("DEFAULT", 0);
            DEFAULT = state;
            State state2 = new State("START_LOAD", 1);
            START_LOAD = state2;
            State state3 = new State("SHOW", 2);
            SHOW = state3;
            State[] stateArr = {state, state2, state3};
            $VALUES = stateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(stateArr);
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public State(String str, int i) {
        }
    }

    public FeedLoadCoverInfo(String str, State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.LIZ = str;
        this.LIZIZ = state;
    }
}
