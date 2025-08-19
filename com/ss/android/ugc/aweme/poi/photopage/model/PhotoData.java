package com.ss.android.ugc.aweme.poi.photopage.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PhotoData implements Serializable {
    public boolean hasMob;

    @SerializedName("highlight")
    public final HighLightStruct highlight;
    public Integer index;

    @SerializedName("media_type")
    public final int mediaType;

    @SerializedName("name_for_show")
    public final String nameForShow;

    @SerializedName("pic_id")
    public final String picId;

    @SerializedName("log_params")
    public final String picLogParams;

    @SerializedName("pic_score")
    public final Float picScore;

    @SerializedName("pic_source")
    public final String picSource;

    @SerializedName("source")
    public final Integer picSourceInt;
    public boolean selected;

    @SerializedName("tab_id")
    public String tabId;

    @SerializedName("tab_name")
    public final String tabName;

    @SerializedName("uploader_id")
    public final String upLoaderId;

    @SerializedName("uploader_nick_name")
    public final String upLoaderName;

    @SerializedName("uri")
    public final String uri;

    @SerializedName("url")
    public final String url;

    @SerializedName("optimized_url")
    public final String urlJEPG;

    @SerializedName("video_cover_url")
    public final String videoCoverUrl;

    @SerializedName("video_duration")
    public final Float videoDuration;

    @SerializedName("video_height")
    public final int videoHeight;

    @SerializedName("video_id")
    public final String videoId;

    @SerializedName("video_url")
    public final String videoUrl;

    @SerializedName("video_width")
    public final int videoWidth;

    public final PhotoData copy(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, Float f, Integer num, String str8, String str9, String str10, String str11, String str12, String str13, Float f2, int i2, int i3, String str14, HighLightStruct highLightStruct, boolean z, boolean z2, Integer num2) {
        return new PhotoData(i, str, str2, str3, str4, str5, str6, str7, f, num, str8, str9, str10, str11, str12, str13, f2, i2, i3, str14, highLightStruct, z, z2, num2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PhotoData)) {
            return false;
        }
        PhotoData photoData = (PhotoData) obj;
        return this.mediaType == photoData.mediaType && Intrinsics.areEqual(this.url, photoData.url) && Intrinsics.areEqual(this.uri, photoData.uri) && Intrinsics.areEqual(this.picId, photoData.picId) && Intrinsics.areEqual(this.urlJEPG, photoData.urlJEPG) && Intrinsics.areEqual(this.tabId, photoData.tabId) && Intrinsics.areEqual(this.tabName, photoData.tabName) && Intrinsics.areEqual(this.nameForShow, photoData.nameForShow) && Intrinsics.areEqual((Object) this.picScore, (Object) photoData.picScore) && Intrinsics.areEqual(this.picSourceInt, photoData.picSourceInt) && Intrinsics.areEqual(this.picSource, photoData.picSource) && Intrinsics.areEqual(this.upLoaderId, photoData.upLoaderId) && Intrinsics.areEqual(this.upLoaderName, photoData.upLoaderName) && Intrinsics.areEqual(this.picLogParams, photoData.picLogParams) && Intrinsics.areEqual(this.videoId, photoData.videoId) && Intrinsics.areEqual(this.videoUrl, photoData.videoUrl) && Intrinsics.areEqual((Object) this.videoDuration, (Object) photoData.videoDuration) && this.videoWidth == photoData.videoWidth && this.videoHeight == photoData.videoHeight && Intrinsics.areEqual(this.videoCoverUrl, photoData.videoCoverUrl) && Intrinsics.areEqual(this.highlight, photoData.highlight) && this.hasMob == photoData.hasMob && this.selected == photoData.selected && Intrinsics.areEqual(this.index, photoData.index);
    }

    public int hashCode() {
        int i = this.mediaType * 31;
        String str = this.url;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.uri;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.picId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.urlJEPG;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.tabId;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.tabName;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.nameForShow;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Float f = this.picScore;
        int iHashCode8 = (iHashCode7 + (f == null ? 0 : f.hashCode())) * 31;
        Integer num = this.picSourceInt;
        int iHashCode9 = (iHashCode8 + (num == null ? 0 : num.hashCode())) * 31;
        String str8 = this.picSource;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.upLoaderId;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.upLoaderName;
        int iHashCode12 = (iHashCode11 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.picLogParams;
        int iHashCode13 = (iHashCode12 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.videoId;
        int iHashCode14 = (iHashCode13 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.videoUrl;
        int iHashCode15 = (iHashCode14 + (str13 == null ? 0 : str13.hashCode())) * 31;
        Float f2 = this.videoDuration;
        int iHashCode16 = (((((iHashCode15 + (f2 == null ? 0 : f2.hashCode())) * 31) + this.videoWidth) * 31) + this.videoHeight) * 31;
        String str14 = this.videoCoverUrl;
        int iHashCode17 = (iHashCode16 + (str14 == null ? 0 : str14.hashCode())) * 31;
        HighLightStruct highLightStruct = this.highlight;
        int iHashCode18 = (((((iHashCode17 + (highLightStruct == null ? 0 : highLightStruct.hashCode())) * 31) + (this.hasMob ? 1231 : 1237)) * 31) + (this.selected ? 1231 : 1237)) * 31;
        Integer num2 = this.index;
        return iHashCode18 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        return "PhotoData(mediaType=" + this.mediaType + ", url=" + this.url + ", uri=" + this.uri + ", picId=" + this.picId + ", urlJEPG=" + this.urlJEPG + ", tabId=" + this.tabId + ", tabName=" + this.tabName + ", nameForShow=" + this.nameForShow + ", picScore=" + this.picScore + ", picSourceInt=" + this.picSourceInt + ", picSource=" + this.picSource + ", upLoaderId=" + this.upLoaderId + ", upLoaderName=" + this.upLoaderName + ", picLogParams=" + this.picLogParams + ", videoId=" + this.videoId + ", videoUrl=" + this.videoUrl + ", videoDuration=" + this.videoDuration + ", videoWidth=" + this.videoWidth + ", videoHeight=" + this.videoHeight + ", videoCoverUrl=" + this.videoCoverUrl + ", highlight=" + this.highlight + ", hasMob=" + this.hasMob + ", selected=" + this.selected + ", index=" + this.index + ')';
    }

    public final boolean getHasMob() {
        return this.hasMob;
    }

    public final HighLightStruct getHighlight() {
        return this.highlight;
    }

    public final Integer getIndex() {
        return this.index;
    }

    public final int getMediaType() {
        return this.mediaType;
    }

    public final String getNameForShow() {
        return this.nameForShow;
    }

    public final String getPicId() {
        return this.picId;
    }

    public final String getPicLogParams() {
        return this.picLogParams;
    }

    public final Float getPicScore() {
        return this.picScore;
    }

    public final String getPicSource() {
        return this.picSource;
    }

    public final Integer getPicSourceInt() {
        return this.picSourceInt;
    }

    public final boolean getSelected() {
        return this.selected;
    }

    public final String getTabId() {
        return this.tabId;
    }

    public final String getTabName() {
        return this.tabName;
    }

    public final String getUpLoaderId() {
        return this.upLoaderId;
    }

    public final String getUpLoaderName() {
        return this.upLoaderName;
    }

    public final String getUri() {
        return this.uri;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getUrlJEPG() {
        return this.urlJEPG;
    }

    public final String getVideoCoverUrl() {
        return this.videoCoverUrl;
    }

    public final Float getVideoDuration() {
        return this.videoDuration;
    }

    public final int getVideoHeight() {
        return this.videoHeight;
    }

    public final String getVideoId() {
        return this.videoId;
    }

    public final String getVideoUrl() {
        return this.videoUrl;
    }

    public final int getVideoWidth() {
        return this.videoWidth;
    }

    public PhotoData() {
        this(0, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, 0, 0, null, null, false, false, null);
    }

    public final void setHasMob(boolean z) {
        this.hasMob = z;
    }

    public final void setIndex(Integer num) {
        this.index = num;
    }

    public final void setSelected(boolean z) {
        this.selected = z;
    }

    public final void setTabId(String str) {
        this.tabId = str;
    }

    public PhotoData(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, Float f, Integer num, String str8, String str9, String str10, String str11, String str12, String str13, Float f2, int i2, int i3, String str14, HighLightStruct highLightStruct, boolean z, boolean z2, Integer num2) {
        this.mediaType = i;
        this.url = str;
        this.uri = str2;
        this.picId = str3;
        this.urlJEPG = str4;
        this.tabId = str5;
        this.tabName = str6;
        this.nameForShow = str7;
        this.picScore = f;
        this.picSourceInt = num;
        this.picSource = str8;
        this.upLoaderId = str9;
        this.upLoaderName = str10;
        this.picLogParams = str11;
        this.videoId = str12;
        this.videoUrl = str13;
        this.videoDuration = f2;
        this.videoWidth = i2;
        this.videoHeight = i3;
        this.videoCoverUrl = str14;
        this.highlight = highLightStruct;
        this.hasMob = z;
        this.selected = z2;
        this.index = num2;
    }
}
