package com.ss.android.ugc.aweme.services.camera;

import android.graphics.Bitmap;
import com.ss.android.ugc.aweme.closefriends.api.model.IMomentUser;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class MomentShootInfo {
    public String albumPhotoPath;
    public String audioPath;
    public MomentCameraRatio cameraRatio;
    public Integer canvasHeight;
    public Integer canvasWidth;
    public String coverPath;
    public String creationId;
    public String currentGroupId;
    public ExchangeLocationModel exchangeLocationModel;
    public List<String> extraUploadFrames;
    public boolean facingFront;
    public boolean hasBrushEdit;
    public boolean hasTextSticker;
    public Bitmap originPhotoBitmap;
    public List<IMomentUser> partSeeUserList;
    public Integer permissionType;
    public Bitmap photoBitmap;
    public Set<String> selectUidSet;
    public MomentShootContext shootContext;
    public PublishMediaType sourceType;
    public Bitmap textStickersBitmap;
    public ArrayList<String> textStickersContent;
    public Bitmap textStickersExtraBitmap;
    public int videoDuration;
    public String videoPath;
    public Integer videoType;
    public float zoom;

    public final String getAlbumPhotoPath() {
        return this.albumPhotoPath;
    }

    public final String getAudioPath() {
        return this.audioPath;
    }

    public final MomentCameraRatio getCameraRatio() {
        return this.cameraRatio;
    }

    public final Integer getCanvasHeight() {
        return this.canvasHeight;
    }

    public final Integer getCanvasWidth() {
        return this.canvasWidth;
    }

    public final String getCoverPath() {
        return this.coverPath;
    }

    public final String getCreationId() {
        return this.creationId;
    }

    public final String getCurrentGroupId() {
        return this.currentGroupId;
    }

    public final ExchangeLocationModel getExchangeLocationModel() {
        return this.exchangeLocationModel;
    }

    public final List<String> getExtraUploadFrames() {
        return this.extraUploadFrames;
    }

    public final boolean getFacingFront() {
        return this.facingFront;
    }

    public final boolean getHasBrushEdit() {
        return this.hasBrushEdit;
    }

    public final boolean getHasTextSticker() {
        return this.hasTextSticker;
    }

    public final Bitmap getOriginPhotoBitmap() {
        return this.originPhotoBitmap;
    }

    public final List<IMomentUser> getPartSeeUserList() {
        return this.partSeeUserList;
    }

    public final Integer getPermissionType() {
        return this.permissionType;
    }

    public final Bitmap getPhotoBitmap() {
        return this.photoBitmap;
    }

    public final Set<String> getSelectUidSet() {
        return this.selectUidSet;
    }

    public final MomentShootContext getShootContext() {
        return this.shootContext;
    }

    public final PublishMediaType getSourceType() {
        return this.sourceType;
    }

    public final Bitmap getTextStickersBitmap() {
        return this.textStickersBitmap;
    }

    public final ArrayList<String> getTextStickersContent() {
        return this.textStickersContent;
    }

    public final Bitmap getTextStickersExtraBitmap() {
        return this.textStickersExtraBitmap;
    }

    public final int getVideoDuration() {
        return this.videoDuration;
    }

    public final String getVideoPath() {
        return this.videoPath;
    }

    public final Integer getVideoType() {
        return this.videoType;
    }

    public final float getZoom() {
        return this.zoom;
    }

    public MomentShootInfo() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.creationId = string;
        this.videoType = -1;
        this.canvasWidth = -1;
        this.canvasHeight = -1;
        this.zoom = 1.0f;
        this.textStickersContent = new ArrayList<>();
        this.partSeeUserList = new ArrayList();
        this.cameraRatio = MomentCameraRatio.One2One;
    }

    public final void setAlbumPhotoPath(String str) {
        this.albumPhotoPath = str;
    }

    public final void setAudioPath(String str) {
        this.audioPath = str;
    }

    public final void setCanvasHeight(Integer num) {
        this.canvasHeight = num;
    }

    public final void setCanvasWidth(Integer num) {
        this.canvasWidth = num;
    }

    public final void setCoverPath(String str) {
        this.coverPath = str;
    }

    public final void setCurrentGroupId(String str) {
        this.currentGroupId = str;
    }

    public final void setExchangeLocationModel(ExchangeLocationModel exchangeLocationModel) {
        this.exchangeLocationModel = exchangeLocationModel;
    }

    public final void setExtraUploadFrames(List<String> list) {
        this.extraUploadFrames = list;
    }

    public final void setFacingFront(boolean z) {
        this.facingFront = z;
    }

    public final void setHasBrushEdit(boolean z) {
        this.hasBrushEdit = z;
    }

    public final void setHasTextSticker(boolean z) {
        this.hasTextSticker = z;
    }

    public final void setOriginPhotoBitmap(Bitmap bitmap) {
        this.originPhotoBitmap = bitmap;
    }

    public final void setPermissionType(Integer num) {
        this.permissionType = num;
    }

    public final void setPhotoBitmap(Bitmap bitmap) {
        this.photoBitmap = bitmap;
    }

    public final void setSelectUidSet(Set<String> set) {
        this.selectUidSet = set;
    }

    public final void setShootContext(MomentShootContext momentShootContext) {
        this.shootContext = momentShootContext;
    }

    public final void setSourceType(PublishMediaType publishMediaType) {
        this.sourceType = publishMediaType;
    }

    public final void setTextStickersBitmap(Bitmap bitmap) {
        this.textStickersBitmap = bitmap;
    }

    public final void setTextStickersExtraBitmap(Bitmap bitmap) {
        this.textStickersExtraBitmap = bitmap;
    }

    public final void setVideoDuration(int i) {
        this.videoDuration = i;
    }

    public final void setVideoPath(String str) {
        this.videoPath = str;
    }

    public final void setVideoType(Integer num) {
        this.videoType = num;
    }

    public final void setZoom(float f) {
        this.zoom = f;
    }

    public final void setCameraRatio(MomentCameraRatio momentCameraRatio) {
        Intrinsics.checkNotNullParameter(momentCameraRatio, "<set-?>");
        this.cameraRatio = momentCameraRatio;
    }

    public final void setCreationId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.creationId = str;
    }

    public final void setPartSeeUserList(List<IMomentUser> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.partSeeUserList = list;
    }

    public final void setTextStickersContent(ArrayList<String> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.textStickersContent = arrayList;
    }
}
