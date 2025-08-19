package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C0MPM;
import X.C0MXO;
import X.C1732620v4z;
import X.C1740710vI2;
import X.C559630LqQ;
import X.InterfaceC1732810v5I;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.model.IMUrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.longvideo.VideoHighLightIds;
import com.ss.android.ugc.aweme.feed.model.longvideo.VideoHighLightIdsKt;
import com.ss.android.ugc.aweme.im.abtest.MsgForwardTypeMapSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMShareMsgHintV2OptExp;
import com.ss.android.ugc.aweme.im.sdk.setting.ContentParseSetting;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.IntAsBooleanAdapter;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.ss.ugc.aweme.PayInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes29.dex */
public class ShareAwemeContent extends BaseContent implements InterfaceC1732810v5I, ContentWithAwemeState, Parcelable, C0MXO {
    public static String AWEME_TITLE = "l:aweme_legal_title";
    public static final Parcelable.Creator<ShareAwemeContent> CREATOR = new Parcelable.Creator<ShareAwemeContent>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ShareAwemeContent[] newArray(int i) {
            return new ShareAwemeContent[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ShareAwemeContent createFromParcel(Parcel parcel) {
            return new ShareAwemeContent(parcel);
        }
    };
    public static int SCENE_TYPE_AWEME_MENTION_1 = 1;
    public static int SCENE_TYPE_AWEME_MENTION_2 = 2;
    public static String awemeMsgHint = "";

    @SerializedName("anchor_info")
    public ContentAnchorInfo anchorInfo;
    public int awemeType;

    @SerializedName("content_name")
    public String contentName;

    @SerializedName("content_thumb")
    public IMUrlModel contentThumb;

    @SerializedName("cover_url")
    public IMUrlModel coverUrl;

    @SerializedName("create_id")
    public String createId;

    @SerializedName("ecom_share_track_params")
    public String ecomShareTrackParams;

    @SerializedName("cover_height")
    public float height;

    @SerializedName("hot_spot_create_time")
    public long hotSpotCreateTime;

    @SerializedName("is_aigc")
    public boolean isAigcEffct;

    @SerializedName("is_hot_spot_video")
    public boolean isHotSpotVideo;

    @SerializedName("is_story")
    @JsonAdapter(IntAsBooleanAdapter.class)
    public boolean isStory;

    @SerializedName("itemId")
    public String itemId;

    @SerializedName("item_mask_status")
    public int itemMaskStatus;

    @SerializedName("long_video_info")
    public LongVideoInfo longVideoInfo;

    @SerializedName("mask_url")
    public IMUrlModel maskUrl;

    @SerializedName("need_skip_strange")
    public int needSkipStrange;

    @SerializedName("pineapple")
    public String pineapple;
    public String pineappleRedpacketHint;

    @SerializedName("poi_track_params")
    public PoiTrackParams poiTrackParams;

    @SerializedName("profile_sec_uid")
    public String profileSecUid;

    @SerializedName("profile_uid")
    public String profileUid;

    @SerializedName("scene_type")
    public int sceneType;

    @SerializedName("secUID")
    public String secUid;

    @SerializedName("share_id")
    public String shareId;

    @SerializedName("share_with_timestamp")
    public int shareWithTime;

    @SerializedName("content_title")
    public String title;

    @SerializedName("uid")
    public String user;
    public String validTitle;
    public transient VideoHighLightIds videoHighLightIds;

    @SerializedName("cover_width")
    public float width;

    public static class ContentAnchorInfo implements Parcelable, Serializable {
        public static final Parcelable.Creator<ContentAnchorInfo> CREATOR = new Parcelable.Creator<ContentAnchorInfo>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent.ContentAnchorInfo.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public ContentAnchorInfo[] newArray(int i) {
                return new ContentAnchorInfo[i];
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public ContentAnchorInfo createFromParcel(Parcel parcel) {
                return new ContentAnchorInfo(parcel);
            }
        };

        @SerializedName("icons")
        public String[] anchorIconUrl;

        @SerializedName("ids")
        public String[] anchorIds;

        @SerializedName(MiPushMessage.KEY_TITLE)
        public String anchorTitle;

        @SerializedName("title_tag")
        public String anchorTitleTag;

        @SerializedName("type")
        public int anchorType;

        @SerializedName("commerce_info")
        public AnchorCommerceInfo commerceInfo;

        @SerializedName("custom_id")
        public String customId;

        @SerializedName("effect_social_data")
        public String effectSocialData;

        @SerializedName("is_image_template_sticker")
        public boolean isImageTemplateSticker;

        @SerializedName("music_id")
        public String musicId;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public static class AnchorCommerceInfo implements Serializable, Parcelable {
            public static final Parcelable.Creator<AnchorCommerceInfo> CREATOR = new Parcelable.Creator<AnchorCommerceInfo>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent.ContentAnchorInfo.AnchorCommerceInfo.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public AnchorCommerceInfo[] newArray(int i) {
                    return new AnchorCommerceInfo[i];
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public AnchorCommerceInfo createFromParcel(Parcel parcel) {
                    return new AnchorCommerceInfo(parcel);
                }
            };

            @SerializedName("channel_id")
            public String channelId;

            @SerializedName("channel_type")
            public int channelType;

            @SerializedName("elastic_title")
            public String elasticTitle;

            @SerializedName("icon")
            public String icon;

            @SerializedName("image")
            public String image;

            @SerializedName("price")
            public long price;

            @SerializedName("price_des")
            public String priceDes;

            @SerializedName("price_real")
            public long priceReal;

            @SerializedName("product_id")
            public String productId;

            @SerializedName("tags")
            public List<String> tags;

            @SerializedName(MiPushMessage.KEY_TITLE)
            public String title;

            @SerializedName("title_tag")
            public String titleTag;

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public AnchorCommerceInfo() {
            }

            public AnchorCommerceInfo(Parcel parcel) {
                this.image = parcel.readString();
                this.title = parcel.readString();
                this.price = parcel.readLong();
                this.tags = parcel.createStringArrayList();
                this.icon = parcel.readString();
                this.titleTag = parcel.readString();
                this.elasticTitle = parcel.readString();
                this.productId = parcel.readString();
                this.priceReal = parcel.readLong();
                this.priceDes = parcel.readString();
                this.channelId = parcel.readString();
                this.channelType = parcel.readInt();
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i) {
                parcel.writeString(this.image);
                parcel.writeString(this.title);
                parcel.writeLong(this.price);
                parcel.writeStringList(this.tags);
                parcel.writeString(this.icon);
                parcel.writeString(this.titleTag);
                parcel.writeString(this.elasticTitle);
                parcel.writeString(this.productId);
                parcel.writeLong(this.priceReal);
                parcel.writeString(this.priceDes);
                parcel.writeString(this.channelId);
                parcel.writeInt(this.channelType);
            }
        }

        public ContentAnchorInfo() {
        }

        public String[] getAnchorIconUrl() {
            return this.anchorIconUrl;
        }

        public String[] getAnchorId() {
            return this.anchorIds;
        }

        public String getAnchorTitle() {
            return this.anchorTitle;
        }

        public String getAnchorTitleTag() {
            return this.anchorTitleTag;
        }

        public int getAnchorType() {
            return this.anchorType;
        }

        public AnchorCommerceInfo getCommerceInfo() {
            return this.commerceInfo;
        }

        public String getCustomId() {
            return this.customId;
        }

        public String getEffectSocialData() {
            return this.effectSocialData;
        }

        public String getMusicId() {
            return this.musicId;
        }

        public boolean isImageTemplateSticker() {
            return this.isImageTemplateSticker;
        }

        public void setAnchorIconUrl(String[] strArr) {
            this.anchorIconUrl = strArr;
        }

        public void setAnchorId(String[] strArr) {
            this.anchorIds = strArr;
        }

        public void setAnchorTitle(String str) {
            this.anchorTitle = str;
        }

        public void setAnchorTitleTag(String str) {
            this.anchorTitleTag = str;
        }

        public void setAnchorType(int i) {
            this.anchorType = i;
        }

        public void setCommerceInfo(AnchorCommerceInfo anchorCommerceInfo) {
            this.commerceInfo = anchorCommerceInfo;
        }

        public void setCustomId(String str) {
            this.customId = str;
        }

        public void setEffectSocialData(String str) {
            this.effectSocialData = str;
        }

        public void setIsImageTemplateSticker(boolean z) {
            this.isImageTemplateSticker = z;
        }

        public void setMusicId(String str) {
            this.musicId = str;
        }

        public ContentAnchorInfo(Parcel parcel) {
            this.anchorIconUrl = parcel.createStringArray();
            this.anchorTitle = parcel.readString();
            this.anchorTitleTag = parcel.readString();
            this.anchorIds = parcel.createStringArray();
            this.customId = parcel.readString();
            this.anchorType = parcel.readInt();
            this.musicId = parcel.readString();
            this.commerceInfo = (AnchorCommerceInfo) parcel.readParcelable(AnchorCommerceInfo.class.getClassLoader());
            this.isImageTemplateSticker = parcel.readInt() == 1;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeStringArray(this.anchorIconUrl);
            parcel.writeString(this.anchorTitle);
            parcel.writeString(this.anchorTitleTag);
            parcel.writeStringArray(this.anchorIds);
            parcel.writeString(this.customId);
            parcel.writeInt(this.anchorType);
            parcel.writeString(this.musicId);
            parcel.writeParcelable(this.commerceInfo, i);
            parcel.writeInt(this.isImageTemplateSticker ? 1 : 0);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public static class LongVideoInfo implements Parcelable, Serializable {
        public static final Parcelable.Creator<LongVideoInfo> CREATOR = new Parcelable.Creator<LongVideoInfo>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent.LongVideoInfo.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public LongVideoInfo[] newArray(int i) {
                return new LongVideoInfo[i];
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public LongVideoInfo createFromParcel(Parcel parcel) {
                return new LongVideoInfo(parcel);
            }
        };
        public static final Float SCORE_DISPLAY_MIN = Float.valueOf(8.0f);

        @SerializedName("album_id")
        public String albumId;

        @SerializedName("episode_id")
        public String episodeId;

        @SerializedName("episode_type")
        public long episodeType;

        @SerializedName("group_source")
        public String groupSource;

        @SerializedName("label")
        public int label;

        @SerializedName("pay_type")
        public int payType;

        @SerializedName("rank")
        public int rank;

        @SerializedName("reward_list")
        public List<String> rewardList;

        @SerializedName("score")
        public String score;

        @SerializedName("seqs_count")
        public int seqsCount;

        @SerializedName(MiPushMessage.KEY_TITLE)
        public String title;

        @SerializedName("category_str_topic")
        public List<String> topicStringList;

        @SerializedName("type_list")
        public List<Integer> typeList;

        @SerializedName("category_str_type")
        public List<String> typeStringList;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public LongVideoInfo() {
        }

        public String getAlbumTypeText() {
            List<Integer> list = this.typeList;
            if (list == null || list.isEmpty()) {
                return "";
            }
            int iIntValue = this.typeList.get(0).intValue();
            if (iIntValue != 1) {
                if (iIntValue != 2) {
                    if (iIntValue != 3) {
                        if (iIntValue != 4) {
                            if (iIntValue != 5) {
                                if (iIntValue != 13) {
                                    return "";
                                }
                                return "少儿";
                            }
                            return "记录片";
                        }
                        return "综艺";
                    }
                    return "动漫";
                }
                return "电视剧";
            }
            return "电影";
        }

        public String getEpisodeTypeText() {
            switch ((int) this.episodeType) {
                case 1:
                    return "正片";
                case 2:
                    return "预告";
                case 3:
                    return "花絮";
                case 4:
                    return "剪辑";
                case 5:
                    return "片段";
                case 6:
                    return "高光";
                default:
                    return "";
            }
        }

        public String getLabelText() {
            int i = this.label;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 7) {
                                if (i != 100000) {
                                    return "";
                                }
                                return "正片";
                            }
                            return "专属会员";
                        }
                        return "限免";
                    }
                    return "付费";
                }
                return "会员";
            }
            return "独播";
        }

        public static String getSeqClassifier(List<Integer> list) {
            if (!list.isEmpty() && list.contains(4)) {
                return "期";
            }
            return "集";
        }

        public LongVideoInfo(Parcel parcel) {
            this.episodeId = parcel.readString();
            this.payType = parcel.readInt();
            this.episodeType = parcel.readLong();
            this.rank = parcel.readInt();
            this.seqsCount = parcel.readInt();
            this.title = parcel.readString();
            this.score = parcel.readString();
            this.label = parcel.readInt();
            this.albumId = parcel.readString();
            this.rewardList = parcel.createStringArrayList();
            this.groupSource = parcel.readString();
            if (this.typeList == null) {
                this.typeList = new ArrayList();
            }
            parcel.readList(this.typeList, ArrayList.class.getClassLoader());
            this.typeStringList = parcel.createStringArrayList();
            this.topicStringList = parcel.createStringArrayList();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.episodeId);
            parcel.writeInt(this.payType);
            parcel.writeLong(this.episodeType);
            parcel.writeInt(this.rank);
            parcel.writeInt(this.seqsCount);
            parcel.writeString(this.title);
            parcel.writeString(this.score);
            parcel.writeInt(this.label);
            parcel.writeString(this.albumId);
            parcel.writeStringList(this.rewardList);
            parcel.writeString(this.groupSource);
            parcel.writeList(this.typeList);
            parcel.writeStringList(this.typeStringList);
            parcel.writeStringList(this.topicStringList);
        }
    }

    public static class PoiTrackParams implements Parcelable, Serializable {
        public static final Parcelable.Creator<PoiTrackParams> CREATOR = new Parcelable.Creator<PoiTrackParams>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent.PoiTrackParams.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public PoiTrackParams[] newArray(int i) {
                return new PoiTrackParams[i];
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public PoiTrackParams createFromParcel(Parcel parcel) {
                return new PoiTrackParams(parcel);
            }
        };

        @SerializedName("life_share_ext")
        public String lifeShareExt;

        @SerializedName("poi_backend_type")
        public String poiBackendType;

        @SerializedName("poi_city")
        public String poiCity;

        @SerializedName("poi_id")
        public String poiId;

        @SerializedName("poi_label_type")
        public String poiLabelType;

        @SerializedName("poi_type")
        public String poiType;

        @SerializedName("product_bizline")
        public String productBizLine;

        @SerializedName("product_type")
        public String productType;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public PoiTrackParams() {
        }

        public PoiTrackParams(Parcel parcel) {
            this.poiId = parcel.readString();
            this.poiCity = parcel.readString();
            this.poiBackendType = parcel.readString();
            this.productType = parcel.readString();
            this.productBizLine = parcel.readString();
            this.poiType = parcel.readString();
            this.poiLabelType = parcel.readString();
            this.lifeShareExt = parcel.readString();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.poiId);
            parcel.writeString(this.poiCity);
            parcel.writeString(this.poiBackendType);
            parcel.writeString(this.productType);
            parcel.writeString(this.productBizLine);
            parcel.writeString(this.poiType);
            parcel.writeString(this.poiLabelType);
            parcel.writeString(this.lifeShareExt);
        }
    }

    public ContentAnchorInfo getAnchorInfo() {
        return this.anchorInfo;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.ContentWithAwemeState
    public String getAuthorNickName() {
        return this.contentName;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.ContentWithAwemeState
    public String getAuthorUid() {
        return this.user;
    }

    public int getAwemeType() {
        return this.awemeType;
    }

    public String getContentName() {
        return this.contentName;
    }

    public UrlModel getContentThumb() {
        return this.contentThumb;
    }

    public UrlModel getCoverUrl() {
        return this.coverUrl;
    }

    public String getCreateId() {
        return this.createId;
    }

    public String getEcomShareTrackParams() {
        return this.ecomShareTrackParams;
    }

    public float getHeight() {
        return this.height;
    }

    public long getHotSpotCreateTime() {
        return this.hotSpotCreateTime;
    }

    public String getItemId() {
        return this.itemId;
    }

    public LongVideoInfo getLongVideoInfo() {
        return this.longVideoInfo;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.ContentWithAwemeState
    public boolean getNeedMobError() {
        return this.isStory;
    }

    public int getNeedSkipStrange() {
        return this.needSkipStrange;
    }

    public String getPineapple() {
        return this.pineapple;
    }

    public PoiTrackParams getPoiTrackParams() {
        return this.poiTrackParams;
    }

    public String getProfileSecUid() {
        return this.profileSecUid;
    }

    public String getProfileUid() {
        return this.profileUid;
    }

    public int getSceneType() {
        return this.sceneType;
    }

    public String getSecUid() {
        return this.secUid;
    }

    public String getShareId() {
        return this.shareId;
    }

    public int getShareWithTime() {
        return this.shareWithTime;
    }

    public String getTitle() {
        return this.title;
    }

    public String getUser() {
        return this.user;
    }

    public float getWidth() {
        return this.width;
    }

    public boolean isHotSpotVideo() {
        return this.isHotSpotVideo;
    }

    public boolean isStory() {
        return this.isStory;
    }

    public ShareAwemeContent() {
        this.shareWithTime = -1;
    }

    public Boolean getAigcEffct() {
        return Boolean.valueOf(this.isAigcEffct);
    }

    @Override // X.C0MXO
    public float getMediaCoverHeight() {
        return getHeight();
    }

    @Override // X.C0MXO
    public UrlModel getMediaCoverUrl() {
        return getCoverUrl();
    }

    @Override // X.C0MXO
    public float getMediaCoverWidth() {
        return getWidth();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public byte getParcelVersion() {
        return ContentParseSetting.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public boolean isAutoMessageAweType() {
        int i = this.type;
        if (i != 800 && i != 803) {
            return false;
        }
        return true;
    }

    public boolean isAwemeMention() {
        int i = this.sceneType;
        if (i != SCENE_TYPE_AWEME_MENTION_1 && i != SCENE_TYPE_AWEME_MENTION_2) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getSearchContent() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getTitle());
        sb.append(" ");
        sb.append(getContentName());
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() {
        super.getMsgHint();
        if (!TextUtils.isEmpty(this.pineappleRedpacketHint)) {
            return this.pineappleRedpacketHint;
        }
        if (isAutoMessage()) {
            return C1740710vI2.LIZJ().getString(R.string.__res_0x7f113b76);
        }
        if (IMShareMsgHintV2OptExp.LIZIZ()) {
            String str = this.validTitle;
            if (str != null && !str.isEmpty()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(awemeMsgHint);
                sb.append(" ");
                sb.append(this.validTitle);
                return StringBuilderCache.release(sb);
            }
            return awemeMsgHint;
        }
        if (IMShareMsgHintV2OptExp.LIZJ()) {
            return awemeMsgHint;
        }
        return awemeMsgHint;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public void tryInit() {
        Context contextLIZJ = C1740710vI2.LIZJ();
        if (C1732620v4z.LIZIZ(this)) {
            if (IMShareMsgHintV2OptExp.LIZ()) {
                this.pineappleRedpacketHint = contextLIZJ.getString(R.string.__res_0x7f11496b);
            } else {
                this.pineappleRedpacketHint = contextLIZJ.getString(R.string.__res_0x7f11496d);
            }
        } else if (contextLIZJ == null) {
            return;
        }
        if (ContentFuncExtKt.isLongArticle(this)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(contextLIZJ.getString(R.string.__res_0x7f11496c));
            sb.append(this.title);
            awemeMsgHint = StringBuilderCache.release(sb);
            return;
        }
        awemeMsgHint = contextLIZJ.getString(R.string.__res_0x7f11496b);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public SharePackage generateSharePackage() {
        SharePackage sharePackageLIZ = C0MPM.LIZ("aweme");
        Bundle extras = sharePackageLIZ.getExtras();
        extras.putInt("aweme_type", getAwemeType());
        extras.putString("item_id_string", this.itemId);
        extras.putString("author_id", this.user);
        extras.putSerializable("video_cover", getCoverUrl());
        extras.putBoolean("is_hot_spot_video", isHotSpotVideo());
        if (!TextUtils.isEmpty(this.createId)) {
            try {
                extras.putLong("ad_id", Long.parseLong(this.createId));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.mo.sha101", "geshpac", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJ(e);
            }
        }
        if (this.ecomShareTrackParams != null) {
            PlatformAbility.LIZIZ.getShopping().LJJ();
            extras.putString("ecom_share_track_params", this.ecomShareTrackParams);
        }
        PoiTrackParams poiTrackParams = this.poiTrackParams;
        if (poiTrackParams != null) {
            extras.putString("poi_id", poiTrackParams.poiId);
            extras.putString("poi_type", this.poiTrackParams.poiType);
            extras.putString("poi_backend_type", this.poiTrackParams.poiBackendType);
            extras.putString("poi_label_type", this.poiTrackParams.poiLabelType);
            extras.putString("poi_city", this.poiTrackParams.poiCity);
            extras.putString("product_type", this.poiTrackParams.productType);
            extras.putString("product_bizline", this.poiTrackParams.productBizLine);
            extras.putString("life_share_ext", this.poiTrackParams.lifeShareExt);
        }
        addCommerceInfo(extras);
        return sharePackageLIZ;
    }

    public void setAnchorInfo(ContentAnchorInfo contentAnchorInfo) {
        this.anchorInfo = contentAnchorInfo;
    }

    public void setAwemeType(int i) {
        this.awemeType = i;
    }

    public void setContentName(String str) {
        this.contentName = str;
    }

    public void setCreateId(String str) {
        this.createId = str;
    }

    public void setEcomShareTrackParams(String str) {
        this.ecomShareTrackParams = str;
    }

    public void setHeight(float f) {
        this.height = f;
    }

    public void setHotSpotCreateTime(long j) {
        this.hotSpotCreateTime = j;
    }

    public void setHotSpotVideo(boolean z) {
        this.isHotSpotVideo = z;
    }

    public void setItemId(String str) {
        this.itemId = str;
    }

    public void setLongVideoInfo(LongVideoInfo longVideoInfo) {
        this.longVideoInfo = longVideoInfo;
    }

    public void setNeedSkipStrange(int i) {
        this.needSkipStrange = i;
    }

    public void setPineapple(String str) {
        this.pineapple = str;
    }

    public void setProfileSecUid(String str) {
        this.profileSecUid = str;
    }

    public void setProfileUid(String str) {
        this.profileUid = str;
    }

    public void setSceneType(int i) {
        this.sceneType = i;
    }

    public void setSecUid(String str) {
        this.secUid = str;
    }

    public void setShareId(String str) {
        this.shareId = str;
    }

    public void setShareWithTime(int i) {
        this.shareWithTime = i;
    }

    public void setStory(boolean z) {
        this.isStory = z;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setUser(String str) {
        this.user = str;
    }

    public void setWidth(float f) {
        this.width = f;
    }

    public void setAigcEffct(Boolean bool) {
        this.isAigcEffct = bool.booleanValue();
    }

    public void setContentThumb(UrlModel urlModel) {
        this.contentThumb = new IMUrlModel(urlModel);
    }

    public void setCoverUrl(UrlModel urlModel) {
        this.coverUrl = new IMUrlModel(urlModel);
    }

    public String getRefHint(boolean z) {
        if (isAwemeMention()) {
            if (!z) {
                return C1740710vI2.LIZJ().getString(R.string.__res_0x7f114851);
            }
            return C1740710vI2.LIZJ().getString(R.string.__res_0x7f114850);
        }
        return "";
    }

    public String getSceneSubTitle(boolean z) {
        if (isAwemeMention()) {
            if (!z) {
                return C1740710vI2.LIZJ().getString(R.string.__res_0x7f114852);
            }
            return C1740710vI2.LIZJ().getString(R.string.__res_0x7f11484e);
        }
        return "";
    }

    public void addCommerceInfo(Bundle bundle) {
        ContentAnchorInfo contentAnchorInfo = this.anchorInfo;
        if (contentAnchorInfo != null) {
            bundle.putInt("anchor_info_type", contentAnchorInfo.anchorType);
            ContentAnchorInfo.AnchorCommerceInfo anchorCommerceInfo = this.anchorInfo.commerceInfo;
            if (anchorCommerceInfo != null) {
                bundle.putString("anchor_commerce_info_image", anchorCommerceInfo.image);
                bundle.putString("anchor_commerce_info_title", anchorCommerceInfo.title);
                bundle.putLong("anchor_commerce_info_price", anchorCommerceInfo.price);
                if (anchorCommerceInfo.tags != null) {
                    bundle.putStringArrayList("anchor_commerce_info_tags", new ArrayList<>(anchorCommerceInfo.tags));
                }
                bundle.putString("anchor_commerce_info_icon", anchorCommerceInfo.icon);
                bundle.putString("anchor_commerce_info_title_tag", anchorCommerceInfo.titleTag);
                bundle.putString("anchor_commerce_info_elastic_title", anchorCommerceInfo.elasticTitle);
                bundle.putString("anchor_commerce_info_product_id", anchorCommerceInfo.productId);
                bundle.putString("anchor_commerce_info_channel_id", anchorCommerceInfo.channelId);
                bundle.putInt("anchor_commerce_info_channel_type", anchorCommerceInfo.channelType);
            }
        }
    }

    public void copy(ShareAwemeContent shareAwemeContent) {
        this.user = shareAwemeContent.user;
        this.secUid = shareAwemeContent.secUid;
        this.coverUrl = shareAwemeContent.coverUrl;
        this.itemId = shareAwemeContent.itemId;
        this.contentThumb = shareAwemeContent.contentThumb;
        this.contentName = shareAwemeContent.contentName;
        this.title = shareAwemeContent.title;
        this.width = shareAwemeContent.width;
        this.height = shareAwemeContent.height;
        this.isHotSpotVideo = shareAwemeContent.isHotSpotVideo;
        this.createId = shareAwemeContent.createId;
        this.hotSpotCreateTime = shareAwemeContent.hotSpotCreateTime;
        this.needSkipStrange = shareAwemeContent.needSkipStrange;
        this.anchorInfo = shareAwemeContent.anchorInfo;
        this.poiTrackParams = shareAwemeContent.poiTrackParams;
        this.ecomShareTrackParams = shareAwemeContent.ecomShareTrackParams;
        this.pineapple = shareAwemeContent.pineapple;
        this.sceneType = shareAwemeContent.sceneType;
        this.profileUid = shareAwemeContent.profileUid;
        this.profileSecUid = shareAwemeContent.profileSecUid;
        this.maskUrl = shareAwemeContent.maskUrl;
        this.isStory = shareAwemeContent.isStory;
        this.isAigcEffct = shareAwemeContent.isAigcEffct;
        this.awemeType = shareAwemeContent.awemeType;
        this.longVideoInfo = shareAwemeContent.longVideoInfo;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public BaseContent getForwardContent(int i) {
        Integer num;
        if (isAwemeMention()) {
            ShareAwemeContent shareAwemeContent = new ShareAwemeContent();
            shareAwemeContent.copy(this);
            shareAwemeContent.sceneType = 0;
            return shareAwemeContent;
        }
        HashMap<String, Map<String, Double>> map = MsgForwardTypeMapSetting.LIZ;
        int type = getType();
        Map map2 = (Map) ((Map) MsgForwardTypeMapSetting.LIZIZ.getValue()).get(Integer.valueOf(i));
        if (map2 != null && (num = (Integer) map2.get(Integer.valueOf(type))) != null) {
            type = num.intValue();
        }
        BaseContent forwardContent = super.getForwardContent(i);
        if (type != getType()) {
            forwardContent.setType(type);
        }
        return forwardContent;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint4RefMode(int i) {
        tryInit();
        if (!TextUtils.isEmpty(this.pineappleRedpacketHint)) {
            return this.pineappleRedpacketHint;
        }
        if (isAutoMessage()) {
            return C1740710vI2.LIZJ().getString(R.string.__res_0x7f113b76);
        }
        if (i == 1) {
            String str = this.validTitle;
            if (str != null && !str.isEmpty()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(awemeMsgHint);
                sb.append(" ");
                sb.append(this.validTitle);
                return StringBuilderCache.release(sb);
            }
            return awemeMsgHint;
        }
        if (i == 2) {
            return awemeMsgHint;
        }
        return awemeMsgHint;
    }

    public ShareAwemeContent(Parcel parcel) {
        boolean z;
        boolean z2;
        super(parcel);
        this.shareWithTime = -1;
        this.user = parcel.readString();
        this.secUid = parcel.readString();
        this.coverUrl = (IMUrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.itemId = parcel.readString();
        this.contentThumb = (IMUrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.contentName = parcel.readString();
        this.title = parcel.readString();
        this.width = parcel.readFloat();
        this.height = parcel.readFloat();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isHotSpotVideo = z;
        this.createId = parcel.readString();
        this.hotSpotCreateTime = parcel.readLong();
        this.needSkipStrange = parcel.readInt();
        this.anchorInfo = (ContentAnchorInfo) parcel.readParcelable(ContentAnchorInfo.class.getClassLoader());
        this.poiTrackParams = (PoiTrackParams) parcel.readParcelable(PoiTrackParams.class.getClassLoader());
        this.ecomShareTrackParams = parcel.readString();
        this.pineapple = parcel.readString();
        this.sceneType = parcel.readInt();
        this.pineappleRedpacketHint = parcel.readString();
        this.profileUid = parcel.readString();
        this.profileSecUid = parcel.readString();
        this.maskUrl = (IMUrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.isStory = z2;
        this.itemMaskStatus = parcel.readInt();
        if (parcel.readInt() == 1) {
            this.longVideoInfo = (LongVideoInfo) parcel.readParcelable(LongVideoInfo.class.getClassLoader());
        }
        this.shareId = parcel.readString();
        this.isAigcEffct = parcel.readByte() != 0;
        this.shareWithTime = parcel.readInt();
    }

    public static ShareAwemeContent fromSharePackage(SharePackage sharePackage) {
        Aweme awemeExtractAwemeFromSharePackage;
        VideoHighLightIds videoHighLightIdsLIZ;
        ShareAwemeContent shareAwemeContent = new ShareAwemeContent();
        shareAwemeContent.setUser(sharePackage.getExtras().getString("uid_for_share"));
        shareAwemeContent.setSecUid(sharePackage.getExtras().getString("sec_user_id"));
        shareAwemeContent.setItemId(sharePackage.getExtras().getString("item_id_string"));
        shareAwemeContent.setCoverUrl((UrlModel) sharePackage.getExtras().getSerializable("video_cover"));
        shareAwemeContent.setContentThumb((UrlModel) sharePackage.getExtras().getSerializable("thumb_for_share"));
        shareAwemeContent.setContentName(sharePackage.getExtras().getString("author_name"));
        shareAwemeContent.setWidth(sharePackage.getExtras().getInt("aweme_width"));
        shareAwemeContent.setHeight(sharePackage.getExtras().getInt("aweme_height"));
        shareAwemeContent.setHotSpotVideo(sharePackage.getExtras().getBoolean("is_hot_spot_video"));
        shareAwemeContent.setHotSpotCreateTime(System.currentTimeMillis() / 1000);
        shareAwemeContent.setAigcEffct(Boolean.valueOf(sharePackage.getExtras().getBoolean("is_aigc_to_im_share")));
        boolean zEquals = sharePackage.getExtras().getString("is_long_article", "0").equals(ProfileManager.VERSION);
        if (zEquals) {
            shareAwemeContent.setAwemeType(163);
            shareAwemeContent.setType(0);
        } else {
            shareAwemeContent.setAwemeType(0);
            shareAwemeContent.setType(800);
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (platformAbility.getShare().isAwemeSharePackage(sharePackage) && platformAbility.getShare().extractAwemeFromSharePackage(sharePackage).lvideoBrief != null) {
            LVideoBriefStruct lVideoBriefStruct = platformAbility.getShare().extractAwemeFromSharePackage(sharePackage).lvideoBrief;
            shareAwemeContent.setType(803);
            if (lVideoBriefStruct != null) {
                getLongVideoInfo(shareAwemeContent, lVideoBriefStruct);
                VideoHighLightIds videoHighLightIdsLIZ2 = VideoHighLightIdsKt.LIZ(platformAbility.getShare().extractAwemeFromSharePackage(sharePackage));
                if (videoHighLightIdsLIZ2 != null) {
                    shareAwemeContent.setItemId(videoHighLightIdsLIZ2.getParentAid());
                    LongVideoInfo longVideoInfo = shareAwemeContent.longVideoInfo;
                    if (longVideoInfo != null) {
                        longVideoInfo.episodeType = videoHighLightIdsLIZ2.getParentEpisodeType();
                        shareAwemeContent.videoHighLightIds = videoHighLightIdsLIZ2;
                    }
                }
            }
        } else if (platformAbility.getShare().isLongVideoSharePackage(sharePackage)) {
            LVideoBriefStruct lVideoBriefStruct2 = platformAbility.getShare().extractAwemeFromSharePackage(sharePackage).lvideoBrief;
            shareAwemeContent.setType(803);
            if (lVideoBriefStruct2 != null) {
                getLongVideoInfo(shareAwemeContent, lVideoBriefStruct2);
            }
        } else if (platformAbility.getShare().isAwemeSharePackage(sharePackage) && (awemeExtractAwemeFromSharePackage = platformAbility.getShare().extractAwemeFromSharePackage(sharePackage)) != null && (videoHighLightIdsLIZ = VideoHighLightIdsKt.LIZ(awemeExtractAwemeFromSharePackage)) != null) {
            shareAwemeContent.setItemId(videoHighLightIdsLIZ.getParentAid());
            shareAwemeContent.videoHighLightIds = videoHighLightIdsLIZ;
        }
        String string = sharePackage.getExtras().getString("long_article_title", "");
        if (zEquals && !string.isEmpty()) {
            shareAwemeContent.setTitle(string);
        } else {
            shareAwemeContent.setTitle(sharePackage.getExtras().getString("desc"));
        }
        shareAwemeContent.setNeedSkipStrange(sharePackage.getExtras().getInt("key_message_source", 0));
        if (sharePackage.getExtras().getStringArray("anchor_info_ids") != null) {
            ContentAnchorInfo contentAnchorInfo = new ContentAnchorInfo();
            contentAnchorInfo.setAnchorIconUrl(sharePackage.getExtras().getStringArray("anchor_info_icons"));
            contentAnchorInfo.setAnchorId(sharePackage.getExtras().getStringArray("anchor_info_ids"));
            contentAnchorInfo.setAnchorTitleTag(sharePackage.getExtras().getString("anchor_info_title_tag"));
            contentAnchorInfo.setAnchorTitle(sharePackage.getExtras().getString("anchor_info_title"));
            contentAnchorInfo.setAnchorType(sharePackage.getExtras().getInt("anchor_info_type"));
            contentAnchorInfo.setMusicId(sharePackage.getExtras().getString("anchor_info_music_id"));
            String string2 = sharePackage.getExtras().getString("anchor_custom_id");
            if (!TextUtils.isEmpty(string2)) {
                contentAnchorInfo.setCustomId(string2);
            }
            String string3 = sharePackage.getExtras().getString("anchor_effect_social_data");
            if (!TextUtils.isEmpty(string3)) {
                contentAnchorInfo.setEffectSocialData(string3);
            }
            shareAwemeContent.setAnchorInfo(contentAnchorInfo);
        }
        if (!TextUtils.isEmpty(sharePackage.getExtras().getString("poi_id"))) {
            PoiTrackParams poiTrackParams = new PoiTrackParams();
            shareAwemeContent.poiTrackParams = poiTrackParams;
            poiTrackParams.poiId = sharePackage.getExtras().getString("poi_id");
            shareAwemeContent.poiTrackParams.poiCity = sharePackage.getExtras().getString("poi_city");
            shareAwemeContent.poiTrackParams.poiBackendType = sharePackage.getExtras().getString("poi_backend_type");
            shareAwemeContent.poiTrackParams.poiType = sharePackage.getExtras().getString("poi_type");
            shareAwemeContent.poiTrackParams.poiLabelType = sharePackage.getExtras().getString("poi_label_type");
            if (!TextUtils.isEmpty(sharePackage.getExtras().getString("product_type"))) {
                shareAwemeContent.poiTrackParams.productType = sharePackage.getExtras().getString("product_type");
            }
            if (!TextUtils.isEmpty(sharePackage.getExtras().getString("product_bizline"))) {
                shareAwemeContent.poiTrackParams.productBizLine = sharePackage.getExtras().getString("product_bizline");
            }
            if (!TextUtils.isEmpty(sharePackage.getExtras().getString("life_share_ext"))) {
                shareAwemeContent.poiTrackParams.lifeShareExt = sharePackage.getExtras().getString("life_share_ext");
            }
        }
        getCommerceInfo(shareAwemeContent, sharePackage);
        if (sharePackage.getExtras().getBoolean("is_feed_playable")) {
            shareAwemeContent.createId = String.valueOf(sharePackage.getExtras().getLong("ad_id"));
        }
        Bundle extras = sharePackage.getExtras();
        platformAbility.getShopping().LJJ();
        shareAwemeContent.ecomShareTrackParams = extras.getString("ecom_share_track_params");
        String string4 = sharePackage.getExtras().getString("profile_uid");
        shareAwemeContent.profileUid = string4;
        if (string4 != null) {
            Aweme awemeById = platformAbility.getAweme().getAwemeById(sharePackage.getExtras().getString("item_id_string"));
            if (awemeById != null) {
                awemeById.setProfileUid(shareAwemeContent.profileUid);
            }
            platformAbility.getAweme().LLIIIZ(awemeById);
        }
        shareAwemeContent.profileSecUid = sharePackage.getExtras().getString("profile_sec_uid");
        shareAwemeContent.shareId = sharePackage.getExtras().getString("share_id");
        if (platformAbility.getShare().enableMarkTimeShare() && sharePackage.getExtras().getBoolean("is_select_mark_time_share")) {
            shareAwemeContent.setShareWithTime(sharePackage.getExtras().getInt("share_with_timestamp", -1));
        }
        return shareAwemeContent;
    }

    public static void getLongVideoInfo(ShareAwemeContent shareAwemeContent, LVideoBriefStruct lVideoBriefStruct) {
        AlbumInfoStruct albumInfoStruct = lVideoBriefStruct.albumInfo;
        EpisodeInfoStructNew episodeInfoStructNew = lVideoBriefStruct.episodeInfo;
        if (albumInfoStruct == null || episodeInfoStructNew == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("albumInfo");
            sb.append(albumInfoStruct);
            sb.append("episodeInfo");
            sb.append(episodeInfoStructNew);
            C559630LqQ.LIZLLL(new NullPointerException(StringBuilderCache.release(sb)), false);
        }
        LongVideoInfo longVideoInfo = new LongVideoInfo();
        longVideoInfo.title = albumInfoStruct.title;
        longVideoInfo.label = albumInfoStruct.labelV2;
        longVideoInfo.typeList = albumInfoStruct.typeList;
        longVideoInfo.typeStringList = albumInfoStruct.categoryStrType;
        longVideoInfo.topicStringList = albumInfoStruct.categoryStrTopic;
        longVideoInfo.rewardList = albumInfoStruct.rewardList;
        longVideoInfo.episodeId = episodeInfoStructNew.episodeId;
        longVideoInfo.episodeType = episodeInfoStructNew.episodeType;
        PayInfo payInfo = episodeInfoStructNew.payInfo;
        if (payInfo != null) {
            longVideoInfo.payType = payInfo.payType;
        }
        longVideoInfo.rank = episodeInfoStructNew.rank;
        longVideoInfo.score = albumInfoStruct.score;
        longVideoInfo.seqsCount = albumInfoStruct.seqsCount;
        longVideoInfo.albumId = albumInfoStruct.albumId;
        longVideoInfo.groupSource = Integer.toString(albumInfoStruct.groupSource);
        if (longVideoInfo.label == 7 && episodeInfoStructNew.cornerMarkV2 != 9) {
            longVideoInfo.label = 0;
        }
        shareAwemeContent.setLongVideoInfo(longVideoInfo);
    }

    public static void getCommerceInfo(ShareAwemeContent shareAwemeContent, SharePackage sharePackage) {
        int i = sharePackage.getExtras().getInt("anchor_info_type");
        if (i == 3) {
            if (shareAwemeContent.anchorInfo == null) {
                shareAwemeContent.anchorInfo = new ContentAnchorInfo();
            }
            ContentAnchorInfo contentAnchorInfo = shareAwemeContent.anchorInfo;
            contentAnchorInfo.anchorType = i;
            contentAnchorInfo.commerceInfo = new ContentAnchorInfo.AnchorCommerceInfo();
            shareAwemeContent.anchorInfo.commerceInfo.image = sharePackage.getExtras().getString("anchor_commerce_info_image");
            shareAwemeContent.anchorInfo.commerceInfo.title = sharePackage.getExtras().getString("anchor_commerce_info_title");
            shareAwemeContent.anchorInfo.commerceInfo.price = sharePackage.getExtras().getLong("anchor_commerce_info_price", 0L);
            shareAwemeContent.anchorInfo.commerceInfo.tags = sharePackage.getExtras().getStringArrayList("anchor_commerce_info_tags");
            shareAwemeContent.anchorInfo.commerceInfo.icon = sharePackage.getExtras().getString("anchor_commerce_info_icon");
            shareAwemeContent.anchorInfo.commerceInfo.titleTag = sharePackage.getExtras().getString("anchor_commerce_info_title_tag");
            shareAwemeContent.anchorInfo.commerceInfo.elasticTitle = sharePackage.getExtras().getString("anchor_commerce_info_elastic_title");
            shareAwemeContent.anchorInfo.commerceInfo.productId = sharePackage.getExtras().getString("anchor_commerce_info_product_id");
            shareAwemeContent.anchorInfo.commerceInfo.channelId = sharePackage.getExtras().getString("anchor_commerce_info_channel_id");
            shareAwemeContent.anchorInfo.commerceInfo.channelType = sharePackage.getExtras().getInt("anchor_commerce_info_channel_type");
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int i2;
        super.writeBaseToParcel(parcel, i);
        parcel.writeString(this.user);
        parcel.writeString(this.secUid);
        parcel.writeParcelable(this.coverUrl, i);
        parcel.writeString(this.itemId);
        parcel.writeParcelable(this.contentThumb, i);
        parcel.writeString(this.contentName);
        parcel.writeString(this.title);
        parcel.writeFloat(this.width);
        parcel.writeFloat(this.height);
        parcel.writeByte(this.isHotSpotVideo ? (byte) 1 : (byte) 0);
        parcel.writeString(this.createId);
        parcel.writeLong(this.hotSpotCreateTime);
        parcel.writeInt(this.needSkipStrange);
        parcel.writeParcelable(this.anchorInfo, i);
        parcel.writeParcelable(this.poiTrackParams, i);
        parcel.writeString(this.ecomShareTrackParams);
        parcel.writeString(this.pineapple);
        parcel.writeInt(this.sceneType);
        parcel.writeString(this.pineappleRedpacketHint);
        parcel.writeString(this.profileUid);
        parcel.writeString(this.profileSecUid);
        parcel.writeParcelable(this.maskUrl, i);
        parcel.writeByte(this.isStory ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.itemMaskStatus);
        if (this.longVideoInfo == null) {
            i2 = 0;
        } else {
            i2 = 1;
        }
        parcel.writeByte((byte) i2);
        LongVideoInfo longVideoInfo = this.longVideoInfo;
        if (longVideoInfo != null) {
            parcel.writeParcelable(longVideoInfo, i);
        }
        parcel.writeString(this.shareId);
        parcel.writeByte(this.isAigcEffct ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.shareWithTime);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String wrapMsgHint(boolean z, boolean z2, String str, int i, Message message) {
        String sceneSubTitle = getSceneSubTitle(!z);
        if (!TextUtils.isEmpty(sceneSubTitle)) {
            return sceneSubTitle;
        }
        if (message != null) {
            this.validTitle = message.getLocalExtValue(AWEME_TITLE);
        }
        return super.wrapMsgHint(z, z2, str, i, message);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String wrapMsgSearchContent(Message message, boolean z, boolean z2, String str, int i) {
        String localExtValue = message.getLocalExtValue(AWEME_TITLE);
        if (localExtValue == null) {
            localExtValue = getTitle();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(localExtValue);
        sb.append(" ");
        sb.append(getContentName());
        return StringBuilderCache.release(sb);
    }
}
