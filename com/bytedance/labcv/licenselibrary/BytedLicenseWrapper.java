package com.bytedance.labcv.licenselibrary;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;

/* loaded from: classes3.dex */
public class BytedLicenseWrapper implements BytedLicenseInterface {
    public HttpRequestProvider _provider;
    public long mNativeWrapperPtr;

    private native void nativeClearParams();

    private native int nativeGetInstanceWithParam(HashMap<String, String> map);

    private native int nativeGetLicenseWithParams(HashMap<String, String> map, boolean z, LicenseCallback licenseCallback);

    private native String nativeGetParam(String str);

    private native void nativeSetParam(String str, String str2);

    private native int nativeUpdateLicenseWithParams(HashMap<String, String> map, boolean z, LicenseCallback licenseCallback);

    @Override // com.bytedance.labcv.licenselibrary.BytedLicenseInterface
    public void clearParams() {
        nativeClearParams();
    }

    static {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("effect");
            System.err.println("licenseWrapper_jni: library load!");
        } catch (UnsatisfiedLinkError e) {
            CatcherTrace.reportThrowable(e, "c.b.labcv.licenselibrary.BytedLicenseWrapper", "<clinit>", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            System.err.println("WARNING: licenseWrapper_jni Could not load library!");
            System.err.print(e);
        }
    }

    @Override // com.bytedance.labcv.licenselibrary.BytedLicenseInterface
    public void registerHttpProvider(HttpRequestProvider httpRequestProvider) {
        this._provider = httpRequestProvider;
    }

    @Override // com.bytedance.labcv.licenselibrary.BytedLicenseInterface
    public String getParam(String str) {
        return nativeGetParam(str);
    }

    @Override // com.bytedance.labcv.licenselibrary.BytedLicenseInterface
    public void setParam(String str, String str2) {
        nativeSetParam(str, str2);
    }

    public BytedLicenseWrapper(HashMap<String, String> map, HttpRequestProvider httpRequestProvider) {
        this._provider = httpRequestProvider;
        nativeGetInstanceWithParam(map);
    }

    @Override // com.bytedance.labcv.licenselibrary.BytedLicenseInterface
    public int getLicenseWithParams(HashMap<String, String> map, boolean z, LicenseCallback licenseCallback) {
        return nativeGetLicenseWithParams(map, z, licenseCallback);
    }

    @Override // com.bytedance.labcv.licenselibrary.BytedLicenseInterface
    public int updateLicenseWithParams(HashMap<String, String> map, boolean z, LicenseCallback licenseCallback) {
        return nativeUpdateLicenseWithParams(map, z, licenseCallback);
    }
}
