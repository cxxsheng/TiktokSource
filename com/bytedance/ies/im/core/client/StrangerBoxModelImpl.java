package com.bytedance.ies.im.core.client;

import X.AbstractC1860370yP2;
import X.C1865490yXI;
import X.C20433614qh;
import X.C20437814rN;
import X.C20437914rO;
import X.InterfaceC1865550yXO;
import X.InterfaceC1865560yXP;
import android.os.SystemClock;
import com.bytedance.ies.im.core.api.client.RefreshStrangerSource;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.im.core.exp.ImStrangerBoxNetLimitRefreshExperiment;
import com.bytedance.ies.im.core.opt.SDKMessagePuller;
import com.bytedance.ies.im.core.sdk.SDKManager;
import com.bytedance.im.core.stranger.StrangerBox;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.iescore.depend.NetworkDependImpl;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class StrangerBoxModelImpl extends AbstractC1860370yP2 implements InterfaceC1865550yXO, InterfaceC1865560yXP {
    public static final StrangerBoxModelImpl b;
    public static final Lazy c;
    public static long d;
    public static volatile boolean e;

    static {
        StrangerBoxModelImpl strangerBoxModelImpl = new StrangerBoxModelImpl();
        b = strangerBoxModelImpl;
        c = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(234));
        d = -1L;
        C20433614qh.LJIJJ().U2(strangerBoxModelImpl);
        C20437814rN.LJ();
        NetworkDependImpl.LIZ.LIZ(strangerBoxModelImpl);
    }

    @Override // X.InterfaceC1865550yXO
    public final void FV(StrangerBox strangerBox) {
        Iterator it = ((CopyOnWriteArraySet) c.getValue()).iterator();
        while (it.hasNext()) {
            ((InterfaceC1865550yXO) it.next()).FV(strangerBox);
        }
    }

    public final void LIZ(RefreshStrangerSource source) {
        Intrinsics.checkNotNullParameter(source, "source");
        C20437814rN.LJ();
        boolean zLIZJ = NetworkDependImpl.LIZ.LIZJ();
        C20437814rN.LIZLLL();
        C20437914rO c20437914rO = C20437914rO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshStrangerBox: ");
        sb.append(zLIZJ);
        c20437914rO.LIZJ("StrangerBoxModel", StringBuilderCache.release(sb));
        if (((Boolean) ImStrangerBoxNetLimitRefreshExperiment.LIZ.getValue()).booleanValue()) {
            LIZIZ(source);
        } else {
            if (!zLIZJ) {
                return;
            }
            LIZIZ(source);
        }
    }

    @Override // X.InterfaceC1865560yXP
    public final void LIZLLL(C1865490yXI stateInfo) {
        Intrinsics.checkNotNullParameter(stateInfo, "stateInfo");
        C20437814rN.LJ();
        boolean zLIZJ = NetworkDependImpl.LIZ.LIZJ();
        C20437814rN.LIZLLL();
        C20437914rO c20437914rO = C20437914rO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onNetworkStateChanged: ");
        sb.append(zLIZJ);
        c20437914rO.LIZJ("StrangerBoxModel", StringBuilderCache.release(sb));
        if (e && zLIZJ) {
            LIZIZ(RefreshStrangerSource.NET);
        }
    }

    public static void LIZIZ(RefreshStrangerSource refreshStrangerSource) {
        if (!C20433614qh.LJJ()) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis() - d;
        C20437814rN.LIZLLL();
        C20437914rO c20437914rO = C20437914rO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshStrangerBoxInternal: ");
        sb.append(refreshStrangerSource);
        sb.append(", ");
        sb.append(jUptimeMillis);
        c20437914rO.LIZJ("StrangerBoxModel", StringBuilderCache.release(sb));
        if (SDKManager.o.getIIMUtilService().getCommonUtil().isStrangerSyncOptimization()) {
            if (refreshStrangerSource == RefreshStrangerSource.FOLLOW_FORCE) {
                SDKMessagePuller.LIZ.LIZLLL(4, "refreshStrangerBoxInternal");
            } else if (refreshStrangerSource == RefreshStrangerSource.COLD_UP || refreshStrangerSource == RefreshStrangerSource.FAKE_DELETE || refreshStrangerSource == RefreshStrangerSource.MOVE_OUT_CONV || refreshStrangerSource == RefreshStrangerSource.PRIVATE_SESSION_MANAGER || !C20433614qh.LJIJJ().LJLJJLL()) {
                C20433614qh.LJIJJ().LLJLL();
            }
        } else if (jUptimeMillis >= ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            C20437814rN.LIZLLL();
            c20437914rO.LIZJ("StrangerBoxModel", "refreshStrangerBoxInternal real");
            d = SystemClock.uptimeMillis();
            C20433614qh.LJIJJ().LLJLL();
        }
        e = true;
    }
}
