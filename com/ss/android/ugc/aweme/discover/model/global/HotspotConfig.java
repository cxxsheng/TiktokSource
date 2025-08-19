package com.ss.android.ugc.aweme.discover.model.global;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class HotspotConfig implements Serializable {

    @SerializedName("daoju_id")
    public final String daoJuId;

    @SerializedName("discuss_contribution_text")
    public String discussContributionText;

    @SerializedName("gray_font_color")
    public final Boolean grayFontColor;

    @SerializedName("hot_spot_challenge_id")
    public final String hotspotChallengeId;

    @SerializedName("hotspot_type")
    public final int hotspotType;

    @SerializedName("is_auto_fill")
    public final boolean isAutoFill;

    @SerializedName("is_show")
    public final int isShow;

    @SerializedName("music_id")
    public final String musicId;

    @SerializedName("sentence")
    public final String sentence;

    @SerializedName("sentence_id")
    public final String sentenceId;

    public final HotspotConfig copy(String str, String str2, String str3, int i, String str4, String str5, boolean z, Boolean bool, int i2, String str6) {
        return new HotspotConfig(str, str2, str3, i, str4, str5, z, bool, i2, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HotspotConfig)) {
            return false;
        }
        HotspotConfig hotspotConfig = (HotspotConfig) obj;
        return Intrinsics.areEqual(this.discussContributionText, hotspotConfig.discussContributionText) && Intrinsics.areEqual(this.sentenceId, hotspotConfig.sentenceId) && Intrinsics.areEqual(this.sentence, hotspotConfig.sentence) && this.hotspotType == hotspotConfig.hotspotType && Intrinsics.areEqual(this.musicId, hotspotConfig.musicId) && Intrinsics.areEqual(this.daoJuId, hotspotConfig.daoJuId) && this.isAutoFill == hotspotConfig.isAutoFill && Intrinsics.areEqual(this.grayFontColor, hotspotConfig.grayFontColor) && this.isShow == hotspotConfig.isShow && Intrinsics.areEqual(this.hotspotChallengeId, hotspotConfig.hotspotChallengeId);
    }

    public int hashCode() {
        String str = this.discussContributionText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.sentenceId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.sentence;
        int iHashCode3 = (((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.hotspotType) * 31;
        String str4 = this.musicId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.daoJuId;
        int iHashCode5 = (((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31) + (this.isAutoFill ? 1231 : 1237)) * 31;
        Boolean bool = this.grayFontColor;
        int iHashCode6 = (((iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31) + this.isShow) * 31;
        String str6 = this.hotspotChallengeId;
        return iHashCode6 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HotspotConfig(discussContributionText=");
        sb.append(this.discussContributionText);
        sb.append(", sentenceId=");
        sb.append(this.sentenceId);
        sb.append(", sentence=");
        sb.append(this.sentence);
        sb.append(", hotspotType=");
        sb.append(this.hotspotType);
        sb.append(", musicId=");
        sb.append(this.musicId);
        sb.append(", daoJuId=");
        sb.append(this.daoJuId);
        sb.append(", isAutoFill=");
        sb.append(this.isAutoFill);
        sb.append(", grayFontColor=");
        sb.append(this.grayFontColor);
        sb.append(", isShow=");
        sb.append(this.isShow);
        sb.append(", hotspotChallengeId=");
        sb.append(this.hotspotChallengeId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getDaoJuId() {
        return this.daoJuId;
    }

    public final String getDiscussContributionText() {
        return this.discussContributionText;
    }

    public final Boolean getGrayFontColor() {
        return this.grayFontColor;
    }

    public final String getHotspotChallengeId() {
        return this.hotspotChallengeId;
    }

    public final int getHotspotType() {
        return this.hotspotType;
    }

    public final String getMusicId() {
        return this.musicId;
    }

    public final String getSentence() {
        return this.sentence;
    }

    public final String getSentenceId() {
        return this.sentenceId;
    }

    public final boolean isAutoFill() {
        return this.isAutoFill;
    }

    public final int isShow() {
        return this.isShow;
    }

    public HotspotConfig() {
        this(null, null, null, 0, null, null, false, null, 0, null);
    }

    public final void setDiscussContributionText(String str) {
        this.discussContributionText = str;
    }

    public HotspotConfig(String str, String str2, String str3, int i, String str4, String str5, boolean z, Boolean bool, int i2, String str6) {
        this.discussContributionText = str;
        this.sentenceId = str2;
        this.sentence = str3;
        this.hotspotType = i;
        this.musicId = str4;
        this.daoJuId = str5;
        this.isAutoFill = z;
        this.grayFontColor = bool;
        this.isShow = i2;
        this.hotspotChallengeId = str6;
    }
}
