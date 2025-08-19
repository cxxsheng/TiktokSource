package com.bytedance.locallife.aweme.groupon.container.impl.components;

import X.AbstractC981210bX2;
import X.C1002590c5W;
import X.C868603Kv;
import X.C972830bJW;
import X.C976230bP0;
import X.C976360bPD;
import X.C977960bRn;
import X.C979050bTY;
import X.C979070bTa;
import X.C979260bTt;
import X.C979270bTu;
import X.C979280bTv;
import X.C979750bUg;
import X.C980710bWE;
import X.C987560bhH;
import X.InterfaceC973680bKt;
import X.InterfaceC978700bSz;
import X.InterfaceC980940bWb;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.trigger.TriggerType;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model.ElementGuideBubbleStruct;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.uicomponent.GrouponUIComponentStateManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.CardFrameAttr;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyC2AtomicTaskComponent extends AbstractC981210bX2 {
    public final Lazy i;

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onResume() {
        super.onResume();
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void LIZ(C987560bhH event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C979050bTY c979050bTYLIZ = C976360bPD.LIZ(this.c);
        if (c979050bTYLIZ != null) {
            c979050bTYLIZ.cl1(new InterfaceC978700bSz<C979280bTv>() { // from class: X.0bTo
                @Override // X.InterfaceC978700bSz
                public final TriggerType triggerType() {
                    return TriggerType.OnFirstFrame;
                }
            }, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyC2AtomicTaskComponent(InterfaceC973680bKt nearbyC2Context, InterfaceC980940bWb pageAbility) {
        super(nearbyC2Context, pageAbility);
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        Intrinsics.checkNotNullParameter(pageAbility, "pageAbility");
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(92));
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onViewCreated(View view, Bundle bundle) {
        MutableLiveData<ElementGuideBubbleStruct> mutableLiveData;
        MutableLiveData<Pair<Integer, CardFrameAttr>> mutableLiveData2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C979050bTY c979050bTYLIZ = C976360bPD.LIZ(this.a.getFragment());
        if (c979050bTYLIZ != null) {
            Context contextRequireContext = this.a.getFragment().requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            C979070bTa c979070bTa = new C979070bTa(contextRequireContext, C979750bUg.LJIIJ(this.a.getPageType()));
            c979070bTa.LIZJ = this.a.getFragment();
            c979070bTa.LIZLLL = C980710bWE.LIZ(this.a.getFragment(), this.a.getPageType());
            C972830bJW<GrouponUIComponentStateManager> c972830bJW = GrouponUIComponentStateManager.LJII;
            c979070bTa.LJ = C979270bTu.LIZ(this.a.getPageType());
            c979050bTYLIZ.Zk1(c979070bTa);
        }
        C972830bJW<GrouponUIComponentStateManager> c972830bJW2 = GrouponUIComponentStateManager.LJII;
        GrouponUIComponentStateManager grouponUIComponentStateManagerLIZ = C979270bTu.LIZ(this.a.getPageType());
        if (grouponUIComponentStateManagerLIZ != null) {
            C979260bTt c979260bTt = grouponUIComponentStateManagerLIZ.LJI;
            C1002590c5W.LIZ(c979260bTt.LIZ.LJ).register(c979260bTt);
        }
        C979050bTY c979050bTYLIZ2 = C976360bPD.LIZ(this.a.getFragment());
        if (c979050bTYLIZ2 != null) {
            c979050bTYLIZ2.cl1(new InterfaceC978700bSz<C979280bTv>() { // from class: X.0bTq
                @Override // X.InterfaceC978700bSz
                public final TriggerType triggerType() {
                    return TriggerType.OnInit;
                }
            }, null);
        }
        C977960bRn c977960bRnLIZ = C976230bP0.LIZ(this.c);
        if (c977960bRnLIZ != null && (mutableLiveData2 = c977960bRnLIZ.c) != null) {
            mutableLiveData2.observe(this.d, new C868603Kv(new ALambdaS907S0100000_23(this, 110)));
        }
        C977960bRn c977960bRnLIZ2 = C976230bP0.LIZ(this.c);
        if (c977960bRnLIZ2 != null && (mutableLiveData = c977960bRnLIZ2.i) != null) {
            mutableLiveData.observe(this.d, new C868603Kv(new ALambdaS907S0100000_23(this, 111)));
        }
    }
}
