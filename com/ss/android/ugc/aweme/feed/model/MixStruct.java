package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.share.ShareInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.AutoMixAuthorInfo;
import com.ss.ugc.aweme.ChargeStrategyStruct;
import com.ss.ugc.aweme.MixChargeStruct;
import com.ss.ugc.aweme.MixVipInfoStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes28.dex */
public class MixStruct implements Serializable, Parcelable {

    @SerializedName("author")
    public User author;

    @SerializedName("auto_mix_author_info")
    public AutoMixAuthorInfo autoMixAuthorInfo;

    @SerializedName("charge_info")
    public MixChargeStruct chargeInfo;

    @SerializedName("charge_strategy")
    public ChargeStrategyStruct chargeStrategy;

    @SerializedName("cover_url")
    public UrlModel cover;

    @SerializedName("create_time")
    public long createTime;

    @SerializedName("desc")
    public String desc;

    @SerializedName("disable_display")
    public int disableDisplay;

    @SerializedName("disable_display_inner")
    public Integer disableDisplayInner;

    @SerializedName("enable_ad")
    public int enableAd;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;
    public MixExtra extraData;
    public String gdLabel;

    @SerializedName("has_recommend_mix")
    public int hasRecommendMix;

    @SerializedName("icon_url")
    public UrlModel icon;

    @SerializedName("inner_type")
    public int innerType;

    @SerializedName("is_iaa")
    public int isIaa;

    @SerializedName("is_serial_mix")
    public int isSerialMix;

    @SerializedName("mix_id")
    public String mixId;

    @SerializedName("mix_name")
    public String mixName;

    @SerializedName("mix_pic_type")
    public int mixPicType;

    @SerializedName("mix_type")
    public int mixType;

    @SerializedName("paid_episodes")
    public List<Long> paidEpisodes;

    @SerializedName("share_info")
    public ShareInfo shareInfo;

    @SerializedName("statis")
    public MixStatisStruct statis;

    @SerializedName("status")
    public MixStatusStruct status;

    @SerializedName("update_time")
    public long updateTime;

    @SerializedName("vip_info")
    public MixVipInfoStruct vipInfo;

    @SerializedName("watched_episode")
    public long watchedEpisode;

    @SerializedName("watched_item")
    public String watchedItem;
    public static final Parcelable.Creator<MixStruct> CREATOR = new C445510HSg(MixStruct.class);
    public static final ProtoAdapter<MixStruct> ADAPTER = new ProtobufMixStructV2Adapter();

    public interface MixSubType {
    }

    public interface MixType {
    }

