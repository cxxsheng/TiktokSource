package com.ss.android.ugc.aweme.im.bullet.bean;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes29.dex */
public class ExtraInfo implements Serializable {

    @SerializedName("aweme_info")
    public AwemeInfo awemeInfo;

    @SerializedName("biz_info")
    public Map<String, String> bizInfo;

    @SerializedName("live_info")
    public LiveInfo liveInfo;

    @SerializedName("log_info")
    public Map<String, String> logInfo;

    @SerializedName("server_time")
    public Long serverTime;

    @SerializedName("share_merge_context")
    public String shareMergeContext;

    @SerializedName("share_merge_message_path")
    public String shareMergeOpenPath;

    public final AwemeInfo getAwemeInfo() {
        return this.awemeInfo;
    }

    public final Map<String, String> getBizInfo() {
        return this.bizInfo;
    }

    public final LiveInfo getLiveInfo() {
        return this.liveInfo;
    }

    public final Map<String, String> getLogInfo() {
        return this.logInfo;
    }

    public final Long getServerTime() {
        return this.serverTime;
    }

    public final String getShareMergeContext() {
        return this.shareMergeContext;
    }

    public final String getShareMergeOpenPath() {
        return this.shareMergeOpenPath;
    }

    public ExtraInfo() {
        this(null, null, null, null, null, null, null);
    }

    public final void setAwemeInfo(AwemeInfo awemeInfo) {
        this.awemeInfo = awemeInfo;
    }

    public final void setBizInfo(Map<String, String> map) {
        this.bizInfo = map;
    }

    public final void setLiveInfo(LiveInfo liveInfo) {
        this.liveInfo = liveInfo;
    }

    public final void setLogInfo(Map<String, String> map) {
        this.logInfo = map;
    }

    public final void setServerTime(Long l) {
        this.serverTime = l;
    }

    public final void setShareMergeContext(String str) {
        this.shareMergeContext = str;
    }

    public final void setShareMergeOpenPath(String str) {
        this.shareMergeOpenPath = str;
    }

    public ExtraInfo(AwemeInfo awemeInfo, Map<String, String> map, String str, String str2, Long l, Map<String, String> map2, LiveInfo liveInfo) {
        this.awemeInfo = awemeInfo;
        this.logInfo = map;
        this.shareMergeContext = str;
        this.shareMergeOpenPath = str2;
        this.serverTime = l;
        this.bizInfo = map2;
        this.liveInfo = liveInfo;
    }
}
