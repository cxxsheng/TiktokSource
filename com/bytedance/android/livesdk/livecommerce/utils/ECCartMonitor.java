package com.bytedance.android.livesdk.livecommerce.utils;

import X.C187Y;
import X.C187Z;
import X.C212740187b;
import X.C212743187e;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.utils.ECCartMonitor;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS576S0200000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class ECCartMonitor {
    public static volatile boolean LIZ;
    public static boolean LIZIZ;
    public static C212743187e LIZLLL;
    public static final TransmitHandler LJFF;
    public static boolean LJI;
    public static final Map<String, List<LogRule>> LIZJ = new LinkedHashMap();
    public static final Map<String, String> LJ = new LinkedHashMap();

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ECCartMonitor_<clinit>_handler");
        LJFF = transmitHandler;
    }

    public static void LJ() {
        if (LIZ && LIZLLL == null) {
            C212743187e c212743187e = new C212743187e();
            UtilityKotlinExtentionsKt.LJFF(new ALambdaS576S0200000_51(c212743187e, ControllerCenter.LIZLLL(null, null), 33));
            LIZLLL = c212743187e;
            ((LinkedHashMap) LJ).clear();
        }
    }

    @JvmStatic
    public static final void LJFF() {
        final LogRuleInsertDelay logRuleInsertDelay;
        if (LIZLLL == null) {
            return;
        }
        TransmitHandler transmitHandler = LJFF;
        LogRule logRule = null;
        QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
        List list = (List) ((LinkedHashMap) LIZJ).get("cart_insert_delay");
        if (list != null) {
            logRule = (LogRule) CollectionsKt___CollectionsKt.firstOrNull(list);
        }
        if ((logRule instanceof LogRuleInsertDelay) && (logRuleInsertDelay = (LogRuleInsertDelay) logRule) != null) {
            transmitHandler.postDelayed(new Runnable() { // from class: X.187a
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    boolean z = ECCartMonitor.LIZ;
                    ECCartMonitor.LIZIZ(logRuleInsertDelay);
                }
            }, logRuleInsertDelay.getDelaySeconds() * 1000);
        }
    }

    public static boolean LIZJ(C187Z c187z) {
        if (!(c187z instanceof C187Y) || ((C187Y) c187z).LIZIZ != 10) {
            return false;
        }
        return true;
    }

    public static boolean LIZLLL(C187Z c187z) {
        if ((c187z instanceof C212740187b) && ((C212740187b) c187z).LIZIZ) {
            return true;
        }
        return false;
    }

    public static void LIZIZ(LogRule logRule) {
        String str;
        String require = logRule.getRequire();
        if (require == null) {
            return;
        }
        switch (require.hashCode()) {
            case -1317299234:
                str = "has_authority";
                break;
            case -592211387:
                str = "no_authority";
                break;
            case 140325285:
                if (require.equals("has_cart")) {
                    return;
                } else {
                    return;
                }
            case 2109773534:
                if (require.equals("no_cart")) {
                    return;
                } else {
                    return;
                }
            default:
                return;
        }
        require.equals(str);
    }

    public static void LIZ(C187Z c187z) {
        C212743187e c212743187e = LIZLLL;
        if (c212743187e != null) {
            if (c212743187e.LIZ == null) {
                c212743187e.LIZ = new LinkedList<>();
            }
            LinkedList<C187Z> linkedList = c212743187e.LIZ;
            if (linkedList != null) {
                synchronized (linkedList) {
                    if (LIZJ(c187z) || LIZLLL(c187z)) {
                        for (int size = linkedList.size() - 1; -1 < size; size--) {
                            C187Z c187z2 = linkedList.get(size);
                            C187Z c187z3 = c187z2;
                            Intrinsics.checkNotNull(c187z3);
                            if (!LIZJ(c187z3) && !LIZLLL(c187z3)) {
                                c187z2 = null;
                            }
                            C187Z c187z4 = c187z2;
                            if (c187z4 == null) {
                                break;
                            }
                            if ((LIZJ(c187z) && LIZJ(c187z4)) || (LIZLLL(c187z) && LIZLLL(c187z4))) {
                                linkedList.remove(size);
                            }
                        }
                    }
                    linkedList.add(c187z);
                }
            }
        }
    }

    public static void LJI(int i, long j) {
        List<LogRule> list;
        LogRuleRevMsg logRuleRevMsg;
        switch (i) {
            case 10:
            case 11:
            case 13:
            case 14:
                LIZ(new C187Y(i, j));
                break;
        }
        if (LIZLLL != null && LJI && (list = (List) ((LinkedHashMap) LIZJ).get("recv_msg")) != null) {
            for (LogRule logRule : list) {
                if ((logRule instanceof LogRuleRevMsg) && (logRuleRevMsg = (LogRuleRevMsg) logRule) != null && logRuleRevMsg.isHandleMsgType(i)) {
                    LIZIZ(logRule);
                }
            }
        }
    }
}
