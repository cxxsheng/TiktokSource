package com.ss.android.ugc.gamora.editor.v2.sticker.pin;

import X.C693740R2z;
import X.C733480Sj9;
import com.bytedance.jedi.arch.JediUnitEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ui_component.UI;
import com.bytedance.ui_component.UiState;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class StickerPinState extends UiState {
    public final C733480Sj9 infoSticker;
    public final JediUnitEvent registerGestureInterceptor;
    public final UI ui;
    public final JediUnitEvent unregisterGestureInterceptor;

    public final StickerPinState copy(UI ui, JediUnitEvent jediUnitEvent, JediUnitEvent jediUnitEvent2, C733480Sj9 c733480Sj9) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        return new StickerPinState(ui, jediUnitEvent, jediUnitEvent2, c733480Sj9);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StickerPinState)) {
            return false;
        }
        StickerPinState stickerPinState = (StickerPinState) obj;
        return Intrinsics.areEqual(this.ui, stickerPinState.ui) && Intrinsics.areEqual(this.registerGestureInterceptor, stickerPinState.registerGestureInterceptor) && Intrinsics.areEqual(this.unregisterGestureInterceptor, stickerPinState.unregisterGestureInterceptor) && Intrinsics.areEqual(this.infoSticker, stickerPinState.infoSticker);
    }

    public int hashCode() {
        int iHashCode = this.ui.hashCode() * 31;
        JediUnitEvent jediUnitEvent = this.registerGestureInterceptor;
        int iHashCode2 = (iHashCode + (jediUnitEvent == null ? 0 : jediUnitEvent.hashCode())) * 31;
        JediUnitEvent jediUnitEvent2 = this.unregisterGestureInterceptor;
        int iHashCode3 = (iHashCode2 + (jediUnitEvent2 == null ? 0 : jediUnitEvent2.hashCode())) * 31;
        C733480Sj9 c733480Sj9 = this.infoSticker;
        return iHashCode3 + (c733480Sj9 != null ? c733480Sj9.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StickerPinState(ui=");
        sb.append(this.ui);
        sb.append(", registerGestureInterceptor=");
        sb.append(this.registerGestureInterceptor);
        sb.append(", unregisterGestureInterceptor=");
        sb.append(this.unregisterGestureInterceptor);
        sb.append(", infoSticker=");
        sb.append(this.infoSticker);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C733480Sj9 getInfoSticker() {
        return this.infoSticker;
    }

    public final JediUnitEvent getRegisterGestureInterceptor() {
        return this.registerGestureInterceptor;
    }

    @Override // com.bytedance.ui_component.UiState
    public UI getUi() {
        return this.ui;
    }

    public final JediUnitEvent getUnregisterGestureInterceptor() {
        return this.unregisterGestureInterceptor;
    }

    public StickerPinState() {
        this(new C693740R2z(), null, null, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickerPinState(UI ui, JediUnitEvent jediUnitEvent, JediUnitEvent jediUnitEvent2, C733480Sj9 c733480Sj9) {
        super(ui);
        Intrinsics.checkNotNullParameter(ui, "ui");
        this.ui = ui;
        this.registerGestureInterceptor = jediUnitEvent;
        this.unregisterGestureInterceptor = jediUnitEvent2;
        this.infoSticker = c733480Sj9;
    }
}
