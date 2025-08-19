package com.bytedance.ies.ugc.aweme.classroom.uploader.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class UploadFileType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UploadFileType[] $VALUES;
    public static final UploadFileType IMAGE;
    public static final UploadFileType VIDEO;

    public static EnumEntries<UploadFileType> getEntries() {
        return $ENTRIES;
    }

    public static UploadFileType[] values() {
        return (UploadFileType[]) $VALUES.clone();
    }

    static {
        UploadFileType uploadFileType = new UploadFileType("IMAGE", 0);
        IMAGE = uploadFileType;
        UploadFileType uploadFileType2 = new UploadFileType("VIDEO", 1);
        VIDEO = uploadFileType2;
        UploadFileType[] uploadFileTypeArr = {uploadFileType, uploadFileType2};
        $VALUES = uploadFileTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(uploadFileTypeArr);
    }

    public static UploadFileType valueOf(String str) {
        return (UploadFileType) Enum.valueOf(UploadFileType.class, str);
    }

    public UploadFileType(String str, int i) {
    }
}
