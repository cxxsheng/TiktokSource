package com.bytedance.ug.sdk.deeplink;

import X.C21712919rY;
import X.C21713019rZ;
import X.C21720419sl;
import X.C21720919sq;
import X.C21721219st;
import X.C21721319su;
import X.C21722419t5;
import X.C21722719t8;
import X.C21722819t9;
import X.C21723519tG;
import X.C21723619tH;
import X.C21724619tR;
import X.C21728919u8;
import X.C21729119uA;
import X.C21729819uH;
import X.C21729919uI;
import X.C440010H7c;
import X.C455620Hn3;
import X.C462740HyX;
import X.C462750HyY;
import X.InterfaceC1255730ifo;
import X.InterfaceC1256060igL;
import X.InterfaceC1270360j3P;
import X.InterfaceC21721119ss;
import X.InterfaceC21721819sz;
import X.InterfaceC21728419u3;
import X.InterfaceC21729419uD;
import X.InterfaceC21729519uE;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.applog.AppLog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.deeplink.CallBackForAppLink;
import com.bytedance.ug.sdk.deeplink.IZlinkDepend;
import com.bytedance.ug.sdk.deeplink.UriType;
import com.bytedance.ug.sdk.deeplink.ZlinkDependAbility;
import com.bytedance.ug.sdk.deeplink.interfaces.IExecutor;
import com.bytedance.ug.sdk.deeplink.interfaces.INetwork;
import com.bytedance.ug.sdk.deeplink.market.OpenMarketCallback;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public final class ZlinkApi {
    public static final ZlinkApi INSTANCE = new ZlinkApi();
    public static final AtomicBoolean isInited = new AtomicBoolean(false);

    public final C21712919rY getLaunchLogManager() {
        C21712919rY c21712919rY = C21713019rZ.LIZ;
        Intrinsics.checkExpressionValueIsNotNull(c21712919rY, "LaunchLogManager.getInstance()");
        return c21712919rY;
    }

    public final boolean isInited() {
        return isInited.get();
    }

    public final InterfaceC1256060igL getClipboardHandler() {
        return (InterfaceC1256060igL) C21722819t9.LIZ(InterfaceC1256060igL.class, true);
    }

    public final InterfaceC21729519uE getFissionHandler() {
        return (InterfaceC21729519uE) C21722819t9.LIZ(InterfaceC21729519uE.class, true);
    }

    public final void setForbiddenClipboardByHost(boolean z) {
        ZlinkDependAbility zlinkDependAbility = C21721219st.LIZ;
        if (zlinkDependAbility != null) {
            zlinkDependAbility.setForbiddenClipboardByHost(z);
        }
    }

    public final void init(ZlinkDependAbility zlinkDependAbility) {
        if (isInited.compareAndSet(false, true)) {
            doInit(zlinkDependAbility);
        }
    }

    public final void parseNewIntent(Intent intent) {
        if (!isInited()) {
            return;
        }
        C21729119uA.LIZ.LIZIZ(C21722719t8.LIZ(), intent);
    }

    private final void doInit(ZlinkDependAbility zlinkDependAbility) throws JSONException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!C21729819uH.LIZ) {
            C462740HyX.LIZ("DebugChecker", "please call {@Link ZlinkApi#registerLifeCycle first}");
        }
        if (zlinkDependAbility != null) {
            if (zlinkDependAbility.isDebug()) {
                if (zlinkDependAbility.getApplication() != null) {
                    if (zlinkDependAbility.getZlinkDepend() != null) {
                        if (C455620Hn3.LIZ(INetwork.class) != null) {
                            if (C455620Hn3.LIZ(IExecutor.class) != null) {
                                if (zlinkDependAbility.getEnableClipboardOutside() && C455620Hn3.LIZ(InterfaceC21728419u3.class) == null) {
                                    throw new IllegalArgumentException("enableClipboardOutside is true but not config com.bytedance.ug.sdk.deeplink.interfaces.IClipboard.class");
                                }
                            } else {
                                throw new IllegalStateException("The interface IExecutor must be implemented and injected before invoking the build method !");
                            }
                        } else {
                            throw new IllegalStateException("The interface INetwork must be implemented and injected before invoking the build method !");
                        }
                    } else {
                        throw new IllegalStateException("The IZlinkDepend must be implemented and injected before invoking the build method !");
                    }
                } else {
                    throw new IllegalStateException("The Application must be injected before invoking the build method !");
                }
            }
            C21721219st.LIZ = zlinkDependAbility;
            C21722719t8.LIZ = zlinkDependAbility.getApplication();
            if (!C440010H7c.LIZIZ(C21722719t8.LIZ())) {
                return;
            }
            List<WeakReference<InterfaceC21721119ss>> list = C21720919sq.LIZ;
            String str = C21720419sl.LIZ;
            C462750HyY.LIZIZ(new Runnable() { // from class: X.19sp
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    boolean z;
                    long j;
                    String str2 = C21720419sl.LIZ;
                    C462740HyX.LIZ(str2, "updateSettingsIfNeed()....");
                    IZlinkDepend iZlinkDependLIZ = C21721219st.LIZ();
                    boolean z2 = false;
                    if (iZlinkDependLIZ != null) {
                        z = iZlinkDependLIZ.settingsRefactorEnable();
                    } else {
                        z = false;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("settingsRefactorEnable = ");
                    sb.append(z);
                    C462740HyX.LIZJ(str2, StringBuilderCache.release(sb));
                    if (!z) {
                        C21720719so.LIZ("init");
                        return;
                    }
                    Application applicationLIZ = C21722719t8.LIZ();
                    if (C20341814bt.LIZIZ(applicationLIZ).length() > 0) {
                        z2 = true;
                    }
                    SharedPreferences sharedPreferencesLIZ = C20341814bt.LIZ(applicationLIZ);
                    if (sharedPreferencesLIZ != null) {
                        j = sharedPreferencesLIZ.getLong("key_settings_lastest_update_time", 0L);
                    } else {
                        j = 0;
                    }
                    long jOptLong = C20341814bt.LIZIZ(applicationLIZ).optLong("update_settings_interval", 3600L);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("hasCache = ");
                    sb2.append(z2);
                    sb2.append(", lastestUpdateTime = ");
                    sb2.append(j);
                    sb2.append(", updateInterval = ");
                    sb2.append(jOptLong);
                    C462740HyX.LIZJ(str2, StringBuilderCache.release(sb2));
                    if (z2 && j > 0 && jOptLong > 0 && System.currentTimeMillis() - j <= 1000 * jOptLong) {
                        C21720419sl.LIZIZ(jOptLong);
                    } else {
                        C21720719so.LIZ("init");
                    }
                }
            });
            C21724619tR c21724619tR = C21728919u8.LIZ;
            InterfaceC21729419uD interfaceC21729419uD = new InterfaceC21729419uD() { // from class: X.19t6
                @Override // X.InterfaceC21729419uD
                public final void onBack() {
                    C462740HyX.LIZ("ZlinkApi", "ZlinkApi onBack reset uri type");
                    C21722719t8.LIZIZ = UriType.ILLEGAL;
                    CopyOnWriteArrayList<Uri> copyOnWriteArrayList = C21729619uF.LIZ;
                    if (copyOnWriteArrayList != null) {
                        copyOnWriteArrayList.clear();
                    }
                }

                @Override // X.InterfaceC21729419uD
                public final void onFront(Activity activity) {
                    boolean zIsConfirmedPrivacy;
                    boolean z;
                    boolean z2;
                    ZlinkDependAbility zlinkDependAbility2;
                    IZlinkDepend iZlinkDependLIZ = C21721219st.LIZ();
                    if (iZlinkDependLIZ != null) {
                        zIsConfirmedPrivacy = iZlinkDependLIZ.isConfirmedPrivacy();
                    } else {
                        zIsConfirmedPrivacy = true;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("isPrivacyConfirmed is ");
                    sb.append(zIsConfirmedPrivacy);
                    sb.append(",sAutoCheck is ");
                    ZlinkDependAbility zlinkDependAbility3 = C21721219st.LIZ;
                    if (zlinkDependAbility3 != null && zlinkDependAbility3.getAutoCheck()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    sb.append(z);
                    sb.append(",the settings request is returned : ");
                    List<WeakReference<InterfaceC21721119ss>> list2 = C21720919sq.LIZ;
                    sb.append(C21720719so.LIZ.get());
                    sb.append(", isRequestedOrHasSettingsCache: ");
                    sb.append(C21720919sq.LIZIZ());
                    sb.append(" when canTryAutoCheck is called");
                    C462740HyX.LIZ("ZlinkApi", StringBuilderCache.release(sb));
                    if (zIsConfirmedPrivacy && (zlinkDependAbility2 = C21721219st.LIZ) != null && zlinkDependAbility2.getAutoCheck()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("ZlinkApi onFront, autoCheck=");
                    sb2.append(z2);
                    C462740HyX.LIZ("ZlinkApi", StringBuilderCache.release(sb2));
                    if (activity != null && C21722419t5.LIZIZ.compareAndSet(false, true)) {
                        try {
                            Field declaredField = Activity.class.getDeclaredField("mReferrer");
                            declaredField.setAccessible(true);
                            C21722419t5.LIZ = "com.baidu.searchbox".equals((String) declaredField.get(activity));
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.ug.sd.dee.ut.CommonUtils", "recordFromBaiduWhenColdStart", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                    if (z2) {
                        if (C21720919sq.LIZIZ()) {
                            C462750HyY.LJI(RunnableC21724319tO.a);
                            return;
                        }
                        C21722619t7 c21722619t7 = C21722719t8.LIZJ;
                        if (c21722619t7 == null) {
                            return;
                        }
                        for (WeakReference<InterfaceC21721119ss> weakReference : C21720919sq.LIZ) {
                            if (weakReference != null && weakReference.get() == c21722619t7) {
                                return;
                            }
                        }
                        C21720919sq.LIZ.add(new WeakReference<>(c21722619t7));
                        return;
                    }
                    C462740HyX.LIZ("ZlinkApi", "callBackForCheckClipboard is called when canTryAutoCheck return false");
                    C21722019t1.LIZ(null, "", "", false);
                }
            };
            c21724619tR.getClass();
            if (c21724619tR.LIZ) {
                interfaceC21729419uD.onFront(c21724619tR.LIZ());
            } else {
                c21724619tR.LIZ();
                interfaceC21729419uD.onBack();
            }
            if (!c21724619tR.LIZJ.contains(interfaceC21729419uD)) {
                c21724619tR.LIZJ.add(interfaceC21729419uD);
            }
            C462750HyY.LJI(new Runnable() { // from class: X.19tP
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ZlinkDependAbility zlinkDependAbility2;
                    Iterator it = ((CopyOnWriteArraySet) C21722019t1.LIZLLL).iterator();
                    while (it.hasNext()) {
                        InterfaceC21729719uG interfaceC21729719uG = (InterfaceC21729719uG) it.next();
                        if (interfaceC21729719uG != null) {
                            interfaceC21729719uG.LIZ();
                        }
                    }
                    C21724019tL c21724019tL = C21729319uC.LIZ;
                    final Application application = C21722719t8.LIZ;
                    c21724019tL.getClass();
                    if (application != null && (zlinkDependAbility2 = C21721219st.LIZ) != null && zlinkDependAbility2.isEnableHuaWeiReferrer()) {
                        IZlinkDepend iZlinkDependLIZ = C21721219st.LIZ();
                        if (iZlinkDependLIZ != null && TextUtils.isEmpty(iZlinkDependLIZ.getDeviceId())) {
                            if (C440010H7c.LIZIZ(application)) {
                                try {
                                    if (C21727919ty.a == null) {
                                        synchronized (C21727919ty.class) {
                                            if (C21727919ty.a == null) {
                                                C21727919ty.a = new C21727919ty();
                                            }
                                        }
                                    }
                                    DeviceRegisterManager.addOnDeviceConfigUpdateListener(C21727919ty.a);
                                    return;
                                } catch (NoClassDefFoundError e) {
                                    CatcherTrace.reportThrowable(e, "c.b.ug.sd.dee.HuaWeiReferrerHelper", "addDidCallBack", "java/lang/NoClassDefFoundError", ProfileManager.VERSION);
                                    try {
                                        AppLog.addDataObserver(C21727319ts.LIZ());
                                        return;
                                    } catch (NoClassDefFoundError e2) {
                                        CatcherTrace.reportThrowable(e2, "c.b.ug.sd.dee.HuaWeiReferrerHelper", "addDidCallBack", "java/lang/NoClassDefFoundError", ProfileManager.VERSION);
                                        return;
                                    }
                                }
                            }
                            return;
                        }
                        C462750HyY.LIZ(new Runnable() { // from class: X.19u1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C21729319uC.LIZ.LIZ(application);
                            }
                        });
                    }
                }
            });
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("register_lifecycle_cost", C21721319su.LIZ).put("time_consume", jCurrentTimeMillis2);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.dee.ut.EventUtil", "sendZlinkSdkInitEvent", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            C21721319su.LIZ("zlink_sdk_init", jSONObject);
            return;
        }
        throw new IllegalStateException("ZlinkDependAbility has not been built before the invocation of the init method");
    }

    public final <T extends InterfaceC1255730ifo> ZlinkApi registerApi(Class<T> cls, T t2) {
        C21722819t9.LIZ.put(cls, t2);
        return this;
    }

    public final void registerLifeCycle(Application application, boolean z) {
        boolean zLIZIZ = C440010H7c.LIZIZ(application);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("registerLifeCycle isMainProcess ");
        sb.append(zLIZIZ);
        C462740HyX.LIZ("ZlinkApi", StringBuilderCache.release(sb));
        if (zLIZIZ) {
            C21729819uH.LIZ = true;
            long jCurrentTimeMillis = System.currentTimeMillis();
            C21722419t5.LJ = z;
            C21722719t8.LIZ = application;
            application.registerActivityLifecycleCallbacks(C21728919u8.LIZ.LIZLLL);
            C21721319su.LIZ = System.currentTimeMillis() - jCurrentTimeMillis;
        }
    }

    public final boolean isZlink(Uri uri, SchemeType schemeType) {
        if (uri == null) {
            return false;
        }
        if (!isInited()) {
            C462740HyX.LIZIZ("ZlinkApi", "call it after init");
            return false;
        }
        int i = C21729919uI.LIZ[schemeType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return false;
                    }
                    return C21723619tH.LIZLLL(uri);
                }
                return C21723619tH.LJ(uri);
            }
            return C21723519tG.LJ(uri);
        }
        if (!C21723519tG.LJ(uri) && !C21723619tH.LJ(uri) && !C21723619tH.LIZLLL(uri)) {
            return false;
        }
        return true;
    }

    public final void tryOpenMarket(Context context, String str, OpenMarketCallback openMarketCallback) {
        if (!isInited()) {
            C462740HyX.LIZIZ("ZlinkApi", "call it after init");
            openMarketCallback.openMarketFail("call it after init");
            return;
        }
        InterfaceC1270360j3P interfaceC1270360j3P = (InterfaceC1270360j3P) C21722819t9.LIZ(InterfaceC1270360j3P.class, true);
        if (interfaceC1270360j3P == null) {
            openMarketCallback.openMarketFail("please call register IMarketHandler first");
        } else {
            interfaceC1270360j3P.LIZIZ(context, str, openMarketCallback);
        }
    }

    public final void generateCBToken(final String str, final String str2, final InterfaceC21721819sz interfaceC21721819sz, final boolean z) {
        C462750HyY.LIZ(new Runnable() { // from class: X.19sy
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                final String str3 = str;
                final String str4 = str2;
                final boolean z2 = z;
                final InterfaceC21721819sz interfaceC21721819sz2 = interfaceC21721819sz;
                if (str3.length() == 0) {
                    C21721319su.LIZLLL(10003, "zlink is empty.", str3, str4);
                    C21722019t1.LIZJ(interfaceC21721819sz2, 10003, "zlink is empty.");
                } else if (str4.length() == 0) {
                    C21723519tG.LIZJ(Uri.parse(str3), new CallBackForAppLink() { // from class: X.19sx
                        @Override // com.bytedance.ug.sdk.deeplink.CallBackForAppLink
                        public final List<String> getHostList() {
                            return new ArrayList();
                        }

                        @Override // com.bytedance.ug.sdk.deeplink.CallBackForAppLink
                        public final void dealWithSchemaIsEmpty() throws JSONException {
                            C21721319su.LIZLLL(10003, "Can not get scheme from zlink.", str3, str4);
                            C21722019t1.LIZJ(interfaceC21721819sz2, 10003, "Can not get scheme from zlink.");
                        }

                        @Override // com.bytedance.ug.sdk.deeplink.CallBackForAppLink
                        public final boolean dealWithSchema(String str5) throws JSONException {
                            if (str5 != null && str5.length() > 0) {
                                C21721419sv.LIZ(str3, str5, interfaceC21721819sz2, z2);
                                return false;
                            }
                            C21721319su.LIZLLL(10003, "Can not get scheme from zlink.", str3, str4);
                            C21722019t1.LIZJ(interfaceC21721819sz2, 10003, "Can not get scheme from zlink.");
                            return false;
                        }
                    }, new C21728119u0());
                } else {
                    C21721419sv.LIZ(str3, str4, interfaceC21721819sz2, z2);
                }
            }
        });
    }
}
