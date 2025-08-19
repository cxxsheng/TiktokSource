package com.ss.android.ugc.aweme.im.business.session.multitab.ui;

import X.InterfaceC1728110uxi;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.indicator.FullPageMultiIndicatorUI;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class MultiTabFullPageIndicatorUI extends FullPageMultiIndicatorUI {
    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.indicator.FullPageMultiIndicatorUI, com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.multtab.MultiTabIndicatorUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiTabFullPageIndicatorUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }
}
