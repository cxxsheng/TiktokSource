package com.ss.android.ugc.aweme.shortvideo.scan.base;

import X.C693740R2z;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ui_component.UI;
import com.bytedance.ui_component.UiState;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ScanBEFViewState extends UiState {
    public final String stickerPath;
    public final UI ui;

    public final ScanBEFViewState copy(UI ui, String str) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        return new ScanBEFViewState(ui, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScanBEFViewState)) {
            return false;
        }
        ScanBEFViewState scanBEFViewState = (ScanBEFViewState) obj;
        return Intrinsics.areEqual(this.ui, scanBEFViewState.ui) && Intrinsics.areEqual(this.stickerPath, scanBEFViewState.stickerPath);
    }

    public int hashCode() {
        int iHashCode = this.ui.hashCode() * 31;
        String str = this.stickerPath;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ScanBEFViewState(ui=");
        sb.append(this.ui);
        sb.append(", stickerPath=");
        sb.append(this.stickerPath);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getStickerPath() {
        return this.stickerPath;
    }

    @Override // com.bytedance.ui_component.UiState
    public UI getUi() {
        return this.ui;
    }

    public ScanBEFViewState() {
        this(new C693740R2z(), null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScanBEFViewState(UI ui, String str) {
        super(ui);
        Intrinsics.checkNotNullParameter(ui, "ui");
        this.ui = ui;
        this.stickerPath = str;
    }
}
