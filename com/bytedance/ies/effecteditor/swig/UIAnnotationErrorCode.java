package com.bytedance.ies.effecteditor.swig;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;

/* loaded from: classes47.dex */
public enum UIAnnotationErrorCode {
    UIAnnotationErrorCode_None(0),
    UIAnnotationErrorCode_NullPtr(1),
    UIAnnotationErrorCode_NoEffect(2),
    UIAnnotationErrorCode_NotFound(4),
    UIAnnotationErrorCode_ReadFailed(8),
    UIAnnotationErrorCode_ParseFailed(16),
    UIAnnotationErrorCode_SavePathFault(32),
    UIAnnotationErrorCode_MakeTempPathFailed(64),
    UIAnnotationErrorCode_EffectExportFailed(128),
    UIAnnotationErrorCode_EffectExportTimeout(256),
    UIAnnotationErrorCode_DumpFailed(512),
    UIAnnotationErrorCode_WriteFailed(1024),
    UIAnnotationErrorCode_ZipFailed(2048),
    UIAnnotationErrorCode_RemoveTempPathFailed(4096),
    UIAnnotationErrorCode_RenameZipFileFailed(8192),
    UIAnnotationErrorCode_AssetsSaveFailed(16384),
    UIAnnotationErrorCode_UpdateValueFault(32768),
    UIAnnotationErrorCode_UpdateTimeout(LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP);

    public final int swigValue;

    public static class SwigNext {
        public static int next;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static UIAnnotationErrorCode swigToEnum(int i) {
        UIAnnotationErrorCode[] uIAnnotationErrorCodeArr = (UIAnnotationErrorCode[]) UIAnnotationErrorCode.class.getEnumConstants();
        if (i < uIAnnotationErrorCodeArr.length && i >= 0) {
            UIAnnotationErrorCode uIAnnotationErrorCode = uIAnnotationErrorCodeArr[i];
            if (uIAnnotationErrorCode.swigValue == i) {
                return uIAnnotationErrorCode;
            }
        }
        for (UIAnnotationErrorCode uIAnnotationErrorCode2 : uIAnnotationErrorCodeArr) {
            if (uIAnnotationErrorCode2.swigValue == i) {
                return uIAnnotationErrorCode2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(UIAnnotationErrorCode.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    UIAnnotationErrorCode() {
        int i = SwigNext.next;
        SwigNext.next = i + 1;
        this.swigValue = i;
    }

    UIAnnotationErrorCode(int i) {
        this.swigValue = i;
        SwigNext.next = i + 1;
    }

    UIAnnotationErrorCode(UIAnnotationErrorCode uIAnnotationErrorCode) {
        int i = uIAnnotationErrorCode.swigValue;
        this.swigValue = i;
        SwigNext.next = i + 1;
    }
}
