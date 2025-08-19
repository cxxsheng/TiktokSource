package com.ss.android.ugc.aweme.live.lynx.syncjsb;

import X.AbstractC1510460pIf;
import X.C2321491FnE;
import X.C513001sT;
import X.RunnableC1510770pJA;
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

/* loaded from: classes26.dex */
public final class TimerMethod extends AbstractC1510460pIf {
    public String LIZLLL;
    public final Lazy LJ;
    public final TransmitHandler LJFF;

    @Override // X.AbstractC1510460pIf
    public final String LIZJ() {
        String str = this.LIZLLL;
        if (str == null) {
            return "";
        }
        return str;
    }

    public final List<RunnableC1510770pJA> LJI() {
        return (List) this.LJ.getValue();
    }

    @Override // X.AbstractC1510460pIf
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
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(332));
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TimerMethod_<init>_handler");
        this.LJFF = transmitHandler;
    }

    @Override // X.AbstractC1510460pIf
    public final HashMap<String, Object> LJFF(HashMap<String, Object> data) {
        Object next;
        long jLongValue;
        Intrinsics.checkNotNullParameter(data, "data");
        String str = this.LIZLLL;
        if (Intrinsics.areEqual(str, "startTimer")) {
            String strLJFF = C513001sT.LJFF(data, "key");
            Long lLIZJ = C513001sT.LIZJ("duration", data);
            if (lLIZJ != null) {
                jLongValue = lLIZJ.longValue();
            } else {
                jLongValue = 0;
            }
            C2321491FnE c2321491FnE = this.LIZIZ;
            if (c2321491FnE != null && strLJFF != null && strLJFF.length() != 0 && jLongValue > 0) {
                for (RunnableC1510770pJA runnableC1510770pJA : LJI()) {
                    if (Intrinsics.areEqual(runnableC1510770pJA.c, c2321491FnE) && Intrinsics.areEqual(runnableC1510770pJA.a, strLJFF)) {
                        return AbstractC1510460pIf.LIZIZ("already has same timer");
                    }
                }
                RunnableC1510770pJA runnableC1510770pJA2 = new RunnableC1510770pJA(strLJFF, jLongValue, c2321491FnE, this.LJFF);
                LJI().add(runnableC1510770pJA2);
                QmiHandler.removeCallbacks2(this.LJFF, runnableC1510770pJA2);
                this.LJFF.postDelayed(runnableC1510770pJA2, jLongValue);
                return AbstractC1510460pIf.LIZLLL(this, null, 3);
            }
            return AbstractC1510460pIf.LIZIZ("param error");
        }
        if (Intrinsics.areEqual(str, "fireTimer")) {
            String strLJFF2 = C513001sT.LJFF(data, "key");
            C2321491FnE c2321491FnE2 = this.LIZIZ;
            if (c2321491FnE2 != null && strLJFF2 != null && strLJFF2.length() != 0) {
                Iterator<T> it = LJI().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        RunnableC1510770pJA runnableC1510770pJA3 = (RunnableC1510770pJA) next;
                        if (Intrinsics.areEqual(runnableC1510770pJA3.c, c2321491FnE2) && Intrinsics.areEqual(runnableC1510770pJA3.a, strLJFF2)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                RunnableC1510770pJA runnableC1510770pJA4 = (RunnableC1510770pJA) next;
                if (runnableC1510770pJA4 != null) {
                    LJI().remove(runnableC1510770pJA4);
                    QmiHandler.removeCallbacks2(this.LJFF, runnableC1510770pJA4);
                    runnableC1510770pJA4.e = true;
                    return AbstractC1510460pIf.LIZLLL(this, null, 3);
                }
                return AbstractC1510460pIf.LIZIZ("no task");
            }
            return AbstractC1510460pIf.LIZIZ("param error");
        }
        return AbstractC1510460pIf.LIZIZ("error method name");
    }
}
