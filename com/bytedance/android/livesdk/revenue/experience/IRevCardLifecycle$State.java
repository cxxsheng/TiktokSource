package com.bytedance.android.livesdk.revenue.experience;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class IRevCardLifecycle$State {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IRevCardLifecycle$State[] $VALUES;
    public static final IRevCardLifecycle$State Created;
    public static final IRevCardLifecycle$State Destroyed;
    public static final IRevCardLifecycle$State EnterAnimStarted;
    public static final IRevCardLifecycle$State ExitAnimStarted;
    public static final IRevCardLifecycle$State Hidden;
    public static final IRevCardLifecycle$State Initialized;
    public static final IRevCardLifecycle$State Showed;
    public static final IRevCardLifecycle$State Started;
    public static final IRevCardLifecycle$State Stored;

    public static EnumEntries<IRevCardLifecycle$State> getEntries() {
        return $ENTRIES;
    }

    public static IRevCardLifecycle$State[] values() {
        return (IRevCardLifecycle$State[]) $VALUES.clone();
    }

    static {
        IRevCardLifecycle$State iRevCardLifecycle$State = new IRevCardLifecycle$State("Initialized", 0);
        Initialized = iRevCardLifecycle$State;
        IRevCardLifecycle$State iRevCardLifecycle$State2 = new IRevCardLifecycle$State("Created", 1);
        Created = iRevCardLifecycle$State2;
        IRevCardLifecycle$State iRevCardLifecycle$State3 = new IRevCardLifecycle$State("Stored", 2);
        Stored = iRevCardLifecycle$State3;
        IRevCardLifecycle$State iRevCardLifecycle$State4 = new IRevCardLifecycle$State("Started", 3);
        Started = iRevCardLifecycle$State4;
        IRevCardLifecycle$State iRevCardLifecycle$State5 = new IRevCardLifecycle$State("Showed", 4);
        Showed = iRevCardLifecycle$State5;
        IRevCardLifecycle$State iRevCardLifecycle$State6 = new IRevCardLifecycle$State("EnterAnimStarted", 5);
        EnterAnimStarted = iRevCardLifecycle$State6;
        IRevCardLifecycle$State iRevCardLifecycle$State7 = new IRevCardLifecycle$State("ExitAnimStarted", 6);
        ExitAnimStarted = iRevCardLifecycle$State7;
        IRevCardLifecycle$State iRevCardLifecycle$State8 = new IRevCardLifecycle$State("Hidden", 7);
        Hidden = iRevCardLifecycle$State8;
        IRevCardLifecycle$State iRevCardLifecycle$State9 = new IRevCardLifecycle$State("Destroyed", 8);
        Destroyed = iRevCardLifecycle$State9;
        IRevCardLifecycle$State[] iRevCardLifecycle$StateArr = {iRevCardLifecycle$State, iRevCardLifecycle$State2, iRevCardLifecycle$State3, iRevCardLifecycle$State4, iRevCardLifecycle$State5, iRevCardLifecycle$State6, iRevCardLifecycle$State7, iRevCardLifecycle$State8, iRevCardLifecycle$State9};
        $VALUES = iRevCardLifecycle$StateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iRevCardLifecycle$StateArr);
    }

    public static IRevCardLifecycle$State valueOf(String str) {
        return (IRevCardLifecycle$State) Enum.valueOf(IRevCardLifecycle$State.class, str);
    }

    public final boolean isAtLeast(IRevCardLifecycle$State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (compareTo(state) >= 0) {
            return true;
        }
        return false;
    }

    public IRevCardLifecycle$State(String str, int i) {
    }
}
