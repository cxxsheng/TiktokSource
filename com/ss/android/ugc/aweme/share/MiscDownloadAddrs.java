package com.ss.android.ugc.aweme.share;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import java.io.Serializable;

/* loaded from: classes36.dex */
public class MiscDownloadAddrs implements Serializable {

    @SerializedName("lite")
    public VideoUrlModel liteDownloadAddr;

    @SerializedName("snapchat")
    public VideoUrlModel snapchatDownloadAddr;

    @SerializedName("suffix_scene")
    public VideoUrlModel suffixSceneDownloadAddr;

    public VideoUrlModel getLiteDownloadAddr() {
        return this.liteDownloadAddr;
    }

    public VideoUrlModel getSnapchatDownloadAddr() {
        return this.snapchatDownloadAddr;
    }

    public VideoUrlModel getSuffixSceneDownloadAddr() {
        return this.suffixSceneDownloadAddr;
    }

    public void setLiteDownloadAddr(VideoUrlModel videoUrlModel) {
        this.liteDownloadAddr = videoUrlModel;
    }

    public void setSnapchatDownloadAddr(VideoUrlModel videoUrlModel) {
        this.snapchatDownloadAddr = videoUrlModel;
    }

    public void setSuffixSceneDownloadAddr(VideoUrlModel videoUrlModel) {
        this.suffixSceneDownloadAddr = videoUrlModel;
    }
}
