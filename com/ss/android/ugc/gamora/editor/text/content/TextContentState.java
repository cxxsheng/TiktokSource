package com.ss.android.ugc.gamora.editor.text.content;

import com.bytedance.jedi.arch.JediPairEvent;
import com.bytedance.jedi.arch.JediUnitEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ui_component.UI;
import com.bytedance.ui_component.UiState;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class TextContentState extends UiState {
    public final JediPairEvent<String, String> bgData;
    public final JediUnitEvent focusToWebView;
    public final UI ui;

    public final TextContentState copy(UI ui, JediPairEvent<String, String> jediPairEvent, JediUnitEvent jediUnitEvent) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        return new TextContentState(ui, jediPairEvent, jediUnitEvent);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextContentState)) {
            return false;
        }
        TextContentState textContentState = (TextContentState) obj;
        return Intrinsics.areEqual(this.ui, textContentState.ui) && Intrinsics.areEqual(this.bgData, textContentState.bgData) && Intrinsics.areEqual(this.focusToWebView, textContentState.focusToWebView);
    }

    public int hashCode() {
        int iHashCode = this.ui.hashCode() * 31;
        JediPairEvent<String, String> jediPairEvent = this.bgData;
        int iHashCode2 = (iHashCode + (jediPairEvent == null ? 0 : jediPairEvent.hashCode())) * 31;
        JediUnitEvent jediUnitEvent = this.focusToWebView;
        return iHashCode2 + (jediUnitEvent != null ? jediUnitEvent.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextContentState(ui=");
        sb.append(this.ui);
        sb.append(", bgData=");
        sb.append(this.bgData);
        sb.append(", focusToWebView=");
        sb.append(this.focusToWebView);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final JediPairEvent<String, String> getBgData() {
        return this.bgData;
    }

    public final JediUnitEvent getFocusToWebView() {
        return this.focusToWebView;
    }

    @Override // com.bytedance.ui_component.UiState
    public UI getUi() {
        return this.ui;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextContentState(UI ui, JediPairEvent<String, String> jediPairEvent, JediUnitEvent jediUnitEvent) {
        super(ui);
        Intrinsics.checkNotNullParameter(ui, "ui");
        this.ui = ui;
        this.bgData = jediPairEvent;
        this.focusToWebView = jediUnitEvent;
    }
}
