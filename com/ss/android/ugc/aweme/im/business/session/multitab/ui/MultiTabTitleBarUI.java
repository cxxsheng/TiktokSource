package com.ss.android.ugc.aweme.im.business.session.multitab.ui;

import X.InterfaceC1728110uxi;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.TitleBarUI;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class MultiTabTitleBarUI extends TitleBarUI {
    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.TitleBarUI
    public void bindTitle() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.TitleBarUI, com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiTabTitleBarUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }
}
