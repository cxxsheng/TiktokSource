package com.ss.android.ugc.gamora.recorder.aigc;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class AIGCUploadMethod {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AIGCUploadMethod[] $VALUES;
    public static final AIGCUploadMethod ALBUM;
    public static final AIGCUploadMethod CLICK_RECORD_BUTTON;
    public static final AIGCUploadMethod CLICK_SCREEN;
    public static final AIGCUploadMethod FAST_ALBUM;
    public final String value;

    public static EnumEntries<AIGCUploadMethod> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static AIGCUploadMethod[] values() {
        return (AIGCUploadMethod[]) $VALUES.clone();
    }

    static {
        AIGCUploadMethod aIGCUploadMethod = new AIGCUploadMethod("ALBUM", 0, "album");
        ALBUM = aIGCUploadMethod;
        AIGCUploadMethod aIGCUploadMethod2 = new AIGCUploadMethod("FAST_ALBUM", 1, "fast_album");
        FAST_ALBUM = aIGCUploadMethod2;
        AIGCUploadMethod aIGCUploadMethod3 = new AIGCUploadMethod("CLICK_SCREEN", 2, "click_screen");
        CLICK_SCREEN = aIGCUploadMethod3;
        AIGCUploadMethod aIGCUploadMethod4 = new AIGCUploadMethod("CLICK_RECORD_BUTTON", 3, "click_record_button");
        CLICK_RECORD_BUTTON = aIGCUploadMethod4;
        AIGCUploadMethod[] aIGCUploadMethodArr = {aIGCUploadMethod, aIGCUploadMethod2, aIGCUploadMethod3, aIGCUploadMethod4};
        $VALUES = aIGCUploadMethodArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aIGCUploadMethodArr);
    }

    public static AIGCUploadMethod valueOf(String str) {
        return (AIGCUploadMethod) Enum.valueOf(AIGCUploadMethod.class, str);
    }

    public AIGCUploadMethod(String str, int i, String str2) {
        this.value = str2;
    }
}
