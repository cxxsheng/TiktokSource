package com.bytedance.ies.ugc.aweme.fmp.core;

import X.C502090Jfo;
import X.InterfaceC1907640zdH;
import android.os.SystemClock;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.fmp.core.diff.DiffResult;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class FmpCalculator$onLayoutListener$1 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ FmpCalculator a;

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        ViewTreeObserver viewTreeObserver = this.a.LJJJI.getViewTreeObserver();
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            synchronized (this) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this);
                if (this.a.LJJIIZI.size() > 0) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, this);
                }
            }
        }
        FmpCallback fmpCallback = this.a.LJIIIIZZ;
        if (fmpCallback != null && fmpCallback.canStartCalculate()) {
            Iterator<InterfaceC1907640zdH> it = this.a.LJJIIZI.iterator();
            while (it.hasNext()) {
                it.next().LIZ();
            }
            final long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.a.LIZIZ(jElapsedRealtime, new Function10<Long, Long, Integer, Integer, Integer, Integer, Float, Float, C502090Jfo, DiffResult, Unit>() { // from class: com.bytedance.ies.ugc.aweme.fmp.core.FmpCalculator$onLayoutListener$1$onGlobalLayout$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(10);
                }

                @Override // kotlin.jvm.functions.Function10
                public /* bridge */ /* synthetic */ Unit invoke(Long l, Long l2, Integer num, Integer num2, Integer num3, Integer num4, Float f, Float f2, C502090Jfo c502090Jfo, DiffResult diffResult) {
                    long jLongValue = l.longValue();
                    l2.longValue();
                    int iIntValue = num.intValue();
                    int iIntValue2 = num2.intValue();
                    int iIntValue3 = num3.intValue();
                    int iIntValue4 = num4.intValue();
                    float fFloatValue = f.floatValue();
                    float fFloatValue2 = f2.floatValue();
                    C502090Jfo isChangeState = c502090Jfo;
                    DiffResult diffResult2 = diffResult;
                    Intrinsics.checkNotNullParameter(isChangeState, "isChangeState");
                    Iterator<InterfaceC1907640zdH> it2 = this.this$0.a.LJJIIZI.iterator();
                    while (it2.hasNext()) {
                        InterfaceC1907640zdH next = it2.next();
                        long j = jElapsedRealtime;
                        FmpCalculator fmpCalculator = this.this$0.a;
                        next.LIZIZ(j, jLongValue, fmpCalculator.LJIJJ, fmpCalculator.LJIJJLI, iIntValue, iIntValue2, iIntValue3, iIntValue4, fFloatValue, fFloatValue2, isChangeState, diffResult2);
                    }
                    return Unit.INSTANCE;
                }
            }, new Function0<Unit>() { // from class: com.bytedance.ies.ugc.aweme.fmp.core.FmpCalculator$onLayoutListener$1$onGlobalLayout$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    Iterator<InterfaceC1907640zdH> it2 = this.this$0.a.LJJIIZI.iterator();
                    while (it2.hasNext()) {
                        it2.next().LIZLLL();
                    }
                    return Unit.INSTANCE;
                }
            });
            Iterator<InterfaceC1907640zdH> it2 = this.a.LJJIIZI.iterator();
            while (it2.hasNext()) {
                it2.next().LIZJ();
            }
        }
    }

    public FmpCalculator$onLayoutListener$1(FmpCalculator fmpCalculator) {
        this.a = fmpCalculator;
    }
}
