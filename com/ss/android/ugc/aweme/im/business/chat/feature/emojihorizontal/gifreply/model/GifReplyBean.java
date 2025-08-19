package com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.gifreply.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.shop.Author;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.io.Serializable;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class GifReplyBean implements Serializable {
    public transient Emoji a;

    @SerializedName("animate_type")
    public String animateType;

    @SerializedName("animate_url")
    public UrlModel animateUrl;

    @SerializedName("author")
    public Author author;
    public transient boolean b;
    public transient int c = -1;
    public transient String d;

    @SerializedName("display_name")
    public String displayName;
    public transient String e;

    @SerializedName("hash")
    public String hash;

    @SerializedName("height")
    public int height;

    @SerializedName("id")
    public Long id;

    @SerializedName("id_str")
    public String idStr;

    @SerializedName("origin_package_id")
    public Long originackageId;

    @SerializedName("resource_package_id")
    public String resourcePackageId;

    @SerializedName("single_hey_can_id")
    public String singleHeyCanId;

    @SerializedName("source_desc")
    public String sourceDesc;

    @SerializedName("source_schema")
    public String sourceSchema;

    @SerializedName("static_type")
    public String staticType;

    @SerializedName("static_url")
    public UrlModel staticUrl;

    @SerializedName("sticker_info_source")
    public String stickerInfoSource;

    @SerializedName("sticker_type")
    public Integer stickerType;

    @SerializedName("thumbnail")
    public UrlModel thumbnail;

    @SerializedName("video_id")
    public String videoId;

    @SerializedName("width")
    public int width;

    public final String getAnimateType() {
        return this.animateType;
    }

    public final UrlModel getAnimateUrl() {
        return this.animateUrl;
    }

    public final Author getAuthor() {
        return this.author;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getHash() {
        return this.hash;
    }

    public final int getHeight() {
        return this.height;
    }

    public final Long getId() {
        return this.id;
    }

    public final String getIdStr() {
        return this.idStr;
    }

    public final String getLogPb() {
        return this.e;
    }

    public final Long getOriginackageId() {
        return this.originackageId;
    }

    public final int getRankIndex() {
        return this.c;
    }

    public final Emoji getRealEmoji() {
        return this.a;
    }

    public final String getReplyEmojiId() {
        return this.d;
    }

    public final String getResourcePackageId() {
        return this.resourcePackageId;
    }

    public final String getSingleHeyCanId() {
        return this.singleHeyCanId;
    }

    public final String getSourceDesc() {
        return this.sourceDesc;
    }

    public final String getSourceSchema() {
        return this.sourceSchema;
    }

    public final String getStaticType() {
        return this.staticType;
    }

    public final UrlModel getStaticUrl() {
        return this.staticUrl;
    }

    public final String getStickerInfoSource() {
        return this.stickerInfoSource;
    }

    public final Integer getStickerType() {
        return this.stickerType;
    }

    public final UrlModel getThumbnail() {
        return this.thumbnail;
    }

    public final String getVideoId() {
        return this.videoId;
    }

    public final int getWidth() {
        return this.width;
    }

    public final boolean isLoadingData() {
        return this.b;
    }

    public final boolean isAnimate() {
        String str = this.animateType;
        if (str != null) {
            Locale US = Locale.US;
            Intrinsics.checkNotNullExpressionValue(US, "US");
            String lowerCase = str.toLowerCase(US);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (Intrinsics.areEqual(lowerCase, "gif") || Intrinsics.areEqual(lowerCase, LiveAudienceAvatarConfig.V2)) {
                return true;
            }
        }
        String str2 = this.staticType;
        if (str2 != null) {
            Locale US2 = Locale.US;
            Intrinsics.checkNotNullExpressionValue(US2, "US");
            String lowerCase2 = str2.toLowerCase(US2);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            if (Intrinsics.areEqual(lowerCase2, "gif") || Intrinsics.areEqual(lowerCase2, LiveAudienceAvatarConfig.V2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void setAnimateType(String str) {
        this.animateType = str;
    }

    public final void setAnimateUrl(UrlModel urlModel) {
        this.animateUrl = urlModel;
    }

    public final void setAuthor(Author author) {
        this.author = author;
    }

    public final void setDisplayName(String str) {
        this.displayName = str;
    }

    public final void setHash(String str) {
        this.hash = str;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setId(Long l) {
        this.id = l;
    }

    public final void setIdStr(String str) {
        this.idStr = str;
    }

    public final void setLoadingData(boolean z) {
        this.b = z;
    }

    public final void setLogPb(String str) {
        this.e = str;
    }

    public final void setOriginackageId(Long l) {
        this.originackageId = l;
    }

    public final void setRankIndex(int i) {
        this.c = i;
    }

    public final void setRealEmoji(Emoji emoji) {
        this.a = emoji;
    }

    public final void setReplyEmojiId(String str) {
        this.d = str;
    }

    public final void setResourcePackageId(String str) {
        this.resourcePackageId = str;
    }

    public final void setSingleHeyCanId(String str) {
        this.singleHeyCanId = str;
    }

    public final void setSourceDesc(String str) {
        this.sourceDesc = str;
    }

    public final void setSourceSchema(String str) {
        this.sourceSchema = str;
    }

    public final void setStaticType(String str) {
        this.staticType = str;
    }

    public final void setStaticUrl(UrlModel urlModel) {
        this.staticUrl = urlModel;
    }

    public final void setStickerInfoSource(String str) {
        this.stickerInfoSource = str;
    }

    public final void setStickerType(Integer num) {
        this.stickerType = num;
    }

    public final void setThumbnail(UrlModel urlModel) {
        this.thumbnail = urlModel;
    }

    public final void setVideoId(String str) {
        this.videoId = str;
    }

    public final void setWidth(int i) {
        this.width = i;
    }

    public final Emoji transformToEmoji(boolean z) {
        long jLongValue;
        int iIntValue;
        String secUid;
        Emoji emoji;
        if (z && (emoji = this.a) != null) {
            return emoji;
        }
        Emoji emoji2 = new Emoji();
        Long l = this.id;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        emoji2.setId(jLongValue);
        emoji2.setDisplayName(this.displayName);
        emoji2.setWidth(this.width);
        emoji2.setHeight(this.height);
        emoji2.setAnimateType(this.animateType);
        emoji2.setAnimateUrl(this.animateUrl);
        emoji2.setStaticType(this.staticType);
        emoji2.setStaticUrl(this.staticUrl);
        Integer num = this.stickerType;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        emoji2.setStickerType(iIntValue);
        Author author = this.author;
        if (author != null) {
            secUid = author.getSecUid();
        } else {
            secUid = null;
        }
        emoji2.setAuthorId(secUid);
        emoji2.setStickerInfoSource(this.stickerInfoSource);
        emoji2.setSourceDesc(this.sourceDesc);
        emoji2.setSourceSchema(this.sourceSchema);
        return emoji2;
    }
}
