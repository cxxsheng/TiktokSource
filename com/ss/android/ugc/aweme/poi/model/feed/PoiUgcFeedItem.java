package com.ss.android.ugc.aweme.poi.model.feed;

import X.C16FZ;
import android.text.Spannable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiUgcFeedItem implements Serializable {
    public static final C16FZ Companion = new Object() { // from class: X.16FZ
    };
    public static final long serialVersionUID = 1;
    public int awemeIndex;

    @SerializedName("aweme_info")
    public final Aweme awemeInfo;

    @SerializedName("can_delete")
    public final boolean canDelete;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String content;

    @SerializedName("content_extra")
    public ContentExtra contentExtra;
    public ContentParams contentParams;

    @SerializedName("content_tags_v2")
    public final List<RateTag> contentTags;

    @SerializedName("digged_count")
    public int diggedCount;
    public boolean followSameFoldedView;

    @SerializedName("has_content_buried_by_request_user")
    public boolean hasContentBuriedByRequestUser;

    @SerializedName("has_content_digged_by_request_user")
    public boolean hasContentDiggedByRequestUser;
    public boolean hasMobDeleteShow;

    @SerializedName("high_quality_tag")
    public HighQualityTag highQualityTag;

    @SerializedName("images")
    public final List<UrlModel> images;

    @SerializedName("img_show_num")
    public final int imgShowNum;

    @SerializedName("impression_phrase")
    public final List<String> impressionPhrase;

    @SerializedName("impressions")
    public final List<String> impressions;

    @SerializedName("ip_province")
    public final String ipProvince;

    @SerializedName("is_anonymous")
    public boolean isAnonymous;

    @SerializedName("item_id")
    public final Long itemId;

    @SerializedName("item_type")
    public final int itemType;
    public boolean lastUgcRate;

    @SerializedName("local_delete")
    public boolean localDelete;

    @SerializedName("mob_params")
    public final String mobParams;
    public boolean needBackground;
    public boolean needHideDivider;
    public Integer orderIndex;

    @SerializedName("published_time")
    public final String publishedTime;

    @SerializedName("recommend_dishs")
    public RecFoodsDetailGroup recommendDishs;

    @SerializedName("reply_group")
    public ReplyGroup replyGroup;

    @SerializedName("replys")
    public List<PoiUgcReplyInfo> replys;

    @SerializedName("resident_location")
    public final String residentLocation;

    @SerializedName("same_user_rate")
    public final SameUserRate sameUserRate;

    @SerializedName("score_tags")
    public final List<RateTag> scoreTags;
    public Spannable spanContent;

    @SerializedName("craftsman")
    public final List<Staffs> staffs;

    @SerializedName("thumbnails")
    public final List<UrlModel> thumbnails;

    @SerializedName("user_info")
    public final UserInfo userInfo;

    public final PoiUgcFeedItem copy(UserInfo userInfo, Long l, String publishedTime, List<RateTag> list, List<RateTag> list2, List<String> list3, String str, Aweme aweme, List<Staffs> list4, int i, List<? extends UrlModel> list5, List<? extends UrlModel> list6, int i2, boolean z, boolean z2, List<String> list7, List<PoiUgcReplyInfo> list8, ReplyGroup replyGroup, int i3, boolean z3, boolean z4, String ipProvince, String str2, RecFoodsDetailGroup recFoodsDetailGroup, HighQualityTag highQualityTag, SameUserRate sameUserRate, String str3, int i4, Spannable spannable, boolean z5, boolean z6, boolean z7, boolean z8, ContentParams contentParams, boolean z9, Integer num, boolean z10, ContentExtra contentExtra) {
        Intrinsics.checkNotNullParameter(publishedTime, "publishedTime");
        Intrinsics.checkNotNullParameter(ipProvince, "ipProvince");
        Intrinsics.checkNotNullParameter(contentParams, "contentParams");
        return new PoiUgcFeedItem(userInfo, l, publishedTime, list, list2, list3, str, aweme, list4, i, list5, list6, i2, z, z2, list7, list8, replyGroup, i3, z3, z4, ipProvince, str2, recFoodsDetailGroup, highQualityTag, sameUserRate, str3, i4, spannable, z5, z6, z7, z8, contentParams, z9, num, z10, contentExtra);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiUgcFeedItem)) {
            return false;
        }
        PoiUgcFeedItem poiUgcFeedItem = (PoiUgcFeedItem) obj;
        return Intrinsics.areEqual(this.userInfo, poiUgcFeedItem.userInfo) && Intrinsics.areEqual(this.itemId, poiUgcFeedItem.itemId) && Intrinsics.areEqual(this.publishedTime, poiUgcFeedItem.publishedTime) && Intrinsics.areEqual(this.contentTags, poiUgcFeedItem.contentTags) && Intrinsics.areEqual(this.scoreTags, poiUgcFeedItem.scoreTags) && Intrinsics.areEqual(this.impressions, poiUgcFeedItem.impressions) && Intrinsics.areEqual(this.content, poiUgcFeedItem.content) && Intrinsics.areEqual(this.awemeInfo, poiUgcFeedItem.awemeInfo) && Intrinsics.areEqual(this.staffs, poiUgcFeedItem.staffs) && this.itemType == poiUgcFeedItem.itemType && Intrinsics.areEqual(this.images, poiUgcFeedItem.images) && Intrinsics.areEqual(this.thumbnails, poiUgcFeedItem.thumbnails) && this.diggedCount == poiUgcFeedItem.diggedCount && this.hasContentDiggedByRequestUser == poiUgcFeedItem.hasContentDiggedByRequestUser && this.hasContentBuriedByRequestUser == poiUgcFeedItem.hasContentBuriedByRequestUser && Intrinsics.areEqual(this.impressionPhrase, poiUgcFeedItem.impressionPhrase) && Intrinsics.areEqual(this.replys, poiUgcFeedItem.replys) && Intrinsics.areEqual(this.replyGroup, poiUgcFeedItem.replyGroup) && this.imgShowNum == poiUgcFeedItem.imgShowNum && this.isAnonymous == poiUgcFeedItem.isAnonymous && this.canDelete == poiUgcFeedItem.canDelete && Intrinsics.areEqual(this.ipProvince, poiUgcFeedItem.ipProvince) && Intrinsics.areEqual(this.residentLocation, poiUgcFeedItem.residentLocation) && Intrinsics.areEqual(this.recommendDishs, poiUgcFeedItem.recommendDishs) && Intrinsics.areEqual(this.highQualityTag, poiUgcFeedItem.highQualityTag) && Intrinsics.areEqual(this.sameUserRate, poiUgcFeedItem.sameUserRate) && Intrinsics.areEqual(this.mobParams, poiUgcFeedItem.mobParams) && this.awemeIndex == poiUgcFeedItem.awemeIndex && Intrinsics.areEqual(this.spanContent, poiUgcFeedItem.spanContent) && this.hasMobDeleteShow == poiUgcFeedItem.hasMobDeleteShow && this.needHideDivider == poiUgcFeedItem.needHideDivider && this.lastUgcRate == poiUgcFeedItem.lastUgcRate && this.needBackground == poiUgcFeedItem.needBackground && Intrinsics.areEqual(this.contentParams, poiUgcFeedItem.contentParams) && this.followSameFoldedView == poiUgcFeedItem.followSameFoldedView && Intrinsics.areEqual(this.orderIndex, poiUgcFeedItem.orderIndex) && this.localDelete == poiUgcFeedItem.localDelete && Intrinsics.areEqual(this.contentExtra, poiUgcFeedItem.contentExtra);
    }

    public int hashCode() {
        UserInfo userInfo = this.userInfo;
        int iHashCode = (userInfo == null ? 0 : userInfo.hashCode()) * 31;
        Long l = this.itemId;
        int iHashCode2 = (((iHashCode + (l == null ? 0 : l.hashCode())) * 31) + this.publishedTime.hashCode()) * 31;
        List<RateTag> list = this.contentTags;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<RateTag> list2 = this.scoreTags;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.impressions;
        int iHashCode5 = (iHashCode4 + (list3 == null ? 0 : list3.hashCode())) * 31;
        String str = this.content;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        Aweme aweme = this.awemeInfo;
        int iHashCode7 = (iHashCode6 + (aweme == null ? 0 : aweme.hashCode())) * 31;
        List<Staffs> list4 = this.staffs;
        int iHashCode8 = (((iHashCode7 + (list4 == null ? 0 : list4.hashCode())) * 31) + this.itemType) * 31;
        List<UrlModel> list5 = this.images;
        int iHashCode9 = (iHashCode8 + (list5 == null ? 0 : list5.hashCode())) * 31;
        List<UrlModel> list6 = this.thumbnails;
        int iHashCode10 = (((((((iHashCode9 + (list6 == null ? 0 : list6.hashCode())) * 31) + this.diggedCount) * 31) + (this.hasContentDiggedByRequestUser ? 1231 : 1237)) * 31) + (this.hasContentBuriedByRequestUser ? 1231 : 1237)) * 31;
        List<String> list7 = this.impressionPhrase;
        int iHashCode11 = (iHashCode10 + (list7 == null ? 0 : list7.hashCode())) * 31;
        List<PoiUgcReplyInfo> list8 = this.replys;
        int iHashCode12 = (iHashCode11 + (list8 == null ? 0 : list8.hashCode())) * 31;
        ReplyGroup replyGroup = this.replyGroup;
        int iHashCode13 = (((((((((iHashCode12 + (replyGroup == null ? 0 : replyGroup.hashCode())) * 31) + this.imgShowNum) * 31) + (this.isAnonymous ? 1231 : 1237)) * 31) + (this.canDelete ? 1231 : 1237)) * 31) + this.ipProvince.hashCode()) * 31;
        String str2 = this.residentLocation;
        int iHashCode14 = (iHashCode13 + (str2 == null ? 0 : str2.hashCode())) * 31;
        RecFoodsDetailGroup recFoodsDetailGroup = this.recommendDishs;
        int iHashCode15 = (iHashCode14 + (recFoodsDetailGroup == null ? 0 : recFoodsDetailGroup.hashCode())) * 31;
        HighQualityTag highQualityTag = this.highQualityTag;
        int iHashCode16 = (iHashCode15 + (highQualityTag == null ? 0 : highQualityTag.hashCode())) * 31;
        SameUserRate sameUserRate = this.sameUserRate;
        int iHashCode17 = (iHashCode16 + (sameUserRate == null ? 0 : sameUserRate.hashCode())) * 31;
        String str3 = this.mobParams;
        int iHashCode18 = (((iHashCode17 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.awemeIndex) * 31;
        Spannable spannable = this.spanContent;
        int iHashCode19 = (((((((((((((iHashCode18 + (spannable == null ? 0 : spannable.hashCode())) * 31) + (this.hasMobDeleteShow ? 1231 : 1237)) * 31) + (this.needHideDivider ? 1231 : 1237)) * 31) + (this.lastUgcRate ? 1231 : 1237)) * 31) + (this.needBackground ? 1231 : 1237)) * 31) + this.contentParams.hashCode()) * 31) + (this.followSameFoldedView ? 1231 : 1237)) * 31;
        Integer num = this.orderIndex;
        int iHashCode20 = (((iHashCode19 + (num == null ? 0 : num.hashCode())) * 31) + (this.localDelete ? 1231 : 1237)) * 31;
        ContentExtra contentExtra = this.contentExtra;
        return iHashCode20 + (contentExtra != null ? contentExtra.hashCode() : 0);
    }

    public String toString() {
        return "PoiUgcFeedItem(userInfo=" + this.userInfo + ", itemId=" + this.itemId + ", publishedTime=" + this.publishedTime + ", contentTags=" + this.contentTags + ", scoreTags=" + this.scoreTags + ", impressions=" + this.impressions + ", content=" + this.content + ", awemeInfo=" + this.awemeInfo + ", staffs=" + this.staffs + ", itemType=" + this.itemType + ", images=" + this.images + ", thumbnails=" + this.thumbnails + ", diggedCount=" + this.diggedCount + ", hasContentDiggedByRequestUser=" + this.hasContentDiggedByRequestUser + ", hasContentBuriedByRequestUser=" + this.hasContentBuriedByRequestUser + ", impressionPhrase=" + this.impressionPhrase + ", replys=" + this.replys + ", replyGroup=" + this.replyGroup + ", imgShowNum=" + this.imgShowNum + ", isAnonymous=" + this.isAnonymous + ", canDelete=" + this.canDelete + ", ipProvince=" + this.ipProvince + ", residentLocation=" + this.residentLocation + ", recommendDishs=" + this.recommendDishs + ", highQualityTag=" + this.highQualityTag + ", sameUserRate=" + this.sameUserRate + ", mobParams=" + this.mobParams + ", awemeIndex=" + this.awemeIndex + ", spanContent=" + ((Object) this.spanContent) + ", hasMobDeleteShow=" + this.hasMobDeleteShow + ", needHideDivider=" + this.needHideDivider + ", lastUgcRate=" + this.lastUgcRate + ", needBackground=" + this.needBackground + ", contentParams=" + this.contentParams + ", followSameFoldedView=" + this.followSameFoldedView + ", orderIndex=" + this.orderIndex + ", localDelete=" + this.localDelete + ", contentExtra=" + this.contentExtra + ')';
    }

    public final int getAwemeIndex() {
        return this.awemeIndex;
    }

    public final Aweme getAwemeInfo() {
        return this.awemeInfo;
    }

    public final boolean getCanDelete() {
        return this.canDelete;
    }

    public final String getContent() {
        return this.content;
    }

    public final ContentExtra getContentExtra() {
        return this.contentExtra;
    }

    public final ContentParams getContentParams() {
        return this.contentParams;
    }

    public final List<RateTag> getContentTags() {
        return this.contentTags;
    }

    public final int getDiggedCount() {
        return this.diggedCount;
    }

    public final boolean getFollowSameFoldedView() {
        return this.followSameFoldedView;
    }

    public final boolean getHasContentBuriedByRequestUser() {
        return this.hasContentBuriedByRequestUser;
    }

    public final boolean getHasContentDiggedByRequestUser() {
        return this.hasContentDiggedByRequestUser;
    }

    public final boolean getHasMobDeleteShow() {
        return this.hasMobDeleteShow;
    }

    public final HighQualityTag getHighQualityTag() {
        return this.highQualityTag;
    }

    public final List<UrlModel> getImages() {
        return this.images;
    }

    public final int getImgShowNum() {
        return this.imgShowNum;
    }

    public final List<String> getImpressionPhrase() {
        return this.impressionPhrase;
    }

    public final List<String> getImpressions() {
        return this.impressions;
    }

    public final String getIpProvince() {
        return this.ipProvince;
    }

    public final Long getItemId() {
        return this.itemId;
    }

    public final int getItemType() {
        return this.itemType;
    }

    public final boolean getLastUgcRate() {
        return this.lastUgcRate;
    }

    public final boolean getLocalDelete() {
        return this.localDelete;
    }

    public final String getMobParams() {
        return this.mobParams;
    }

    public final boolean getNeedBackground() {
        return this.needBackground;
    }

    public final boolean getNeedHideDivider() {
        return this.needHideDivider;
    }

    public final Integer getOrderIndex() {
        return this.orderIndex;
    }

    public final String getPublishedTime() {
        return this.publishedTime;
    }

    public final RecFoodsDetailGroup getRecommendDishs() {
        return this.recommendDishs;
    }

    public final ReplyGroup getReplyGroup() {
        return this.replyGroup;
    }

    public final List<PoiUgcReplyInfo> getReplys() {
        return this.replys;
    }

    public final String getResidentLocation() {
        return this.residentLocation;
    }

    public final SameUserRate getSameUserRate() {
        return this.sameUserRate;
    }

    public final List<RateTag> getScoreTags() {
        return this.scoreTags;
    }

    public final Spannable getSpanContent() {
        return this.spanContent;
    }

    public final List<Staffs> getStaffs() {
        return this.staffs;
    }

    public final List<UrlModel> getThumbnails() {
        return this.thumbnails;
    }

    public final UserInfo getUserInfo() {
        return this.userInfo;
    }

    public final boolean isAnonymous() {
        return this.isAnonymous;
    }

    public PoiUgcFeedItem() {
        this(null, null, "", null, null, null, null, null, null, 0, null, null, 0, false, false, null, null, null, 3, false, false, "", null, null, null, null, "", 0, null, false, false, false, false, new ContentParams(null, null, null, null, null, null, null, null), false, null, false, null);
    }

    public final void setAnonymous(boolean z) {
        this.isAnonymous = z;
    }

    public final void setAwemeIndex(int i) {
        this.awemeIndex = i;
    }

    public final void setContentExtra(ContentExtra contentExtra) {
        this.contentExtra = contentExtra;
    }

    public final void setDiggedCount(int i) {
        this.diggedCount = i;
    }

    public final void setFollowSameFoldedView(boolean z) {
        this.followSameFoldedView = z;
    }

    public final void setHasContentBuriedByRequestUser(boolean z) {
        this.hasContentBuriedByRequestUser = z;
    }

    public final void setHasContentDiggedByRequestUser(boolean z) {
        this.hasContentDiggedByRequestUser = z;
    }

    public final void setHasMobDeleteShow(boolean z) {
        this.hasMobDeleteShow = z;
    }

    public final void setHighQualityTag(HighQualityTag highQualityTag) {
        this.highQualityTag = highQualityTag;
    }

    public final void setLastUgcRate(boolean z) {
        this.lastUgcRate = z;
    }

    public final void setLocalDelete(boolean z) {
        this.localDelete = z;
    }

    public final void setNeedBackground(boolean z) {
        this.needBackground = z;
    }

    public final void setNeedHideDivider(boolean z) {
        this.needHideDivider = z;
    }

    public final void setOrderIndex(Integer num) {
        this.orderIndex = num;
    }

    public final void setRecommendDishs(RecFoodsDetailGroup recFoodsDetailGroup) {
        this.recommendDishs = recFoodsDetailGroup;
    }

    public final void setReplyGroup(ReplyGroup replyGroup) {
        this.replyGroup = replyGroup;
    }

    public final void setReplys(List<PoiUgcReplyInfo> list) {
        this.replys = list;
    }

    public final void setSpanContent(Spannable spannable) {
        this.spanContent = spannable;
    }

    public final void setContentParams(ContentParams contentParams) {
        Intrinsics.checkNotNullParameter(contentParams, "<set-?>");
        this.contentParams = contentParams;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PoiUgcFeedItem(UserInfo userInfo, Long l, String publishedTime, List<RateTag> list, List<RateTag> list2, List<String> list3, String str, Aweme aweme, List<Staffs> list4, int i, List<? extends UrlModel> list5, List<? extends UrlModel> list6, int i2, boolean z, boolean z2, List<String> list7, List<PoiUgcReplyInfo> list8, ReplyGroup replyGroup, int i3, boolean z3, boolean z4, String ipProvince, String str2, RecFoodsDetailGroup recFoodsDetailGroup, HighQualityTag highQualityTag, SameUserRate sameUserRate, String str3, int i4, Spannable spannable, boolean z5, boolean z6, boolean z7, boolean z8, ContentParams contentParams, boolean z9, Integer num, boolean z10, ContentExtra contentExtra) {
        Intrinsics.checkNotNullParameter(publishedTime, "publishedTime");
        Intrinsics.checkNotNullParameter(ipProvince, "ipProvince");
        Intrinsics.checkNotNullParameter(contentParams, "contentParams");
        this.userInfo = userInfo;
        this.itemId = l;
        this.publishedTime = publishedTime;
        this.contentTags = list;
        this.scoreTags = list2;
        this.impressions = list3;
        this.content = str;
        this.awemeInfo = aweme;
        this.staffs = list4;
        this.itemType = i;
        this.images = list5;
        this.thumbnails = list6;
        this.diggedCount = i2;
        this.hasContentDiggedByRequestUser = z;
        this.hasContentBuriedByRequestUser = z2;
        this.impressionPhrase = list7;
        this.replys = list8;
        this.replyGroup = replyGroup;
        this.imgShowNum = i3;
        this.isAnonymous = z3;
        this.canDelete = z4;
        this.ipProvince = ipProvince;
        this.residentLocation = str2;
        this.recommendDishs = recFoodsDetailGroup;
        this.highQualityTag = highQualityTag;
        this.sameUserRate = sameUserRate;
        this.mobParams = str3;
        this.awemeIndex = i4;
        this.spanContent = spannable;
        this.hasMobDeleteShow = z5;
        this.needHideDivider = z6;
        this.lastUgcRate = z7;
        this.needBackground = z8;
        this.contentParams = contentParams;
        this.followSameFoldedView = z9;
        this.orderIndex = num;
        this.localDelete = z10;
        this.contentExtra = contentExtra;
    }
}
