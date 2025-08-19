package com.ss.android.ugc.aweme.ml.infra;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;

/* loaded from: classes36.dex */
public final class InputFeaturesConfig implements Parcelable {
    public static final Parcelable.Creator<InputFeaturesConfig> CREATOR = new C445510HSg(InputFeaturesConfig.class);
    public Set<String> _featureFilterKeySet;

    @SerializedName("f_incentive")
    public FeatureIncentiveConfig fIncentiveType;

    @SerializedName("f_action_sta")
    public FeatureActionStaTypeConfig fTypeActionSta;

    @SerializedName("f_ad_play")
    public FeatureAdPlayTypeConfig fTypeAdPlay;

    @SerializedName("f_app_exit")
    public FeatureAppExitTypeConfig fTypeAppExit;

    @SerializedName("f_c2feed")
    public FeatureC2FeedTypeConfig fTypeC2Feed;

    @SerializedName("f_combine")
    public FeatureCombineTypeConfig fTypeCombine;

    @SerializedName("f_comment")
    public FeatureCommentTypeConfig fTypeComment;

    @SerializedName("f_crowd")
    public FeatureCrowdTypeConfig fTypeCrowdType;

    @SerializedName("f_ctr")
    public FeatureCtrTypeConfig fTypeCtr;

    @SerializedName("f_ddpf")
    public FeatureDDPFConfig fTypeDDPF;

    @SerializedName("f_fanta_seq")
    public FeatureFantaSeqTypeConfig fTypeFantaSeq;

    @SerializedName("f_fanta_single")
    public FeatureFantaSingleTypeConfig fTypeFantaSingle;

    @SerializedName("f_feed")
    public FeatureFeedTypeConfig fTypeFeed;

    @SerializedName("f_feed_aweme")
    public FeatureFeedAwemeConfig fTypeFeedAweme;

    @SerializedName("f_finish")
    public FeatureFinishTypeConfig fTypeFinish;

    @SerializedName("f_follow")
    public FeatureFollowTypeConfig fTypeFollow;

    @SerializedName("f_g_action")
    public FeatureTypeConfig fTypeGAction;

    @SerializedName("f_har")
    public FeatureHarTypeConfig fTypeHar;

    @SerializedName("f_live_ecom")
    public FeatureLiveEcomTypeConfig fTypeLiveEcom;

    @SerializedName("f_memory")
    public FeatureMemoryConfig fTypeMemory;

    @SerializedName("f_my_page")
    public FeatureMyPageTypeConfig fTypeMyPage;

    @SerializedName("f_neg_feedback")
    public FeatureNegFeedbackTypeConfig fTypeNegFeedback;

    @SerializedName("f_phone")
    public FeaturePhoneTypeConfig fTypePhone;

    @SerializedName("f_pitaya")
    public FeaturePitayaTypeConfig fTypePitaya;

    @SerializedName("f_play")
    public FeaturePlayTypeConfig fTypePlay;

    @SerializedName("f_play2")
    public FeaturePlay2TypeConfig fTypePlay2;

    @SerializedName("f_portrait")
    public FeaturePortraitTypeConfig fTypePortrait;

    @SerializedName("f_pos_feedback")
    public FeaturePosFeedbackTypeConfig fTypePosFeedback;

    @SerializedName("f_profile")
    public FeatureProfileTypeConfig fTypeProfile;

    @SerializedName("f_related")
    public FeatureRelatedTypeConfig fTypeRelated;

    @SerializedName("f_honor_risk_detect")
    public FeatureRiskDetectConfig fTypeRiskDetect;

    @SerializedName("f_sensor")
    public FeatureSensorTypeConfig fTypeSensor;

    @SerializedName("f_service_tab")
    public FeatureServiceTabTypeConfig fTypeServiceTab;

    @SerializedName("f_session")
    public FeatureSessionTypeConfig fTypeSession;

    @SerializedName("f_skip")
    public FeatureSkipTypeConfig fTypeSkip;

