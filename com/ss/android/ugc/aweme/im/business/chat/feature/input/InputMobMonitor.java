package com.ss.android.ugc.aweme.im.business.chat.feature.input;

import X.C1262180iqD;
import X.C1734740v8P;
import X.C1734750v8Q;
import X.C1738380vEH;
import X.C1738420vEL;
import X.C558860LpB;
import X.ChoreographerFrameCallbackC1738390vEI;
import X.InterfaceC1276120jCh;
import X.RunnableC1738400vEJ;
import android.view.Choreographer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputMobMonitor;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputMobStatus;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes29.dex */
public final class InputMobMonitor {
    public static C1738380vEH LIZ;
    public static InputMobStatus LIZIZ = InputMobStatus.IDLE;
    public static final TransmitHandler LIZJ;
    public static final RunnableC1738400vEJ LIZLLL;
    public static final Lazy LJ;
    public static final Lazy LJFF;

    public static void LIZ() {
        if (LIZIZ == InputMobStatus.START) {
            LIZJ.postDelayed(new Runnable() { // from class: X.0vEK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (InputMobMonitor.LIZIZ == InputMobStatus.START) {
                        InputMobMonitor.LIZIZ = InputMobStatus.IDLE;
                    }
                }
            }, C1734750v8Q.LIZIZ);
        }
    }

    public static InterfaceC1276120jCh LIZIZ() {
        return (InterfaceC1276120jCh) LJ.getValue();
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(C558860LpB.LIZ());
        QmiHandler.setName2(transmitHandler, "InputMobMonitor_<clinit>_handler");
        LIZJ = transmitHandler;
        LIZLLL = RunnableC1738400vEJ.a;
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(345));
        LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(346));
    }

    public static void LIZJ(String str) {
        C1738420vEL c1738420vEL;
        C1738380vEH c1738380vEH = LIZ;
        if (c1738380vEH == null || str == null) {
            return;
        }
        Map<String, C1738420vEL> map = c1738380vEH.LIZJ;
        if (map == null || (c1738420vEL = map.get(str)) == null) {
            c1738420vEL = new C1738420vEL(str, System.nanoTime());
        }
        c1738420vEL.LIZIZ = System.nanoTime();
        Map<String, C1738420vEL> map2 = c1738380vEH.LIZJ;
        if (map2 != null) {
            map2.put(str, c1738420vEL);
        }
    }

    public static void LIZLLL(String str) {
        Map<String, C1738420vEL> map;
        C1738420vEL c1738420vEL;
        C1738380vEH c1738380vEH = LIZ;
        if (c1738380vEH != null && str != null && (map = c1738380vEH.LIZJ) != null && (c1738420vEL = map.get(str)) != null) {
            c1738420vEL.LIZJ += System.nanoTime() - c1738420vEL.LIZIZ;
            c1738420vEL.LIZLLL++;
        }
    }

    public static void LJFF(int i, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        C1738380vEH c1738380vEH = LIZ;
        if (c1738380vEH == null) {
            return;
        }
        c1738380vEH.LJFF = i - c1738380vEH.LIZIZ;
        c1738380vEH.LJI = from;
        LIZJ.postDelayed(LIZLLL, C1734750v8Q.LIZIZ);
    }

    public static void LJ(SessionInfo sessionInfo, int i, String str) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        InputMobStatus inputMobStatus = LIZIZ;
        InputMobStatus inputMobStatus2 = InputMobStatus.START;
        if (inputMobStatus == inputMobStatus2) {
            C1738380vEH c1738380vEH = LIZ;
            if (c1738380vEH != null) {
                c1738380vEH.LIZLLL++;
            }
            QmiHandler.removeCallbacks2(LIZJ, LIZLLL);
            return;
        }
        C1734740v8P c1734740v8P = C1734750v8Q.LIZ;
        if (c1734740v8P.LIZ() && !CollectionsKt___CollectionsKt.contains(C1734750v8Q.LIZJ, str) && RangesKt___RangesKt.random(new IntRange(1, c1734740v8P.LIZJ()), Random.Default) == 1) {
            LIZIZ = inputMobStatus2;
            C1738380vEH c1738380vEH2 = new C1738380vEH(System.nanoTime(), i, sessionInfo.getChatType(), 252);
            LIZ = c1738380vEH2;
            ArrayList<Long> arrayList = c1738380vEH2.LJ;
            if (arrayList != null) {
                arrayList.add(Long.valueOf(System.nanoTime()));
            }
            C1738380vEH c1738380vEH3 = LIZ;
            if (c1738380vEH3 != null) {
                c1738380vEH3.LJII = C1262180iqD.LJ();
            }
            Choreographer.getInstance().postFrameCallback((ChoreographerFrameCallbackC1738390vEI) LJFF.getValue());
        }
    }
}
