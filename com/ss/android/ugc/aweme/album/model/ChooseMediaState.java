package com.ss.android.ugc.aweme.album.model;

import X.C0QM5;
import X.C0QNM;
import X.C0QNN;
import X.C526060KdN;
import com.bytedance.jedi.arch.JediBooleanEvent;
import com.bytedance.jedi.arch.JediUnitEvent;
import com.bytedance.jedi.arch.State;
import com.ss.android.ugc.aweme.album.model.OpenedChooseMediaPageState;
import com.ss.android.ugc.aweme.album.model.PermissionState;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ChooseMediaState implements State {
    public final C526060KdN allMediaList;
    public final MediaState changeLivePhotoState;
    public final SlotLivePhotoState changeSlotLivePhotoState;
    public final MediaState editMediaModelState;
    public final FirstFrameState firstFrameState;
    public final JediBooleanEvent mixVideoSelectState;
    public final OpenedChooseMediaPageState openedChooseMediaPage;
    public final JediBooleanEvent originPicState;
    public final PermissionState permissionState;
    public final C526060KdN photoMediaList;
    public final MediaState previewDockerAddMediaState;
    public final MediaState previewDockerDelMediaState;
    public final MediaListState previewDockerDelMultipleMediaState;
    public final MediaListState previewDockerInitMediaList;
    public final PreviewDockerState previewDockerState;
    public final PreviewSwapState previewDockerSwapState;
    public final MediaState previewMediaState;
    public final JediUnitEvent previewNextBtnClickState;
    public final C0QNM previewNextBtnMediaState;
    public final PreviewNextBtnState previewNextBtnState;
    public final JediUnitEvent previewNoteBtnClickState;
    public final C0QNN previewNoteBtnMediaState;
    public final JediUnitEvent previewSmartBtnClickState;
    public final C0QNN previewSmartBtnMediaState;
    public final PreviewSmartBtnState previewSmartBtnState;
    public final PreviewSwapState previewSwapState;
    public final MediaState selectMediaState;
    public final JediBooleanEvent showDialogState;
    public final MediaState unSelectMediaState;
    public final MediaListState unSelectMultipleMediaState;
    public final C526060KdN videoMediaList;

    public ChooseMediaState() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, UserPublishActiveness.INVALID_VALUE, null);
    }

    public final ChooseMediaState copy(MediaState selectMediaState, MediaState unSelectMediaState, MediaState previewMediaState, MediaState changeLivePhotoState, SlotLivePhotoState changeSlotLivePhotoState, OpenedChooseMediaPageState openedChooseMediaPage, C526060KdN photoMediaList, C526060KdN videoMediaList, C526060KdN allMediaList, PreviewNextBtnState previewNextBtnState, JediUnitEvent jediUnitEvent, C0QNM previewNextBtnMediaState, PreviewDockerState previewDockerState, MediaListState previewDockerInitMediaList, MediaState previewDockerAddMediaState, MediaState previewDockerDelMediaState, PreviewSwapState previewDockerSwapState, PreviewSwapState previewSwapState, PreviewSmartBtnState previewSmartBtnState, JediUnitEvent jediUnitEvent2, JediBooleanEvent mixVideoSelectState, C0QNN previewSmartBtnMediaState, PermissionState permissionState, FirstFrameState firstFrameState, JediBooleanEvent showDialogState, C0QNN previewNoteBtnMediaState, JediUnitEvent jediUnitEvent3, MediaListState unSelectMultipleMediaState, MediaListState previewDockerDelMultipleMediaState, MediaState editMediaModelState, JediBooleanEvent originPicState) {
        Intrinsics.checkNotNullParameter(selectMediaState, "selectMediaState");
        Intrinsics.checkNotNullParameter(unSelectMediaState, "unSelectMediaState");
        Intrinsics.checkNotNullParameter(previewMediaState, "previewMediaState");
        Intrinsics.checkNotNullParameter(changeLivePhotoState, "changeLivePhotoState");
        Intrinsics.checkNotNullParameter(changeSlotLivePhotoState, "changeSlotLivePhotoState");
        Intrinsics.checkNotNullParameter(openedChooseMediaPage, "openedChooseMediaPage");
        Intrinsics.checkNotNullParameter(photoMediaList, "photoMediaList");
        Intrinsics.checkNotNullParameter(videoMediaList, "videoMediaList");
        Intrinsics.checkNotNullParameter(allMediaList, "allMediaList");
        Intrinsics.checkNotNullParameter(previewNextBtnState, "previewNextBtnState");
        Intrinsics.checkNotNullParameter(previewNextBtnMediaState, "previewNextBtnMediaState");
        Intrinsics.checkNotNullParameter(previewDockerState, "previewDockerState");
        Intrinsics.checkNotNullParameter(previewDockerInitMediaList, "previewDockerInitMediaList");
        Intrinsics.checkNotNullParameter(previewDockerAddMediaState, "previewDockerAddMediaState");
        Intrinsics.checkNotNullParameter(previewDockerDelMediaState, "previewDockerDelMediaState");
        Intrinsics.checkNotNullParameter(previewDockerSwapState, "previewDockerSwapState");
        Intrinsics.checkNotNullParameter(previewSwapState, "previewSwapState");
        Intrinsics.checkNotNullParameter(previewSmartBtnState, "previewSmartBtnState");
        Intrinsics.checkNotNullParameter(mixVideoSelectState, "mixVideoSelectState");
        Intrinsics.checkNotNullParameter(previewSmartBtnMediaState, "previewSmartBtnMediaState");
        Intrinsics.checkNotNullParameter(permissionState, "permissionState");
        Intrinsics.checkNotNullParameter(firstFrameState, "firstFrameState");
        Intrinsics.checkNotNullParameter(showDialogState, "showDialogState");
        Intrinsics.checkNotNullParameter(previewNoteBtnMediaState, "previewNoteBtnMediaState");
        Intrinsics.checkNotNullParameter(unSelectMultipleMediaState, "unSelectMultipleMediaState");
        Intrinsics.checkNotNullParameter(previewDockerDelMultipleMediaState, "previewDockerDelMultipleMediaState");
        Intrinsics.checkNotNullParameter(editMediaModelState, "editMediaModelState");
        Intrinsics.checkNotNullParameter(originPicState, "originPicState");
        return new ChooseMediaState(selectMediaState, unSelectMediaState, previewMediaState, changeLivePhotoState, changeSlotLivePhotoState, openedChooseMediaPage, photoMediaList, videoMediaList, allMediaList, previewNextBtnState, jediUnitEvent, previewNextBtnMediaState, previewDockerState, previewDockerInitMediaList, previewDockerAddMediaState, previewDockerDelMediaState, previewDockerSwapState, previewSwapState, previewSmartBtnState, jediUnitEvent2, mixVideoSelectState, previewSmartBtnMediaState, permissionState, firstFrameState, showDialogState, previewNoteBtnMediaState, jediUnitEvent3, unSelectMultipleMediaState, previewDockerDelMultipleMediaState, editMediaModelState, originPicState);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChooseMediaState)) {
            return false;
        }
        ChooseMediaState chooseMediaState = (ChooseMediaState) obj;
        return Intrinsics.areEqual(this.selectMediaState, chooseMediaState.selectMediaState) && Intrinsics.areEqual(this.unSelectMediaState, chooseMediaState.unSelectMediaState) && Intrinsics.areEqual(this.previewMediaState, chooseMediaState.previewMediaState) && Intrinsics.areEqual(this.changeLivePhotoState, chooseMediaState.changeLivePhotoState) && Intrinsics.areEqual(this.changeSlotLivePhotoState, chooseMediaState.changeSlotLivePhotoState) && Intrinsics.areEqual(this.openedChooseMediaPage, chooseMediaState.openedChooseMediaPage) && Intrinsics.areEqual(this.photoMediaList, chooseMediaState.photoMediaList) && Intrinsics.areEqual(this.videoMediaList, chooseMediaState.videoMediaList) && Intrinsics.areEqual(this.allMediaList, chooseMediaState.allMediaList) && Intrinsics.areEqual(this.previewNextBtnState, chooseMediaState.previewNextBtnState) && Intrinsics.areEqual(this.previewNextBtnClickState, chooseMediaState.previewNextBtnClickState) && Intrinsics.areEqual(this.previewNextBtnMediaState, chooseMediaState.previewNextBtnMediaState) && Intrinsics.areEqual(this.previewDockerState, chooseMediaState.previewDockerState) && Intrinsics.areEqual(this.previewDockerInitMediaList, chooseMediaState.previewDockerInitMediaList) && Intrinsics.areEqual(this.previewDockerAddMediaState, chooseMediaState.previewDockerAddMediaState) && Intrinsics.areEqual(this.previewDockerDelMediaState, chooseMediaState.previewDockerDelMediaState) && Intrinsics.areEqual(this.previewDockerSwapState, chooseMediaState.previewDockerSwapState) && Intrinsics.areEqual(this.previewSwapState, chooseMediaState.previewSwapState) && Intrinsics.areEqual(this.previewSmartBtnState, chooseMediaState.previewSmartBtnState) && Intrinsics.areEqual(this.previewSmartBtnClickState, chooseMediaState.previewSmartBtnClickState) && Intrinsics.areEqual(this.mixVideoSelectState, chooseMediaState.mixVideoSelectState) && Intrinsics.areEqual(this.previewSmartBtnMediaState, chooseMediaState.previewSmartBtnMediaState) && Intrinsics.areEqual(this.permissionState, chooseMediaState.permissionState) && Intrinsics.areEqual(this.firstFrameState, chooseMediaState.firstFrameState) && Intrinsics.areEqual(this.showDialogState, chooseMediaState.showDialogState) && Intrinsics.areEqual(this.previewNoteBtnMediaState, chooseMediaState.previewNoteBtnMediaState) && Intrinsics.areEqual(this.previewNoteBtnClickState, chooseMediaState.previewNoteBtnClickState) && Intrinsics.areEqual(this.unSelectMultipleMediaState, chooseMediaState.unSelectMultipleMediaState) && Intrinsics.areEqual(this.previewDockerDelMultipleMediaState, chooseMediaState.previewDockerDelMultipleMediaState) && Intrinsics.areEqual(this.editMediaModelState, chooseMediaState.editMediaModelState) && Intrinsics.areEqual(this.originPicState, chooseMediaState.originPicState);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((this.selectMediaState.hashCode() * 31) + this.unSelectMediaState.hashCode()) * 31) + this.previewMediaState.hashCode()) * 31) + this.changeLivePhotoState.hashCode()) * 31) + this.changeSlotLivePhotoState.hashCode()) * 31) + this.openedChooseMediaPage.hashCode()) * 31) + this.photoMediaList.hashCode()) * 31) + this.videoMediaList.hashCode()) * 31) + this.allMediaList.hashCode()) * 31) + this.previewNextBtnState.hashCode()) * 31;
        JediUnitEvent jediUnitEvent = this.previewNextBtnClickState;
        int iHashCode2 = (((((((((((((((((iHashCode + (jediUnitEvent == null ? 0 : jediUnitEvent.hashCode())) * 31) + this.previewNextBtnMediaState.hashCode()) * 31) + this.previewDockerState.hashCode()) * 31) + this.previewDockerInitMediaList.hashCode()) * 31) + this.previewDockerAddMediaState.hashCode()) * 31) + this.previewDockerDelMediaState.hashCode()) * 31) + this.previewDockerSwapState.hashCode()) * 31) + this.previewSwapState.hashCode()) * 31) + this.previewSmartBtnState.hashCode()) * 31;
        JediUnitEvent jediUnitEvent2 = this.previewSmartBtnClickState;
        int iHashCode3 = (((((((((((((iHashCode2 + (jediUnitEvent2 == null ? 0 : jediUnitEvent2.hashCode())) * 31) + this.mixVideoSelectState.hashCode()) * 31) + this.previewSmartBtnMediaState.hashCode()) * 31) + this.permissionState.hashCode()) * 31) + this.firstFrameState.hashCode()) * 31) + this.showDialogState.hashCode()) * 31) + this.previewNoteBtnMediaState.hashCode()) * 31;
        JediUnitEvent jediUnitEvent3 = this.previewNoteBtnClickState;
        return ((((((((iHashCode3 + (jediUnitEvent3 != null ? jediUnitEvent3.hashCode() : 0)) * 31) + this.unSelectMultipleMediaState.hashCode()) * 31) + this.previewDockerDelMultipleMediaState.hashCode()) * 31) + this.editMediaModelState.hashCode()) * 31) + this.originPicState.hashCode();
    }

    public String toString() {
        return "ChooseMediaState(selectMediaState=" + this.selectMediaState + ", unSelectMediaState=" + this.unSelectMediaState + ", previewMediaState=" + this.previewMediaState + ", changeLivePhotoState=" + this.changeLivePhotoState + ", changeSlotLivePhotoState=" + this.changeSlotLivePhotoState + ", openedChooseMediaPage=" + this.openedChooseMediaPage + ", photoMediaList=" + this.photoMediaList + ", videoMediaList=" + this.videoMediaList + ", allMediaList=" + this.allMediaList + ", previewNextBtnState=" + this.previewNextBtnState + ", previewNextBtnClickState=" + this.previewNextBtnClickState + ", previewNextBtnMediaState=" + this.previewNextBtnMediaState + ", previewDockerState=" + this.previewDockerState + ", previewDockerInitMediaList=" + this.previewDockerInitMediaList + ", previewDockerAddMediaState=" + this.previewDockerAddMediaState + ", previewDockerDelMediaState=" + this.previewDockerDelMediaState + ", previewDockerSwapState=" + this.previewDockerSwapState + ", previewSwapState=" + this.previewSwapState + ", previewSmartBtnState=" + this.previewSmartBtnState + ", previewSmartBtnClickState=" + this.previewSmartBtnClickState + ", mixVideoSelectState=" + this.mixVideoSelectState + ", previewSmartBtnMediaState=" + this.previewSmartBtnMediaState + ", permissionState=" + this.permissionState + ", firstFrameState=" + this.firstFrameState + ", showDialogState=" + this.showDialogState + ", previewNoteBtnMediaState=" + this.previewNoteBtnMediaState + ", previewNoteBtnClickState=" + this.previewNoteBtnClickState + ", unSelectMultipleMediaState=" + this.unSelectMultipleMediaState + ", previewDockerDelMultipleMediaState=" + this.previewDockerDelMultipleMediaState + ", editMediaModelState=" + this.editMediaModelState + ", originPicState=" + this.originPicState + ')';
    }

    public final C526060KdN getAllMediaList() {
        return this.allMediaList;
    }

    public final MediaState getChangeLivePhotoState() {
        return this.changeLivePhotoState;
    }

    public final SlotLivePhotoState getChangeSlotLivePhotoState() {
        return this.changeSlotLivePhotoState;
    }

    public final MediaState getEditMediaModelState() {
        return this.editMediaModelState;
    }

    public final FirstFrameState getFirstFrameState() {
        return this.firstFrameState;
    }

    public final JediBooleanEvent getMixVideoSelectState() {
        return this.mixVideoSelectState;
    }

    public final OpenedChooseMediaPageState getOpenedChooseMediaPage() {
        return this.openedChooseMediaPage;
    }

    public final JediBooleanEvent getOriginPicState() {
        return this.originPicState;
    }

    public final PermissionState getPermissionState() {
        return this.permissionState;
    }

    public final C526060KdN getPhotoMediaList() {
        return this.photoMediaList;
    }

    public final MediaState getPreviewDockerAddMediaState() {
        return this.previewDockerAddMediaState;
    }

    public final MediaState getPreviewDockerDelMediaState() {
        return this.previewDockerDelMediaState;
    }

    public final MediaListState getPreviewDockerDelMultipleMediaState() {
        return this.previewDockerDelMultipleMediaState;
    }

    public final MediaListState getPreviewDockerInitMediaList() {
        return this.previewDockerInitMediaList;
    }

    public final PreviewDockerState getPreviewDockerState() {
        return this.previewDockerState;
    }

    public final PreviewSwapState getPreviewDockerSwapState() {
        return this.previewDockerSwapState;
    }

    public final MediaState getPreviewMediaState() {
        return this.previewMediaState;
    }

    public final JediUnitEvent getPreviewNextBtnClickState() {
        return this.previewNextBtnClickState;
    }

    public final C0QNM getPreviewNextBtnMediaState() {
        return this.previewNextBtnMediaState;
    }

    public final PreviewNextBtnState getPreviewNextBtnState() {
        return this.previewNextBtnState;
    }

    public final JediUnitEvent getPreviewNoteBtnClickState() {
        return this.previewNoteBtnClickState;
    }

    public final C0QNN getPreviewNoteBtnMediaState() {
        return this.previewNoteBtnMediaState;
    }

    public final JediUnitEvent getPreviewSmartBtnClickState() {
        return this.previewSmartBtnClickState;
    }

    public final C0QNN getPreviewSmartBtnMediaState() {
        return this.previewSmartBtnMediaState;
    }

    public final PreviewSmartBtnState getPreviewSmartBtnState() {
        return this.previewSmartBtnState;
    }

    public final PreviewSwapState getPreviewSwapState() {
        return this.previewSwapState;
    }

    public final MediaState getSelectMediaState() {
        return this.selectMediaState;
    }

    public final JediBooleanEvent getShowDialogState() {
        return this.showDialogState;
    }

    public final MediaState getUnSelectMediaState() {
        return this.unSelectMediaState;
    }

    public final MediaListState getUnSelectMultipleMediaState() {
        return this.unSelectMultipleMediaState;
    }

    public final C526060KdN getVideoMediaList() {
        return this.videoMediaList;
    }

    public ChooseMediaState(MediaState selectMediaState, MediaState unSelectMediaState, MediaState previewMediaState, MediaState changeLivePhotoState, SlotLivePhotoState changeSlotLivePhotoState, OpenedChooseMediaPageState openedChooseMediaPage, C526060KdN photoMediaList, C526060KdN videoMediaList, C526060KdN allMediaList, PreviewNextBtnState previewNextBtnState, JediUnitEvent jediUnitEvent, C0QNM previewNextBtnMediaState, PreviewDockerState previewDockerState, MediaListState previewDockerInitMediaList, MediaState previewDockerAddMediaState, MediaState previewDockerDelMediaState, PreviewSwapState previewDockerSwapState, PreviewSwapState previewSwapState, PreviewSmartBtnState previewSmartBtnState, JediUnitEvent jediUnitEvent2, JediBooleanEvent mixVideoSelectState, C0QNN previewSmartBtnMediaState, PermissionState permissionState, FirstFrameState firstFrameState, JediBooleanEvent showDialogState, C0QNN previewNoteBtnMediaState, JediUnitEvent jediUnitEvent3, MediaListState unSelectMultipleMediaState, MediaListState previewDockerDelMultipleMediaState, MediaState editMediaModelState, JediBooleanEvent originPicState) {
        Intrinsics.checkNotNullParameter(selectMediaState, "selectMediaState");
        Intrinsics.checkNotNullParameter(unSelectMediaState, "unSelectMediaState");
        Intrinsics.checkNotNullParameter(previewMediaState, "previewMediaState");
        Intrinsics.checkNotNullParameter(changeLivePhotoState, "changeLivePhotoState");
        Intrinsics.checkNotNullParameter(changeSlotLivePhotoState, "changeSlotLivePhotoState");
        Intrinsics.checkNotNullParameter(openedChooseMediaPage, "openedChooseMediaPage");
        Intrinsics.checkNotNullParameter(photoMediaList, "photoMediaList");
        Intrinsics.checkNotNullParameter(videoMediaList, "videoMediaList");
        Intrinsics.checkNotNullParameter(allMediaList, "allMediaList");
        Intrinsics.checkNotNullParameter(previewNextBtnState, "previewNextBtnState");
        Intrinsics.checkNotNullParameter(previewNextBtnMediaState, "previewNextBtnMediaState");
        Intrinsics.checkNotNullParameter(previewDockerState, "previewDockerState");
        Intrinsics.checkNotNullParameter(previewDockerInitMediaList, "previewDockerInitMediaList");
        Intrinsics.checkNotNullParameter(previewDockerAddMediaState, "previewDockerAddMediaState");
        Intrinsics.checkNotNullParameter(previewDockerDelMediaState, "previewDockerDelMediaState");
        Intrinsics.checkNotNullParameter(previewDockerSwapState, "previewDockerSwapState");
        Intrinsics.checkNotNullParameter(previewSwapState, "previewSwapState");
        Intrinsics.checkNotNullParameter(previewSmartBtnState, "previewSmartBtnState");
        Intrinsics.checkNotNullParameter(mixVideoSelectState, "mixVideoSelectState");
        Intrinsics.checkNotNullParameter(previewSmartBtnMediaState, "previewSmartBtnMediaState");
        Intrinsics.checkNotNullParameter(permissionState, "permissionState");
        Intrinsics.checkNotNullParameter(firstFrameState, "firstFrameState");
        Intrinsics.checkNotNullParameter(showDialogState, "showDialogState");
        Intrinsics.checkNotNullParameter(previewNoteBtnMediaState, "previewNoteBtnMediaState");
        Intrinsics.checkNotNullParameter(unSelectMultipleMediaState, "unSelectMultipleMediaState");
        Intrinsics.checkNotNullParameter(previewDockerDelMultipleMediaState, "previewDockerDelMultipleMediaState");
        Intrinsics.checkNotNullParameter(editMediaModelState, "editMediaModelState");
        Intrinsics.checkNotNullParameter(originPicState, "originPicState");
        this.selectMediaState = selectMediaState;
        this.unSelectMediaState = unSelectMediaState;
        this.previewMediaState = previewMediaState;
        this.changeLivePhotoState = changeLivePhotoState;
        this.changeSlotLivePhotoState = changeSlotLivePhotoState;
        this.openedChooseMediaPage = openedChooseMediaPage;
        this.photoMediaList = photoMediaList;
        this.videoMediaList = videoMediaList;
        this.allMediaList = allMediaList;
        this.previewNextBtnState = previewNextBtnState;
        this.previewNextBtnClickState = jediUnitEvent;
        this.previewNextBtnMediaState = previewNextBtnMediaState;
        this.previewDockerState = previewDockerState;
        this.previewDockerInitMediaList = previewDockerInitMediaList;
        this.previewDockerAddMediaState = previewDockerAddMediaState;
        this.previewDockerDelMediaState = previewDockerDelMediaState;
        this.previewDockerSwapState = previewDockerSwapState;
        this.previewSwapState = previewSwapState;
        this.previewSmartBtnState = previewSmartBtnState;
        this.previewSmartBtnClickState = jediUnitEvent2;
        this.mixVideoSelectState = mixVideoSelectState;
        this.previewSmartBtnMediaState = previewSmartBtnMediaState;
        this.permissionState = permissionState;
        this.firstFrameState = firstFrameState;
        this.showDialogState = showDialogState;
        this.previewNoteBtnMediaState = previewNoteBtnMediaState;
        this.previewNoteBtnClickState = jediUnitEvent3;
        this.unSelectMultipleMediaState = unSelectMultipleMediaState;
        this.previewDockerDelMultipleMediaState = previewDockerDelMultipleMediaState;
        this.editMediaModelState = editMediaModelState;
        this.originPicState = originPicState;
    }

    public ChooseMediaState(MediaState mediaState, MediaState mediaState2, MediaState mediaState3, MediaState mediaState4, SlotLivePhotoState slotLivePhotoState, OpenedChooseMediaPageState openedChooseMediaPageState, C526060KdN c526060KdN, C526060KdN c526060KdN2, C526060KdN c526060KdN3, PreviewNextBtnState previewNextBtnState, JediUnitEvent jediUnitEvent, C0QNM c0qnm, PreviewDockerState previewDockerState, MediaListState mediaListState, MediaState mediaState5, MediaState mediaState6, PreviewSwapState previewSwapState, PreviewSwapState previewSwapState2, PreviewSmartBtnState previewSmartBtnState, JediUnitEvent jediUnitEvent2, JediBooleanEvent jediBooleanEvent, C0QNN c0qnn, PermissionState permissionState, FirstFrameState firstFrameState, JediBooleanEvent jediBooleanEvent2, C0QNN c0qnn2, JediUnitEvent jediUnitEvent3, MediaListState mediaListState2, MediaListState mediaListState3, MediaState mediaState7, JediBooleanEvent jediBooleanEvent3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        boolean z;
        JediUnitEvent jediUnitEvent4;
        JediBooleanEvent jediBooleanEvent4 = jediBooleanEvent3;
        MediaState mediaState8 = mediaState7;
        MediaListState mediaListState4 = mediaListState3;
        FirstFrameState firstFrameState2 = firstFrameState;
        PermissionState permissionState2 = permissionState;
        PreviewSmartBtnState previewSmartBtnState2 = previewSmartBtnState;
        PreviewSwapState previewSwapState3 = previewSwapState2;
        PreviewSwapState previewSwapState4 = previewSwapState;
        MediaState mediaState9 = mediaState5;
        MediaListState mediaListState5 = mediaListState;
        PreviewDockerState previewDockerState2 = previewDockerState;
        C0QNN c0qnn3 = c0qnn;
        C0QNM c0qnm2 = c0qnm;
        PreviewNextBtnState previewNextBtnState2 = previewNextBtnState;
        C526060KdN c526060KdN4 = c526060KdN3;
        C526060KdN c526060KdN5 = c526060KdN2;
        JediBooleanEvent jediBooleanEvent5 = jediBooleanEvent2;
        MediaState mediaState10 = mediaState4;
        C0QNN c0qnn4 = c0qnn2;
        JediUnitEvent jediUnitEvent5 = jediUnitEvent;
        MediaListState mediaListState6 = mediaListState2;
        JediBooleanEvent jediBooleanEvent6 = jediBooleanEvent;
        C526060KdN c526060KdN6 = c526060KdN;
        OpenedChooseMediaPageState openedChooseMediaPageState2 = openedChooseMediaPageState;
        SlotLivePhotoState slotLivePhotoState2 = slotLivePhotoState;
        JediUnitEvent jediUnitEvent6 = jediUnitEvent2;
        MediaState mediaState11 = mediaState3;
        MediaState mediaState12 = mediaState6;
        MediaState mediaState13 = mediaState2;
        MediaState mediaState14 = (i & 1) != 0 ? new MediaState(null, 0L) : mediaState;
        mediaState13 = (i & 2) != 0 ? new MediaState(null, 0L) : mediaState13;
        mediaState11 = (i & 4) != 0 ? new MediaState(null, 0L) : mediaState11;
        mediaState10 = (i & 8) != 0 ? new MediaState(null, 0L) : mediaState10;
        slotLivePhotoState2 = (i & 16) != 0 ? new SlotLivePhotoState(null, 0L, null, false) : slotLivePhotoState2;
        openedChooseMediaPageState2 = (i & 32) != 0 ? OpenedChooseMediaPageState.NoSceneAnimation.INSTANCE : openedChooseMediaPageState2;
        c526060KdN6 = (i & 64) != 0 ? C0QM5.LIZ : c526060KdN6;
        c526060KdN5 = (i & 128) != 0 ? C0QM5.LIZ : c526060KdN5;
        c526060KdN4 = (i & 256) != 0 ? C0QM5.LIZ : c526060KdN4;
        previewNextBtnState2 = (i & 512) != 0 ? new PreviewNextBtnState(null, false, 0) : previewNextBtnState2;
        jediUnitEvent5 = (i & 1024) != 0 ? null : jediUnitEvent5;
        c0qnm2 = (i & 2048) != 0 ? new C0QNM(null, 0L) : c0qnm2;
        previewDockerState2 = (i & 4096) != 0 ? new PreviewDockerState(1, 1, null, false) : previewDockerState2;
        mediaListState5 = (i & 8192) != 0 ? new MediaListState(new ArrayList(), 0L) : mediaListState5;
        mediaState9 = (i & 16384) != 0 ? new MediaState(null, 0L) : mediaState9;
        mediaState12 = (32768 & i) != 0 ? new MediaState(null, 0L) : mediaState12;
        previewSwapState4 = (65536 & i) != 0 ? new PreviewSwapState(null, null, 0L) : previewSwapState4;
        previewSwapState3 = (131072 & i) != 0 ? new PreviewSwapState(null, null, 0L) : previewSwapState3;
        previewSmartBtnState2 = (262144 & i) != 0 ? new PreviewSmartBtnState(false, false, false, false) : previewSmartBtnState2;
        jediUnitEvent6 = (524288 & i) != 0 ? null : jediUnitEvent6;
        jediBooleanEvent6 = (1048576 & i) != 0 ? new JediBooleanEvent(false) : jediBooleanEvent6;
        c0qnn3 = (2097152 & i) != 0 ? new C0QNN(null, 0L) : c0qnn3;
        permissionState2 = (4194304 & i) != 0 ? PermissionState.NotAvailable.INSTANCE : permissionState2;
        if ((8388608 & i) != 0) {
            z = false;
            firstFrameState2 = new FirstFrameState(false, false);
        } else {
            z = false;
        }
        jediBooleanEvent5 = (16777216 & i) != 0 ? new JediBooleanEvent(z) : jediBooleanEvent5;
        if ((33554432 & i) != 0) {
            jediUnitEvent4 = null;
            c0qnn4 = new C0QNN(null, 0L);
        } else {
            jediUnitEvent4 = null;
        }
        this(mediaState14, mediaState13, mediaState11, mediaState10, slotLivePhotoState2, openedChooseMediaPageState2, c526060KdN6, c526060KdN5, c526060KdN4, previewNextBtnState2, jediUnitEvent5, c0qnm2, previewDockerState2, mediaListState5, mediaState9, mediaState12, previewSwapState4, previewSwapState3, previewSmartBtnState2, jediUnitEvent6, jediBooleanEvent6, c0qnn3, permissionState2, firstFrameState2, jediBooleanEvent5, c0qnn4, (67108864 & i) == 0 ? jediUnitEvent3 : jediUnitEvent4, (134217728 & i) != 0 ? new MediaListState(new ArrayList(), 0L) : mediaListState6, (268435456 & i) != 0 ? new MediaListState(new ArrayList(), 0L) : mediaListState4, (536870912 & i) != 0 ? new MediaState(null, 0L) : mediaState8, (i & 1073741824) != 0 ? new JediBooleanEvent(false) : jediBooleanEvent4);
    }
}
