package com.ss.android.ugc.aweme.im.business.chat.feature.input;

import X.InterfaceC1728110uxi;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputUI;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ConsultInputUI extends InputUI<ConsultInputLogic> {
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputUI, com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1ad7;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputUI, com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputUI
    public void bindSubUI() {
        attach(new ALambdaS865S0100000_34(this, 262));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConsultInputUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }
}
