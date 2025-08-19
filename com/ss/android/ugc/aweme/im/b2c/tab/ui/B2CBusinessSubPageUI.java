package com.ss.android.ugc.aweme.im.b2c.tab.ui;

import X.InterfaceC1728110uxi;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.content.HalfPageSessionContentUI;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class B2CBusinessSubPageUI extends HalfPageSessionContentUI {
    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.content.HalfPageSessionContentUI
    public void onBindChild() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.content.HalfPageSessionContentUI, com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B2CBusinessSubPageUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }
}
