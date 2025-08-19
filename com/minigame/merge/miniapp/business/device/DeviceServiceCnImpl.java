package com.minigame.merge.miniapp.business.device;

import X.C0HEJ;
import X.C1799270woU;
import X.C21754019yB;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.ContentObserver;
import android.database.Cursor;
import android.hardware.SensorManager;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.privacy.IMglPrivacyService;
import com.byted.mgl.merge.service.util.privacy.PrivacyTokenUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.service.protocol.device.DeviceServiceCn;
import com.bytedance.minigame.merge.appbase.service.protocol.device.manager.ICaptureScreenManager;
import com.bytedance.minigame.merge.appbase.service.protocol.device.manager.INetworkManagerCn;
import com.bytedance.minigame.merge.appbase.service.protocol.device.manager.ISensorManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.miniapp.net.WifiObject;
import com.minigame.merge.miniapp.senser.AccelerometerManager;
import com.minigame.merge.miniapp.senser.CompassManager;
import com.minigame.merge.miniapp.senser.GyroscopeManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.tt.miniapphost.AppBrandLogger;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class DeviceServiceCnImpl extends DeviceServiceCn {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final C21754019yB d;
    public final C1799270woU e;
    public final C0HEJ f;

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.device.DeviceServiceCn
    public ICaptureScreenManager getCaptureScreenManager() {
        return this.f;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.device.DeviceServiceCn
    public INetworkManagerCn getNetworkManagerCn() {
        return this.d;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.device.DeviceServiceCn
    public ISensorManager getSensorManager() {
        return this.e;
    }

    public final AccelerometerManager getMAccelerometerManager() {
        return (AccelerometerManager) this.a.getValue();
    }

    public final CompassManager getMCompassManager() {
        return (CompassManager) this.b.getValue();
    }

    public final GyroscopeManager getMGyroscopeManager() {
        return (GyroscopeManager) this.c.getValue();
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.device.DeviceServiceCn, com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        super.onDestroy();
        getSensorManager().unregisterCpApiAccelerometerListener();
        getSensorManager().unregisterCpApiCompassListener();
        getCaptureScreenManager().unregisterCpApiCaptureScreenListener();
        getNetworkManagerCn().unregisterCpApiWifiListScanListener();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.19yB] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0woU] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0HEJ] */
    public DeviceServiceCnImpl(final BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(context, 203));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(context, 204));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(context, 205));
        this.d = new INetworkManagerCn() { // from class: X.19yB
            public INetworkManagerCn.WifiListScanListener LIZ;

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.device.manager.INetworkManagerCn
            public final boolean isWifiEnable() {
                return C21754219yD.LIZ.LIZ().isWifiEnabled();
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.device.manager.INetworkManagerCn
            public final void unregisterCpApiWifiListScanListener() {
                unregisterWifiListScanListener(this.LIZ);
                this.LIZ = null;
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.device.manager.INetworkManagerCn
            public final INetworkManagerCn.WifiInfo getConnectWifiInfo() {
                WifiObject wifiObject = new WifiObject(context.getApplicationContext());
                return new INetworkManagerCn.WifiInfo(wifiObject.getSSID(), wifiObject.getBSSID(), wifiObject.getSecurity(), wifiObject.getSignalStrength());
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.device.manager.INetworkManagerCn
            public final boolean triggerWifiScan() {
                C21754119yC c21754119yC = C21754219yD.LIZ;
                c21754119yC.getClass();
                return ((IMglPrivacyService) BdpManager.getInst().getService(IMglPrivacyService.class)).getDeviceInfoDelegate().startScan(c21754119yC.LIZ(), PrivacyTokenUtil.INSTANCE.getDevInfoToken("de.wifi.sdk"));
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.device.manager.INetworkManagerCn
            public final void registerCpApiWifiListScanListener(INetworkManagerCn.WifiListScanListener wifiListScanListener) throws Exception {
                Intrinsics.checkNotNullParameter(wifiListScanListener, "wifiListScanListener");
                registerWifiListScanListener(wifiListScanListener);
                unregisterWifiListScanListener(this.LIZ);
                this.LIZ = wifiListScanListener;
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.device.manager.INetworkManagerCn
            public final void unregisterWifiListScanListener(INetworkManagerCn.WifiListScanListener wifiListScanListener) {
                C21754119yC c21754119yC = C21754219yD.LIZ;
                if (wifiListScanListener == null) {
                    c21754119yC.getClass();
                    return;
                }
                ((CopyOnWriteArrayList) c21754119yC.LIZLLL).remove(wifiListScanListener);
                if (((CopyOnWriteArrayList) c21754119yC.LIZLLL).size() != 0 || c21754119yC.LIZIZ == null || !c21754119yC.LIZJ) {
                    return;
                }
                GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(HostAppInfoUtil.getHostApplication(), c21754119yC.LIZIZ);
                c21754119yC.LIZJ = false;
            }

            /* JADX WARN: Type inference failed for: r0v9, types: [X.19yA] */
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.device.manager.INetworkManagerCn
            public final void registerWifiListScanListener(INetworkManagerCn.WifiListScanListener wifiListScanListener) throws Exception {
                final C21754119yC c21754119yC = C21754219yD.LIZ;
                if (wifiListScanListener == null) {
                    c21754119yC.getClass();
                    return;
                }
                if (c21754119yC.LIZIZ == null) {
                    c21754119yC.LIZIZ = new BroadcastReceiver() { // from class: X.19yA
                        public AsyncContext _async_context;

                        @Override // android.content.BroadcastReceiver
                        public final void onReceive(Context context2, Intent intent) {
                            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                            try {
                                LIZ(intent);
                            } finally {
                                CallbackContextCarrier.restore(zReplay);
                            }
                        }

                        /* JADX WARN: Removed duplicated region for block: B:43:0x0152  */
                        /* JADX WARN: Removed duplicated region for block: B:45:0x0169  */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void LIZ(android.content.Intent r23) {
                            /*
                                Method dump skipped, instructions count: 392
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C21753919yA.LIZ(android.content.Intent):void");
                        }
                    };
                }
                if (!c21754119yC.LIZJ) {
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.net.wifi.SCAN_RESULTS");
                    if (Build.VERSION.SDK_INT > 33) {
                        GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(HostAppInfoUtil.getHostApplication(), c21754119yC.LIZIZ, intentFilter, 2);
                    } else {
                        GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(HostAppInfoUtil.getHostApplication(), c21754119yC.LIZIZ, intentFilter);
                    }
                    c21754119yC.LIZJ = true;
                }
                ((CopyOnWriteArrayList) c21754119yC.LIZLLL).add(wifiListScanListener);
            }
        };
        this.e = new ISensorManager() { // from class: X.0woU
            public ISensorManager.AccelerometerListener LIZ;
            public ISensorManager.CompassListener LIZIZ;
            public ISensorManager.GyroscopeListener LIZJ;

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.device.manager.ISensorManager
            public final void unregisterCpApiAccelerometerListener() {
                unregisterAccelerometerListener(this.LIZ);
                this.LIZ = null;
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.device.manager.ISensorManager
            public final void unregisterCpApiCompassListener() {
                unregisterCompassListener(this.LIZIZ);
                this.LIZIZ = null;
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.device.manager.ISensorManager
            public final void unregisterCpApiGyroscopeListener() {
                unregisterGyroscopeListener(this.LIZJ);
                this.LIZJ = null;
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.device.manager.ISensorManager
            public final void setAccelerometerInterval(int i) {
                this.LIZLLL.getMAccelerometerManager().f = i;
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.device.manager.ISensorManager
            public final void setCompassInterval(int i) {
                this.LIZLLL.getMCompassManager().d = i;
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.device.manager.ISensorManager
            public final void setCompassSensorMode(int i) {
                this.LIZLLL.getMCompassManager().l = i;
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.device.manager.ISensorManager
            public final void setCompassSensorType(int i) {
                this.LIZLLL.getMCompassManager().f8311m = i;
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.device.manager.ISensorManager
            public final void setGyroscopeInterval(int i) {
                this.LIZLLL.getMGyroscopeManager().j = i;
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.device.manager.ISensorManager
            public final boolean registerCpApiAccelerometerListener(ISensorManager.AccelerometerListener accelerometerListener) {
                Intrinsics.checkNotNullParameter(accelerometerListener, "accelerometerListener");
                if (this.LIZ == null) {
                    this.LIZ = accelerometerListener;
                    return registerAccelerometerListener(accelerometerListener);
                }
                return true;
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.device.manager.ISensorManager
            public final boolean registerCpApiCompassListener(ISensorManager.CompassListener compassListener) {
                Intrinsics.checkNotNullParameter(compassListener, "compassListener");
                if (this.LIZIZ == null) {
                    this.LIZIZ = compassListener;
                    return registerCompassListener(compassListener);
                }
                return true;
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.device.manager.ISensorManager
            public final boolean registerCpApiGyroscopeListener(ISensorManager.GyroscopeListener gyroscopeListener) {
                Intrinsics.checkNotNullParameter(gyroscopeListener, "gyroscopeListener");
                if (this.LIZJ == null) {
                    this.LIZJ = gyroscopeListener;
                    return registerGyroscopeListener(gyroscopeListener);
                }
                return true;
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.device.manager.ISensorManager
            public final boolean registerAccelerometerListener(ISensorManager.AccelerometerListener accelerometerListener) {
                AccelerometerManager mAccelerometerManager = this.LIZLLL.getMAccelerometerManager();
                if (accelerometerListener == null) {
                    mAccelerometerManager.getClass();
                    return false;
                }
                if (((CopyOnWriteArrayList) mAccelerometerManager.g).size() == 0 || !mAccelerometerManager.d) {
                    mAccelerometerManager.h = true;
                    if (!mAccelerometerManager.d) {
                        synchronized (mAccelerometerManager) {
                            mAccelerometerManager.d = mAccelerometerManager.LIZ();
                        }
                    }
                }
                ((CopyOnWriteArrayList) mAccelerometerManager.g).add(accelerometerListener);
                return mAccelerometerManager.d;
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.device.manager.ISensorManager
            public final boolean registerCompassListener(ISensorManager.CompassListener compassListener) {
                CompassManager mCompassManager = this.LIZLLL.getMCompassManager();
                if (compassListener == null) {
                    mCompassManager.getClass();
                    return false;
                }
                if (((CopyOnWriteArrayList) mCompassManager.i).size() == 0 || !mCompassManager.g) {
                    mCompassManager.j = true;
                    if (!mCompassManager.g) {
                        synchronized (mCompassManager) {
                            mCompassManager.g = mCompassManager.LIZIZ();
                        }
                    }
                }
                ((CopyOnWriteArrayList) mCompassManager.i).add(compassListener);
                return mCompassManager.g;
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.device.manager.ISensorManager
            public final boolean registerGyroscopeListener(ISensorManager.GyroscopeListener gyroscopeListener) {
                GyroscopeManager mGyroscopeManager = this.LIZLLL.getMGyroscopeManager();
                if (gyroscopeListener == null) {
                    mGyroscopeManager.getClass();
                    return false;
                }
                if ((((CopyOnWriteArrayList) mGyroscopeManager.l).size() == 0 || !mGyroscopeManager.e) && !mGyroscopeManager.e) {
                    synchronized (mGyroscopeManager) {
                        mGyroscopeManager.e = mGyroscopeManager.LIZIZ();
                    }
                }
                ((CopyOnWriteArrayList) mGyroscopeManager.l).add(gyroscopeListener);
                return mGyroscopeManager.e;
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.device.manager.ISensorManager
            public final void unregisterAccelerometerListener(ISensorManager.AccelerometerListener accelerometerListener) {
                AccelerometerManager mAccelerometerManager = this.LIZLLL.getMAccelerometerManager();
                if (accelerometerListener == null) {
                    mAccelerometerManager.getClass();
                    return;
                }
                ((CopyOnWriteArrayList) mAccelerometerManager.g).remove(accelerometerListener);
                if (((CopyOnWriteArrayList) mAccelerometerManager.g).size() != 0) {
                    return;
                }
                mAccelerometerManager.h = false;
                synchronized (mAccelerometerManager) {
                    if (mAccelerometerManager.d) {
                        SensorManager sensorManager = mAccelerometerManager.c;
                        if (sensorManager != null) {
                            sensorManager.unregisterListener(mAccelerometerManager);
                        }
                        mAccelerometerManager.d = false;
                    }
                }
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.device.manager.ISensorManager
            public final void unregisterCompassListener(ISensorManager.CompassListener compassListener) {
                CompassManager mCompassManager = this.LIZLLL.getMCompassManager();
                if (compassListener == null) {
                    mCompassManager.getClass();
                    return;
                }
                ((CopyOnWriteArrayList) mCompassManager.i).remove(compassListener);
                if (((CopyOnWriteArrayList) mCompassManager.i).size() != 0) {
                    return;
                }
                mCompassManager.j = false;
                synchronized (mCompassManager) {
                    if (mCompassManager.g) {
                        SensorManager sensorManager = mCompassManager.c;
                        if (sensorManager != null) {
                            sensorManager.unregisterListener(mCompassManager);
                        }
                        mCompassManager.g = false;
                    }
                }
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.device.manager.ISensorManager
            public final void unregisterGyroscopeListener(ISensorManager.GyroscopeListener gyroscopeListener) {
                GyroscopeManager mGyroscopeManager = this.LIZLLL.getMGyroscopeManager();
                if (gyroscopeListener == null) {
                    mGyroscopeManager.getClass();
                    return;
                }
                ((CopyOnWriteArrayList) mGyroscopeManager.l).remove(gyroscopeListener);
                if (((CopyOnWriteArrayList) mGyroscopeManager.l).size() != 0) {
                    return;
                }
                synchronized (mGyroscopeManager) {
                    SensorManager sensorManager = mGyroscopeManager.b;
                    if (sensorManager != null) {
                        sensorManager.unregisterListener(mGyroscopeManager);
                    }
                    mGyroscopeManager.e = false;
                    mGyroscopeManager.f = true;
                }
            }
        };
        this.f = new ICaptureScreenManager() { // from class: X.0HEJ
            public ICaptureScreenManager.CaptureScreenListener LIZ;

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.device.manager.ICaptureScreenManager
            public final void unregisterCpApiCaptureScreenListener() {
                unregisterCaptureScreenListener(this.LIZ);
                this.LIZ = null;
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.device.manager.ICaptureScreenManager
            public final void registerCpApiCaptureScreenListener(ICaptureScreenManager.CaptureScreenListener captureScreenListener) {
                Intrinsics.checkNotNullParameter(captureScreenListener, "captureScreenListener");
                registerCaptureScreenListener(captureScreenListener);
                unregisterCaptureScreenListener(this.LIZ);
                this.LIZ = captureScreenListener;
            }

            /* JADX WARN: Type inference failed for: r2v2, types: [X.0HEH] */
            /* JADX WARN: Type inference failed for: r2v3, types: [X.0HEH] */
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.device.manager.ICaptureScreenManager
            public final void registerCaptureScreenListener(ICaptureScreenManager.CaptureScreenListener captureScreenListener) {
                C0HEK c0hek = C0HEM.LIZ;
                if (captureScreenListener == null) {
                    c0hek.getClass();
                    return;
                }
                if (((CopyOnWriteArrayList) c0hek.LIZIZ).size() == 0) {
                    C0HEI c0hei = c0hek.LIZ;
                    boolean z = false;
                    if (c0hei.LIZ) {
                        AppBrandLogger.d("TakeScreenshotManager", "observers is register");
                    } else {
                        if (c0hei.LIZJ == null) {
                            c0hei.LIZJ = new ContentObserver(MediaStore.Images.Media.INTERNAL_CONTENT_URI, c0hei.LIZIZ) { // from class: X.0HEH
                                public final Uri LIZ;
                                public final C0HEN LIZIZ;
                                public AsyncContext _async_context;

                                public static int LIZ(Cursor cursor, String str) {
                                    if (HeliosOptimize.shouldSkip(104503, cursor)) {
                                        return cursor.getColumnIndex(str);
                                    }
                                    Object[] objArr = {str};
                                    if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
                                        return cursor.getColumnIndex(str);
                                    }
                                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                                    ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
                                    extraInfo.setHashTokenValue(59180691);
                                    extraInfo.psm = 0;
                                    Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
                                    if (resultPreInvoke.isIntercept()) {
                                        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                                        return ((Integer) resultPreInvoke.getReturnValue()).intValue();
                                    }
                                    int columnIndex = cursor.getColumnIndex(str);
                                    heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
                                    return columnIndex;
                                }

                                @Override // android.database.ContentObserver
                                public final void onChange(boolean z2) {
                                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                                    try {
                                        LIZIZ(z2);
                                    } finally {
                                        CallbackContextCarrier.restore(zReplay);
                                    }
                                }

                                public final void LIZIZ(boolean z2) {
                                    super.onChange(z2);
                                    AppBrandLogger.d("MediaContentObserver", "onChange mContentUri:", this.LIZ, "selfChange:", Boolean.valueOf(z2));
                                    Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = null;
                                    try {
                                        try {
                                            cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(HostAppInfoUtil.getHostApplication().getContentResolver(), this.LIZ, C0HEI.LJII, null, null, "date_added desc limit 1");
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.mi.me.m.ms.onu.med18", "hmedcon2cha", "java/lang/Exception", ProfileManager.VERSION);
                                            AppBrandLogger.e("MediaContentObserver", "handleMediaContentChange fail", e);
                                            if (0 == 0 || cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.isClosed()) {
                                                return;
                                            }
                                        }
                                        if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query == null) {
                                            AppBrandLogger.i("MediaContentObserver", "handleMediaContentChange cursor == null");
                                            return;
                                        }
                                        if (!cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToFirst()) {
                                            AppBrandLogger.i("MediaContentObserver", "handleMediaContentChange !cursor.moveToFirst()");
                                            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.isClosed()) {
                                                return;
                                            }
                                        } else {
                                            LIZJ(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(LIZ(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, "_data")), cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(LIZ(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, "datetaken")));
                                            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.isClosed()) {
                                                return;
                                            }
                                        }
                                        cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                                    } catch (Throwable th) {
                                        if (0 != 0 && !cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.isClosed()) {
                                            cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                                        }
                                        throw th;
                                    }
                                }

                                {
                                    super(null);
                                    this.LIZ = uri;
                                    this.LIZIZ = c0hen;
                                }

                                public final void LIZJ(String str, long j) {
                                    boolean z2;
                                    String lowerCase = str.toLowerCase();
                                    String[] strArr = C0HEI.LJFF;
                                    int length = strArr.length;
                                    int i = 0;
                                    while (true) {
                                        if (i < length) {
                                            if (lowerCase.contains(strArr[i])) {
                                                break;
                                            } else {
                                                i++;
                                            }
                                        } else {
                                            if (DevicesUtil.isHuawei() && lowerCase.contains("/dcim/camera/")) {
                                                for (String str2 : C0HEI.LJI) {
                                                    if (!lowerCase.contains(str2)) {
                                                    }
                                                }
                                            }
                                            z2 = false;
                                        }
                                    }
                                    z2 = true;
                                    if (z2) {
                                        C0HEN c0hen = this.LIZIZ;
                                        if (c0hen != null) {
                                            Iterator it = ((CopyOnWriteArrayList) ((C0HEL) c0hen).LIZ.LIZIZ).iterator();
                                            while (it.hasNext()) {
                                                ((ICaptureScreenManager.CaptureScreenListener) it.next()).onCaptureScreen(str, j);
                                            }
                                            AppBrandLogger.d("MediaContentObserver", "handleMediaRowData data:", str, "dateTaken:", Long.valueOf(j));
                                            return;
                                        }
                                        return;
                                    }
                                    AppBrandLogger.d("MediaContentObserver", "Not screenshot event data:", str);
                                }
                            };
                        }
                        if (c0hei.LIZLLL == null) {
                            c0hei.LIZLLL = new ContentObserver(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, c0hei.LIZIZ) { // from class: X.0HEH
                                public final Uri LIZ;
                                public final C0HEN LIZIZ;
                                public AsyncContext _async_context;

                                public static int LIZ(Cursor cursor, String str) {
                                    if (HeliosOptimize.shouldSkip(104503, cursor)) {
                                        return cursor.getColumnIndex(str);
                                    }
                                    Object[] objArr = {str};
                                    if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
                                        return cursor.getColumnIndex(str);
                                    }
                                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                                    ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
                                    extraInfo.setHashTokenValue(59180691);
                                    extraInfo.psm = 0;
                                    Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
                                    if (resultPreInvoke.isIntercept()) {
                                        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                                        return ((Integer) resultPreInvoke.getReturnValue()).intValue();
                                    }
                                    int columnIndex = cursor.getColumnIndex(str);
                                    heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
                                    return columnIndex;
                                }

                                @Override // android.database.ContentObserver
                                public final void onChange(boolean z2) {
                                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                                    try {
                                        LIZIZ(z2);
                                    } finally {
                                        CallbackContextCarrier.restore(zReplay);
                                    }
                                }

                                public final void LIZIZ(boolean z2) {
                                    super.onChange(z2);
                                    AppBrandLogger.d("MediaContentObserver", "onChange mContentUri:", this.LIZ, "selfChange:", Boolean.valueOf(z2));
                                    Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = null;
                                    try {
                                        try {
                                            cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(HostAppInfoUtil.getHostApplication().getContentResolver(), this.LIZ, C0HEI.LJII, null, null, "date_added desc limit 1");
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.mi.me.m.ms.onu.med18", "hmedcon2cha", "java/lang/Exception", ProfileManager.VERSION);
                                            AppBrandLogger.e("MediaContentObserver", "handleMediaContentChange fail", e);
                                            if (0 == 0 || cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.isClosed()) {
                                                return;
                                            }
                                        }
                                        if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query == null) {
                                            AppBrandLogger.i("MediaContentObserver", "handleMediaContentChange cursor == null");
                                            return;
                                        }
                                        if (!cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToFirst()) {
                                            AppBrandLogger.i("MediaContentObserver", "handleMediaContentChange !cursor.moveToFirst()");
                                            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.isClosed()) {
                                                return;
                                            }
                                        } else {
                                            LIZJ(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(LIZ(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, "_data")), cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(LIZ(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, "datetaken")));
                                            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.isClosed()) {
                                                return;
                                            }
                                        }
                                        cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                                    } catch (Throwable th) {
                                        if (0 != 0 && !cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.isClosed()) {
                                            cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                                        }
                                        throw th;
                                    }
                                }

                                {
                                    super(null);
                                    this.LIZ = uri;
                                    this.LIZIZ = c0hen;
                                }

                                public final void LIZJ(String str, long j) {
                                    boolean z2;
                                    String lowerCase = str.toLowerCase();
                                    String[] strArr = C0HEI.LJFF;
                                    int length = strArr.length;
                                    int i = 0;
                                    while (true) {
                                        if (i < length) {
                                            if (lowerCase.contains(strArr[i])) {
                                                break;
                                            } else {
                                                i++;
                                            }
                                        } else {
                                            if (DevicesUtil.isHuawei() && lowerCase.contains("/dcim/camera/")) {
                                                for (String str2 : C0HEI.LJI) {
                                                    if (!lowerCase.contains(str2)) {
                                                    }
                                                }
                                            }
                                            z2 = false;
                                        }
                                    }
                                    z2 = true;
                                    if (z2) {
                                        C0HEN c0hen = this.LIZIZ;
                                        if (c0hen != null) {
                                            Iterator it = ((CopyOnWriteArrayList) ((C0HEL) c0hen).LIZ.LIZIZ).iterator();
                                            while (it.hasNext()) {
                                                ((ICaptureScreenManager.CaptureScreenListener) it.next()).onCaptureScreen(str, j);
                                            }
                                            AppBrandLogger.d("MediaContentObserver", "handleMediaRowData data:", str, "dateTaken:", Long.valueOf(j));
                                            return;
                                        }
                                        return;
                                    }
                                    AppBrandLogger.d("MediaContentObserver", "Not screenshot event data:", str);
                                }
                            };
                        }
                        if (Build.VERSION.SDK_INT > 28) {
                            z = true;
                        }
                        C0HEI.LIZ(c0hei.LJ.getContentResolver(), MediaStore.Images.Media.INTERNAL_CONTENT_URI, z, c0hei.LIZJ);
                        C0HEI.LIZ(c0hei.LJ.getContentResolver(), MediaStore.Images.Media.EXTERNAL_CONTENT_URI, z, c0hei.LIZLLL);
                        c0hei.LIZ = true;
                    }
                }
                ((CopyOnWriteArrayList) c0hek.LIZIZ).add(captureScreenListener);
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.device.manager.ICaptureScreenManager
            public final void unregisterCaptureScreenListener(ICaptureScreenManager.CaptureScreenListener captureScreenListener) {
                C0HEK c0hek = C0HEM.LIZ;
                if (captureScreenListener == null) {
                    c0hek.getClass();
                    return;
                }
                ((CopyOnWriteArrayList) c0hek.LIZIZ).remove(captureScreenListener);
                if (((CopyOnWriteArrayList) c0hek.LIZIZ).size() != 0) {
                    return;
                }
                C0HEI c0hei = c0hek.LIZ;
                if (!c0hei.LIZ) {
                    AppBrandLogger.d("TakeScreenshotManager", "observers is unregister");
                    return;
                }
                if (c0hei.LIZJ != null) {
                    C0HEI.LIZIZ(c0hei.LJ.getContentResolver(), c0hei.LIZJ);
                }
                if (c0hei.LIZLLL != null) {
                    C0HEI.LIZIZ(c0hei.LJ.getContentResolver(), c0hei.LIZLLL);
                }
                c0hei.LIZJ = null;
                c0hei.LIZLLL = null;
                c0hei.LIZ = false;
            }
        };
    }
}
