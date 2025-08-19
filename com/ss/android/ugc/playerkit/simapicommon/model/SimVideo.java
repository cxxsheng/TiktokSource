package com.ss.android.ugc.playerkit.simapicommon.model;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.coremedia.iso.boxes.MetaBox;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.playerkit.model.MetaInfo;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes36.dex */
public class SimVideo implements Serializable {

    @SerializedName("bit_rate_audio")
    public List<SimAudioBitrate> audioBitrate;

    @SerializedName("bit_rate")
    public List<SimBitRate> bitRate;
    public String bitrateFormat;

    @SerializedName("cdn_url_expired")
    public long cdnUrlExpired;

    @SerializedName("cla_info")
    public ClaInfo claInfo;
    public boolean coldBoot;

    @SerializedName("video_model")
    public String dVideoModel;
    public SimDashVideoInfo dashVideoInfo;

    @SerializedName("token_auth")
    public SimPlayTokenAuth drmTokenAuth;

    @SerializedName("is_drm_source")
    public boolean enableIntertrustDrm;

    @SerializedName("play_addr_h264")
    public SimVideoUrlModel h264PlayAddr;

    @SerializedName("height")
    public int height;

    @SerializedName("is_bytevc1")
    public Integer isBytevc1;

    @SerializedName("is_long_video")
    public Integer isLongVideo;

    @SerializedName(MetaBox.TYPE)
    public String meta;
    public MetaInfo metaInfo;

    @SerializedName("need_set_token")
    public boolean needSetCookie;
    public Object origin;
    public SimVideoUrlModel playAddr;
    public SimVideoUrlModel playAddrBytevc1;

    @SerializedName("play_addr_lowbr")
    public SimUrlModel playAddrLowbr;

    @SerializedName("ratio")
    public String ratio;
    public boolean silentPlay;
    public String sourceId;

    @SerializedName("duration")
    public int videoLength;

    @SerializedName("big_thumbs")
    public List<JsonElement> videoThumbs;

    @SerializedName("width")
    public int width;

    public boolean isLowBr() {
        return false;
    }

    public boolean enableIntertrustDrm() {
        return this.enableIntertrustDrm;
    }

    public List<SimAudioBitrate> getAudioBitRate() {
        return this.audioBitrate;
    }

    public String getBitrateFormat() {
        return this.bitrateFormat;
    }

    public ClaInfo getClaInfo() {
        return this.claInfo;
    }

    public SimPlayTokenAuth getDrmTokenAuth() {
        return this.drmTokenAuth;
    }

    public int getDuration() {
        return this.videoLength;
    }

    public SimVideoUrlModel getH264PlayAddr() {
        return this.h264PlayAddr;
    }

    public int getHeight() {
        return this.height;
    }

    public Integer getIsBytevc1() {
        return this.isBytevc1;
    }

    public String getMeta() {
        return this.meta;
    }

    public String getRatio() {
        return this.ratio;
    }

    public List<SimBitRate> getRawBitrate() {
        return this.bitRate;
    }

    public String getSourceId() {
        return this.sourceId;
    }

    public int getVideoLength() {
        return this.videoLength;
    }

    public String getVideoModelStrDirectly() {
        return this.dVideoModel;
    }

    public List<JsonElement> getVideoThumbs() {
        return this.videoThumbs;
    }

    public int getWidth() {
        return this.width;
    }

    public boolean isColdBoot() {
        return this.coldBoot;
    }

    public boolean isNeedSetCookie() {
        return this.needSetCookie;
    }

    public boolean isSilentPlay() {
        return this.silentPlay;
    }

    public SimVideoUrlModel getProperPlayAddr() {
        return getPlayAddr();
    }

    public List<SimBitRate> getBitRate() {
        if (hasDashBitrate()) {
            return Collections.emptyList();
        }
        return this.bitRate;
    }

