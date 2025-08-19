package com.ss.android.ugc.aweme.shortvideo.scan.record;

import X.C693740R2z;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ui_component.UI;
import com.bytedance.ui_component.UiState;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ScanTitleState extends UiState {
    public final Boolean historyVisibility;
    public final String subtitle;
    public final String title;
    public final Boolean titleVisibility;
    public final UI ui;

    public final ScanTitleState copy(UI ui, String str, String str2, Boolean bool, Boolean bool2) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        return new ScanTitleState(ui, str, str2, bool, bool2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScanTitleState)) {
            return false;
        }
        ScanTitleState scanTitleState = (ScanTitleState) obj;
        return Intrinsics.areEqual(this.ui, scanTitleState.ui) && Intrinsics.areEqual(this.title, scanTitleState.title) && Intrinsics.areEqual(this.subtitle, scanTitleState.subtitle) && Intrinsics.areEqual(this.titleVisibility, scanTitleState.titleVisibility) && Intrinsics.areEqual(this.historyVisibility, scanTitleState.historyVisibility);
    }

    public int hashCode() {
        int iHashCode = this.ui.hashCode() * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.subtitle;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.titleVisibility;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.historyVisibility;
        return iHashCode4 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ScanTitleState(ui=");
        sb.append(this.ui);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", subtitle=");
        sb.append(this.subtitle);
        sb.append(", titleVisibility=");
        sb.append(this.titleVisibility);
        sb.append(", historyVisibility=");
        sb.append(this.historyVisibility);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean getHistoryVisibility() {
        return this.historyVisibility;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Boolean getTitleVisibility() {
        return this.titleVisibility;
    }

    @Override // com.bytedance.ui_component.UiState
    public UI getUi() {
        return this.ui;
    }

    public ScanTitleState() {
        this(new C693740R2z(), null, null, null, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScanTitleState(UI ui, String str, String str2, Boolean bool, Boolean bool2) {
        super(ui);
        Intrinsics.checkNotNullParameter(ui, "ui");
        this.ui = ui;
        this.title = str;
        this.subtitle = str2;
        this.titleVisibility = bool;
        this.historyVisibility = bool2;
    }
}
