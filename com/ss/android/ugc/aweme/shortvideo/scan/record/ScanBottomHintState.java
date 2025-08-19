package com.ss.android.ugc.aweme.shortvideo.scan.record;

import X.C0R36;
import X.C693740R2z;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ui_component.UI;
import com.bytedance.ui_component.UiState;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ScanBottomHintState extends UiState {
    public final String hint;
    public final C0R36 hintToast;
    public final Boolean hintVisibility;
    public final UI ui;

    public final ScanBottomHintState copy(UI ui, String str, Boolean bool, C0R36 c0r36) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        return new ScanBottomHintState(ui, str, bool, c0r36);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScanBottomHintState)) {
            return false;
        }
        ScanBottomHintState scanBottomHintState = (ScanBottomHintState) obj;
        return Intrinsics.areEqual(this.ui, scanBottomHintState.ui) && Intrinsics.areEqual(this.hint, scanBottomHintState.hint) && Intrinsics.areEqual(this.hintVisibility, scanBottomHintState.hintVisibility) && Intrinsics.areEqual(this.hintToast, scanBottomHintState.hintToast);
    }

    public int hashCode() {
        int iHashCode = this.ui.hashCode() * 31;
        String str = this.hint;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.hintVisibility;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        C0R36 c0r36 = this.hintToast;
        return iHashCode3 + (c0r36 != null ? c0r36.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ScanBottomHintState(ui=");
        sb.append(this.ui);
        sb.append(", hint=");
        sb.append(this.hint);
        sb.append(", hintVisibility=");
        sb.append(this.hintVisibility);
        sb.append(", hintToast=");
        sb.append(this.hintToast);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getHint() {
        return this.hint;
    }

    public final C0R36 getHintToast() {
        return this.hintToast;
    }

    public final Boolean getHintVisibility() {
        return this.hintVisibility;
    }

    @Override // com.bytedance.ui_component.UiState
    public UI getUi() {
        return this.ui;
    }

    public ScanBottomHintState() {
        this(new C693740R2z(), null, null, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScanBottomHintState(UI ui, String str, Boolean bool, C0R36 c0r36) {
        super(ui);
        Intrinsics.checkNotNullParameter(ui, "ui");
        this.ui = ui;
        this.hint = str;
        this.hintVisibility = bool;
        this.hintToast = c0r36;
    }
}