    public interface SeriesType {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mixId);
        parcel.writeString(this.mixName);
        parcel.writeParcelable(this.cover, i);
        parcel.writeParcelable(this.icon, i);
        parcel.writeParcelable(this.status, i);
        parcel.writeParcelable(this.statis, i);
        parcel.writeString(this.desc);
        parcel.writeParcelable(this.author, i);
        parcel.writeString(this.extra);
        parcel.writeParcelable(this.shareInfo, i);
        parcel.writeInt(this.mixType);
        parcel.writeParcelable(this.autoMixAuthorInfo, i);
        parcel.writeLong(this.createTime);
        parcel.writeLong(this.updateTime);
        parcel.writeString(this.watchedItem);
        parcel.writeLong(this.watchedEpisode);
        parcel.writeInt(this.hasRecommendMix);
        parcel.writeString(this.gdLabel);
        parcel.writeParcelable(this.extraData, i);
        parcel.writeParcelable(this.chargeStrategy, i);
        parcel.writeInt(this.isSerialMix);
        parcel.writeInt(this.mixPicType);
        parcel.writeInt(this.enableAd);
        parcel.writeParcelable(this.chargeInfo, i);
        parcel.writeParcelable(this.vipInfo, i);
        parcel.writeInt(this.isIaa);
        parcel.writeInt(this.disableDisplay);
        if (this.disableDisplayInner == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.disableDisplayInner.intValue());
        }
        parcel.writeList(this.paidEpisodes);
        parcel.writeInt(this.innerType);
    }

    public MixStruct() {
        this.gdLabel = "";
    }

    public static class MixExtra implements Serializable, Parcelable {
        public static final Parcelable.Creator<MixExtra> CREATOR = new C445510HSg(MixExtra.class);

        @SerializedName("chan_whole_view")
        public int chanWholeView;

        @SerializedName("game_content_collection_id")
        public String gameContentCollectionId;

        @SerializedName("is_author_set_self_see")
        public int isAuthorSetSelfSee;

        @SerializedName("last_added_item_time")
        public long lastUpdateTime;

        @SerializedName("sub_type")
        public int mixSubType;

        @SerializedName("playlist_info")
        public String playListInfo;

        @SerializedName("playlist_schema")
        public String playListSchema;

        @SerializedName("series_type")
        public String seriesType;

        @SerializedName("vip_info")
        public MixVipInfoStruct vipInfo;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.mixSubType);
            parcel.writeString(this.gameContentCollectionId);
            parcel.writeString(this.playListInfo);
            parcel.writeLong(this.lastUpdateTime);
            parcel.writeString(this.playListSchema);
            parcel.writeInt(this.chanWholeView);
            parcel.writeString(this.seriesType);
            parcel.writeInt(this.isAuthorSetSelfSee);
            parcel.writeParcelable(this.vipInfo, i);
        }

        public MixExtra() {
            this.gameContentCollectionId = "";
            this.playListInfo = "";
            this.playListSchema = "";
            this.seriesType = "";
        }

        public MixExtra(Parcel parcel) {
            this.gameContentCollectionId = "";
            this.playListInfo = "";
            this.playListSchema = "";
            this.seriesType = "";
            this.mixSubType = parcel.readInt();
            this.gameContentCollectionId = parcel.readString();
            this.playListInfo = parcel.readString();
            this.lastUpdateTime = parcel.readLong();
            this.playListSchema = parcel.readString();
            this.chanWholeView = parcel.readInt();
            this.seriesType = parcel.readString();
            this.isAuthorSetSelfSee = parcel.readInt();
            this.vipInfo = (MixVipInfoStruct) parcel.readParcelable(MixVipInfoStruct.class.getClassLoader());
        }
    }

    public String getGameContentCollectionId() {
        MixExtra extraData = getExtraData();
        if (extraData == null) {
            return "";
        }
        return extraData.gameContentCollectionId;
    }

    public String getPlayListInfo() {
        MixExtra extraData = getExtraData();
        if (extraData == null) {
            return "";
        }
        return extraData.playListInfo;
    }

    public String getPlayListSchema() {
        MixExtra extraData = getExtraData();
        if (extraData == null) {
            return "";
        }
        return extraData.playListSchema;
    }

    public String getSeriesType() {
        MixExtra extraData = getExtraData();
        if (extraData == null) {
            return "";
        }
        return extraData.seriesType;
    }

    public int getSubType() {
        MixExtra extraData = getExtraData();
        if (extraData == null) {
            return 0;
        }
        return extraData.mixSubType;
    }

    public MixExtra getExtraData() {
        if (this.extraData == null) {
            try {
                this.extraData = (MixExtra) new Gson().fromJson(this.extra, MixExtra.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mo.mix12", "gexd", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return this.extraData;
    }

    public void setSeriesType(String str) {
        MixExtra extraData = getExtraData();
        if (extraData == null) {
            return;
        }
        extraData.seriesType = str;
    }

    public void update(MixStruct mixStruct) {
        MixStatisStruct mixStatisStruct;
        if (mixStruct == null) {
            return;
        }
        String str = mixStruct.desc;
        if (str == null) {
            str = this.desc;
        }
        this.desc = str;
        MixStatisStruct mixStatisStruct2 = mixStruct.statis;
        if (mixStatisStruct2 != null && (mixStatisStruct = this.statis) != null) {
            mixStatisStruct.update(mixStatisStruct2);
        }
        MixExtra extraData = getExtraData();
        if (extraData != null) {
            MixExtra extraData2 = mixStruct.getExtraData();
            if (extraData2 != null) {
                if (extraData2.chanWholeView != 0) {
                    this.extraData = extraData2;
                    this.extra = mixStruct.extra;
                } else {
                    extraData2.chanWholeView = extraData.chanWholeView;
                    try {
                        this.extraData = null;
                        if (mixStruct.extra != null) {
                            JsonElement jsonElement = new JsonParser().parse(mixStruct.extra);
                            if (jsonElement instanceof JsonObject) {
                                JsonObject jsonObject = (JsonObject) jsonElement;
                                if (extraData.chanWholeView != 0 && !jsonObject.has("chan_whole_view")) {
                                    jsonObject.addProperty("chan_whole_view", Integer.valueOf(extraData.chanWholeView));
                                }
                                this.extra = new Gson().toJson((JsonElement) jsonObject);
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mo.mix12", "u", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            } else {
                mixStruct.extraData = extraData;
            }
        }
        this.status = mixStruct.status;
        this.mixId = mixStruct.mixId;
        this.mixName = mixStruct.mixName;
        this.cover = mixStruct.cover;
        this.icon = mixStruct.icon;
        this.author = mixStruct.author;
        this.shareInfo = mixStruct.shareInfo;
        this.mixType = mixStruct.mixType;
        this.innerType = mixStruct.innerType;
        this.autoMixAuthorInfo = mixStruct.autoMixAuthorInfo;
        this.createTime = mixStruct.createTime;
        this.updateTime = mixStruct.updateTime;
        this.watchedItem = mixStruct.watchedItem;
        this.watchedEpisode = mixStruct.watchedEpisode;
        this.hasRecommendMix = mixStruct.hasRecommendMix;
        this.chargeStrategy = mixStruct.chargeStrategy;
        this.isSerialMix = mixStruct.isSerialMix;
        this.mixPicType = mixStruct.mixPicType;
        this.enableAd = mixStruct.enableAd;
        this.chargeInfo = mixStruct.chargeInfo;
        this.vipInfo = mixStruct.vipInfo;
        this.disableDisplay = mixStruct.disableDisplay;
    }

    public MixStruct(Parcel parcel) {
        Integer numValueOf;
        this.gdLabel = "";
        this.mixId = parcel.readString();
        this.mixName = parcel.readString();
        this.cover = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.icon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.status = (MixStatusStruct) parcel.readParcelable(MixStatusStruct.class.getClassLoader());
        this.statis = (MixStatisStruct) parcel.readParcelable(MixStatisStruct.class.getClassLoader());
        this.desc = parcel.readString();
        this.author = (User) parcel.readParcelable(User.class.getClassLoader());
        this.extra = parcel.readString();
        this.shareInfo = (ShareInfo) parcel.readParcelable(ShareInfo.class.getClassLoader());
        this.mixType = parcel.readInt();
        this.autoMixAuthorInfo = (AutoMixAuthorInfo) parcel.readParcelable(AutoMixAuthorInfo.class.getClassLoader());
        this.createTime = parcel.readLong();
        this.updateTime = parcel.readLong();
        this.watchedItem = parcel.readString();
        this.watchedEpisode = parcel.readLong();
        this.hasRecommendMix = parcel.readInt();
        this.gdLabel = parcel.readString();
        this.extraData = (MixExtra) parcel.readParcelable(MixExtra.class.getClassLoader());
        this.chargeStrategy = (ChargeStrategyStruct) parcel.readParcelable(ChargeStrategyStruct.class.getClassLoader());
        this.isSerialMix = parcel.readInt();
        this.mixPicType = parcel.readInt();
        this.enableAd = parcel.readInt();
        this.chargeInfo = (MixChargeStruct) parcel.readParcelable(MixChargeStruct.class.getClassLoader());
        this.vipInfo = (MixVipInfoStruct) parcel.readParcelable(MixVipInfoStruct.class.getClassLoader());
        this.isIaa = parcel.readInt();
        this.disableDisplay = parcel.readInt();
        if (parcel.readByte() == 0) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.disableDisplayInner = numValueOf;
        this.paidEpisodes = parcel.readArrayList(MixStruct.class.getClassLoader());
        this.innerType = parcel.readInt();
    }
}
