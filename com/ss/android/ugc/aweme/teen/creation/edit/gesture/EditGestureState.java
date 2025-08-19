package com.ss.android.ugc.aweme.teen.creation.edit.gesture;

import X.C693740R2z;
import com.bytedance.jedi.arch.JediPairEvent;
import com.bytedance.jedi.arch.JediTripeEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ui_component.UI;
import com.bytedance.ui_component.UiState;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class EditGestureState extends UiState {
    public final JediPairEvent<Float, Long> gestureAnimEvent;
    public final Boolean gestureEnable;
    public final JediTripeEvent<Float, Float, Float> gestureLayoutEvent;
    public final UI ui;

    public final EditGestureState copy(Boolean bool, JediPairEvent<Float, Long> jediPairEvent, JediTripeEvent<Float, Float, Float> jediTripeEvent, UI ui) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        return new EditGestureState(bool, jediPairEvent, jediTripeEvent, ui);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EditGestureState)) {
            return false;
        }
        EditGestureState editGestureState = (EditGestureState) obj;
        return Intrinsics.areEqual(this.gestureEnable, editGestureState.gestureEnable) && Intrinsics.areEqual(this.gestureAnimEvent, editGestureState.gestureAnimEvent) && Intrinsics.areEqual(this.gestureLayoutEvent, editGestureState.gestureLayoutEvent) && Intrinsics.areEqual(this.ui, editGestureState.ui);
    }

    public int hashCode() {
        Boolean bool = this.gestureEnable;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        JediPairEvent<Float, Long> jediPairEvent = this.gestureAnimEvent;
        int iHashCode2 = (iHashCode + (jediPairEvent == null ? 0 : jediPairEvent.hashCode())) * 31;
        JediTripeEvent<Float, Float, Float> jediTripeEvent = this.gestureLayoutEvent;
        return ((iHashCode2 + (jediTripeEvent != null ? jediTripeEvent.hashCode() : 0)) * 31) + this.ui.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditGestureState(gestureEnable=");
        sb.append(this.gestureEnable);
        sb.append(", gestureAnimEvent=");
        sb.append(this.gestureAnimEvent);
        sb.append(", gestureLayoutEvent=");
        sb.append(this.gestureLayoutEvent);
        sb.append(", ui=");
        sb.append(this.ui);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final JediPairEvent<Float, Long> getGestureAnimEvent() {
        return this.gestureAnimEvent;
    }

    public final Boolean getGestureEnable() {
        return this.gestureEnable;
    }

    public final JediTripeEvent<Float, Float, Float> getGestureLayoutEvent() {
        return this.gestureLayoutEvent;
    }

    @Override // com.bytedance.ui_component.UiState
    public UI getUi() {
        return this.ui;
    }

    public EditGestureState() {
        this(null, null, null, new C693740R2z());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditGestureState(Boolean bool, JediPairEvent<Float, Long> jediPairEvent, JediTripeEvent<Float, Float, Float> jediTripeEvent, UI ui) {
        super(ui);
        Intrinsics.checkNotNullParameter(ui, "ui");
        this.gestureEnable = bool;
        this.gestureAnimEvent = jediPairEvent;
        this.gestureLayoutEvent = jediTripeEvent;
        this.ui = ui;
    }
}
