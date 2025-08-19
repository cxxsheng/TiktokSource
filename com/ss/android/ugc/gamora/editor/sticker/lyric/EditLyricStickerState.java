package com.ss.android.ugc.gamora.editor.sticker.lyric;

import X.C693630R2o;
import X.C693740R2z;
import X.C733480Sj9;
import X.C738310Sqw;
import X.C738370Sr2;
import com.bytedance.jedi.arch.JediBooleanEvent;
import com.bytedance.jedi.arch.JediIntEvent;
import com.bytedance.jedi.arch.JediUnitEvent;
import com.bytedance.ui_component.UI;
import com.bytedance.ui_component.UiState;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class EditLyricStickerState extends UiState {
    public final JediUnitEvent cleanLyricSticker;
    public final JediIntEvent cleanSelected;
    public final JediUnitEvent clickCutMusic;
    public final JediIntEvent curColor;
    public final C738370Sr2 curLyricEffect;
    public final Integer defaultColor;
    public final JediUnitEvent deleteLyric;
    public final JediBooleanEvent inEditState;
    public final C733480Sj9 lyricSticker;
    public final JediUnitEvent saveAudioTime;
    public final JediUnitEvent show;
    public final C693630R2o<C738310Sqw> startChooseMusicEvent;
    public final UI ui;

    public final EditLyricStickerState copy(JediIntEvent jediIntEvent, C738370Sr2 c738370Sr2, JediUnitEvent jediUnitEvent, JediUnitEvent jediUnitEvent2, JediUnitEvent jediUnitEvent3, C733480Sj9 c733480Sj9, Integer num, JediIntEvent jediIntEvent2, JediUnitEvent jediUnitEvent4, C693630R2o<C738310Sqw> c693630R2o, JediBooleanEvent jediBooleanEvent, JediUnitEvent jediUnitEvent5, UI ui) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        return new EditLyricStickerState(jediIntEvent, c738370Sr2, jediUnitEvent, jediUnitEvent2, jediUnitEvent3, c733480Sj9, num, jediIntEvent2, jediUnitEvent4, c693630R2o, jediBooleanEvent, jediUnitEvent5, ui);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EditLyricStickerState)) {
            return false;
        }
        EditLyricStickerState editLyricStickerState = (EditLyricStickerState) obj;
        return Intrinsics.areEqual(this.curColor, editLyricStickerState.curColor) && Intrinsics.areEqual(this.curLyricEffect, editLyricStickerState.curLyricEffect) && Intrinsics.areEqual(this.deleteLyric, editLyricStickerState.deleteLyric) && Intrinsics.areEqual(this.saveAudioTime, editLyricStickerState.saveAudioTime) && Intrinsics.areEqual(this.cleanLyricSticker, editLyricStickerState.cleanLyricSticker) && Intrinsics.areEqual(this.lyricSticker, editLyricStickerState.lyricSticker) && Intrinsics.areEqual(this.defaultColor, editLyricStickerState.defaultColor) && Intrinsics.areEqual(this.cleanSelected, editLyricStickerState.cleanSelected) && Intrinsics.areEqual(this.clickCutMusic, editLyricStickerState.clickCutMusic) && Intrinsics.areEqual(this.startChooseMusicEvent, editLyricStickerState.startChooseMusicEvent) && Intrinsics.areEqual(this.inEditState, editLyricStickerState.inEditState) && Intrinsics.areEqual(this.show, editLyricStickerState.show) && Intrinsics.areEqual(this.ui, editLyricStickerState.ui);
    }

    public int hashCode() {
        JediIntEvent jediIntEvent = this.curColor;
        int iHashCode = (jediIntEvent == null ? 0 : jediIntEvent.hashCode()) * 31;
        C738370Sr2 c738370Sr2 = this.curLyricEffect;
        int iHashCode2 = (iHashCode + (c738370Sr2 == null ? 0 : c738370Sr2.hashCode())) * 31;
        JediUnitEvent jediUnitEvent = this.deleteLyric;
        int iHashCode3 = (iHashCode2 + (jediUnitEvent == null ? 0 : jediUnitEvent.hashCode())) * 31;
        JediUnitEvent jediUnitEvent2 = this.saveAudioTime;
        int iHashCode4 = (iHashCode3 + (jediUnitEvent2 == null ? 0 : jediUnitEvent2.hashCode())) * 31;
        JediUnitEvent jediUnitEvent3 = this.cleanLyricSticker;
        int iHashCode5 = (iHashCode4 + (jediUnitEvent3 == null ? 0 : jediUnitEvent3.hashCode())) * 31;
        C733480Sj9 c733480Sj9 = this.lyricSticker;
        int iHashCode6 = (iHashCode5 + (c733480Sj9 == null ? 0 : c733480Sj9.hashCode())) * 31;
        Integer num = this.defaultColor;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        JediIntEvent jediIntEvent2 = this.cleanSelected;
        int iHashCode8 = (iHashCode7 + (jediIntEvent2 == null ? 0 : jediIntEvent2.hashCode())) * 31;
        JediUnitEvent jediUnitEvent4 = this.clickCutMusic;
        int iHashCode9 = (iHashCode8 + (jediUnitEvent4 == null ? 0 : jediUnitEvent4.hashCode())) * 31;
        C693630R2o<C738310Sqw> c693630R2o = this.startChooseMusicEvent;
        int iHashCode10 = (iHashCode9 + (c693630R2o == null ? 0 : c693630R2o.hashCode())) * 31;
        JediBooleanEvent jediBooleanEvent = this.inEditState;
        int iHashCode11 = (iHashCode10 + (jediBooleanEvent == null ? 0 : jediBooleanEvent.hashCode())) * 31;
        JediUnitEvent jediUnitEvent5 = this.show;
        return ((iHashCode11 + (jediUnitEvent5 != null ? jediUnitEvent5.hashCode() : 0)) * 31) + this.ui.hashCode();
    }

    public String toString() {
        return "EditLyricStickerState(curColor=" + this.curColor + ", curLyricEffect=" + this.curLyricEffect + ", deleteLyric=" + this.deleteLyric + ", saveAudioTime=" + this.saveAudioTime + ", cleanLyricSticker=" + this.cleanLyricSticker + ", lyricSticker=" + this.lyricSticker + ", defaultColor=" + this.defaultColor + ", cleanSelected=" + this.cleanSelected + ", clickCutMusic=" + this.clickCutMusic + ", startChooseMusicEvent=" + this.startChooseMusicEvent + ", inEditState=" + this.inEditState + ", show=" + this.show + ", ui=" + this.ui + ')';
    }

    public final JediUnitEvent getCleanLyricSticker() {
        return this.cleanLyricSticker;
    }

    public final JediIntEvent getCleanSelected() {
        return this.cleanSelected;
    }

    public final JediUnitEvent getClickCutMusic() {
        return this.clickCutMusic;
    }

    public final JediIntEvent getCurColor() {
        return this.curColor;
    }

    public final C738370Sr2 getCurLyricEffect() {
        return this.curLyricEffect;
    }

    public final Integer getDefaultColor() {
        return this.defaultColor;
    }

    public final JediUnitEvent getDeleteLyric() {
        return this.deleteLyric;
    }

    public final JediBooleanEvent getInEditState() {
        return this.inEditState;
    }

    public final C733480Sj9 getLyricSticker() {
        return this.lyricSticker;
    }

    public final JediUnitEvent getSaveAudioTime() {
        return this.saveAudioTime;
    }

    public final JediUnitEvent getShow() {
        return this.show;
    }

    public final C693630R2o<C738310Sqw> getStartChooseMusicEvent() {
        return this.startChooseMusicEvent;
    }

    @Override // com.bytedance.ui_component.UiState
    public UI getUi() {
        return this.ui;
    }

    public EditLyricStickerState() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, new C693740R2z());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditLyricStickerState(JediIntEvent jediIntEvent, C738370Sr2 c738370Sr2, JediUnitEvent jediUnitEvent, JediUnitEvent jediUnitEvent2, JediUnitEvent jediUnitEvent3, C733480Sj9 c733480Sj9, Integer num, JediIntEvent jediIntEvent2, JediUnitEvent jediUnitEvent4, C693630R2o<C738310Sqw> c693630R2o, JediBooleanEvent jediBooleanEvent, JediUnitEvent jediUnitEvent5, UI ui) {
        super(ui);
        Intrinsics.checkNotNullParameter(ui, "ui");
        this.curColor = jediIntEvent;
        this.curLyricEffect = c738370Sr2;
        this.deleteLyric = jediUnitEvent;
        this.saveAudioTime = jediUnitEvent2;
        this.cleanLyricSticker = jediUnitEvent3;
        this.lyricSticker = c733480Sj9;
        this.defaultColor = num;
        this.cleanSelected = jediIntEvent2;
        this.clickCutMusic = jediUnitEvent4;
        this.startChooseMusicEvent = c693630R2o;
        this.inEditState = jediBooleanEvent;
        this.show = jediUnitEvent5;
        this.ui = ui;
    }
}
