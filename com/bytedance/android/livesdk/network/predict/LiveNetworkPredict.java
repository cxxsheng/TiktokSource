package com.bytedance.android.livesdk.network.predict;

import X.C03IB;
import X.C935860aLt;
import X.C935870aLu;
import X.C935880aLv;
import X.C935890aLw;
import X.InterfaceC912590ZkM;
import X.RunnableC935910aLy;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer;
import com.bytedance.android.live.player.api.ILivePlayerStatus;
import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp;
import com.bytedance.android.livehostapi.foundation.depend.ITTNetNQEConfigHelper;
import com.bytedance.android.livesdk.network.predict.LiveNetworkPredict;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.service.ILiveNetworkPredict;
import com.bytedance.android.livesdkapi.service.LiveNetLevel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttm.player.MediaPlayer;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class LiveNetworkPredict implements ILiveNetworkPredict {
    public int a = -2;
    public final RunnableC935910aLy b = new Runnable() { // from class: X.0aLy
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            this.a.getClass();
            int iLIZIZ = LiveNetworkPredict.LIZIZ();
            if (iLIZIZ >= 0) {
                C935880aLv.LIZ.getClass();
                C935880aLv.LJI = iLIZIZ;
                C935880aLv.LJII = System.currentTimeMillis();
            }
        }
    };
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR));

    @Override // com.bytedance.android.livesdkapi.service.ILiveNetworkPredict
    public final int LLII() {
        if (this.a < 0) {
            return 0;
        }
        return 1;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveNetworkPredict
    public final int obtainLiveSpeed() {
        return LIZIZ();
    }

    public final C935890aLw LIZJ() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (C935890aLw) value;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveNetworkPredict
    public final int obtainSynthesizePredictValue() {
        return LJ().getValue();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveNetworkPredict
    public final int y1() {
        return LJ().getLevel();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveNetworkPredict
    public final int obtainVideoSpeed() {
        ITTNetNQEConfigHelper tTNetNQEConfigHelper = ((IMiddlewareHostApp) ServiceManager.LJIIJ(IHostApp.class)).getTTNetNQEConfigHelper();
        if (tTNetNQEConfigHelper != null) {
            return tTNetNQEConfigHelper.getAverageSpeedInKBps();
        }
        return -1;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveNetworkPredict
    public final int LLJIJIL() {
        if (LIZJ().LIZ() && LIZJ().LJ()) {
            return C935860aLt.LIZ().getLevel();
        }
        return LiveNetLevel.Unknown.INSTANCE.getLevel();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveNetworkPredict
    public final int obtainNetPredictValue() {
        if (LIZJ().LIZ() && LIZJ().LJ()) {
            return C935860aLt.LIZ().getValue();
        }
        return LiveNetLevel.Unknown.INSTANCE.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveNetworkPredict
    public final int LJJJJL() {
        boolean z;
        LiveNetLevel normal;
        if (LIZJ().LIZ() && LIZJ().LJIILIIL()) {
            C935870aLu.LIZ.getClass();
            boolean zLIZ = C935870aLu.LIZ();
            int i = C935870aLu.LIZIZ;
            C03IB c03ib = C935870aLu.LJ;
            if (c03ib != null) {
                long jCurrentTimeMillis = System.currentTimeMillis() - c03ib.LIZLLL;
                if (jCurrentTimeMillis > i) {
                    C935870aLu.LJ = null;
                } else if (jCurrentTimeMillis > 0) {
                    z = true;
                }
                z = false;
            } else {
                z = false;
            }
            if (zLIZ) {
                normal = new LiveNetLevel.ExtremelyPoor(1001);
            } else if (z) {
                normal = new LiveNetLevel.Poor(1002);
            } else {
                normal = new LiveNetLevel.Normal(1003);
            }
            return normal.getLevel();
        }
        return LiveNetLevel.Unknown.INSTANCE.getLevel();
    }

    public static int LIZIZ() {
        String strOptString;
        Object objCreateFailure;
        List<WeakReference<ILivePlayerClient>> listAllPlayerClients = LivePlayer.playerService().allPlayerClients();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listAllPlayerClients.iterator();
        while (it.hasNext()) {
            Object obj = ((Reference) it.next()).get();
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        Iterator it2 = arrayList.iterator();
        boolean z = false;
        int i = 0;
        boolean z2 = false;
        while (it2.hasNext()) {
            ILivePlayerStatus iLivePlayerStatus = (ILivePlayerStatus) it2.next();
            if (Intrinsics.areEqual(iLivePlayerStatus.getLivePlayerState(), "PLAYED")) {
                JSONObject statsLog = iLivePlayerStatus.getStatsLog();
                if (statsLog != null && (strOptString = statsLog.optString("download_Speed:")) != null) {
                    try {
                        i += Integer.parseInt(strOptString);
                        ALogger.i("NetPredict", "live client " + iLivePlayerStatus.identifier() + " download speed:" + strOptString);
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.li.n.pre11.liv598", "col1livspe1", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Result.m1865boximpl(objCreateFailure);
                }
                z2 = true;
            }
        }
        C935880aLv c935880aLv = C935880aLv.LIZ;
        ILivePlatformPlayer iLivePlatformPlayerCurRoomPlayer = LivePlatformPlayerManager.INSTANCE.curRoomPlayer();
        if (iLivePlatformPlayerCurRoomPlayer != null && iLivePlatformPlayerCurRoomPlayer.player() != null) {
            z = true;
        }
        c935880aLv.getClass();
        C935880aLv.LJFF = z;
        ALogger.i("NetPredict", "live download speed:" + i + ",hasPlayingClient : " + z2);
        if (!z2) {
            return -1;
        }
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0183  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.livesdkapi.service.LiveNetLevel LJ() {
        /*
            Method dump skipped, instructions count: 1044
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.network.predict.LiveNetworkPredict.LJ():com.bytedance.android.livesdkapi.service.LiveNetLevel");
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveNetworkPredict
    public final void L0(int i, String str) {
        C935870aLu c935870aLu = C935870aLu.LIZ;
        if (str == null) {
            str = "";
        }
        c935870aLu.getClass();
        C935870aLu.LJ = new C03IB(i, str);
        int iLIZIZ = LIZIZ();
        if (iLIZIZ >= 0) {
            C935880aLv.LIZ.getClass();
            C935880aLv.LJI = iLIZIZ;
            C935880aLv.LJII = System.currentTimeMillis();
        }
        GlobalHandler.postDelayed("NetPredict", this.b, 5000L);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveNetworkPredict
    public final void LLJJJJLIIL(int i, String msg) {
        IFeatureService iFeatureService;
        InterfaceC912590ZkM featureManager;
        if (i == -1) {
            C935870aLu.LIZ.getClass();
            ((ArrayList) C935870aLu.LJFF).clear();
        } else {
            C935870aLu.LIZ.getClass();
            Intrinsics.checkNotNullParameter(msg, "msg");
            ((ArrayList) C935870aLu.LJFF).add(new C03IB(i, msg));
        }
        if (this.a != i && (iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class)) != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
            featureManager.LJIILL("live_previous_room_0vv", Integer.valueOf(i), FeatureType.MONITOR);
        }
        this.a = i;
    }
}
