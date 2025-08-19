package com.ss.android.ugc.aweme.commercialize.model;

import X.C19959312wO;
import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class ExtraInfoModel implements Serializable, Parcelable {
    public static final Parcelable.Creator<ExtraInfoModel> CREATOR = new C445510HSg(ExtraInfoModel.class);
    public static final C19959312wO Companion = new Object() { // from class: X.12wO
    };

    @SerializedName("bind_ad_id")
    public final String bindAdId;

    @SerializedName("bind_aweme_id")
    public final String bindAwemeId;

    @SerializedName("danmaku_density")
    public final long danmakuDensity;

    @SerializedName("feed_qcpx_showtoast")
    public final boolean feedQCPXShowToast;

    @SerializedName("feed_miniprogram_ctr_prob")
    public final double feed_miniprograme_ctr_prob;

    @SerializedName("g_recall_reason")
    public final String gRecallReason;

    @SerializedName("interest_surfing_info")
    public final InterestSurfingInfo interestInfo;

    @SerializedName("is_rerank_add_ad")
    public final boolean isRerankAddAd;

    @SerializedName("is_rerank_add_similar_ad")
    public final boolean isRerankAddSimilarAd;

    @SerializedName("qpon_biz_tag")
    public final String qponBizTag;

    @SerializedName("qpon_token")
    public final String qponToken;

    @SerializedName("u_retention_score")
    public final float retentionScore;

    @SerializedName("rhap_retriever_names")
    public final String rhapRetrieverNames;

    @SerializedName("search_query_all")
    public final String searchQuery;

    @SerializedName("series_tab_insert_type")
    public final String seriesTabInsertType;

    @SerializedName("g_fav_note")
    public final int shouldShowCollectGuideBubble;

    @SerializedName("sim_score_dev")
    public final Float simScoreDev;

    @SerializedName("static_com_level")
    public final long static_com_level;

    @SerializedName("static_commerce_survey_group_is_com")
    public final double static_commerce_survey_group_is_com;

    @SerializedName("static_commerce_survey_group_strong")
    public final double static_commerce_survey_group_strong;

    @SerializedName("static_commerce_survey_is_com")
    public final double static_commerce_survey_is_com;

    @SerializedName("static_commerce_survey_strong")
    public final double static_commerce_survey_strong;

    @SerializedName("static_origin_com_level")
    public final long static_origin_com_level;

    @SerializedName("static_satisfaction_survey_dislike")
    public final double static_satisfaction_survey_dislike;

    @SerializedName("static_satisfaction_survey_like")
    public final double static_satisfaction_survey_like;

    @SerializedName("tag_rec_rel_matched_kp")
    public final String tagRecRelMatchedKp;

    @SerializedName("tag_rec_rel_matched_score")
    public final Float tagRecRelMatchedScore;

    @SerializedName("tag_recall_dsl_keyphrase")
    public final String tagRecallDslKeyphrase;

    @SerializedName("ugc_q2i_rel_matched_query")
    public final String ugcQ2iRelMatchedQuery;

    @SerializedName("ugc_q2i_rel_matched_score")
    public final Float ugcQ2iRelMatchedScore;

    @SerializedName("ugc_recall_i2i_triggers")
    public final String ugcRecallI2iTriggers;

    @SerializedName("ugc_recall_kp_triggers")
    public final String ugcRecallKpTriggers;

    @SerializedName("ugc_recall_query_triggers")
    public final String ugcRecallQueryTriggers;

    @SerializedName("unshow_cids_info")
    public final UnshowCidsInfo unshowCidsInfo;

    public final ExtraInfoModel copy(String str, String str2, String str3, String str4, int i, boolean z, long j, String str5, String str6, Float f, String str7, String str8, Float f2, String str9, Float f3, String str10, String str11, String str12, float f4, boolean z2, long j2, long j3, double d, double d2, double d3, double d4, double d5, double d6, double d7, UnshowCidsInfo unshowCidsInfo, boolean z3, String str13, String str14, InterestSurfingInfo interestSurfingInfo) {
        return new ExtraInfoModel(str, str2, str3, str4, i, z, j, str5, str6, f, str7, str8, f2, str9, f3, str10, str11, str12, f4, z2, j2, j3, d, d2, d3, d4, d5, d6, d7, unshowCidsInfo, z3, str13, str14, interestSurfingInfo);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ExtraInfoModel)) {
            return false;
        }
        ExtraInfoModel extraInfoModel = (ExtraInfoModel) obj;
        return Intrinsics.areEqual(this.bindAwemeId, extraInfoModel.bindAwemeId) && Intrinsics.areEqual(this.bindAdId, extraInfoModel.bindAdId) && Intrinsics.areEqual(this.qponToken, extraInfoModel.qponToken) && Intrinsics.areEqual(this.qponBizTag, extraInfoModel.qponBizTag) && this.shouldShowCollectGuideBubble == extraInfoModel.shouldShowCollectGuideBubble && this.isRerankAddAd == extraInfoModel.isRerankAddAd && this.danmakuDensity == extraInfoModel.danmakuDensity && Intrinsics.areEqual(this.rhapRetrieverNames, extraInfoModel.rhapRetrieverNames) && Intrinsics.areEqual(this.gRecallReason, extraInfoModel.gRecallReason) && Intrinsics.areEqual((Object) this.simScoreDev, (Object) extraInfoModel.simScoreDev) && Intrinsics.areEqual(this.tagRecallDslKeyphrase, extraInfoModel.tagRecallDslKeyphrase) && Intrinsics.areEqual(this.tagRecRelMatchedKp, extraInfoModel.tagRecRelMatchedKp) && Intrinsics.areEqual((Object) this.tagRecRelMatchedScore, (Object) extraInfoModel.tagRecRelMatchedScore) && Intrinsics.areEqual(this.ugcQ2iRelMatchedQuery, extraInfoModel.ugcQ2iRelMatchedQuery) && Intrinsics.areEqual((Object) this.ugcQ2iRelMatchedScore, (Object) extraInfoModel.ugcQ2iRelMatchedScore) && Intrinsics.areEqual(this.ugcRecallKpTriggers, extraInfoModel.ugcRecallKpTriggers) && Intrinsics.areEqual(this.ugcRecallQueryTriggers, extraInfoModel.ugcRecallQueryTriggers) && Intrinsics.areEqual(this.ugcRecallI2iTriggers, extraInfoModel.ugcRecallI2iTriggers) && Float.compare(this.retentionScore, extraInfoModel.retentionScore) == 0 && this.isRerankAddSimilarAd == extraInfoModel.isRerankAddSimilarAd && this.static_com_level == extraInfoModel.static_com_level && this.static_origin_com_level == extraInfoModel.static_origin_com_level && Double.compare(this.static_commerce_survey_group_is_com, extraInfoModel.static_commerce_survey_group_is_com) == 0 && Double.compare(this.static_commerce_survey_group_strong, extraInfoModel.static_commerce_survey_group_strong) == 0 && Double.compare(this.static_commerce_survey_is_com, extraInfoModel.static_commerce_survey_is_com) == 0 && Double.compare(this.static_commerce_survey_strong, extraInfoModel.static_commerce_survey_strong) == 0 && Double.compare(this.static_satisfaction_survey_like, extraInfoModel.static_satisfaction_survey_like) == 0 && Double.compare(this.static_satisfaction_survey_dislike, extraInfoModel.static_satisfaction_survey_dislike) == 0 && Double.compare(this.feed_miniprograme_ctr_prob, extraInfoModel.feed_miniprograme_ctr_prob) == 0 && Intrinsics.areEqual(this.unshowCidsInfo, extraInfoModel.unshowCidsInfo) && this.feedQCPXShowToast == extraInfoModel.feedQCPXShowToast && Intrinsics.areEqual(this.seriesTabInsertType, extraInfoModel.seriesTabInsertType) && Intrinsics.areEqual(this.searchQuery, extraInfoModel.searchQuery) && Intrinsics.areEqual(this.interestInfo, extraInfoModel.interestInfo);
    }

    public int hashCode() {
        String str = this.bindAwemeId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.bindAdId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.qponToken;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.qponBizTag;
        int iHashCode4 = (((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.shouldShowCollectGuideBubble) * 31;
        int i = this.isRerankAddAd ? 1231 : 1237;
        long j = this.danmakuDensity;
        int i2 = (((iHashCode4 + i) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str5 = this.rhapRetrieverNames;
        int iHashCode5 = (i2 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.gRecallReason;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Float f = this.simScoreDev;
        int iHashCode7 = (iHashCode6 + (f == null ? 0 : f.hashCode())) * 31;
        String str7 = this.tagRecallDslKeyphrase;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.tagRecRelMatchedKp;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Float f2 = this.tagRecRelMatchedScore;
        int iHashCode10 = (iHashCode9 + (f2 == null ? 0 : f2.hashCode())) * 31;
        String str9 = this.ugcQ2iRelMatchedQuery;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Float f3 = this.ugcQ2iRelMatchedScore;
        int iHashCode12 = (iHashCode11 + (f3 == null ? 0 : f3.hashCode())) * 31;
        String str10 = this.ugcRecallKpTriggers;
        int iHashCode13 = (iHashCode12 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.ugcRecallQueryTriggers;
        int iHashCode14 = (iHashCode13 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.ugcRecallI2iTriggers;
        int iHashCode15 = (((iHashCode14 + (str12 == null ? 0 : str12.hashCode())) * 31) + Float.floatToIntBits(this.retentionScore)) * 31;
        int i3 = this.isRerankAddSimilarAd ? 1231 : 1237;
        long j2 = this.static_com_level;
        int i4 = (((iHashCode15 + i3) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.static_origin_com_level;
        int i5 = (i4 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long jDoubleToLongBits = Double.doubleToLongBits(this.static_commerce_survey_group_is_com);
        int i6 = (i5 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 31;
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.static_commerce_survey_group_strong);
        int i7 = (i6 + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)))) * 31;
        long jDoubleToLongBits3 = Double.doubleToLongBits(this.static_commerce_survey_is_com);
        int i8 = (i7 + ((int) (jDoubleToLongBits3 ^ (jDoubleToLongBits3 >>> 32)))) * 31;
        long jDoubleToLongBits4 = Double.doubleToLongBits(this.static_commerce_survey_strong);
        int i9 = (i8 + ((int) (jDoubleToLongBits4 ^ (jDoubleToLongBits4 >>> 32)))) * 31;
        long jDoubleToLongBits5 = Double.doubleToLongBits(this.static_satisfaction_survey_like);
        int i10 = (i9 + ((int) (jDoubleToLongBits5 ^ (jDoubleToLongBits5 >>> 32)))) * 31;
        long jDoubleToLongBits6 = Double.doubleToLongBits(this.static_satisfaction_survey_dislike);
        int i11 = (i10 + ((int) (jDoubleToLongBits6 ^ (jDoubleToLongBits6 >>> 32)))) * 31;
        long jDoubleToLongBits7 = Double.doubleToLongBits(this.feed_miniprograme_ctr_prob);
        int i12 = (i11 + ((int) (jDoubleToLongBits7 ^ (jDoubleToLongBits7 >>> 32)))) * 31;
        UnshowCidsInfo unshowCidsInfo = this.unshowCidsInfo;
        int iHashCode16 = (((i12 + (unshowCidsInfo == null ? 0 : unshowCidsInfo.hashCode())) * 31) + (this.feedQCPXShowToast ? 1231 : 1237)) * 31;
        String str13 = this.seriesTabInsertType;
        int iHashCode17 = (iHashCode16 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.searchQuery;
        int iHashCode18 = (iHashCode17 + (str14 == null ? 0 : str14.hashCode())) * 31;
        InterestSurfingInfo interestSurfingInfo = this.interestInfo;
        return iHashCode18 + (interestSurfingInfo != null ? interestSurfingInfo.hashCode() : 0);
    }

    public String toString() {
        return "ExtraInfoModel(bindAwemeId=" + this.bindAwemeId + ", bindAdId=" + this.bindAdId + ", qponToken=" + this.qponToken + ", qponBizTag=" + this.qponBizTag + ", shouldShowCollectGuideBubble=" + this.shouldShowCollectGuideBubble + ", isRerankAddAd=" + this.isRerankAddAd + ", danmakuDensity=" + this.danmakuDensity + ", rhapRetrieverNames=" + this.rhapRetrieverNames + ", gRecallReason=" + this.gRecallReason + ", simScoreDev=" + this.simScoreDev + ", tagRecallDslKeyphrase=" + this.tagRecallDslKeyphrase + ", tagRecRelMatchedKp=" + this.tagRecRelMatchedKp + ", tagRecRelMatchedScore=" + this.tagRecRelMatchedScore + ", ugcQ2iRelMatchedQuery=" + this.ugcQ2iRelMatchedQuery + ", ugcQ2iRelMatchedScore=" + this.ugcQ2iRelMatchedScore + ", ugcRecallKpTriggers=" + this.ugcRecallKpTriggers + ", ugcRecallQueryTriggers=" + this.ugcRecallQueryTriggers + ", ugcRecallI2iTriggers=" + this.ugcRecallI2iTriggers + ", retentionScore=" + this.retentionScore + ", isRerankAddSimilarAd=" + this.isRerankAddSimilarAd + ", static_com_level=" + this.static_com_level + ", static_origin_com_level=" + this.static_origin_com_level + ", static_commerce_survey_group_is_com=" + this.static_commerce_survey_group_is_com + ", static_commerce_survey_group_strong=" + this.static_commerce_survey_group_strong + ", static_commerce_survey_is_com=" + this.static_commerce_survey_is_com + ", static_commerce_survey_strong=" + this.static_commerce_survey_strong + ", static_satisfaction_survey_like=" + this.static_satisfaction_survey_like + ", static_satisfaction_survey_dislike=" + this.static_satisfaction_survey_dislike + ", feed_miniprograme_ctr_prob=" + this.feed_miniprograme_ctr_prob + ", unshowCidsInfo=" + this.unshowCidsInfo + ", feedQCPXShowToast=" + this.feedQCPXShowToast + ", seriesTabInsertType=" + this.seriesTabInsertType + ", searchQuery=" + this.searchQuery + ", interestInfo=" + this.interestInfo + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.bindAwemeId);
        parcel.writeString(this.bindAdId);
        parcel.writeString(this.qponToken);
        parcel.writeString(this.qponBizTag);
        parcel.writeInt(this.shouldShowCollectGuideBubble);
        parcel.writeByte(this.isRerankAddAd ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.danmakuDensity);
        parcel.writeString(this.rhapRetrieverNames);
        parcel.writeString(this.gRecallReason);
        if (this.simScoreDev == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeFloat(this.simScoreDev.floatValue());
        }
        parcel.writeString(this.tagRecallDslKeyphrase);
        parcel.writeString(this.tagRecRelMatchedKp);
        if (this.tagRecRelMatchedScore == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeFloat(this.tagRecRelMatchedScore.floatValue());
        }
        parcel.writeString(this.ugcQ2iRelMatchedQuery);
        if (this.ugcQ2iRelMatchedScore == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeFloat(this.ugcQ2iRelMatchedScore.floatValue());
        }
        parcel.writeString(this.ugcRecallKpTriggers);
        parcel.writeString(this.ugcRecallQueryTriggers);
        parcel.writeString(this.ugcRecallI2iTriggers);
        parcel.writeFloat(this.retentionScore);
        parcel.writeByte(this.isRerankAddSimilarAd ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.static_com_level);
        parcel.writeLong(this.static_origin_com_level);
        parcel.writeDouble(this.static_commerce_survey_group_is_com);
        parcel.writeDouble(this.static_commerce_survey_group_strong);
        parcel.writeDouble(this.static_commerce_survey_is_com);
        parcel.writeDouble(this.static_commerce_survey_strong);
        parcel.writeDouble(this.static_satisfaction_survey_like);
        parcel.writeDouble(this.static_satisfaction_survey_dislike);
        parcel.writeDouble(this.feed_miniprograme_ctr_prob);
        parcel.writeParcelable(this.unshowCidsInfo, i);
        parcel.writeByte(this.feedQCPXShowToast ? (byte) 1 : (byte) 0);
        parcel.writeString(this.seriesTabInsertType);
        parcel.writeString(this.searchQuery);
        parcel.writeParcelable(this.interestInfo, i);
    }

    public final String getBindAdId() {
        return this.bindAdId;
    }

    public final String getBindAwemeId() {
        return this.bindAwemeId;
    }

    public final long getDanmakuDensity() {
        return this.danmakuDensity;
    }

    public final boolean getFeedQCPXShowToast() {
        return this.feedQCPXShowToast;
    }

    public final double getFeed_miniprograme_ctr_prob() {
        return this.feed_miniprograme_ctr_prob;
    }

    public final String getGRecallReason() {
        return this.gRecallReason;
    }

    public final InterestSurfingInfo getInterestInfo() {
        return this.interestInfo;
    }

    public final String getQponBizTag() {
        return this.qponBizTag;
    }

    public final String getQponToken() {
        return this.qponToken;
    }

    public final float getRetentionScore() {
        return this.retentionScore;
    }

    public final String getRhapRetrieverNames() {
        return this.rhapRetrieverNames;
    }

    public final String getSearchQuery() {
        return this.searchQuery;
    }

    public final String getSeriesTabInsertType() {
        return this.seriesTabInsertType;
    }

    public final int getShouldShowCollectGuideBubble() {
        return this.shouldShowCollectGuideBubble;
    }

    public final Float getSimScoreDev() {
        return this.simScoreDev;
    }

    public final long getStatic_com_level() {
        return this.static_com_level;
    }

    public final double getStatic_commerce_survey_group_is_com() {
        return this.static_commerce_survey_group_is_com;
    }

    public final double getStatic_commerce_survey_group_strong() {
        return this.static_commerce_survey_group_strong;
    }

    public final double getStatic_commerce_survey_is_com() {
        return this.static_commerce_survey_is_com;
    }

    public final double getStatic_commerce_survey_strong() {
        return this.static_commerce_survey_strong;
    }

    public final long getStatic_origin_com_level() {
        return this.static_origin_com_level;
    }

    public final double getStatic_satisfaction_survey_dislike() {
        return this.static_satisfaction_survey_dislike;
    }

    public final double getStatic_satisfaction_survey_like() {
        return this.static_satisfaction_survey_like;
    }

    public final String getTagRecRelMatchedKp() {
        return this.tagRecRelMatchedKp;
    }

    public final Float getTagRecRelMatchedScore() {
        return this.tagRecRelMatchedScore;
    }

    public final String getTagRecallDslKeyphrase() {
        return this.tagRecallDslKeyphrase;
    }

    public final String getUgcQ2iRelMatchedQuery() {
        return this.ugcQ2iRelMatchedQuery;
    }

    public final Float getUgcQ2iRelMatchedScore() {
        return this.ugcQ2iRelMatchedScore;
    }

    public final String getUgcRecallI2iTriggers() {
        return this.ugcRecallI2iTriggers;
    }

    public final String getUgcRecallKpTriggers() {
        return this.ugcRecallKpTriggers;
    }

    public final String getUgcRecallQueryTriggers() {
        return this.ugcRecallQueryTriggers;
    }

    public final UnshowCidsInfo getUnshowCidsInfo() {
        return this.unshowCidsInfo;
    }

    public final boolean isRerankAddAd() {
        return this.isRerankAddAd;
    }

    public final boolean isRerankAddSimilarAd() {
        return this.isRerankAddSimilarAd;
    }

    public ExtraInfoModel() {
        this(null, null, null, null, 0, false, -1L, null, null, null, null, null, null, null, null, null, null, null, -1.0f, false, -1L, -1L, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, null, false, null, null, null);
    }

    public ExtraInfoModel(Parcel parcel) {
        boolean z;
        boolean z2;
        this(null, null, null, null, 0, false, -1L, null, null, null, null, null, null, null, null, null, null, null, -1.0f, false, -1L, -1L, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, null, false, null, null, null);
        this.bindAwemeId = parcel.readString();
        this.bindAdId = parcel.readString();
        this.qponToken = parcel.readString();
        this.qponBizTag = parcel.readString();
        this.shouldShowCollectGuideBubble = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isRerankAddAd = z;
        this.danmakuDensity = parcel.readLong();
        this.rhapRetrieverNames = parcel.readString();
        this.gRecallReason = parcel.readString();
        if (parcel.readByte() == 0) {
            this.simScoreDev = null;
        } else {
            this.simScoreDev = Float.valueOf(parcel.readFloat());
        }
        this.tagRecallDslKeyphrase = parcel.readString();
        this.tagRecRelMatchedKp = parcel.readString();
        if (parcel.readByte() == 0) {
            this.tagRecRelMatchedScore = null;
        } else {
            this.tagRecRelMatchedScore = Float.valueOf(parcel.readFloat());
        }
        this.ugcQ2iRelMatchedQuery = parcel.readString();
        if (parcel.readByte() == 0) {
            this.ugcQ2iRelMatchedScore = null;
        } else {
            this.ugcQ2iRelMatchedScore = Float.valueOf(parcel.readFloat());
        }
        this.ugcRecallKpTriggers = parcel.readString();
        this.ugcRecallQueryTriggers = parcel.readString();
        this.ugcRecallI2iTriggers = parcel.readString();
        this.retentionScore = parcel.readFloat();
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.isRerankAddSimilarAd = z2;
        this.static_com_level = parcel.readLong();
        this.static_origin_com_level = parcel.readLong();
        this.static_commerce_survey_group_is_com = parcel.readDouble();
        this.static_commerce_survey_group_strong = parcel.readDouble();
        this.static_commerce_survey_is_com = parcel.readDouble();
        this.static_commerce_survey_strong = parcel.readDouble();
        this.static_satisfaction_survey_like = parcel.readDouble();
        this.static_satisfaction_survey_dislike = parcel.readDouble();
        this.feed_miniprograme_ctr_prob = parcel.readDouble();
        this.unshowCidsInfo = (UnshowCidsInfo) parcel.readParcelable(UnshowCidsInfo.class.getClassLoader());
        this.feedQCPXShowToast = parcel.readByte() != 0;
        this.seriesTabInsertType = parcel.readString();
        this.searchQuery = parcel.readString();
        this.interestInfo = (InterestSurfingInfo) parcel.readParcelable(InterestSurfingInfo.class.getClassLoader());
    }

    public ExtraInfoModel(String str, String str2, String str3, String str4, int i, boolean z, long j, String str5, String str6, Float f, String str7, String str8, Float f2, String str9, Float f3, String str10, String str11, String str12, float f4, boolean z2, long j2, long j3, double d, double d2, double d3, double d4, double d5, double d6, double d7, UnshowCidsInfo unshowCidsInfo, boolean z3, String str13, String str14, InterestSurfingInfo interestSurfingInfo) {
        this.bindAwemeId = str;
        this.bindAdId = str2;
        this.qponToken = str3;
        this.qponBizTag = str4;
        this.shouldShowCollectGuideBubble = i;
        this.isRerankAddAd = z;
        this.danmakuDensity = j;
        this.rhapRetrieverNames = str5;
        this.gRecallReason = str6;
        this.simScoreDev = f;
        this.tagRecallDslKeyphrase = str7;
        this.tagRecRelMatchedKp = str8;
        this.tagRecRelMatchedScore = f2;
        this.ugcQ2iRelMatchedQuery = str9;
        this.ugcQ2iRelMatchedScore = f3;
        this.ugcRecallKpTriggers = str10;
        this.ugcRecallQueryTriggers = str11;
        this.ugcRecallI2iTriggers = str12;
        this.retentionScore = f4;
        this.isRerankAddSimilarAd = z2;
        this.static_com_level = j2;
        this.static_origin_com_level = j3;
        this.static_commerce_survey_group_is_com = d;
        this.static_commerce_survey_group_strong = d2;
        this.static_commerce_survey_is_com = d3;
        this.static_commerce_survey_strong = d4;
        this.static_satisfaction_survey_like = d5;
        this.static_satisfaction_survey_dislike = d6;
        this.feed_miniprograme_ctr_prob = d7;
        this.unshowCidsInfo = unshowCidsInfo;
        this.feedQCPXShowToast = z3;
        this.seriesTabInsertType = str13;
        this.searchQuery = str14;
        this.interestInfo = interestSurfingInfo;
    }
}
