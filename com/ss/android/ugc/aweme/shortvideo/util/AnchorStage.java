package com.ss.android.ugc.aweme.shortvideo.util;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class AnchorStage {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AnchorStage[] $VALUES;
    public static final AnchorStage CREATE_AWEME;
    public static final AnchorStage ENTER_ALBUM;
    public static final AnchorStage EXIT_PUBLISH;
    public static final AnchorStage ON_ALBUM;
    public static final AnchorStage ON_EDIT;
    public static final AnchorStage ON_PUBLISH;
    public static final AnchorStage ON_RECORD;
    public static final AnchorStage START_EDIT;
    public static final AnchorStage START_PUBLISH;
    public static final AnchorStage START_RECORD;

    public static EnumEntries<AnchorStage> getEntries() {
        return $ENTRIES;
    }

    public static AnchorStage[] values() {
        return (AnchorStage[]) $VALUES.clone();
    }

    static {
        AnchorStage anchorStage = new AnchorStage("ENTER_ALBUM", 0);
        ENTER_ALBUM = anchorStage;
        AnchorStage anchorStage2 = new AnchorStage("ON_ALBUM", 1);
        ON_ALBUM = anchorStage2;
        AnchorStage anchorStage3 = new AnchorStage("START_RECORD", 2);
        START_RECORD = anchorStage3;
        AnchorStage anchorStage4 = new AnchorStage("ON_RECORD", 3);
        ON_RECORD = anchorStage4;
        AnchorStage anchorStage5 = new AnchorStage("START_EDIT", 4);
        START_EDIT = anchorStage5;
        AnchorStage anchorStage6 = new AnchorStage("ON_EDIT", 5);
        ON_EDIT = anchorStage6;
        AnchorStage anchorStage7 = new AnchorStage("START_PUBLISH", 6);
        START_PUBLISH = anchorStage7;
        AnchorStage anchorStage8 = new AnchorStage("ON_PUBLISH", 7);
        ON_PUBLISH = anchorStage8;
        AnchorStage anchorStage9 = new AnchorStage("EXIT_PUBLISH", 8);
        EXIT_PUBLISH = anchorStage9;
        AnchorStage anchorStage10 = new AnchorStage("CREATE_AWEME", 9);
        CREATE_AWEME = anchorStage10;
        AnchorStage[] anchorStageArr = {anchorStage, anchorStage2, anchorStage3, anchorStage4, anchorStage5, anchorStage6, anchorStage7, anchorStage8, anchorStage9, anchorStage10};
        $VALUES = anchorStageArr;
        $ENTRIES = EnumEntriesKt.enumEntries(anchorStageArr);
    }

    public static AnchorStage valueOf(String str) {
        return (AnchorStage) Enum.valueOf(AnchorStage.class, str);
    }

    public AnchorStage(String str, int i) {
    }
}
