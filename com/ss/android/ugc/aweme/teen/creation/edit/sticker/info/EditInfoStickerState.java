package com.ss.android.ugc.aweme.teen.creation.edit.sticker.info;

import X.C693630R2o;
import X.C693740R2z;
import com.bytedance.jedi.arch.JediIntEvent;
import com.bytedance.jedi.arch.JediPairEvent;
import com.bytedance.jedi.arch.JediTripeEvent;
import com.bytedance.jedi.arch.JediUnitEvent;
import com.bytedance.ui_component.UI;
import com.bytedance.ui_component.UiState;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class EditInfoStickerState extends UiState {
    public final C693630R2o<StickerItemModel> clickStickerItemEvent;
    public final C693630R2o<StickerItemModel> editStickerItemEvent;
    public final JediPairEvent<Float, Long> editViewAnimEvent;
    public final JediTripeEvent<Float, Float, Float> editViewLayoutEvent;
    public final C693630R2o<StickerItemModel> effectStickerDoubleClickEvent;
    public final JediUnitEvent hideHelpBoxEvent;
    public final C693630R2o<Boolean> rearrangeStickerLayerEvent;
    public final C693630R2o<StickerItemModel> removeStickerItemEvent;
    public final JediPairEvent<Integer, Integer> resetVideoLengthEvent;
    public final UI ui;
    public final JediIntEvent updateVideoLengthEvent;
    public final Float viewAlpha;

    public final EditInfoStickerState copy(UI ui, JediUnitEvent jediUnitEvent, JediPairEvent<Integer, Integer> jediPairEvent, JediIntEvent jediIntEvent, C693630R2o<? extends StickerItemModel> c693630R2o, C693630R2o<? extends StickerItemModel> c693630R2o2, C693630R2o<? extends StickerItemModel> c693630R2o3, C693630R2o<? extends StickerItemModel> c693630R2o4, JediPairEvent<Float, Long> jediPairEvent2, JediTripeEvent<Float, Float, Float> jediTripeEvent, Float f, C693630R2o<Boolean> c693630R2o5) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        return new EditInfoStickerState(ui, jediUnitEvent, jediPairEvent, jediIntEvent, c693630R2o, c693630R2o2, c693630R2o3, c693630R2o4, jediPairEvent2, jediTripeEvent, f, c693630R2o5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EditInfoStickerState)) {
            return false;
        }
        EditInfoStickerState editInfoStickerState = (EditInfoStickerState) obj;
        return Intrinsics.areEqual(this.ui, editInfoStickerState.ui) && Intrinsics.areEqual(this.hideHelpBoxEvent, editInfoStickerState.hideHelpBoxEvent) && Intrinsics.areEqual(this.resetVideoLengthEvent, editInfoStickerState.resetVideoLengthEvent) && Intrinsics.areEqual(this.updateVideoLengthEvent, editInfoStickerState.updateVideoLengthEvent) && Intrinsics.areEqual(this.clickStickerItemEvent, editInfoStickerState.clickStickerItemEvent) && Intrinsics.areEqual(this.editStickerItemEvent, editInfoStickerState.editStickerItemEvent) && Intrinsics.areEqual(this.effectStickerDoubleClickEvent, editInfoStickerState.effectStickerDoubleClickEvent) && Intrinsics.areEqual(this.removeStickerItemEvent, editInfoStickerState.removeStickerItemEvent) && Intrinsics.areEqual(this.editViewAnimEvent, editInfoStickerState.editViewAnimEvent) && Intrinsics.areEqual(this.editViewLayoutEvent, editInfoStickerState.editViewLayoutEvent) && Intrinsics.areEqual((Object) this.viewAlpha, (Object) editInfoStickerState.viewAlpha) && Intrinsics.areEqual(this.rearrangeStickerLayerEvent, editInfoStickerState.rearrangeStickerLayerEvent);
    }

    public int hashCode() {
        int iHashCode = this.ui.hashCode() * 31;
        JediUnitEvent jediUnitEvent = this.hideHelpBoxEvent;
        int iHashCode2 = (iHashCode + (jediUnitEvent == null ? 0 : jediUnitEvent.hashCode())) * 31;
        JediPairEvent<Integer, Integer> jediPairEvent = this.resetVideoLengthEvent;
        int iHashCode3 = (iHashCode2 + (jediPairEvent == null ? 0 : jediPairEvent.hashCode())) * 31;
        JediIntEvent jediIntEvent = this.updateVideoLengthEvent;
        int iHashCode4 = (iHashCode3 + (jediIntEvent == null ? 0 : jediIntEvent.hashCode())) * 31;
        C693630R2o<StickerItemModel> c693630R2o = this.clickStickerItemEvent;
        int iHashCode5 = (iHashCode4 + (c693630R2o == null ? 0 : c693630R2o.hashCode())) * 31;
        C693630R2o<StickerItemModel> c693630R2o2 = this.editStickerItemEvent;
        int iHashCode6 = (iHashCode5 + (c693630R2o2 == null ? 0 : c693630R2o2.hashCode())) * 31;
        C693630R2o<StickerItemModel> c693630R2o3 = this.effectStickerDoubleClickEvent;
        int iHashCode7 = (iHashCode6 + (c693630R2o3 == null ? 0 : c693630R2o3.hashCode())) * 31;
        C693630R2o<StickerItemModel> c693630R2o4 = this.removeStickerItemEvent;
        int iHashCode8 = (iHashCode7 + (c693630R2o4 == null ? 0 : c693630R2o4.hashCode())) * 31;
        JediPairEvent<Float, Long> jediPairEvent2 = this.editViewAnimEvent;
        int iHashCode9 = (iHashCode8 + (jediPairEvent2 == null ? 0 : jediPairEvent2.hashCode())) * 31;
        JediTripeEvent<Float, Float, Float> jediTripeEvent = this.editViewLayoutEvent;
        int iHashCode10 = (iHashCode9 + (jediTripeEvent == null ? 0 : jediTripeEvent.hashCode())) * 31;
        Float f = this.viewAlpha;
        int iHashCode11 = (iHashCode10 + (f == null ? 0 : f.hashCode())) * 31;
        C693630R2o<Boolean> c693630R2o5 = this.rearrangeStickerLayerEvent;
        return iHashCode11 + (c693630R2o5 != null ? c693630R2o5.hashCode() : 0);
    }

    public String toString() {
        return "EditInfoStickerState(ui=" + this.ui + ", hideHelpBoxEvent=" + this.hideHelpBoxEvent + ", resetVideoLengthEvent=" + this.resetVideoLengthEvent + ", updateVideoLengthEvent=" + this.updateVideoLengthEvent + ", clickStickerItemEvent=" + this.clickStickerItemEvent + ", editStickerItemEvent=" + this.editStickerItemEvent + ", effectStickerDoubleClickEvent=" + this.effectStickerDoubleClickEvent + ", removeStickerItemEvent=" + this.removeStickerItemEvent + ", editViewAnimEvent=" + this.editViewAnimEvent + ", editViewLayoutEvent=" + this.editViewLayoutEvent + ", viewAlpha=" + this.viewAlpha + ", rearrangeStickerLayerEvent=" + this.rearrangeStickerLayerEvent + ')';
    }

    public final C693630R2o<StickerItemModel> getClickStickerItemEvent() {
        return this.clickStickerItemEvent;
    }

    public final C693630R2o<StickerItemModel> getEditStickerItemEvent() {
        return this.editStickerItemEvent;
    }

    public final JediPairEvent<Float, Long> getEditViewAnimEvent() {
        return this.editViewAnimEvent;
    }

    public final JediTripeEvent<Float, Float, Float> getEditViewLayoutEvent() {
        return this.editViewLayoutEvent;
    }

    public final C693630R2o<StickerItemModel> getEffectStickerDoubleClickEvent() {
        return this.effectStickerDoubleClickEvent;
    }

    public final JediUnitEvent getHideHelpBoxEvent() {
        return this.hideHelpBoxEvent;
    }

    public final C693630R2o<Boolean> getRearrangeStickerLayerEvent() {
        return this.rearrangeStickerLayerEvent;
    }

    public final C693630R2o<StickerItemModel> getRemoveStickerItemEvent() {
        return this.removeStickerItemEvent;
    }

    public final JediPairEvent<Integer, Integer> getResetVideoLengthEvent() {
        return this.resetVideoLengthEvent;
    }

    @Override // com.bytedance.ui_component.UiState
    public UI getUi() {
        return this.ui;
    }

    public final JediIntEvent getUpdateVideoLengthEvent() {
        return this.updateVideoLengthEvent;
    }

    public final Float getViewAlpha() {
        return this.viewAlpha;
    }

    public EditInfoStickerState() {
        this(new C693740R2z(), null, null, null, null, null, null, null, null, null, null, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public EditInfoStickerState(UI ui, JediUnitEvent jediUnitEvent, JediPairEvent<Integer, Integer> jediPairEvent, JediIntEvent jediIntEvent, C693630R2o<? extends StickerItemModel> c693630R2o, C693630R2o<? extends StickerItemModel> c693630R2o2, C693630R2o<? extends StickerItemModel> c693630R2o3, C693630R2o<? extends StickerItemModel> c693630R2o4, JediPairEvent<Float, Long> jediPairEvent2, JediTripeEvent<Float, Float, Float> jediTripeEvent, Float f, C693630R2o<Boolean> c693630R2o5) {
        super(ui);
        Intrinsics.checkNotNullParameter(ui, "ui");
        this.ui = ui;
        this.hideHelpBoxEvent = jediUnitEvent;
        this.resetVideoLengthEvent = jediPairEvent;
        this.updateVideoLengthEvent = jediIntEvent;
        this.clickStickerItemEvent = c693630R2o;
        this.editStickerItemEvent = c693630R2o2;
        this.effectStickerDoubleClickEvent = c693630R2o3;
        this.removeStickerItemEvent = c693630R2o4;
        this.editViewAnimEvent = jediPairEvent2;
        this.editViewLayoutEvent = jediTripeEvent;
        this.viewAlpha = f;
        this.rearrangeStickerLayerEvent = c693630R2o5;
    }
}
