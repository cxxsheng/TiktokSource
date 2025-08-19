package com.ss.android.ugc.aweme.commerce.sdk.hostimpl.media;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class ImageUploadFailType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ImageUploadFailType[] $VALUES;
    public static final ImageUploadFailType FILE_PATH_EMPTY;
    public static final ImageUploadFailType INPUT_STREAM_EMPTY;
    public static final ImageUploadFailType INPUT_STREAM_EXCEPTION;
    public static final ImageUploadFailType UNKNOWN_ERROR;
    public static final ImageUploadFailType UPLOAD_EXCEPTION;
    public static final ImageUploadFailType UPLOAD_FAIL_LENGTH_EXCEPTION;
    public static final ImageUploadFailType UPLOAD_IMAGEX_FAIL;
    public static final ImageUploadFailType UPLOAD_RESULT_JSON_ERROR;
    public static final ImageUploadFailType UPLOAD_SDK_INNER_ERROR;
    public final String type;

    public static EnumEntries<ImageUploadFailType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static ImageUploadFailType[] values() {
        return (ImageUploadFailType[]) $VALUES.clone();
    }

    static {
        ImageUploadFailType imageUploadFailType = new ImageUploadFailType("FILE_PATH_EMPTY", 0, "file_path_empty");
        FILE_PATH_EMPTY = imageUploadFailType;
        ImageUploadFailType imageUploadFailType2 = new ImageUploadFailType("INPUT_STREAM_EMPTY", 1, "input_stream_empty");
        INPUT_STREAM_EMPTY = imageUploadFailType2;
        ImageUploadFailType imageUploadFailType3 = new ImageUploadFailType("INPUT_STREAM_EXCEPTION", 2, "input_stream_exception");
        INPUT_STREAM_EXCEPTION = imageUploadFailType3;
        ImageUploadFailType imageUploadFailType4 = new ImageUploadFailType("UPLOAD_EXCEPTION", 3, "upload_exception");
        UPLOAD_EXCEPTION = imageUploadFailType4;
        ImageUploadFailType imageUploadFailType5 = new ImageUploadFailType("UPLOAD_FAIL_LENGTH_EXCEPTION", 4, "upload_fail_length_exception");
        UPLOAD_FAIL_LENGTH_EXCEPTION = imageUploadFailType5;
        ImageUploadFailType imageUploadFailType6 = new ImageUploadFailType("UPLOAD_SDK_INNER_ERROR", 5, "upload_sdk_inner_error");
        UPLOAD_SDK_INNER_ERROR = imageUploadFailType6;
        ImageUploadFailType imageUploadFailType7 = new ImageUploadFailType("UPLOAD_RESULT_JSON_ERROR", 6, "upload_result_json_error");
        UPLOAD_RESULT_JSON_ERROR = imageUploadFailType7;
        ImageUploadFailType imageUploadFailType8 = new ImageUploadFailType("UPLOAD_IMAGEX_FAIL", 7, "upload_imagex_error");
        UPLOAD_IMAGEX_FAIL = imageUploadFailType8;
        ImageUploadFailType imageUploadFailType9 = new ImageUploadFailType("UNKNOWN_ERROR", 8, "unknown_error");
        UNKNOWN_ERROR = imageUploadFailType9;
        ImageUploadFailType[] imageUploadFailTypeArr = {imageUploadFailType, imageUploadFailType2, imageUploadFailType3, imageUploadFailType4, imageUploadFailType5, imageUploadFailType6, imageUploadFailType7, imageUploadFailType8, imageUploadFailType9};
        $VALUES = imageUploadFailTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(imageUploadFailTypeArr);
    }

    public static ImageUploadFailType valueOf(String str) {
        return (ImageUploadFailType) Enum.valueOf(ImageUploadFailType.class, str);
    }

    public ImageUploadFailType(String str, int i, String str2) {
        this.type = str2;
    }
}
