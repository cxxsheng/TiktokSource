package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.coremedia.iso.boxes.MetaBox;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.discover.model.VideoTag;
import com.ss.android.ugc.aweme.feed.model.GsonParcelAdapter;
import com.ss.android.ugc.aweme.feed.model.video.FullscreenMaxCropInfo;
import com.ss.android.ugc.aweme.feed.model.video.PlayTokenAuth;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.ugc.aweme.AudioStruct;
import com.ss.ugc.aweme.BitrateAudioStruct;
import com.ss.ugc.aweme.VideoSharpInfo;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes36.dex */
public class Video implements Serializable, Parcelable {
    public transient Bundle a;

    @SerializedName("afterfeed_continue_time")
    public int afterfeedContinueTime;

    @SerializedName("AiCover")
    public UrlModel aicover;

    @SerializedName("animated_cover")
    public UrlModel animatedCover;
    public float aspectRatio;

    @SerializedName("audio")
    public AudioStruct audio;
    public transient AwemeHolder b = new AwemeHolder(null);

    @SerializedName("bit_rate")
    public List<BitRate> bitRate;

    @SerializedName("bit_rate_audio")
    public List<BitrateAudioStruct> bitRateAudio;

    @SerializedName("blur_cover")
    public UrlModel blurCover;
    public int[] cachedOuterCoverSize;
    public UrlModel cachedOuterCoverUrl;

    @SerializedName("caption_download_addr")
    public UrlModel captionDownloadAddr;

    @SerializedName("cdn_url_expired")
    public long cdnUrlExpired;

    @SerializedName("cover")
    public UrlModel cover;

    @SerializedName("video_model")
    public String dVideoModel;
    public DashVideoInfo dashVideoInfo;

    @SerializedName("download_addr")
    public UrlModel downloadAddr;

    @SerializedName("token_auth")
    public PlayTokenAuth drmTokenAuth;

    @SerializedName("dual_column_cover")
    public UrlModel dualColumnCover;

    @SerializedName("dynamic_cover")
    public UrlModel dynamicCover;

    @SerializedName("is_drm_source")
    public boolean enableIntertrustDrm;

    @SerializedName("extracted_frame")
    public UrlModel extractedFrame;
    public boolean forceUseSoftwareDecode;

    @SerializedName("format")
    public String format;

    @SerializedName("play_addr_h264")
    public VideoUrlModel h264PlayAddr;

    @SerializedName("has_download_suffix_logo_addr")
    public boolean hasSuffixWaterMark;

    @SerializedName("has_watermark")
    public boolean hasWaterMark;

    @SerializedName("height")
    public int height;

    @SerializedName("gaussian_cover")
    public UrlModel horizonalBlurCover;

    @SerializedName("intelligent_cover")
    public UrlModel intelligentCover;

    @SerializedName("is_bytevc1")
    public Integer isBytevc1;

    @SerializedName("is_callback")
    public boolean isCallback;

    @SerializedName("is_h265")
    public Integer isH265;

    @SerializedName("is_long_video")
    public Integer isLongVideo;

    @SerializedName("is_source_HDR")
    public Integer isSourceHdr;

    @SerializedName("long_video_real_duration")
    public int longVideoRealDuration;

    @SerializedName("mask_cover")
    public UrlModel maskCover;
    public FullscreenMaxCropInfo maxCropInfo;

    @SerializedName("medium_cover")
    public UrlModel mediumCover;

    @SerializedName(MetaBox.TYPE)
    public String meta;

    @SerializedName("misc_download_addrs")
    public String miscDownloadAddrs;

    @SerializedName("need_set_token")
    public boolean needSetCookie;

    @SerializedName("new_download_addr")
    public UrlModel newDownloadAddr;

    @SerializedName("optimized_cover")
    public UrlModel optimizedCover;

    @SerializedName("origin_cover")
    public UrlModel originCover;

    @SerializedName("real_duration")
    public int pilotLength;

    @SerializedName("play_addr")
    public VideoUrlModel playAddr;

    @SerializedName("play_addr_bytevc1")
    public UrlModel playAddrBytevc1;

    @SerializedName("play_addr_265")
    public VideoUrlModel playAddrH265;

    @SerializedName("play_addr_lowbr")
    public UrlModel playAddrLowbr;

