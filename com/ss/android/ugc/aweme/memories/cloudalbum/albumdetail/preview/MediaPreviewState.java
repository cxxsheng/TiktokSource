package com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.preview;

import X.C693740R2z;
import com.bytedance.jedi.arch.JediPairEvent;
import com.bytedance.jedi.arch.JediUnitEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ui_component.UI;
import com.bytedance.ui_component.UiState;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MediaPreviewState extends UiState {
    public final JediPairEvent<Integer, Boolean> previewStartEvent;
    public final JediUnitEvent previewStopEvent;
    public final UI ui;

    public final MediaPreviewState copy(UI ui, JediPairEvent<Integer, Boolean> jediPairEvent, JediUnitEvent jediUnitEvent) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        return new MediaPreviewState(ui, jediPairEvent, jediUnitEvent);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaPreviewState)) {
            return false;
        }
        MediaPreviewState mediaPreviewState = (MediaPreviewState) obj;
        return Intrinsics.areEqual(this.ui, mediaPreviewState.ui) && Intrinsics.areEqual(this.previewStartEvent, mediaPreviewState.previewStartEvent) && Intrinsics.areEqual(this.previewStopEvent, mediaPreviewState.previewStopEvent);
    }

    public int hashCode() {
        int iHashCode = this.ui.hashCode() * 31;
        JediPairEvent<Integer, Boolean> jediPairEvent = this.previewStartEvent;
        int iHashCode2 = (iHashCode + (jediPairEvent == null ? 0 : jediPairEvent.hashCode())) * 31;
        JediUnitEvent jediUnitEvent = this.previewStopEvent;
        return iHashCode2 + (jediUnitEvent != null ? jediUnitEvent.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MediaPreviewState(ui=");
        sb.append(this.ui);
        sb.append(", previewStartEvent=");
        sb.append(this.previewStartEvent);
        sb.append(", previewStopEvent=");
        sb.append(this.previewStopEvent);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final JediPairEvent<Integer, Boolean> getPreviewStartEvent() {
        return this.previewStartEvent;
    }

    public final JediUnitEvent getPreviewStopEvent() {
        return this.previewStopEvent;
    }

    @Override // com.bytedance.ui_component.UiState
    public UI getUi() {
        return this.ui;
    }

    public MediaPreviewState() {
        this(new C693740R2z(), null, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaPreviewState(UI ui, JediPairEvent<Integer, Boolean> jediPairEvent, JediUnitEvent jediUnitEvent) {
        super(ui);
        Intrinsics.checkNotNullParameter(ui, "ui");
        this.ui = ui;
        this.previewStartEvent = jediPairEvent;
        this.previewStopEvent = jediUnitEvent;
    }
}
