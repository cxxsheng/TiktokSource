package com.ss.android.ugc.gamora.editor.cutvideo;

import X.C693630R2o;
import X.C693740R2z;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ui_component.UI;
import com.bytedance.ui_component.UiState;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class EditCutVideoState extends UiState {
    public final C693630R2o<Boolean> isMusicSyncOn;
    public final C693630R2o<Boolean> restoreMusicSync;
    public final UI ui;

    public final EditCutVideoState copy(UI ui, C693630R2o<Boolean> c693630R2o, C693630R2o<Boolean> c693630R2o2) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        return new EditCutVideoState(ui, c693630R2o, c693630R2o2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EditCutVideoState)) {
            return false;
        }
        EditCutVideoState editCutVideoState = (EditCutVideoState) obj;
        return Intrinsics.areEqual(this.ui, editCutVideoState.ui) && Intrinsics.areEqual(this.restoreMusicSync, editCutVideoState.restoreMusicSync) && Intrinsics.areEqual(this.isMusicSyncOn, editCutVideoState.isMusicSyncOn);
    }

    public int hashCode() {
        int iHashCode = this.ui.hashCode() * 31;
        C693630R2o<Boolean> c693630R2o = this.restoreMusicSync;
        int iHashCode2 = (iHashCode + (c693630R2o == null ? 0 : c693630R2o.hashCode())) * 31;
        C693630R2o<Boolean> c693630R2o2 = this.isMusicSyncOn;
        return iHashCode2 + (c693630R2o2 != null ? c693630R2o2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditCutVideoState(ui=");
        sb.append(this.ui);
        sb.append(", restoreMusicSync=");
        sb.append(this.restoreMusicSync);
        sb.append(", isMusicSyncOn=");
        sb.append(this.isMusicSyncOn);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C693630R2o<Boolean> getRestoreMusicSync() {
        return this.restoreMusicSync;
    }

    @Override // com.bytedance.ui_component.UiState
    public UI getUi() {
        return this.ui;
    }

    public final C693630R2o<Boolean> isMusicSyncOn() {
        return this.isMusicSyncOn;
    }

    public EditCutVideoState() {
        this(new C693740R2z(), null, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditCutVideoState(UI ui, C693630R2o<Boolean> c693630R2o, C693630R2o<Boolean> c693630R2o2) {
        super(ui);
        Intrinsics.checkNotNullParameter(ui, "ui");
        this.ui = ui;
        this.restoreMusicSync = c693630R2o;
        this.isMusicSyncOn = c693630R2o2;
    }
}