    @SerializedName("play_auth_token")
    public String playAuthToken;

    @SerializedName("ratio")
    public String ratio;

    @SerializedName("replace_series_cover")
    public UrlModel replaceSeriesCover;

    @SerializedName("reset_cover")
    public UrlModel resetCover;
    public String sourceId;

    @SerializedName("download_suffix_logo_addr")
    public UrlModel suffixLogoAddr;

    @SerializedName("thumb_cover")
    public UrlModel thumbCover;

    @SerializedName("ui_alike_download_addr")
    public UrlModel uiAlikeAddr;

    @SerializedName("universal_cover_horizontal")
    public UrlModel universalCoverHorizontal;

    @SerializedName("universal_cover_ultimate")
    public UrlModel universalCoverUltimate;

    @SerializedName("universal_cover_vertical")
    public UrlModel universalCoverVertical;

    @SerializedName("use_static_cover")
    public boolean useStaticCover;

    @SerializedName("duration")
    public int videoLength;

    @SerializedName("video_sharp_info")
    public VideoSharpInfo videoSharpInfo;

    @SerializedName("tag")
    public VideoTag videoTag;

    @SerializedName("tags")
    public List<VideoTag> videoTags;

    @SerializedName("big_thumbs")
    public List<JsonElement> videoThumbs;

    @SerializedName("vsize_cover")
    public UrlModel vsizeCover;

    @SerializedName("wanna_cover")
    public UrlModel wannaCover;

    @SerializedName("width")
    public int width;

    @SerializedName("y_cover")
    public UrlModel yCover;

    @SerializedName("y_cover_hor")
    public UrlModel yCoverHor;
    public static final Parcelable.Creator<Video> CREATOR = new C445510HSg(Video.class);
    public static final ProtoAdapter<Video> ADAPTER = new ProtobufVideoStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean isLowBr() {
        return false;
    }

    public boolean enableIntertrustDrm() {
        return this.enableIntertrustDrm;
    }

    public UrlModel getAnimatedCover() {
        return this.animatedCover;
    }

    public int[] getCachedOuterCoverSize() {
        return this.cachedOuterCoverSize;
    }

    public UrlModel getCachedOuterCoverUrl() {
        return this.cachedOuterCoverUrl;
    }

    public UrlModel getCaptionDownloadAddr() {
        return this.captionDownloadAddr;
    }

    public UrlModel getCover() {
        return this.cover;
    }

    public UrlModel getDownloadAddr() {
        return this.downloadAddr;
    }

    public PlayTokenAuth getDrmTokenAuth() {
        return this.drmTokenAuth;
    }

    public int getDuration() {
        return this.videoLength;
    }

    public UrlModel getDynamicCover() {
        return this.dynamicCover;
    }

    public Bundle getExtraInfo() {
        return this.a;
    }

    public String getFormat() {
        return this.format;
    }

    public int getHeight() {
        return this.height;
    }

    public UrlModel getHorizonalBlurCover() {
        return this.horizonalBlurCover;
    }

    public UrlModel getIntelligentCover() {
        return this.intelligentCover;
    }

    public UrlModel getMaskCover() {
        return this.maskCover;
    }

    public UrlModel getMediumCover() {
        return this.mediumCover;
    }

    public String getMeta() {
        return this.meta;
    }

    public String getMiscDownloadAddrs() {
        return this.miscDownloadAddrs;
    }

    public UrlModel getNewDownloadAddr() {
        return this.newDownloadAddr;
    }

    public UrlModel getOptimizedCover() {
        return this.optimizedCover;
    }

    public int getPilotLength() {
        return this.pilotLength;
    }

    public String getRatio() {
        return this.ratio;
    }

    public List<BitRate> getRawBitRate() {
        return this.bitRate;
    }

    public UrlModel getReplaceSeriesCover() {
        return this.replaceSeriesCover;
    }

    public UrlModel getResetCover() {
        return this.resetCover;
    }

    public String getSourceId() {
        return this.sourceId;
    }

    public UrlModel getSuffixLogoDownloadAddr() {
        return this.suffixLogoAddr;
    }

    public UrlModel getThumbCover() {
        return this.thumbCover;
    }

    public UrlModel getUIAlikeDownloadAddr() {
        return this.uiAlikeAddr;
    }

