package com.bytedance.locallife.live.lynx.syncjsb;

import X.AbstractC1511000pJX;
import X.C02MG;
import X.C2321541FnJ;
import X.RunnableC1510900pJN;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes26.dex */
public final class TimerMethod extends AbstractC1511000pJX {
    public String LIZLLL;
    public final Lazy LJ;
    public final TransmitHandler LJFF;

    @Override // X.AbstractC1511000pJX
    public final String LIZJ() {
        String str = this.LIZLLL;
        if (str == null) {
            return "";
        }
        return str;
    }

    public final List<RunnableC1510900pJN> LJI() {
        return (List) this.LJ.getValue();
    }

    @Override // X.AbstractC1511000pJX
    public final boolean LIZ(String str) {
        this.LIZLLL = str;
        if (!Intrinsics.areEqual(str, "startTimer") && !Intrinsics.areEqual(str, "fireTimer")) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimerMethod(String uniqueKey) {
        super(uniqueKey);
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(193));
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TimerMethod_<init>_handler");
        this.LJFF = transmitHandler;
    }

    @Override // X.AbstractC1511000pJX
    public final HashMap<String, Object> LJFF(HashMap<String, Object> data) {
        Object next;
        long jLongValue;
        Intrinsics.checkNotNullParameter(data, "data");
        String str = this.LIZLLL;
        if (Intrinsics.areEqual(str, "startTimer")) {
            String strLJFF = C02MG.LJFF(data, "key");
            Long lLIZJ = C02MG.LIZJ("duration", data);
            if (lLIZJ != null) {
                jLongValue = lLIZJ.longValue();
            } else {
                jLongValue = 0;
            }
            C2321541FnJ c2321541FnJ = this.LIZIZ;
            if (c2321541FnJ != null && strLJFF != null && strLJFF.length() != 0 && jLongValue > 0) {
                for (RunnableC1510900pJN runnableC1510900pJN : LJI()) {
                    if (Intrinsics.areEqual(runnableC1510900pJN.c, c2321541FnJ) && Intrinsics.areEqual(runnableC1510900pJN.a, strLJFF)) {
                        return AbstractC1511000pJX.LIZIZ("already has same timer");
                    }
                }
                RunnableC1510900pJN runnableC1510900pJN2 = new RunnableC1510900pJN(strLJFF, jLongValue, c2321541FnJ, this.LJFF);
                LJI().add(runnableC1510900pJN2);
                QmiHandler.removeCallbacks2(this.LJFF, runnableC1510900pJN2);
                this.LJFF.postDelayed(runnableC1510900pJN2, jLongValue);
                return AbstractC1511000pJX.LIZLLL(this, null, 3);
            }
            return AbstractC1511000pJX.LIZIZ("param error");
        }
        if (Intrinsics.areEqual(str, "fireTimer")) {
            String strLJFF2 = C02MG.LJFF(data, "key");
            C2321541FnJ c2321541FnJ2 = this.LIZIZ;
            if (c2321541FnJ2 != null && strLJFF2 != null && strLJFF2.length() != 0) {
                Iterator<T> it = LJI().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        RunnableC1510900pJN runnableC1510900pJN3 = (RunnableC1510900pJN) next;
                        if (Intrinsics.areEqual(runnableC1510900pJN3.c, c2321541FnJ2) && Intrinsics.areEqual(runnableC1510900pJN3.a, strLJFF2)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                RunnableC1510900pJN runnableC1510900pJN4 = (RunnableC1510900pJN) next;
                if (runnableC1510900pJN4 != null) {
                    TypeIntrinsics.asMutableCollection(LJI()).remove(runnableC1510900pJN4);
                    QmiHandler.removeCallbacks2(this.LJFF, runnableC1510900pJN4);
                    runnableC1510900pJN4.e = true;
                    return AbstractC1511000pJX.LIZLLL(this, null, 3);
                }
                return AbstractC1511000pJX.LIZIZ("no task");
            }
            return AbstractC1511000pJX.LIZIZ("param error");
        }
        return AbstractC1511000pJX.LIZIZ("error method name");
    }
}
