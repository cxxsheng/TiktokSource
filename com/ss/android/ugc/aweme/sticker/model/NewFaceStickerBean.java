package com.ss.android.ugc.aweme.sticker.model;

import X.C445510HSg;
import X.C709902j8;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.share.ShareInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.StickerRanking;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes22.dex */
public class NewFaceStickerBean implements Serializable, Parcelable {
    public static final Parcelable.Creator<NewFaceStickerBean> CREATOR = new C445510HSg(NewFaceStickerBean.class);

    @SerializedName("account_cert_info")
    public String accountUserInfo;

    @SerializedName("activity_entrance_icon")
    public UrlModel activityEntranceIcon;

    @SerializedName("activity_entrance_text")
    public String activityEntranceText;

    @SerializedName("activity_icon_url")
    public UrlModel activityIcon;

    @SerializedName("activity_webview_title")
    public String activityTitle;

    @SerializedName("activity_open_url")
    public String activityUrl;

    @SerializedName("avatar_thumb")
    public UrlModel avatarThumb;

    @SerializedName("biz_extra")
    public String bizExtra;

    @SerializedName("challenge_guide")
    public ChallengeGuide challengeGuide;

    @SerializedName("children")
    public List<String> children;

    @SerializedName("commerce_sticker")
    public CommerceSticker commerceSticker;

    @SerializedName("common_business_mob")
    public String commonBusinessMob;

    @SerializedName("left_custom_btn_config")
    public CustomBtnConfig customBtnConfig;

    @SerializedName("desc")
    public String desc;

    @SerializedName("effect_cover")
    public UrlModel effectCover;

    @SerializedName("effect_id")
    public String effectId;

    @SerializedName("effect_panel")
    public String effectPanel;

    @SerializedName("effect_resource_id")
    public String effectResourceId;

    @SerializedName("effect_source")
    public int effectSource;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;

    @SerializedName("icon_url")
    public UrlModel iconUrl;

    @SerializedName("id")
    public String id;

    @SerializedName("is_favorite")
    public boolean isFavorite;
    public boolean mIsSelect;

    @SerializedName("sec_uid")
    public String mSecUid;

    @SerializedName("tags")
    public List<String> mTags;

    @SerializedName("name")
    public String name;

    @SerializedName("owner_follow_status")
    public int ownerFollowStatus;

    @SerializedName("owner_id")
    public String ownerId;

    @SerializedName("owner_nickname")
    public String ownerName;

    @SerializedName("ranking")
    public StickerRanking rankingStruct;

    @SerializedName("related_aweme")
    public Aweme relatedAweme;

    @SerializedName("sdk_extra")
    public String sdkExtra;

    @SerializedName("share_info")
    public ShareInfo shareInfo;

    @SerializedName("show_red_packet_guide")
    public boolean showRedPacketGuide;

    @SerializedName("similar_sticker")
    public List<SimilarSticker> similarStickers;

    @SerializedName("sticker_as_template")
    public boolean stickerAsTemplate;

    @SerializedName("user_count")
    public int userCount;

    @SerializedName("vv_count")
    public long viewCount;

    @SerializedName("activity_info")
    public WelfareActivity welfareActivity;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.id);
        parcel.writeStringList(this.children);
        parcel.writeString(this.name);
        parcel.writeParcelable(this.iconUrl, i);
        parcel.writeString(this.ownerId);
        parcel.writeString(this.mSecUid);
        parcel.writeString(this.ownerName);
        parcel.writeInt(this.ownerFollowStatus);
        parcel.writeInt(this.userCount);
        parcel.writeString(this.desc);
        parcel.writeLong(this.viewCount);
        parcel.writeStringList(this.mTags);
        parcel.writeParcelable(this.commerceSticker, i);
        parcel.writeByte(this.isFavorite ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.avatarThumb, i);
        parcel.writeByte(this.mIsSelect ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.shareInfo, i);
        parcel.writeString(this.extra);
        parcel.writeParcelable(this.challengeGuide, i);
        parcel.writeInt(this.effectSource);
        parcel.writeString(this.effectId);
        parcel.writeParcelable(this.relatedAweme, i);
        parcel.writeParcelable(this.activityIcon, i);
        parcel.writeParcelable(this.activityEntranceIcon, i);
        parcel.writeString(this.activityTitle);
        parcel.writeString(this.activityEntranceText);
        parcel.writeString(this.activityUrl);
        parcel.writeParcelable(this.welfareActivity, i);
        parcel.writeTypedList(this.similarStickers);
        parcel.writeString(this.effectResourceId);
        parcel.writeString(this.effectPanel);
        parcel.writeParcelable(this.rankingStruct, i);
        parcel.writeByte(this.stickerAsTemplate ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.showRedPacketGuide ? (byte) 1 : (byte) 0);
        parcel.writeString(this.commonBusinessMob);
        parcel.writeString(this.accountUserInfo);
        parcel.writeParcelable(this.effectCover, i);
        parcel.writeString(this.sdkExtra);
        parcel.writeParcelable(this.customBtnConfig, i);
        parcel.writeString(this.bizExtra);
    }

    public NewFaceStickerBean() {
        this.shareInfo = new ShareInfo();
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.id});
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return C709902j8.LIZ(this.id, ((NewFaceStickerBean) obj).id);
        }
        return false;
    }

    public NewFaceStickerBean(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        this.shareInfo = new ShareInfo();
        this.id = parcel.readString();
        this.children = parcel.createStringArrayList();
        this.name = parcel.readString();
        this.iconUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.ownerId = parcel.readString();
        this.mSecUid = parcel.readString();
        this.ownerName = parcel.readString();
        this.ownerFollowStatus = parcel.readInt();
        this.userCount = parcel.readInt();
        this.desc = parcel.readString();
        this.viewCount = parcel.readLong();
        this.mTags = parcel.createStringArrayList();
        this.commerceSticker = (CommerceSticker) parcel.readParcelable(CommerceSticker.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isFavorite = z;
        this.avatarThumb = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.mIsSelect = z2;
        this.shareInfo = (ShareInfo) parcel.readParcelable(ShareInfo.class.getClassLoader());
        this.extra = parcel.readString();
        this.challengeGuide = (ChallengeGuide) parcel.readParcelable(ChallengeGuide.class.getClassLoader());
        this.effectSource = parcel.readInt();
        this.effectId = parcel.readString();
        this.relatedAweme = (Aweme) parcel.readParcelable(Aweme.class.getClassLoader());
        this.activityIcon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.activityEntranceIcon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.activityTitle = parcel.readString();
        this.activityEntranceText = parcel.readString();
        this.activityUrl = parcel.readString();
        this.welfareActivity = (WelfareActivity) parcel.readParcelable(WelfareActivity.class.getClassLoader());
        this.similarStickers = parcel.createTypedArrayList(SimilarSticker.CREATOR);
        this.effectResourceId = parcel.readString();
        this.effectPanel = parcel.readString();
        this.rankingStruct = (StickerRanking) parcel.readParcelable(StickerRanking.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.stickerAsTemplate = z3;
        this.showRedPacketGuide = parcel.readByte() != 0;
        this.commonBusinessMob = parcel.readString();
        this.accountUserInfo = parcel.readString();
        this.effectCover = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.sdkExtra = parcel.readString();
        this.customBtnConfig = (CustomBtnConfig) parcel.readParcelable(CustomBtnConfig.class.getClassLoader());
        this.bizExtra = parcel.readString();
    }
}
