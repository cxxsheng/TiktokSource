package com.ss.android.ugc.gamora.editor.text.toolbar;

import X.C1023170cci;
import com.bytedance.jedi.arch.JediBooleanEvent;
import com.bytedance.jedi.arch.JediPairEvent;
import com.bytedance.jedi.arch.JediTripeEvent;
import com.bytedance.jedi.arch.JediUnitEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ui_component.UI;
import com.bytedance.ui_component.UiState;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class KeyBoardToolbarState extends UiState {
    public final C1023170cci bgData;
    public final JediTripeEvent<String, String, String> curBg;
    public final boolean enableSetShowInProfile;
    public final JediUnitEvent hideInteractView;
    public final boolean showInProfile;
    public final JediPairEvent<Integer, String> showInteractView;
    public final JediBooleanEvent toolbarVisible;
    public final UI ui;

    public final KeyBoardToolbarState copy(UI ui, JediTripeEvent<String, String, String> jediTripeEvent, JediBooleanEvent jediBooleanEvent, JediPairEvent<Integer, String> jediPairEvent, JediUnitEvent jediUnitEvent, boolean z, boolean z2, C1023170cci c1023170cci) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        return new KeyBoardToolbarState(ui, jediTripeEvent, jediBooleanEvent, jediPairEvent, jediUnitEvent, z, z2, c1023170cci);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KeyBoardToolbarState)) {
            return false;
        }
        KeyBoardToolbarState keyBoardToolbarState = (KeyBoardToolbarState) obj;
        return Intrinsics.areEqual(this.ui, keyBoardToolbarState.ui) && Intrinsics.areEqual(this.curBg, keyBoardToolbarState.curBg) && Intrinsics.areEqual(this.toolbarVisible, keyBoardToolbarState.toolbarVisible) && Intrinsics.areEqual(this.showInteractView, keyBoardToolbarState.showInteractView) && Intrinsics.areEqual(this.hideInteractView, keyBoardToolbarState.hideInteractView) && this.enableSetShowInProfile == keyBoardToolbarState.enableSetShowInProfile && this.showInProfile == keyBoardToolbarState.showInProfile && Intrinsics.areEqual(this.bgData, keyBoardToolbarState.bgData);
    }

    public int hashCode() {
        int iHashCode = this.ui.hashCode() * 31;
        JediTripeEvent<String, String, String> jediTripeEvent = this.curBg;
        int iHashCode2 = (iHashCode + (jediTripeEvent == null ? 0 : jediTripeEvent.hashCode())) * 31;
        JediBooleanEvent jediBooleanEvent = this.toolbarVisible;
        int iHashCode3 = (iHashCode2 + (jediBooleanEvent == null ? 0 : jediBooleanEvent.hashCode())) * 31;
        JediPairEvent<Integer, String> jediPairEvent = this.showInteractView;
        int iHashCode4 = (iHashCode3 + (jediPairEvent == null ? 0 : jediPairEvent.hashCode())) * 31;
        JediUnitEvent jediUnitEvent = this.hideInteractView;
        int iHashCode5 = (((((iHashCode4 + (jediUnitEvent == null ? 0 : jediUnitEvent.hashCode())) * 31) + (this.enableSetShowInProfile ? 1231 : 1237)) * 31) + (this.showInProfile ? 1231 : 1237)) * 31;
        C1023170cci c1023170cci = this.bgData;
        return iHashCode5 + (c1023170cci != null ? c1023170cci.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KeyBoardToolbarState(ui=");
        sb.append(this.ui);
        sb.append(", curBg=");
        sb.append(this.curBg);
        sb.append(", toolbarVisible=");
        sb.append(this.toolbarVisible);
        sb.append(", showInteractView=");
        sb.append(this.showInteractView);
        sb.append(", hideInteractView=");
        sb.append(this.hideInteractView);
        sb.append(", enableSetShowInProfile=");
        sb.append(this.enableSetShowInProfile);
        sb.append(", showInProfile=");
        sb.append(this.showInProfile);
        sb.append(", bgData=");
        sb.append(this.bgData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1023170cci getBgData() {
        return this.bgData;
    }

    public final JediTripeEvent<String, String, String> getCurBg() {
        return this.curBg;
    }

    public final boolean getEnableSetShowInProfile() {
        return this.enableSetShowInProfile;
    }

    public final JediUnitEvent getHideInteractView() {
        return this.hideInteractView;
    }

    public final boolean getShowInProfile() {
        return this.showInProfile;
    }

    public final JediPairEvent<Integer, String> getShowInteractView() {
        return this.showInteractView;
    }

    public final JediBooleanEvent getToolbarVisible() {
        return this.toolbarVisible;
    }

    @Override // com.bytedance.ui_component.UiState
    public UI getUi() {
        return this.ui;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyBoardToolbarState(UI ui, JediTripeEvent<String, String, String> jediTripeEvent, JediBooleanEvent jediBooleanEvent, JediPairEvent<Integer, String> jediPairEvent, JediUnitEvent jediUnitEvent, boolean z, boolean z2, C1023170cci c1023170cci) {
        super(ui);
        Intrinsics.checkNotNullParameter(ui, "ui");
        this.ui = ui;
        this.curBg = jediTripeEvent;
        this.toolbarVisible = jediBooleanEvent;
        this.showInteractView = jediPairEvent;
        this.hideInteractView = jediUnitEvent;
        this.enableSetShowInProfile = z;
        this.showInProfile = z2;
        this.bgData = c1023170cci;
    }
}
