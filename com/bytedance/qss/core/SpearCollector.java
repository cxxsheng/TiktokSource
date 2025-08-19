package com.bytedance.qss.core;

import X.C03ID;
import X.C03IG;
import X.C0G0I;
import X.C1GU0;
import X.C1GU2;
import X.C1GU3;
import X.InterfaceC1236270iAQ;
import X.InterfaceC1236280iAR;
import X.InterfaceC1291870jc6;
import X.InterfaceC1291880jc7;
import X.InterfaceC1671830tUw;
import X.InterfaceC2337141GTt;
import X.InterfaceC856650XcK;
import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.manager.TaskManager;
import com.bytedance.qss.logger.LLog;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.ttm.player.MediaPlayer;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;

/* loaded from: classes48.dex */
public final class SpearCollector {
    public static final Lazy LIZ = C0G0I.LIZ(AFLambdaS349S0000000_51.get$arr$(159));
    public static final Lazy LIZIZ = C0G0I.LIZ(AFLambdaS349S0000000_51.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
    public static final Lazy LIZJ = C0G0I.LIZ(AFLambdaS349S0000000_51.get$arr$(BalanceExecutionNormalLow.ID));
    public static final Lazy LIZLLL = C0G0I.LIZ(AFLambdaS349S0000000_51.get$arr$(162));
    public static final Lazy LJ = C0G0I.LIZ(AFLambdaS349S0000000_51.get$arr$(163));
    public static final Lazy LJFF = C0G0I.LIZ(AFLambdaS349S0000000_51.get$arr$(164));
    public static final Lazy LJI = C0G0I.LIZ(AFLambdaS349S0000000_51.get$arr$(161));
    public static final Lazy LJII = C0G0I.LIZ(AFLambdaS349S0000000_51.get$arr$(157));
    public static final Lazy LJIIIIZZ = C0G0I.LIZ(AFLambdaS349S0000000_51.get$arr$(158));

    public static void LIZ() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        C03IG.LIZ(C1GU3.class, AFLambdaS349S0000000_51.get$arr$(148));
        C03IG.LIZ(C1GU2.class, AFLambdaS349S0000000_51.get$arr$(149));
        C03IG.LIZ(InterfaceC1236280iAR.class, AFLambdaS349S0000000_51.get$arr$(150));
        C03IG.LIZ(InterfaceC1291870jc6.class, AFLambdaS349S0000000_51.get$arr$(151));
        C03IG.LIZ(InterfaceC1291880jc7.class, AFLambdaS349S0000000_51.get$arr$(152));
        C03IG.LIZ(C1GU0.class, AFLambdaS349S0000000_51.get$arr$(153));
        C03IG.LIZ(C03ID.class, AFLambdaS349S0000000_51.get$arr$(154));
        C03IG.LIZ(InterfaceC1671830tUw.class, AFLambdaS349S0000000_51.get$arr$(155));
        C03IG.LIZ(InterfaceC1236270iAQ.class, AFLambdaS349S0000000_51.get$arr$(156));
        long jUptimeMillis2 = SystemClock.uptimeMillis();
        LLog.LJ.getClass();
        if (LLog.LIZIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addSpearApi cost ");
            sb.append(jUptimeMillis2 - jUptimeMillis);
            sb.append("ms");
            LLog.LIZ("SpearCollector", StringBuilderCache.release(sb), new Object[0]);
        }
    }

    public static void LIZIZ(int i, Object obj) {
        if (obj != null && (obj instanceof InterfaceC2337141GTt)) {
            LLog.LJ.getClass();
            if (LLog.LIZIZ) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[installAndAddTask] tryinstall  ");
                sb.append(obj);
                LLog.LIZ("SpearCollector", StringBuilderCache.release(sb), new Object[0]);
            }
            InterfaceC2337141GTt interfaceC2337141GTt = (InterfaceC2337141GTt) obj;
            interfaceC2337141GTt.install(i);
            InterfaceC856650XcK interfaceC856650XcKTaskFactory = interfaceC2337141GTt.taskFactory();
            if (interfaceC856650XcKTaskFactory != null) {
                TaskManager.LJ.getClass();
                TaskManager.LIZ(interfaceC856650XcKTaskFactory);
            }
            List<InterfaceC856650XcK> listTaskFactories = interfaceC2337141GTt.taskFactories();
            if (listTaskFactories != null) {
                for (InterfaceC856650XcK interfaceC856650XcK : listTaskFactories) {
                    TaskManager.LJ.getClass();
                    TaskManager.LIZ(interfaceC856650XcK);
                }
            }
            LLog.LJ.getClass();
            if (LLog.LIZIZ) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[installAndAddTask] ");
                sb2.append(obj.getClass().getSimpleName());
                LLog.LIZ("SpearCollector", StringBuilderCache.release(sb2), new Object[0]);
                return;
            }
            return;
        }
        LLog.LJ.getClass();
        if (LLog.LIZIZ) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[installAndAddTask] not ok  ");
            sb3.append(obj);
            LLog.LIZ("SpearCollector", StringBuilderCache.release(sb3), new Object[0]);
        }
    }
}
