package com.bytedance.locallife.aweme.groupon.bizmodule.search;

import X.C972830bJW;
import X.C978570bSm;
import X.C979490bUG;
import X.C984000bbX;
import X.C984040bbb;
import X.InterfaceC973680bKt;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.locallife.aweme.groupon.bizmodule.toptools.mob.TopToolEntranceFmpManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.toptools.view.entrance.AbstractEntranceItem;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class TopToolEntranceManager {
    public final InterfaceC973680bKt LIZ;
    public ViewGroup LIZIZ;
    public final List<AbstractEntranceItem> LIZJ;
    public C984040bbb LIZLLL;
    public final TopToolEntranceFmpManager LJ;
    public boolean LJFF;
    public final Lazy LJI;

    public final C984000bbX LIZJ() {
        return (C984000bbX) this.LJI.getValue();
    }

    public final void LIZLLL() {
        C979490bUG.LIZ(new C978570bSm("bubble", "element_guide_bubble", false), this.LIZ.getPageType());
    }

    public final View LIZIZ(String str) {
        if (str == null) {
            return null;
        }
        Iterator<AbstractEntranceItem> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            View viewLJIIIIZZ = it.next().LJIIIIZZ(str);
            if (viewLJIIIIZZ != null) {
                return viewLJIIIIZZ;
            }
        }
        return null;
    }

    public TopToolEntranceManager(InterfaceC973680bKt pageContext) {
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        this.LIZ = pageContext;
        this.LIZJ = new ArrayList();
        C972830bJW<TopToolEntranceFmpManager> c972830bJW = TopToolEntranceFmpManager.LJIIIZ;
        NearbyPageType pageType = pageContext.getPageType();
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LJ = TopToolEntranceFmpManager.LJIIIZ.LIZ(pageType, true);
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 87));
    }

    public final synchronized void LIZ(boolean z) {
        ViewGroup viewGroup;
        for (AbstractEntranceItem abstractEntranceItem : this.LIZJ) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(abstractEntranceItem.LIZ, abstractEntranceItem.LIZLLL);
        }
        ((ArrayList) this.LIZJ).clear();
        if (z && (viewGroup = this.LIZIZ) != null) {
            viewGroup.setVisibility(8);
        }
    }
}
