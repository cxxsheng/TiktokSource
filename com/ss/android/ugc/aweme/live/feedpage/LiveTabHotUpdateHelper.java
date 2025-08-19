package com.ss.android.ugc.aweme.live.feedpage;

import X.InterfaceC1659530tB6;
import X.RunnableC938460aQ5;
import X.RunnableC938470aQ6;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.base.ICheckLiveStateService;
import com.ss.android.ugc.aweme.live.feedpage.LiveTabHotUpdateHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveTabHotUpdateHelper {
    public final InterfaceC1659530tB6 LIZ;
    public volatile boolean LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public final long LJ;
    public long LJFF;
    public long LJI;
    public TransmitHandler LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final RunnableC938470aQ6 LJIIJ;
    public final RunnableC938460aQ5 LJIIJJI;

    public final int LIZIZ() {
        return ((Number) this.LJIIIIZZ.getValue()).intValue();
    }

    public final void LIZ() {
        TransmitHandler transmitHandler = this.LJII;
        if (transmitHandler != null) {
            QmiHandler.removeCallbacks2(transmitHandler, this.LJIIJJI);
        }
        if (LIZIZ() * this.LJ <= this.LJFF) {
            TransmitHandler transmitHandler2 = this.LJII;
            if (transmitHandler2 != null) {
                transmitHandler2.post(this.LJIIJJI);
                return;
            }
            return;
        }
        TransmitHandler transmitHandler3 = this.LJII;
        if (transmitHandler3 == null) {
            return;
        }
        transmitHandler3.postDelayed(this.LJIIJJI, (LIZIZ() * this.LJ) - this.LJFF);
    }

    public final void LIZJ() {
        TransmitHandler transmitHandler = this.LJII;
        if (transmitHandler != null) {
            QmiHandler.removeCallbacks2(transmitHandler, this.LJIIJ);
        }
        if (LIZIZ() * this.LJ <= this.LIZLLL) {
            TransmitHandler transmitHandler2 = this.LJII;
            if (transmitHandler2 != null) {
                transmitHandler2.post(this.LJIIJ);
                return;
            }
            return;
        }
        TransmitHandler transmitHandler3 = this.LJII;
        if (transmitHandler3 == null) {
            return;
        }
        transmitHandler3.postDelayed(this.LJIIJ, (LIZIZ() * this.LJ) - this.LIZLLL);
    }

    public final void LIZLLL() {
        ArrayList arrayList;
        if (this.LIZIZ) {
            return;
        }
        this.LIZIZ = true;
        this.LIZJ = System.currentTimeMillis();
        this.LIZLLL = 0L;
        this.LJFF = 0L;
        this.LJI = System.currentTimeMillis();
        int currentPosition = this.LIZ.feedDataContext().getCurrentPosition();
        int size = this.LIZ.feedDataContext().v3().size();
        int i = currentPosition + 1;
        if (i < size) {
            List<Aweme> listSubList = this.LIZ.feedDataContext().v3().subList(i, size);
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSubList, 10));
            Iterator<T> it = listSubList.iterator();
            while (it.hasNext()) {
                String aid = ((Aweme) it.next()).getAid();
                if (aid == null) {
                    aid = "";
                }
                arrayList.add(aid);
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            ((ICheckLiveStateService) this.LJIIIZ.getValue()).LJLJJL(CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        }
        LIZJ();
        LIZ();
        this.LIZIZ = false;
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0aQ6] */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0aQ5] */
    public LiveTabHotUpdateHelper(InterfaceC1659530tB6 feedContext) {
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.LIZ = feedContext;
        this.LJ = 60000L;
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(927));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(928));
        this.LJIIJ = new Runnable() { // from class: X.0aQ6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (C018J.LIZ) {
                    ExecutorService normalExecutor = TTExecutors.getNormalExecutor();
                    final LiveTabHotUpdateHelper liveTabHotUpdateHelper = this.a;
                    normalExecutor.submit(new Runnable() { // from class: X.0aQ8
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            liveTabHotUpdateHelper.LIZLLL();
                        }
                    });
                    return;
                }
                this.a.LIZLLL();
            }
        };
        this.LJIIJJI = new Runnable() { // from class: X.0aQ5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (C018J.LIZ) {
                    ExecutorService normalExecutor = TTExecutors.getNormalExecutor();
                    final LiveTabHotUpdateHelper liveTabHotUpdateHelper = this.a;
                    normalExecutor.submit(new Runnable() { // from class: X.0aQ7
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            liveTabHotUpdateHelper.LIZLLL();
                        }
                    });
                    return;
                }
                this.a.LIZLLL();
            }
        };
    }
}
