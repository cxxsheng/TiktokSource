package com.ss.android.ugc.aweme.networkopt.platform;

import X.AnonymousClass0218;
import X.C0H31;
import X.C0H32;
import X.C0H33;
import X.C13WV;
import X.C20123313hk;
import X.C2059307vI;
import X.C2371831HmE;
import X.HandlerC20161213nr;
import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Parcel;
import android.os.ResultReceiver;
import android.ss.com.vboost.CapabilityScheduler;
import android.ss.com.vboost.CapabilityType;
import android.ss.com.vboost.CustomRequest;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.networkopt.ABConfig;
import com.ss.android.ugc.aweme.networkopt.NetworkDancer;
import com.ss.android.ugc.aweme.networkopt.platform.VvRadioNetKit;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.xiaomi.mipush.sdk.MiPushClient;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.TimeZone;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class VvRadioNetKit implements C13WV {
    public static String LJI = null;
    public static String LJII = null;
    public static int LJIIIIZZ = 1;
    public static Keva LJIIIZ;
    public C0H32 LIZJ;
    public HandlerC20161213nr LIZLLL;
    public int LJ;
    public long LIZIZ = 1;
    public final ResultReceiver LJFF = new ResultReceiver() { // from class: com.ss.android.ugc.aweme.networkopt.platform.VvRadioNetKit.1
        @Override // android.os.ResultReceiver
        public final void onReceiveResult(int i, Bundle bundle) throws JSONException {
            VvRadioNetKit vvRadioNetKit = VvRadioNetKit.this;
            if (vvRadioNetKit.LJ == 0) {
                if (VvRadioNetKit.LJIIIZ == null) {
                    VvRadioNetKit.LJIIIZ = Keva.getRepo("vv_net_opt_repo");
                }
                vvRadioNetKit.LJ = VvRadioNetKit.LJIIIZ.getInt("recevice_count_key", 0);
            }
            VvRadioNetKit vvRadioNetKit2 = VvRadioNetKit.this;
            int i2 = vvRadioNetKit2.LJ + 1;
            vvRadioNetKit2.LJ = i2;
            if (i2 < 3) {
                if (VvRadioNetKit.LJIIIZ == null) {
                    VvRadioNetKit.LJIIIZ = Keva.getRepo("vv_net_opt_repo");
                }
                VvRadioNetKit.LJIIIZ.storeInt("recevice_count_key", i2);
                return;
            }
            if (!((Boolean) ABConfig.LJIIIIZZ.getValue()).booleanValue()) {
                return;
            }
            if (i == 1 || i == 3 || i == 30 || i == 31) {
                VvRadioNetKit.LJIIIIZZ = i;
                C20123313hk.LJFF(2);
                try {
                    JSONObject jSONObject = new JSONObject(bundle.getString("params"));
                    String string = JSONObjectProtectorUtils.getString(jSONObject, "traceId");
                    int i3 = JSONObjectProtectorUtils.getInt(jSONObject, "lTime");
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt("leavingTime", i3);
                    NetworkDancer.LIZIZ().LJ(bundle2);
                    VvRadioNetKit.LJI = string;
                    VvRadioNetKit.LJIILLIIL(3, string);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.net.pla.VvRadioNetKit$1", "onReceiveResult", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
    };
    public final C2059307vI LIZ = new C2059307vI();

    public static ContentProviderClient LJIIJ(ContentResolver contentResolver, Uri uri) {
        if (HeliosOptimize.shouldSkip(240008, contentResolver)) {
            return contentResolver.acquireUnstableContentProviderClient(uri);
        }
        Object[] objArr = {uri};
        if (HeliosOptimize.shouldSkip(240008, contentResolver, objArr)) {
            return contentResolver.acquireUnstableContentProviderClient(uri);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;)Landroid/content/ContentProviderClient;");
        extraInfo.setHashTokenValue(-1864988674);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(240008, "android/content/ContentResolver", "acquireUnstableContentProviderClient", contentResolver, objArr, "android.content.ContentProviderClient", extraInfo);
        return resultPreInvoke.isIntercept() ? (ContentProviderClient) resultPreInvoke.getReturnValue() : contentResolver.acquireUnstableContentProviderClient(uri);
    }

    public static ContentProviderClient LJIIJJI(ContentResolver contentResolver, Uri uri) {
        if (HeliosOptimize.shouldSkip(240008, contentResolver)) {
            return contentResolver.acquireUnstableContentProviderClient(uri);
        }
        Object[] objArr = {uri};
        if (HeliosOptimize.shouldSkip(240008, contentResolver, objArr)) {
            return contentResolver.acquireUnstableContentProviderClient(uri);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;)Landroid/content/ContentProviderClient;");
        extraInfo.setHashTokenValue(-317992719);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(240008, "android/content/ContentResolver", "acquireUnstableContentProviderClient", contentResolver, objArr, "android.content.ContentProviderClient", extraInfo);
        return resultPreInvoke.isIntercept() ? (ContentProviderClient) resultPreInvoke.getReturnValue() : contentResolver.acquireUnstableContentProviderClient(uri);
    }

    public static ContentProviderClient LJIIL(ContentResolver contentResolver, Uri uri) {
        if (HeliosOptimize.shouldSkip(240008, contentResolver)) {
            return contentResolver.acquireUnstableContentProviderClient(uri);
        }
        Object[] objArr = {uri};
        if (HeliosOptimize.shouldSkip(240008, contentResolver, objArr)) {
            return contentResolver.acquireUnstableContentProviderClient(uri);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;)Landroid/content/ContentProviderClient;");
        extraInfo.setHashTokenValue(-605966003);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(240008, "android/content/ContentResolver", "acquireUnstableContentProviderClient", contentResolver, objArr, "android.content.ContentProviderClient", extraInfo);
        return resultPreInvoke.isIntercept() ? (ContentProviderClient) resultPreInvoke.getReturnValue() : contentResolver.acquireUnstableContentProviderClient(uri);
    }

    public static ContentProviderClient LJIILIIL(ContentResolver contentResolver, Uri uri) {
        if (HeliosOptimize.shouldSkip(240008, contentResolver)) {
            return contentResolver.acquireUnstableContentProviderClient(uri);
        }
        Object[] objArr = {uri};
        if (HeliosOptimize.shouldSkip(240008, contentResolver, objArr)) {
            return contentResolver.acquireUnstableContentProviderClient(uri);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;)Landroid/content/ContentProviderClient;");
        extraInfo.setHashTokenValue(733900114);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(240008, "android/content/ContentResolver", "acquireUnstableContentProviderClient", contentResolver, objArr, "android.content.ContentProviderClient", extraInfo);
        return resultPreInvoke.isIntercept() ? (ContentProviderClient) resultPreInvoke.getReturnValue() : contentResolver.acquireUnstableContentProviderClient(uri);
    }

    @Override // X.C13WV
    public final void LJI() {
    }

    public static boolean LJIILL() {
        boolean zBooleanValue = ((Boolean) ABConfig.LJII.getValue()).booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("use turbo sdk : ");
        sb.append(zBooleanValue);
        C20123313hk.LIZIZ(StringBuilderCache.release(sb));
        return zBooleanValue;
    }

    @Override // X.C13WV
    public final void LIZJ() throws JSONException {
        if (ABConfig.LJ() != 0) {
            C20123313hk.LIZLLL(52);
        }
        if (!TextUtils.isEmpty(LJII)) {
            LJI = LJII;
            LJII = "";
        }
    }

    @Override // X.C13WV
    public final void LJFF() throws JSONException {
        if (ABConfig.LJ() != 0) {
            C20123313hk.LIZLLL(2);
            LJIILLIIL(1, LJI);
        }
    }

    @Override // X.C13WV
    public final void LIZ() throws JSONException {
        if (ABConfig.LJ() != 0) {
            C20123313hk.LIZLLL(20);
            if (!TextUtils.isEmpty(LJII)) {
                LJIILLIIL(4, LJII);
                LJII = "";
            } else {
                LJIILLIIL(4, LJI);
            }
        }
    }

    public final boolean LJ() {
        this.LIZJ.getClass();
        try {
            if (((Integer) AnonymousClass0218.LIZ("checkVTurboNetworkAuthenticated", new Class[]{Integer.TYPE}, 1)).intValue() != 0) {
                return false;
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public final void LJIIZILJ() {
        C0H32 c0h32 = this.LIZJ;
        HandlerC20161213nr handlerC20161213nr = this.LIZLLL;
        c0h32.getClass();
        try {
            ((Integer) AnonymousClass0218.LIZ("registerVTurboNetworkEvents", new Class[]{Handler.class, Integer.TYPE}, handlerC20161213nr, 7)).intValue();
        } catch (Exception unused) {
        }
    }

    @Override // X.C13WV
    public final void LIZLLL() throws JSONException {
        if (ABConfig.LJ() != 0) {
            C20123313hk.LJI("弱网信息监听器开始注册");
            if (!LJIILL() && !((Boolean) ABConfig.LJIJI.getValue()).booleanValue()) {
                LJIJ();
                return;
            }
            try {
                this.LIZJ = C0H33.LIZ;
                PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("vturbo_network");
                ThreadMethodProxy.start(pthreadHandlerThreadV2);
                final Looper looper = pthreadHandlerThreadV2.getLooper();
                TransmitHandler transmitHandler = new TransmitHandler(looper) { // from class: X.13nr
                    @Override // android.os.Handler
                    public final void handleMessage(Message message) {
                        try {
                            StackCarrier.replay(message);
                            LJI(message);
                        } finally {
                            StackCarrier.restore();
                        }
                    }

                    public final void LJI(Message message) {
                        if (message == null) {
                            return;
                        }
                        int i = message.what;
                        if (i != 100) {
                            if (i != 102) {
                                if (i != 103 || !((Boolean) ABConfig.CarrierSpeedLimitReportAB.LIZ.getValue()).booleanValue()) {
                                    return;
                                }
                                try {
                                    Object obj = message.obj;
                                    if (obj instanceof Bundle) {
                                        Bundle bundle = (Bundle) obj;
                                        if (bundle.getBoolean("carrierInfoSpeedLimit", false)) {
                                            LJII(bundle.getLong("ambr_up", 0L), bundle.getLong("ambr_dl", 0L));
                                            return;
                                        } else {
                                            LJII(0L, 0L);
                                            return;
                                        }
                                    }
                                    return;
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.net.pla.vvr", "com_ss_android_ugc_aweme_networkopt_platform_VvRadioNetKit$ExecHandler_fork_by_async_handleMessage", "java/lang/Throwable", ProfileManager.VERSION);
                                    return;
                                }
                            }
                            if (!((Boolean) ABConfig.LJIIIIZZ.getValue()).booleanValue()) {
                                return;
                            }
                            try {
                                Object obj2 = message.obj;
                                if (obj2 instanceof Bundle) {
                                    Bundle bundle2 = (Bundle) obj2;
                                    if (TextUtils.isEmpty(VvRadioNetKit.LJI)) {
                                        VvRadioNetKit.LJI = bundle2.getString("preloadTraceId", "get failed");
                                    }
                                    VvRadioNetKit.LJII = bundle2.getString("preloadTraceId", "get failed");
                                    NetworkDancer.LIZIZ().LJ(new Bundle());
                                    VvRadioNetKit.LJIILLIIL(3, VvRadioNetKit.LJII);
                                    return;
                                }
                                return;
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.net.pla.vvr", "com_ss_android_ugc_aweme_networkopt_platform_VvRadioNetKit$ExecHandler_fork_by_async_handleMessage", "java/lang/Throwable", ProfileManager.VERSION);
                                return;
                            }
                        }
                        try {
                            if (this.r.LJ()) {
                                this.r.LJIIZILJ();
                            }
                        } catch (Throwable th3) {
                            CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.net.pla.vvr", "com_ss_android_ugc_aweme_networkopt_platform_VvRadioNetKit$ExecHandler_fork_by_async_handleMessage", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    }

                    public static void LJII(long j, long j2) {
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("firm_speedlimit", "vivo");
                        eventMapBuilderNewBuilder.appendParam("speedlimit_up_value", j);
                        eventMapBuilderNewBuilder.appendParam("speedlimit_down_value", j2);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("carrier_info_speed_limit", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.networkopt.platform.VvRadioNetKit", "com.ss.android.ugc.aweme.networkopt.platform.VvRadioNetKit$ExecHandler", "speedLimitEventReport", "(JJ)V", "0");
                    }
                };
                QmiHandler.setName2(transmitHandler, "VvRadioNetKit_initVturboSdk_mHandler");
                this.LIZLLL = (HandlerC20161213nr) transmitHandler;
                if (LJ()) {
                    LJIIZILJ();
                } else if (((Boolean) ABConfig.LJIJI.getValue()).booleanValue()) {
                    LJIJ();
                }
                try {
                    Object[] objArrLIZ = C0H31.LIZLLL.LIZ("checkPermission", "937c6215d36d5ad6b1c2770dda591cbd70d3dfce1782e5d43a48d44fd96f7590");
                    if (objArrLIZ.length <= 0) {
                        return;
                    }
                    ((Boolean) objArrLIZ[0]).booleanValue();
                } catch (Exception unused) {
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.net.pla.vv", "invtsd", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    @Override // X.C13WV
    public final void LJII() throws JSONException {
        if (ABConfig.LJ() != 0) {
            C20123313hk.LIZJ(2);
            String str = LJI;
            if (Build.VERSION.SDK_INT >= 29) {
                Uri uri = Uri.parse("content://com.vivo.awarecontext.awareeventprovider/VideoCacheUsedEvent");
                ContentValues contentValues = new ContentValues();
                contentValues.put("traceId", str);
                contentValues.put("pkgName", "com.ss.android.ugc.aweme");
                contentValues.put("eventTime", Long.valueOf(System.currentTimeMillis()));
                contentValues.put("timezone", TimeZone.getDefault().getID());
                try {
                    ContentProviderClient contentProviderClientLJIIJ = LJIIJ(ApplicationHolder.getApplication().getContentResolver(), uri);
                    try {
                        contentProviderClientLJIIJ.insert(uri, contentValues);
                        if (LJIILL()) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("appToSysEventId", 3);
                            jSONObject.put("traceId", str);
                            C0H32.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                        }
                        contentProviderClientLJIIJ.close();
                    } finally {
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.net.pla.vv", "cause2fee", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
    }

    @Override // X.C13WV
    public final void LJIIIIZZ() throws JSONException {
        if (ABConfig.LJ() != 0) {
            C20123313hk.LJI("视频卡顿，发送信号");
            if (Build.VERSION.SDK_INT >= 29) {
                this.LIZIZ++;
                Uri uri = Uri.parse("content://com.vivo.awarecontext.awareeventprovider/VideoLagEvent");
                ContentValues contentValues = new ContentValues();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZIZ);
                sb.append("");
                contentValues.put("traceId", StringBuilderCache.release(sb));
                contentValues.put("pkgName", "com.ss.android.ugc.aweme");
                contentValues.put("videoType", "short");
                contentValues.put("lagAction", (Integer) 3);
                contentValues.put("eventTime", Long.valueOf(System.currentTimeMillis()));
                contentValues.put("timezone", TimeZone.getDefault().getID());
                try {
                    ContentProviderClient contentProviderClientLJIIJJI = LJIIJJI(ApplicationHolder.getApplication().getContentResolver(), uri);
                    try {
                        contentProviderClientLJIIJJI.insert(uri, contentValues);
                        C20123313hk.LJ(201);
                        contentProviderClientLJIIJJI.close();
                    } finally {
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.net.pla.vv", "lagcal1", "java/lang/Exception", ProfileManager.VERSION);
                    C20123313hk.LJ(2001);
                }
            }
        }
    }

    public final void LJIJ() throws JSONException {
        if (Build.VERSION.SDK_INT >= 29) {
            try {
                ContentProviderClient contentProviderClientLJIILIIL = LJIILIIL(ApplicationHolder.getApplication().getContentResolver(), Uri.parse("content://com.vivo.awarecontext.awareeventprovider"));
                try {
                    Bundle bundleCall = contentProviderClientLJIILIIL.call("com.vivo.awarecontext.awareeventprovider", "MiniIpc", MiPushClient.COMMAND_REGISTER, LJIILJJIL(1));
                    if (bundleCall.getInt("respCode") == 200) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("弱网信息监听器ResultReceiver注册成功：");
                        sb.append(bundleCall.toString());
                        C20123313hk.LJI(StringBuilderCache.release(sb));
                    }
                    contentProviderClientLJIILIIL.call("com.vivo.awarecontext.awareeventprovider", "MiniIpc", MiPushClient.COMMAND_REGISTER, LJIILJJIL(3));
                    contentProviderClientLJIILIIL.call("com.vivo.awarecontext.awareeventprovider", "MiniIpc", MiPushClient.COMMAND_REGISTER, LJIILJJIL(30));
                    contentProviderClientLJIILIIL.call("com.vivo.awarecontext.awareeventprovider", "MiniIpc", MiPushClient.COMMAND_REGISTER, LJIILJJIL(31));
                    contentProviderClientLJIILIIL.close();
                } finally {
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.net.pla.vv", "regweanet1", "java/lang/Exception", ProfileManager.VERSION);
                C20123313hk.LIZIZ(e.toString());
                C20123313hk.LJ(2404);
            }
        }
    }

    @Override // X.C13WV
    public final void LJIIIZ(Bundle bundle) {
        if (ABConfig.LJ() == 0 || !((Boolean) ABConfig.LJIIIIZZ.getValue()).booleanValue()) {
            return;
        }
        NetworkDancer.LIZIZ().LJ(bundle);
    }

    public final Bundle LJIILJJIL(int i) {
        Bundle bundle = new Bundle();
        bundle.putString("pkgName", "com.ss.android.ugc.aweme");
        ResultReceiver resultReceiver = this.LJFF;
        Parcel parcelObtain = Parcel.obtain();
        resultReceiver.writeToParcel(parcelObtain, 0);
        parcelObtain.setDataPosition(0);
        ResultReceiver resultReceiver2 = (ResultReceiver) ResultReceiver.CREATOR.createFromParcel(parcelObtain);
        parcelObtain.recycle();
        bundle.putParcelable("resultReceiver", resultReceiver2);
        bundle.putInt(MiPushCommandMessage.KEY_RESULT_CODE, i);
        return bundle;
    }

    @Override // X.C13WV
    public final void LIZIZ(boolean z) {
        String str;
        this.LIZ.getClass();
        if (C2059307vI.LIZ) {
            CapabilityType capabilityType = CapabilityType.NETWORK_ENHANCE;
            if (CapabilityScheduler.isSupportCapability(capabilityType) && ((Number) ABConfig.LJIILL.getValue()).intValue() != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("vivo wifi 卡顿上报：");
                sb.append(z);
                C20123313hk.LJI(StringBuilderCache.release(sb));
                if (z) {
                    str = "start";
                } else {
                    str = "end";
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("report net block ");
                sb2.append(str);
                StringBuilderCache.release(sb2);
                C2371831HmE.LIZJ("VboostOpt");
                if (z) {
                    CustomRequest customRequest = new CustomRequest();
                    Bundle bundle = new Bundle();
                    bundle.putString("exception_type", ProfileManager.VERSION);
                    bundle.putString("exception_reason", ProfileManager.VERSION);
                    bundle.putString("behavior_type", ProfileManager.VERSION);
                    bundle.putString("scene_type", ProfileManager.VERSION);
                    customRequest.bundle = bundle;
                    bundle.putString("stallState", "2");
                    customRequest.type = capabilityType.getIndex();
                    CapabilityScheduler.requestCustomBoost(customRequest);
                    return;
                }
                CustomRequest customRequest2 = new CustomRequest();
                Bundle bundle2 = new Bundle();
                bundle2.putString("exception_type", ProfileManager.VERSION);
                bundle2.putString("exception_reason", ProfileManager.VERSION);
                bundle2.putString("behavior_type", ProfileManager.VERSION);
                bundle2.putString("scene_type", ProfileManager.VERSION);
                customRequest2.bundle = bundle2;
                bundle2.putString("stallState", ProfileManager.VERSION);
                customRequest2.type = capabilityType.getIndex();
                CapabilityScheduler.requestCustomBoost(customRequest2);
                return;
            }
            C2371831HmE.LIZJ("VboostOpt");
        }
    }

    public static void LJIILLIIL(int i, String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            Uri uri = Uri.parse("content://com.vivo.awarecontext.awareeventprovider/WeakSignalFeedbackEvent");
            ContentValues contentValues = new ContentValues();
            contentValues.put("traceId", str);
            contentValues.put("sceneCode", Integer.valueOf(LJIIIIZZ));
            contentValues.put("pkgName", "com.ss.android.ugc.aweme");
            contentValues.put("isUsed", Integer.valueOf(i));
            contentValues.put("isSuccess", (Integer) 1);
            contentValues.put("eventTime", Long.valueOf(System.currentTimeMillis()));
            contentValues.put("timezone", TimeZone.getDefault().getID());
            try {
                ContentProviderClient contentProviderClientLJIIL = LJIIL(ApplicationHolder.getApplication().getContentResolver(), uri);
                try {
                    contentProviderClientLJIIL.insert(uri, contentValues);
                    if (LJIILL()) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("appToSysEventId", 2);
                        jSONObject.put("isSuccess", 1);
                        jSONObject.put("isUsed", i);
                        jSONObject.put("traceId", str);
                        C0H32.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    }
                    contentProviderClientLJIIL.close();
                } finally {
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.net.pla.vv", "precal1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
