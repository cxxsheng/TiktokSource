package com.ss.android.ugc.aweme.im.business.cleanstoragepage.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes23.dex */
public final class AttachmentType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AttachmentType[] $VALUES;
    public static final AttachmentType ALL;
    public static final AttachmentType FILE;
    public static final AttachmentType IMAGE;
    public static final AttachmentType VIDEO;
    public static final AttachmentType VOICE;
    public final int value;

    public static EnumEntries<AttachmentType> getEntries() {
        return $ENTRIES;
    }

    public static AttachmentType[] values() {
        return (AttachmentType[]) $VALUES.clone();
    }

    static {
        AttachmentType attachmentType = new AttachmentType("ALL", 0, 0);
        ALL = attachmentType;
        AttachmentType attachmentType2 = new AttachmentType("IMAGE", 1, 1);
        IMAGE = attachmentType2;
        AttachmentType attachmentType3 = new AttachmentType("VIDEO", 2, 2);
        VIDEO = attachmentType3;
        AttachmentType attachmentType4 = new AttachmentType("FILE", 3, 3);
        FILE = attachmentType4;
        AttachmentType attachmentType5 = new AttachmentType("VOICE", 4, 4);
        VOICE = attachmentType5;
        AttachmentType[] attachmentTypeArr = {attachmentType, attachmentType2, attachmentType3, attachmentType4, attachmentType5};
        $VALUES = attachmentTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(attachmentTypeArr);
    }

    public static AttachmentType valueOf(String str) {
        return (AttachmentType) Enum.valueOf(AttachmentType.class, str);
    }

    public AttachmentType(String str, int i, int i2) {
        this.value = i2;
    }
}
