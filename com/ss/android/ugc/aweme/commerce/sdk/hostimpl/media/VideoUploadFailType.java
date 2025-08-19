package com.ss.android.ugc.aweme.commerce.sdk.hostimpl.media;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class VideoUploadFailType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VideoUploadFailType[] $VALUES;
    public static final VideoUploadFailType AFTER_UPLOAD_JSON_EXCEPTION;
    public static final VideoUploadFailType UPLOAD_EXCEPTION;
    public static final VideoUploadFailType UPLOAD_FAIL;
    public final String type;

    public static EnumEntries<VideoUploadFailType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static VideoUploadFailType[] values() {
        return (VideoUploadFailType[]) $VALUES.clone();
    }

    static {
        VideoUploadFailType videoUploadFailType = new VideoUploadFailType("UPLOAD_EXCEPTION", 0, "upload_exception");
        UPLOAD_EXCEPTION = videoUploadFailType;
        VideoUploadFailType videoUploadFailType2 = new VideoUploadFailType("UPLOAD_FAIL", 1, "upload_fail");
        UPLOAD_FAIL = videoUploadFailType2;
        VideoUploadFailType videoUploadFailType3 = new VideoUploadFailType("AFTER_UPLOAD_JSON_EXCEPTION", 2, "after_upload_json_exception");
        AFTER_UPLOAD_JSON_EXCEPTION = videoUploadFailType3;
        VideoUploadFailType[] videoUploadFailTypeArr = {videoUploadFailType, videoUploadFailType2, videoUploadFailType3};
        $VALUES = videoUploadFailTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(videoUploadFailTypeArr);
    }

    public static VideoUploadFailType valueOf(String str) {
        return (VideoUploadFailType) Enum.valueOf(VideoUploadFailType.class, str);
    }

    public VideoUploadFailType(String str, int i, String str2) {
        this.type = str2;
    }
}