    public List<SimBitRate> getDashVideoBitRate() {
        if (hasDashBitrate()) {
            return this.bitRate;
        }
        return null;
    }

    public MetaInfo getMetaInfo() {
        MetaInfo metaInfo = this.metaInfo;
        if (metaInfo == null) {
            MetaInfo metaInfo2 = getMetaInfo(this);
            this.metaInfo = metaInfo2;
            return metaInfo2;
        }
        return metaInfo;
    }

    public String getVideoIdAuth() {
        SimPlayTokenAuth simPlayTokenAuth = this.drmTokenAuth;
        if (simPlayTokenAuth != null) {
            return simPlayTokenAuth.getAuth();
        }
        return null;
    }

    public boolean hasDashBitrate() {
        return getDashVideoInfo().hasDashBitrate();
    }

    public SimVideoUrlModel getPlayAddrBytevc1() {
        LIZ();
        SimVideoUrlModel simVideoUrlModel = this.playAddrBytevc1;
        if (simVideoUrlModel != null) {
            simVideoUrlModel.setCodecType(1);
            this.playAddrBytevc1.setRatio(this.ratio);
        }
        return this.playAddrBytevc1;
    }

    public SimVideoUrlModel getPlayAddrH264() {
        LIZ();
        SimVideoUrlModel simVideoUrlModel = this.playAddr;
        if (simVideoUrlModel != null) {
            simVideoUrlModel.setCodecType(0);
            this.playAddr.setRatio(this.ratio);
        }
        return this.playAddr;
    }

    public boolean hasValidDash() {
        if (getDashVideoInfo() != null && getDashVideoInfo().isValid()) {
            return true;
        }
        return false;
    }

    public SimDashVideoInfo getDashVideoInfo() {
        String originUri;
        if (this.dashVideoInfo == null) {
            SimVideoUrlModel simVideoUrlModel = this.playAddrBytevc1;
            if (simVideoUrlModel != null) {
                originUri = simVideoUrlModel.getOriginUri();
            } else {
                SimVideoUrlModel simVideoUrlModel2 = this.playAddr;
                if (simVideoUrlModel2 != null) {
                    originUri = simVideoUrlModel2.getOriginUri();
                } else {
                    originUri = "";
                }
            }
            this.dashVideoInfo = SimDashVideoInfo.fromVideo(originUri, this);
        }
        return this.dashVideoInfo;
    }

    public SimVideoUrlModel getPlayAddr() {
        LIZ();
        SimVideoUrlModel simVideoUrlModel = this.playAddrBytevc1;
        if (simVideoUrlModel != null) {
            simVideoUrlModel.setCodecType(1);
            this.playAddrBytevc1.setRatio(this.ratio);
        }
        SimVideoUrlModel simVideoUrlModel2 = this.playAddr;
        if (simVideoUrlModel2 != null) {
            simVideoUrlModel2.setCodecType(0);
            this.playAddr.setRatio(this.ratio);
        }
        if (checkVideo(this.playAddrBytevc1)) {
            return this.playAddrBytevc1;
        }
        return this.playAddr;
    }

    public int getVidPlayVersion() {
        SimPlayTokenAuth simPlayTokenAuth = this.drmTokenAuth;
        if (simPlayTokenAuth != null && simPlayTokenAuth.isValid()) {
            return this.drmTokenAuth.getVersion();
        }
        if (getMetaInfo().getVidToken() != null) {
            return getMetaInfo().getVidToken().getVersion();
        }
        return 1;
    }

    public String getVideoId() {
        SimPlayTokenAuth simPlayTokenAuth = this.drmTokenAuth;
        if (simPlayTokenAuth != null && simPlayTokenAuth.isValid()) {
            return this.drmTokenAuth.getVid();
        }
        if (getMetaInfo().getVidToken() != null) {
            return getMetaInfo().getVidToken().getVid();
        }
        return null;
    }

