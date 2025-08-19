package com.ss.android.ugc.aweme.homepage.edit.pintop.timer;

import X.C1BYM;
import X.C320680Cat;
import X.C320780Cb3;
import X.InterfaceC2211021BYr;
import Y.AConsumerS133S0100000_46;
import com.ss.android.ugc.aweme.homepage.edit.pintop.timer.TabTabStayTimer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class TabTabStayTimer {
    public long LIZJ;
    public InterfaceC2211021BYr LJ;
    public String LIZ = "";
    public long LIZIZ = System.currentTimeMillis();
    public final CompositeDisposable LIZLLL = new CompositeDisposable();

    public final void LIZ() {
        this.LIZLLL.dispose();
    }

    public final void LIZJ() {
        long jCurrentTimeMillis;
        this.LIZIZ = System.currentTimeMillis();
        String str = this.LIZ;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        long jLIZIZ = LIZIZ(str);
        String str3 = this.LIZ;
        if (str3 != null) {
            str2 = str3;
        }
        if (Intrinsics.areEqual(str2, str3)) {
            jCurrentTimeMillis = ((System.currentTimeMillis() - this.LIZIZ) + this.LIZJ) / 1000;
        } else {
            jCurrentTimeMillis = 0;
        }
        long j = jLIZIZ - jCurrentTimeMillis;
        String str4 = this.LIZ;
        if (str4 == null || str4.length() == 0 || j < 0) {
            return;
        }
        LIZLLL(j, new Runnable() { // from class: X.1BYU
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                TabTabStayTimer tabTabStayTimer = this.a;
                InterfaceC2211021BYr interfaceC2211021BYr = tabTabStayTimer.LJ;
                if (interfaceC2211021BYr != null) {
                    String str5 = tabTabStayTimer.LIZ;
                    if (str5 == null) {
                        str5 = "";
                    }
                    interfaceC2211021BYr.LJLJI(str5);
                }
            }
        });
    }

    public static int LIZIZ(String str) {
        C1BYM c1bymLIZ;
        if (str == null) {
            return 0;
        }
        C320780Cb3 c320780Cb3LIZ = C320680Cat.LIZ(str);
        if (c320780Cb3LIZ != null && (c1bymLIZ = c320780Cb3LIZ.LIZ()) != null) {
            Integer numLIZLLL = c1bymLIZ.LIZLLL("trigger_time");
            if (numLIZLLL == null) {
                return 0;
            }
            return numLIZLLL.intValue();
        }
        return -1;
    }

    public final void LIZLLL(long j, Runnable runnable) {
        this.LIZLLL.add(Observable.timer(j + 1, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS888S0100000_4(runnable, 255), 71)));
    }
}