    public UrlModel getUniversalCoverUltimate() {
        return this.universalCoverUltimate;
    }

    public int getVideoLength() {
        return this.videoLength;
    }

    public String getVideoModelStrDirectly() {
        return this.dVideoModel;
    }

    public VideoTag getVideoTag() {
        return this.videoTag;
    }

    public List<VideoTag> getVideoTags() {
        return this.videoTags;
    }

    public List<JsonElement> getVideoThumbs() {
        return this.videoThumbs;
    }

    public int getWidth() {
        return this.width;
    }

    public boolean hasEndWaterMark() {
        return this.hasSuffixWaterMark;
    }

    public boolean isCallback() {
        return this.isCallback;
    }

    public boolean isForceUseSoftwareDecode() {
        return this.forceUseSoftwareDecode;
    }

    public boolean isHasWaterMark() {
        return this.hasWaterMark;
    }

    public boolean isNeedSetCookie() {
        return this.needSetCookie;
    }

    public boolean isUseStaticCover() {
        return this.useStaticCover;
    }

    public Aweme getOwnerAweme() {
        return this.b.LIZ();
    }

    public VideoUrlModel getProperPlayAddr() {
        return getPlayAddr();
    }

    public Video() {
    }

    public List<BitRate> getBitRate() {
        if (hasDashBitrate()) {
            return Collections.emptyList();
        }
        return this.bitRate;
    }

    public VideoUrlModel getPlayAddrOrigin() {
        if (checkVideo(this.playAddrH265)) {
            return this.playAddrH265;
        }
        return this.playAddr;
    }

    public String getVideoId() {
        PlayTokenAuth playTokenAuth = this.drmTokenAuth;
        if (playTokenAuth != null) {
            return playTokenAuth.getVid();
        }
        return null;
    }

    public String getVideoIdApiHost() {
        PlayTokenAuth playTokenAuth = this.drmTokenAuth;
        if (playTokenAuth != null) {
            return playTokenAuth.tryGetHost();
        }
        return null;
    }

    public String getVideoIdAuth() {
        PlayTokenAuth playTokenAuth = this.drmTokenAuth;
        if (playTokenAuth != null) {
            return playTokenAuth.getAuth();
        }
        return null;
    }

    public String getVideoIdPToken() {
        PlayTokenAuth playTokenAuth = this.drmTokenAuth;
        if (playTokenAuth != null) {
            return playTokenAuth.getToken();
        }
        return null;
    }

    public int getVideoPlayVersion() {
        PlayTokenAuth playTokenAuth = this.drmTokenAuth;
        if (playTokenAuth != null) {
            return playTokenAuth.getVersion();
        }
        return 1;
    }

    public boolean hasDashBitrate() {
        return getDashVideoInfo().hasDashBitrate();
    }

    public VideoUrlModel getH264PlayAddr() {
        VideoUrlModel videoUrlModel = this.h264PlayAddr;
        if (videoUrlModel != null) {
            long cdnUrlExpired = videoUrlModel.getCdnUrlExpired();
            long j = this.cdnUrlExpired;
            if (cdnUrlExpired != j) {
                this.h264PlayAddr.setCdnUrlExpired(j);
                LIZIZ(this.h264PlayAddr);
            }
        }
        return this.h264PlayAddr;
    }

    public DashVideoInfo getNewDashVideoInfo() {
        String originUri;
        VideoUrlModel videoUrlModel = this.playAddrH265;
        if (videoUrlModel != null) {
            originUri = videoUrlModel.getOriginUri();
        } else {
            VideoUrlModel videoUrlModel2 = this.playAddr;
            if (videoUrlModel2 != null) {
                originUri = videoUrlModel2.getOriginUri();
            } else {
                originUri = "";
            }
        }
        return DashVideoInfo.fromVideo(originUri, this);
    }

    public UrlModel getOriginCover() {
        if (!isOriginCoverValid() && isCoverValid()) {
            return this.cover;
        }
        return this.originCover;
    }

    public VideoUrlModel getPlayAddrH264() {
        LIZ();
        VideoUrlModel videoUrlModel = this.playAddr;
        if (videoUrlModel != null) {
            videoUrlModel.setCodecType(0);
            this.playAddr.setRatio(this.ratio);
        }
        return this.playAddr;
    }

