package com.ss.android.ugc.aweme.im.service.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class IMBottomOperationType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IMBottomOperationType[] $VALUES;
    public static final IMBottomOperationType CHANGE_PICTURE_AGAIN;
    public static final IMBottomOperationType REPLY;
    public static final IMBottomOperationType VIDEO_PUBLISH;

    public static EnumEntries<IMBottomOperationType> getEntries() {
        return $ENTRIES;
    }

    public static IMBottomOperationType[] values() {
        return (IMBottomOperationType[]) $VALUES.clone();
    }

    static {
        IMBottomOperationType iMBottomOperationType = new IMBottomOperationType("REPLY", 0);
        REPLY = iMBottomOperationType;
        IMBottomOperationType iMBottomOperationType2 = new IMBottomOperationType("VIDEO_PUBLISH", 1);
        VIDEO_PUBLISH = iMBottomOperationType2;
        IMBottomOperationType iMBottomOperationType3 = new IMBottomOperationType("CHANGE_PICTURE_AGAIN", 2);
        CHANGE_PICTURE_AGAIN = iMBottomOperationType3;
        IMBottomOperationType[] iMBottomOperationTypeArr = {iMBottomOperationType, iMBottomOperationType2, iMBottomOperationType3};
        $VALUES = iMBottomOperationTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iMBottomOperationTypeArr);
    }

    public static IMBottomOperationType valueOf(String str) {
        return (IMBottomOperationType) Enum.valueOf(IMBottomOperationType.class, str);
    }

    public IMBottomOperationType(String str, int i) {
    }
}
