package com.ss.android.ugc.aweme.shortvideo.scan.record;

import X.C693740R2z;
import com.bytedance.ui_component.UI;
import com.bytedance.ui_component.UiState;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ScanDockBarState extends UiState {
    public final UI ui;

    @Override // com.bytedance.ui_component.UiState
    public UI getUi() {
        return this.ui;
    }

    public ScanDockBarState() {
        this(new C693740R2z());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScanDockBarState(UI ui) {
        super(ui);
        Intrinsics.checkNotNullParameter(ui, "ui");
        this.ui = ui;
    }
}
