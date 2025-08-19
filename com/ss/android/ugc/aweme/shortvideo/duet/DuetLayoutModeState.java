package com.ss.android.ugc.aweme.shortvideo.duet;

import X.C693740R2z;
import X.C700480RSx;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ui_component.UI;
import com.bytedance.ui_component.UiState;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class DuetLayoutModeState extends UiState {
    public final int changeDirectionMode;
    public final int chosenPosition;
    public final Effect effect;
    public final int guideMode;
    public final int touchGesture;
    public final UI ui;

    public DuetLayoutModeState() {
        this(0, 0, 0, 0, null, null, 63, null);
    }

    public final DuetLayoutModeState copy(int i, int i2, int i3, int i4, Effect effect, UI ui) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        return new DuetLayoutModeState(i, i2, i3, i4, effect, ui);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DuetLayoutModeState)) {
            return false;
        }
        DuetLayoutModeState duetLayoutModeState = (DuetLayoutModeState) obj;
        return this.changeDirectionMode == duetLayoutModeState.changeDirectionMode && this.guideMode == duetLayoutModeState.guideMode && this.touchGesture == duetLayoutModeState.touchGesture && this.chosenPosition == duetLayoutModeState.chosenPosition && Intrinsics.areEqual(this.effect, duetLayoutModeState.effect) && Intrinsics.areEqual(this.ui, duetLayoutModeState.ui);
    }

    public int hashCode() {
        int i = ((((((this.changeDirectionMode * 31) + this.guideMode) * 31) + this.touchGesture) * 31) + this.chosenPosition) * 31;
        Effect effect = this.effect;
        return ((i + (effect == null ? 0 : effect.hashCode())) * 31) + this.ui.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DuetLayoutModeState(changeDirectionMode=");
        sb.append(this.changeDirectionMode);
        sb.append(", guideMode=");
        sb.append(this.guideMode);
        sb.append(", touchGesture=");
        sb.append(this.touchGesture);
        sb.append(", chosenPosition=");
        sb.append(this.chosenPosition);
        sb.append(", effect=");
        sb.append(this.effect);
        sb.append(", ui=");
        sb.append(this.ui);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getChangeDirectionMode() {
        return this.changeDirectionMode;
    }

    public final int getChosenPosition() {
        return this.chosenPosition;
    }

    public final Effect getEffect() {
        return this.effect;
    }

    public final int getGuideMode() {
        return this.guideMode;
    }

    public final int getTouchGesture() {
        return this.touchGesture;
    }

    @Override // com.bytedance.ui_component.UiState
    public UI getUi() {
        return this.ui;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DuetLayoutModeState(int i, int i2, int i3, int i4, Effect effect, UI ui) {
        super(ui);
        Intrinsics.checkNotNullParameter(ui, "ui");
        this.changeDirectionMode = i;
        this.guideMode = i2;
        this.touchGesture = i3;
        this.chosenPosition = i4;
        this.effect = effect;
        this.ui = ui;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DuetLayoutModeState(int i, int i2, int i3, int i4, Effect effect, UI ui, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i5 & 1) != 0) {
            if (C700480RSx.LIZIZ) {
                i = 2;
            } else {
                i = 0;
            }
        }
        i2 = (i5 & 2) != 0 ? 0 : i2;
        i3 = (i5 & 4) != 0 ? 0 : i3;
        if ((i5 & 8) != 0) {
            if (C700480RSx.LIZIZ) {
                i4 = C700480RSx.LIZJ;
            } else {
                i4 = 0;
            }
        }
        this(i, i2, i3, i4, (i5 & 16) != 0 ? null : effect, (i5 & 32) != 0 ? new C693740R2z() : ui);
    }
}