    @SerializedName("f_speed")
    public FeatureSpeedTypeConfig fTypeSpeed;

    @SerializedName("f_time_series")
    public FeatureTimeSeriesTypeConfig fTypeTimeSeries;

    @SerializedName("f_time_series_day")
    public FeatureTimeSeriesDayTypeConfig fTypeTimeSeriesDay;

    @SerializedName("f_time_window")
    public FeatureTimeWindowTypeConfig fTypeTimeWindow;

    @SerializedName("f_user")
    public FeatureUserTypeConfig fTypeUser;

    @SerializedName("f_user_page")
    public FeatureUserPageTypeConfig fTypeUserPage;

    @SerializedName("feature_filter_keys")
    public String featureFilterKeys;

    @SerializedName("ignore_zero_or_empty")
    public boolean ignoreZeroOrEmpty;

    @SerializedName("target_tag")
    public List<String> targetTag;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.fTypePlay, i);
        parcel.writeParcelable(this.fTypePlay2, i);
        parcel.writeParcelable(this.fTypeFeed, i);
        parcel.writeParcelable(this.fTypeFollow, i);
        parcel.writeParcelable(this.fTypeRelated, i);
        parcel.writeParcelable(this.fTypeProfile, i);
        parcel.writeParcelable(this.fTypeServiceTab, i);
        parcel.writeParcelable(this.fTypeUserPage, i);
        parcel.writeParcelable(this.fTypeMyPage, i);
        parcel.writeParcelable(this.fTypeComment, i);
        parcel.writeParcelable(this.fTypeFinish, i);
        parcel.writeParcelable(this.fTypeSkip, i);
        parcel.writeParcelable(this.fTypePosFeedback, i);
        parcel.writeParcelable(this.fTypeNegFeedback, i);
        parcel.writeParcelable(this.fTypeUser, i);
        parcel.writeParcelable(this.fTypeSpeed, i);
        parcel.writeParcelable(this.fTypeGAction, i);
        parcel.writeParcelable(this.fTypeCtr, i);
        parcel.writeParcelable(this.fTypeHar, i);
        parcel.writeParcelable(this.fTypePhone, i);
        parcel.writeParcelable(this.fTypeSensor, i);
        parcel.writeParcelable(this.fTypeAdPlay, i);
        parcel.writeParcelable(this.fTypeAppExit, i);
        parcel.writeParcelable(this.fTypeLiveEcom, i);
        parcel.writeParcelable(this.fTypeC2Feed, i);
        parcel.writeParcelable(this.fTypePitaya, i);
        parcel.writeParcelable(this.fTypePortrait, i);
        parcel.writeParcelable(this.fTypeCombine, i);
        parcel.writeParcelable(this.fTypeTimeSeries, i);
        parcel.writeParcelable(this.fTypeTimeSeriesDay, i);
        parcel.writeParcelable(this.fTypeActionSta, i);
        parcel.writeParcelable(this.fTypeSession, i);
        parcel.writeParcelable(this.fTypeTimeWindow, i);
        parcel.writeParcelable(this.fTypeFantaSeq, i);
        parcel.writeParcelable(this.fTypeFantaSingle, i);
        parcel.writeParcelable(this.fTypeCrowdType, i);
        parcel.writeParcelable(this.fIncentiveType, i);
        parcel.writeParcelable(this.fTypeRiskDetect, i);
        parcel.writeParcelable(this.fTypeFeedAweme, i);
        parcel.writeParcelable(this.fTypeMemory, i);
        parcel.writeParcelable(this.fTypeDDPF, i);
        parcel.writeByte(this.ignoreZeroOrEmpty ? (byte) 1 : (byte) 0);
        parcel.writeString(this.featureFilterKeys);
        parcel.writeStringList(this.targetTag);
    }

    public InputFeaturesConfig() {
    }

    public final FeatureIncentiveConfig getFIncentiveType() {
        return this.fIncentiveType;
    }

    public final FeatureActionStaTypeConfig getFTypeActionSta() {
        return this.fTypeActionSta;
    }

    public final FeatureAdPlayTypeConfig getFTypeAdPlay() {
        return this.fTypeAdPlay;
    }

    public final FeatureAppExitTypeConfig getFTypeAppExit() {
        return this.fTypeAppExit;
    }

    public final FeatureC2FeedTypeConfig getFTypeC2Feed() {
        return this.fTypeC2Feed;
    }

    public final FeatureCombineTypeConfig getFTypeCombine() {
        return this.fTypeCombine;
    }

    public final FeatureCommentTypeConfig getFTypeComment() {
        return this.fTypeComment;
    }

    public final FeatureCrowdTypeConfig getFTypeCrowdType() {
        return this.fTypeCrowdType;
    }

    public final FeatureCtrTypeConfig getFTypeCtr() {
        return this.fTypeCtr;
    }

    public final FeatureDDPFConfig getFTypeDDPF() {
        return this.fTypeDDPF;
    }

    public final FeatureFantaSeqTypeConfig getFTypeFantaSeq() {
        return this.fTypeFantaSeq;
    }

    public final FeatureFantaSingleTypeConfig getFTypeFantaSingle() {
        return this.fTypeFantaSingle;
    }

    public final FeatureFeedTypeConfig getFTypeFeed() {
        return this.fTypeFeed;
    }

    public final FeatureFeedAwemeConfig getFTypeFeedAweme() {
        return this.fTypeFeedAweme;
    }

    public final FeatureFinishTypeConfig getFTypeFinish() {
        return this.fTypeFinish;
    }

    public final FeatureFollowTypeConfig getFTypeFollow() {
        return this.fTypeFollow;
    }

    public final FeatureTypeConfig getFTypeGAction() {
        return this.fTypeGAction;
    }

    public final FeatureHarTypeConfig getFTypeHar() {
        return this.fTypeHar;
    }

    public final FeatureLiveEcomTypeConfig getFTypeLiveEcom() {
        return this.fTypeLiveEcom;
    }

    public final FeatureMemoryConfig getFTypeMemory() {
        return this.fTypeMemory;
    }

    public final FeatureMyPageTypeConfig getFTypeMyPage() {
        return this.fTypeMyPage;
    }

    public final FeatureNegFeedbackTypeConfig getFTypeNegFeedback() {
        return this.fTypeNegFeedback;
    }

    public final FeaturePhoneTypeConfig getFTypePhone() {
        return this.fTypePhone;
    }

    public final FeaturePitayaTypeConfig getFTypePitaya() {
        return this.fTypePitaya;
    }

    public final FeaturePlayTypeConfig getFTypePlay() {
        return this.fTypePlay;
    }

    public final FeaturePlay2TypeConfig getFTypePlay2() {
        return this.fTypePlay2;
    }

    public final FeaturePortraitTypeConfig getFTypePortrait() {
        return this.fTypePortrait;
    }

    public final FeaturePosFeedbackTypeConfig getFTypePosFeedback() {
        return this.fTypePosFeedback;
    }

    public final FeatureProfileTypeConfig getFTypeProfile() {
        return this.fTypeProfile;
    }

    public final FeatureRelatedTypeConfig getFTypeRelated() {
        return this.fTypeRelated;
    }

    public final FeatureRiskDetectConfig getFTypeRiskDetect() {
        return this.fTypeRiskDetect;
    }

    public final FeatureSensorTypeConfig getFTypeSensor() {
        return this.fTypeSensor;
    }

    public final FeatureServiceTabTypeConfig getFTypeServiceTab() {
        return this.fTypeServiceTab;
    }

    public final FeatureSessionTypeConfig getFTypeSession() {
        return this.fTypeSession;
    }

    public final FeatureSkipTypeConfig getFTypeSkip() {
        return this.fTypeSkip;
    }

    public final FeatureSpeedTypeConfig getFTypeSpeed() {
        return this.fTypeSpeed;
    }

    public final FeatureTimeSeriesTypeConfig getFTypeTimeSeries() {
        return this.fTypeTimeSeries;
    }

    public final FeatureTimeSeriesDayTypeConfig getFTypeTimeSeriesDay() {
        return this.fTypeTimeSeriesDay;
    }

    public final FeatureTimeWindowTypeConfig getFTypeTimeWindow() {
        return this.fTypeTimeWindow;
    }

    public final FeatureUserTypeConfig getFTypeUser() {
        return this.fTypeUser;
    }

    public final FeatureUserPageTypeConfig getFTypeUserPage() {
        return this.fTypeUserPage;
    }

    public final String getFeatureFilterKeys() {
        return this.featureFilterKeys;
    }

    public final boolean getIgnoreZeroOrEmpty() {
        return this.ignoreZeroOrEmpty;
    }

    public final List<String> getTargetTag() {
        return this.targetTag;
    }

    public String toString() {
        return super.toString();
    }

    public final Set<String> getFeatureFilterKeySet() {
        String str;
        if (this._featureFilterKeySet == null && (str = this.featureFilterKeys) != null) {
            this._featureFilterKeySet = CollectionsKt___CollectionsKt.toSet(StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"|"}, false, 0, 6, (Object) null));
        }
        return this._featureFilterKeySet;
    }

    public final void setFIncentiveType(FeatureIncentiveConfig featureIncentiveConfig) {
        this.fIncentiveType = featureIncentiveConfig;
    }

    public final void setFTypeActionSta(FeatureActionStaTypeConfig featureActionStaTypeConfig) {
        this.fTypeActionSta = featureActionStaTypeConfig;
    }

    public final void setFTypeAdPlay(FeatureAdPlayTypeConfig featureAdPlayTypeConfig) {
        this.fTypeAdPlay = featureAdPlayTypeConfig;
    }

    public final void setFTypeAppExit(FeatureAppExitTypeConfig featureAppExitTypeConfig) {
        this.fTypeAppExit = featureAppExitTypeConfig;
    }

    public final void setFTypeC2Feed(FeatureC2FeedTypeConfig featureC2FeedTypeConfig) {
        this.fTypeC2Feed = featureC2FeedTypeConfig;
    }

    public final void setFTypeCombine(FeatureCombineTypeConfig featureCombineTypeConfig) {
        this.fTypeCombine = featureCombineTypeConfig;
    }

    public final void setFTypeComment(FeatureCommentTypeConfig featureCommentTypeConfig) {
        this.fTypeComment = featureCommentTypeConfig;
    }

    public final void setFTypeCrowdType(FeatureCrowdTypeConfig featureCrowdTypeConfig) {
        this.fTypeCrowdType = featureCrowdTypeConfig;
    }

    public final void setFTypeCtr(FeatureCtrTypeConfig featureCtrTypeConfig) {
        this.fTypeCtr = featureCtrTypeConfig;
    }

    public final void setFTypeDDPF(FeatureDDPFConfig featureDDPFConfig) {
        this.fTypeDDPF = featureDDPFConfig;
    }

    public final void setFTypeFantaSeq(FeatureFantaSeqTypeConfig featureFantaSeqTypeConfig) {
        this.fTypeFantaSeq = featureFantaSeqTypeConfig;
    }

    public final void setFTypeFantaSingle(FeatureFantaSingleTypeConfig featureFantaSingleTypeConfig) {
        this.fTypeFantaSingle = featureFantaSingleTypeConfig;
    }

    public final void setFTypeFeed(FeatureFeedTypeConfig featureFeedTypeConfig) {
        this.fTypeFeed = featureFeedTypeConfig;
    }

    public final void setFTypeFeedAweme(FeatureFeedAwemeConfig featureFeedAwemeConfig) {
        this.fTypeFeedAweme = featureFeedAwemeConfig;
    }

    public final void setFTypeFinish(FeatureFinishTypeConfig featureFinishTypeConfig) {
        this.fTypeFinish = featureFinishTypeConfig;
    }

    public final void setFTypeFollow(FeatureFollowTypeConfig featureFollowTypeConfig) {
        this.fTypeFollow = featureFollowTypeConfig;
    }

    public final void setFTypeGAction(FeatureTypeConfig featureTypeConfig) {
        this.fTypeGAction = featureTypeConfig;
    }

    public final void setFTypeHar(FeatureHarTypeConfig featureHarTypeConfig) {
        this.fTypeHar = featureHarTypeConfig;
    }

    public final void setFTypeLiveEcom(FeatureLiveEcomTypeConfig featureLiveEcomTypeConfig) {
        this.fTypeLiveEcom = featureLiveEcomTypeConfig;
    }

    public final void setFTypeMemory(FeatureMemoryConfig featureMemoryConfig) {
        this.fTypeMemory = featureMemoryConfig;
    }

    public final void setFTypeMyPage(FeatureMyPageTypeConfig featureMyPageTypeConfig) {
        this.fTypeMyPage = featureMyPageTypeConfig;
    }

    public final void setFTypeNegFeedback(FeatureNegFeedbackTypeConfig featureNegFeedbackTypeConfig) {
        this.fTypeNegFeedback = featureNegFeedbackTypeConfig;
    }

    public final void setFTypePhone(FeaturePhoneTypeConfig featurePhoneTypeConfig) {
        this.fTypePhone = featurePhoneTypeConfig;
    }

    public final void setFTypePitaya(FeaturePitayaTypeConfig featurePitayaTypeConfig) {
        this.fTypePitaya = featurePitayaTypeConfig;
    }

    public final void setFTypePlay(FeaturePlayTypeConfig featurePlayTypeConfig) {
        this.fTypePlay = featurePlayTypeConfig;
    }

    public final void setFTypePlay2(FeaturePlay2TypeConfig featurePlay2TypeConfig) {
        this.fTypePlay2 = featurePlay2TypeConfig;
    }

    public final void setFTypePortrait(FeaturePortraitTypeConfig featurePortraitTypeConfig) {
        this.fTypePortrait = featurePortraitTypeConfig;
    }

    public final void setFTypePosFeedback(FeaturePosFeedbackTypeConfig featurePosFeedbackTypeConfig) {
        this.fTypePosFeedback = featurePosFeedbackTypeConfig;
    }

    public final void setFTypeProfile(FeatureProfileTypeConfig featureProfileTypeConfig) {
        this.fTypeProfile = featureProfileTypeConfig;
    }

    public final void setFTypeRelated(FeatureRelatedTypeConfig featureRelatedTypeConfig) {
        this.fTypeRelated = featureRelatedTypeConfig;
    }

    public final void setFTypeRiskDetect(FeatureRiskDetectConfig featureRiskDetectConfig) {
        this.fTypeRiskDetect = featureRiskDetectConfig;
    }

    public final void setFTypeSensor(FeatureSensorTypeConfig featureSensorTypeConfig) {
        this.fTypeSensor = featureSensorTypeConfig;
    }

    public final void setFTypeServiceTab(FeatureServiceTabTypeConfig featureServiceTabTypeConfig) {
        this.fTypeServiceTab = featureServiceTabTypeConfig;
    }

    public final void setFTypeSession(FeatureSessionTypeConfig featureSessionTypeConfig) {
        this.fTypeSession = featureSessionTypeConfig;
    }

    public final void setFTypeSkip(FeatureSkipTypeConfig featureSkipTypeConfig) {
        this.fTypeSkip = featureSkipTypeConfig;
    }

    public final void setFTypeSpeed(FeatureSpeedTypeConfig featureSpeedTypeConfig) {
        this.fTypeSpeed = featureSpeedTypeConfig;
    }

    public final void setFTypeTimeSeries(FeatureTimeSeriesTypeConfig featureTimeSeriesTypeConfig) {
        this.fTypeTimeSeries = featureTimeSeriesTypeConfig;
    }

    public final void setFTypeTimeSeriesDay(FeatureTimeSeriesDayTypeConfig featureTimeSeriesDayTypeConfig) {
        this.fTypeTimeSeriesDay = featureTimeSeriesDayTypeConfig;
    }

    public final void setFTypeTimeWindow(FeatureTimeWindowTypeConfig featureTimeWindowTypeConfig) {
        this.fTypeTimeWindow = featureTimeWindowTypeConfig;
    }

    public final void setFTypeUser(FeatureUserTypeConfig featureUserTypeConfig) {
        this.fTypeUser = featureUserTypeConfig;
    }

    public final void setFTypeUserPage(FeatureUserPageTypeConfig featureUserPageTypeConfig) {
        this.fTypeUserPage = featureUserPageTypeConfig;
    }

    public final void setFeatureFilterKeys(String str) {
        this.featureFilterKeys = str;
    }

    public final void setIgnoreZeroOrEmpty(boolean z) {
        this.ignoreZeroOrEmpty = z;
    }

    public final void setTargetTag(List<String> list) {
        this.targetTag = list;
    }

    public final void setFeatureFilterKeyArray(JSONArray array) {
        Intrinsics.checkNotNullParameter(array, "array");
        HashSet hashSet = new HashSet();
        int length = array.length();
        for (int i = 0; i < length; i++) {
            hashSet.add(array.optString(i));
        }
        this._featureFilterKeySet = hashSet;
    }

    public InputFeaturesConfig(Parcel parcel) {
        boolean z;
        this.fTypePlay = (FeaturePlayTypeConfig) parcel.readParcelable(FeaturePlayTypeConfig.class.getClassLoader());
        this.fTypePlay2 = (FeaturePlay2TypeConfig) parcel.readParcelable(FeaturePlay2TypeConfig.class.getClassLoader());
        this.fTypeFeed = (FeatureFeedTypeConfig) parcel.readParcelable(FeatureFeedTypeConfig.class.getClassLoader());
        this.fTypeFollow = (FeatureFollowTypeConfig) parcel.readParcelable(FeatureFollowTypeConfig.class.getClassLoader());
        this.fTypeRelated = (FeatureRelatedTypeConfig) parcel.readParcelable(FeatureRelatedTypeConfig.class.getClassLoader());
        this.fTypeProfile = (FeatureProfileTypeConfig) parcel.readParcelable(FeatureProfileTypeConfig.class.getClassLoader());
        this.fTypeServiceTab = (FeatureServiceTabTypeConfig) parcel.readParcelable(FeatureServiceTabTypeConfig.class.getClassLoader());
        this.fTypeUserPage = (FeatureUserPageTypeConfig) parcel.readParcelable(FeatureUserPageTypeConfig.class.getClassLoader());
        this.fTypeMyPage = (FeatureMyPageTypeConfig) parcel.readParcelable(FeatureMyPageTypeConfig.class.getClassLoader());
        this.fTypeComment = (FeatureCommentTypeConfig) parcel.readParcelable(FeatureCommentTypeConfig.class.getClassLoader());
        this.fTypeFinish = (FeatureFinishTypeConfig) parcel.readParcelable(FeatureFinishTypeConfig.class.getClassLoader());
        this.fTypeSkip = (FeatureSkipTypeConfig) parcel.readParcelable(FeatureSkipTypeConfig.class.getClassLoader());
        this.fTypePosFeedback = (FeaturePosFeedbackTypeConfig) parcel.readParcelable(FeaturePosFeedbackTypeConfig.class.getClassLoader());
        this.fTypeNegFeedback = (FeatureNegFeedbackTypeConfig) parcel.readParcelable(FeatureNegFeedbackTypeConfig.class.getClassLoader());
        this.fTypeUser = (FeatureUserTypeConfig) parcel.readParcelable(FeatureUserTypeConfig.class.getClassLoader());
        this.fTypeSpeed = (FeatureSpeedTypeConfig) parcel.readParcelable(FeatureSpeedTypeConfig.class.getClassLoader());
        this.fTypeGAction = (FeatureTypeConfig) parcel.readParcelable(FeatureTypeConfig.class.getClassLoader());
        this.fTypeCtr = (FeatureCtrTypeConfig) parcel.readParcelable(FeatureCtrTypeConfig.class.getClassLoader());
        this.fTypeHar = (FeatureHarTypeConfig) parcel.readParcelable(FeatureHarTypeConfig.class.getClassLoader());
        this.fTypePhone = (FeaturePhoneTypeConfig) parcel.readParcelable(FeaturePhoneTypeConfig.class.getClassLoader());
        this.fTypeSensor = (FeatureSensorTypeConfig) parcel.readParcelable(FeatureSensorTypeConfig.class.getClassLoader());
        this.fTypeAdPlay = (FeatureAdPlayTypeConfig) parcel.readParcelable(FeatureAdPlayTypeConfig.class.getClassLoader());
        this.fTypeAppExit = (FeatureAppExitTypeConfig) parcel.readParcelable(FeatureAppExitTypeConfig.class.getClassLoader());
        this.fTypeLiveEcom = (FeatureLiveEcomTypeConfig) parcel.readParcelable(FeatureLiveEcomTypeConfig.class.getClassLoader());
        this.fTypeC2Feed = (FeatureC2FeedTypeConfig) parcel.readParcelable(FeatureC2FeedTypeConfig.class.getClassLoader());
        this.fTypePitaya = (FeaturePitayaTypeConfig) parcel.readParcelable(FeaturePitayaTypeConfig.class.getClassLoader());
        this.fTypePortrait = (FeaturePortraitTypeConfig) parcel.readParcelable(FeaturePortraitTypeConfig.class.getClassLoader());
        this.fTypeCombine = (FeatureCombineTypeConfig) parcel.readParcelable(FeatureCombineTypeConfig.class.getClassLoader());
        this.fTypeTimeSeries = (FeatureTimeSeriesTypeConfig) parcel.readParcelable(FeatureTimeSeriesTypeConfig.class.getClassLoader());
        this.fTypeTimeSeriesDay = (FeatureTimeSeriesDayTypeConfig) parcel.readParcelable(FeatureTimeSeriesDayTypeConfig.class.getClassLoader());
        this.fTypeActionSta = (FeatureActionStaTypeConfig) parcel.readParcelable(FeatureActionStaTypeConfig.class.getClassLoader());
        this.fTypeSession = (FeatureSessionTypeConfig) parcel.readParcelable(FeatureSessionTypeConfig.class.getClassLoader());
        this.fTypeTimeWindow = (FeatureTimeWindowTypeConfig) parcel.readParcelable(FeatureTimeWindowTypeConfig.class.getClassLoader());
        this.fTypeFantaSeq = (FeatureFantaSeqTypeConfig) parcel.readParcelable(FeatureFantaSeqTypeConfig.class.getClassLoader());
        this.fTypeFantaSingle = (FeatureFantaSingleTypeConfig) parcel.readParcelable(FeatureFantaSingleTypeConfig.class.getClassLoader());
        this.fTypeCrowdType = (FeatureCrowdTypeConfig) parcel.readParcelable(FeatureCrowdTypeConfig.class.getClassLoader());
        this.fIncentiveType = (FeatureIncentiveConfig) parcel.readParcelable(FeatureIncentiveConfig.class.getClassLoader());
        this.fTypeRiskDetect = (FeatureRiskDetectConfig) parcel.readParcelable(FeatureRiskDetectConfig.class.getClassLoader());
        this.fTypeFeedAweme = (FeatureFeedAwemeConfig) parcel.readParcelable(FeatureFeedAwemeConfig.class.getClassLoader());
        this.fTypeMemory = (FeatureMemoryConfig) parcel.readParcelable(FeatureMemoryConfig.class.getClassLoader());
        this.fTypeDDPF = (FeatureDDPFConfig) parcel.readParcelable(FeatureDDPFConfig.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.ignoreZeroOrEmpty = z;
        this.featureFilterKeys = parcel.readString();
        this.targetTag = parcel.createStringArrayList();
    }
}
