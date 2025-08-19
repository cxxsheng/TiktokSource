package com.ss.android.ugc.aweme.search.performance;

import X.C1179530ggu;
import X.C2234501CQz;
import X.C331701Ai;
import X.C673850QOm;
import X.InterfaceC1168900gPl;
import X.InterfaceC1168960gPr;
import X.RunnableC1179510ggs;
import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ainflate.StrongGcAsyncInflater;
import com.ss.android.ugc.aweme.experiment.StrongGcInflaterGcTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS300S0300000_26;
import kotlin.jvm.internal.ALambdaS551S0200000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchAsyncInflater extends StrongGcAsyncInflater implements InterfaceC1168900gPl {
    public final ConcurrentHashMap<Integer, Integer> g;

    @Override // com.ss.android.ugc.aweme.ainflate.StrongGcAsyncInflater, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchAsyncInflater(Activity activity) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.g = new ConcurrentHashMap<>();
        if (StrongGcInflaterGcTime.LIZ() < 0) {
            this.c = Long.MAX_VALUE;
        } else {
            this.c = StrongGcInflaterGcTime.LIZ();
        }
    }

    @Override // X.InterfaceC1168900gPl
    public final void LIZIZ(C673850QOm target, InterfaceC1168960gPr executor) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(executor, "executor");
        C1179530ggu.LIZ.post(new RunnableC1179510ggs(new ALambdaS300S0300000_26(this, target, executor, 17)));
    }

    @Override // com.ss.android.ugc.aweme.ainflate.StrongGcAsyncInflater, X.C1180380giH, X.AbstractC673860QOn
    public final void LIZLLL(C673850QOm target, long j) {
        Intrinsics.checkNotNullParameter(target, "target");
        ALambdaS551S0200000_26 aLambdaS551S0200000_26 = new ALambdaS551S0200000_26(this, target, 61);
        if (j > 0) {
            C1179530ggu.LIZ.postDelayed(new RunnableC1179510ggs(aLambdaS551S0200000_26), j);
        } else {
            C1179530ggu.LIZ.post(new RunnableC1179510ggs(aLambdaS551S0200000_26));
        }
        LJIIIZ(target);
    }

    public final void LJIIJ(int i, LinkedList<View> linkedList) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        int iIntValue = 0;
        if (C331701Ai.LIZ) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = C2234501CQz.LIZIZ(this.a, i, new FrameLayout(this.a), false, -1);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), i, new FrameLayout(this.a), false);
        }
        synchronized (linkedList) {
            linkedList.offer(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            if (SearchInflaterMonitorAB.LIZ()) {
                ConcurrentHashMap<Integer, Integer> concurrentHashMap = this.g;
                Integer numValueOf = Integer.valueOf(i);
                Integer num = this.g.get(Integer.valueOf(i));
                if (num != null) {
                    iIntValue = num.intValue();
                }
                concurrentHashMap.put(numValueOf, Integer.valueOf(iIntValue + 1));
            }
        }
    }

    @Override // X.InterfaceC1168900gPl
    public final void LIZJ(C673850QOm target, Function0<Boolean> canContinue) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(canContinue, "canContinue");
        if (!this.a.isFinishing() && canContinue.invoke().booleanValue()) {
            try {
                try {
                    Iterator it = ((ArrayList) target.LIZ).iterator();
                    while (it.hasNext()) {
                        Pair pair = (Pair) it.next();
                        Object first = pair.getFirst();
                        int iIntValue = ((Number) pair.getSecond()).intValue();
                        int iIntValue2 = ((Number) first).intValue();
                        LinkedList<View> linkedList = this.b.get(Integer.valueOf(iIntValue2));
                        if (linkedList == null) {
                            linkedList = new LinkedList<>();
                            this.b.put(Integer.valueOf(iIntValue2), linkedList);
                        }
                        for (int i = 0; i < iIntValue && canContinue.invoke().booleanValue(); i++) {
                            LJIIJ(iIntValue2, linkedList);
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.pe.sea122", "syinf", "java/lang/Exception", ProfileManager.VERSION);
                }
                C1179530ggu.LIZIZ.LIZ(this.a);
                LJIIIZ(target);
            } catch (Throwable th) {
                C1179530ggu.LIZIZ.LIZ(this.a);
                throw th;
            }
        }
    }
}
