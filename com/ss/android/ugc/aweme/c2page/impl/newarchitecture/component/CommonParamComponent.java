package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component;

import X.C1B8J;
import X.C569080MDn;
import X.InterfaceC1682730tmW;
import android.os.Bundle;
import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2VariableStore;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class CommonParamComponent extends C1B8J {
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 229));

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        InterfaceC1682730tmW interfaceC1682730tmW;
        Aweme currentItem;
        String aid;
        Intrinsics.checkNotNullParameter(view, "view");
        C2VariableStore c2VariableStore = C2VariableStore.INSTANCE;
        String eventType = C569080MDn.LIZ(LJIILIIL());
        c2VariableStore.getClass();
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        String str = C2VariableStore.LJIIIZ(eventType).LJIJJ;
        if ((str == null || str.length() == 0) && (interfaceC1682730tmW = (InterfaceC1682730tmW) this.b.getValue()) != null && (currentItem = interfaceC1682730tmW.getCurrentItem()) != null && (aid = currentItem.getAid()) != null) {
            C2VariableStore.LJIL(C569080MDn.LIZ(LJIILIIL()), aid);
        }
    }
}
