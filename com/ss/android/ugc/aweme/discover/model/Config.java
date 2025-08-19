package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class Config implements Serializable {

    @SerializedName("cover_video")
    public Aweme aweme;

    @SerializedName("banner")
    public MovieBanner banner;

    @SerializedName("bg_color")
    public String bgColor;

    @SerializedName("center_color")
    public String centerColor;

    @SerializedName("center_color_ratio")
    public Float centerColorRatio;

    @SerializedName("cid")
    public String cid;

    @SerializedName("name")
    public String name;

    @SerializedName("type")
    public Integer videoType;

    public final Config copy(String str, String str2, Aweme aweme, MovieBanner movieBanner, String str3, String str4, Float f, Integer num) {
        return new Config(str, str2, aweme, movieBanner, str3, str4, f, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Config)) {
            return false;
        }
        Config config = (Config) obj;
        return Intrinsics.areEqual(this.cid, config.cid) && Intrinsics.areEqual(this.name, config.name) && Intrinsics.areEqual(this.aweme, config.aweme) && Intrinsics.areEqual(this.banner, config.banner) && Intrinsics.areEqual(this.bgColor, config.bgColor) && Intrinsics.areEqual(this.centerColor, config.centerColor) && Intrinsics.areEqual((Object) this.centerColorRatio, (Object) config.centerColorRatio) && Intrinsics.areEqual(this.videoType, config.videoType);
    }

    public int hashCode() {
        String str = this.cid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.name;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Aweme aweme = this.aweme;
        int iHashCode3 = (iHashCode2 + (aweme == null ? 0 : aweme.hashCode())) * 31;
        MovieBanner movieBanner = this.banner;
        int iHashCode4 = (iHashCode3 + (movieBanner == null ? 0 : movieBanner.hashCode())) * 31;
        String str3 = this.bgColor;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.centerColor;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Float f = this.centerColorRatio;
        int iHashCode7 = (iHashCode6 + (f == null ? 0 : f.hashCode())) * 31;
        Integer num = this.videoType;
        return iHashCode7 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(cid=");
        sb.append(this.cid);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", aweme=");
        sb.append(this.aweme);
        sb.append(", banner=");
        sb.append(this.banner);
        sb.append(", bgColor=");
        sb.append(this.bgColor);
        sb.append(", centerColor=");
        sb.append(this.centerColor);
        sb.append(", centerColorRatio=");
        sb.append(this.centerColorRatio);
        sb.append(", videoType=");
        sb.append(this.videoType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Aweme getAweme() {
        return this.aweme;
    }

    public final MovieBanner getBanner() {
        return this.banner;
    }

    public final String getBgColor() {
        return this.bgColor;
    }

    public final String getCenterColor() {
        return this.centerColor;
    }

    public final Float getCenterColorRatio() {
        return this.centerColorRatio;
    }

    public final String getCid() {
        return this.cid;
    }

    public final String getName() {
        return this.name;
    }

    public final Integer getVideoType() {
        return this.videoType;
    }

    public Config() {
        this("", "", null, null, "", "", Float.valueOf(0.0f), 0);
    }

    public final void setAweme(Aweme aweme) {
        this.aweme = aweme;
    }

    public final void setBanner(MovieBanner movieBanner) {
        this.banner = movieBanner;
    }

    public final void setBgColor(String str) {
        this.bgColor = str;
    }

    public final void setCenterColor(String str) {
        this.centerColor = str;
    }

    public final void setCenterColorRatio(Float f) {
        this.centerColorRatio = f;
    }

    public final void setCid(String str) {
        this.cid = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setVideoType(Integer num) {
        this.videoType = num;
    }

    public Config(String str, String str2, Aweme aweme, MovieBanner movieBanner, String str3, String str4, Float f, Integer num) {
        this.cid = str;
        this.name = str2;
        this.aweme = aweme;
        this.banner = movieBanner;
        this.bgColor = str3;
        this.centerColor = str4;
        this.centerColorRatio = f;
        this.videoType = num;
    }
}
