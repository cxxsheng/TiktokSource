package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class ILAMaterialSDK implements ILAMaterialSDKConstants {
    public static void ReleaseScan() {
        ILAMaterialSDKJNI.ReleaseScan();
    }

    public static StringVector DBTableIndex() {
        return new StringVector(ILAMaterialSDKJNI.DBTableIndex(), true);
    }

    public static StringVector DBTableList() {
        return new StringVector(ILAMaterialSDKJNI.DBTableList(), true);
    }

    public static StringVector DBViewMomentDataAddColumn() {
        return new StringVector(ILAMaterialSDKJNI.DBViewMomentDataAddColumn(), true);
    }

    public static void ILAUpdateLoggerDelegate(LoggerDelegate loggerDelegate) {
        ILAMaterialSDKJNI.ILAUpdateLoggerDelegate(LoggerDelegate.getCPtr(loggerDelegate), loggerDelegate);
    }

    public static void ITMUpdateLoggerDelegate(LoggerDelegate loggerDelegate) {
        ILAMaterialSDKJNI.ITMUpdateLoggerDelegate(LoggerDelegate.getCPtr(loggerDelegate), loggerDelegate);
    }

    public static void UpdateABSettingDelegate(ABSettingDelegate aBSettingDelegate) {
        ILAMaterialSDKJNI.UpdateABSettingDelegate(ABSettingDelegate.getCPtr(aBSettingDelegate), aBSettingDelegate);
    }

    public static void UpdateMonitorDelegate(MonitorDelegate monitorDelegate) {
        ILAMaterialSDKJNI.UpdateMonitorDelegate(MonitorDelegate.getCPtr(monitorDelegate), monitorDelegate);
    }

    public static void UpdateTeaDelegate(TeaDelegate teaDelegate) {
        ILAMaterialSDKJNI.UpdateTeaDelegate(TeaDelegate.getCPtr(teaDelegate), teaDelegate);
    }

    public static String DBPath(BaseConfig baseConfig) {
        return ILAMaterialSDKJNI.DBPath(BaseConfig.getCPtr(baseConfig), baseConfig);
    }

    public static ImageSize CalculateResolution(ImageSize imageSize, ImageSize imageSize2) {
        return new ImageSize(ILAMaterialSDKJNI.CalculateResolution(ImageSize.getCPtr(imageSize), imageSize, ImageSize.getCPtr(imageSize2), imageSize2), true);
    }

    public static ITMScan ITMCreateScan(BaseConfig baseConfig, ModelDelegate modelDelegate) {
        long jITMCreateScan__SWIG_1 = ILAMaterialSDKJNI.ITMCreateScan__SWIG_1(BaseConfig.getCPtr(baseConfig), baseConfig, ModelDelegate.getCPtr(modelDelegate), modelDelegate);
        if (jITMCreateScan__SWIG_1 == 0) {
            return null;
        }
        return new ITMScan(jITMCreateScan__SWIG_1, true);
    }

    public static void ITMHandleOriginScanResultInBeauty(ScanResultVector scanResultVector, StringStringMap stringStringMap, HandleScanResult handleScanResult) {
        ILAMaterialSDKJNI.ITMHandleOriginScanResultInBeauty(ScanResultVector.getCPtr(scanResultVector), scanResultVector, StringStringMap.getCPtr(stringStringMap), stringStringMap, HandleScanResult.getCPtr(handleScanResult), handleScanResult);
    }

    public static void ITMHandleOriginScanResultInPixe(ScanResultVector scanResultVector, StringStringMap stringStringMap, HandleScanResult handleScanResult) {
        ILAMaterialSDKJNI.ITMHandleOriginScanResultInPixe(ScanResultVector.getCPtr(scanResultVector), scanResultVector, StringStringMap.getCPtr(stringStringMap), stringStringMap, HandleScanResult.getCPtr(handleScanResult), handleScanResult);
    }

    public static ITMScan ITMCreateScan(BaseConfig baseConfig, ModelDelegate modelDelegate, SWIGTYPE_p_std__shared_ptrT_ILASDK__DBMgr_t sWIGTYPE_p_std__shared_ptrT_ILASDK__DBMgr_t) {
        long jITMCreateScan__SWIG_0 = ILAMaterialSDKJNI.ITMCreateScan__SWIG_0(BaseConfig.getCPtr(baseConfig), baseConfig, ModelDelegate.getCPtr(modelDelegate), modelDelegate, SWIGTYPE_p_std__shared_ptrT_ILASDK__DBMgr_t.getCPtr(sWIGTYPE_p_std__shared_ptrT_ILASDK__DBMgr_t));
        if (jITMCreateScan__SWIG_0 == 0) {
            return null;
        }
        return new ITMScan(jITMCreateScan__SWIG_0, true);
    }

    public static HandleScanResult ITMHandleOriginScanResult(ScanResultVector scanResultVector, ScanScene scanScene, StringStringMap stringStringMap) {
        long jITMHandleOriginScanResult = ILAMaterialSDKJNI.ITMHandleOriginScanResult(ScanResultVector.getCPtr(scanResultVector), scanResultVector, scanScene.swigValue(), StringStringMap.getCPtr(stringStringMap), stringStringMap);
        if (jITMHandleOriginScanResult == 0) {
            return null;
        }
        return new HandleScanResult(jITMHandleOriginScanResult, true);
    }
}
