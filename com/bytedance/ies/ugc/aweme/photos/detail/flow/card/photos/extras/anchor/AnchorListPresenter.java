package com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.extras.anchor;

import X.AbstractC1071590dso;
import X.C03IT;
import X.C1075030dyM;
import X.InterfaceC1068150dnG;
import android.view.View;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes18.dex */
public final class AnchorListPresenter extends AbstractC1071590dso {
    public AnchorListLayout i;
    public final OwnerViewModelLazy j = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1075030dyM.class), new ALambdaS855S0100000_24((InterfaceC1068150dnG) this, 45), null);

    @Override // X.AbstractC1077990e38
    public final void LJJIIZ() {
        this.i = (AnchorListLayout) LJJII(R.id.ta__res_0x7f0a7f4c);
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIIJZLJL() {
        ViewExtensionsKt.makeGone(LJJIFFI());
        C1075030dyM c1075030dyM = (C1075030dyM) this.j.getValue();
        AnchorListLayout container = this.i;
        if (container == null) {
            Intrinsics.throwUninitializedPropertyAccessException("anchorsLayout");
            container = null;
        }
        c1075030dyM.getClass();
        Intrinsics.checkNotNullParameter(container, "container");
        ((LinkedHashMap) c1075030dyM.l).clear();
        int childCount = container.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = container.getChildAt(i);
            Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
            c1075030dyM.l.put(Integer.valueOf(childAt.hashCode()), Boolean.FALSE);
        }
        ((C1075030dyM) this.j.getValue()).f2912m.LJFF(getOwner(), new C03IT(new ALambdaS908S0100000_24(this, 28)));
    }
}
