package com.bytedance.android.xr.utils;

import X.C1621630sBy;
import X.C1812620xA1;
import X.C1814770xDU;
import X.C1816220xFp;
import X.C1817510xHu;
import X.C1817900xIX;
import X.C1819660xLN;
import X.C1822560xQ3;
import X.InterfaceC1816140xFh;
import X.InterfaceC1819680xLP;
import android.app.KeyguardManager;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothHeadset;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.media.AudioManager;
import android.os.Build;
import android.os.PowerManager;
import com.GlobalProxyLancet;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xr.business.ab.XrKefuMediaModeExp;
import com.bytedance.android.xr.business.manager.xr.RoomInfoUtils;
import com.bytedance.android.xr.business.manager.xr.XRLiveCoreController;
import com.bytedance.android.xr.business.model.XrEvnModel;
import com.bytedance.android.xr.business.rtcmanager.systemservice.AVNoticeManager;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.utils.SystemInteractManager;
import com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.device.info.SensorEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class SystemInteractManager {
    public static final Lazy<SystemInteractManager> LJIIIIZZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, new Function0<SystemInteractManager>() { // from class: com.bytedance.android.xr.utils.SystemInteractManager$Companion$instance$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ SystemInteractManager invoke() {
            return new SystemInteractManager();
        }
    });
    public final Sensor LIZLLL;
    public final C1816220xFp LJ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SystemInteractManager$mPowerManager$2) new Function0<PowerManager>() { // from class: com.bytedance.android.xr.utils.SystemInteractManager$mPowerManager$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ PowerManager invoke() {
            Object systemService = XQContext.INSTANCE.getContextSecurity().getSystemService("power");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.PowerManager");
            return (PowerManager) systemService;
        }
    });
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((SystemInteractManager$mAudioManager$2) new Function0<AudioManager>() { // from class: com.bytedance.android.xr.utils.SystemInteractManager$mAudioManager$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ AudioManager invoke() {
            Object systemService = XQContext.INSTANCE.getContextSecurity().getSystemService("audio");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
            return (AudioManager) systemService;
        }
    });
    public final List<InterfaceC1816140xFh> LIZJ = new ArrayList();
    public final String LJFF = "r:wake_tag";
    public final String LJI = "SystemInteractManager";
    public final CopyOnWriteArraySet<InterfaceC1819680xLP> LJII = new CopyOnWriteArraySet<>();

    public static int LIZ(Context context) {
        if (HeliosOptimize.shouldSkip(102608, context)) {
            return context.checkSelfPermission("android.permission.BLUETOOTH_CONNECT");
        }
        Object[] objArr = {"android.permission.BLUETOOTH_CONNECT"};
        if (HeliosOptimize.shouldSkip(102608, context, objArr)) {
            return context.checkSelfPermission("android.permission.BLUETOOTH_CONNECT");
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.proxyCallerToken = "auto_cert_".concat(String.valueOf(-2057852775));
        extraInfo.setHashTokenValue(-2057852775);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102608, "android/content/Context", "checkSelfPermission", context, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : context.checkSelfPermission("android.permission.BLUETOOTH_CONNECT");
    }

    public final AudioManager LIZIZ() {
        return (AudioManager) this.LIZIZ.getValue();
    }

    public static boolean LJ() {
        Object systemService = XQContext.INSTANCE.getContextSecurity().getSystemService("keyguard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.KeyguardManager");
        return ((KeyguardManager) systemService).inKeyguardRestrictedInputMode();
    }

    public static boolean LJII() {
        XrEvnModel xrEvnModel;
        Lazy lazy = RoomInfoUtils.LIZ;
        XrRoomInfo xrRoomInfoLIZ = RoomInfoUtils.LIZ();
        if ((xrRoomInfoLIZ != null && (xrEvnModel = xrRoomInfoLIZ.LJI) != null && xrEvnModel.getHasJoinRtcRoom()) || AVNoticeManager.LJIIIIZZ) {
            return true;
        }
        return false;
    }

    public static void LJIIIIZZ() {
        if (!LJ()) {
            return;
        }
        SystemInteractManager systemInteractManagerLIZ = C1812620xA1.LIZ();
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) systemInteractManagerLIZ.LIZ.getValue()).newWakeLock(268435462, systemInteractManagerLIZ.LJFF);
        Intrinsics.checkNotNullExpressionValue(wakeLockNewWakeLock, "newWakeLock(...)");
        wakeLockNewWakeLock.acquire(60000L);
        wakeLockNewWakeLock.release();
    }

    public final boolean LIZLLL() {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        String str = this.LJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isHeadsSetOn, isWiredHeadsetOn=");
        sb.append(LJFF());
        sb.append(", isWirelessHeadsetOn=");
        sb.append(LJI());
        C1822560xQ3.LIZLLL(xrRtcLogger, str, StringBuilderCache.release(sb), null, 4);
        if (!LJFF() && !LJI()) {
            return false;
        }
        return true;
    }

    public final boolean LJFF() {
        XRLiveCoreController xRLiveCoreController = XRLiveCoreController.a;
        xRLiveCoreController.getClass();
        IXRLiveCore iXRLiveCore = XRLiveCoreController.d;
        if (iXRLiveCore != null && iXRLiveCore.isRtcEngineReady()) {
            xRLiveCoreController.getClass();
            IXRLiveCore iXRLiveCore2 = XRLiveCoreController.d;
            if (iXRLiveCore2 != null && iXRLiveCore2.isHeadSetOn()) {
                return true;
            }
            return false;
        }
        return LIZIZ().isWiredHeadsetOn();
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.0xFp] */
    public SystemInteractManager() {
        Object systemService;
        SensorManager sensorManager;
        Context context = XQContext.INSTANCE.getContext();
        Sensor defaultSensor = null;
        if (context != null) {
            systemService = context.getSystemService("sensor");
        } else {
            systemService = null;
        }
        if ((systemService instanceof SensorManager) && (sensorManager = (SensorManager) systemService) != null) {
            defaultSensor = SensorEntry.Companion.getDefaultSensor(sensorManager, 8, TokenCert.Companion.with("bpea-bpea_device_sensor_av_call"));
        }
        this.LIZLLL = defaultSensor;
        this.LJ = new SensorEventListener() { // from class: X.0xFp
            @Override // android.hardware.SensorEventListener
            public final void onAccuracyChanged(Sensor sensor, int i) {
            }

            @Override // android.hardware.SensorEventListener
            public final void onSensorChanged(SensorEvent sensorEvent) {
                Float fValueOf;
                if (sensorEvent == null) {
                    return;
                }
                float f = sensorEvent.values[0];
                Sensor sensor = this.a.LIZLLL;
                if (sensor != null) {
                    fValueOf = Float.valueOf(sensor.getMaximumRange());
                } else {
                    fValueOf = null;
                }
                if (Intrinsics.areEqual(f, fValueOf)) {
                    SystemInteractManager systemInteractManager = this.a;
                    Iterator it = ((ArrayList) systemInteractManager.LIZJ).iterator();
                    while (it.hasNext()) {
                        ((InterfaceC1816140xFh) it.next()).LIZ(true, ((PowerManager) systemInteractManager.LIZ.getValue()).isScreenOn(), sensorEvent);
                    }
                    return;
                }
                SystemInteractManager systemInteractManager2 = this.a;
                Iterator it2 = ((ArrayList) systemInteractManager2.LIZJ).iterator();
                while (it2.hasNext()) {
                    ((InterfaceC1816140xFh) it2.next()).LIZ(false, ((PowerManager) systemInteractManager2.LIZ.getValue()).isScreenOn(), sensorEvent);
                }
            }
        };
    }

    public static boolean LJI() {
        int size;
        List listLIZLLL;
        List listLIZLLL2;
        XRLiveCoreController.a.getClass();
        IXRLiveCore iXRLiveCore = XRLiveCoreController.d;
        if (iXRLiveCore != null && iXRLiveCore.isRtcEngineReady()) {
            IXRLiveCore iXRLiveCore2 = XRLiveCoreController.d;
            if (iXRLiveCore2 != null && iXRLiveCore2.isBluetoothHeadSetOn()) {
                return true;
            }
            return false;
        }
        try {
            BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
            if (defaultAdapter == null) {
                return false;
            }
            if (Build.VERSION.SDK_INT < 34 || LIZ(C1621630sBy.LJI()) == 0) {
                int iCom_ss_android_ugc_aweme_lancet_BluetoothTarget34Lancet_getProfileConnectionState = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BluetoothTarget34Lancet_getProfileConnectionState(defaultAdapter, 1);
                if (2 != iCom_ss_android_ugc_aweme_lancet_BluetoothTarget34Lancet_getProfileConnectionState) {
                }
                return true;
            }
            C1819660xLN.LIZ.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hasBluetoothHeadsetConnected, connected devices size = ");
            BluetoothHeadset bluetoothHeadset = C1819660xLN.LIZIZ;
            if (bluetoothHeadset != null && (listLIZLLL2 = C1819660xLN.LIZLLL(bluetoothHeadset)) != null) {
                size = listLIZLLL2.size();
            } else {
                size = 0;
            }
            sb.append(size);
            StringBuilderCache.release(sb);
            BluetoothHeadset bluetoothHeadset2 = C1819660xLN.LIZIZ;
            if (bluetoothHeadset2 != null && (listLIZLLL = C1819660xLN.LIZLLL(bluetoothHeadset2)) != null) {
                if (listLIZLLL.size() > 0) {
                    return true;
                }
                return false;
            }
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.ut.sys12", "iswirhea3o", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public final void LIZJ(boolean z) {
        Boolean boolValueOf;
        XrEvnModel xrEvnModel;
        Lazy lazy = RoomInfoUtils.LIZ;
        C1817510xHu c1817510xHu = C1817510xHu.LIZ;
        XrRoomInfo xrRoomInfoLIZJ = C1817510xHu.LIZJ();
        if (xrRoomInfoLIZJ == null || !xrRoomInfoLIZJ.LJJIIZI()) {
            Lazy lazy2 = XrKefuMediaModeExp.LIZ;
            if (!XrKefuMediaModeExp.LIZ(RoomInfoUtils.LIZ())) {
                if (LJII()) {
                    C1817900xIX c1817900xIX = C1814770xDU.f3758Y.Q;
                    if (c1817900xIX != null) {
                        c1817900xIX.handleHeadsetStatusChange(z);
                    }
                } else if (!z) {
                    LIZIZ().setMode(3);
                } else {
                    LIZIZ().setMode(0);
                }
            }
        }
        try {
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            String str = this.LJI;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setSpeakerPhoneOn, set isSpeakerphoneOn,checkToSpeakerMode=");
            sb.append(z);
            sb.append(", RoomInfoUtils.getCurrentRoomInfo()?.xrEvnModel?.hasJoinRtcRoom=");
            XrRoomInfo xrRoomInfoLIZ = RoomInfoUtils.LIZ();
            if (xrRoomInfoLIZ != null && (xrEvnModel = xrRoomInfoLIZ.LJI) != null) {
                boolValueOf = Boolean.valueOf(xrEvnModel.getHasJoinRtcRoom());
            } else {
                boolValueOf = null;
            }
            sb.append(boolValueOf);
            sb.append(",hasJoinedRtcRoom=");
            XRLiveCoreController.a.getClass();
            sb.append(XRLiveCoreController.LIZLLL());
            sb.append(',');
            C1822560xQ3.LIZLLL(xrRtcLogger, null, str, StringBuilderCache.release(sb), 1);
            if (LJII()) {
                IXRLiveCore iXRLiveCore = XRLiveCoreController.d;
                if (iXRLiveCore != null) {
                    iXRLiveCore.setEnableSpeakerphone(z);
                    return;
                }
                return;
            }
            LIZIZ().setSpeakerphoneOn(z);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.ut.sys12", "sespe4phoo", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
