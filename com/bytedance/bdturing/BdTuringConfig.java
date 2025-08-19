package com.bytedance.bdturing;

import X.C0HQO;
import X.C0WKJ;
import X.C0WKU;
import X.C0WL2;
import X.C0WL3;
import X.C0WL4;
import X.C296600Bd9;
import X.C461630Hwk;
import X.C825740WKr;
import X.InterfaceC804510VaQ;
import X.InterfaceC825450WJo;
import X.InterfaceC825610WKe;
import X.InterfaceC825800WKx;
import X.InterfaceC825850WLc;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public class BdTuringConfig {
    public InterfaceC825800WKx bdTuringDepend;
    public C0WL2 eventClient;
    public C0HQO httpClient;
    public String mAppId;
    public C0WL4 mAppInfoProvider;
    public String mAppKey;
    public String mAppName;
    public C0WL3 mAppSateProvider;
    public String mAppVersion;
    public String mAppVersionCode;
    public boolean mBypassBdTuring;
    public int mChallengeCode;
    public String mChannel;
    public Context mContext;
    public JSONObject mDOWNSMSTheme;
    public String mDeviceBrand;
    public String mDeviceId;
    public String mDeviceModel;
    public JSONObject mECAFTheme;
    public JSONObject mEMAILTheme;
    public int mEmailDigits;
    public boolean mEnableTTNetProcessor;
    public boolean mFullScreen;
    public JSONObject mIDENTIFYTheme;
    public JSONObject mIMGTheme;
    public JSONObject mINFOVERIFYTheme;
    public C0WKU mIdentityVerifyDepend;
    public boolean mInjectHeader;
    public String mInstallId;
    public String mLanguage;
    public boolean mLiveDebugMode;
    public String mLocale;
    public C0WKJ mLoginVerifyDepend;
    public boolean mMaskCancel;
    public String mOpenUdid;
    public String mOsName;
    public String mOsVersion;
    public JSONObject mPASSWORDTheme;
    public JSONObject mQATheme;
    public RegionType mRegionType;
    public String mRiskInfo;
    public JSONObject mSMARTERTheme;
    public JSONObject mSMSTheme;
    public JSONObject mSMSVOICETheme;
    public String mScene;
    public String mSdkVersion;
    public InterfaceC825850WLc mSecDepend;
    public InterfaceC825610WKe mServiceInterceptor;
    public String mSessionId;
    public boolean mShowToastSuccess;
    public int mSmsDigits;
    public C296600Bd9 mThemeConfig;
    public ConcurrentHashMap<Integer, JSONObject> mThemeMap;
    public JSONObject mUPSMSTheme;
    public InterfaceC804510VaQ mUcTwiceVerifyDepend;
    public JSONObject mVOICETheme;
    public HashMap<Integer, Pair<String, String>> testConfig;
    public String ticket;
    public InterfaceC825450WJo twiceVerifyDepend;

    public C0WL4 getAppInfoProvider() {
        return null;
    }

    public int getOsType() {
        return 0;
    }

    public InterfaceC825610WKe getServiceInterceptor() {
        return null;
    }

    public C296600Bd9 getThemeConfig() {
        return null;
    }

    public BdTuringConfig setAppInfoProvider(C0WL4 c0wl4) {
        return this;
    }

    public BdTuringConfig setServiceInterceptor(InterfaceC825610WKe interfaceC825610WKe) {
        return this;
    }

    public void setThemeConfig(C296600Bd9 c296600Bd9) {
    }

    public enum RegionType {
        REGION_CN("cn"),
        REGION_SINGAPOER("sg"),
        REGION_USA_EAST("va"),
        REGION_INDIA("in"),
        REGION_BOE("boe");

        public String mName;

        public String getName() {
            return this.mName;
        }

        RegionType(String str) {
            this.mName = str;
        }
    }

    public String getAppId() {
        return this.mAppId;
    }

    public String getAppKey() {
        return this.mAppKey;
    }

    public String getAppName() {
        return this.mAppName;
    }

    public C0WL3 getAppSateProvider() {
        return this.mAppSateProvider;
    }

    public String getAppVersion() {
        return this.mAppVersion;
    }

    public Context getApplicationContext() {
        return this.mContext;
    }

    public InterfaceC825800WKx getBdTuringDepend() {
        return this.bdTuringDepend;
    }

    public int getChallengeCode() {
        return this.mChallengeCode;
    }

    public String getChannel() {
        return this.mChannel;
    }

    public String getDeviceBrand() {
        return this.mDeviceBrand;
    }

    public String getDeviceModel() {
        return this.mDeviceModel;
    }

    public int getEmailDigits() {
        return this.mEmailDigits;
    }

    public C0WL2 getEventClient() {
        return this.eventClient;
    }

    public boolean getFullScreen() {
        return this.mFullScreen;
    }

    public C0HQO getHttpClient() {
        return this.httpClient;
    }

    public boolean getInjectHeader() {
        return this.mInjectHeader;
    }

    public String getLanguage() {
        return this.mLanguage;
    }

    public C0WKJ getLoginVerifyDepend() {
        return this.mLoginVerifyDepend;
    }

    public boolean getMaskCancel() {
        return this.mMaskCancel;
    }

    public String getOsName() {
        return this.mOsName;
    }

    public String getOsVersion() {
        return this.mOsVersion;
    }

    public RegionType getRegionType() {
        return this.mRegionType;
    }

    public String getRiskInfo() {
        return this.mRiskInfo;
    }

    public String getScene() {
        return this.mScene;
    }

    public String getSdkVersion() {
        return this.mSdkVersion;
    }

    public InterfaceC825850WLc getSecDepend() {
        return this.mSecDepend;
    }

    public boolean getShowToastSuccess() {
        return this.mShowToastSuccess;
    }

    public int getSmsDigits() {
        return this.mSmsDigits;
    }

    public String getTicket() {
        return this.ticket;
    }

    public InterfaceC825450WJo getTwiceVerifyDepend() {
        return this.twiceVerifyDepend;
    }

    public InterfaceC804510VaQ getUcTwiceVerifyDepend() {
        return this.mUcTwiceVerifyDepend;
    }

    public boolean isBypassBdTuring() {
        return this.mBypassBdTuring;
    }

    public boolean isLiveDebugMode() {
        return this.mLiveDebugMode;
    }

    public boolean isTTNetProcessorEnable() {
        return this.mEnableTTNetProcessor;
    }

    public String getAppVersionCode() {
        if (!TextUtils.isEmpty(this.mAppVersionCode)) {
            return this.mAppVersionCode;
        }
        return "";
    }

    public String getDeviceId() {
        String str = this.mDeviceId;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return str;
    }

    public String getInstallId() {
        String str = this.mInstallId;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return str;
    }

    public String getOpenUdid() {
        String str = this.mOpenUdid;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return str;
    }

    public String getSessionId() {
        String str = this.mSessionId;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return str;
    }

    public Activity getTopActivity() {
        Activity activity;
        InterfaceC825800WKx interfaceC825800WKx = this.bdTuringDepend;
        if (interfaceC825800WKx == null || (activity = interfaceC825800WKx.getActivity()) == null) {
            return getTopActivityBlock();
        }
        return activity;
    }

    public boolean privacyPolicyAgree() {
        C0WL3 c0wl3 = this.mAppSateProvider;
        if (c0wl3 != null) {
            return c0wl3.LIZ();
        }
        return false;
    }

    public C0WKU getIdentityVerifyDepend() {
        if (this.mIdentityVerifyDepend == null) {
            try {
                this.mIdentityVerifyDepend = (C0WKU) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.bdturing.identity_verify_adapter.DefaultIdentityVerifyDepend").newInstance();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdt.BdTuringConfig", "getIdentityVerifyDepend", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return this.mIdentityVerifyDepend;
    }

    public String getLocale() {
        String string = this.mLocale;
        try {
            if (TextUtils.isEmpty(string)) {
                string = Locale.getDefault().toString();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.BdTuringConfig", "getLocale", "java/lang/Exception", ProfileManager.VERSION);
            if (string == null) {
                return "";
            }
        }
        if (string == null) {
            return "";
        }
        return string;
    }

    public Activity getTopActivityBlock() {
        C461630Hwk c461630HwkLIZIZ = C461630Hwk.LIZIZ();
        c461630HwkLIZIZ.getClass();
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.TuringLifeCycleListener", "getTopActivity", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
            WeakReference<Activity> weakReference = c461630HwkLIZIZ.LIZIZ;
            if (weakReference == null) {
                return null;
            }
            return weakReference.get();
        }
        synchronized (c461630HwkLIZIZ.LIZJ) {
            while (c461630HwkLIZIZ.LIZIZ == null) {
                c461630HwkLIZIZ.LIZJ.wait(200L);
                if (c461630HwkLIZIZ.LIZIZ == null) {
                    break;
                }
            }
        }
        WeakReference<Activity> weakReference2 = c461630HwkLIZIZ.LIZIZ;
        if (weakReference2 == null) {
            return null;
        }
        return weakReference2.get();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BdTuringConfig{mRegionType=");
        sb.append(this.mRegionType);
        sb.append(", mAppId='");
        sb.append(this.mAppId);
        sb.append('\'');
        sb.append(", mLanguage='");
        sb.append(this.mLanguage);
        sb.append('\'');
        sb.append(", mAppName='");
        sb.append(this.mAppName);
        sb.append('\'');
        sb.append(", mChannel='");
        sb.append(this.mChannel);
        sb.append('\'');
        sb.append(", mSdkVersion='");
        sb.append(this.mSdkVersion);
        sb.append('\'');
        sb.append(", mAppKey='");
        sb.append(this.mAppKey);
        sb.append('\'');
        sb.append(", mInstallId='");
        sb.append(this.mInstallId);
        sb.append('\'');
        sb.append(", mAppVersion='");
        sb.append(this.mAppVersion);
        sb.append('\'');
        sb.append(", mAppVersionCode='");
        sb.append(this.mAppVersionCode);
        sb.append('\'');
        sb.append(", mOsName='");
        sb.append(this.mOsName);
        sb.append('\'');
        sb.append(", mOsVersion='");
        sb.append(this.mOsVersion);
        sb.append('\'');
        sb.append(", mDeviceId='");
        sb.append(this.mDeviceId);
        sb.append('\'');
        sb.append(", mDeviceBrand='");
        sb.append(this.mDeviceBrand);
        sb.append('\'');
        sb.append(", mDeviceModel='");
        sb.append(this.mDeviceModel);
        sb.append('\'');
        sb.append(", mContext=");
        sb.append(this.mContext);
        sb.append(", testConfig=");
        sb.append(this.testConfig);
        sb.append(", mLocale='");
        sb.append(this.mLocale);
        sb.append('\'');
        sb.append(", mMaskCancel=");
        sb.append(this.mMaskCancel);
        sb.append(", mQATheme=");
        sb.append(this.mQATheme);
        sb.append(", mSMSTheme=");
        sb.append(this.mSMSTheme);
        sb.append(", mIMGTheme=");
        sb.append(this.mIMGTheme);
        sb.append(", mIDENTIFYTheme=");
        sb.append(this.mIDENTIFYTheme);
        sb.append(", mSMARTERTheme=");
        sb.append(this.mSMARTERTheme);
        sb.append(", mUPSMSTheme=");
        sb.append(this.mUPSMSTheme);
        sb.append(", mDOWNSMSTheme=");
        sb.append(this.mDOWNSMSTheme);
        sb.append(", mPASSWORDTheme=");
        sb.append(this.mPASSWORDTheme);
        sb.append(", mECAFTheme=");
        sb.append(this.mECAFTheme);
        sb.append(", mINFOVERIFYTheme=");
        sb.append(this.mINFOVERIFYTheme);
        sb.append(", mEMAILTheme=");
        sb.append(this.mEMAILTheme);
        sb.append(", mVOICETheme=");
        sb.append(this.mVOICETheme);
        sb.append(", mSMSVOICETheme=");
        sb.append(this.mSMSVOICETheme);
        sb.append(", eventClient=");
        sb.append(this.eventClient);
        sb.append(", httpClient=");
        sb.append(this.httpClient);
        sb.append(", twiceVerifyDepend=");
        sb.append(this.twiceVerifyDepend);
        sb.append(", mInjectHeader=");
        sb.append(this.mInjectHeader);
        sb.append(", mSmsDigits=");
        sb.append(this.mSmsDigits);
        sb.append(", mEmailDigits=");
        sb.append(this.mEmailDigits);
        sb.append(", mThemeMap=");
        sb.append(this.mThemeMap);
        sb.append(", ticket='");
        sb.append(this.ticket);
        sb.append('\'');
        sb.append(", mRiskInfo='");
        sb.append(this.mRiskInfo);
        sb.append('\'');
        sb.append(", mFullScreen=");
        sb.append(this.mFullScreen);
        sb.append(", mChallengeCode=");
        sb.append(this.mChallengeCode);
        sb.append(", mScene='");
        sb.append(this.mScene);
        sb.append('\'');
        sb.append(", mShowToastSuccess=");
        sb.append(this.mShowToastSuccess);
        sb.append(", mSessionId='");
        sb.append(this.mSessionId);
        sb.append('\'');
        sb.append(", mOpenUdid='");
        sb.append(this.mOpenUdid);
        sb.append('\'');
        sb.append(", bdTuringDepend=");
        sb.append(this.bdTuringDepend);
        sb.append(", mServiceInterceptor=");
        sb.append((Object) null);
        sb.append(", mEnableTTNetProcessor=");
        sb.append(this.mEnableTTNetProcessor);
        sb.append(", mBypassBdTuring=");
        sb.append(this.mBypassBdTuring);
        sb.append(", mAppInfoProvider=");
        sb.append((Object) null);
        sb.append(", mThemeConfig=");
        sb.append((Object) null);
        sb.append(", mIdentityVerifyDepend=");
        sb.append(this.mIdentityVerifyDepend);
        sb.append(", mLoginVerifyDepend=");
        sb.append(this.mLoginVerifyDepend);
        sb.append(", mAppSateProvider=");
        sb.append(this.mAppSateProvider);
        sb.append(", mLiveDebugMode=");
        sb.append(this.mLiveDebugMode);
        sb.append(", mUcTwiceVerifyDepend=");
        sb.append(this.mUcTwiceVerifyDepend);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void enableTTNetProcessor(boolean z) {
        this.mEnableTTNetProcessor = z;
    }

    public BdTuringConfig setAppId(String str) {
        this.mAppId = str;
        return this;
    }

    public void setAppSateProvider(C0WL3 c0wl3) {
        this.mAppSateProvider = c0wl3;
    }

    public BdTuringConfig setBypassBdTuring(boolean z) {
        this.mBypassBdTuring = z;
        return this;
    }

    public BdTuringConfig setChallengeCode(int i) {
        this.mChallengeCode = i;
        return this;
    }

    public BdTuringConfig setDeviceId(String str) {
        this.mDeviceId = str;
        return this;
    }

    public BdTuringConfig setEmailDigits(int i) {
        this.mEmailDigits = i;
        return this;
    }

    public BdTuringConfig setFullScreen(boolean z) {
        this.mFullScreen = z;
        return this;
    }

    public void setHttpClient(C0HQO c0hqo) {
        this.httpClient = c0hqo;
    }

    public BdTuringConfig setIBdturingDepend(InterfaceC825800WKx interfaceC825800WKx) {
        this.bdTuringDepend = interfaceC825800WKx;
        return this;
    }

    public void setIdentityVerifyDepend(C0WKU c0wku) {
        this.mIdentityVerifyDepend = c0wku;
    }

    public BdTuringConfig setInstallId(String str) {
        this.mInstallId = str;
        return this;
    }

    public BdTuringConfig setLanguage(String str) {
        this.mLanguage = str;
        return this;
    }

    public void setLiveDebugMode(boolean z) {
        this.mLiveDebugMode = z;
    }

    public BdTuringConfig setLocale(String str) {
        this.mLocale = str;
        return this;
    }

    public void setLoginVerifyDepend(C0WKJ c0wkj) {
        this.mLoginVerifyDepend = c0wkj;
    }

    public BdTuringConfig setMaskCancel(boolean z) {
        this.mMaskCancel = z;
        return this;
    }

    public BdTuringConfig setOpenUdid(String str) {
        this.mOpenUdid = str;
        return this;
    }

    public BdTuringConfig setRegionType(RegionType regionType) {
        this.mRegionType = regionType;
        return this;
    }

    public BdTuringConfig setRiskInfo(String str) {
        this.mRiskInfo = str;
        return this;
    }

    public BdTuringConfig setScene(String str) {
        this.mScene = str;
        return this;
    }

    public void setSecDepend(InterfaceC825850WLc interfaceC825850WLc) {
        this.mSecDepend = interfaceC825850WLc;
    }

    public BdTuringConfig setSessionId(String str) {
        this.mSessionId = str;
        return this;
    }

    public BdTuringConfig setShowToastSuccess(boolean z) {
        this.mShowToastSuccess = z;
        return this;
    }

    public BdTuringConfig setSmsDigits(int i) {
        this.mSmsDigits = i;
        return this;
    }

    public BdTuringConfig setTicket(String str) {
        this.ticket = str;
        return this;
    }

    public Pair<String, String> getTestConfig(int i) {
        return this.testConfig.get(Integer.valueOf(i));
    }

    public JSONObject getTheme(int i) {
        return this.mThemeMap.get(Integer.valueOf(i));
    }

    public BdTuringConfig removeTestConfig(int i) {
        this.testConfig.remove(Integer.valueOf(i));
        return this;
    }

    public BdTuringConfig(C825740WKr c825740WKr) {
        String string;
        String str;
        String[] strArrSplit;
        this.mSdkVersion = "4.0.2.cn";
        this.mAppVersionCode = "";
        this.mOsName = "android";
        this.mOsVersion = "" + Build.VERSION.SDK_INT;
        String str2 = Build.BRAND;
        this.mDeviceBrand = str2;
        String str3 = Build.MODEL;
        this.mDeviceModel = str3;
        this.testConfig = new HashMap<>();
        this.mQATheme = null;
        this.mSMSTheme = null;
        this.mIMGTheme = null;
        this.mIDENTIFYTheme = null;
        this.mSMARTERTheme = null;
        this.mUPSMSTheme = null;
        this.mDOWNSMSTheme = null;
        this.mPASSWORDTheme = null;
        this.mECAFTheme = null;
        this.mINFOVERIFYTheme = null;
        this.mEMAILTheme = null;
        this.mVOICETheme = null;
        this.mSMSVOICETheme = null;
        this.mThemeMap = new ConcurrentHashMap<>();
        this.ticket = null;
        this.mRiskInfo = null;
        this.mFullScreen = true;
        this.mScene = null;
        this.mShowToastSuccess = false;
        this.mRegionType = c825740WKr.LIZ;
        this.mAppId = c825740WKr.LIZIZ;
        this.mLanguage = c825740WKr.LIZJ;
        this.mAppName = c825740WKr.LIZLLL;
        this.mChannel = c825740WKr.LJ;
        this.mAppKey = c825740WKr.LJFF;
        this.mAppVersion = c825740WKr.LJI;
        this.mAppVersionCode = c825740WKr.LJII;
        Locale locale = Locale.getDefault();
        if (TextUtils.isEmpty(null)) {
            string = locale.toString();
        } else {
            string = null;
        }
        this.mLocale = string;
        this.eventClient = c825740WKr.LJIILIIL;
        this.httpClient = null;
        this.twiceVerifyDepend = c825740WKr.LJIILJJIL;
        this.mSmsDigits = c825740WKr.LJIIZILJ;
        this.mEmailDigits = c825740WKr.LJIILLIIL;
        this.bdTuringDepend = c825740WKr.LJIILL;
        if (TextUtils.isEmpty(null) && (str = this.mLocale) != null && (strArrSplit = str.split("_")) != null && strArrSplit.length > 2) {
            this.mLocale = strArrSplit[0] + "_" + strArrSplit[1];
        }
        try {
            this.mDeviceBrand = URLEncoder.encode(str2, "utf-8");
            this.mDeviceModel = URLEncoder.encode(str3, "utf-8");
        } catch (UnsupportedEncodingException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.BdTuringConfig", "<i", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        this.mInstallId = c825740WKr.LJIIIZ;
        this.mDeviceId = c825740WKr.LJIIJ;
        this.mSessionId = null;
        this.mOpenUdid = null;
        this.mContext = c825740WKr.LJIIIIZZ;
        this.mMaskCancel = c825740WKr.LJIIJJI;
        this.mInjectHeader = c825740WKr.LJIIL;
        this.mEnableTTNetProcessor = c825740WKr.LJIJ;
        this.mBypassBdTuring = false;
        this.mIdentityVerifyDepend = c825740WKr.LJIJI;
        this.mLoginVerifyDepend = c825740WKr.LJIJJ;
        this.mUcTwiceVerifyDepend = c825740WKr.LJIJJLI;
        this.mAppSateProvider = c825740WKr.LJIL;
        this.mSecDepend = c825740WKr.LJJ;
    }

    public BdTuringConfig setTheme(JSONObject jSONObject, int i) {
        if (jSONObject == null) {
            return this;
        }
        try {
            this.mThemeMap.put(Integer.valueOf(i), jSONObject);
            return this;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.BdTuringConfig", "sethe", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return this;
        }
    }

    public BdTuringConfig setTestConfig(int i, String str, String str2) {
        this.testConfig.put(Integer.valueOf(i), new Pair<>(str, str2));
        return this;
    }
}
