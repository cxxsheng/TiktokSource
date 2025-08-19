package com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.refresh;

import X.C1854520yFb;
import X.InterfaceC503730JiS;
import X.InterfaceC504900JkL;
import X.RunnableC504920JkN;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.refresh.TimeUpdateTask;
import com.ss.android.ugc.aweme.im.service.rips.SessionInteract;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS125S0110000_12;
import kotlin.jvm.internal.ALambdaS537S0200000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes5.dex */
public final class TimeUpdateTask implements InterfaceC504900JkL {
    public final InterfaceC503730JiS a;
    public final long b;
    public final TransmitHandler c;
    public final List<SessionInteract> d;
    public long e;
    public final RunnableC504920JkN f;

    @Override // X.InterfaceC504900JkL
    public final void onCreate() {
        LIZ();
    }

    @Override // X.InterfaceC504900JkL
    public final void onResume() {
        LIZ();
    }

    @Override // X.InterfaceC504900JkL
    public final void onPause() {
        QmiHandler.removeCallbacks2(this.c, this.f);
    }

    @Override // X.InterfaceC504900JkL
    public final void onDestroy() {
        ((ArrayList) this.d).clear();
        QmiHandler.removeCallbacks2(this.c, this.f);
    }

    public final void LIZ() {
        QmiHandler.removeCallbacks2(this.c, this.f);
        Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = this.b;
        C1854520yFb.LIZ(new ALambdaS537S0200000_12(longRef, this, 47), false);
        this.c.postDelayed(this.f, longRef.element);
    }

    @Override // X.InterfaceC504900JkL
    public final void i1(boolean z) {
        C1854520yFb.LIZIZ(new ALambdaS125S0110000_12(z, this, 3), true);
    }

    @Override // X.InterfaceC504900JkL
    public final void update(List<? extends SessionInteract> readOnlySortedSessionList) {
        Intrinsics.checkNotNullParameter(readOnlySortedSessionList, "readOnlySortedSessionList");
        ((ArrayList) this.d).clear();
        ((ArrayList) this.d).addAll(readOnlySortedSessionList);
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0JkN] */
    public TimeUpdateTask(SessionListLogic refreshHelper) {
        Intrinsics.checkNotNullParameter(refreshHelper, "refreshHelper");
        this.a = refreshHelper;
        this.b = 60000L;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TimeUpdateTask_<init>_handler");
        this.c = transmitHandler;
        this.d = new ArrayList();
        this.e = System.currentTimeMillis();
        this.f = new Runnable() { // from class: X.0JkN
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.e = System.currentTimeMillis();
                TimeUpdateTask timeUpdateTask = this.a;
                InterfaceC503730JiS interfaceC503730JiS = timeUpdateTask.a;
                List<SessionInteract> list = timeUpdateTask.d;
                ArrayList arrayList = new ArrayList();
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (!TextUtils.isEmpty(((SessionInteract) next).LJIIJ().LJFF())) {
                        arrayList.add(next);
                    }
                }
                interfaceC503730JiS.batchRefresh(arrayList, "TimeUpdateTask");
                TimeUpdateTask timeUpdateTask2 = this.a;
                timeUpdateTask2.c.postDelayed(this, timeUpdateTask2.b);
            }
        };
    }

    @Override // X.InterfaceC504900JkL
    public final void j1(List<? extends SessionInteract> allSessionList, List<? extends SessionInteract> list) {
        Intrinsics.checkNotNullParameter(allSessionList, "allSessionList");
    }
}
