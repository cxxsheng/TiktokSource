package com.ss.android.ugc.aweme.shortvideo.infini;

import android.os.Parcel;
import com.ss.android.ugc.aweme.common.VideoImageExtractBean;
import com.ss.android.ugc.aweme.shortvideo.model.CreationParamsConfig;
import com.ss.android.ugc.aweme.shortvideo.model.ExtractFramesModel;
import com.ss.android.ugc.aweme.sticker.model.BackgroundVideo;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniSecurityData implements Serializable {
    public BackgroundVideo backgroundVideo;
    public CreationParamsConfig creationParamsConfig;
    public String encodedAudioOutputFile;
    public List<String> extraUploadFrames;
    public List<VideoImageExtractBean> extraUploadMedia;
    public Map<Integer, ? extends List<String>> extraUploadText;
    public ExtractFramesModel extractFramesModel;
    public List<String> imagesExtraUploadFrames;
    public Map<Integer, ? extends List<String>> imagesExtraUploadText;
    public boolean isFromThirdParty;
    public boolean needUploadAudioFrame;

    public final InfiniSecurityData copy(ExtractFramesModel extractFramesModel, String str, Map<Integer, ? extends List<String>> map, List<String> list, boolean z, CreationParamsConfig creationParamsConfig, BackgroundVideo backgroundVideo, List<String> list2, List<VideoImageExtractBean> list3, Map<Integer, ? extends List<String>> map2, boolean z2) {
        return new InfiniSecurityData(extractFramesModel, str, map, list, z, creationParamsConfig, backgroundVideo, list2, list3, map2, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InfiniSecurityData)) {
            return false;
        }
        InfiniSecurityData infiniSecurityData = (InfiniSecurityData) obj;
        return Intrinsics.areEqual(this.extractFramesModel, infiniSecurityData.extractFramesModel) && Intrinsics.areEqual(this.encodedAudioOutputFile, infiniSecurityData.encodedAudioOutputFile) && Intrinsics.areEqual(this.imagesExtraUploadText, infiniSecurityData.imagesExtraUploadText) && Intrinsics.areEqual(this.imagesExtraUploadFrames, infiniSecurityData.imagesExtraUploadFrames) && this.needUploadAudioFrame == infiniSecurityData.needUploadAudioFrame && Intrinsics.areEqual(this.creationParamsConfig, infiniSecurityData.creationParamsConfig) && Intrinsics.areEqual(this.backgroundVideo, infiniSecurityData.backgroundVideo) && Intrinsics.areEqual(this.extraUploadFrames, infiniSecurityData.extraUploadFrames) && Intrinsics.areEqual(this.extraUploadMedia, infiniSecurityData.extraUploadMedia) && Intrinsics.areEqual(this.extraUploadText, infiniSecurityData.extraUploadText) && this.isFromThirdParty == infiniSecurityData.isFromThirdParty;
    }

    public int hashCode() {
        ExtractFramesModel extractFramesModel = this.extractFramesModel;
        int iHashCode = (extractFramesModel == null ? 0 : extractFramesModel.hashCode()) * 31;
        String str = this.encodedAudioOutputFile;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Map<Integer, ? extends List<String>> map = this.imagesExtraUploadText;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        List<String> list = this.imagesExtraUploadFrames;
        int iHashCode4 = (((iHashCode3 + (list == null ? 0 : list.hashCode())) * 31) + (this.needUploadAudioFrame ? 1231 : 1237)) * 31;
        CreationParamsConfig creationParamsConfig = this.creationParamsConfig;
        int iHashCode5 = (iHashCode4 + (creationParamsConfig == null ? 0 : creationParamsConfig.hashCode())) * 31;
        BackgroundVideo backgroundVideo = this.backgroundVideo;
        int iHashCode6 = (iHashCode5 + (backgroundVideo == null ? 0 : backgroundVideo.hashCode())) * 31;
        List<String> list2 = this.extraUploadFrames;
        int iHashCode7 = (iHashCode6 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<VideoImageExtractBean> list3 = this.extraUploadMedia;
        int iHashCode8 = (iHashCode7 + (list3 == null ? 0 : list3.hashCode())) * 31;
        Map<Integer, ? extends List<String>> map2 = this.extraUploadText;
        return ((iHashCode8 + (map2 != null ? map2.hashCode() : 0)) * 31) + (this.isFromThirdParty ? 1231 : 1237);
    }

    public String toString() {
        return "InfiniSecurityData(extractFramesModel=" + this.extractFramesModel + ", encodedAudioOutputFile=" + this.encodedAudioOutputFile + ", imagesExtraUploadText=" + this.imagesExtraUploadText + ", imagesExtraUploadFrames=" + this.imagesExtraUploadFrames + ", needUploadAudioFrame=" + this.needUploadAudioFrame + ", creationParamsConfig=" + this.creationParamsConfig + ", backgroundVideo=" + this.backgroundVideo + ", extraUploadFrames=" + this.extraUploadFrames + ", extraUploadMedia=" + this.extraUploadMedia + ", extraUploadText=" + this.extraUploadText + ", isFromThirdParty=" + this.isFromThirdParty + ')';
    }

    public final BackgroundVideo getBackgroundVideo() {
        return this.backgroundVideo;
    }

    public final CreationParamsConfig getCreationParamsConfig() {
        return this.creationParamsConfig;
    }

    public final String getEncodedAudioOutputFile() {
        return this.encodedAudioOutputFile;
    }

    public final List<String> getExtraUploadFrames() {
        return this.extraUploadFrames;
    }

    public final List<VideoImageExtractBean> getExtraUploadMedia() {
        return this.extraUploadMedia;
    }

    public final Map<Integer, List<String>> getExtraUploadText() {
        return this.extraUploadText;
    }

    public final ExtractFramesModel getExtractFramesModel() {
        return this.extractFramesModel;
    }

    public final List<String> getImagesExtraUploadFrames() {
        return this.imagesExtraUploadFrames;
    }

    public final Map<Integer, List<String>> getImagesExtraUploadText() {
        return this.imagesExtraUploadText;
    }

    public final boolean getNeedUploadAudioFrame() {
        return this.needUploadAudioFrame;
    }

    public final boolean isFromThirdParty() {
        return this.isFromThirdParty;
    }

    public InfiniSecurityData() {
        this(null, null, null, null, false, null, null, null, null, null, false);
    }

    public final String getShootExtractOriginFramePath() {
        String photoExtractOriginFramePath;
        CreationParamsConfig creationParamsConfig = this.creationParamsConfig;
        if (creationParamsConfig == null || (photoExtractOriginFramePath = creationParamsConfig.getPhotoExtractOriginFramePath()) == null || !FileUtils.LIZJ(photoExtractOriginFramePath)) {
            return null;
        }
        return photoExtractOriginFramePath;
    }

    public final String getShootExtractOriginSubFramePath() {
        String photoExtractOriginSubFramePath;
        CreationParamsConfig creationParamsConfig = this.creationParamsConfig;
        if (creationParamsConfig == null || (photoExtractOriginSubFramePath = creationParamsConfig.getPhotoExtractOriginSubFramePath()) == null || !FileUtils.LIZJ(photoExtractOriginSubFramePath)) {
            return null;
        }
        return photoExtractOriginSubFramePath;
    }

    public final ExtractFramesModel cloneExtractFramesModel() {
        Parcel parcelObtain = Parcel.obtain();
        Intrinsics.checkNotNullExpressionValue(parcelObtain, "obtain(...)");
        parcelObtain.writeValue(this.extractFramesModel);
        parcelObtain.setDataPosition(0);
        ExtractFramesModel extractFramesModel = (ExtractFramesModel) parcelObtain.readValue(ExtractFramesModel.class.getClassLoader());
        parcelObtain.recycle();
        return extractFramesModel;
    }

    public final void setBackgroundVideo(BackgroundVideo backgroundVideo) {
        this.backgroundVideo = backgroundVideo;
    }

    public final void setCreationParamsConfig(CreationParamsConfig creationParamsConfig) {
        this.creationParamsConfig = creationParamsConfig;
    }

    public final void setEncodedAudioOutputFile(String str) {
        this.encodedAudioOutputFile = str;
    }

    public final void setExtraUploadFrames(List<String> list) {
        this.extraUploadFrames = list;
    }

    public final void setExtraUploadMedia(List<VideoImageExtractBean> list) {
        this.extraUploadMedia = list;
    }

    public final void setExtraUploadText(Map<Integer, ? extends List<String>> map) {
        this.extraUploadText = map;
    }

    public final void setExtractFramesModel(ExtractFramesModel extractFramesModel) {
        this.extractFramesModel = extractFramesModel;
    }

    public final void setFromThirdParty(boolean z) {
        this.isFromThirdParty = z;
    }

    public final void setImagesExtraUploadFrames(List<String> list) {
        this.imagesExtraUploadFrames = list;
    }

    public final void setImagesExtraUploadText(Map<Integer, ? extends List<String>> map) {
        this.imagesExtraUploadText = map;
    }

    public final void setNeedUploadAudioFrame(boolean z) {
        this.needUploadAudioFrame = z;
    }

    public InfiniSecurityData(ExtractFramesModel extractFramesModel, String str, Map<Integer, ? extends List<String>> map, List<String> list, boolean z, CreationParamsConfig creationParamsConfig, BackgroundVideo backgroundVideo, List<String> list2, List<VideoImageExtractBean> list3, Map<Integer, ? extends List<String>> map2, boolean z2) {
        this.extractFramesModel = extractFramesModel;
        this.encodedAudioOutputFile = str;
        this.imagesExtraUploadText = map;
        this.imagesExtraUploadFrames = list;
        this.needUploadAudioFrame = z;
        this.creationParamsConfig = creationParamsConfig;
        this.backgroundVideo = backgroundVideo;
        this.extraUploadFrames = list2;
        this.extraUploadMedia = list3;
        this.extraUploadText = map2;
        this.isFromThirdParty = z2;
    }
}
