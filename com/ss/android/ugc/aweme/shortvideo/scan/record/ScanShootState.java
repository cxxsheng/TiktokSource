package com.ss.android.ugc.aweme.shortvideo.scan.record;

import X.C693740R2z;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ui_component.UI;
import com.bytedance.ui_component.UiState;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ScanShootState extends UiState {
    public final Boolean showTip;
    public final UI ui;

    public final ScanShootState copy(UI ui, Boolean bool) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        return new ScanShootState(ui, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScanShootState)) {
            return false;
        }
        ScanShootState scanShootState = (ScanShootState) obj;
        return Intrinsics.areEqual(this.ui, scanShootState.ui) && Intrinsics.areEqual(this.showTip, scanShootState.showTip);
    }

    public int hashCode() {
        int iHashCode = this.ui.hashCode() * 31;
        Boolean bool = this.showTip;
        return iHashCode + (bool == null ? 0 : bool.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ScanShootState(ui=");
        sb.append(this.ui);
        sb.append(", showTip=");
        sb.append(this.showTip);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean getShowTip() {
        return this.showTip;
    }

    @Override // com.bytedance.ui_component.UiState
    public UI getUi() {
        return this.ui;
    }

    public ScanShootState() {
        this(new C693740R2z(), null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScanShootState(UI ui, Boolean bool) {
        super(ui);
        Intrinsics.checkNotNullParameter(ui, "ui");
        this.ui = ui;
        this.showTip = bool;
    }
}
