package com.ss.android.ugc.aweme.profile.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes5.dex */
public class AvatarUri {
    public List<String> localUrlList;

    @SerializedName("secure_frame_uri")
    public String secureFrameUri;

    @SerializedName("update_avatar_extra_param")
    public UpdateAvatarExtraParam updateAvatarExtraParam;

    @SerializedName("uri")
    public String uri;

    @SerializedName("url_list")
    public List<String> urlList;

    public List<String> getLocalUrlList() {
        return this.localUrlList;
    }

    public String getSecureFrameUri() {
        return this.secureFrameUri;
    }

    public UpdateAvatarExtraParam getUpdateAvatarExtraParam() {
        return this.updateAvatarExtraParam;
    }

    public String getUri() {
        return this.uri;
    }

    public List<String> getUrlList() {
        return this.urlList;
    }

    public void setLocalUrlList(List<String> list) {
        this.localUrlList = list;
    }

    public void setSecureFrameUri(String str) {
        this.secureFrameUri = str;
    }

    public void setUpdateAvatarExtraParam(UpdateAvatarExtraParam updateAvatarExtraParam) {
        this.updateAvatarExtraParam = updateAvatarExtraParam;
    }

    public void setUri(String str) {
        this.uri = str;
    }

    public void setUrlList(List<String> list) {
        this.urlList = list;
    }
}
