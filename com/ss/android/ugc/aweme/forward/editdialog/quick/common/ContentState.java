package com.ss.android.ugc.aweme.forward.editdialog.quick.common;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes44.dex */
public final class ContentState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ContentState[] $VALUES;
    public static final ContentState EMOJI;
    public static final ContentState KEYBOARD;
    public static final ContentState NOTHING;

    public static EnumEntries<ContentState> getEntries() {
        return $ENTRIES;
    }

    public static ContentState[] values() {
        return (ContentState[]) $VALUES.clone();
    }

    static {
        ContentState contentState = new ContentState("NOTHING", 0);
        NOTHING = contentState;
        ContentState contentState2 = new ContentState("EMOJI", 1);
        EMOJI = contentState2;
        ContentState contentState3 = new ContentState("KEYBOARD", 2);
        KEYBOARD = contentState3;
        ContentState[] contentStateArr = {contentState, contentState2, contentState3};
        $VALUES = contentStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(contentStateArr);
    }

    public static ContentState valueOf(String str) {
        return (ContentState) Enum.valueOf(ContentState.class, str);
    }

    public ContentState(String str, int i) {
    }
}
