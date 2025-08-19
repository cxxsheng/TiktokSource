package com.ss.android.ugc.aweme.singlecreation;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class SCreationPageTag {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SCreationPageTag[] $VALUES;
    public static final SCreationPageTag EDIT;
    public static final SCreationPageTag PUBLISH;
    public static final SCreationPageTag RECORD;
    public static final SCreationPageTag TEXT;
    public final int tag;
    public final String tagName;

    public static EnumEntries<SCreationPageTag> getEntries() {
        return $ENTRIES;
    }

    public final int getTag() {
        return this.tag;
    }

    public final String getTagName() {
        return this.tagName;
    }

    public static SCreationPageTag[] values() {
        return (SCreationPageTag[]) $VALUES.clone();
    }

    static {
        SCreationPageTag sCreationPageTag = new SCreationPageTag("RECORD", 0, 0, "creation_record");
        RECORD = sCreationPageTag;
        SCreationPageTag sCreationPageTag2 = new SCreationPageTag("EDIT", 1, 1, "creation_edit");
        EDIT = sCreationPageTag2;
        SCreationPageTag sCreationPageTag3 = new SCreationPageTag("PUBLISH", 2, 2, "creation_publish");
        PUBLISH = sCreationPageTag3;
        SCreationPageTag sCreationPageTag4 = new SCreationPageTag("TEXT", 3, 3, "creation_text");
        TEXT = sCreationPageTag4;
        SCreationPageTag[] sCreationPageTagArr = {sCreationPageTag, sCreationPageTag2, sCreationPageTag3, sCreationPageTag4};
        $VALUES = sCreationPageTagArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sCreationPageTagArr);
    }

    public static SCreationPageTag valueOf(String str) {
        return (SCreationPageTag) Enum.valueOf(SCreationPageTag.class, str);
    }

    public SCreationPageTag(String str, int i, int i2, String str2) {
        this.tag = i2;
        this.tagName = str2;
    }
}
