package com.ss.android.ugc.aweme.im.business.chat.feature.inputtips;

import X.C1713070uZS;
import X.InterfaceC1728110uxi;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.inputtips.idletips.IdleTipsLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.inputtips.idletips.SingleIdleTipsUI;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class SingleInputTipsUI extends InputTipsUI {
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.inputtips.InputTipsUI, com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.inputtips.InputTipsUI
    public void bindIdleTipsUI() {
        SingleIdleTipsUI singleIdleTipsUI = new SingleIdleTipsUI(getRipsContext());
        linkToParent(singleIdleTipsUI);
        getRipsContext().bindInternal(singleIdleTipsUI, R.id.k31, SingleIdleTipsUI.class, IdleTipsLogic.class, C1713070uZS.class);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleInputTipsUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }
}
