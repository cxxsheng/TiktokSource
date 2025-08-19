package com.ss.android.ugc.aweme.im.business.duoshan.rips.titlebar.title;

import X.C1865420yXB;
import X.InterfaceC1728110uxi;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.title.SessionTitleUI;
import com.ss.android.ugc.aweme.rips.State;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class DuoShanTitleUI extends SessionTitleUI {
    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.title.SessionTitleUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.title.SessionTitleUI, com.ss.android.ugc.aweme.rips.RipsUI
    public /* bridge */ /* synthetic */ State initialState() {
        return initialState();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.title.SessionTitleUI, com.ss.android.ugc.aweme.rips.RipsUI
    public /* bridge */ /* synthetic */ State provideInitialState() {
        return provideInitialState();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.title.SessionTitleUI, com.ss.android.ugc.aweme.rips.RipsUI
    @Deprecated(message = "rips3可以不用覆写这个函数，只要相应的State有默认参数即可", replaceWith = @ReplaceWith(expression = "provideInitialState", imports = {}))
    public C1865420yXB initialState() {
        return new C1865420yXB("多闪", false, false);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.title.SessionTitleUI, com.ss.android.ugc.aweme.rips.RipsUI
    public C1865420yXB provideInitialState() {
        return new C1865420yXB("多闪", false, false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DuoShanTitleUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }
}