    public VideoUrlModel getPlayAddrH265() {
        LIZ();
        VideoUrlModel videoUrlModel = this.playAddrH265;
        if (videoUrlModel != null) {
            videoUrlModel.setCodecType(1);
            this.playAddrH265.setRatio(this.ratio);
        }
        return this.playAddrH265;
    }

    public boolean hasValidDash() {
        if (getDashVideoInfo() != null && getDashVideoInfo().isValid()) {
            return true;
        }
        return false;
    }

    public boolean isCoverValid() {
        UrlModel urlModel = this.cover;
        if (urlModel == null || urlModel.getUrlList() == null || urlModel.getUrlList().isEmpty()) {
            return false;
        }
        return true;
    }

    public boolean isOriginCoverValid() {
        UrlModel urlModel = this.originCover;
        if (urlModel == null || urlModel.getUrlList() == null || urlModel.getUrlList().isEmpty()) {
            return false;
        }
        return true;
    }

    public DashVideoInfo getDashVideoInfo() {
        String originUri;
        if (this.dashVideoInfo == null) {
            VideoUrlModel videoUrlModel = this.playAddrH265;
            if (videoUrlModel != null) {
                originUri = videoUrlModel.getOriginUri();
            } else {
                VideoUrlModel videoUrlModel2 = this.playAddr;
                if (videoUrlModel2 != null) {
                    originUri = videoUrlModel2.getOriginUri();
                } else {
                    originUri = "";
                }
            }
            this.dashVideoInfo = DashVideoInfo.fromVideo(originUri, this);
        }
        return this.dashVideoInfo;
    }

    public VideoUrlModel getPlayAddr() {
        LIZ();
        VideoUrlModel videoUrlModel = this.playAddrH265;
        if (videoUrlModel != null) {
            videoUrlModel.setCodecType(1);
            this.playAddrH265.setRatio(this.ratio);
        }
        VideoUrlModel videoUrlModel2 = this.playAddr;
        if (videoUrlModel2 != null) {
            videoUrlModel2.setCodecType(0);
            this.playAddr.setRatio(this.ratio);
        }
        if (checkVideo(this.playAddrH265)) {
            return this.playAddrH265;
        }
        return this.playAddr;
    }

