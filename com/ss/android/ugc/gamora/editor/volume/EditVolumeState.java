package com.ss.android.ugc.gamora.editor.volume;

import X.C693740R2z;
import X.C732240Sh9;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ui_component.UI;
import com.bytedance.ui_component.UiState;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class EditVolumeState extends UiState {
    public final String musicTitle;
    public final C732240Sh9 musicVolume;
    public final UI ui;
    public final String voiceTitle;

    public final EditVolumeState copy(String str, String str2, C732240Sh9 c732240Sh9, UI ui) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        return new EditVolumeState(str, str2, c732240Sh9, ui);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EditVolumeState)) {
            return false;
        }
        EditVolumeState editVolumeState = (EditVolumeState) obj;
        return Intrinsics.areEqual(this.musicTitle, editVolumeState.musicTitle) && Intrinsics.areEqual(this.voiceTitle, editVolumeState.voiceTitle) && Intrinsics.areEqual(this.musicVolume, editVolumeState.musicVolume) && Intrinsics.areEqual(this.ui, editVolumeState.ui);
    }

    public int hashCode() {
        String str = this.musicTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.voiceTitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        C732240Sh9 c732240Sh9 = this.musicVolume;
        return ((iHashCode2 + (c732240Sh9 != null ? c732240Sh9.hashCode() : 0)) * 31) + this.ui.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditVolumeState(musicTitle=");
        sb.append(this.musicTitle);
        sb.append(", voiceTitle=");
        sb.append(this.voiceTitle);
        sb.append(", musicVolume=");
        sb.append(this.musicVolume);
        sb.append(", ui=");
        sb.append(this.ui);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getMusicTitle() {
        return this.musicTitle;
    }

    public final C732240Sh9 getMusicVolume() {
        return this.musicVolume;
    }

    @Override // com.bytedance.ui_component.UiState
    public UI getUi() {
        return this.ui;
    }

    public final String getVoiceTitle() {
        return this.voiceTitle;
    }

    public EditVolumeState() {
        this(null, null, null, new C693740R2z());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditVolumeState(String str, String str2, C732240Sh9 c732240Sh9, UI ui) {
        super(ui);
        Intrinsics.checkNotNullParameter(ui, "ui");
        this.musicTitle = str;
        this.voiceTitle = str2;
        this.musicVolume = c732240Sh9;
        this.ui = ui;
    }
}
