package com.ss.android.ugc.playerkit.radar;

import X.C137N;
import X.C13XD;
import X.C13XM;
import X.C13Y0;
import X.C20059413Tx;
import X.InterfaceC788800UqB;
import Y.ARunnableS16S2100000_40;
import Y.ARunnableS53S1100000_40;
import android.os.Handler;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import com.ss.android.ugc.playerkit.utils.ThreadUtil;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class SimRadar {
    public static Handler handler;

    public static C13XM analyzer() {
        return C13XM.LIZ;
    }

    public static String getSubLogLabel(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str.substring(0, Math.min(6, str.length()));
        }
        return "";
    }

    public static void exec(Runnable runnable) {
        if (PlayerSettingCenter.isSimRadarExecAsync()) {
            if (handler == null) {
                TransmitHandler transmitHandler = new TransmitHandler(ThreadUtil.getHandlerThread("PlayerCommon").getLooper());
                QmiHandler.setName2(transmitHandler, "SimRadar_exec_handler");
                handler = transmitHandler;
            }
            handler.post(runnable);
            return;
        }
        runnable.run();
    }

    public static /* synthetic */ void lambda$eventScan$3(String str, JSONObject jSONObject) {
        C13XD.LIZ.onEvent(str, jSONObject);
    }

    public static void eventScan(String str, C137N c137n) {
        if (C13Y0.LIZJ()) {
            exec(new ARunnableS53S1100000_40(c137n.write(), str, 11));
        }
    }

    public static void keyScan(InterfaceC788800UqB interfaceC788800UqB, String str, Object... objArr) {
        keyScan(interfaceC788800UqB.LJJJJZI(), str, objArr);
    }

    public static void warnScan(InterfaceC788800UqB interfaceC788800UqB, String str, Object... objArr) {
        warnScan(interfaceC788800UqB.LJJJJZI(), str, objArr);
    }

    public static void keyScan(String str, String str2, Object... objArr) {
        exec(new ARunnableS16S2100000_40(str, str2, objArr, 1));
    }

    public static void warnScan(String str, String str2, Object... objArr) {
        exec(new ARunnableS16S2100000_40(str, str2, objArr, 0));
    }

    public static void lambda$keyScan$0(String str, String str2, Object[] objArr) {
        IRadarTransmitter iRadarTransmitterLJIIIIZZ;
        IRadarTransmitter iRadarTransmitterLJIIIIZZ2;
        if (C13Y0.LIZJ()) {
            String msg = C13Y0.LIZLLL(str, str2, objArr);
            Intrinsics.checkNotNullParameter(msg, "msg");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SIM-RADAR-");
            sb.append("K");
            String strRelease = StringBuilderCache.release(sb);
            if (!PlayerSettingCenter.isSimRadarLogWithLogcat() && (iRadarTransmitterLJIIIIZZ = C20059413Tx.LJIIIIZZ()) != null && iRadarTransmitterLJIIIIZZ.remoteTransmitEnabled() && (iRadarTransmitterLJIIIIZZ2 = C20059413Tx.LJIIIIZZ()) != null) {
                iRadarTransmitterLJIIIIZZ2.transmitI(strRelease, msg);
            }
        }
    }

    public static void lambda$warnScan$2(String str, String str2, Object[] objArr) {
        IRadarTransmitter iRadarTransmitterLJIIIIZZ;
        IRadarTransmitter iRadarTransmitterLJIIIIZZ2;
        if (C13Y0.LIZJ()) {
            String msg = C13Y0.LIZLLL(str, str2, objArr);
            Intrinsics.checkNotNullParameter(msg, "msg");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SIM-RADAR-");
            sb.append("KE");
            String strRelease = StringBuilderCache.release(sb);
            if (!PlayerSettingCenter.isSimRadarLogWithLogcat() && (iRadarTransmitterLJIIIIZZ = C20059413Tx.LJIIIIZZ()) != null && iRadarTransmitterLJIIIIZZ.remoteTransmitEnabled() && (iRadarTransmitterLJIIIIZZ2 = C20059413Tx.LJIIIIZZ()) != null) {
                iRadarTransmitterLJIIIIZZ2.transmitW(strRelease, msg);
            }
        }
    }

    public static void errorScan(InterfaceC788800UqB interfaceC788800UqB, String str, RadarException radarException, Object... objArr) {
        errorScan(interfaceC788800UqB.LJJJJZI(), str, radarException, objArr);
    }

    public static void errorScan(final String str, final String str2, final RadarException radarException, final Object... objArr) {
        exec(new Runnable() { // from class: X.13XE
            @Override // java.lang.Runnable
            public final void run() {
                SimRadar.lambda$errorScan$1(str, str2, objArr, radarException);
            }
        });
    }

    public static void lambda$errorScan$1(String str, String str2, Object[] objArr, RadarException radarException) {
        IRadarTransmitter iRadarTransmitterLJIIIIZZ;
        IRadarTransmitter iRadarTransmitterLJIIIIZZ2;
        if (C13Y0.LIZJ()) {
            String msg = C13Y0.LIZLLL(str, str2, objArr);
            Intrinsics.checkNotNullParameter(msg, "msg");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SIM-RADAR-");
            sb.append("KE");
            String strRelease = StringBuilderCache.release(sb);
            if (!PlayerSettingCenter.isSimRadarLogWithLogcat() && (iRadarTransmitterLJIIIIZZ = C20059413Tx.LJIIIIZZ()) != null && iRadarTransmitterLJIIIIZZ.remoteTransmitEnabled() && (iRadarTransmitterLJIIIIZZ2 = C20059413Tx.LJIIIIZZ()) != null) {
                iRadarTransmitterLJIIIIZZ2.transmitE(strRelease, msg, radarException);
            }
        }
    }
}
