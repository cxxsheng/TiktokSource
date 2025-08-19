package com.ss.android.ugc.aweme.comment.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class CameraCommentContentType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CameraCommentContentType[] $VALUES;
    public static final CameraCommentContentType TYPE_SINGLE_IMAGE;
    public static final CameraCommentContentType TYPE_SINGLE_VIDEO;

    public static EnumEntries<CameraCommentContentType> getEntries() {
        return $ENTRIES;
    }

    public static CameraCommentContentType[] values() {
        return (CameraCommentContentType[]) $VALUES.clone();
    }

    static {
        CameraCommentContentType cameraCommentContentType = new CameraCommentContentType("TYPE_SINGLE_VIDEO", 0);
        TYPE_SINGLE_VIDEO = cameraCommentContentType;
        CameraCommentContentType cameraCommentContentType2 = new CameraCommentContentType("TYPE_SINGLE_IMAGE", 1);
        TYPE_SINGLE_IMAGE = cameraCommentContentType2;
        CameraCommentContentType[] cameraCommentContentTypeArr = {cameraCommentContentType, cameraCommentContentType2};
        $VALUES = cameraCommentContentTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cameraCommentContentTypeArr);
    }

    public static CameraCommentContentType valueOf(String str) {
        return (CameraCommentContentType) Enum.valueOf(CameraCommentContentType.class, str);
    }

    public CameraCommentContentType(String str, int i) {
    }
}
