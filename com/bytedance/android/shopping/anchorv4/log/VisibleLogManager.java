package com.bytedance.android.shopping.anchorv4.log;

import X.C0D3Q;
import X.C318140CSj;
import X.C337140D3l;
import Y.AConsumerS95S0100000_7;
import android.graphics.Rect;
import android.os.Handler;
import android.view.View;
import com.bytedance.android.ec.core.rxjava.ECObservable;
import com.bytedance.android.shopping.anchorv4.log.VisibleLogManager;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class VisibleLogManager {
    public final AnchorV4VM LIZ;
    public final Lazy LIZIZ;
    public final List<C318140CSj> LIZJ;
    public final Lazy LIZLLL;
    public int LJ;
    public CompositeDisposable LJFF;
    public boolean LJI;

    public final void LIZIZ() {
        this.LJI = false;
        CompositeDisposable compositeDisposable = this.LJFF;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
    }

    public final void LIZJ() {
        this.LJI = true;
        if (C337140D3l.LIZJ() && !this.LIZ.P2.LIZ) {
            this.LIZ.P2.LJII(new C0D3Q() { // from class: X.0ClI
                @Override // X.C0D3Q
                public final void LIZLLL() {
                    VisibleLogManager visibleLogManager = this.LJ;
                    if (visibleLogManager.LJI) {
                        visibleLogManager.LIZLLL();
                    }
                }

                {
                    super(3);
                }
            }, false);
        } else {
            LIZLLL();
        }
    }

    public final void LIZLLL() {
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.LJFF = compositeDisposable;
        compositeDisposable.add(ECObservable.interval(0L, 500L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS891S0100000_7(this, 166), 30)));
    }

    public final void LJ() {
        int i;
        ArrayList arrayList = (ArrayList) this.LIZJ;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((C318140CSj) it.next()).LIZ.onScan();
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (!((C318140CSj) next).LIZJ) {
                arrayList2.add(next);
            }
        }
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            C318140CSj c318140CSj = (C318140CSj) it3.next();
            View viewLJJIIZ = c318140CSj.LIZ.LJJIIZ();
            if (viewLJJIIZ != null) {
                int i2 = c318140CSj.LIZLLL;
                int iC0 = c318140CSj.LIZ.c0();
                viewLJJIIZ.getGlobalVisibleRect((Rect) this.LIZLLL.getValue());
                if (i2 != 0 && i2 == 1) {
                    i = ((Rect) this.LIZLLL.getValue()).bottom;
                } else {
                    i = ((Rect) this.LIZLLL.getValue()).top;
                }
                if (1 <= i && i < this.LJ - iC0) {
                    c318140CSj.LIZJ = true;
                    c318140CSj.LIZ.onVisible();
                }
            }
        }
    }

    public VisibleLogManager(AnchorV4VM anchorV4VM) {
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        this.LIZ = anchorV4VM;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy((VisibleLogManager$theHandler$2) new Function0<Handler>() { // from class: com.bytedance.android.shopping.anchorv4.log.VisibleLogManager$theHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler();
                QmiHandler.setName2(transmitHandler, "VisibleLogManager$theHandler$2_invoke");
                return transmitHandler;
            }
        });
        this.LIZJ = new ArrayList();
        this.LIZLLL = LazyKt__LazyJVMKt.lazy((VisibleLogManager$rect$2) new Function0<Rect>() { // from class: com.bytedance.android.shopping.anchorv4.log.VisibleLogManager$rect$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Rect invoke() {
                return new Rect();
            }
        });
        this.LJ = -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0037, code lost:
    
        ((android.os.Handler) r4.LIZIZ.getValue()).post(new X.RunnableC327040Cl9(r4));
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x002c, code lost:
    
        r2 = new X.C318140CSj(r5, r6, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0035, code lost:
    
        if (r4.LJ == (-1)) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(com.bytedance.android.shopping.anchorv4.log.VisibleLogManager r4, X.InterfaceC327120ClH r5, java.lang.Object r6) {
        /*
            r4.getClass()
            java.lang.String r0 = "watcher"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "identifier"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.util.List<X.0CSj> r3 = r4.LIZJ
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            java.util.Iterator r1 = r3.iterator()
        L15:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L2c
            java.lang.Object r2 = r1.next()
            r0 = r2
            X.0CSj r0 = (X.C318140CSj) r0
            java.lang.Object r0 = r0.LIZIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r0 == 0) goto L15
            if (r2 != 0) goto L47
        L2c:
            X.0CSj r2 = new X.0CSj
            r0 = 0
            r2.<init>(r5, r6, r0)
            int r1 = r4.LJ
            r0 = -1
            if (r1 == r0) goto L47
            kotlin.Lazy r0 = r4.LIZIZ
            java.lang.Object r1 = r0.getValue()
            android.os.Handler r1 = (android.os.Handler) r1
            X.0Cl9 r0 = new X.0Cl9
            r0.<init>(r4)
            r1.post(r0)
        L47:
            r3.add(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.log.VisibleLogManager.LIZ(com.bytedance.android.shopping.anchorv4.log.VisibleLogManager, X.0ClH, java.lang.Object):void");
    }
}
