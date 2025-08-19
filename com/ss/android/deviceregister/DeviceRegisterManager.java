package com.ss.android.deviceregister;

import X.C0I8S;
import X.C0I94;
import X.C0I96;
import X.C0IA1;
import X.C0IA9;
import X.C0IB8;
import X.C0IBQ;
import X.C21653519hy;
import X.C21655719iK;
import X.C466210I9w;
import X.C466420IAr;
import X.C466500IAz;
import X.C466710IBu;
import X.C466730IBw;
import X.C467250IDw;
import X.InterfaceC21649819hN;
import X.InterfaceC21653319hw;
import X.InterfaceC21653619hz;
import X.InterfaceC453340HjN;
import X.InterfaceC465910I8s;
import X.InterfaceC465920I8t;
import X.InterfaceC466570IBg;
import X.InterfaceC466690IBs;
import android.accounts.Account;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.AppContext;
import com.ss.android.common.applog.NetUtil;
import com.ss.android.deviceregister.DeviceCategory;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.deviceregister.LogUtils;
import com.ss.android.deviceregister.dtrait.constant.DTraitRiskType;
import com.ss.android.deviceregister.dtrait.model.DTraitLogLevel;
import com.ss.android.ugc.aweme.ab.GetServerDidOptAB;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.lancet.AppLogLancet;
import com.ss.android.ugc.aweme.lancet.DeviceRegisterManagerLancet;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class DeviceRegisterManager {
    public static InterfaceC21649819hN api = null;
    public static InterfaceC21649819hN mBdtrackerApi = null;
    public static InterfaceC21649819hN oldApi = null;
    public static volatile InterfaceC466690IBs sAppTraitCallback = null;
    public static volatile String sAppVersionMinor = "";
    public static Context sContext = null;
    public static volatile boolean sDeleteSharedStorage = true;
    public static volatile boolean sInitGuard = false;
    public static volatile DeviceRegisterManager sInstance = null;
    public static boolean sIsBoe = false;
    public static volatile boolean sIsTouristMode = false;
    public static volatile InterfaceC465920I8t sMacAddressApiCallback = null;
    public static volatile boolean sNeedSharedStorage = false;
    public static volatile boolean sOldUpload = false;
    public static volatile boolean sOpenBpea = false;
    public static volatile InterfaceC453340HjN sSensitiveApiCallback = null;
    public static volatile int sSwitchToBdtracker = -1;
    public static volatile InterfaceC465910I8s sAdIdConfig = new InterfaceC465910I8s() { // from class: X.0I91
        public final C0I90 LIZ = new C0I90();

        @Override // X.InterfaceC465910I8s
        public final boolean LIZ() {
            return this.LIZ.LIZ();
        }

        @Override // X.InterfaceC465910I8s
        public final long LIZIZ() {
            this.LIZ.getClass();
            return 100L;
        }
    };
    public static boolean sCheckPermissionBeforeCallSensitiveApi = false;
    public static int sRetryCount = -1;
    public static volatile boolean enableGetEgdi = false;
    public static volatile int egdiRetryInterval = 0;
    public static volatile boolean isEnableIpv6 = true;
    public static boolean isEnablePassFinger = true;
    public static boolean enableTryWaitDeviceInitMethodOpt = false;
    public static boolean enableTimezoneOpt = false;

    /* loaded from: classes3.dex */
    public interface OnDeviceConfigUpdateListener {
        void onDeviceRegistrationInfoChanged(String str, String str2);

        void onDidLoadLocally(boolean z);

        void onRemoteConfigUpdate(boolean z, boolean z2);
    }

    public static InterfaceC466690IBs getAppTraitCallback() {
        return null;
    }

    public static String getDeviceId() {
        return com_ss_android_deviceregister_DeviceRegisterManager_com_ss_android_ugc_aweme_lancet_AppLogLancet_getDeviceId();
    }

    public static String getInstallId() {
        return com_ss_android_deviceregister_DeviceRegisterManager_com_ss_android_ugc_aweme_lancet_DeviceRegisterManagerLancet_getInstallId();
    }

    public static InterfaceC465920I8t getMacAddressApiCallback() {
        return null;
    }

    public static void getSSIDs(Map map) {
        com_ss_android_deviceregister_DeviceRegisterManager_com_ss_android_ugc_aweme_lancet_AppLogLancet_getSSIDs(map);
    }

    public static void init(Context context, boolean z, boolean z2) {
        com_ss_android_deviceregister_DeviceRegisterManager_com_ss_android_ugc_aweme_lancet_DeviceRegisterManagerLancet_init(context, z, z2);
    }

    public static void setAppTraitCallback(InterfaceC466690IBs interfaceC466690IBs) {
    }

    public static void setMacAddressApiCallback(InterfaceC465920I8t interfaceC465920I8t) {
    }

    public static void setUseGoogleAdId(boolean z) {
    }

    public static InterfaceC465910I8s getAdIdConfig() {
        return sAdIdConfig;
    }

    public static String getAppVersionMinor() {
        return sAppVersionMinor;
    }

    public static InterfaceC21649819hN getBdtrackerImpl() {
        return mBdtrackerApi;
    }

    public static InterfaceC453340HjN getBpeaApiCallback() {
        return sSensitiveApiCallback;
    }

    public static InterfaceC21649819hN getOldApi() {
        return oldApi;
    }

    public static int getRetryCount() {
        return sRetryCount;
    }

    public static boolean hasInit() {
        return sInitGuard;
    }

    public static boolean isDeleteSharedStorage() {
        return sDeleteSharedStorage;
    }

    public static boolean isEnableGetEgdi() {
        return enableGetEgdi;
    }

    public static boolean isEnablePassFinger() {
        return isEnablePassFinger;
    }

    public static boolean isEnableTimezoneOpt() {
        return enableTimezoneOpt;
    }

    public static boolean isEnableTryWaitDeviceInitMethodOpt() {
        return enableTryWaitDeviceInitMethodOpt;
    }

    public static boolean isIsEnableIpv6() {
        return isEnableIpv6;
    }

    public static boolean isNeedSharedStorage() {
        return sNeedSharedStorage;
    }

    public static boolean isOpenBpe() {
        return sOpenBpea;
    }

    public static boolean isTouristMode() {
        return sIsTouristMode;
    }

    public static boolean checkPermissionBeforeCallSensitiveApi() {
        return sCheckPermissionBeforeCallSensitiveApi;
    }

    public static String com_ss_android_deviceregister_DeviceRegisterManager__getDeviceId$___twin___() {
        return api.getDeviceId();
    }

    public static String com_ss_android_deviceregister_DeviceRegisterManager__getInstallId$___twin___() {
        return api.getInstallId();
    }

    public static int getAppId() {
        return api.getAppId();
    }

    public static String getClientUDID() {
        return api.LIZJ();
    }

    public static String getCustomVersion() {
        return api.LJIIIIZZ();
    }

    public static String getFakePackage() {
        return api.LJJIII();
    }

    public static String getOpenUdId() {
        return api.LJJJJZI();
    }

    public static String getRequestId() {
        return api.getRequestId();
    }

    public static String getSubChannel() {
        return api.getSubChannel();
    }

    public static boolean getSwitchToBdtracker() {
        if (sSwitchToBdtracker > 0) {
            return true;
        }
        return false;
    }

    public static int getVersionCode() {
        return api.getVersionCode();
    }

    public static String getVersionName() {
        return api.getVersionName();
    }

    public static boolean isChildMode() {
        return api.LJJ();
    }

    public static boolean isLocalTest() {
        return api.isLocalTest();
    }

    public static void tryWaitDeviceIdInit() {
        api.LJJI(sContext);
    }

    public static void updateDeviceInfo() {
        api.LJJIIJ();
    }

    public static String getClientUDIDWithBackup() {
        return api.LJJIIZ(sContext);
    }

    public static String getDeviceIdWithBackup() {
        return api.LJJIZ(sContext);
    }

    public static int getEgdiRetryInterval() {
        if (egdiRetryInterval > 0) {
            return egdiRetryInterval;
        }
        return 10000;
    }

    public static String getInstallIdWithBackup() {
        return api.LJJJJLL(sContext);
    }

    public static String getOpenIdWithBackup() {
        return api.LJIJ(sContext);
    }

    public static Map<String, String> getRequestHeader() {
        return api.LJJIJIL(sContext);
    }

    public static String com_ss_android_deviceregister_DeviceRegisterManager_com_ss_android_ugc_aweme_lancet_DeviceRegisterManagerLancet_getInstallId() {
        Application application;
        if (!DeviceRegisterManagerLancet.hadInit && (application = ApplicationHolder.getApplication()) != null) {
            return KevaSpAopHook.getSharedPreferences(application, C0I8S.LIZ, 0).getString("install_id", "");
        }
        return com_ss_android_deviceregister_DeviceRegisterManager__getInstallId$___twin___();
    }

    public static void updateDidAndIid() {
        DeviceRegisterManager deviceRegisterManager = sInstance;
        if (hasInit() && deviceRegisterManager != null) {
            api.LJJIJ();
            C21655719iK.LIZ("updateDidAndIid call  device_register");
        }
    }

    static {
        InterfaceC21649819hN interfaceC21649819hN = new InterfaceC21649819hN() { // from class: X.0I9y
            public static String LJ;
            public C0I8X LIZ;
            public boolean LIZIZ;
            public boolean LIZJ;
            public static final Object LIZLLL = new Object();
            public static volatile boolean LJFF = false;

            @Override // X.InterfaceC21649819hN
            public final void LJIIL() {
            }

            @Override // X.InterfaceC21649819hN
            public final void LJJIJL(boolean z) {
            }

            @Override // X.InterfaceC21649819hN
            public final void LJJIL() {
            }

            @Override // X.InterfaceC21649819hN
            public final void LJJJJZ() {
            }

            @Override // X.InterfaceC21649819hN
            public final String LJIIIIZZ() {
                return C466210I9w.LIZLLL;
            }

            @Override // X.InterfaceC21649819hN
            public final void LJIILL() {
                Object obj = C0I92.LJIJ;
            }

            @Override // X.InterfaceC21649819hN
            public final boolean LJJ() {
                return LJFF;
            }

            @Override // X.InterfaceC21649819hN
            public final String LJJIII() {
                return C466210I9w.LJIJI;
            }

            @Override // X.InterfaceC21649819hN
            public final String getVersionName() {
                return C466210I9w.LIZJ;
            }

            @Override // X.InterfaceC21649819hN
            public final boolean isLocalTest() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC21649819hN
            public final int getAppId() {
                return C466210I9w.LIZJ();
            }

            @Override // X.InterfaceC21649819hN
            public final int getVersionCode() {
                return C466210I9w.LJII();
            }

            @Override // X.InterfaceC21649819hN
            public final void LJJIIJ() throws JSONException {
                C0I8X c0i8x = this.LIZ;
                if (c0i8x != null) {
                    C466220I9x c466220I9x = c0i8x.LJIIL;
                    if (c466220I9x != null) {
                        c466220I9x.LJFF();
                    }
                    Logger.debug();
                }
            }

            @Override // X.InterfaceC21649819hN
            public final void LJJIJ() {
                C0I8X c0i8x = this.LIZ;
                if (c0i8x == null) {
                    return;
                }
                c0i8x.LJIIIIZZ();
            }

            @Override // X.InterfaceC21649819hN
            public final String LJJJJZI() {
                String strLJ;
                C0I8X c0i8x = this.LIZ;
                if (c0i8x != null) {
                    strLJ = c0i8x.LJ();
                } else {
                    strLJ = "";
                }
                Logger.debug();
                return strLJ;
            }

            @Override // X.InterfaceC21649819hN
            public final String getInstallId() {
                C0I8X c0i8x = this.LIZ;
                if (c0i8x != null) {
                    String str = c0i8x.LJIIJ;
                    Logger.debug();
                    return str;
                }
                return "";
            }

            @Override // X.InterfaceC21649819hN
            public final String getSubChannel() {
                AppContext appContext = C466210I9w.LIZIZ;
                if (appContext != null) {
                    return appContext.getSubChannel();
                }
                return "";
            }

            @Override // X.InterfaceC21649819hN
            public final void onPause() {
                Object obj = C0I92.LJIJ;
                C0I92.LJJIFFI = System.currentTimeMillis();
            }

            @Override // X.InterfaceC21649819hN
            public final void onResume() {
                Object obj = C0I92.LJIJ;
                C0I92.LJJIFFI = System.currentTimeMillis();
            }

            @Override // X.InterfaceC21649819hN
            public final String LIZJ() {
                String strLIZIZ;
                C0I8X c0i8x = this.LIZ;
                if (c0i8x != null) {
                    strLIZIZ = ((C0I8V) c0i8x.LJ).LIZIZ();
                } else {
                    strLIZIZ = "";
                }
                Logger.debug();
                return strLIZIZ;
            }

            @Override // X.InterfaceC21649819hN
            public final String getDeviceId() {
                String strLIZJ;
                C0I8X c0i8x = this.LIZ;
                if (c0i8x != null) {
                    strLIZJ = ((C0I8V) c0i8x.LJ).LIZJ();
                } else {
                    strLIZJ = "";
                }
                Logger.debug();
                return strLIZJ;
            }

            @Override // X.InterfaceC21649819hN
            public final String getRequestId() {
                if (TextUtils.isEmpty(LJ)) {
                    synchronized (LIZLLL) {
                        if (TextUtils.isEmpty(LJ)) {
                            LJ = UUID.randomUUID().toString();
                        }
                    }
                }
                return LJ;
            }

            @Override // X.InterfaceC21649819hN
            public final void LIZLLL(DeviceCategory deviceCategory) {
                C466210I9w.LJIJ = deviceCategory;
            }

            @Override // X.InterfaceC21649819hN
            public final void LJI(AppContext appContext) {
                C466210I9w.LIZIZ = appContext;
            }

            @Override // X.InterfaceC21649819hN
            public final void LJIIJ(boolean z) {
                LJFF = z;
            }

            @Override // X.InterfaceC21649819hN
            public final void LJIIZILJ(boolean z) {
                this.LIZJ = z;
            }

            @Override // X.InterfaceC21649819hN
            public final void LJIJI(String str) {
                C466210I9w.LJII = str;
            }

            @Override // X.InterfaceC21649819hN
            public final void LJJIFFI(String str) {
                C466210I9w.LJI = str;
            }

            @Override // X.InterfaceC21649819hN
            public final void LJJIIJZLJL(String str) {
                C466210I9w.LIZLLL = str;
            }

            @Override // X.InterfaceC21649819hN
            public final void LJJIIZI(JSONObject jSONObject) {
                C466210I9w.LIZIZ(jSONObject);
            }

            @Override // X.InterfaceC21649819hN
            public final void LJJJI(C0I96 c0i96) {
                C0I92.LJIJJ = c0i96;
            }

            @Override // X.InterfaceC21649819hN
            public final void LJJJIL(boolean z) {
                this.LIZIZ = z;
            }

            @Override // X.InterfaceC21649819hN
            public final void LJJJJJ(int i) {
                C466210I9w.LJFF = i;
            }

            @Override // X.InterfaceC21649819hN
            public final void LJJJJL(String str) {
                C466210I9w.LJIJI = str;
            }

            @Override // X.InterfaceC21649819hN
            public final void setAnonymous(boolean z) {
                C0I8S.LIZJ = z;
            }

            @Override // X.InterfaceC21649819hN
            public final void setChannel(String str) {
                C466210I9w.LIZ = str;
            }

            @Override // X.InterfaceC21649819hN
            public final String LJIIIZ(Context context) {
                return C466210I9w.LJI(context);
            }

            @Override // X.InterfaceC21649819hN
            public final String LJIL(Context context) {
                return C465980I8z.LIZ(context);
            }

            @Override // X.InterfaceC21649819hN
            public final void LJJI(Context context) {
                C0I92.LJIIIZ(-1L, context);
            }

            @Override // X.InterfaceC21649819hN
            public final void LJJIJIIJI(C0I94 c0i94) {
                C0I92.LJIJI = c0i94;
                C466210I9w.LJIILL = c0i94;
            }

            @Override // X.InterfaceC21649819hN
            public final String LJJJJJL(Context context) {
                return C466210I9w.LIZLLL(context);
            }

            @Override // X.InterfaceC21649819hN
            public final void LJJII(DeviceRegisterManager.OnDeviceConfigUpdateListener onDeviceConfigUpdateListener) {
                if (onDeviceConfigUpdateListener == null) {
                    Object obj = C0I92.LJIJ;
                } else {
                    C0I92.LJJIIJZLJL.add(onDeviceConfigUpdateListener);
                }
            }

            @Override // X.InterfaceC21649819hN
            public final void LIZIZ(Account account) {
                InterfaceC465730I8a interfaceC465730I8a = C0IAI.LIZ;
                if (interfaceC465730I8a instanceof C0I8W) {
                    ((C0I8V) interfaceC465730I8a).LIZLLL(account);
                } else {
                    C0IAI.LIZJ = account;
                }
                C0IB8 c0ib8 = (C0IB8) C467250IDw.LIZ(C0IB8.class);
                if (c0ib8 != null) {
                    c0ib8.LJ();
                }
            }

            @Override // X.InterfaceC21649819hN
            public final void LJII(String str) {
                if (!StringUtils.isEmpty(str) && !str.equals(C466620IBl.LIZJ)) {
                    C466620IBl.LIZJ = str;
                }
            }

            @Override // X.InterfaceC21649819hN
            public final void LJIILIIL(String str) {
                if (!StringUtils.isEmpty(str) && !str.equals(C466620IBl.LIZIZ)) {
                    C466620IBl.LIZIZ = str;
                }
            }

            @Override // X.InterfaceC21649819hN
            public final String LJIJ(Context context) {
                if (this.LIZ == null && context != null) {
                    return KevaSpAopHook.getSharedPreferences(context, C0I8S.LIZ, 0).getString("openudid", null);
                }
                return LJJJJZI();
            }

            @Override // X.InterfaceC21649819hN
            public final String LJJIIZ(Context context) {
                if (this.LIZ == null && context != null) {
                    return KevaSpAopHook.getSharedPreferences(context, C0I8S.LIZ, 0).getString("clientudid", null);
                }
                return LIZJ();
            }

            @Override // X.InterfaceC21649819hN
            public final Map<String, String> LJJIJIL(Context context) {
                if (context == null) {
                    return Collections.emptyMap();
                }
                String string = C0I8S.LIZ(context).getString("device_token", "");
                HashMap map = new HashMap();
                map.put("x-tt-dt", string);
                return map;
            }

            @Override // X.InterfaceC21649819hN
            public final void LJJIJLIJ(boolean z) {
                C466210I9w.LJIILLIIL = z;
                if (C466210I9w.LJIIIZ != null) {
                    synchronized (C466210I9w.LJIILIIL) {
                        C466210I9w.LIZIZ(C466210I9w.LJIIIZ);
                    }
                }
            }

            @Override // X.InterfaceC21649819hN
            public final String LJJIZ(Context context) {
                if (this.LIZ == null && context != null) {
                    return KevaSpAopHook.getSharedPreferences(context, C0I8S.LIZ, 0).getString("device_id", "");
                }
                return getDeviceId();
            }

            @Override // X.InterfaceC21649819hN
            public final void LJJJJIZL(Bundle bundle) {
                if (bundle != null && bundle.size() > 0) {
                    Object obj = C0I92.LJIJ;
                    if (bundle.size() > 0) {
                        Bundle bundle2 = C0I92.LJIJJLI;
                        synchronized (bundle2) {
                            bundle2.putAll(bundle);
                        }
                    }
                }
            }

            @Override // X.InterfaceC21649819hN
            public final String LJJJJLL(Context context) {
                if (this.LIZ == null && context != null) {
                    return KevaSpAopHook.getSharedPreferences(context, C0I8S.LIZ, 0).getString("install_id", null);
                }
                return getInstallId();
            }

            @Override // X.InterfaceC21649819hN
            public final boolean LJJJJI(Context context) {
                C0IB8 c0ib8;
                if (context != null) {
                    if (TextUtils.isEmpty(C0IAI.LIZIZ)) {
                        C0IAI.LIZIZ = C466210I9w.LIZ;
                    }
                    if ("local_test".equals(C0IAI.LIZIZ) && (c0ib8 = (C0IB8) C467250IDw.LIZ(C0IB8.class)) != null) {
                        return c0ib8.LIZLLL();
                    }
                    return false;
                }
                return false;
            }

            @Override // X.InterfaceC21649819hN
            public final boolean LJ(boolean z) {
                LJFF = z;
                C0I8X c0i8x = this.LIZ;
                if (c0i8x == null) {
                    return false;
                }
                LJ = null;
                c0i8x.LJIIJ = null;
                c0i8x.LIZIZ = z;
                ((C0I8V) c0i8x.LJ).LIZ("device_id");
                ((C0I8V) c0i8x.LJ).LIZ("install_id");
                ((C0I8V) c0i8x.LJ).LIZ("clientudid");
                C0I8S.LIZ(c0i8x.LJFF).edit().remove("install_id").apply();
                Context context = c0i8x.LJFF;
                C466050I9g c466050I9g = C0IAF.LIZIZ.LIZ;
                if (c466050I9g != null) {
                    C454740Hld.LIZ(context, c466050I9g);
                } else {
                    KevaSpAopHook.getSharedPreferences(context, C454760Hlf.LIZJ(), 0).edit().putString("cdid", null).apply();
                    C465980I8z.LIZ = new C454770Hlg();
                }
                JSONObject jSONObject = new JSONObject();
                C466210I9w.LJIIIZ = null;
                C466210I9w.LJ(c0i8x.LJFF, jSONObject, z);
                c0i8x.LJII = jSONObject;
                return true;
            }

            @Override // X.InterfaceC21649819hN
            public final void LIZ(final Context context) {
                C466500IAz c466500IAz;
                C0I8X c0i8x = this.LIZ;
                c0i8x.getClass();
                c0i8x.LJII = new JSONObject();
                long jCurrentTimeMillis = System.currentTimeMillis();
                SharedPreferences sharedPreferencesLIZ = C0I8S.LIZ(c0i8x.LJFF);
                c0i8x.LIZJ = sharedPreferencesLIZ.getInt("last_config_version", 0);
                c0i8x.LJIIJ = sharedPreferencesLIZ.getString("install_id", "");
                boolean zEquals = TextUtils.equals(C466210I9w.LIZLLL(c0i8x.LJFF), sharedPreferencesLIZ.getString("dr_channel", null));
                if (c0i8x.LIZJ == C466210I9w.LJII() && zEquals) {
                    long j = sharedPreferencesLIZ.getLong("last_config_time", 0L);
                    if (j <= jCurrentTimeMillis) {
                        jCurrentTimeMillis = j;
                    }
                    boolean zIsBadId = NetUtil.isBadId(((C0I8V) c0i8x.LJ).LIZJ());
                    boolean zIsBadId2 = NetUtil.isBadId(c0i8x.LJIIJ);
                    if (!zIsBadId && !zIsBadId2) {
                        c0i8x.LJIIIIZZ = jCurrentTimeMillis;
                    }
                }
                boolean zLJ = C466210I9w.LJ(c0i8x.LJFF, c0i8x.LJII, c0i8x.LIZIZ);
                C0IA1 c0ia1 = C466420IAr.LIZ().LIZ;
                c0ia1.getClass();
                c0ia1.LIZJ = System.currentTimeMillis();
                if (!zLJ && Logger.debug()) {
                    throw new RuntimeException("init header error.");
                }
                C466220I9x c466220I9x = new C466220I9x(c0i8x);
                c0i8x.LJIIL = c466220I9x;
                ThreadMethodProxy.start(c466220I9x);
                if (C0IBQ.LIZ && (c466500IAz = (C466500IAz) C467250IDw.LIZ(C466500IAz.class)) != null) {
                    C0IAA c0iaa = c466500IAz.LIZ;
                    final JSONObject jSONObject = c0i8x.LJII;
                    c0iaa.getClass();
                    C0IAP.LIZIZ = System.currentTimeMillis();
                    final C0IA9 c0ia9 = c0iaa.LIZ.LIZJ;
                    c0ia9.getClass();
                    C0HH1.LIZJ.LIZIZ(new Object[0]).execute(new Runnable() { // from class: X.0IAh
                        public CallbackRunnable _d_p;
                        public final /* synthetic */ String b = "[device]";

                        @Override // java.lang.Runnable
                        public final void run() throws JSONException {
                            C0IAP.LIZJ = System.currentTimeMillis();
                            c0ia9.LJIIJ(jSONObject);
                            c0ia9.LJI(this.b);
                            c0ia9.LJII(this.b, DTraitRiskType.HIGH, Integer.MIN_VALUE);
                        }
                    });
                }
                C0IBY.LIZ = true;
                ThreadPlus.submitRunnable(new Runnable() { // from class: X.0IAm
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C0IBY.LIZIZ.LIZIZ(context).edit().putBoolean("_install_started_v2", true).apply();
                    }
                });
            }

            @Override // X.InterfaceC21649819hN
            public final void LJIILJJIL(String str, Object obj) {
                C466210I9w.LJIIIIZZ.put(str, obj);
            }

            @Override // X.InterfaceC21649819hN
            public final void LJJJJLI(String[] strArr, String[] strArr2) {
                if (strArr != null && strArr.length > 0 && !StringUtils.isEmpty(strArr[0])) {
                    C466430IAs.LIZ = strArr;
                }
                if (strArr2 != null && strArr2.length > 0) {
                    StringUtils.isEmpty(strArr2[0]);
                }
            }

            @Override // X.InterfaceC21649819hN
            public final void LJIIJJI(Context context, String str) {
                if (!StringUtils.isEmpty(str) && !str.equals(C466210I9w.LJIIJJI)) {
                    C466210I9w.LJIIJJI = str;
                    SharedPreferences.Editor editorEdit = C0I8S.LIZ(context).edit();
                    editorEdit.putString("user_agent", str);
                    editorEdit.commit();
                }
            }

            @Override // X.InterfaceC21649819hN
            public final void LJIJJ(Context context, boolean z) {
                C0IB8 c0ib8;
                if (context != null) {
                    if (TextUtils.isEmpty(C0IAI.LIZIZ)) {
                        C0IAI.LIZIZ = C466210I9w.LIZ;
                    }
                    if ("local_test".equals(C0IAI.LIZIZ) && (c0ib8 = (C0IB8) C467250IDw.LIZ(C0IB8.class)) != null) {
                        c0ib8.LJI();
                    }
                }
            }

            @Override // X.InterfaceC21649819hN
            public final void LJJJJ(Context context, JSONObject jSONObject) {
                C0I8X c0i8x = this.LIZ;
                if (c0i8x != null) {
                    c0i8x.getClass();
                    if (jSONObject != null) {
                        try {
                            c0i8x.LJIIJJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.dev4.co.RegisterServiceController", "saveAppTrack", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                        String str = c0i8x.LJIIJJI;
                        try {
                            SharedPreferences.Editor editorEdit = C0I8S.LIZ(context).edit();
                            editorEdit.putString("app_track", str);
                            editorEdit.commit();
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.dev4.ba.RegistrationHeaderHelper", "saveAppTrack", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    }
                }
            }

            @Override // X.InterfaceC21649819hN
            public final void LJIILLIIL(Context context, String str) {
                InterfaceC465730I8a c0i8w;
                if (this.LIZ != null) {
                    c0i8w = C0IAI.LIZ(context);
                } else {
                    c0i8w = new C0I8W(context, DeviceRegisterManager.isLocalTest());
                }
                if (c0i8w instanceof C0I8W) {
                    C0I8V c0i8v = (C0I8V) c0i8w;
                    c0i8v.getClass();
                    if (!TextUtils.isEmpty(str)) {
                        C0I8V.LJIIIIZZ = null;
                        C21657319ia.LIZ.LJIILJJIL("");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("clear_key_prefix");
                        sb.append(str);
                        String strRelease = StringBuilderCache.release(sb);
                        SharedPreferences sharedPreferencesLIZ = C0I8S.LIZ(context);
                        if (!sharedPreferencesLIZ.getBoolean(strRelease, false)) {
                            SharedPreferences.Editor editorEdit = sharedPreferencesLIZ.edit();
                            editorEdit.putBoolean(strRelease, true);
                            if (sharedPreferencesLIZ.contains("device_id")) {
                                editorEdit.remove("device_id");
                            }
                            if (sharedPreferencesLIZ.contains("install_id")) {
                                editorEdit.remove("install_id");
                            }
                            editorEdit.commit();
                            c0i8v.LIZJ.LIZIZ("device_id");
                            Logger.debug();
                        } else {
                            Logger.debug();
                        }
                        String str2 = LogUtils.TAG;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("DeviceParamsProvider#clear mCacheHandler.loadDeviceId()=");
                        sb2.append(c0i8v.LIZJ.LIZLLL("", ""));
                        LogUtils.d(str2, StringBuilderCache.release(sb2));
                    }
                }
                C0I8S.LIZ(context).edit().remove("device_token").commit();
            }

            @Override // X.InterfaceC21649819hN
            public final void LJIJJLI(Context context, Map map) {
                String strLIZJ;
                String strLIZJ2;
                if (map != null && this.LIZ != null) {
                    String strLJJJJZI = LJJJJZI();
                    if (strLJJJJZI != null) {
                        map.put("openudid", strLJJJJZI);
                    }
                    String strLIZJ3 = LIZJ();
                    if (strLIZJ3 != null) {
                        map.put("clientudid", strLIZJ3);
                    }
                    String installId = getInstallId();
                    if (installId != null) {
                        map.put("install_id", installId);
                    }
                    String deviceId = getDeviceId();
                    if (deviceId != null) {
                        map.put("device_id", deviceId);
                    }
                    C0I8X c0i8x = this.LIZ;
                    if (c0i8x == null) {
                        strLIZJ2 = KevaSpAopHook.getSharedPreferences(context, C0I8S.LIZ, 0).getString("klink_egdi", "");
                    } else {
                        strLIZJ2 = c0i8x.LIZJ();
                    }
                    if (!TextUtils.isEmpty(strLIZJ2)) {
                        map.put("klink_egdi", strLIZJ2);
                        return;
                    }
                    return;
                }
                if (this.LIZ == null && context != null) {
                    SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, C0I8S.LIZ, 0);
                    String string = sharedPreferences.getString("device_id", "");
                    if (!TextUtils.isEmpty(string)) {
                        map.put("device_id", string);
                    }
                    String string2 = sharedPreferences.getString("install_id", "");
                    if (!TextUtils.isEmpty(string2)) {
                        map.put("install_id", string2);
                    }
                    String string3 = KevaSpAopHook.getSharedPreferences(context, C0I8S.LIZIZ(), 0).getString("openudid", null);
                    if (!TextUtils.isEmpty(string3)) {
                        map.put("openudid", string3);
                    }
                    C0I8X c0i8x2 = this.LIZ;
                    if (c0i8x2 == null) {
                        strLIZJ = KevaSpAopHook.getSharedPreferences(context, C0I8S.LIZ, 0).getString("klink_egdi", "");
                    } else {
                        strLIZJ = c0i8x2.LIZJ();
                    }
                    if (!TextUtils.isEmpty(strLIZJ)) {
                        map.put("klink_egdi", strLIZJ);
                    }
                }
            }

            @Override // X.InterfaceC21649819hN
            public final void init(Context context, boolean z) {
                C0I9D c0i9d = new C0I9D(context);
                if (c0i9d.LIZLLL) {
                    C0I8S.LIZ(context).edit().remove("google_aid").remove("gaid_limited").apply();
                    C0I8V c0i8v = (C0I8V) C0IAI.LIZ(context);
                    C466210I9w.LJIIZILJ = c0i8v.LIZJ();
                    c0i8v.LIZ("openudid");
                    c0i8v.LIZ("clientudid");
                    c0i8v.LIZ("serial_number");
                    c0i8v.LIZ("sim_serial_number");
                    c0i8v.LIZ("udid");
                    c0i8v.LIZ("udid_list");
                    c0i8v.LIZ("device_id");
                    DeviceRegisterManager.clearDidAndIid(context, "clearMigrationInfo");
                }
                LogUtils.d(LogUtils.TAG, "MigrateDetector#disableComponent");
                c0i9d.LIZIZ.setComponentEnabledSetting(c0i9d.LIZJ, 2, 1);
                c0i9d.LIZ.edit().putInt("component_state", 2).apply();
                C0ICE.LIZJ(context).LIZIZ();
                C0I8X c0i8x = new C0I8X(context, z);
                this.LIZ = c0i8x;
                C466430IAs.LIZIZ = this.LIZIZ;
                C466210I9w.LJIILJJIL = c0i8x;
            }

            @Override // X.InterfaceC21649819hN
            public final boolean LJFF(Context context, JSONObject jSONObject, boolean z) {
                return C466210I9w.LJ(context, jSONObject, z);
            }

            @Override // X.InterfaceC21649819hN
            public final Map<String, String> LJJIJIIJIL(String str, DTraitRiskType dTraitRiskType, int i) {
                if (this.LIZ == null) {
                    return new HashMap();
                }
                C466500IAz c466500IAz = (C466500IAz) C467250IDw.LIZ(C466500IAz.class);
                if (c466500IAz != null) {
                    return c466500IAz.LIZ.LIZ(str, dTraitRiskType, i);
                }
                return new HashMap();
            }

            @Override // X.InterfaceC21649819hN
            public final void LJJJ(boolean z, long j, InterfaceC466570IBg interfaceC466570IBg) {
                LJFF = z;
                final C0I8X c0i8x = this.LIZ;
                if (c0i8x == null) {
                    return;
                }
                synchronized (c0i8x) {
                    c0i8x.LIZIZ = z;
                    c0i8x.LJIIIIZZ = 0L;
                    C466220I9x c466220I9x = c0i8x.LJIIL;
                    if (c466220I9x != null) {
                        c466220I9x.u = 0;
                    }
                    C466210I9w.LJIIIZ = null;
                    JSONObject jSONObject = new JSONObject();
                    C466210I9w.LJ(c0i8x.LJFF, jSONObject, c0i8x.LIZIZ);
                    c0i8x.LJII = jSONObject;
                    c0i8x.LJIILIIL = interfaceC466570IBg;
                    c0i8x.LJIIIIZZ();
                }
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "RegisterServiceController_resetDidWhenSwitchChildMode");
                transmitHandler.postDelayed(new Runnable() { // from class: X.0IBB
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        synchronized (c0i8x) {
                            if (c0i8x.LJIILIIL != null) {
                                c0i8x.LJIILIIL.onTimeout();
                                c0i8x.LJIILIIL = null;
                            }
                        }
                    }
                }, j);
            }
        };
        oldApi = interfaceC21649819hN;
        api = interfaceC21649819hN;
        mBdtrackerApi = new C466710IBu();
        sIsBoe = false;
    }

    public static String com_ss_android_deviceregister_DeviceRegisterManager_com_ss_android_ugc_aweme_lancet_AppLogLancet_getDeviceId() {
        Application application;
        if (!AppLogLancet.hadInit && (application = ApplicationHolder.getApplication()) != null) {
            return KevaSpAopHook.getSharedPreferences(application, C0I8S.LIZ, 0).getString("device_id", "");
        }
        if (TextUtils.isEmpty(AppLogLancet.sServerDid) || !GetServerDidOptAB.LIZ()) {
            AppLogLancet.sServerDid = com_ss_android_deviceregister_DeviceRegisterManager__getDeviceId$___twin___();
        }
        return AppLogLancet.sServerDid;
    }

    public static void checkPermissionBeforeCallSensitiveApi(boolean z) {
        sCheckPermissionBeforeCallSensitiveApi = z;
    }

    public static void setEdgiRetryInterval(int i) {
        egdiRetryInterval = i;
    }

    public static void setEnableGetEdgi(boolean z) {
        enableGetEgdi = z;
    }

    public static void setEnableTimezoneOpt(boolean z) {
        enableTimezoneOpt = z;
    }

    public static void setEnableTryWaitDeviceInitMethodOpt(boolean z) {
        enableTryWaitDeviceInitMethodOpt = z;
    }

    public static void setIsEnableIpv6(boolean z) {
        isEnableIpv6 = z;
    }

    public static void setIsEnablePassFinger(boolean z) {
        isEnablePassFinger = z;
    }

    public static void setOpenBpea(boolean z) {
        sOpenBpea = z;
    }

    public static void setRetryCount(int i) {
        sRetryCount = i;
    }

    public static void setSensitiveApiCallback(InterfaceC453340HjN interfaceC453340HjN) {
        sSensitiveApiCallback = interfaceC453340HjN;
    }

    public static void setExecutor(C21653519hy c21653519hy) {
    }

    public static void com_ss_android_deviceregister_DeviceRegisterManager__getSSIDs$___twin___(Map<String, String> map) {
        api.LJIJJLI(sContext, map);
    }

    public static void filterHeader(JSONObject jSONObject) {
        api.LJJIIZI(jSONObject);
    }

    public static String getCdid(Context context) {
        return api.LJIL(context);
    }

    public static String getChannel(Context context) {
        return api.LJJJJJL(context);
    }

    public static String getSigHash(Context context) {
        return C466210I9w.LJFF(context);
    }

    public static String getUserAgent(Context context) {
        return api.LJIIIZ(context);
    }

    public static boolean isNewUserMode(Context context) {
        return api.LJJJJI(context);
    }

    public static void onPause(Context context) {
        api.onPause();
    }

    public static void onResume(Context context) {
        api.onResume();
    }

    public static void setAdIdConfig(InterfaceC465910I8s interfaceC465910I8s) {
        if (interfaceC465910I8s == null) {
            return;
        }
        sAdIdConfig = interfaceC465910I8s;
    }

    public static void setAppLanguage(String str) {
        api.LJIILIIL(str);
    }

    public static void setFakePackage(String str) {
        api.LJJJJL(str);
    }

    public static void setILogDepend(C0I94 c0i94) {
        api.LJJIJIIJI(c0i94);
    }

    public static void setInitWithActivity(boolean z) {
        api.LJJJIL(z);
    }

    public static void setIsBoe(boolean z) {
        sIsBoe = z;
        C466710IBu.LJIIJ = z;
    }

    public static void setPreInstallChannelCallback(C0I96 c0i96) {
        api.LJJJI(c0i96);
    }

    public static void setSDKVersion(String str) {
        oldApi.LJIJI(str);
    }

    public static void addCustomerHeaser(Bundle bundle) {
        bundle.remove("_debug_flag");
        api.LJJJJIZL(bundle);
    }

    public static void addOnDeviceConfigUpdateListener(OnDeviceConfigUpdateListener onDeviceConfigUpdateListener) {
        api.LJJII(onDeviceConfigUpdateListener);
        if (sOldUpload) {
            oldApi.LJJII(onDeviceConfigUpdateListener);
        }
    }

    private void onCreate(Context context) {
        api.LIZ(context);
        if (sOldUpload) {
            oldApi.LIZ(context);
        }
    }

    public static void setAnonymous(boolean z) {
        api.setAnonymous(z);
        if (sOldUpload) {
            oldApi.setAnonymous(z);
        }
    }

    public static void setAntiCheatingSwitch(boolean z) {
        api.LJJIJL(z);
        if (sOldUpload) {
            oldApi.LJJIJL(z);
        }
    }

    public static void setAppRegion(String str) {
        api.LJII(str);
        if (sOldUpload) {
            oldApi.LJII(str);
        }
    }

    public static void setChildModeBeforeInit(boolean z) {
        api.LJIIJ(z);
        if (sOldUpload) {
            oldApi.LJIIJ(z);
        }
    }

    public static void setCustomMonitor(InterfaceC21653619hz interfaceC21653619hz) {
        api.LJIILL();
        if (sOldUpload) {
            oldApi.LJIILL();
        }
    }

    public static void setDeviceCategory(DeviceCategory deviceCategory) {
        api.LIZLLL(deviceCategory);
        if (sOldUpload) {
            oldApi.LIZLLL(deviceCategory);
        }
    }

    public static void setForbidReportPhoneDetailInfo(boolean z) {
        api.LJJIJLIJ(z);
        if (sOldUpload) {
            oldApi.LJJIJLIJ(z);
        }
    }

    public static void setLocalTest(boolean z) {
        api.LJIIZILJ(z);
        if (sOldUpload) {
            oldApi.LJIIZILJ(z);
        }
    }

    public static void setSwitchToBdtracker(boolean z) {
        sSwitchToBdtracker = z ? 1 : 0;
        if (z) {
            api = mBdtrackerApi;
        }
    }

    public static void setTouristMode(boolean z) {
        if (z) {
            C466420IAr.LIZ().LIZ.LJIIZILJ = 1;
        }
        sIsTouristMode = z;
    }

    public static boolean clearWhenSwitchChildMode(boolean z) {
        DeviceRegisterManager deviceRegisterManager = sInstance;
        if (hasInit() && deviceRegisterManager != null) {
            return api.LJ(z);
        }
        api.LJIIJ(z);
        return false;
    }

    public static void setAppId(int i) {
        api.LJJJJJ(i);
        if (sOldUpload || getSwitchToBdtracker()) {
            oldApi.LJJJJJ(i);
        }
    }

    public static void setAppVersionMinor(String str) {
        sAppVersionMinor = str;
        api.LJJJJZ();
        if (sOldUpload || getSwitchToBdtracker()) {
            oldApi.LJJJJZ();
        }
    }

    public static void setChannel(String str) {
        api.setChannel(str);
        if (sOldUpload || getSwitchToBdtracker()) {
            oldApi.setChannel(str);
        }
    }

    public static void setContext(Context context) {
        C0IA1 c0ia1 = C466420IAr.LIZ().LIZ;
        c0ia1.getClass();
        c0ia1.LIZ = System.currentTimeMillis();
        sContext = context.getApplicationContext();
    }

    public static void setCustomVersion(String str) {
        api.LJJIIJZLJL(str);
        if (sOldUpload || getSwitchToBdtracker()) {
            oldApi.LJJIIJZLJL(str);
        }
    }

    public static void setReleaseBuild(String str) {
        api.LJJIFFI(str);
        if (getSwitchToBdtracker()) {
            oldApi.LJJIFFI(str);
        }
    }

    public static void setAppContext(AppContext appContext) {
        C0IA1 c0ia1 = C466420IAr.LIZ().LIZ;
        c0ia1.getClass();
        c0ia1.LIZ = System.currentTimeMillis();
        api.LJI(appContext);
        NetUtil.setAppContext(appContext);
        if (sOldUpload || getSwitchToBdtracker()) {
            C466730IBw.LIZLLL = appContext;
            oldApi.LJI(appContext);
        }
    }

    public static void com_ss_android_deviceregister_DeviceRegisterManager_com_ss_android_ugc_aweme_lancet_AppLogLancet_getSSIDs(Map map) {
        Application application;
        if (!AppLogLancet.hadInit && (application = ApplicationHolder.getApplication()) != null) {
            SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(application, C0I8S.LIZ, 0);
            String string = sharedPreferences.getString("device_id", "");
            if (!TextUtils.isEmpty(string)) {
                map.put("device_id", string);
            }
            String string2 = sharedPreferences.getString("install_id", "");
            if (!TextUtils.isEmpty(string2)) {
                map.put("install_id", string2);
            }
            String string3 = KevaSpAopHook.getSharedPreferences(application, C0I8S.LIZIZ(), 0).getString("openudid", null);
            if (!TextUtils.isEmpty(string3)) {
                map.put("openudid", string3);
            }
        }
        com_ss_android_deviceregister_DeviceRegisterManager__getSSIDs$___twin___(map);
    }

    public static void saveAppTrack(Context context, JSONObject jSONObject) {
        api.LJJJJ(context, jSONObject);
    }

    public static void setContextAndUploader(Context context, InterfaceC21653319hw interfaceC21653319hw) {
        api.LJJIL();
    }

    public static void setSharedStorageConfig(boolean z, boolean z2) {
        sNeedSharedStorage = z;
        sDeleteSharedStorage = z2;
    }

    public static void addCustomHeader(String str, Object obj) {
        api.LJIILJJIL(str, obj);
        if (sOldUpload) {
            oldApi.LJIILJJIL(str, obj);
        }
    }

    public static void clearDidAndIid(Context context, String str) {
        api.LJIILLIIL(context, str);
        if (sOldUpload) {
            oldApi.LJIILLIIL(context, str);
        }
    }

    public static void setAccount(Context context, Account account) {
        api.LIZIZ(account);
        if (sOldUpload) {
            oldApi.LIZIZ(account);
        }
    }

    public static void setDeviceRegisterURL(String[] strArr, String[] strArr2) {
        api.LJJJJLI(strArr, strArr2);
        if (sOldUpload) {
            oldApi.LJJJJLI(strArr, strArr2);
        }
    }

    public static void setNewUserMode(Context context, boolean z) {
        api.LJIJJ(context, z);
        if (sOldUpload) {
            oldApi.LJIJJ(context, z);
        }
    }

    public static void updateUserAgentString(Context context, String str) {
        api.LJIIJJI(context, str);
        if (sOldUpload) {
            oldApi.LJIIJJI(context, str);
        }
    }

    public static void setSwitchToBdtracker(boolean z, boolean z2) {
        sSwitchToBdtracker = z ? 1 : 0;
        if (z) {
            api = mBdtrackerApi;
            sOldUpload = z2;
            Bundle bundle = new Bundle();
            bundle.putBoolean("_debug_flag", true);
            oldApi.LJJJJIZL(bundle);
        }
    }

    public DeviceRegisterManager(boolean z, boolean z2) {
        try {
            api.init(sContext, z);
            if (sOldUpload) {
                oldApi.init(sContext, z);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.dev4.DeviceRegisterManager", "<i", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void enableEarlyRegisterNewUserModeService(Context context, String str) {
        try {
            if (TextUtils.equals(str, "local_test") && C467250IDw.LIZ(C0IB8.class) == null) {
                C467250IDw.LIZ.put(C0IB8.class, (C0IB8) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.deviceregister.newuser.NewUserModeManager").getConstructor(Context.class).newInstance(context));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dev4.DeviceRegisterManager", "enableEarlyRegisterNewUserModeService", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void activeUser(Context context, String str, String str2) {
        api.LJIIL();
    }

    public static void com_ss_android_deviceregister_DeviceRegisterManager_com_ss_android_ugc_aweme_lancet_AppLogLancet_init(Context context, boolean z, boolean z2) {
        com_ss_android_deviceregister_DeviceRegisterManager__init$___twin___(context, z, z2);
        AppLogLancet.hadInit = true;
    }

    public static void com_ss_android_deviceregister_DeviceRegisterManager_com_ss_android_ugc_aweme_lancet_DeviceRegisterManagerLancet_init(Context context, boolean z, boolean z2) {
        com_ss_android_deviceregister_DeviceRegisterManager_com_ss_android_ugc_aweme_lancet_AppLogLancet_init(context, z, z2);
        DeviceRegisterManagerLancet.hadInit = true;
    }

    public static Map<String, String> getDTrait(String str, DTraitRiskType dTraitRiskType, int i) {
        return api.LJJIJIIJIL(str, dTraitRiskType, i);
    }

    public static boolean getHeader(Context context, JSONObject jSONObject, boolean z) {
        return api.LJFF(context, jSONObject, z);
    }

    public static boolean getOldHeader(Context context, JSONObject jSONObject, boolean z) {
        return oldApi.LJFF(context, jSONObject, z);
    }

    public static void resetDidWhenSwitchChildMode(boolean z, long j, InterfaceC466570IBg interfaceC466570IBg) {
        DeviceRegisterManager deviceRegisterManager = sInstance;
        if (hasInit() && deviceRegisterManager != null) {
            api.LJJJ(z, j, interfaceC466570IBg);
        } else {
            api.LJIIJ(z);
        }
    }

    public static void com_ss_android_deviceregister_DeviceRegisterManager__init$___twin___(Context context, boolean z, boolean z2) {
        if (context != null) {
            C0IA1 c0ia1 = C466420IAr.LIZ().LIZ;
            c0ia1.getClass();
            c0ia1.LIZIZ = System.currentTimeMillis();
            sInitGuard = true;
            if (context instanceof Activity) {
                setInitWithActivity(true);
            }
            sContext = context.getApplicationContext();
            if (sInstance == null) {
                synchronized (DeviceRegisterManager.class) {
                    if (sInstance == null) {
                        C466500IAz c466500IAz = new C466500IAz(context);
                        C467250IDw.LIZ.put(C466500IAz.class, c466500IAz);
                        if (C0IBQ.LIZ) {
                            final C0IA9 c0ia9 = c466500IAz.LIZ.LIZ.LIZJ;
                            c0ia9.LJIILL.post(new Runnable() { // from class: X.0IA7
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() throws JSONException {
                                    boolean z3;
                                    C0IA9 c0ia92;
                                    int i;
                                    String strLIZ = c0ia9.LIZJ.LIZ("d_data");
                                    JSONObject jSONObject = new JSONObject();
                                    if (TextUtils.isEmpty(strLIZ)) {
                                        JSONObject jSONObject2 = new JSONObject();
                                        try {
                                            JSONObject jSONObject3 = new JSONObject();
                                            jSONObject3.putOpt("aid", Integer.valueOf(C466210I9w.LIZJ()));
                                            jSONObject3.putOpt("os", "android");
                                            jSONObject3.putOpt("os_version", Build.VERSION.RELEASE);
                                            jSONObject3.putOpt("device_brand", Build.BRAND);
                                            jSONObject3.putOpt("device_type", Build.MODEL);
                                            jSONObject3.putOpt("device_platform", "android");
                                            jSONObject2.putOpt("fetch_config", Boolean.TRUE);
                                            jSONObject2.putOpt("client_time", Long.valueOf(System.currentTimeMillis() / 1000));
                                            jSONObject2.putOpt("header", C465320I6l.LIZ(jSONObject3));
                                            Context context2 = c0ia9.LIZIZ;
                                            SharedPreferences sharedPreferencesLIZ = C0I8S.LIZ(context2);
                                            if (sharedPreferencesLIZ.contains("device_id") && sharedPreferencesLIZ.contains("install_id") && (TextUtils.isEmpty(sharedPreferencesLIZ.getString("device_id", "")) || TextUtils.isEmpty(sharedPreferencesLIZ.getString("install_id", "")))) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            jSONObject = C0IAK.LIZIZ(context2, jSONObject2, z3);
                                            if ((!jSONObject.has("message") || !jSONObject.optString("message", "").equals("ok")) && (i = (c0ia92 = c0ia9).LJIILLIIL) < 3) {
                                                c0ia92.LJIILLIIL = i + 1;
                                                c0ia92.LJIILL.postDelayed(this, 30000L);
                                                C0IAC.LIZJ(DTraitLogLevel.ERROR, "[device]", "pre_handle_config", String.format("fetch config error, retry:%s, interval:%s", Integer.valueOf(c0ia9.LJIILLIIL), 30000), null);
                                            }
                                            Logger.debug();
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.s.a.dev4.dtrait.ha.DTraitFactorHandlerImpl$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                        }
                                    } else {
                                        try {
                                            jSONObject.putOpt("message", "ok");
                                            jSONObject.putOpt("data", strLIZ);
                                        } catch (JSONException e2) {
                                            CatcherTrace.reportThrowable(e2, "c.s.a.dev4.dtrait.ha.DTraitFactorHandlerImpl$1", "ru", "org/json/JSONException", ProfileManager.VERSION);
                                        }
                                    }
                                    c0ia9.LIZLLL.LIZJ(jSONObject);
                                }
                            });
                        }
                        sInstance = new DeviceRegisterManager(z, z2);
                        sInstance.onCreate(context);
                    }
                }
            }
            Logger.debug();
            return;
        }
        throw new IllegalArgumentException("context = null");
    }
}