    public String getVideoIdApiHost() {
        SimPlayTokenAuth simPlayTokenAuth = this.drmTokenAuth;
        if (simPlayTokenAuth != null && simPlayTokenAuth.isValid()) {
            return this.drmTokenAuth.tryGetHost();
        }
        if (getMetaInfo().getVidToken() != null) {
            return getMetaInfo().getVidToken().tryGetHost();
        }
        return null;
    }

    public String getVideoIdPToken() {
        SimPlayTokenAuth simPlayTokenAuth = this.drmTokenAuth;
        if (simPlayTokenAuth != null && simPlayTokenAuth.isValid()) {
            return this.drmTokenAuth.getToken();
        }
        if (getMetaInfo().getVidToken() != null) {
            return getMetaInfo().getVidToken().getToken();
        }
        return null;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SimVideo{playAddr=");
        sb.append(getPlayAddr());
        sb.append(", height=");
        sb.append(this.height);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", ratio='");
        sb.append(this.ratio);
        sb.append(", videoLength=");
        sb.append(this.videoLength);
        sb.append(", needSetCookie=");
        sb.append(this.needSetCookie);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void LIZ() {
        SimVideoUrlModel simVideoUrlModel = this.playAddrBytevc1;
        if (simVideoUrlModel != null) {
            List<SimBitRate> bitRate = simVideoUrlModel.getBitRate();
            List<SimBitRate> list = this.bitRate;
            if (bitRate != list) {
                this.playAddrBytevc1.setBitRate(list);
                this.playAddrBytevc1.setAudioBitRate(this.audioBitrate);
                this.playAddrBytevc1.setDuration(this.videoLength);
                this.playAddrBytevc1.setCodecType(1);
                this.playAddrBytevc1.setMeta(this.meta);
                this.playAddrBytevc1.setBitrateFormat(this.bitrateFormat);
                this.playAddrBytevc1.setDashVideoModelStr(this.dVideoModel);
                this.playAddrBytevc1.setDashVideoInfo(getDashVideoInfo());
            }
        }
        SimVideoUrlModel simVideoUrlModel2 = this.playAddr;
        if (simVideoUrlModel2 != null) {
            List<SimBitRate> bitRate2 = simVideoUrlModel2.getBitRate();
            List<SimBitRate> list2 = this.bitRate;
            if (bitRate2 != list2) {
                this.playAddr.setBitRate(list2);
                this.playAddr.setAudioBitRate(this.audioBitrate);
                this.playAddr.setDuration(this.videoLength);
                this.playAddr.setCodecType(0);
                this.playAddr.setMeta(this.meta);
                this.playAddr.setBitrateFormat(this.bitrateFormat);
                this.playAddr.setDashVideoModelStr(this.dVideoModel);
                this.playAddr.setDashVideoInfo(getDashVideoInfo());
            }
        }
    }

    public void setAudioBitRate(List<SimAudioBitrate> list) {
        this.audioBitrate = list;
    }

    public void setBitRate(List<SimBitRate> list) {
        this.bitRate = list;
    }

    public void setBitrateFormat(String str) {
        this.bitrateFormat = str;
    }

    public void setClaInfo(ClaInfo claInfo) {
        this.claInfo = claInfo;
    }

    public void setColdBoot(boolean z) {
        this.coldBoot = z;
    }

    public void setDrmTokenAuth(SimPlayTokenAuth simPlayTokenAuth) {
        this.drmTokenAuth = simPlayTokenAuth;
    }

    public void setDuration(double d) {
        this.videoLength = (int) d;
    }

    public void setEnableIntertrustDrm(boolean z) {
        this.enableIntertrustDrm = z;
    }

    public void setHeight(int i) {
        this.height = i;
    }

    public void setIsBytevc1(Integer num) {
        this.isBytevc1 = num;
    }

    public void setMeta(String str) {
        this.meta = str;
    }

    public void setNeedSetCookie(boolean z) {
        this.needSetCookie = z;
    }

    public void setPlayAddr(SimVideoUrlModel simVideoUrlModel) {
        this.playAddr = simVideoUrlModel;
    }

    public void setPlayAddrBytevc1(SimVideoUrlModel simVideoUrlModel) {
        this.playAddrBytevc1 = simVideoUrlModel;
    }

    public void setPlayAddrH264(SimVideoUrlModel simVideoUrlModel) {
        this.h264PlayAddr = simVideoUrlModel;
    }

    public void setRatio(String str) {
        this.ratio = str;
    }

    public void setSilentPlay(boolean z) {
        this.silentPlay = z;
    }

    public void setSourceId(String str) {
        setRationAndSourceId(str);
    }

    public void setVideoLength(int i) {
        this.videoLength = i;
    }

    public void setVideoModelStr(String str) {
        this.dVideoModel = str;
    }

    public void setVideoThumbs(List<JsonElement> list) {
        this.videoThumbs = list;
    }

    public void setWidth(int i) {
        this.width = i;
    }

    public static MetaInfo getMetaInfo(SimVideo simVideo) {
        if (simVideo == null) {
            return MetaInfo.from(null);
        }
        if (TextUtils.isEmpty(simVideo.getMeta())) {
            return MetaInfo.from(null);
        }
        return MetaInfo.from(simVideo.getMeta());
    }

    public void setRationAndSourceId(String str) {
        SimVideoUrlModel simVideoUrlModel = this.playAddrBytevc1;
        if (simVideoUrlModel != null) {
            simVideoUrlModel.setRatio(this.ratio);
            simVideoUrlModel.setSourceId(str);
            this.playAddrBytevc1.setCodecType(1);
        }
        SimVideoUrlModel simVideoUrlModel2 = this.playAddr;
        if (simVideoUrlModel2 != null) {
            simVideoUrlModel2.setRatio(this.ratio);
            simVideoUrlModel2.setSourceId(str);
            this.playAddr.setCodecType(0);
        }
        this.sourceId = str;
    }

    public boolean checkVideo(SimUrlModel simUrlModel) {
        List<String> urlList;
        if (simUrlModel == null || (urlList = simUrlModel.getUrlList()) == null || urlList.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : urlList) {
            if (!TextUtils.isEmpty(str)) {
                arrayList.add(str);
            }
        }
        simUrlModel.setUrlList(arrayList);
        if (urlList.isEmpty() || TextUtils.isEmpty(simUrlModel.getUri())) {
            return false;
        }
        return true;
    }

    public void setDashVideoInfo(SimDashVideoInfo simDashVideoInfo) {
        if (simDashVideoInfo != null && simDashVideoInfo.isValid()) {
            this.dashVideoInfo = simDashVideoInfo;
            if (simDashVideoInfo.hasDashBitrate()) {
                this.bitRate = simDashVideoInfo.getVideoBitrates();
                this.audioBitrate = simDashVideoInfo.getAudioBitrates();
                this.meta = simDashVideoInfo.getMeta();
                this.videoLength = (int) simDashVideoInfo.getDuration();
                this.bitrateFormat = simDashVideoInfo.getFormat();
            }
            if (!TextUtils.isEmpty(simDashVideoInfo.getVideoModelStrDirectly())) {
                this.dVideoModel = simDashVideoInfo.getVideoModelStrDirectly();
                return;
            }
            return;
        }
        if (!getDashVideoInfo().isValid()) {
            return;
        }
        if (getDashVideoInfo().hasDashBitrate()) {
            this.bitRate = new ArrayList();
            this.audioBitrate = new ArrayList();
            this.bitrateFormat = "mp4";
        }
        if (!TextUtils.isEmpty(getDashVideoInfo().getVideoModelStrDirectly())) {
            this.dVideoModel = "";
        }
        this.dashVideoInfo = SimDashVideoInfo.invalidInfo();
    }
}
