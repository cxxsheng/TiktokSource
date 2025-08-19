package com.ss.android.ugc.aweme.im.business.chat.feature.chattoparea;

import X.C1718990uj0;
import X.InterfaceC1723540uqL;
import com.ss.android.ugc.aweme.rips.BasicPriorityContainerLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class SingleChatTopBarLogic extends BasicPriorityContainerLogic<C1718990uj0> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleChatTopBarLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityContainerLogic
    public void onCurShowPriorityChange(InterfaceC1723540uqL interfaceC1723540uqL, InterfaceC1723540uqL interfaceC1723540uqL2) {
        super.onCurShowPriorityChange(interfaceC1723540uqL, interfaceC1723540uqL2);
        postState(AFLambdaS392S0000000_34.get$arr$(48));
    }
}
