package com.bytedance.ilasdk.jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes9.dex */
public enum ILASDKError {
    kILASucc(0),
    kILAScanStateError(-1000),
    kILAScanDecodeError(-1001),
    kILAScanCVError(-1002),
    kILAScanExtraError(-1003),
    kILAAssetIdsEmpty(-1004),
    kILAModelDownloading(-1005),
    kILAModelDownloadSuccess(-1006),
    kILAModelDownloadFailure(-1007),
    kILAModelInvalidate(-1008),
    kILADBOpInvalidate(-1009),
    kILAAssetTypeUnsupport(-1010),
    kILAModelTypeInvalidate(-1011),
    kILATaskDelegateInvalidate(-1012),
    kILAInputAssetEmpty(-1013),
    kILAScanInitContextError(-1014),
    kILAScanCVDataError(-1015),
    kILAAggregateKeyAlreadyExist(-1016),
    kILADBDeleteFail(-1100),
    kILADBQueryCVResultEmpty(-1101),
    kILACBScanStop(-1200),
    kILANetworkFailed(-1400),
    kILAScanTaskCancel(-1500),
    kILAAddrDisable(-1600),
    kILAAddrMgrNull(-1601),
    kILAAPIDeprecated(-1700),
    kILAAndroidLoadSoFailed(20001),
    kILAAndroidScanNullPtr(20002),
    kILAAndroidSearchNullPtr(20003);

    public final int swigValue;

    public static class SwigNext {
        public static int next;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static ILASDKError swigToEnum(int i) {
        ILASDKError[] iLASDKErrorArr = (ILASDKError[]) ILASDKError.class.getEnumConstants();
        if (i < iLASDKErrorArr.length && i >= 0) {
            ILASDKError iLASDKError = iLASDKErrorArr[i];
            if (iLASDKError.swigValue == i) {
                return iLASDKError;
            }
        }
        for (ILASDKError iLASDKError2 : iLASDKErrorArr) {
            if (iLASDKError2.swigValue == i) {
                return iLASDKError2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(ILASDKError.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    ILASDKError() {
        int i = SwigNext.next;
        SwigNext.next = i + 1;
        this.swigValue = i;
    }

    ILASDKError(int i) {
        this.swigValue = i;
        SwigNext.next = i + 1;
    }

    ILASDKError(ILASDKError iLASDKError) {
        int i = iLASDKError.swigValue;
        this.swigValue = i;
        SwigNext.next = i + 1;
    }
}
