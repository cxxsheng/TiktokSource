package com.ss.android.ugc.gamora.editor.corner;

import X.C693740R2z;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ui_component.UI;
import com.bytedance.ui_component.UiState;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class EditCornerState extends UiState {
    public final Integer bottomMargin;
    public final Boolean cornerVisible;
    public final Integer topMargin;
    public final UI ui;

    public final EditCornerState copy(Boolean bool, Integer num, Integer num2, UI ui) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        return new EditCornerState(bool, num, num2, ui);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EditCornerState)) {
            return false;
        }
        EditCornerState editCornerState = (EditCornerState) obj;
        return Intrinsics.areEqual(this.cornerVisible, editCornerState.cornerVisible) && Intrinsics.areEqual(this.topMargin, editCornerState.topMargin) && Intrinsics.areEqual(this.bottomMargin, editCornerState.bottomMargin) && Intrinsics.areEqual(this.ui, editCornerState.ui);
    }

    public int hashCode() {
        Boolean bool = this.cornerVisible;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Integer num = this.topMargin;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.bottomMargin;
        return ((iHashCode2 + (num2 != null ? num2.hashCode() : 0)) * 31) + this.ui.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditCornerState(cornerVisible=");
        sb.append(this.cornerVisible);
        sb.append(", topMargin=");
        sb.append(this.topMargin);
        sb.append(", bottomMargin=");
        sb.append(this.bottomMargin);
        sb.append(", ui=");
        sb.append(this.ui);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getBottomMargin() {
        return this.bottomMargin;
    }

    public final Boolean getCornerVisible() {
        return this.cornerVisible;
    }

    public final Integer getTopMargin() {
        return this.topMargin;
    }

    @Override // com.bytedance.ui_component.UiState
    public UI getUi() {
        return this.ui;
    }

    public EditCornerState() {
        this(null, null, null, new C693740R2z());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditCornerState(Boolean bool, Integer num, Integer num2, UI ui) {
        super(ui);
        Intrinsics.checkNotNullParameter(ui, "ui");
        this.cornerVisible = bool;
        this.topMargin = num;
        this.bottomMargin = num2;
        this.ui = ui;
    }
}
