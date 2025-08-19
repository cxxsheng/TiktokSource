package com.bytedance.ies.ugc.aweme.photos.detail.flow.page.pinch;

import X.AbstractC1071370dsS;
import X.C1068520dnr;
import X.C1072130dtg;
import X.C1663080tGp;
import X.RunnableC1662960tGd;
import Y.AObjectS170S0100000_33;
import Y.AObjectS67S0200000_6;
import androidx.lifecycle.Lifecycle;
import com.bytedance.ies.qcomponent.lifecycle.ChainLifecycleOwner;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosScaleService;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes28.dex */
public final class PinchGuidePresenter extends AbstractC1071370dsS {
    public final OwnerViewModelLazy h = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1068520dnr.class), new ALambdaS864S0100000_33(this, 102), null);
    public final OwnerViewModelLazy i = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1663080tGp.class), new ALambdaS864S0100000_33(this, 103), null);
    public AObjectS67S0200000_6 j;
    public AObjectS170S0100000_33 k;
    public RunnableC1662960tGd l;

    @Override // X.AbstractC1077990e38
    public final void LJJIIJZLJL() {
        C1072130dtg<Boolean> c1072130dtg = ((C1663080tGp) this.i.getValue()).e;
        ChainLifecycleOwner owner = getOwner();
        AObjectS170S0100000_33 aObjectS170S0100000_33 = new AObjectS170S0100000_33(this, 25);
        this.k = aObjectS170S0100000_33;
        c1072130dtg.LIZLLL(owner, aObjectS170S0100000_33);
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIIZ() {
        C1072130dtg<Lifecycle.Event> c1072130dtg = ((C1068520dnr) this.h.getValue()).a;
        AObjectS67S0200000_6 aObjectS67S0200000_6 = new AObjectS67S0200000_6(this, c1072130dtg, 9);
        this.j = aObjectS67S0200000_6;
        c1072130dtg.LJ(aObjectS67S0200000_6);
    }

    public final void LJJIZ() {
        RunnableC1662960tGd runnableC1662960tGd = this.l;
        if (runnableC1662960tGd == null) {
            return;
        }
        ThreadUtils.LIZ(runnableC1662960tGd);
        this.l = null;
        PhotosScaleService.INSTANCE.LJIILJJIL().LJ();
    }
}
