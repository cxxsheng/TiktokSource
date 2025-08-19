package com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.load;

import X.C1715980ue9;
import X.C1716010ueC;
import X.C558860LpB;
import X.InterfaceC1716030ueE;
import X.InterfaceC1716040ueF;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadPoolExecutor;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS178S0101000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS971S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class SimplePaging<V> {
    public int LIZ;
    public final int LIZIZ;
    public final Executor LIZJ;
    public final InterfaceC1716030ueE<V> LIZLLL;
    public final InterfaceC1716040ueF<V> LJ;
    public final String LJFF;
    public final String LJI;
    public int LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public boolean LJIIJJI;
    public final List<V> LJIIL;
    public final Function2<List<V>, Boolean, Unit> LJIILIIL;
    public final Function2<List<V>, Boolean, Unit> LJIILJJIL;
    public final Function2<List<V>, Boolean, Unit> LJIILL;
    public boolean LJIILLIIL;
    public int LJIIZILJ;
    public boolean LJIJ;

    public final void LIZIZ() {
        if (this.LJIIIZ != 0) {
            return;
        }
        IMLog.i(this.LJFF, "schedulePrepend real request to sdk");
        this.LJIIIZ = 1;
        new ALambdaS865S0100000_34(this, (SimplePaging<Object>) 197).invoke();
    }

    public final void LIZ() {
        if (this.LJIIJ != 0) {
            return;
        }
        IMLog.i(this.LJI, "scheduleAppend real request to sdk");
        this.LJIIJ = 1;
        new ALambdaS178S0101000_34(((ArrayList) this.LJIIL).size() - 1, (int) this, 0).invoke();
    }

    public SimplePaging(ImThreadPoolExecutor executor, C1716010ueC c1716010ueC, C1715980ue9 mDataSource) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(mDataSource, "mDataSource");
        this.LIZ = 5;
        this.LIZIZ = -1;
        this.LIZJ = executor;
        this.LIZLLL = c1716010ueC;
        this.LJ = mDataSource;
        this.LJFF = "SimplePagingLog/Prepend";
        this.LJI = "SimplePagingLog/Append";
        this.LJIIJJI = true;
        QmiHandler.setName2(new TransmitHandler(C558860LpB.LIZ()), "SimplePaging_<init>_handler");
        this.LJIIL = new ArrayList();
        this.LJIILIIL = new ALambdaS971S0100000_34(this, (SimplePaging<Object>) 14);
        this.LJIILJJIL = new ALambdaS971S0100000_34(this, (SimplePaging<Object>) 15);
        this.LJIILL = new ALambdaS971S0100000_34(this, (SimplePaging<Object>) 13);
        this.LJIILLIIL = true;
    }
}
