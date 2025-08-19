package com.ss.android.ugc.gamora.editor.v2.sticker.timeedit;

import X.C0SWV;
import X.C693740R2z;
import X.InterfaceC726530SVc;
import com.bytedance.jedi.arch.JediUnitEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ui_component.UI;
import com.bytedance.ui_component.UiState;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class StickerSetTimeState extends UiState {
    public final JediUnitEvent registerGestureInterceptor;
    public final C0SWV<InterfaceC726530SVc> selectedView;
    public final UI ui;
    public final JediUnitEvent unregisterGestureInterceptor;

    public final StickerSetTimeState copy(UI ui, JediUnitEvent jediUnitEvent, JediUnitEvent jediUnitEvent2, C0SWV<InterfaceC726530SVc> c0swv) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        return new StickerSetTimeState(ui, jediUnitEvent, jediUnitEvent2, c0swv);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StickerSetTimeState)) {
            return false;
        }
        StickerSetTimeState stickerSetTimeState = (StickerSetTimeState) obj;
        return Intrinsics.areEqual(this.ui, stickerSetTimeState.ui) && Intrinsics.areEqual(this.registerGestureInterceptor, stickerSetTimeState.registerGestureInterceptor) && Intrinsics.areEqual(this.unregisterGestureInterceptor, stickerSetTimeState.unregisterGestureInterceptor) && Intrinsics.areEqual(this.selectedView, stickerSetTimeState.selectedView);
    }

    public int hashCode() {
        int iHashCode = this.ui.hashCode() * 31;
        JediUnitEvent jediUnitEvent = this.registerGestureInterceptor;
        int iHashCode2 = (iHashCode + (jediUnitEvent == null ? 0 : jediUnitEvent.hashCode())) * 31;
        JediUnitEvent jediUnitEvent2 = this.unregisterGestureInterceptor;
        int iHashCode3 = (iHashCode2 + (jediUnitEvent2 == null ? 0 : jediUnitEvent2.hashCode())) * 31;
        C0SWV<InterfaceC726530SVc> c0swv = this.selectedView;
        return iHashCode3 + (c0swv != null ? c0swv.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StickerSetTimeState(ui=");
        sb.append(this.ui);
        sb.append(", registerGestureInterceptor=");
        sb.append(this.registerGestureInterceptor);
        sb.append(", unregisterGestureInterceptor=");
        sb.append(this.unregisterGestureInterceptor);
        sb.append(", selectedView=");
        sb.append(this.selectedView);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final JediUnitEvent getRegisterGestureInterceptor() {
        return this.registerGestureInterceptor;
    }

    public final C0SWV<InterfaceC726530SVc> getSelectedView() {
        return this.selectedView;
    }

    @Override // com.bytedance.ui_component.UiState
    public UI getUi() {
        return this.ui;
    }

    public final JediUnitEvent getUnregisterGestureInterceptor() {
        return this.unregisterGestureInterceptor;
    }

    public StickerSetTimeState() {
        this(new C693740R2z(), null, null, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickerSetTimeState(UI ui, JediUnitEvent jediUnitEvent, JediUnitEvent jediUnitEvent2, C0SWV<InterfaceC726530SVc> c0swv) {
        super(ui);
        Intrinsics.checkNotNullParameter(ui, "ui");
        this.ui = ui;
        this.registerGestureInterceptor = jediUnitEvent;
        this.unregisterGestureInterceptor = jediUnitEvent2;
        this.selectedView = c0swv;
    }
}
