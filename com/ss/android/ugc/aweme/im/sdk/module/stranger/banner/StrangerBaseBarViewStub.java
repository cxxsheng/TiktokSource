package com.ss.android.ugc.aweme.im.sdk.module.stranger.banner;

import X.AbstractC2386941IPh;
import X.C2239401Ce7;
import X.InterfaceC205063155u;
import android.view.ViewStub;
import com.ss.android.ugc.aweme.im.sdk.components.common.priority.PriorityVisibleWrapper;
import com.ss.android.ugc.exview.ExViewStub;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS883S0100000_52;

/* loaded from: classes49.dex */
public abstract class StrangerBaseBarViewStub extends ExViewStub {
    public final InterfaceC205063155u a;
    public final Lazy b;

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final void setVisibility(int i) {
        setVisibility(i, true);
    }

    public StrangerBaseBarViewStub(ViewStub viewStub, InterfaceC205063155u interfaceC205063155u) {
        super(viewStub);
        this.a = interfaceC205063155u;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS883S0100000_52(this, 149));
    }

    @Override // com.ss.android.ugc.exview.ExViewStub, X.InterfaceC2386981IPl
    public final void setVisibility(int i, boolean z) {
        HashMap map;
        if (z && this.b.getValue() != null) {
            AbstractC2386941IPh abstractC2386941IPh = (AbstractC2386941IPh) this.b.getValue();
            if (abstractC2386941IPh != null) {
                PriorityVisibleWrapper.LIZJ.getClass();
                PriorityVisibleWrapper.WrapperPoolViewModel wrapperPoolViewModelLIZ = C2239401Ce7.LIZ(getActivity());
                if (wrapperPoolViewModelLIZ != null) {
                    map = (HashMap) wrapperPoolViewModelLIZ.a.getValue();
                    if (map == null || (priorityVisibleWrapper = (PriorityVisibleWrapper) map.get(this)) == null) {
                    }
                    priorityVisibleWrapper.LIZJ(i);
                    return;
                }
                map = null;
                PriorityVisibleWrapper priorityVisibleWrapper = new PriorityVisibleWrapper(this, abstractC2386941IPh);
                if (map != null) {
                    map.put(this, priorityVisibleWrapper);
                }
                priorityVisibleWrapper.LIZJ(i);
                return;
            }
            return;
        }
        super.setVisibility(i);
    }
}
