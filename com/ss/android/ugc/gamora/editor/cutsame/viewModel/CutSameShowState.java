package com.ss.android.ugc.gamora.editor.cutsame.viewModel;

import X.C693740R2z;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ui_component.UI;
import com.bytedance.ui_component.UiState;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class CutSameShowState extends UiState {
    public final AVMusic hotMusic;
    public final UI ui;

    public final CutSameShowState copy(UI ui, AVMusic aVMusic) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        return new CutSameShowState(ui, aVMusic);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CutSameShowState)) {
            return false;
        }
        CutSameShowState cutSameShowState = (CutSameShowState) obj;
        return Intrinsics.areEqual(this.ui, cutSameShowState.ui) && Intrinsics.areEqual(this.hotMusic, cutSameShowState.hotMusic);
    }

    public int hashCode() {
        int iHashCode = this.ui.hashCode() * 31;
        AVMusic aVMusic = this.hotMusic;
        return iHashCode + (aVMusic == null ? 0 : aVMusic.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CutSameShowState(ui=");
        sb.append(this.ui);
        sb.append(", hotMusic=");
        sb.append(this.hotMusic);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final AVMusic getHotMusic() {
        return this.hotMusic;
    }

    @Override // com.bytedance.ui_component.UiState
    public UI getUi() {
        return this.ui;
    }

    public CutSameShowState() {
        this(new C693740R2z(), null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CutSameShowState(UI ui, AVMusic aVMusic) {
        super(ui);
        Intrinsics.checkNotNullParameter(ui, "ui");
        this.ui = ui;
        this.hotMusic = aVMusic;
    }
}
