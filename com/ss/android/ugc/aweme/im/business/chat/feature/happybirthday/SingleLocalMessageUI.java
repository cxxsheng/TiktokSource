package com.ss.android.ugc.aweme.im.business.chat.feature.happybirthday;

import X.InterfaceC1709380uTV;
import X.InterfaceC1715960ue7;
import X.InterfaceC1728110uxi;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class SingleLocalMessageUI extends LocalMessageUI {
    public final InterfaceC1715960ue7 actionParam;

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.happybirthday.LocalMessageUI
    /* renamed from: getActionParam */
    public InterfaceC1715960ue7 mo866getActionParam() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.happybirthday.LocalMessageUI, com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.happybirthday.LocalMessageUI
    public /* bridge */ /* synthetic */ InterfaceC1709380uTV getActionParam() {
        mo866getActionParam();
        return null;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public LocalMessageLogic provideLogic() {
        return new SingleLocalMessageLogic(getInjectionAware());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleLocalMessageUI(InterfaceC1728110uxi ripsContext, InterfaceC1715960ue7 interfaceC1715960ue7) {
        super(ripsContext, interfaceC1715960ue7);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }
}