    public final void LIZ() {
        VideoUrlModel videoUrlModel = this.playAddrH265;
        if (videoUrlModel != null) {
            List<BitRate> bitRate = videoUrlModel.getBitRate();
            List<BitRate> list = this.bitRate;
            if (bitRate != list) {
                this.playAddrH265.setBitRate(list);
                this.playAddrH265.setAudioBitrate(this.bitRateAudio);
                this.playAddrH265.setMeta(this.meta);
                this.playAddrH265.setBitrateFormat(this.format);
                this.playAddrH265.setDashVideoModelStr(this.dVideoModel);
                this.playAddrH265.setDuration(this.videoLength);
                this.playAddrH265.setCodecType(1);
                this.playAddrH265.setCdnUrlExpired(this.cdnUrlExpired);
                LIZIZ(this.playAddrH265);
                this.playAddrH265.setDashVideoInfo(getDashVideoInfo());
            }
        }
        VideoUrlModel videoUrlModel2 = this.playAddr;
        if (videoUrlModel2 != null) {
            List<BitRate> bitRate2 = videoUrlModel2.getBitRate();
            List<BitRate> list2 = this.bitRate;
            if (bitRate2 != list2) {
                this.playAddr.setBitRate(list2);
                this.playAddr.setAudioBitrate(this.bitRateAudio);
                this.playAddr.setMeta(this.meta);
                this.playAddr.setBitrateFormat(this.format);
                this.playAddr.setDashVideoModelStr(this.dVideoModel);
                this.playAddr.setDuration(this.videoLength);
                this.playAddr.setCodecType(0);
                this.playAddr.setCdnUrlExpired(this.cdnUrlExpired);
                LIZIZ(this.playAddr);
                this.playAddr.setDashVideoInfo(getDashVideoInfo());
            }
        }
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Video{playAddr=");
        sb.append(this.playAddr);
        sb.append(", playAddrH265=");
        sb.append(this.playAddrH265);
        sb.append(", cover=");
        sb.append(this.cover);
        sb.append(", dynamicCover=");
        sb.append(this.dynamicCover);
        sb.append(", intelligentCover=");
        sb.append(this.intelligentCover);
        sb.append(", originCover=");
        sb.append(this.originCover);
        sb.append(", maskCover=");
        sb.append(this.maskCover);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", ratio='");
        sb.append(this.ratio);
        sb.append('\'');
        sb.append(", downloadAddr=");
        sb.append(this.downloadAddr);
        sb.append(", hasWaterMark=");
        sb.append(this.hasWaterMark);
        sb.append(", videoLength=");
        sb.append(this.videoLength);
        sb.append(", bitRate=");
        sb.append(this.bitRate);
        sb.append(", newDownloadAddr=");
        sb.append(this.newDownloadAddr);
        sb.append(", suffixLogoAddr=");
        sb.append(this.suffixLogoAddr);
        sb.append(", hasSuffixWaterMark=");
        sb.append(this.hasSuffixWaterMark);
        sb.append(", needSetCookie=");
        sb.append(this.needSetCookie);
        sb.append(", misc_download_addrs=");
        sb.append(this.miscDownloadAddrs);
        sb.append(", isCallback=");
        sb.append(this.isCallback);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setAnimatedCover(UrlModel urlModel) {
        this.animatedCover = urlModel;
    }

    public void setBitRate(List<BitRate> list) {
        this.bitRate = list;
    }

    public void setCachedOuterCoverSize(int[] iArr) {
        this.cachedOuterCoverSize = iArr;
    }

    public void setCachedOuterCoverUrl(UrlModel urlModel) {
        this.cachedOuterCoverUrl = urlModel;
    }

    public void setCallback(boolean z) {
        this.isCallback = z;
    }

    public void setCover(UrlModel urlModel) {
        this.cover = urlModel;
    }

    public void setDownloadAddr(UrlModel urlModel) {
        this.downloadAddr = urlModel;
    }

    public void setDrmTokenAuth(PlayTokenAuth playTokenAuth) {
        this.drmTokenAuth = playTokenAuth;
    }

    public void setDuration(double d) {
        this.videoLength = (int) d;
    }

    public void setDynamicCover(UrlModel urlModel) {
        this.dynamicCover = urlModel;
    }

    public void setEnableIntertrustDrm(boolean z) {
        this.enableIntertrustDrm = z;
    }

    public void setForceUseSoftwareDecode(boolean z) {
        this.forceUseSoftwareDecode = z;
    }

    public void setHasWaterMark(boolean z) {
        this.hasWaterMark = z;
    }

    public void setHeight(int i) {
        this.height = i;
    }

    public void setHorizonalBlurCover(UrlModel urlModel) {
        this.horizonalBlurCover = urlModel;
    }

    public void setIntelligentCover(UrlModel urlModel) {
        this.intelligentCover = urlModel;
    }

    public void setMaskCover(UrlModel urlModel) {
        this.maskCover = urlModel;
    }

    public void setMediumCover(UrlModel urlModel) {
        this.mediumCover = urlModel;
    }

    public void setMeta(String str) {
        this.meta = str;
    }

    public void setMiscDownloadAddrs(String str) {
        this.miscDownloadAddrs = str;
    }

    public void setNeedSetCookie(boolean z) {
        this.needSetCookie = z;
    }

    public void setNewDownloadAddr(UrlModel urlModel) {
        this.newDownloadAddr = urlModel;
    }

    public void setOptimizedCover(UrlModel urlModel) {
        this.optimizedCover = urlModel;
    }

    public void setOriginCover(UrlModel urlModel) {
        this.originCover = urlModel;
    }

    public void setPlayAddr(VideoUrlModel videoUrlModel) {
        this.playAddr = videoUrlModel;
    }

    public void setPlayAddrH265(VideoUrlModel videoUrlModel) {
        this.playAddrH265 = videoUrlModel;
    }

    public void setRatio(String str) {
        this.ratio = str;
    }

    public void setReplaceSeriesCover(UrlModel urlModel) {
        this.replaceSeriesCover = urlModel;
    }

    public void setResetCover(UrlModel urlModel) {
        this.resetCover = urlModel;
    }

    public void setSourceId(String str) {
        setRationAndSourceId(str);
    }

    public void setThumbCover(UrlModel urlModel) {
        this.thumbCover = urlModel;
    }

    public void setUseStaticCover(boolean z) {
        this.useStaticCover = z;
    }

    public void setVideoLength(int i) {
        this.videoLength = i;
    }

    public void setVideoModelStr(String str) {
        this.dVideoModel = str;
    }

    public void setVideoTag(VideoTag videoTag) {
        this.videoTag = videoTag;
    }

    public void setVideoTags(List<VideoTag> list) {
        this.videoTags = list;
    }

    public void setVideoThumbs(List<JsonElement> list) {
        this.videoThumbs = list;
    }

    public void setWidth(int i) {
        this.width = i;
    }

    public void setExtraInfo(Function1<Bundle, Object> function1) {
        if (this.a == null) {
            this.a = new Bundle();
        }
        function1.invoke(this.a);
    }

    public void setOwnerAweme(Aweme aweme) {
        this.b = new AwemeHolder(aweme);
        if (this.playAddrH265 != null) {
            this.playAddrH265.setOwnerAweme(aweme);
        }
        if (this.playAddr != null) {
            this.playAddr.setOwnerAweme(aweme);
        }
    }

    public final void LIZIZ(VideoUrlModel videoUrlModel) {
        int i;
        int i2;
        if (this.aspectRatio <= 0.0f && (i = this.width) != 0 && (i2 = this.height) != 0) {
            this.aspectRatio = (i * 1.0f) / i2;
        }
        if (videoUrlModel != null) {
            float f = this.aspectRatio;
            if (f > 0.0f) {
                videoUrlModel.setAspectRatio(f);
            }
        }
    }

    public boolean checkVideo(UrlModel urlModel) {
        List<String> urlList;
        if (urlModel == null || (urlList = urlModel.getUrlList()) == null || urlList.isEmpty()) {
            return false;
        }
        Iterator<String> it = urlList.iterator();
        while (it.hasNext()) {
            if (TextUtils.isEmpty(it.next())) {
                it.remove();
            }
        }
        if (urlList.isEmpty() || TextUtils.isEmpty(urlModel.getUri())) {
            return false;
        }
        return true;
    }

    public void setRationAndSourceId(String str) {
        VideoUrlModel videoUrlModel = this.playAddrH265;
        if (videoUrlModel != null) {
            videoUrlModel.setRatio(this.ratio);
            videoUrlModel.setSourceId(str);
            videoUrlModel.setCodecType(1);
        }
        VideoUrlModel videoUrlModel2 = this.playAddr;
        if (videoUrlModel2 != null) {
            videoUrlModel2.setRatio(this.ratio);
            videoUrlModel2.setSourceId(str);
            videoUrlModel2.setCodecType(0);
        }
        VideoUrlModel videoUrlModel3 = this.h264PlayAddr;
        if (videoUrlModel3 != null) {
            videoUrlModel3.setRatio(this.ratio);
            videoUrlModel3.setSourceId(str);
            videoUrlModel3.setCodecType(0);
        }
        this.sourceId = str;
    }

    public void setDashVideoInfo(DashVideoInfo dashVideoInfo) {
        if (dashVideoInfo != null && dashVideoInfo.isValid()) {
            this.dashVideoInfo = dashVideoInfo;
            if (dashVideoInfo.hasDashBitrate()) {
                this.bitRate = dashVideoInfo.getVideoBitrates();
                this.bitRateAudio = dashVideoInfo.getAudioBitrates();
                this.meta = dashVideoInfo.getMeta();
                this.videoLength = (int) dashVideoInfo.getDuration();
                this.format = dashVideoInfo.getFormat();
            }
            if (!TextUtils.isEmpty(dashVideoInfo.getVideoModelStrDirectly())) {
                this.dVideoModel = dashVideoInfo.getVideoModelStrDirectly();
                return;
            }
            return;
        }
        if (!getDashVideoInfo().isValid()) {
            return;
        }
        if (getDashVideoInfo().hasDashBitrate()) {
            this.bitRate = new ArrayList();
            this.bitRateAudio = new ArrayList();
            this.format = "mp4";
        }
        if (!TextUtils.isEmpty(getDashVideoInfo().getVideoModelStrDirectly())) {
            this.dVideoModel = "";
        }
        this.dashVideoInfo = DashVideoInfo.invalidInfo();
    }

    public Video(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        this.playAddr = (VideoUrlModel) parcel.readParcelable(VideoUrlModel.class.getClassLoader());
        this.playAddrH265 = (VideoUrlModel) parcel.readParcelable(VideoUrlModel.class.getClassLoader());
        this.h264PlayAddr = (VideoUrlModel) parcel.readParcelable(VideoUrlModel.class.getClassLoader());
        this.cover = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.horizonalBlurCover = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.replaceSeriesCover = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.dVideoModel = parcel.readString();
        this.dashVideoInfo = (DashVideoInfo) parcel.readParcelable(DashVideoInfo.class.getClassLoader());
        new GsonParcelAdapter();
        this.videoThumbs = ((GsonParcelAdapter.Wrapper) GsonProtectorUtils.fromJson(GsonProvider.CC.get().getGson(), parcel.readString(), GsonParcelAdapter.Wrapper.class)).data;
        this.drmTokenAuth = (PlayTokenAuth) parcel.readParcelable(PlayTokenAuth.class.getClassLoader());
        this.intelligentCover = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.dynamicCover = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.resetCover = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.animatedCover = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.originCover = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.maskCover = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.thumbCover = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.mediumCover = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.optimizedCover = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.height = parcel.readInt();
        this.width = parcel.readInt();
        this.ratio = parcel.readString();
        this.downloadAddr = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.hasWaterMark = z;
        this.videoLength = parcel.readInt();
        this.bitRate = parcel.createTypedArrayList(BitRate.CREATOR);
        this.newDownloadAddr = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.suffixLogoAddr = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.uiAlikeAddr = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.hasSuffixWaterMark = z2;
        this.captionDownloadAddr = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.needSetCookie = z3;
        this.videoTag = (VideoTag) parcel.readParcelable(VideoTag.class.getClassLoader());
        this.videoTags = parcel.createTypedArrayList(VideoTag.CREATOR);
        this.miscDownloadAddrs = parcel.readString();
        if (parcel.readByte() != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.enableIntertrustDrm = z4;
        this.pilotLength = parcel.readInt();
        this.cachedOuterCoverUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.cachedOuterCoverSize = parcel.createIntArray();
        if (parcel.readByte() != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.isCallback = z5;
        if (parcel.readByte() != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.useStaticCover = z6;
        this.meta = parcel.readString();
        this.afterfeedContinueTime = parcel.readInt();
        this.forceUseSoftwareDecode = parcel.readByte() != 0;
        this.sourceId = parcel.readString();
        this.aspectRatio = parcel.readFloat();
        this.playAddrLowbr = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.isH265 = null;
        } else {
            this.isH265 = Integer.valueOf(parcel.readInt());
        }
        this.cdnUrlExpired = parcel.readLong();
        if (parcel.readByte() == 0) {
            this.isLongVideo = null;
        } else {
            this.isLongVideo = Integer.valueOf(parcel.readInt());
        }
        this.playAddrBytevc1 = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.isBytevc1 = null;
        } else {
            this.isBytevc1 = Integer.valueOf(parcel.readInt());
        }
        this.blurCover = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.aicover = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.isSourceHdr = null;
        } else {
            this.isSourceHdr = Integer.valueOf(parcel.readInt());
        }
        this.audio = (AudioStruct) parcel.readParcelable(AudioStruct.class.getClassLoader());
        this.maxCropInfo = (FullscreenMaxCropInfo) parcel.readParcelable(FullscreenMaxCropInfo.class.getClassLoader());
        this.longVideoRealDuration = parcel.readInt();
        this.playAuthToken = parcel.readString();
        this.extractedFrame = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.vsizeCover = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.bitRateAudio = parcel.createTypedArrayList(BitrateAudioStruct.CREATOR);
        this.yCover = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.yCoverHor = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.format = parcel.readString();
        this.videoSharpInfo = (VideoSharpInfo) parcel.readParcelable(VideoSharpInfo.class.getClassLoader());
        this.wannaCover = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.dualColumnCover = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.universalCoverUltimate = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.universalCoverHorizontal = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.universalCoverVertical = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.playAddr, i);
        parcel.writeParcelable(this.playAddrH265, i);
        parcel.writeParcelable(this.h264PlayAddr, i);
        parcel.writeParcelable(this.cover, i);
        parcel.writeParcelable(this.horizonalBlurCover, i);
        parcel.writeParcelable(this.replaceSeriesCover, i);
        parcel.writeString(this.dVideoModel);
        parcel.writeParcelable(this.dashVideoInfo, i);
        new GsonParcelAdapter();
        List<JsonElement> list = this.videoThumbs;
        GsonParcelAdapter.Wrapper wrapper = new GsonParcelAdapter.Wrapper();
        wrapper.data = list;
        parcel.writeString(GsonProtectorUtils.toJson(GsonProvider.CC.get().getGson(), wrapper));
        parcel.writeParcelable(this.drmTokenAuth, i);
        parcel.writeParcelable(this.intelligentCover, i);
        parcel.writeParcelable(this.dynamicCover, i);
        parcel.writeParcelable(this.resetCover, i);
        parcel.writeParcelable(this.animatedCover, i);
        parcel.writeParcelable(this.originCover, i);
        parcel.writeParcelable(this.maskCover, i);
        parcel.writeParcelable(this.thumbCover, i);
        parcel.writeParcelable(this.mediumCover, i);
        parcel.writeParcelable(this.optimizedCover, i);
        parcel.writeInt(this.height);
        parcel.writeInt(this.width);
        parcel.writeString(this.ratio);
        parcel.writeParcelable(this.downloadAddr, i);
        parcel.writeByte(this.hasWaterMark ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.videoLength);
        parcel.writeTypedList(this.bitRate);
        parcel.writeParcelable(this.newDownloadAddr, i);
        parcel.writeParcelable(this.suffixLogoAddr, i);
        parcel.writeParcelable(this.uiAlikeAddr, i);
        parcel.writeByte(this.hasSuffixWaterMark ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.captionDownloadAddr, i);
        parcel.writeByte(this.needSetCookie ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.videoTag, i);
        parcel.writeTypedList(this.videoTags);
        parcel.writeString(this.miscDownloadAddrs);
        parcel.writeByte(this.enableIntertrustDrm ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.pilotLength);
        parcel.writeParcelable(this.cachedOuterCoverUrl, i);
        parcel.writeIntArray(this.cachedOuterCoverSize);
        parcel.writeByte(this.isCallback ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.useStaticCover ? (byte) 1 : (byte) 0);
        parcel.writeString(this.meta);
        parcel.writeInt(this.afterfeedContinueTime);
        parcel.writeByte(this.forceUseSoftwareDecode ? (byte) 1 : (byte) 0);
        parcel.writeString(this.sourceId);
        parcel.writeFloat(this.aspectRatio);
        parcel.writeParcelable(this.playAddrLowbr, i);
        if (this.isH265 == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.isH265.intValue());
        }
        parcel.writeLong(this.cdnUrlExpired);
        if (this.isLongVideo == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.isLongVideo.intValue());
        }
        parcel.writeParcelable(this.playAddrBytevc1, i);
        if (this.isBytevc1 == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.isBytevc1.intValue());
        }
        parcel.writeParcelable(this.blurCover, i);
        parcel.writeParcelable(this.aicover, i);
        if (this.isSourceHdr == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.isSourceHdr.intValue());
        }
        parcel.writeParcelable(this.audio, i);
        parcel.writeParcelable(this.maxCropInfo, i);
        parcel.writeInt(this.longVideoRealDuration);
        parcel.writeString(this.playAuthToken);
        parcel.writeParcelable(this.extractedFrame, i);
        parcel.writeParcelable(this.vsizeCover, i);
        parcel.writeTypedList(this.bitRateAudio);
        parcel.writeParcelable(this.yCover, i);
        parcel.writeParcelable(this.yCoverHor, i);
        parcel.writeString(this.format);
        parcel.writeParcelable(this.videoSharpInfo, i);
        parcel.writeParcelable(this.wannaCover, i);
        parcel.writeParcelable(this.dualColumnCover, i);
        parcel.writeParcelable(this.universalCoverUltimate, i);
        parcel.writeParcelable(this.universalCoverHorizontal, i);
        parcel.writeParcelable(this.universalCoverVertical, i);
    }
}
