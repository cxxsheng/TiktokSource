package com.ss.android.ugc.gamora.editor.music;

import X.C0R1K;
import X.C693630R2o;
import X.C693740R2z;
import X.InterfaceC696820REv;
import com.bytedance.jedi.arch.JediBooleanEvent;
import com.bytedance.jedi.arch.JediIntEvent;
import com.bytedance.jedi.arch.JediUnitEvent;
import com.bytedance.ui_component.UI;
import com.bytedance.ui_component.UiState;
import com.ss.android.ugc.aweme.music.event.MusicEditMobParams;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.ugc.aweme.creative.AdvanceEditorModel;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final class EditMusicState extends UiState {
    public final C693630R2o<Boolean> applyWholeMusic;
    public final JediUnitEvent cleanSelectedMusic;
    public final JediUnitEvent clearSelectedMusicForce;
    public final JediUnitEvent clickChangeVolume;
    public final JediIntEvent cutMusic;
    public final C693630R2o<Boolean> enableChangeVoice;
    public final JediBooleanEvent enableCutMusic;
    public final JediUnitEvent hideLyricIcon;
    public final C693630R2o<Boolean> isAdvancedEditDraft;
    public final C693630R2o<MusicEditMobParams> musicEditMobParams;
    public final AVMusic mvMusicDetail;
    public final boolean needMob;
    public final C693630R2o<Unit> preloadMusicEvent;
    public final C0R1K<AVMusic> selectMusic;
    public final C693630R2o<AVChallenge> selectMusicWithChallenge;
    public final C693630R2o<AdvanceEditorModel> showEditMusicTip;
    public final C693630R2o<Unit> startSelectMusic;
    public final InterfaceC696820REv transitionListener;
    public final UI ui;

    public final EditMusicState copy(JediBooleanEvent jediBooleanEvent, JediIntEvent jediIntEvent, AVMusic aVMusic, InterfaceC696820REv interfaceC696820REv, C0R1K<? extends AVMusic> c0r1k, JediUnitEvent jediUnitEvent, JediUnitEvent jediUnitEvent2, JediUnitEvent jediUnitEvent3, boolean z, C693630R2o<Unit> c693630R2o, C693630R2o<Boolean> c693630R2o2, JediUnitEvent jediUnitEvent4, C693630R2o<Boolean> c693630R2o3, C693630R2o<? extends AVChallenge> c693630R2o4, C693630R2o<? extends AdvanceEditorModel> c693630R2o5, C693630R2o<Boolean> c693630R2o6, C693630R2o<MusicEditMobParams> c693630R2o7, C693630R2o<Unit> c693630R2o8, UI ui) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        return new EditMusicState(jediBooleanEvent, jediIntEvent, aVMusic, interfaceC696820REv, c0r1k, jediUnitEvent, jediUnitEvent2, jediUnitEvent3, z, c693630R2o, c693630R2o2, jediUnitEvent4, c693630R2o3, c693630R2o4, c693630R2o5, c693630R2o6, c693630R2o7, c693630R2o8, ui);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EditMusicState)) {
            return false;
        }
        EditMusicState editMusicState = (EditMusicState) obj;
        return Intrinsics.areEqual(this.enableCutMusic, editMusicState.enableCutMusic) && Intrinsics.areEqual(this.cutMusic, editMusicState.cutMusic) && Intrinsics.areEqual(this.mvMusicDetail, editMusicState.mvMusicDetail) && Intrinsics.areEqual(this.transitionListener, editMusicState.transitionListener) && Intrinsics.areEqual(this.selectMusic, editMusicState.selectMusic) && Intrinsics.areEqual(this.cleanSelectedMusic, editMusicState.cleanSelectedMusic) && Intrinsics.areEqual(this.clickChangeVolume, editMusicState.clickChangeVolume) && Intrinsics.areEqual(this.hideLyricIcon, editMusicState.hideLyricIcon) && this.needMob == editMusicState.needMob && Intrinsics.areEqual(this.startSelectMusic, editMusicState.startSelectMusic) && Intrinsics.areEqual(this.enableChangeVoice, editMusicState.enableChangeVoice) && Intrinsics.areEqual(this.clearSelectedMusicForce, editMusicState.clearSelectedMusicForce) && Intrinsics.areEqual(this.applyWholeMusic, editMusicState.applyWholeMusic) && Intrinsics.areEqual(this.selectMusicWithChallenge, editMusicState.selectMusicWithChallenge) && Intrinsics.areEqual(this.showEditMusicTip, editMusicState.showEditMusicTip) && Intrinsics.areEqual(this.isAdvancedEditDraft, editMusicState.isAdvancedEditDraft) && Intrinsics.areEqual(this.musicEditMobParams, editMusicState.musicEditMobParams) && Intrinsics.areEqual(this.preloadMusicEvent, editMusicState.preloadMusicEvent) && Intrinsics.areEqual(this.ui, editMusicState.ui);
    }

    public int hashCode() {
        JediBooleanEvent jediBooleanEvent = this.enableCutMusic;
        int iHashCode = (jediBooleanEvent == null ? 0 : jediBooleanEvent.hashCode()) * 31;
        JediIntEvent jediIntEvent = this.cutMusic;
        int iHashCode2 = (iHashCode + (jediIntEvent == null ? 0 : jediIntEvent.hashCode())) * 31;
        AVMusic aVMusic = this.mvMusicDetail;
        int iHashCode3 = (iHashCode2 + (aVMusic == null ? 0 : aVMusic.hashCode())) * 31;
        InterfaceC696820REv interfaceC696820REv = this.transitionListener;
        int iHashCode4 = (iHashCode3 + (interfaceC696820REv == null ? 0 : interfaceC696820REv.hashCode())) * 31;
        C0R1K<AVMusic> c0r1k = this.selectMusic;
        int iHashCode5 = (iHashCode4 + (c0r1k == null ? 0 : c0r1k.hashCode())) * 31;
        JediUnitEvent jediUnitEvent = this.cleanSelectedMusic;
        int iHashCode6 = (iHashCode5 + (jediUnitEvent == null ? 0 : jediUnitEvent.hashCode())) * 31;
        JediUnitEvent jediUnitEvent2 = this.clickChangeVolume;
        int iHashCode7 = (iHashCode6 + (jediUnitEvent2 == null ? 0 : jediUnitEvent2.hashCode())) * 31;
        JediUnitEvent jediUnitEvent3 = this.hideLyricIcon;
        int iHashCode8 = (((iHashCode7 + (jediUnitEvent3 == null ? 0 : jediUnitEvent3.hashCode())) * 31) + (this.needMob ? 1231 : 1237)) * 31;
        C693630R2o<Unit> c693630R2o = this.startSelectMusic;
        int iHashCode9 = (iHashCode8 + (c693630R2o == null ? 0 : c693630R2o.hashCode())) * 31;
        C693630R2o<Boolean> c693630R2o2 = this.enableChangeVoice;
        int iHashCode10 = (iHashCode9 + (c693630R2o2 == null ? 0 : c693630R2o2.hashCode())) * 31;
        JediUnitEvent jediUnitEvent4 = this.clearSelectedMusicForce;
        int iHashCode11 = (iHashCode10 + (jediUnitEvent4 == null ? 0 : jediUnitEvent4.hashCode())) * 31;
        C693630R2o<Boolean> c693630R2o3 = this.applyWholeMusic;
        int iHashCode12 = (iHashCode11 + (c693630R2o3 == null ? 0 : c693630R2o3.hashCode())) * 31;
        C693630R2o<AVChallenge> c693630R2o4 = this.selectMusicWithChallenge;
        int iHashCode13 = (iHashCode12 + (c693630R2o4 == null ? 0 : c693630R2o4.hashCode())) * 31;
        C693630R2o<AdvanceEditorModel> c693630R2o5 = this.showEditMusicTip;
        int iHashCode14 = (iHashCode13 + (c693630R2o5 == null ? 0 : c693630R2o5.hashCode())) * 31;
        C693630R2o<Boolean> c693630R2o6 = this.isAdvancedEditDraft;
        int iHashCode15 = (iHashCode14 + (c693630R2o6 == null ? 0 : c693630R2o6.hashCode())) * 31;
        C693630R2o<MusicEditMobParams> c693630R2o7 = this.musicEditMobParams;
        int iHashCode16 = (iHashCode15 + (c693630R2o7 == null ? 0 : c693630R2o7.hashCode())) * 31;
        C693630R2o<Unit> c693630R2o8 = this.preloadMusicEvent;
        return ((iHashCode16 + (c693630R2o8 != null ? c693630R2o8.hashCode() : 0)) * 31) + this.ui.hashCode();
    }

    public String toString() {
        return "EditMusicState(enableCutMusic=" + this.enableCutMusic + ", cutMusic=" + this.cutMusic + ", mvMusicDetail=" + this.mvMusicDetail + ", transitionListener=" + this.transitionListener + ", selectMusic=" + this.selectMusic + ", cleanSelectedMusic=" + this.cleanSelectedMusic + ", clickChangeVolume=" + this.clickChangeVolume + ", hideLyricIcon=" + this.hideLyricIcon + ", needMob=" + this.needMob + ", startSelectMusic=" + this.startSelectMusic + ", enableChangeVoice=" + this.enableChangeVoice + ", clearSelectedMusicForce=" + this.clearSelectedMusicForce + ", applyWholeMusic=" + this.applyWholeMusic + ", selectMusicWithChallenge=" + this.selectMusicWithChallenge + ", showEditMusicTip=" + this.showEditMusicTip + ", isAdvancedEditDraft=" + this.isAdvancedEditDraft + ", musicEditMobParams=" + this.musicEditMobParams + ", preloadMusicEvent=" + this.preloadMusicEvent + ", ui=" + this.ui + ')';
    }

    public final C693630R2o<Boolean> getApplyWholeMusic() {
        return this.applyWholeMusic;
    }

    public final JediUnitEvent getCleanSelectedMusic() {
        return this.cleanSelectedMusic;
    }

    public final JediUnitEvent getClearSelectedMusicForce() {
        return this.clearSelectedMusicForce;
    }

    public final JediUnitEvent getClickChangeVolume() {
        return this.clickChangeVolume;
    }

    public final JediIntEvent getCutMusic() {
        return this.cutMusic;
    }

    public final C693630R2o<Boolean> getEnableChangeVoice() {
        return this.enableChangeVoice;
    }

    public final JediBooleanEvent getEnableCutMusic() {
        return this.enableCutMusic;
    }

    public final JediUnitEvent getHideLyricIcon() {
        return this.hideLyricIcon;
    }

    public final C693630R2o<MusicEditMobParams> getMusicEditMobParams() {
        return this.musicEditMobParams;
    }

    public final AVMusic getMvMusicDetail() {
        return this.mvMusicDetail;
    }

    public final boolean getNeedMob() {
        return this.needMob;
    }

    public final C693630R2o<Unit> getPreloadMusicEvent() {
        return this.preloadMusicEvent;
    }

    public final C0R1K<AVMusic> getSelectMusic() {
        return this.selectMusic;
    }

    public final C693630R2o<AVChallenge> getSelectMusicWithChallenge() {
        return this.selectMusicWithChallenge;
    }

    public final C693630R2o<AdvanceEditorModel> getShowEditMusicTip() {
        return this.showEditMusicTip;
    }

    public final C693630R2o<Unit> getStartSelectMusic() {
        return this.startSelectMusic;
    }

    public final InterfaceC696820REv getTransitionListener() {
        return this.transitionListener;
    }

    @Override // com.bytedance.ui_component.UiState
    public UI getUi() {
        return this.ui;
    }

    public final C693630R2o<Boolean> isAdvancedEditDraft() {
        return this.isAdvancedEditDraft;
    }

    public EditMusicState() {
        this(null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, new C693740R2z());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public EditMusicState(JediBooleanEvent jediBooleanEvent, JediIntEvent jediIntEvent, AVMusic aVMusic, InterfaceC696820REv interfaceC696820REv, C0R1K<? extends AVMusic> c0r1k, JediUnitEvent jediUnitEvent, JediUnitEvent jediUnitEvent2, JediUnitEvent jediUnitEvent3, boolean z, C693630R2o<Unit> c693630R2o, C693630R2o<Boolean> c693630R2o2, JediUnitEvent jediUnitEvent4, C693630R2o<Boolean> c693630R2o3, C693630R2o<? extends AVChallenge> c693630R2o4, C693630R2o<? extends AdvanceEditorModel> c693630R2o5, C693630R2o<Boolean> c693630R2o6, C693630R2o<MusicEditMobParams> c693630R2o7, C693630R2o<Unit> c693630R2o8, UI ui) {
        super(ui);
        Intrinsics.checkNotNullParameter(ui, "ui");
        this.enableCutMusic = jediBooleanEvent;
        this.cutMusic = jediIntEvent;
        this.mvMusicDetail = aVMusic;
        this.transitionListener = interfaceC696820REv;
        this.selectMusic = c0r1k;
        this.cleanSelectedMusic = jediUnitEvent;
        this.clickChangeVolume = jediUnitEvent2;
        this.hideLyricIcon = jediUnitEvent3;
        this.needMob = z;
        this.startSelectMusic = c693630R2o;
        this.enableChangeVoice = c693630R2o2;
        this.clearSelectedMusicForce = jediUnitEvent4;
        this.applyWholeMusic = c693630R2o3;
        this.selectMusicWithChallenge = c693630R2o4;
        this.showEditMusicTip = c693630R2o5;
        this.isAdvancedEditDraft = c693630R2o6;
        this.musicEditMobParams = c693630R2o7;
        this.preloadMusicEvent = c693630R2o8;
        this.ui = ui;
    }
}
