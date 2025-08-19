package com.ss.android.ugc.aweme.feed.model;

import O.O;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class FeedNormalLikeEggData implements Serializable {

    @SerializedName("appear_count_down")
    public long appearCountDown;

    @SerializedName("disappear_count_down")
    public long disappearCountDown;

    @SerializedName("has_bottom_effect")
    public boolean hasBottomEffect;

    @SerializedName("like_button_animation_url")
    public String likeButtonAnimationUrl;

    @SerializedName("like_egg_alpha_video")
    public String likeEggAlphaVideo;

    @SerializedName("like_egg_bottom_desc")
    public String likeEggBottomDesc;

    @SerializedName("like_egg_bottom_desc_color")
    public String likeEggBottomDescColor;

    @SerializedName("like_egg_bottom_desc_position")
    public int likeEggBottomDescPosition;

    @SerializedName("like_egg_top_desc")
    public String likeEggTopDesc;

    @SerializedName("like_egg_top_desc_color")
    public String likeEggTopDescColor;

    @SerializedName("like_egg_top_desc_position")
    public int likeEggTopDescPosition;

    @SerializedName("like_icon_title")
    public String likeIconTitle;

    @SerializedName("need_append_user_name")
    public boolean needAppendUserName;

    public final FeedNormalLikeEggData copy(String str, String str2, long j, long j2, String str3, boolean z, String str4, int i, String str5, String str6, int i2, String str7, boolean z2) {
        return new FeedNormalLikeEggData(str, str2, j, j2, str3, z, str4, i, str5, str6, i2, str7, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeedNormalLikeEggData)) {
            return false;
        }
        FeedNormalLikeEggData feedNormalLikeEggData = (FeedNormalLikeEggData) obj;
        return Intrinsics.areEqual(this.likeIconTitle, feedNormalLikeEggData.likeIconTitle) && Intrinsics.areEqual(this.likeButtonAnimationUrl, feedNormalLikeEggData.likeButtonAnimationUrl) && this.appearCountDown == feedNormalLikeEggData.appearCountDown && this.disappearCountDown == feedNormalLikeEggData.disappearCountDown && Intrinsics.areEqual(this.likeEggAlphaVideo, feedNormalLikeEggData.likeEggAlphaVideo) && this.needAppendUserName == feedNormalLikeEggData.needAppendUserName && Intrinsics.areEqual(this.likeEggTopDesc, feedNormalLikeEggData.likeEggTopDesc) && this.likeEggTopDescPosition == feedNormalLikeEggData.likeEggTopDescPosition && Intrinsics.areEqual(this.likeEggTopDescColor, feedNormalLikeEggData.likeEggTopDescColor) && Intrinsics.areEqual(this.likeEggBottomDesc, feedNormalLikeEggData.likeEggBottomDesc) && this.likeEggBottomDescPosition == feedNormalLikeEggData.likeEggBottomDescPosition && Intrinsics.areEqual(this.likeEggBottomDescColor, feedNormalLikeEggData.likeEggBottomDescColor) && this.hasBottomEffect == feedNormalLikeEggData.hasBottomEffect;
    }

    public int hashCode() {
        String str = this.likeIconTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.likeButtonAnimationUrl;
        int iHashCode2 = str2 == null ? 0 : str2.hashCode();
        long j = this.appearCountDown;
        int i = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.disappearCountDown;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str3 = this.likeEggAlphaVideo;
        int iHashCode3 = (((i2 + (str3 == null ? 0 : str3.hashCode())) * 31) + (this.needAppendUserName ? 1231 : 1237)) * 31;
        String str4 = this.likeEggTopDesc;
        int iHashCode4 = (((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.likeEggTopDescPosition) * 31;
        String str5 = this.likeEggTopDescColor;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.likeEggBottomDesc;
        int iHashCode6 = (((iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31) + this.likeEggBottomDescPosition) * 31;
        String str7 = this.likeEggBottomDescColor;
        return ((iHashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31) + (this.hasBottomEffect ? 1231 : 1237);
    }

    public String toString() {
        return O.C("FeedNormalLikeEggData(likeIconTitle=", this.likeIconTitle, ", likeButtonAnimationUrl=", this.likeButtonAnimationUrl, ", appearCountDown=", Long.valueOf(this.appearCountDown), ", disappearCountDown=", Long.valueOf(this.disappearCountDown), ", likeEggAlphaVideo=", this.likeEggAlphaVideo, ", needAppendUserName=", Boolean.valueOf(this.needAppendUserName), ", likeEggTopDesc=", this.likeEggTopDesc, ", likeEggTopDescPosition=", Integer.valueOf(this.likeEggTopDescPosition), ", likeEggTopDescColor=", this.likeEggTopDescColor, ", likeEggBottomDesc=", this.likeEggBottomDesc, ", likeEggBottomDescPosition=", Integer.valueOf(this.likeEggBottomDescPosition), ", likeEggBottomDescColor=", this.likeEggBottomDescColor, ", hasBottomEffect=", Boolean.valueOf(this.hasBottomEffect), ')');
    }

    public final long getAppearCountDown() {
        return this.appearCountDown;
    }

    public final long getDisappearCountDown() {
        return this.disappearCountDown;
    }

    public final boolean getHasBottomEffect() {
        return this.hasBottomEffect;
    }

    public final String getLikeButtonAnimationUrl() {
        return this.likeButtonAnimationUrl;
    }

    public final String getLikeEggAlphaVideo() {
        return this.likeEggAlphaVideo;
    }

    public final String getLikeEggBottomDesc() {
        return this.likeEggBottomDesc;
    }

    public final String getLikeEggBottomDescColor() {
        return this.likeEggBottomDescColor;
    }

    public final int getLikeEggBottomDescPosition() {
        return this.likeEggBottomDescPosition;
    }

    public final String getLikeEggTopDesc() {
        return this.likeEggTopDesc;
    }

    public final String getLikeEggTopDescColor() {
        return this.likeEggTopDescColor;
    }

    public final int getLikeEggTopDescPosition() {
        return this.likeEggTopDescPosition;
    }

    public final String getLikeIconTitle() {
        return this.likeIconTitle;
    }

    public final boolean getNeedAppendUserName() {
        return this.needAppendUserName;
    }

    public FeedNormalLikeEggData() {
        this(null, null, 0L, 0L, null, false, null, 1, null, null, 1, null, false);
    }

    public final void setAppearCountDown(long j) {
        this.appearCountDown = j;
    }

    public final void setDisappearCountDown(long j) {
        this.disappearCountDown = j;
    }

    public final void setHasBottomEffect(boolean z) {
        this.hasBottomEffect = z;
    }

    public final void setLikeButtonAnimationUrl(String str) {
        this.likeButtonAnimationUrl = str;
    }

    public final void setLikeEggAlphaVideo(String str) {
        this.likeEggAlphaVideo = str;
    }

    public final void setLikeEggBottomDesc(String str) {
        this.likeEggBottomDesc = str;
    }

    public final void setLikeEggBottomDescColor(String str) {
        this.likeEggBottomDescColor = str;
    }

    public final void setLikeEggBottomDescPosition(int i) {
        this.likeEggBottomDescPosition = i;
    }

    public final void setLikeEggTopDesc(String str) {
        this.likeEggTopDesc = str;
    }

    public final void setLikeEggTopDescColor(String str) {
        this.likeEggTopDescColor = str;
    }

    public final void setLikeEggTopDescPosition(int i) {
        this.likeEggTopDescPosition = i;
    }

    public final void setLikeIconTitle(String str) {
        this.likeIconTitle = str;
    }

    public final void setNeedAppendUserName(boolean z) {
        this.needAppendUserName = z;
    }

    public FeedNormalLikeEggData(String str, String str2, long j, long j2, String str3, boolean z, String str4, int i, String str5, String str6, int i2, String str7, boolean z2) {
        this.likeIconTitle = str;
        this.likeButtonAnimationUrl = str2;
        this.appearCountDown = j;
        this.disappearCountDown = j2;
        this.likeEggAlphaVideo = str3;
        this.needAppendUserName = z;
        this.likeEggTopDesc = str4;
        this.likeEggTopDescPosition = i;
        this.likeEggTopDescColor = str5;
        this.likeEggBottomDesc = str6;
        this.likeEggBottomDescPosition = i2;
        this.likeEggBottomDescColor = str7;
        this.hasBottomEffect = z2;
    }
}
