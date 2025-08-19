package com.ss.android.ugc.aweme.dsp.bridge.image.picker;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class JSBImageResultCode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ JSBImageResultCode[] $VALUES;
    public static final JSBImageResultCode ACTIVITY_INVALID;
    public static final JSBImageResultCode CANCEL;
    public static final JSBImageResultCode CANNOT_LISTEN_RESULT;
    public static final JSBImageResultCode CROP_AREA_ERROR;
    public static final JSBImageResultCode CROP_READ_EXCEPTION;
    public static final JSBImageResultCode CROP_RESULT_EXCEPTION;
    public static final JSBImageResultCode FILE_EXCEPTION;
    public static final JSBImageResultCode FILE_NOT_FOUND;
    public static final JSBImageResultCode FILE_TOO_LARGE;
    public static final JSBImageResultCode IMAGE_SELECTION_FAILED;
    public static final JSBImageResultCode IMAGE_SIZE_TOO_SMALL;
    public static final JSBImageResultCode IMAGE_TOO_LARGE;
    public static final JSBImageResultCode INTERNAL_PARAMS_ERROR;
    public static final JSBImageResultCode NETWORK_EXCEPTION;
    public static final JSBImageResultCode NOT_LOGIN;
    public static final JSBImageResultCode NO_EXTERNAL_STORAGE;
    public static final JSBImageResultCode OPEN_GALLERY_FAILED;
    public static final JSBImageResultCode PERMISSON_DENIED;
    public static final JSBImageResultCode SUCCESS;
    public static final JSBImageResultCode UNKNOWN_ERROR;
    public static final JSBImageResultCode UNSUPPORT_FORMAT;
    public static final JSBImageResultCode UPLOAD_TIMEOUT;
    public final String msg;
    public final String toastMsg;
    public final int value;

    public static EnumEntries<JSBImageResultCode> getEntries() {
        return $ENTRIES;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final String getToastMsg() {
        return this.toastMsg;
    }

    public final int getValue() {
        return this.value;
    }

    public static JSBImageResultCode[] values() {
        return (JSBImageResultCode[]) $VALUES.clone();
    }

    static {
        JSBImageResultCode jSBImageResultCode = new JSBImageResultCode("PERMISSON_DENIED", 0, 2, "permission denied", null);
        PERMISSON_DENIED = jSBImageResultCode;
        JSBImageResultCode jSBImageResultCode2 = new JSBImageResultCode("CANCEL", 1, 2, "user cancel", null);
        CANCEL = jSBImageResultCode2;
        JSBImageResultCode jSBImageResultCode3 = new JSBImageResultCode("SUCCESS", 2, 1, "success", null);
        SUCCESS = jSBImageResultCode3;
        JSBImageResultCode jSBImageResultCode4 = new JSBImageResultCode("UNKNOWN_ERROR", 3, 0, "unknown error", null);
        UNKNOWN_ERROR = jSBImageResultCode4;
        JSBImageResultCode jSBImageResultCode5 = new JSBImageResultCode("NOT_LOGIN", 4, 0, "not login", null);
        NOT_LOGIN = jSBImageResultCode5;
        JSBImageResultCode jSBImageResultCode6 = new JSBImageResultCode("UPLOAD_TIMEOUT", 5, 0, "upload_timeout", null);
        UPLOAD_TIMEOUT = jSBImageResultCode6;
        JSBImageResultCode jSBImageResultCode7 = new JSBImageResultCode("IMAGE_SELECTION_FAILED", 6, 0, "image selection failed", null);
        IMAGE_SELECTION_FAILED = jSBImageResultCode7;
        JSBImageResultCode jSBImageResultCode8 = new JSBImageResultCode("NO_EXTERNAL_STORAGE", 7, 0, "no external storage", null);
        NO_EXTERNAL_STORAGE = jSBImageResultCode8;
        JSBImageResultCode jSBImageResultCode9 = new JSBImageResultCode("OPEN_GALLERY_FAILED", 8, 0, "open gallery failed", null);
        OPEN_GALLERY_FAILED = jSBImageResultCode9;
        JSBImageResultCode jSBImageResultCode10 = new JSBImageResultCode("FILE_EXCEPTION", 9, 0, "file exception", null);
        FILE_EXCEPTION = jSBImageResultCode10;
        JSBImageResultCode jSBImageResultCode11 = new JSBImageResultCode("FILE_NOT_FOUND", 10, 0, "file not found", null);
        FILE_NOT_FOUND = jSBImageResultCode11;
        JSBImageResultCode jSBImageResultCode12 = new JSBImageResultCode("INTERNAL_PARAMS_ERROR", 11, 0, "internal params error", null);
        INTERNAL_PARAMS_ERROR = jSBImageResultCode12;
        JSBImageResultCode jSBImageResultCode13 = new JSBImageResultCode("NETWORK_EXCEPTION", 12, 0, "network exception", null);
        NETWORK_EXCEPTION = jSBImageResultCode13;
        JSBImageResultCode jSBImageResultCode14 = new JSBImageResultCode("ACTIVITY_INVALID", 13, 0, "activity invalid", null);
        ACTIVITY_INVALID = jSBImageResultCode14;
        JSBImageResultCode jSBImageResultCode15 = new JSBImageResultCode("CANNOT_LISTEN_RESULT", 14, 0, "cannot listen result", null);
        CANNOT_LISTEN_RESULT = jSBImageResultCode15;
        JSBImageResultCode jSBImageResultCode16 = new JSBImageResultCode("IMAGE_SIZE_TOO_SMALL", 15, -3, "image size is too small", "裁剪后图片尺寸过小，请重试");
        IMAGE_SIZE_TOO_SMALL = jSBImageResultCode16;
        JSBImageResultCode jSBImageResultCode17 = new JSBImageResultCode("FILE_TOO_LARGE", 16, -4, "image file is too large", "裁剪后文件过大，请重试");
        FILE_TOO_LARGE = jSBImageResultCode17;
        JSBImageResultCode jSBImageResultCode18 = new JSBImageResultCode("UNSUPPORT_FORMAT", 17, -5, "unsupport_image_format", null);
        UNSUPPORT_FORMAT = jSBImageResultCode18;
        JSBImageResultCode jSBImageResultCode19 = new JSBImageResultCode("IMAGE_TOO_LARGE", 18, -6, "too large image", null);
        IMAGE_TOO_LARGE = jSBImageResultCode19;
        JSBImageResultCode jSBImageResultCode20 = new JSBImageResultCode("CROP_AREA_ERROR", 19, 100, "crop area error", "裁剪区域错误，请重试");
        CROP_AREA_ERROR = jSBImageResultCode20;
        JSBImageResultCode jSBImageResultCode21 = new JSBImageResultCode("CROP_READ_EXCEPTION", 20, 100, "original image read exception", "图片读取失败，请重试");
        CROP_READ_EXCEPTION = jSBImageResultCode21;
        JSBImageResultCode jSBImageResultCode22 = new JSBImageResultCode("CROP_RESULT_EXCEPTION", 21, 100, "crop exception", "裁剪失败，请重试");
        CROP_RESULT_EXCEPTION = jSBImageResultCode22;
        JSBImageResultCode[] jSBImageResultCodeArr = {jSBImageResultCode, jSBImageResultCode2, jSBImageResultCode3, jSBImageResultCode4, jSBImageResultCode5, jSBImageResultCode6, jSBImageResultCode7, jSBImageResultCode8, jSBImageResultCode9, jSBImageResultCode10, jSBImageResultCode11, jSBImageResultCode12, jSBImageResultCode13, jSBImageResultCode14, jSBImageResultCode15, jSBImageResultCode16, jSBImageResultCode17, jSBImageResultCode18, jSBImageResultCode19, jSBImageResultCode20, jSBImageResultCode21, jSBImageResultCode22};
        $VALUES = jSBImageResultCodeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(jSBImageResultCodeArr);
    }

    public static JSBImageResultCode valueOf(String str) {
        return (JSBImageResultCode) Enum.valueOf(JSBImageResultCode.class, str);
    }

    public JSBImageResultCode(String str, int i, int i2, String str2, String str3) {
        this.value = i2;
        this.msg = str2;
        this.toastMsg = str3;
    }
}
