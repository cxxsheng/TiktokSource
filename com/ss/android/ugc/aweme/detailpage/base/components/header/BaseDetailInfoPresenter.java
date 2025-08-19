package com.ss.android.ugc.aweme.detailpage.base.components.header;

import X.AbstractC2239808jJ;
import X.C1325210kTs;
import X.C508710JqU;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import kotlin.jvm.internal.ALambdaS912S0100000_28;

/* loaded from: classes22.dex */
public class BaseDetailInfoPresenter extends AbstractC2239808jJ {
    @Override // X.AbstractC2239808jJ, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public C1325210kTs V() {
        return (C1325210kTs) getQContext().vmOfActivity(C1325210kTs.class);
    }

    @Override // X.AbstractC2239808jJ
    public void T() {
        V().b.observe(getQContext().lifecycleOwner(), new C508710JqU(new ALambdaS912S0100000_28(this, 91)));
        V().d.observe(getQContext().lifecycleOwner(), new C508710JqU(new ALambdaS912S0100000_28(this, 92)));
        V().f.observe(getQContext().lifecycleOwner(), new C508710JqU(new ALambdaS912S0100000_28(this, 93)));
        V().h.observe(getQContext().lifecycleOwner(), new C508710JqU(new ALambdaS912S0100000_28(this, 94)));
    }
}
