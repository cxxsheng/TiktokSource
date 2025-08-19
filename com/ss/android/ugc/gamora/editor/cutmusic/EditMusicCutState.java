package com.ss.android.ugc.gamora.editor.cutmusic;

import X.C693740R2z;
import X.C720990S9u;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ui_component.UI;
import com.bytedance.ui_component.UiState;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class EditMusicCutState extends UiState {
    public final boolean enterFromChooseMusicCut;
    public final boolean enterFromLyric;
    public final boolean enterFromShareMusic;
    public final C720990S9u musicWaveData;
    public final UI ui;
    public final Integer videoLength;

    public final EditMusicCutState copy(C720990S9u c720990S9u, boolean z, boolean z2, Integer num, boolean z3, UI ui) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        return new EditMusicCutState(c720990S9u, z, z2, num, z3, ui);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EditMusicCutState)) {
            return false;
        }
        EditMusicCutState editMusicCutState = (EditMusicCutState) obj;
        return Intrinsics.areEqual(this.musicWaveData, editMusicCutState.musicWaveData) && this.enterFromLyric == editMusicCutState.enterFromLyric && this.enterFromShareMusic == editMusicCutState.enterFromShareMusic && Intrinsics.areEqual(this.videoLength, editMusicCutState.videoLength) && this.enterFromChooseMusicCut == editMusicCutState.enterFromChooseMusicCut && Intrinsics.areEqual(this.ui, editMusicCutState.ui);
    }

    public int hashCode() {
        C720990S9u c720990S9u = this.musicWaveData;
        int iHashCode = (((((c720990S9u == null ? 0 : c720990S9u.hashCode()) * 31) + (this.enterFromLyric ? 1231 : 1237)) * 31) + (this.enterFromShareMusic ? 1231 : 1237)) * 31;
        Integer num = this.videoLength;
        return ((((iHashCode + (num != null ? num.hashCode() : 0)) * 31) + (this.enterFromChooseMusicCut ? 1231 : 1237)) * 31) + this.ui.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditMusicCutState(musicWaveData=");
        sb.append(this.musicWaveData);
        sb.append(", enterFromLyric=");
        sb.append(this.enterFromLyric);
        sb.append(", enterFromShareMusic=");
        sb.append(this.enterFromShareMusic);
        sb.append(", videoLength=");
        sb.append(this.videoLength);
        sb.append(", enterFromChooseMusicCut=");
        sb.append(this.enterFromChooseMusicCut);
        sb.append(", ui=");
        sb.append(this.ui);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getEnterFromChooseMusicCut() {
        return this.enterFromChooseMusicCut;
    }

    public final boolean getEnterFromLyric() {
        return this.enterFromLyric;
    }

    public final boolean getEnterFromShareMusic() {
        return this.enterFromShareMusic;
    }

    public final C720990S9u getMusicWaveData() {
        return this.musicWaveData;
    }

    @Override // com.bytedance.ui_component.UiState
    public UI getUi() {
        return this.ui;
    }

    public final Integer getVideoLength() {
        return this.videoLength;
    }

    public EditMusicCutState() {
        this(null, false, false, null, false, new C693740R2z());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditMusicCutState(C720990S9u c720990S9u, boolean z, boolean z2, Integer num, boolean z3, UI ui) {
        super(ui);
        Intrinsics.checkNotNullParameter(ui, "ui");
        this.musicWaveData = c720990S9u;
        this.enterFromLyric = z;
        this.enterFromShareMusic = z2;
        this.videoLength = num;
        this.enterFromChooseMusicCut = z3;
        this.ui = ui;
    }
}
