package com.bytedance.creativex.stickpoint.core;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes32.dex */
public class CXStickPointMusic implements Serializable {

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;

    @SerializedName("id_str")
    public String mid;

    @SerializedName("music_url")
    public UrlModel musicUrl;

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public String path;

    @SerializedName("stick_point_music_alg")
    public CXStickPointMusicAlg stickPointMusicAlg = new CXStickPointMusicAlg();

    public String getExtra() {
        return this.extra;
    }

    public String getMusicId() {
        return this.mid;
    }

    public String getPath() {
        return this.path;
    }

    public CXStickPointMusicAlg getStickPointMusicAlg() {
        return this.stickPointMusicAlg;
    }

    public void setExtra(String str) {
        this.extra = str;
    }

    public void setMusicId(String str) {
        this.mid = str;
    }

    public void setPath(String str) {
        this.path = str;
    }

    public void setStickPointMusicAlg(CXStickPointMusicAlg cXStickPointMusicAlg) {
        this.stickPointMusicAlg = cXStickPointMusicAlg;
    }
}
