package com.ss.ugc.android.cachalot.core.async;

import X.C892560Yt9;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes15.dex */
public final class Mode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Mode[] $VALUES;
    public static final C892560Yt9 Companion;
    public static final Mode NO_PRELOAD;
    public static final Mode ON_ASYNC_THREAD;
    public static final Mode ON_MAIN_THREAD;

    public static EnumEntries<Mode> getEntries() {
        return $ENTRIES;
    }

    @JvmStatic
    public static final Mode valueOff(String str) {
        Companion.getClass();
        return C892560Yt9.LIZ(str);
    }

    public static Mode[] values() {
        return (Mode[]) $VALUES.clone();
    }

    static {
        Mode mode = new Mode("ON_MAIN_THREAD", 0);
        ON_MAIN_THREAD = mode;
        Mode mode2 = new Mode("ON_ASYNC_THREAD", 1);
        ON_ASYNC_THREAD = mode2;
        Mode mode3 = new Mode("NO_PRELOAD", 2);
        NO_PRELOAD = mode3;
        Mode[] modeArr = {mode, mode2, mode3};
        $VALUES = modeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(modeArr);
        Companion = new C892560Yt9();
    }

    public static Mode valueOf(String str) {
        return (Mode) Enum.valueOf(Mode.class, str);
    }

    public Mode(String str, int i) {
    }
}
