package com.ss.android.ugc.aweme.im.sdk.components.common;

import X.AbstractC1719350uja;
import X.AbstractC2386941IPh;
import X.C2239401Ce7;
import X.C2386991IPm;
import X.InterfaceC2386981IPl;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.im.sdk.components.common.priority.PriorityVisibleWrapper;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS883S0100000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public abstract class VisibleComponent extends AbstractC1719350uja implements InterfaceC2386981IPl {
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS883S0100000_52(this, 148));

    public abstract void LJIJ(int i);

    @Override // X.AbstractC1719350uja, com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.InterfaceC540820L2v
    public final FragmentActivity getActivity() {
        return super.getActivity();
    }

    @Override // X.InterfaceC2386981IPl
    public final void setVisibility(int i, boolean z) {
        HashMap map;
        if (this.g.getValue() != null && z) {
            C2386991IPm c2386991IPm = PriorityVisibleWrapper.LIZJ;
            AbstractC2386941IPh priority = (AbstractC2386941IPh) this.g.getValue();
            Intrinsics.checkNotNull(priority);
            c2386991IPm.getClass();
            Intrinsics.checkNotNullParameter(priority, "priority");
            PriorityVisibleWrapper.WrapperPoolViewModel wrapperPoolViewModelLIZ = C2239401Ce7.LIZ(super.getActivity());
            if (wrapperPoolViewModelLIZ != null) {
                map = (HashMap) wrapperPoolViewModelLIZ.a.getValue();
                if (map == null || (priorityVisibleWrapper = (PriorityVisibleWrapper) map.get(this)) == null) {
                }
                priorityVisibleWrapper.LIZJ(i);
                return;
            }
            map = null;
            PriorityVisibleWrapper priorityVisibleWrapper = new PriorityVisibleWrapper(this, priority);
            if (map != null) {
                map.put(this, priorityVisibleWrapper);
            }
            priorityVisibleWrapper.LIZJ(i);
            return;
        }
        LJIJ(i);
    }
}
