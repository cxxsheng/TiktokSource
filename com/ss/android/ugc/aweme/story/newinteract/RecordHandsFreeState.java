package com.ss.android.ugc.aweme.story.newinteract;

import X.C693740R2z;
import com.bytedance.ui_component.UI;
import com.bytedance.ui_component.UiState;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class RecordHandsFreeState extends UiState {
    public final boolean isRecording;
    public final boolean isSelected;
    public final boolean touchingArea;
    public final UI ui;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.isRecording), Boolean.valueOf(this.isSelected), Boolean.valueOf(this.touchingArea), this.ui};
    }

    public final RecordHandsFreeState copy(boolean z, boolean z2, boolean z3, UI ui) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        return new RecordHandsFreeState(z, z2, z3, ui);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RecordHandsFreeState) {
            return CheckNpe.checkEqual(((RecordHandsFreeState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("RecordHandsFreeState:%s,%s,%s,%s", getObjects());
    }

    public final boolean getTouchingArea() {
        return this.touchingArea;
    }

    @Override // com.bytedance.ui_component.UiState
    public UI getUi() {
        return this.ui;
    }

    public final boolean isRecording() {
        return this.isRecording;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public RecordHandsFreeState() {
        this(false, false, false, new C693740R2z());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordHandsFreeState(boolean z, boolean z2, boolean z3, UI ui) {
        super(ui);
        Intrinsics.checkNotNullParameter(ui, "ui");
        this.isRecording = z;
        this.isSelected = z2;
        this.touchingArea = z3;
        this.ui = ui;
    }
}
