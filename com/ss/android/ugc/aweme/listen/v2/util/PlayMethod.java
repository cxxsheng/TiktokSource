package com.ss.android.ugc.aweme.listen.v2.util;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes36.dex */
public final class PlayMethod {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PlayMethod[] $VALUES;
    public static final PlayMethod AUTO;
    public static final PlayMethod CLICK;
    public static final PlayMethod COLD_START;
    public static final PlayMethod COMPILATION_AUTO;
    public static final PlayMethod COMPILATION_SLIDE_LEFT;
    public static final PlayMethod COMPILATION_SLIDE_RIGHT;
    public static final PlayMethod DEFAULT;
    public static final PlayMethod DEVICE_NEXT;
    public static final PlayMethod DEVICE_PREVIOUS;
    public static final PlayMethod NOTIFICATION_NEXT;
    public static final PlayMethod NOTIFICATION_PREVIOUS;
    public static final PlayMethod RESTORE;
    public static final PlayMethod SLIDE;
    public static final PlayMethod SLIDE_DOWN;
    public static final PlayMethod SLIDE_UP;
    public final String desc;
    public final String method;

    public static EnumEntries<PlayMethod> getEntries() {
        return $ENTRIES;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getMethod() {
        return this.method;
    }

    public static PlayMethod[] values() {
        return (PlayMethod[]) $VALUES.clone();
    }

    static {
        PlayMethod playMethod = new PlayMethod("DEFAULT", 0, "default", "default");
        DEFAULT = playMethod;
        PlayMethod playMethod2 = new PlayMethod("AUTO", 1, "auto", "auto_next");
        AUTO = playMethod2;
        PlayMethod playMethod3 = new PlayMethod("RESTORE", 2, "auto", "restore");
        RESTORE = playMethod3;
        PlayMethod playMethod4 = new PlayMethod("COMPILATION_AUTO", 3, "auto", "auto_next");
        COMPILATION_AUTO = playMethod4;
        PlayMethod playMethod5 = new PlayMethod("SLIDE", 4, "slide", "slide");
        SLIDE = playMethod5;
        PlayMethod playMethod6 = new PlayMethod("SLIDE_UP", 5, "slide", "slide_up");
        SLIDE_UP = playMethod6;
        PlayMethod playMethod7 = new PlayMethod("SLIDE_DOWN", 6, "slide", "slide_down");
        SLIDE_DOWN = playMethod7;
        PlayMethod playMethod8 = new PlayMethod("CLICK", 7, "click", "click");
        CLICK = playMethod8;
        PlayMethod playMethod9 = new PlayMethod("NOTIFICATION_PREVIOUS", 8, "click", "slide_up");
        NOTIFICATION_PREVIOUS = playMethod9;
        PlayMethod playMethod10 = new PlayMethod("NOTIFICATION_NEXT", 9, "click", "slide_down");
        NOTIFICATION_NEXT = playMethod10;
        PlayMethod playMethod11 = new PlayMethod("DEVICE_PREVIOUS", 10, "click", "slide_up");
        DEVICE_PREVIOUS = playMethod11;
        PlayMethod playMethod12 = new PlayMethod("DEVICE_NEXT", 11, "click", "slide_down");
        DEVICE_NEXT = playMethod12;
        PlayMethod playMethod13 = new PlayMethod("COMPILATION_SLIDE_LEFT", 12, "slide", "slide_left");
        COMPILATION_SLIDE_LEFT = playMethod13;
        PlayMethod playMethod14 = new PlayMethod("COMPILATION_SLIDE_RIGHT", 13, "slide", "slide_right");
        COMPILATION_SLIDE_RIGHT = playMethod14;
        PlayMethod playMethod15 = new PlayMethod("COLD_START", 14, "default", "cold_start");
        COLD_START = playMethod15;
        PlayMethod[] playMethodArr = {playMethod, playMethod2, playMethod3, playMethod4, playMethod5, playMethod6, playMethod7, playMethod8, playMethod9, playMethod10, playMethod11, playMethod12, playMethod13, playMethod14, playMethod15};
        $VALUES = playMethodArr;
        $ENTRIES = EnumEntriesKt.enumEntries(playMethodArr);
    }

    public static PlayMethod valueOf(String str) {
        return (PlayMethod) Enum.valueOf(PlayMethod.class, str);
    }

    public PlayMethod(String str, int i, String str2, String str3) {
        this.desc = str2;
        this.method = str3;
    }
}
