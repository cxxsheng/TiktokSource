package com.ss.android.ugc.aweme.ml.video.channel.ui.gesture.strategy;

import X.C0YXE;
import X.C1685180tqT;
import X.C2337208z1;
import X.C2337708z6;
import X.InterfaceC1685270tqc;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.bytedance.ies.ugc.aweme.dito.utils.ApplicationUtil;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.ml.video.channel.card.playable.seekbar.ScrollState;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public class PlayableCardDisallowStrategy implements InterfaceC1685270tqc {
    public final QUIManager LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final int LIZLLL;
    public final Lazy LJ;
    public float LJFF;
    public float LJI;

    public final ScrollState LIZIZ() {
        return (ScrollState) this.LJ.getValue();
    }

    public PlayableCardDisallowStrategy(QUIManager uiManager) {
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
        this.LIZ = uiManager;
        this.LIZIZ = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 696));
        this.LIZJ = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 695));
        this.LIZLLL = ViewConfiguration.get(ApplicationUtil.LIZ().getApplicationContext()).getScaledTouchSlop();
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(756));
    }

    @Override // X.InterfaceC1685270tqc
    public final boolean LIZ(MotionEvent ev) {
        NextLiveData<C2337708z6> nextLiveData;
        C2337208z1 c2337208z1;
        NextLiveData<C2337708z6> nextLiveData2;
        C0YXE c0yxe;
        NextLiveData<C2337708z6> nextLiveData3;
        QArchLiveData<Boolean> qArchLiveData;
        Intrinsics.checkNotNullParameter(ev, "ev");
        int actionMasked = ev.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2 || ((c0yxe = (C0YXE) this.LIZJ.getValue()) != null && (qArchLiveData = c0yxe.f) != null && Intrinsics.areEqual(qArchLiveData.getValue(), Boolean.TRUE))) {
                    return true;
                }
                if ((Math.abs(ev.getX() - this.LJFF) > this.LIZLLL || LIZIZ().LIZ == 1) && LIZIZ().LIZ != 2) {
                    LIZIZ().LIZ = 1;
                    C2337208z1 c2337208z12 = (C2337208z1) this.LIZIZ.getValue();
                    if (c2337208z12 != null && (nextLiveData3 = c2337208z12.e) != null) {
                        nextLiveData3.setValue(new C2337708z6(ev));
                    }
                    return true;
                }
                if ((Math.abs(ev.getY() - this.LJI) > this.LIZLLL || LIZIZ().LIZ == 2) && LIZIZ().LIZ != 1) {
                    LIZIZ().LIZ = 2;
                    return false;
                }
            } else if (LIZIZ().LIZ == 1 && (c2337208z1 = (C2337208z1) this.LIZIZ.getValue()) != null && (nextLiveData2 = c2337208z1.e) != null) {
                nextLiveData2.setValue(new C2337708z6(ev));
            }
            return true;
        }
        this.LJFF = ev.getX();
        this.LJI = ev.getY();
        LIZIZ().LIZ = 0;
        C2337208z1 c2337208z13 = (C2337208z1) this.LIZIZ.getValue();
        if (c2337208z13 != null && (nextLiveData = c2337208z13.e) != null) {
            nextLiveData.setValue(new C2337708z6(ev));
        }
        return this instanceof C1685180tqT;
    }
}
