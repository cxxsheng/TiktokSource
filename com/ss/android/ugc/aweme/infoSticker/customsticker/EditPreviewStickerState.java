package com.ss.android.ugc.aweme.infoSticker.customsticker;

import com.bytedance.jedi.arch.JediPairEvent;
import com.bytedance.jedi.arch.JediTripeEvent;
import com.bytedance.jedi.arch.JediUnitEvent;
import com.bytedance.jedi.arch.State;
import com.ss.android.ugc.aweme.infoSticker.customsticker.api.CutoutData;
import com.ss.android.ugc.aweme.infoSticker.customsticker.api.CutoutDataV2;
import com.ss.android.ugc.aweme.infoSticker.customsticker.api.CutoutException;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class EditPreviewStickerState implements State {
    public final JediUnitEvent cancel;
    public final JediPairEvent<Integer, Integer> compressBitmapEvent;
    public final JediUnitEvent compressOriginalImageFailed;
    public final JediTripeEvent<String, Integer, Integer> compressOriginalImageSuccess;
    public final CutoutData cutoutData;
    public final CutoutDataV2 cutoutDataV2;
    public final CutoutException cutoutError;
    public final JediUnitEvent finishCutoutSticker;
    public final MediaModel mediaModel;
    public final JediUnitEvent selectImage;
    public final JediUnitEvent startCutoutSticker;
    public final JediUnitEvent useSticker;

    public final EditPreviewStickerState copy(JediUnitEvent jediUnitEvent, JediUnitEvent jediUnitEvent2, JediUnitEvent jediUnitEvent3, JediUnitEvent jediUnitEvent4, MediaModel mediaModel, CutoutException cutoutException, JediUnitEvent jediUnitEvent5, CutoutData cutoutData, CutoutDataV2 cutoutDataV2, JediPairEvent<Integer, Integer> jediPairEvent, JediTripeEvent<String, Integer, Integer> jediTripeEvent, JediUnitEvent jediUnitEvent6) {
        return new EditPreviewStickerState(jediUnitEvent, jediUnitEvent2, jediUnitEvent3, jediUnitEvent4, mediaModel, cutoutException, jediUnitEvent5, cutoutData, cutoutDataV2, jediPairEvent, jediTripeEvent, jediUnitEvent6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EditPreviewStickerState)) {
            return false;
        }
        EditPreviewStickerState editPreviewStickerState = (EditPreviewStickerState) obj;
        return Intrinsics.areEqual(this.selectImage, editPreviewStickerState.selectImage) && Intrinsics.areEqual(this.useSticker, editPreviewStickerState.useSticker) && Intrinsics.areEqual(this.startCutoutSticker, editPreviewStickerState.startCutoutSticker) && Intrinsics.areEqual(this.finishCutoutSticker, editPreviewStickerState.finishCutoutSticker) && Intrinsics.areEqual(this.mediaModel, editPreviewStickerState.mediaModel) && Intrinsics.areEqual(this.cutoutError, editPreviewStickerState.cutoutError) && Intrinsics.areEqual(this.cancel, editPreviewStickerState.cancel) && Intrinsics.areEqual(this.cutoutData, editPreviewStickerState.cutoutData) && Intrinsics.areEqual(this.cutoutDataV2, editPreviewStickerState.cutoutDataV2) && Intrinsics.areEqual(this.compressBitmapEvent, editPreviewStickerState.compressBitmapEvent) && Intrinsics.areEqual(this.compressOriginalImageSuccess, editPreviewStickerState.compressOriginalImageSuccess) && Intrinsics.areEqual(this.compressOriginalImageFailed, editPreviewStickerState.compressOriginalImageFailed);
    }

    public int hashCode() {
        JediUnitEvent jediUnitEvent = this.selectImage;
        int iHashCode = (jediUnitEvent == null ? 0 : jediUnitEvent.hashCode()) * 31;
        JediUnitEvent jediUnitEvent2 = this.useSticker;
        int iHashCode2 = (iHashCode + (jediUnitEvent2 == null ? 0 : jediUnitEvent2.hashCode())) * 31;
        JediUnitEvent jediUnitEvent3 = this.startCutoutSticker;
        int iHashCode3 = (iHashCode2 + (jediUnitEvent3 == null ? 0 : jediUnitEvent3.hashCode())) * 31;
        JediUnitEvent jediUnitEvent4 = this.finishCutoutSticker;
        int iHashCode4 = (iHashCode3 + (jediUnitEvent4 == null ? 0 : jediUnitEvent4.hashCode())) * 31;
        MediaModel mediaModel = this.mediaModel;
        int iHashCode5 = (iHashCode4 + (mediaModel == null ? 0 : mediaModel.hashCode())) * 31;
        CutoutException cutoutException = this.cutoutError;
        int iHashCode6 = (iHashCode5 + (cutoutException == null ? 0 : cutoutException.hashCode())) * 31;
        JediUnitEvent jediUnitEvent5 = this.cancel;
        int iHashCode7 = (iHashCode6 + (jediUnitEvent5 == null ? 0 : jediUnitEvent5.hashCode())) * 31;
        CutoutData cutoutData = this.cutoutData;
        int iHashCode8 = (iHashCode7 + (cutoutData == null ? 0 : cutoutData.hashCode())) * 31;
        CutoutDataV2 cutoutDataV2 = this.cutoutDataV2;
        int iHashCode9 = (iHashCode8 + (cutoutDataV2 == null ? 0 : cutoutDataV2.hashCode())) * 31;
        JediPairEvent<Integer, Integer> jediPairEvent = this.compressBitmapEvent;
        int iHashCode10 = (iHashCode9 + (jediPairEvent == null ? 0 : jediPairEvent.hashCode())) * 31;
        JediTripeEvent<String, Integer, Integer> jediTripeEvent = this.compressOriginalImageSuccess;
        int iHashCode11 = (iHashCode10 + (jediTripeEvent == null ? 0 : jediTripeEvent.hashCode())) * 31;
        JediUnitEvent jediUnitEvent6 = this.compressOriginalImageFailed;
        return iHashCode11 + (jediUnitEvent6 != null ? jediUnitEvent6.hashCode() : 0);
    }

    public String toString() {
        return "EditPreviewStickerState(selectImage=" + this.selectImage + ", useSticker=" + this.useSticker + ", startCutoutSticker=" + this.startCutoutSticker + ", finishCutoutSticker=" + this.finishCutoutSticker + ", mediaModel=" + this.mediaModel + ", cutoutError=" + this.cutoutError + ", cancel=" + this.cancel + ", cutoutData=" + this.cutoutData + ", cutoutDataV2=" + this.cutoutDataV2 + ", compressBitmapEvent=" + this.compressBitmapEvent + ", compressOriginalImageSuccess=" + this.compressOriginalImageSuccess + ", compressOriginalImageFailed=" + this.compressOriginalImageFailed + ')';
    }

    public final JediUnitEvent getCancel() {
        return this.cancel;
    }

    public final JediPairEvent<Integer, Integer> getCompressBitmapEvent() {
        return this.compressBitmapEvent;
    }

    public final JediUnitEvent getCompressOriginalImageFailed() {
        return this.compressOriginalImageFailed;
    }

    public final JediTripeEvent<String, Integer, Integer> getCompressOriginalImageSuccess() {
        return this.compressOriginalImageSuccess;
    }

    public final CutoutData getCutoutData() {
        return this.cutoutData;
    }

    public final CutoutDataV2 getCutoutDataV2() {
        return this.cutoutDataV2;
    }

    public final CutoutException getCutoutError() {
        return this.cutoutError;
    }

    public final JediUnitEvent getFinishCutoutSticker() {
        return this.finishCutoutSticker;
    }

    public final MediaModel getMediaModel() {
        return this.mediaModel;
    }

    public final JediUnitEvent getSelectImage() {
        return this.selectImage;
    }

    public final JediUnitEvent getStartCutoutSticker() {
        return this.startCutoutSticker;
    }

    public final JediUnitEvent getUseSticker() {
        return this.useSticker;
    }

    public EditPreviewStickerState() {
        this(null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public EditPreviewStickerState(JediUnitEvent jediUnitEvent, JediUnitEvent jediUnitEvent2, JediUnitEvent jediUnitEvent3, JediUnitEvent jediUnitEvent4, MediaModel mediaModel, CutoutException cutoutException, JediUnitEvent jediUnitEvent5, CutoutData cutoutData, CutoutDataV2 cutoutDataV2, JediPairEvent<Integer, Integer> jediPairEvent, JediTripeEvent<String, Integer, Integer> jediTripeEvent, JediUnitEvent jediUnitEvent6) {
        this.selectImage = jediUnitEvent;
        this.useSticker = jediUnitEvent2;
        this.startCutoutSticker = jediUnitEvent3;
        this.finishCutoutSticker = jediUnitEvent4;
        this.mediaModel = mediaModel;
        this.cutoutError = cutoutException;
        this.cancel = jediUnitEvent5;
        this.cutoutData = cutoutData;
        this.cutoutDataV2 = cutoutDataV2;
        this.compressBitmapEvent = jediPairEvent;
        this.compressOriginalImageSuccess = jediTripeEvent;
        this.compressOriginalImageFailed = jediUnitEvent6;
    }
}
