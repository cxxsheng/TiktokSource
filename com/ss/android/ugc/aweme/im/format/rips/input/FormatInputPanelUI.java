package com.ss.android.ugc.aweme.im.format.rips.input;

import X.InterfaceC1709380uTV;
import X.InterfaceC1715960ue7;
import X.InterfaceC1728110uxi;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.InputPanelUI;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class FormatInputPanelUI extends InputPanelUI {
    public final InterfaceC1715960ue7 actionParam;

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.InputPanelUI
    /* renamed from: getActionParam */
    public InterfaceC1715960ue7 mo870getActionParam() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.InputPanelUI
    public void handlEmojiTabLanding() {
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.InputPanelUI
    public void observeEmojiSearch() {
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.InputPanelUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.InputPanelUI
    public void performCreateEmojiPanel() {
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.InputPanelUI
    public /* bridge */ /* synthetic */ InterfaceC1709380uTV getActionParam() {
        mo870getActionParam();
        return null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FormatInputPanelUI(InterfaceC1728110uxi ripsContext) {
        this(ripsContext, null);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatInputPanelUI(InterfaceC1728110uxi ripsContext, InterfaceC1715960ue7 interfaceC1715960ue7) {
        super(ripsContext, interfaceC1715960ue7);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }
}
