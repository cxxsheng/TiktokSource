package com.ss.android.ugc.aweme.familiar.notice;

import X.C1024190ceM;
import X.InterfaceC793350UxW;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes13.dex */
public final class FamiliarDotNoticeSettingManager {
    public static final FamiliarDotNoticeSettingManager LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final C1024190ceM LIZJ;
    public static final AtomicInteger LIZLLL;
    public static final CopyOnWriteArrayList<InterfaceC793350UxW> LJ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class State {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ State[] $VALUES;
        public static final State CLOSE;
        public static final State OPEN;
        public final int value;

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        static {
            State state = new State("OPEN", 0, 1);
            OPEN = state;
            State state2 = new State("CLOSE", 1, 0);
            CLOSE = state2;
            State[] stateArr = {state, state2};
            $VALUES = stateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(stateArr);
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public State(String str, int i, int i2) {
            this.value = i2;
        }
    }

    public final boolean LIZ() {
        if (LIZJ.LIZ(this, LIZIZ[0]) != State.OPEN.getValue()) {
            return false;
        }
        return true;
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(FamiliarDotNoticeSettingManager.class, "familiarNoticeSwitch", "getFamiliarNoticeSwitch()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        LIZIZ = new KProperty[]{mutablePropertyReference1Impl};
        LIZ = new FamiliarDotNoticeSettingManager();
        LIZJ = new C1024190ceM(8, "dot_notice_setting", "familiar_unread_dot_notice_settings_keva", true);
        LIZLLL = new AtomicInteger(0);
        LJ = new CopyOnWriteArrayList<>();
    }
}
