package com.ss.android.ugc.aweme.im.business.session.multitab.ui;

import X.InterfaceC1728110uxi;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager.SessionContentUI;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class MultiTabSessionContentUI extends SessionContentUI {
    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager.SessionContentUI, com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager.BasicSessionContentUI
    public void bindRips() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager.SessionContentUI, com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager.BasicSessionContentUI, com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiTabSessionContentUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }
}
