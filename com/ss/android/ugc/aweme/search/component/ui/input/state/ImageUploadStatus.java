package com.ss.android.ugc.aweme.search.component.ui.input.state;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class ImageUploadStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ImageUploadStatus[] $VALUES;
    public static final ImageUploadStatus FAILED;
    public static final ImageUploadStatus NORMAL;
    public static final ImageUploadStatus UPLOADING;

    public static EnumEntries<ImageUploadStatus> getEntries() {
        return $ENTRIES;
    }

    public static ImageUploadStatus[] values() {
        return (ImageUploadStatus[]) $VALUES.clone();
    }

    static {
        ImageUploadStatus imageUploadStatus = new ImageUploadStatus("UPLOADING", 0);
        UPLOADING = imageUploadStatus;
        ImageUploadStatus imageUploadStatus2 = new ImageUploadStatus("NORMAL", 1);
        NORMAL = imageUploadStatus2;
        ImageUploadStatus imageUploadStatus3 = new ImageUploadStatus("FAILED", 2);
        FAILED = imageUploadStatus3;
        ImageUploadStatus[] imageUploadStatusArr = {imageUploadStatus, imageUploadStatus2, imageUploadStatus3};
        $VALUES = imageUploadStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(imageUploadStatusArr);
    }

    public static ImageUploadStatus valueOf(String str) {
        return (ImageUploadStatus) Enum.valueOf(ImageUploadStatus.class, str);
    }

    public ImageUploadStatus(String str, int i) {
    }
}
