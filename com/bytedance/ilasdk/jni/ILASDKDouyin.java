package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class ILASDKDouyin implements ILASDKDouyinConstants {
    public static void ReleaseScan() {
        ILASDKDouyinJNI.ReleaseScan();
    }

    public static StringVector DBTableIndex() {
        return new StringVector(ILASDKDouyinJNI.DBTableIndex(), true);
    }

    public static StringVector DBTableList() {
        return new StringVector(ILASDKDouyinJNI.DBTableList(), true);
    }

    public static StringVector DBViewMomentDataAddColumn() {
        return new StringVector(ILASDKDouyinJNI.DBViewMomentDataAddColumn(), true);
    }

    public static void ILAUpdateLoggerDelegate(LoggerDelegate loggerDelegate) {
        ILASDKDouyinJNI.ILAUpdateLoggerDelegate(LoggerDelegate.getCPtr(loggerDelegate), loggerDelegate);
    }

    public static void ITMUpdateLoggerDelegate(LoggerDelegate loggerDelegate) {
        ILASDKDouyinJNI.ITMUpdateLoggerDelegate(LoggerDelegate.getCPtr(loggerDelegate), loggerDelegate);
    }

    public static void UpdateABSettingDelegate(ABSettingDelegate aBSettingDelegate) {
        ILASDKDouyinJNI.UpdateABSettingDelegate(ABSettingDelegate.getCPtr(aBSettingDelegate), aBSettingDelegate);
    }

    public static void UpdateLoggerDelegate(LoggerDelegate loggerDelegate) {
        ILASDKDouyinJNI.UpdateLoggerDelegate(LoggerDelegate.getCPtr(loggerDelegate), loggerDelegate);
    }

    public static void UpdateMonitorDelegate(MonitorDelegate monitorDelegate) {
        ILASDKDouyinJNI.UpdateMonitorDelegate(MonitorDelegate.getCPtr(monitorDelegate), monitorDelegate);
    }

    public static void UpdateNetworkDelegate(NetworkDelegate networkDelegate) {
        ILASDKDouyinJNI.UpdateNetworkDelegate(NetworkDelegate.getCPtr(networkDelegate), networkDelegate);
    }

    public static void UpdateTeaDelegate(TeaDelegate teaDelegate) {
        ILASDKDouyinJNI.UpdateTeaDelegate(TeaDelegate.getCPtr(teaDelegate), teaDelegate);
    }

    public static String DBPath(BaseConfig baseConfig) {
        return ILASDKDouyinJNI.DBPath(BaseConfig.getCPtr(baseConfig), baseConfig);
    }

    public static ImageSize CalculateResolution(ImageSize imageSize, ImageSize imageSize2) {
        return new ImageSize(ILASDKDouyinJNI.CalculateResolution(ImageSize.getCPtr(imageSize), imageSize, ImageSize.getCPtr(imageSize2), imageSize2), true);
    }

    public static Scan CreateScan(Config config, ModelDelegate modelDelegate) {
        long jCreateScan__SWIG_1 = ILASDKDouyinJNI.CreateScan__SWIG_1(Config.getCPtr(config), config, ModelDelegate.getCPtr(modelDelegate), modelDelegate);
        if (jCreateScan__SWIG_1 == 0) {
            return null;
        }
        return new Scan(jCreateScan__SWIG_1, true);
    }

    public static Search CreateSearch(Config config, Scan scan) {
        long jCreateSearch = ILASDKDouyinJNI.CreateSearch(Config.getCPtr(config), config, Scan.getCPtr(scan), scan);
        if (jCreateSearch == 0) {
            return null;
        }
        return new Search(jCreateSearch, true);
    }

    public static ITMScan ITMCreateScan(BaseConfig baseConfig, ModelDelegate modelDelegate) {
        long jITMCreateScan__SWIG_1 = ILASDKDouyinJNI.ITMCreateScan__SWIG_1(BaseConfig.getCPtr(baseConfig), baseConfig, ModelDelegate.getCPtr(modelDelegate), modelDelegate);
        if (jITMCreateScan__SWIG_1 == 0) {
            return null;
        }
        return new ITMScan(jITMCreateScan__SWIG_1, true);
    }

    public static void ITMHandleOriginScanResultInBeauty(ScanResultVector scanResultVector, StringStringMap stringStringMap, HandleScanResult handleScanResult) {
        ILASDKDouyinJNI.ITMHandleOriginScanResultInBeauty(ScanResultVector.getCPtr(scanResultVector), scanResultVector, StringStringMap.getCPtr(stringStringMap), stringStringMap, HandleScanResult.getCPtr(handleScanResult), handleScanResult);
    }

    public static void ITMHandleOriginScanResultInPixe(ScanResultVector scanResultVector, StringStringMap stringStringMap, HandleScanResult handleScanResult) {
        ILASDKDouyinJNI.ITMHandleOriginScanResultInPixe(ScanResultVector.getCPtr(scanResultVector), scanResultVector, StringStringMap.getCPtr(stringStringMap), stringStringMap, HandleScanResult.getCPtr(handleScanResult), handleScanResult);
    }

    public static Scan CreateScan(Config config, ModelDelegate modelDelegate, SWIGTYPE_p_std__shared_ptrT_ILASDK__DBMgr_t sWIGTYPE_p_std__shared_ptrT_ILASDK__DBMgr_t) {
        long jCreateScan__SWIG_0 = ILASDKDouyinJNI.CreateScan__SWIG_0(Config.getCPtr(config), config, ModelDelegate.getCPtr(modelDelegate), modelDelegate, SWIGTYPE_p_std__shared_ptrT_ILASDK__DBMgr_t.getCPtr(sWIGTYPE_p_std__shared_ptrT_ILASDK__DBMgr_t));
        if (jCreateScan__SWIG_0 == 0) {
            return null;
        }
        return new Scan(jCreateScan__SWIG_0, true);
    }

    public static HandleScanResult HandleOriginScanResult(ScanResultVector scanResultVector, ScanScene scanScene, StringStringMap stringStringMap) {
        long jHandleOriginScanResult = ILASDKDouyinJNI.HandleOriginScanResult(ScanResultVector.getCPtr(scanResultVector), scanResultVector, scanScene.swigValue(), StringStringMap.getCPtr(stringStringMap), stringStringMap);
        if (jHandleOriginScanResult == 0) {
            return null;
        }
        return new HandleScanResult(jHandleOriginScanResult, true);
    }

    public static ITMScan ITMCreateScan(BaseConfig baseConfig, ModelDelegate modelDelegate, SWIGTYPE_p_std__shared_ptrT_ILASDK__DBMgr_t sWIGTYPE_p_std__shared_ptrT_ILASDK__DBMgr_t) {
        long jITMCreateScan__SWIG_0 = ILASDKDouyinJNI.ITMCreateScan__SWIG_0(BaseConfig.getCPtr(baseConfig), baseConfig, ModelDelegate.getCPtr(modelDelegate), modelDelegate, SWIGTYPE_p_std__shared_ptrT_ILASDK__DBMgr_t.getCPtr(sWIGTYPE_p_std__shared_ptrT_ILASDK__DBMgr_t));
        if (jITMCreateScan__SWIG_0 == 0) {
            return null;
        }
        return new ITMScan(jITMCreateScan__SWIG_0, true);
    }

    public static HandleScanResult ITMHandleOriginScanResult(ScanResultVector scanResultVector, ScanScene scanScene, StringStringMap stringStringMap) {
        long jITMHandleOriginScanResult = ILASDKDouyinJNI.ITMHandleOriginScanResult(ScanResultVector.getCPtr(scanResultVector), scanResultVector, scanScene.swigValue(), StringStringMap.getCPtr(stringStringMap), stringStringMap);
        if (jITMHandleOriginScanResult == 0) {
            return null;
        }
        return new HandleScanResult(jITMHandleOriginScanResult, true);
    }
}
