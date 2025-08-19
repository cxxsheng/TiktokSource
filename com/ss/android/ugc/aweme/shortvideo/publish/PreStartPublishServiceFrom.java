package com.ss.android.ugc.aweme.shortvideo.publish;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class PreStartPublishServiceFrom {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PreStartPublishServiceFrom[] $VALUES;
    public static final PreStartPublishServiceFrom EDIT_PAGE;
    public static final PreStartPublishServiceFrom NOT_START;
    public static final PreStartPublishServiceFrom PUBLISH_PAGE;

    public static EnumEntries<PreStartPublishServiceFrom> getEntries() {
        return $ENTRIES;
    }

    public static PreStartPublishServiceFrom[] values() {
        return (PreStartPublishServiceFrom[]) $VALUES.clone();
    }

    static {
        PreStartPublishServiceFrom preStartPublishServiceFrom = new PreStartPublishServiceFrom("EDIT_PAGE", 0);
        EDIT_PAGE = preStartPublishServiceFrom;
        PreStartPublishServiceFrom preStartPublishServiceFrom2 = new PreStartPublishServiceFrom("PUBLISH_PAGE", 1);
        PUBLISH_PAGE = preStartPublishServiceFrom2;
        PreStartPublishServiceFrom preStartPublishServiceFrom3 = new PreStartPublishServiceFrom("NOT_START", 2);
        NOT_START = preStartPublishServiceFrom3;
        PreStartPublishServiceFrom[] preStartPublishServiceFromArr = {preStartPublishServiceFrom, preStartPublishServiceFrom2, preStartPublishServiceFrom3};
        $VALUES = preStartPublishServiceFromArr;
        $ENTRIES = EnumEntriesKt.enumEntries(preStartPublishServiceFromArr);
    }

    public static PreStartPublishServiceFrom valueOf(String str) {
        return (PreStartPublishServiceFrom) Enum.valueOf(PreStartPublishServiceFrom.class, str);
    }

    public PreStartPublishServiceFrom(String str, int i) {
    }
}
