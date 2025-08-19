package com.ss.android.ugc.aweme.dislike;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class HandleVideoMethod {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ HandleVideoMethod[] $VALUES;
    public static final HandleVideoMethod NONE;
    public static final HandleVideoMethod PLAY_NEXT;
    public static final HandleVideoMethod RM_AND_PLAY_NEXT;

    public static EnumEntries<HandleVideoMethod> getEntries() {
        return $ENTRIES;
    }

    public static HandleVideoMethod[] values() {
        return (HandleVideoMethod[]) $VALUES.clone();
    }

    static {
        HandleVideoMethod handleVideoMethod = new HandleVideoMethod("RM_AND_PLAY_NEXT", 0);
        RM_AND_PLAY_NEXT = handleVideoMethod;
        HandleVideoMethod handleVideoMethod2 = new HandleVideoMethod("PLAY_NEXT", 1);
        PLAY_NEXT = handleVideoMethod2;
        HandleVideoMethod handleVideoMethod3 = new HandleVideoMethod("NONE", 2);
        NONE = handleVideoMethod3;
        HandleVideoMethod[] handleVideoMethodArr = {handleVideoMethod, handleVideoMethod2, handleVideoMethod3};
        $VALUES = handleVideoMethodArr;
        $ENTRIES = EnumEntriesKt.enumEntries(handleVideoMethodArr);
    }

    public static HandleVideoMethod valueOf(String str) {
        return (HandleVideoMethod) Enum.valueOf(HandleVideoMethod.class, str);
    }

    public HandleVideoMethod(String str, int i) {
    }
}
