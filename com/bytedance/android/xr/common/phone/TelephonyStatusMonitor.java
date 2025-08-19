package com.bytedance.android.xr.common.phone;

import X.C1817510xHu;
import X.C1821010xNY;
import X.C1821020xNZ;
import X.C1822560xQ3;
import X.C1823620xRl;
import X.InterfaceC1821030xNa;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.telephony.PhoneStateListener;
import android.telephony.TelephonyManager;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.business.event.XrRtcMonitorHelper;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.statemachine.RoomState;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.device.info.TelephonyManagerEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes31.dex */
public final class TelephonyStatusMonitor {
    public static final C1823620xRl LJII = new C1823620xRl();
    public final ArrayList<InterfaceC1821030xNa> LIZ;
    public final Context LIZIZ;
    public final TelephonyManager LIZJ;
    public final Lazy LIZLLL;
    public boolean LJ;
    public final C1821010xNY LJFF;
    public final C1821020xNZ LJI;

    public final void LIZIZ() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.PHONE_STATE");
        intentFilter.setPriority(UserPublishActiveness.INVALID_VALUE);
        if (Build.VERSION.SDK_INT >= 26) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(this.LIZIZ, this.LJFF, intentFilter, 2);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(this.LIZIZ, this.LJFF, intentFilter);
        }
        this.LJ = true;
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0xNY] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0xNZ] */
    public TelephonyStatusMonitor(Context context) {
        TelephonyManager telephonyManager;
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = new ArrayList<>();
        this.LIZIZ = context;
        Object systemService = context.getSystemService("phone");
        if (systemService instanceof TelephonyManager) {
            telephonyManager = (TelephonyManager) systemService;
        } else {
            telephonyManager = null;
        }
        this.LIZJ = telephonyManager;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(107));
        this.LJFF = new BroadcastReceiver() { // from class: X.0xNY
            public AsyncContext _async_context;

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(context2, intent);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public final void LIZ(Context context2, Intent intent) throws JSONException {
                RoomState roomState;
                AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                LocationManagerLancet.dealWithLocationEnableChanged(intent);
                if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                    PlayerJatoHelper.onReceiverReceive();
                }
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(intent, "intent");
                String stringExtra = intent.getStringExtra("state");
                C1817510xHu c1817510xHu = C1817510xHu.LIZ;
                XrRoomInfo xrRoomInfoLIZJ = C1817510xHu.LIZJ();
                if (xrRoomInfoLIZJ != null) {
                    roomState = xrRoomInfoLIZJ.LJJIL;
                } else {
                    roomState = null;
                }
                XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
                XrRtcMonitorHelper.LJIILLIIL(stringExtra, XrRtcMonitorHelper.LIZIZ(roomState));
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("telephonyReceiver state=");
                sb.append(stringExtra);
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "TelephonyStatusMonitor", StringBuilderCache.release(sb), 1);
                Iterator<InterfaceC1821030xNa> it = this.LIZ.LIZ.iterator();
                while (it.hasNext()) {
                    InterfaceC1821030xNa next = it.next();
                    if (Intrinsics.areEqual(TelephonyManager.EXTRA_STATE_OFFHOOK, stringExtra)) {
                        next.LIZIZ();
                    } else if (Intrinsics.areEqual(TelephonyManager.EXTRA_STATE_RINGING, stringExtra)) {
                        next.LIZ();
                    } else if (Intrinsics.areEqual(TelephonyManager.EXTRA_STATE_IDLE, stringExtra)) {
                        next.onIdle();
                    }
                }
            }
        };
        this.LJI = new PhoneStateListener() { // from class: X.0xNZ
            @Override // android.telephony.PhoneStateListener
            public final void onCallStateChanged(int i, String str) throws JSONException {
                boolean zShouldSkip = HeliosOptimize.shouldSkip(104600, this);
                Object[] objArr = {Integer.valueOf(i), str};
                if (!(HeliosOptimize.shouldSkip(104600, this, objArr) | zShouldSkip)) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(ILjava/lang/String;)V");
                    extraInfo.setHashTokenValue(38714978);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(104600, "com/bytedance/android/xr/common/phone/TelephonyStatusMonitor$mRtcPhoneStateListener$1", "onCallStateChanged", this, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                }
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onCallStateChanged state=");
                sb.append(i);
                RoomState roomState = null;
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "TelephonyStatusMonitor", StringBuilderCache.release(sb), 1);
                C1817510xHu c1817510xHu = C1817510xHu.LIZ;
                XrRoomInfo xrRoomInfoLIZJ = C1817510xHu.LIZJ();
                if (xrRoomInfoLIZJ != null) {
                    roomState = xrRoomInfoLIZJ.LJJIL;
                }
                XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
                XrRtcMonitorHelper.LJIILLIIL(String.valueOf(i), XrRtcMonitorHelper.LIZIZ(roomState));
                Iterator<InterfaceC1821030xNa> it = this.LIZ.LIZ.iterator();
                while (it.hasNext()) {
                    InterfaceC1821030xNa next = it.next();
                    if (2 == i) {
                        next.LIZIZ();
                    } else if (1 == i) {
                        next.LIZ();
                    } else if (i == 0) {
                        next.onIdle();
                    }
                }
            }
        };
    }

    public final void LIZ(InterfaceC1821030xNa listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.add(listener);
        if (this.LIZ.size() > 0) {
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("add. ");
            sb.append(this.LIZ.size());
            sb.append(", monitorByReceiver=");
            sb.append(((Boolean) this.LIZLLL.getValue()).booleanValue());
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "TelephonyStatusMonitor", StringBuilderCache.release(sb), 1);
            if (((Boolean) this.LIZLLL.getValue()).booleanValue()) {
                LIZIZ();
                return;
            }
            try {
                TelephonyManager telephonyManager = this.LIZJ;
                if (telephonyManager == null) {
                    return;
                }
                TelephonyManagerEntry.Companion.listenUnsafe(telephonyManager, this.LJI, 32, TokenCert.Companion.with("bpea-privacy_listen_for_query_call_stats"));
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.com.pho11.tel4", "atel1stalis", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "TelephonyStatusMonitor", "listenUnsafe BPEAException.", 1);
                LIZIZ();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.x.com.pho11.tel4", "atel1stalis", "java/lang/Throwable", ProfileManager.VERSION);
                XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                C1817510xHu c1817510xHu = C1817510xHu.LIZ;
                xrRtcLogger2.LIZ(C1817510xHu.LIZIZ(), "TelephonyStatusMonitor", "listenUnsafe error", th);
            }
        }
    }
}
