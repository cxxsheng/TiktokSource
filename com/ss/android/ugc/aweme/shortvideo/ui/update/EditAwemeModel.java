package com.ss.android.ugc.aweme.shortvideo.ui.update;

import X.C0TGG;
import X.C0TGL;
import X.InterfaceC744940T3x;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.images.ImageAlbumData;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.property.EnableImageAlbumReeditEdit;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.publish.XiguaVideoSyncHelper;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.reeditmedia.PaymentReeditData;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.ugc.aweme.ContentChargeStruct;
import com.ss.ugc.aweme.ImageAlbumMusicInfo;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.ss.ugc.aweme.PreviewConfig;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.creative.ChargeContentModel;
import com.ss.ugc.aweme.poi.POIModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class EditAwemeModel implements Serializable {
    public static final C0TGG Companion = new Object() { // from class: X.0TGG
    };
    public UrlModel coverUrlModel;
    public ImageAlbumMusicInfo imageAlbumMusicInfo;
    public ArrayList<ImageUrlStruct> imageUrlStructV2List;
    public List<? extends InteractStickerStruct> interactStickerStructs;
    public boolean isCoverChanged;
    public boolean isDyStar;
    public boolean isHorizontal;
    public boolean isPaidVideo;
    public boolean isSlides;
    public Music music;
    public Anchor originalAnchor;
    public PaymentReeditData paidVideoInfo;
    public String pitayaRedPacketId;
    public Integer pitayaRedPacketStatus;
    public String poiId;
    public Long publishTime;
    public boolean showPermissionUI;
    public String text;
    public UrlModel videoDownloadUrl;
    public int permissionStatus = -1;
    public String excludeUidList = "";
    public String title = "";
    public int originalXGPermission = -1;

    public final UrlModel getCoverUrlModel() {
        return this.coverUrlModel;
    }

    public final String getExcludeUidList() {
        return this.excludeUidList;
    }

    public final ImageAlbumMusicInfo getImageAlbumMusicInfo() {
        return this.imageAlbumMusicInfo;
    }

    public final ArrayList<ImageUrlStruct> getImageUrlStructV2List() {
        return this.imageUrlStructV2List;
    }

    public final List<InteractStickerStruct> getInteractStickerStructs() {
        return this.interactStickerStructs;
    }

    public final Music getMusic() {
        return this.music;
    }

    public final Anchor getOriginalAnchor() {
        return this.originalAnchor;
    }

    public final int getOriginalXGPermission() {
        return this.originalXGPermission;
    }

    public final PaymentReeditData getPaidVideoInfo() {
        return this.paidVideoInfo;
    }

    public final int getPermissionStatus() {
        return this.permissionStatus;
    }

    public final String getPitayaRedPacketId() {
        return this.pitayaRedPacketId;
    }

    public final Integer getPitayaRedPacketStatus() {
        return this.pitayaRedPacketStatus;
    }

    public final String getPoiId() {
        return this.poiId;
    }

    public final Long getPublishTime() {
        return this.publishTime;
    }

    public final boolean getShowPermissionUI() {
        return this.showPermissionUI;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTitle() {
        return this.title;
    }

    public final UrlModel getVideoDownloadUrl() {
        return this.videoDownloadUrl;
    }

    public final boolean isCoverChanged() {
        return this.isCoverChanged;
    }

    public final boolean isDyStar() {
        return this.isDyStar;
    }

    public final boolean isHorizontal() {
        return this.isHorizontal;
    }

    public final boolean isPaidVideo() {
        return this.isPaidVideo;
    }

    public final boolean isSlides() {
        return this.isSlides;
    }

    public final boolean isImageMode() {
        if (this.imageUrlStructV2List == null || !(!r0.isEmpty())) {
            return false;
        }
        return true;
    }

    public final void setCoverChanged(boolean z) {
        this.isCoverChanged = z;
    }

    public final void setCoverUrlModel(UrlModel urlModel) {
        this.coverUrlModel = urlModel;
    }

    public final void setDyStar(boolean z) {
        this.isDyStar = z;
    }

    public final void setHorizontal(boolean z) {
        this.isHorizontal = z;
    }

    public final void setImageAlbumMusicInfo(ImageAlbumMusicInfo imageAlbumMusicInfo) {
        this.imageAlbumMusicInfo = imageAlbumMusicInfo;
    }

    public final void setImageUrlStructV2List(ArrayList<ImageUrlStruct> arrayList) {
        this.imageUrlStructV2List = arrayList;
    }

    public final void setInteractStickerStructs(List<? extends InteractStickerStruct> list) {
        this.interactStickerStructs = list;
    }

    public final void setMusic(Music music) {
        this.music = music;
    }

    public final void setOriginalAnchor(Anchor anchor) {
        this.originalAnchor = anchor;
    }

    public final void setOriginalXGPermission(int i) {
        this.originalXGPermission = i;
    }

    public final void setPaidVideo(boolean z) {
        this.isPaidVideo = z;
    }

    public final void setPaidVideoInfo(PaymentReeditData paymentReeditData) {
        this.paidVideoInfo = paymentReeditData;
    }

    public final void setPermissionStatus(int i) {
        this.permissionStatus = i;
    }

    public final void setPitayaRedPacketId(String str) {
        this.pitayaRedPacketId = str;
    }

    public final void setPitayaRedPacketStatus(Integer num) {
        this.pitayaRedPacketStatus = num;
    }

    public final void setPoiId(String str) {
        this.poiId = str;
    }

    public final void setPublishTime(Long l) {
        this.publishTime = l;
    }

    public final void setShowPermissionUI(boolean z) {
        this.showPermissionUI = z;
    }

    public final void setSlides(boolean z) {
        this.isSlides = z;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setVideoDownloadUrl(UrlModel urlModel) {
        this.videoDownloadUrl = urlModel;
    }

    public final void setExcludeUidList(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.excludeUidList = str;
    }

    public final boolean isImageChanged(BaseShortVideoContext model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (!isImageDeleted(model) && !isImagePositionEdited(model)) {
            return false;
        }
        return true;
    }

    public final boolean isPoiChanged(BaseShortVideoContext model) {
        String selectPoiId;
        Intrinsics.checkNotNullParameter(model, "model");
        POIModel pOIModel = model.getPOIModel();
        if (pOIModel != null) {
            selectPoiId = pOIModel.getSelectPoiId();
        } else {
            selectPoiId = null;
        }
        return !Intrinsics.areEqual(selectPoiId, this.poiId);
    }

    public final boolean isTextChanged(BaseShortVideoContext model) {
        Intrinsics.checkNotNullParameter(model, "model");
        String text = model.getPublishModel().getText();
        String str = "";
        if (text == null) {
            text = "";
        }
        String str2 = this.text;
        if (str2 != null) {
            str = str2;
        }
        return !Intrinsics.areEqual(text, str);
    }

    public final boolean isTitleChanged(BaseShortVideoContext model) {
        Intrinsics.checkNotNullParameter(model, "model");
        String title = model.getPublishModel().getTitle();
        String str = "";
        if (title == null) {
            title = "";
        }
        String str2 = this.title;
        if (str2 != null) {
            str = str2;
        }
        return !Intrinsics.areEqual(title, str);
    }

    public final boolean isPublishTimeChanged(BaseShortVideoContext model) {
        Intrinsics.checkNotNullParameter(model, "model");
        Long publicTime = model.getPublishModel().getPublicTime();
        if (publicTime != null && publicTime.longValue() > 0) {
            return !Intrinsics.areEqual(model.getPublishModel().getPublicTime(), this.publishTime);
        }
        return false;
    }

    public final boolean isImageDeleted(BaseShortVideoContext model) {
        Integer numValueOf;
        List<ImageEditBean> imageAlbumItems;
        Intrinsics.checkNotNullParameter(model, "model");
        XiguaVideoSyncHelper.LIZ.getClass();
        boolean z = false;
        if (!Intrinsics.areEqual(XiguaVideoSyncHelper.LJFF(model), Boolean.TRUE) || !EnableImageAlbumReeditEdit.LIZ()) {
            return false;
        }
        if (model instanceof VideoPublishEditModel) {
            ArrayList<ImageUrlStruct> arrayList = this.imageUrlStructV2List;
            Integer numValueOf2 = null;
            if (arrayList != null) {
                numValueOf = Integer.valueOf(arrayList.size());
            } else {
                numValueOf = null;
            }
            ImageAlbumData imageAlbumData = ((VideoPublishEditModel) model).getImageAlbumData();
            if (imageAlbumData != null && (imageAlbumItems = imageAlbumData.getImageAlbumItems()) != null) {
                numValueOf2 = Integer.valueOf(imageAlbumItems.size());
            }
            return !Intrinsics.areEqual(numValueOf, numValueOf2);
        }
        if (!(model instanceof CreationData)) {
            return false;
        }
        ArrayList<ImageUrlStruct> arrayList2 = this.imageUrlStructV2List;
        if (arrayList2 != null && arrayList2.size() == ((CreationData) model).getEditorData().getPackData().size()) {
            z = true;
        }
        return !z;
    }

    public final boolean isPaidPreviewConfigChanged(BaseShortVideoContext model) {
        Long trialTime;
        ContentChargeStruct chargeContentInfo;
        PreviewConfig previewConfig;
        Integer numValueOf;
        ContentChargeStruct chargeContentInfo2;
        PreviewConfig previewConfig2;
        Long lValueOf;
        Intrinsics.checkNotNullParameter(model, "model");
        PaymentReeditData paymentReeditData = this.paidVideoInfo;
        boolean z = false;
        if (paymentReeditData == null || !paymentReeditData.isPaidVideo()) {
            return false;
        }
        ChargeContentModel chargeInfo = model.getPublishModel().getChargeInfo();
        Integer trialTimeType = null;
        if (chargeInfo != null) {
            trialTime = chargeInfo.getTrialTime();
        } else {
            trialTime = null;
        }
        PaymentReeditData paymentReeditData2 = this.paidVideoInfo;
        if (paymentReeditData2 != null && (chargeContentInfo2 = paymentReeditData2.getChargeContentInfo()) != null && (previewConfig2 = chargeContentInfo2.previewConfig) != null && (lValueOf = Long.valueOf(previewConfig2.endTime)) != null && !Intrinsics.areEqual(lValueOf, trialTime)) {
            z = true;
        }
        ChargeContentModel chargeInfo2 = model.getPublishModel().getChargeInfo();
        if (chargeInfo2 != null) {
            trialTimeType = chargeInfo2.getTrialTimeType();
        }
        PaymentReeditData paymentReeditData3 = this.paidVideoInfo;
        if (paymentReeditData3 != null && (chargeContentInfo = paymentReeditData3.getChargeContentInfo()) != null && (previewConfig = chargeContentInfo.previewConfig) != null && (numValueOf = Integer.valueOf(previewConfig.setType)) != null && !Intrinsics.areEqual(numValueOf, trialTimeType)) {
            return true;
        }
        return z;
    }

    public final boolean isAnchorChanged(BaseShortVideoContext model) {
        String id;
        Integer numValueOf;
        Integer numValueOf2;
        String title;
        Anchor anchor;
        Intrinsics.checkNotNullParameter(model, "model");
        Anchor anchor2 = this.originalAnchor;
        boolean z = false;
        if (anchor2 == null) {
            if (model.getCommerceModel().getAnchor() != null && ((anchor = model.getCommerceModel().getAnchor()) == null || anchor.getType() != -1)) {
                return true;
            }
            return false;
        }
        String title2 = null;
        String id2 = anchor2.getId();
        Anchor anchor3 = model.getCommerceModel().getAnchor();
        if (anchor3 != null) {
            id = anchor3.getId();
        } else {
            id = null;
        }
        if (Intrinsics.areEqual(id2, id)) {
            Anchor anchor4 = this.originalAnchor;
            if (anchor4 != null) {
                numValueOf = Integer.valueOf(anchor4.getType());
            } else {
                numValueOf = null;
            }
            Anchor anchor5 = model.getCommerceModel().getAnchor();
            if (anchor5 != null) {
                numValueOf2 = Integer.valueOf(anchor5.getType());
            } else {
                numValueOf2 = null;
            }
            if (Intrinsics.areEqual(numValueOf, numValueOf2)) {
                Anchor anchor6 = this.originalAnchor;
                if (anchor6 != null) {
                    title = anchor6.getTitle();
                } else {
                    title = null;
                }
                Anchor anchor7 = model.getCommerceModel().getAnchor();
                if (anchor7 != null) {
                    title2 = anchor7.getTitle();
                }
                if (Intrinsics.areEqual(title, title2)) {
                    z = true;
                }
            }
        }
        return !z;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean isContentChanged(com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext r9) {
        /*
            r8 = this;
            java.lang.String r0 = "model"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            boolean r7 = r8.isPublishTimeChanged(r9)
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.experiment.BugFixReeditTitleTextSplit.LIZ()
            r6 = 0
            if (r0 == 0) goto L42
            boolean r0 = r8.isCoverChanged
            if (r0 != 0) goto L40
            boolean r0 = r8.isPoiChanged(r9)
            if (r0 != 0) goto L40
            boolean r0 = r8.isAnchorChanged(r9)
            if (r0 != 0) goto L40
            boolean r0 = r8.isTextChanged(r9)
            if (r0 != 0) goto L40
            boolean r0 = r8.isTitleChanged(r9)
            if (r0 != 0) goto L40
            if (r7 != 0) goto L40
            boolean r0 = r8.isPaidPreviewConfigChanged(r9)
            if (r0 != 0) goto L40
            boolean r0 = r8.isImageChanged(r9)
            if (r0 != 0) goto L40
            boolean r0 = r8.isMusicChanged(r9)
            if (r0 == 0) goto L41
        L40:
            r6 = 1
        L41:
            return r6
        L42:
            boolean r5 = r8.isTextChanged(r9)
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel
            r4 = 0
            if (r0 == 0) goto Lbe
            java.util.regex.Pattern r0 = X.C0TJP.LIZ
            r1 = r9
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r1 = (com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel) r1
            kotlin.Pair r0 = X.C0TJP.LJFF(r1)
            java.lang.Object r3 = r0.getFirst()
            java.lang.String r3 = (java.lang.String) r3
            boolean r0 = r1.isImageEditMode()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r0)
        L62:
            if (r3 == 0) goto L7e
            java.lang.CharSequence r0 = kotlin.text.StringsKt.trim(r3)
            java.lang.String r1 = r0.toString()
            java.lang.String r0 = r8.text
            if (r0 == 0) goto L78
            java.lang.CharSequence r0 = kotlin.text.StringsKt.trim(r0)
            java.lang.String r4 = r0.toString()
        L78:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            r5 = r0 ^ 1
        L7e:
            com.ss.android.ugc.aweme.setting.PublishVideoTitleExperiment r0 = com.ss.android.ugc.aweme.setting.PublishVideoTitleExperiment.INSTANCE
            boolean r0 = r0.isOpen()
            if (r0 == 0) goto Lbc
            if (r2 == 0) goto Lbc
            boolean r0 = r2.booleanValue()
            if (r0 != 0) goto Lbc
            boolean r1 = r8.isTitleChanged(r9)
        L92:
            boolean r0 = r8.isCoverChanged
            if (r0 != 0) goto Lba
            boolean r0 = r8.isPoiChanged(r9)
            if (r0 != 0) goto Lba
            boolean r0 = r8.isAnchorChanged(r9)
            if (r0 != 0) goto Lba
            if (r5 != 0) goto Lba
            if (r1 != 0) goto Lba
            if (r7 != 0) goto Lba
            boolean r0 = r8.isPaidPreviewConfigChanged(r9)
            if (r0 != 0) goto Lba
            boolean r0 = r8.isImageChanged(r9)
            if (r0 != 0) goto Lba
            boolean r0 = r8.isMusicChanged(r9)
            if (r0 == 0) goto Lbb
        Lba:
            r6 = 1
        Lbb:
            return r6
        Lbc:
            r1 = 0
            goto L92
        Lbe:
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.shortvideo.infini.CreationData
            if (r0 == 0) goto Lda
            java.util.regex.Pattern r0 = X.C0TJP.LIZ
            r1 = r9
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r1 = (com.ss.android.ugc.aweme.shortvideo.infini.CreationData) r1
            kotlin.Pair r0 = X.C0TJP.LJI(r1)
            java.lang.Object r3 = r0.getFirst()
            java.lang.String r3 = (java.lang.String) r3
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LLLJ(r1)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r0)
            goto L62
        Lda:
            r2 = r4
            goto L7e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.update.EditAwemeModel.isContentChanged(com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext):boolean");
    }

    public final boolean isImagePositionEdited(BaseShortVideoContext model) {
        ArrayList<ImageUrlStruct> arrayList;
        Iterator<ImageUrlStruct> it;
        List<ImageEditBean> imageAlbumItems;
        Intrinsics.checkNotNullParameter(model, "model");
        XiguaVideoSyncHelper.LIZ.getClass();
        if (Intrinsics.areEqual(XiguaVideoSyncHelper.LJFF(model), Boolean.TRUE) && EnableImageAlbumReeditEdit.LIZ() && (arrayList = this.imageUrlStructV2List) != null && (it = arrayList.iterator()) != null) {
            if (model instanceof VideoPublishEditModel) {
                ImageAlbumData imageAlbumData = ((VideoPublishEditModel) model).getImageAlbumData();
                if (imageAlbumData != null && (imageAlbumItems = imageAlbumData.getImageAlbumItems()) != null) {
                    for (ImageEditBean imageEditBean : imageAlbumItems) {
                        while (it.hasNext()) {
                            if (Intrinsics.areEqual(it.next().uri, imageEditBean.getImageUri())) {
                                break;
                            }
                        }
                        return true;
                    }
                }
                return false;
            }
            if (model instanceof CreationData) {
                for (InfiniPackData infiniPackData : ((CreationData) model).getEditorData().getPackData()) {
                    while (it.hasNext()) {
                        if (Intrinsics.areEqual(it.next().uri, C0TGL.LIZ(infiniPackData).getUploadTosKey())) {
                            break;
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean isMusicChanged(BaseShortVideoContext model) {
        Long lValueOf;
        Long lValueOf2;
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        Integer numValueOf4;
        Integer numValueOf5;
        AVMusic music;
        Intrinsics.checkNotNullParameter(model, "model");
        if (!EnableImageAlbumReeditEdit.LIZ()) {
            return false;
        }
        InterfaceC744940T3x interfaceC744940T3xD0 = CreationReviewerExtKt.D0(model);
        Music music2 = this.music;
        Integer numValueOf6 = null;
        if (music2 != null) {
            lValueOf = Long.valueOf(music2.getId());
        } else {
            lValueOf = null;
        }
        if (interfaceC744940T3xD0 != null && (music = interfaceC744940T3xD0.getMusic()) != null) {
            lValueOf2 = Long.valueOf(music.id);
        } else {
            lValueOf2 = null;
        }
        if (Intrinsics.areEqual(lValueOf, lValueOf2)) {
            ImageAlbumMusicInfo imageAlbumMusicInfo = this.imageAlbumMusicInfo;
            if (imageAlbumMusicInfo != null) {
                numValueOf = Integer.valueOf(imageAlbumMusicInfo.volume);
            } else {
                numValueOf = null;
            }
            if (interfaceC744940T3xD0 != null) {
                numValueOf2 = Integer.valueOf((int) (interfaceC744940T3xD0.getMusicVolume() * 100));
            } else {
                numValueOf2 = null;
            }
            if (Intrinsics.areEqual(numValueOf, numValueOf2)) {
                ImageAlbumMusicInfo imageAlbumMusicInfo2 = this.imageAlbumMusicInfo;
                if (imageAlbumMusicInfo2 != null) {
                    numValueOf3 = Integer.valueOf(imageAlbumMusicInfo2.beginTime);
                } else {
                    numValueOf3 = null;
                }
                if (interfaceC744940T3xD0 != null) {
                    numValueOf4 = Integer.valueOf(interfaceC744940T3xD0.Bi());
                } else {
                    numValueOf4 = null;
                }
                if (Intrinsics.areEqual(numValueOf3, numValueOf4)) {
                    ImageAlbumMusicInfo imageAlbumMusicInfo3 = this.imageAlbumMusicInfo;
                    if (imageAlbumMusicInfo3 != null) {
                        numValueOf5 = Integer.valueOf(imageAlbumMusicInfo3.endTime);
                    } else {
                        numValueOf5 = null;
                    }
                    if (interfaceC744940T3xD0 != null) {
                        numValueOf6 = Integer.valueOf(interfaceC744940T3xD0.LJIIL());
                    }
                    if (Intrinsics.areEqual(numValueOf5, numValueOf6)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean isPermissionChanged(com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext r8) {
        /*
            r7 = this;
            java.lang.String r0 = "model"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel r2 = r8.getEditPermissionModel()
            java.lang.String r6 = "getEditPermissionModel(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r6)
            X.0T5n r1 = new X.0T5n
            com.ss.android.ugc.aweme.photo.publish.AwemePermissionDependScene r5 = com.ss.android.ugc.aweme.photo.publish.AwemePermissionDependScene.OLD_EDIT_AWEME_CHANGE_JUDGE
            X.0T5o r0 = X.C0TDB.LJIILIIL(r8)
            java.lang.String r0 = r0.LIZ
            r1.<init>(r5, r0)
            int r3 = X.C748930TJg.LJ(r1, r2)
            int r1 = r7.permissionStatus
            r0 = 3
            r4 = 0
            r2 = 1
            if (r1 != r0) goto L90
            if (r3 != r1) goto L93
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel r3 = r8.getEditPermissionModel()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r6)
            X.0T5n r1 = new X.0T5n
            X.0T5o r0 = X.C0TDB.LJIILIIL(r8)
            java.lang.String r0 = r0.LIZ
            r1.<init>(r5, r0)
            java.util.List r0 = X.C748930TJg.LIZIZ(r1, r3)
            java.lang.String r1 = X.C749750TMk.LIZ(r0)
            java.lang.String r0 = r7.excludeUidList
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L93
        L4a:
            r3 = 0
        L4b:
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            X.0JWy r0 = r0.getAccountService()
            X.0TIK r0 = r0.getCurrentUser()
            if (r0 == 0) goto L95
            boolean r0 = r0.LJII()
            if (r0 != r2) goto L95
            com.ss.android.ugc.aweme.privacy.model.PrivacyConstants r0 = com.ss.android.ugc.aweme.privacy.model.PrivacyConstants.INSTANCE
            java.util.Map r1 = r0.getSXgPermissionRequestReflectMap()
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel r0 = r8.getEditPermissionModel()
            java.lang.Integer r0 = r0.getXgPrivateType()
            if (r0 == 0) goto L73
            int r4 = r0.intValue()
        L73:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            boolean r0 = r1.containsKey(r0)
            if (r0 == 0) goto L95
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel r0 = r8.getEditPermissionModel()
            java.lang.Integer r0 = r0.getXgPrivateType()
            int r1 = r7.originalXGPermission
            if (r0 == 0) goto L8f
            int r0 = r0.intValue()
            if (r0 == r1) goto L95
        L8f:
            return r2
        L90:
            if (r3 != r1) goto L93
            goto L4a
        L93:
            r3 = 1
            goto L4b
        L95:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.update.EditAwemeModel.isPermissionChanged(com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext):boolean");
    }
}
