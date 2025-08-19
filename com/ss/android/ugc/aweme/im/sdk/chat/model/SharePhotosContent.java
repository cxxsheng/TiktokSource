package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C0MPM;
import X.C1732620v4z;
import X.C1740710vI2;
import X.C1748690vUu;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.model.IMUrlModel;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMShareMsgHintV2OptExp;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import com.ss.android.ugc.aweme.im.sdk.setting.ContentParseSetting;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.io.Serializable;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class SharePhotosContent extends ShareAwemeContent {
    public static final CREATOR CREATOR = new CREATOR();

    @SerializedName("cover_url_v2")
    public IMUrlModel coverUrlV2;

    @SerializedName("image_count")
    public int imageCount;

    @SerializedName("image_index")
    public int imageIndex;
    public String photosMsgHint;

    @SerializedName("publish_way")
    public int publishWay;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent
    public int getAwemeType() {
        return 68;
    }

    public final UrlModel getCoverUrlV2() {
        return this.coverUrl;
    }

    public final int getImageCount() {
        return this.imageCount;
    }

    public final int getImageIndex() {
        return this.imageIndex;
    }

    public final int getPublishWay() {
        return this.publishWay;
    }

    public SharePhotosContent() {
        this.photosMsgHint = "";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public boolean isAutoMessageAweType() {
        if (this.type == 7701) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public byte getParcelVersion() {
        return (byte) (ContentParseSetting.LIZJ().LJIIJJI() + ContentParseSetting.LIZIZ() + ContentParseSetting.LIZ());
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getSearchContent() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getTitle());
        sb.append(' ');
        sb.append(getContentName());
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public SharePackage generateSharePackage() {
        SharePackage sharePackageLIZ = C0MPM.LIZ("aweme");
        Bundle extras = sharePackageLIZ.getExtras();
        extras.putInt("aweme_type", getAwemeType());
        extras.putString("item_id_string", this.itemId);
        extras.putString("author_id", this.user);
        extras.putSerializable("video_cover", getCoverUrl());
        extras.putSerializable("video_cover_v2", this.coverUrlV2);
        extras.putBoolean("is_hot_spot_video", isHotSpotVideo());
        extras.putInt("image_count", this.imageCount);
        extras.putInt("image_index", this.imageIndex);
        extras.putInt("publish_way", this.publishWay);
        addCommerceInfo(extras);
        return sharePackageLIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() {
        super.getMsgHint();
        if (!TextUtils.isEmpty(this.pineappleRedpacketHint)) {
            return this.pineappleRedpacketHint;
        }
        if (isAutoMessage()) {
            return C1740710vI2.LIZJ().getString(R.string.__res_0x7f113b78);
        }
        if (IMShareMsgHintV2OptExp.LIZIZ()) {
            if (C1748690vUu.LIZ(this.title)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.photosMsgHint);
                sb.append(' ');
                sb.append(this.title);
                return StringBuilderCache.release(sb);
            }
            return this.photosMsgHint;
        }
        if (IMShareMsgHintV2OptExp.LIZJ()) {
            return this.photosMsgHint;
        }
        return this.photosMsgHint;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public void tryInit() {
        String string;
        boolean zLIZIZ = C1732620v4z.LIZIZ(this);
        int i = R.string.__res_0x7f11497d;
        if (zLIZIZ) {
            Context contextLIZJ = C1740710vI2.LIZJ();
            if (IMShareMsgHintV2OptExp.LIZ()) {
                string = contextLIZJ.getString(R.string.__res_0x7f11497d);
            } else {
                string = contextLIZJ.getString(R.string.__res_0x7f11496d);
            }
            this.pineappleRedpacketHint = string;
            return;
        }
        if (TextUtils.isEmpty(this.photosMsgHint)) {
            Context contextLIZJ2 = C1740710vI2.LIZJ();
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            if (platformAbility.getAvTools().LJJIJIIJI() && this.publishWay == 1 && !platformAbility.getPhotos().isNoteRemoveExperimentEnable()) {
                i = R.string.__res_0x7f114974;
            } else if (!platformAbility.getPhotos().LIZ() && !IMShareMsgHintV2OptExp.LIZ()) {
                i = R.string.__res_0x7f114977;
            }
            String string2 = contextLIZJ2.getString(i);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            this.photosMsgHint = string2;
        }
    }

    /* loaded from: classes6.dex */
    public static final class CREATOR implements Parcelable.Creator<SharePhotosContent> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SharePhotosContent[] newArray(int i) {
            return new SharePhotosContent[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SharePhotosContent createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new SharePhotosContent(parcel);
        }
    }

    public final void setImageCount(int i) {
        this.imageCount = i;
    }

    public final void setImageIndex(int i) {
        this.imageIndex = i;
    }

    public final void setPublishWay(int i) {
        this.publishWay = i;
    }

    public final void setCoverUrlV2(UrlModel urlModel) {
        this.coverUrlV2 = new IMUrlModel(urlModel);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent
    public void copy(ShareAwemeContent shareAwemeContent) {
        SharePhotosContent sharePhotosContent;
        super.copy(shareAwemeContent);
        if ((shareAwemeContent instanceof SharePhotosContent) && (sharePhotosContent = (SharePhotosContent) shareAwemeContent) != null) {
            this.imageCount = sharePhotosContent.imageCount;
            this.imageIndex = sharePhotosContent.imageIndex;
            this.coverUrlV2 = sharePhotosContent.coverUrlV2;
            this.publishWay = sharePhotosContent.publishWay;
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public BaseContent getForwardContent(int i) {
        if (isAwemeMention()) {
            SharePhotosContent sharePhotosContent = new SharePhotosContent();
            sharePhotosContent.copy(this);
            sharePhotosContent.setSceneType(0);
            return sharePhotosContent;
        }
        return super.getForwardContent(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharePhotosContent(Parcel parcel) {
        super(parcel);
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.photosMsgHint = "";
        this.imageCount = parcel.readInt();
        this.imageIndex = parcel.readInt();
        String string = parcel.readString();
        this.photosMsgHint = string != null ? string : "";
        this.coverUrlV2 = (IMUrlModel) parcel.readParcelable(IMUrlModel.class.getClassLoader());
        this.publishWay = parcel.readInt();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint4RefMode(int i) {
        tryInit();
        if (!TextUtils.isEmpty(this.pineappleRedpacketHint)) {
            String str = this.pineappleRedpacketHint;
            Intrinsics.checkNotNull(str);
            return str;
        }
        if (isAutoMessage()) {
            String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f113b78);
            Intrinsics.checkNotNull(string);
            return string;
        }
        if (i != 1) {
            if (i != 2) {
                return this.photosMsgHint;
            }
            return this.photosMsgHint;
        }
        if (C1748690vUu.LIZ(this.title)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.photosMsgHint);
            sb.append(' ');
            sb.append(this.title);
            return StringBuilderCache.release(sb);
        }
        return this.photosMsgHint;
    }

    public static final class Companion {
        public static final Companion INSTANCE = new Companion();

        @JvmStatic
        public static final SharePhotosContent fromSharePackage(SharePackage sharePackage) {
            UrlModel urlModel;
            UrlModel urlModel2;
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            SharePhotosContent sharePhotosContent = new SharePhotosContent();
            sharePhotosContent.setUser(sharePackage.getExtras().getString("uid_for_share"));
            sharePhotosContent.setSecUid(sharePackage.getExtras().getString("sec_user_id"));
            sharePhotosContent.setItemId(sharePackage.getExtras().getString("item_id_string"));
            Serializable serializable = sharePackage.getExtras().getSerializable("video_cover");
            UrlModel urlModel3 = null;
            if (serializable instanceof UrlModel) {
                urlModel = (UrlModel) serializable;
            } else {
                urlModel = null;
            }
            sharePhotosContent.setCoverUrl(urlModel);
            Serializable serializable2 = sharePackage.getExtras().getSerializable("video_cover_v2");
            if (serializable2 instanceof UrlModel) {
                urlModel2 = (UrlModel) serializable2;
            } else {
                urlModel2 = null;
            }
            sharePhotosContent.setCoverUrlV2(urlModel2);
            Serializable serializable3 = sharePackage.getExtras().getSerializable("thumb_for_share");
            if (serializable3 instanceof UrlModel) {
                urlModel3 = (UrlModel) serializable3;
            }
            sharePhotosContent.setContentThumb(urlModel3);
            sharePhotosContent.setContentName(sharePackage.getExtras().getString("author_name"));
            sharePhotosContent.setWidth(sharePackage.getExtras().getInt("aweme_width"));
            sharePhotosContent.setHeight(sharePackage.getExtras().getInt("aweme_height"));
            sharePhotosContent.setHotSpotVideo(sharePackage.getExtras().getBoolean("is_hot_spot_video"));
            sharePhotosContent.setHotSpotCreateTime(System.currentTimeMillis() / 1000);
            sharePhotosContent.setNeedSkipStrange(sharePackage.getExtras().getInt("key_message_source", 0));
            sharePhotosContent.setImageCount(sharePackage.getExtras().getInt("image_count", 0));
            sharePhotosContent.setImageIndex(sharePackage.getExtras().getInt("image_index", 0));
            sharePhotosContent.setAwemeType(68);
            sharePhotosContent.setType(0);
            sharePhotosContent.setTitle(sharePackage.getTitle());
            if (sharePackage.getExtras().getStringArray("anchor_info_ids") != null) {
                ShareAwemeContent.ContentAnchorInfo contentAnchorInfo = new ShareAwemeContent.ContentAnchorInfo();
                contentAnchorInfo.setAnchorIconUrl(sharePackage.getExtras().getStringArray("anchor_info_icons"));
                contentAnchorInfo.setAnchorId(sharePackage.getExtras().getStringArray("anchor_info_ids"));
                contentAnchorInfo.setAnchorTitleTag(sharePackage.getExtras().getString("anchor_info_title_tag"));
                contentAnchorInfo.setAnchorTitle(sharePackage.getExtras().getString("anchor_info_title"));
                contentAnchorInfo.setIsImageTemplateSticker(sharePackage.getExtras().getBoolean("is_image_template_sticker"));
                contentAnchorInfo.setAnchorType(sharePackage.getExtras().getInt("anchor_info_type"));
                contentAnchorInfo.setMusicId(sharePackage.getExtras().getString("anchor_info_music_id"));
                sharePhotosContent.setAnchorInfo(contentAnchorInfo);
            }
            sharePhotosContent.setProfileUid(sharePackage.getExtras().getString("profile_uid"));
            sharePhotosContent.setProfileSecUid(sharePackage.getExtras().getString("profile_sec_uid"));
            sharePhotosContent.setShareId(sharePackage.getExtras().getString("share_id"));
            sharePhotosContent.setPublishWay(sharePackage.getExtras().getInt("publish_way"));
            ShareAwemeContent.getCommerceInfo(sharePhotosContent, sharePackage);
            return sharePhotosContent;
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        super.writeToParcel(dest, i);
        dest.writeInt(this.imageCount);
        dest.writeInt(this.imageIndex);
        dest.writeString(this.photosMsgHint);
        dest.writeParcelable(this.coverUrlV2, i);
        dest.writeInt(this.publishWay);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String wrapMsgSearchContent(Message message, boolean z, boolean z2, String str, int i) {
        String title;
        if (message == null || (title = message.getLocalExtValue(ShareAwemeContent.AWEME_TITLE)) == null || title.length() == 0) {
            title = getTitle();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(title);
        sb.append(' ');
        sb.append(getContentName());
        return StringBuilderCache.release(sb);
    }
}
