package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.share.ShareInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class SeriesStructV2 implements Serializable, Parcelable {

    @SerializedName("actors")
    public List<SeriesPlayerStruct> actors;

    @SerializedName("ad_setting_info")
    public AdSettingInfo adSettingInfo;

    @SerializedName("ad_show_strategy")
    public AdShowStrategy adShowStrategy;

    @SerializedName("author")
    public User author;

    @SerializedName("charge_info")
    public MixChargeStruct chargeInfo;

    @SerializedName("charge_strategy")
    public ChargeStrategyStruct chargeStrategy;

    @SerializedName("content_sub_type")
    public int contentSubType;

    @SerializedName("cover_label")
    public String coverLabel;

    @SerializedName("cover_url")
    public UrlModel coverUrl;

    @SerializedName("custom_cover_label")
    public CustomCoverLabelStruct customCoverLabel;

    @SerializedName("dark_icon_url")
    public UrlModel darkIconUrl;

    @SerializedName("desc")
    public String desc;

    @SerializedName("disable_display_bar")
    public Integer disableDisplayBar;

    @SerializedName("disable_display_bar_inner")
    public Integer disableDisplayBarInner;

    @SerializedName("enable_use_new_ent_data")
    public boolean enableUseNewEntData;

    @SerializedName("ent_vip_data")
    public EntVIPDataStruct entVipData;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;

    @SerializedName("feed_continue_play_block_strategy")
    public FeedContinuePlayBlockStrategy feedContinuePlayBlockStrategy;

    @SerializedName("horizontal_cover_url")
    public UrlModel horizontalCoverUrl;

    @SerializedName("icon_url")
    public UrlModel iconUrl;

    @SerializedName("is_charge_series")
    public Integer isChargeSeries;

    @SerializedName("is_exclusive")
    public Boolean isExclusive;

    @SerializedName("is_iaa")
    public int isIaa;

    @SerializedName("light_icon_url")
    public UrlModel lightIconUrl;

    @SerializedName("log_extra")
    public String logExtra;

    @SerializedName("marketing_exposure_info")
    public MarketingExposureInfo marketingExposureInfo;

    @SerializedName("paid_episodes")
    public List<Long> paidEpisodes;

    @SerializedName("platform_limit_free_config")
    public SeriesLimitFreeConfig platformLimitFreeConfig;

    @SerializedName("pre_access_data")
    public EntPreAccessDataStruct preAccessData;

    @SerializedName("re_creation_matched_start_play_info")
    public ReCreationMatchedStartPlayInfo reCreationMatchedStartPlayInfo;

    @SerializedName("re_creation_matched_watched_info")
    public ReCreationMatchedWatchedInfo reCreationMatchedWatchedInfo;

    @SerializedName("real_name")
    public String realName;

    @SerializedName("recommend_color")
    public List<Integer> recommendColor;

    @SerializedName("rights_info")
    public SeriesRightsInfo rightsInfo;

    @SerializedName("series_aweme_recommend_entrance")
    public SeriesAwemeRecommendEntranceStruct seriesAwemeRecommendEntrance;

    @SerializedName("series_bar_tag_info")
    public SeriesBarTagInfo seriesBarTagInfo;

    @SerializedName("series_comment_top_bar")
    public SeriesCommentTopBar seriesCommentTopBar;

    @SerializedName("series_content_types")
    public List<SeriesContentStruct> seriesContentTypes;

    @SerializedName("series_content_types_new")
    public List<SeriesContentStruct> seriesContentTypesNew;

    @SerializedName("series_icp")
    public SeriesIcpStruct seriesIcp;

    @SerializedName("series_id")
    public String seriesId;

    @SerializedName("series_interactive")
    public SeriesInteractive seriesInteractive;

    @SerializedName("series_name")
    public String seriesName;

    @SerializedName("series_paid_type_list")
    public List<Integer> seriesPaidTypeList;

    @SerializedName("series_price")
    public Long seriesPrice;

    @SerializedName("series_rank_info")
    public SeriesRankInfoStruct seriesRankInfo;

    @SerializedName("series_type")
    public Integer seriesType;

    @SerializedName("series_ui_config")
    public SeriesUIConfig seriesUiConfig;

    @SerializedName("share_info")
    public ShareInfo shareInfo;

    @SerializedName("stats")
    public SeriesStatsStruct stats;

    @SerializedName("status")
    public SeriesStatusStruct status;

    @SerializedName("watched_episode")
    public Long watchedEpisode;

    @SerializedName("watched_item")
    public String watchedItem;

    @SerializedName("watched_time")
    public Long watchedTime;
    public static final Parcelable.Creator<SeriesStructV2> CREATOR = new C445510HSg(SeriesStructV2.class);
    public static final ProtoAdapter<SeriesStructV2> ADAPTER = new ProtobufSeriesStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.seriesId);
        parcel.writeString(this.seriesName);
        parcel.writeParcelable(this.coverUrl, i);
        parcel.writeParcelable(this.iconUrl, i);
        parcel.writeParcelable(this.status, i);
        parcel.writeParcelable(this.stats, i);
        parcel.writeString(this.desc);
        parcel.writeParcelable(this.author, i);
        parcel.writeString(this.extra);
        parcel.writeParcelable(this.shareInfo, i);
        parcel.writeTypedList(this.seriesContentTypes);
        parcel.writeString(this.watchedItem);
        if (this.watchedEpisode == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.watchedEpisode.longValue());
        }
        if (this.isExclusive == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.isExclusive.booleanValue() ? (byte) 1 : (byte) 0);
        }
        if (this.seriesType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.seriesType.intValue());
        }
        parcel.writeParcelable(this.seriesRankInfo, i);
        if (this.isChargeSeries == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.isChargeSeries.intValue());
        }
        if (this.seriesPrice == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.seriesPrice.longValue());
        }
        if (this.watchedTime == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.watchedTime.longValue());
        }
        parcel.writeParcelable(this.horizontalCoverUrl, i);
        parcel.writeList(this.recommendColor);
        parcel.writeParcelable(this.chargeStrategy, i);
        parcel.writeParcelable(this.chargeInfo, i);
        parcel.writeInt(this.isIaa);
        parcel.writeParcelable(this.entVipData, i);
        parcel.writeString(this.coverLabel);
        parcel.writeParcelable(this.seriesIcp, i);
        parcel.writeParcelable(this.preAccessData, i);
        parcel.writeString(this.logExtra);
        parcel.writeParcelable(this.seriesUiConfig, i);
        parcel.writeList(this.seriesPaidTypeList);
        parcel.writeParcelable(this.adSettingInfo, i);
        parcel.writeList(this.paidEpisodes);
        parcel.writeParcelable(this.reCreationMatchedWatchedInfo, i);
        parcel.writeParcelable(this.reCreationMatchedStartPlayInfo, i);
        parcel.writeParcelable(this.seriesBarTagInfo, i);
        parcel.writeParcelable(this.marketingExposureInfo, i);
        parcel.writeParcelable(this.seriesAwemeRecommendEntrance, i);
        parcel.writeParcelable(this.customCoverLabel, i);
        parcel.writeParcelable(this.seriesCommentTopBar, i);
        parcel.writeParcelable(this.feedContinuePlayBlockStrategy, i);
        parcel.writeParcelable(this.platformLimitFreeConfig, i);
        if (this.disableDisplayBar == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.disableDisplayBar.intValue());
        }
        if (this.disableDisplayBarInner == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.disableDisplayBarInner.intValue());
        }
        parcel.writeParcelable(this.rightsInfo, i);
        parcel.writeByte(this.enableUseNewEntData ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.contentSubType);
        parcel.writeParcelable(this.seriesInteractive, i);
        parcel.writeParcelable(this.darkIconUrl, i);
        parcel.writeParcelable(this.lightIconUrl, i);
        parcel.writeTypedList(this.seriesContentTypesNew);
        parcel.writeTypedList(this.actors);
        parcel.writeString(this.realName);
        parcel.writeParcelable(this.adShowStrategy, i);
    }

    public SeriesStructV2() {
    }

    public String getCompassId() {
        String strOptString = "";
        if (!TextUtils.isEmpty(this.extra)) {
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(this.extra).optJSONObject("compass_identifier");
                if (jSONObjectOptJSONObject != null) {
                    strOptString = jSONObjectOptJSONObject.optString("compass_id");
                    return strOptString;
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.u.aw.SeriesStructV2", "getCompassId", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return strOptString;
    }

    public long getTotalDuration() {
        long jOptLong = 0;
        if (!TextUtils.isEmpty(this.extra)) {
            try {
                jOptLong = new JSONObject(this.extra).optLong("total_duration", 0L);
                return jOptLong;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.u.aw.SeriesStructV2", "gtotdu", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return jOptLong;
    }

    public SeriesStructV2(Parcel parcel) {
        boolean z;
        this.seriesId = parcel.readString();
        this.seriesName = parcel.readString();
        this.coverUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.iconUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.status = (SeriesStatusStruct) parcel.readParcelable(SeriesStatusStruct.class.getClassLoader());
        this.stats = (SeriesStatsStruct) parcel.readParcelable(SeriesStatsStruct.class.getClassLoader());
        this.desc = parcel.readString();
        this.author = (User) parcel.readParcelable(User.class.getClassLoader());
        this.extra = parcel.readString();
        this.shareInfo = (ShareInfo) parcel.readParcelable(ShareInfo.class.getClassLoader());
        Parcelable.Creator<SeriesContentStruct> creator = SeriesContentStruct.CREATOR;
        this.seriesContentTypes = parcel.createTypedArrayList(creator);
        this.watchedItem = parcel.readString();
        if (parcel.readByte() == 0) {
            this.watchedEpisode = null;
        } else {
            this.watchedEpisode = Long.valueOf(parcel.readLong());
        }
        if (parcel.readByte() == 0) {
            this.isExclusive = null;
        } else {
            if (parcel.readByte() != 0) {
                z = true;
            } else {
                z = false;
            }
            this.isExclusive = Boolean.valueOf(z);
        }
        if (parcel.readByte() == 0) {
            this.seriesType = null;
        } else {
            this.seriesType = Integer.valueOf(parcel.readInt());
        }
        this.seriesRankInfo = (SeriesRankInfoStruct) parcel.readParcelable(SeriesRankInfoStruct.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.isChargeSeries = null;
        } else {
            this.isChargeSeries = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.seriesPrice = null;
        } else {
            this.seriesPrice = Long.valueOf(parcel.readLong());
        }
        if (parcel.readByte() == 0) {
            this.watchedTime = null;
        } else {
            this.watchedTime = Long.valueOf(parcel.readLong());
        }
        this.horizontalCoverUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.recommendColor = parcel.readArrayList(SeriesStructV2.class.getClassLoader());
        this.chargeStrategy = (ChargeStrategyStruct) parcel.readParcelable(ChargeStrategyStruct.class.getClassLoader());
        this.chargeInfo = (MixChargeStruct) parcel.readParcelable(MixChargeStruct.class.getClassLoader());
        this.isIaa = parcel.readInt();
        this.entVipData = (EntVIPDataStruct) parcel.readParcelable(EntVIPDataStruct.class.getClassLoader());
        this.coverLabel = parcel.readString();
        this.seriesIcp = (SeriesIcpStruct) parcel.readParcelable(SeriesIcpStruct.class.getClassLoader());
        this.preAccessData = (EntPreAccessDataStruct) parcel.readParcelable(EntPreAccessDataStruct.class.getClassLoader());
        this.logExtra = parcel.readString();
        this.seriesUiConfig = (SeriesUIConfig) parcel.readParcelable(SeriesUIConfig.class.getClassLoader());
        this.seriesPaidTypeList = parcel.readArrayList(SeriesStructV2.class.getClassLoader());
        this.adSettingInfo = (AdSettingInfo) parcel.readParcelable(AdSettingInfo.class.getClassLoader());
        this.paidEpisodes = parcel.readArrayList(SeriesStructV2.class.getClassLoader());
        this.reCreationMatchedWatchedInfo = (ReCreationMatchedWatchedInfo) parcel.readParcelable(ReCreationMatchedWatchedInfo.class.getClassLoader());
        this.reCreationMatchedStartPlayInfo = (ReCreationMatchedStartPlayInfo) parcel.readParcelable(ReCreationMatchedStartPlayInfo.class.getClassLoader());
        this.seriesBarTagInfo = (SeriesBarTagInfo) parcel.readParcelable(SeriesBarTagInfo.class.getClassLoader());
        this.marketingExposureInfo = (MarketingExposureInfo) parcel.readParcelable(MarketingExposureInfo.class.getClassLoader());
        this.seriesAwemeRecommendEntrance = (SeriesAwemeRecommendEntranceStruct) parcel.readParcelable(SeriesAwemeRecommendEntranceStruct.class.getClassLoader());
        this.customCoverLabel = (CustomCoverLabelStruct) parcel.readParcelable(CustomCoverLabelStruct.class.getClassLoader());
        this.seriesCommentTopBar = (SeriesCommentTopBar) parcel.readParcelable(SeriesCommentTopBar.class.getClassLoader());
        this.feedContinuePlayBlockStrategy = (FeedContinuePlayBlockStrategy) parcel.readParcelable(FeedContinuePlayBlockStrategy.class.getClassLoader());
        this.platformLimitFreeConfig = (SeriesLimitFreeConfig) parcel.readParcelable(SeriesLimitFreeConfig.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.disableDisplayBar = null;
        } else {
            this.disableDisplayBar = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.disableDisplayBarInner = null;
        } else {
            this.disableDisplayBarInner = Integer.valueOf(parcel.readInt());
        }
        this.rightsInfo = (SeriesRightsInfo) parcel.readParcelable(SeriesRightsInfo.class.getClassLoader());
        this.enableUseNewEntData = parcel.readByte() != 0;
        this.contentSubType = parcel.readInt();
        this.seriesInteractive = (SeriesInteractive) parcel.readParcelable(SeriesInteractive.class.getClassLoader());
        this.darkIconUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.lightIconUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.seriesContentTypesNew = parcel.createTypedArrayList(creator);
        this.actors = parcel.createTypedArrayList(SeriesPlayerStruct.CREATOR);
        this.realName = parcel.readString();
        this.adShowStrategy = (AdShowStrategy) parcel.readParcelable(AdShowStrategy.class.getClassLoader());
    }
}
