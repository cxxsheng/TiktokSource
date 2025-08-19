package com.ss.android.ugc.aweme.port.in.common;

import com.byted.mgl.merge.local.BuildConfig;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class DetectError {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DetectError[] $VALUES;
    public static final DetectError ALGORITHM_JSON_CONFIG_EMPTY;
    public static final DetectError DETECT_CONFIG_PARAMS_ERROR;
    public static final DetectError DETECT_EXCEPTION;
    public static final DetectError DOWNLOAD_ALG_EFFECT_FAILED;
    public static final DetectError DOWNLOAD_ALG_MODELS_FAILED;
    public static final DetectError INPUT_IMAGE_EMPTY;
    public static final DetectError OUTPUT_NODE_EMPTY;
    public final int code;
    public final String msg;

    public static EnumEntries<DetectError> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public final String getMsg() {
        return this.msg;
    }

    public static DetectError[] values() {
        return (DetectError[]) $VALUES.clone();
    }

    static {
        DetectError detectError = new DetectError("INPUT_IMAGE_EMPTY", 0, 10000, "the input image list is empty");
        INPUT_IMAGE_EMPTY = detectError;
        DetectError detectError2 = new DetectError("DETECT_CONFIG_PARAMS_ERROR", 1, 10001, "detect config params error");
        DETECT_CONFIG_PARAMS_ERROR = detectError2;
        DetectError detectError3 = new DetectError("DOWNLOAD_ALG_EFFECT_FAILED", 2, BuildConfig.VERSION_CODE, "downloadAlgEffect failed");
        DOWNLOAD_ALG_EFFECT_FAILED = detectError3;
        DetectError detectError4 = new DetectError("DOWNLOAD_ALG_MODELS_FAILED", 3, 10003, "downloadAlgModels failed");
        DOWNLOAD_ALG_MODELS_FAILED = detectError4;
        DetectError detectError5 = new DetectError("ALGORITHM_JSON_CONFIG_EMPTY", 4, 10004, "algJsonConfig is empty");
        ALGORITHM_JSON_CONFIG_EMPTY = detectError5;
        DetectError detectError6 = new DetectError("OUTPUT_NODE_EMPTY", 5, 10005, "output node is empty");
        OUTPUT_NODE_EMPTY = detectError6;
        DetectError detectError7 = new DetectError("DETECT_EXCEPTION", 6, 10006, "detect exception");
        DETECT_EXCEPTION = detectError7;
        DetectError[] detectErrorArr = {detectError, detectError2, detectError3, detectError4, detectError5, detectError6, detectError7};
        $VALUES = detectErrorArr;
        $ENTRIES = EnumEntriesKt.enumEntries(detectErrorArr);
    }

    public static DetectError valueOf(String str) {
        return (DetectError) Enum.valueOf(DetectError.class, str);
    }

    public DetectError(String str, int i, int i2, String str2) {
        this.code = i2;
        this.msg = str2;
    }
}
