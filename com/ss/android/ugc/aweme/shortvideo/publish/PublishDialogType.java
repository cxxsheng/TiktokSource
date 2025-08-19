package com.ss.android.ugc.aweme.shortvideo.publish;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class PublishDialogType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PublishDialogType[] $VALUES;
    public static final PublishDialogType POST_FREQUENCY_LIMIT_DIALOG;
    public static final PublishDialogType PRIVACY_DIALOG;
    public static final PublishDialogType SENSITIVE_TITLE_DIALOG;
    public final int priority;

    public static EnumEntries<PublishDialogType> getEntries() {
        return $ENTRIES;
    }

    public final int getPriority() {
        return this.priority;
    }

    public static PublishDialogType[] values() {
        return (PublishDialogType[]) $VALUES.clone();
    }

    static {
        PublishDialogType publishDialogType = new PublishDialogType("PRIVACY_DIALOG", 0, 2);
        PRIVACY_DIALOG = publishDialogType;
        PublishDialogType publishDialogType2 = new PublishDialogType("POST_FREQUENCY_LIMIT_DIALOG", 1, 2);
        POST_FREQUENCY_LIMIT_DIALOG = publishDialogType2;
        PublishDialogType publishDialogType3 = new PublishDialogType("SENSITIVE_TITLE_DIALOG", 2, 1);
        SENSITIVE_TITLE_DIALOG = publishDialogType3;
        PublishDialogType[] publishDialogTypeArr = {publishDialogType, publishDialogType2, publishDialogType3};
        $VALUES = publishDialogTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(publishDialogTypeArr);
    }

    public static PublishDialogType valueOf(String str) {
        return (PublishDialogType) Enum.valueOf(PublishDialogType.class, str);
    }

    public PublishDialogType(String str, int i, int i2) {
        this.priority = i2;
    }
}
