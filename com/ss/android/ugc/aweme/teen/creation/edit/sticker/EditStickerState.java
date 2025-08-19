package com.ss.android.ugc.aweme.teen.creation.edit.sticker;

import X.C693630R2o;
import X.C693740R2z;
import com.bytedance.jedi.arch.JediBooleanEvent;
import com.bytedance.jedi.arch.JediPairEvent;
import com.bytedance.jedi.arch.JediTripeEvent;
import com.bytedance.jedi.arch.JediUnitEvent;
import com.bytedance.ui_component.UI;
import com.bytedance.ui_component.UiState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class EditStickerState extends UiState {
    public final JediPairEvent<Object, String> addOrUpdateTextSticker;
    public final JediUnitEvent cancelPinState;
    public final JediBooleanEvent clearInfoStickers;
    public final JediUnitEvent clearStickers;
    public final JediTripeEvent<Float, Float, Float> commentStickerLayoutEvent;
    public final JediUnitEvent dismissStickerHintText;
    public final JediUnitEvent hideInteractionHelpBox;
    public final JediUnitEvent reloadTextStickers;
    public final JediUnitEvent removeInteractCache;
    public final JediUnitEvent restoreReadTextEvent;
    public final C693630R2o<Function0<Unit>> saveStickerBeforeChangingMode;
    public final JediUnitEvent showTextSticker;
    public final Integer textStickerVisibility;
    public final UI ui;
    public final JediPairEvent<Object, Integer> updateTextStickerDuration;
    public final Integer updateTextStickerTime;
    public final JediPairEvent<Float, Long> voteTextAnimEvent;
    public final JediTripeEvent<Float, Float, Float> voteTextLayoutEvent;

    public final EditStickerState copy(UI ui, JediPairEvent<Float, Long> jediPairEvent, JediTripeEvent<Float, Float, Float> jediTripeEvent, JediUnitEvent jediUnitEvent, JediTripeEvent<Float, Float, Float> jediTripeEvent2, Integer num, Integer num2, JediUnitEvent jediUnitEvent2, JediUnitEvent jediUnitEvent3, JediUnitEvent jediUnitEvent4, JediUnitEvent jediUnitEvent5, JediUnitEvent jediUnitEvent6, JediUnitEvent jediUnitEvent7, JediUnitEvent jediUnitEvent8, JediBooleanEvent jediBooleanEvent, C693630R2o<? extends Function0<Unit>> c693630R2o, JediPairEvent<Object, Integer> jediPairEvent2, JediPairEvent<Object, String> jediPairEvent3) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        return new EditStickerState(ui, jediPairEvent, jediTripeEvent, jediUnitEvent, jediTripeEvent2, num, num2, jediUnitEvent2, jediUnitEvent3, jediUnitEvent4, jediUnitEvent5, jediUnitEvent6, jediUnitEvent7, jediUnitEvent8, jediBooleanEvent, c693630R2o, jediPairEvent2, jediPairEvent3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EditStickerState)) {
            return false;
        }
        EditStickerState editStickerState = (EditStickerState) obj;
        return Intrinsics.areEqual(this.ui, editStickerState.ui) && Intrinsics.areEqual(this.voteTextAnimEvent, editStickerState.voteTextAnimEvent) && Intrinsics.areEqual(this.voteTextLayoutEvent, editStickerState.voteTextLayoutEvent) && Intrinsics.areEqual(this.dismissStickerHintText, editStickerState.dismissStickerHintText) && Intrinsics.areEqual(this.commentStickerLayoutEvent, editStickerState.commentStickerLayoutEvent) && Intrinsics.areEqual(this.textStickerVisibility, editStickerState.textStickerVisibility) && Intrinsics.areEqual(this.updateTextStickerTime, editStickerState.updateTextStickerTime) && Intrinsics.areEqual(this.cancelPinState, editStickerState.cancelPinState) && Intrinsics.areEqual(this.restoreReadTextEvent, editStickerState.restoreReadTextEvent) && Intrinsics.areEqual(this.removeInteractCache, editStickerState.removeInteractCache) && Intrinsics.areEqual(this.reloadTextStickers, editStickerState.reloadTextStickers) && Intrinsics.areEqual(this.hideInteractionHelpBox, editStickerState.hideInteractionHelpBox) && Intrinsics.areEqual(this.showTextSticker, editStickerState.showTextSticker) && Intrinsics.areEqual(this.clearStickers, editStickerState.clearStickers) && Intrinsics.areEqual(this.clearInfoStickers, editStickerState.clearInfoStickers) && Intrinsics.areEqual(this.saveStickerBeforeChangingMode, editStickerState.saveStickerBeforeChangingMode) && Intrinsics.areEqual(this.updateTextStickerDuration, editStickerState.updateTextStickerDuration) && Intrinsics.areEqual(this.addOrUpdateTextSticker, editStickerState.addOrUpdateTextSticker);
    }

    public int hashCode() {
        int iHashCode = this.ui.hashCode() * 31;
        JediPairEvent<Float, Long> jediPairEvent = this.voteTextAnimEvent;
        int iHashCode2 = (iHashCode + (jediPairEvent == null ? 0 : jediPairEvent.hashCode())) * 31;
        JediTripeEvent<Float, Float, Float> jediTripeEvent = this.voteTextLayoutEvent;
        int iHashCode3 = (iHashCode2 + (jediTripeEvent == null ? 0 : jediTripeEvent.hashCode())) * 31;
        JediUnitEvent jediUnitEvent = this.dismissStickerHintText;
        int iHashCode4 = (iHashCode3 + (jediUnitEvent == null ? 0 : jediUnitEvent.hashCode())) * 31;
        JediTripeEvent<Float, Float, Float> jediTripeEvent2 = this.commentStickerLayoutEvent;
        int iHashCode5 = (iHashCode4 + (jediTripeEvent2 == null ? 0 : jediTripeEvent2.hashCode())) * 31;
        Integer num = this.textStickerVisibility;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.updateTextStickerTime;
        int iHashCode7 = (iHashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31;
        JediUnitEvent jediUnitEvent2 = this.cancelPinState;
        int iHashCode8 = (iHashCode7 + (jediUnitEvent2 == null ? 0 : jediUnitEvent2.hashCode())) * 31;
        JediUnitEvent jediUnitEvent3 = this.restoreReadTextEvent;
        int iHashCode9 = (iHashCode8 + (jediUnitEvent3 == null ? 0 : jediUnitEvent3.hashCode())) * 31;
        JediUnitEvent jediUnitEvent4 = this.removeInteractCache;
        int iHashCode10 = (iHashCode9 + (jediUnitEvent4 == null ? 0 : jediUnitEvent4.hashCode())) * 31;
        JediUnitEvent jediUnitEvent5 = this.reloadTextStickers;
        int iHashCode11 = (iHashCode10 + (jediUnitEvent5 == null ? 0 : jediUnitEvent5.hashCode())) * 31;
        JediUnitEvent jediUnitEvent6 = this.hideInteractionHelpBox;
        int iHashCode12 = (iHashCode11 + (jediUnitEvent6 == null ? 0 : jediUnitEvent6.hashCode())) * 31;
        JediUnitEvent jediUnitEvent7 = this.showTextSticker;
        int iHashCode13 = (iHashCode12 + (jediUnitEvent7 == null ? 0 : jediUnitEvent7.hashCode())) * 31;
        JediUnitEvent jediUnitEvent8 = this.clearStickers;
        int iHashCode14 = (iHashCode13 + (jediUnitEvent8 == null ? 0 : jediUnitEvent8.hashCode())) * 31;
        JediBooleanEvent jediBooleanEvent = this.clearInfoStickers;
        int iHashCode15 = (iHashCode14 + (jediBooleanEvent == null ? 0 : jediBooleanEvent.hashCode())) * 31;
        C693630R2o<Function0<Unit>> c693630R2o = this.saveStickerBeforeChangingMode;
        int iHashCode16 = (iHashCode15 + (c693630R2o == null ? 0 : c693630R2o.hashCode())) * 31;
        JediPairEvent<Object, Integer> jediPairEvent2 = this.updateTextStickerDuration;
        int iHashCode17 = (iHashCode16 + (jediPairEvent2 == null ? 0 : jediPairEvent2.hashCode())) * 31;
        JediPairEvent<Object, String> jediPairEvent3 = this.addOrUpdateTextSticker;
        return iHashCode17 + (jediPairEvent3 != null ? jediPairEvent3.hashCode() : 0);
    }

    public String toString() {
        return "EditStickerState(ui=" + this.ui + ", voteTextAnimEvent=" + this.voteTextAnimEvent + ", voteTextLayoutEvent=" + this.voteTextLayoutEvent + ", dismissStickerHintText=" + this.dismissStickerHintText + ", commentStickerLayoutEvent=" + this.commentStickerLayoutEvent + ", textStickerVisibility=" + this.textStickerVisibility + ", updateTextStickerTime=" + this.updateTextStickerTime + ", cancelPinState=" + this.cancelPinState + ", restoreReadTextEvent=" + this.restoreReadTextEvent + ", removeInteractCache=" + this.removeInteractCache + ", reloadTextStickers=" + this.reloadTextStickers + ", hideInteractionHelpBox=" + this.hideInteractionHelpBox + ", showTextSticker=" + this.showTextSticker + ", clearStickers=" + this.clearStickers + ", clearInfoStickers=" + this.clearInfoStickers + ", saveStickerBeforeChangingMode=" + this.saveStickerBeforeChangingMode + ", updateTextStickerDuration=" + this.updateTextStickerDuration + ", addOrUpdateTextSticker=" + this.addOrUpdateTextSticker + ')';
    }

    public final JediPairEvent<Object, String> getAddOrUpdateTextSticker() {
        return this.addOrUpdateTextSticker;
    }

    public final JediUnitEvent getCancelPinState() {
        return this.cancelPinState;
    }

    public final JediBooleanEvent getClearInfoStickers() {
        return this.clearInfoStickers;
    }

    public final JediUnitEvent getClearStickers() {
        return this.clearStickers;
    }

    public final JediTripeEvent<Float, Float, Float> getCommentStickerLayoutEvent() {
        return this.commentStickerLayoutEvent;
    }

    public final JediUnitEvent getDismissStickerHintText() {
        return this.dismissStickerHintText;
    }

    public final JediUnitEvent getHideInteractionHelpBox() {
        return this.hideInteractionHelpBox;
    }

    public final JediUnitEvent getReloadTextStickers() {
        return this.reloadTextStickers;
    }

    public final JediUnitEvent getRemoveInteractCache() {
        return this.removeInteractCache;
    }

    public final JediUnitEvent getRestoreReadTextEvent() {
        return this.restoreReadTextEvent;
    }

    public final C693630R2o<Function0<Unit>> getSaveStickerBeforeChangingMode() {
        return this.saveStickerBeforeChangingMode;
    }

    public final JediUnitEvent getShowTextSticker() {
        return this.showTextSticker;
    }

    public final Integer getTextStickerVisibility() {
        return this.textStickerVisibility;
    }

    @Override // com.bytedance.ui_component.UiState
    public UI getUi() {
        return this.ui;
    }

    public final JediPairEvent<Object, Integer> getUpdateTextStickerDuration() {
        return this.updateTextStickerDuration;
    }

    public final Integer getUpdateTextStickerTime() {
        return this.updateTextStickerTime;
    }

    public final JediPairEvent<Float, Long> getVoteTextAnimEvent() {
        return this.voteTextAnimEvent;
    }

    public final JediTripeEvent<Float, Float, Float> getVoteTextLayoutEvent() {
        return this.voteTextLayoutEvent;
    }

    public EditStickerState() {
        this(new C693740R2z(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public EditStickerState(UI ui, JediPairEvent<Float, Long> jediPairEvent, JediTripeEvent<Float, Float, Float> jediTripeEvent, JediUnitEvent jediUnitEvent, JediTripeEvent<Float, Float, Float> jediTripeEvent2, Integer num, Integer num2, JediUnitEvent jediUnitEvent2, JediUnitEvent jediUnitEvent3, JediUnitEvent jediUnitEvent4, JediUnitEvent jediUnitEvent5, JediUnitEvent jediUnitEvent6, JediUnitEvent jediUnitEvent7, JediUnitEvent jediUnitEvent8, JediBooleanEvent jediBooleanEvent, C693630R2o<? extends Function0<Unit>> c693630R2o, JediPairEvent<Object, Integer> jediPairEvent2, JediPairEvent<Object, String> jediPairEvent3) {
        super(ui);
        Intrinsics.checkNotNullParameter(ui, "ui");
        this.ui = ui;
        this.voteTextAnimEvent = jediPairEvent;
        this.voteTextLayoutEvent = jediTripeEvent;
        this.dismissStickerHintText = jediUnitEvent;
        this.commentStickerLayoutEvent = jediTripeEvent2;
        this.textStickerVisibility = num;
        this.updateTextStickerTime = num2;
        this.cancelPinState = jediUnitEvent2;
        this.restoreReadTextEvent = jediUnitEvent3;
        this.removeInteractCache = jediUnitEvent4;
        this.reloadTextStickers = jediUnitEvent5;
        this.hideInteractionHelpBox = jediUnitEvent6;
        this.showTextSticker = jediUnitEvent7;
        this.clearStickers = jediUnitEvent8;
        this.clearInfoStickers = jediBooleanEvent;
        this.saveStickerBeforeChangingMode = c693630R2o;
        this.updateTextStickerDuration = jediPairEvent2;
        this.addOrUpdateTextSticker = jediPairEvent3;
    }
}
