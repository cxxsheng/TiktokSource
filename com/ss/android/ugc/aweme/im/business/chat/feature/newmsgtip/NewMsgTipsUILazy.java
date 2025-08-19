package com.ss.android.ugc.aweme.im.business.chat.feature.newmsgtip;

import X.C0K0R;
import X.C1716330uei;
import X.InterfaceC1709380uTV;
import X.InterfaceC1728110uxi;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class NewMsgTipsUILazy extends NewMsgTipsUI {
    public final C1716330uei actionParam;

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.newmsgtip.NewMsgTipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.newmsgtip.NewMsgTipsUI
    public C1716330uei getActionParam() {
        return this.actionParam;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.newmsgtip.NewMsgTipsUI
    public /* bridge */ /* synthetic */ InterfaceC1709380uTV getActionParam() {
        return getActionParam();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onAttach() {
        super.onAttach();
        getUiState().observe(getLifecycleOwner(), new C0K0R(new ALambdaS918S0100000_34(this, 377)));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NewMsgTipsUILazy(InterfaceC1728110uxi ripsContext) {
        this(ripsContext, null);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewMsgTipsUILazy(InterfaceC1728110uxi ripsContext, C1716330uei c1716330uei) {
        super(ripsContext, c1716330uei);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.actionParam = c1716330uei;
        setDisplayTiming(DisplayTiming.Lazy);
    }
}
