package com.bytedance.ies.nle.editor_jni;

import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes13.dex */
public enum NLEModelExporterErrorCode {
    SUCCESS(0),
    TOP_GATEWAY_ERROR(1),
    NETWORK_ERROR(2),
    INVALID_MODEL(10001),
    INVALID_RESOURCE(BuildConfig.VERSION_CODE),
    INVALID_NETWORKCLIENT(10003),
    REQUEST_TIMEOUT(10004),
    COMPILE_NOT_FINISHED(20001),
    COMPILE_FAIL(20002);

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static NLEModelExporterErrorCode swigToEnum(int i) {
        NLEModelExporterErrorCode[] nLEModelExporterErrorCodeArr = (NLEModelExporterErrorCode[]) NLEModelExporterErrorCode.class.getEnumConstants();
        if (i < nLEModelExporterErrorCodeArr.length && i >= 0) {
            NLEModelExporterErrorCode nLEModelExporterErrorCode = nLEModelExporterErrorCodeArr[i];
            if (nLEModelExporterErrorCode.swigValue == i) {
                return nLEModelExporterErrorCode;
            }
        }
        for (NLEModelExporterErrorCode nLEModelExporterErrorCode2 : nLEModelExporterErrorCodeArr) {
            if (nLEModelExporterErrorCode2.swigValue == i) {
                return nLEModelExporterErrorCode2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NLEModelExporterErrorCode.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NLEModelExporterErrorCode() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    NLEModelExporterErrorCode(NLEModelExporterErrorCode nLEModelExporterErrorCode) {
        int i = nLEModelExporterErrorCode.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    NLEModelExporterErrorCode(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
