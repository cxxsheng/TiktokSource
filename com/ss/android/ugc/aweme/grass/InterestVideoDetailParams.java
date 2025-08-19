package com.ss.android.ugc.aweme.grass;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class InterestVideoDetailParams implements Serializable {
    public final transient Aweme a;

    @SerializedName("aweme_id")
    public String aid;

    @SerializedName("autoShowCollectionPanel")
    public final boolean autoShowCollectionPanel;
    public transient View b;

    @SerializedName("clearCacheOnDestroy")
    public final boolean clearCacheOnDestroy;

    @SerializedName("collectionInfoStr")
    public String collectionInfoStr;

    @SerializedName("enterFrom")
    public final String enterFrom;

    @SerializedName("forceIds")
    public String forceIds;

    @SerializedName("collectionId")
    public final String initCollectionId;

    @SerializedName("init_video_pos")
    public Long initPlayPosition;

    @SerializedName("skip_sort")
    public boolean skipSort;

    @SerializedName("sourceBtmToken")
    public String sourceBtmToken;

    @SerializedName("sourcePage")
    public String sourcePage;

    public final InterestVideoDetailParams copy(Aweme aweme, String str, boolean z, String str2, String str3, String str4, boolean z2, String str5, String str6, View view, Long l, String str7, boolean z3) {
        return new InterestVideoDetailParams(aweme, str, z, str2, str3, str4, z2, str5, str6, view, l, str7, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InterestVideoDetailParams)) {
            return false;
        }
        InterestVideoDetailParams interestVideoDetailParams = (InterestVideoDetailParams) obj;
        return Intrinsics.areEqual(this.a, interestVideoDetailParams.a) && Intrinsics.areEqual(this.enterFrom, interestVideoDetailParams.enterFrom) && this.autoShowCollectionPanel == interestVideoDetailParams.autoShowCollectionPanel && Intrinsics.areEqual(this.forceIds, interestVideoDetailParams.forceIds) && Intrinsics.areEqual(this.initCollectionId, interestVideoDetailParams.initCollectionId) && Intrinsics.areEqual(this.collectionInfoStr, interestVideoDetailParams.collectionInfoStr) && this.clearCacheOnDestroy == interestVideoDetailParams.clearCacheOnDestroy && Intrinsics.areEqual(this.sourceBtmToken, interestVideoDetailParams.sourceBtmToken) && Intrinsics.areEqual(this.sourcePage, interestVideoDetailParams.sourcePage) && Intrinsics.areEqual(this.b, interestVideoDetailParams.b) && Intrinsics.areEqual(this.initPlayPosition, interestVideoDetailParams.initPlayPosition) && Intrinsics.areEqual(this.aid, interestVideoDetailParams.aid) && this.skipSort == interestVideoDetailParams.skipSort;
    }

    public int hashCode() {
        Aweme aweme = this.a;
        int iHashCode = (aweme == null ? 0 : aweme.hashCode()) * 31;
        String str = this.enterFrom;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.autoShowCollectionPanel ? 1231 : 1237)) * 31;
        String str2 = this.forceIds;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.initCollectionId;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.collectionInfoStr;
        int iHashCode5 = (((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31) + (this.clearCacheOnDestroy ? 1231 : 1237)) * 31;
        String str5 = this.sourceBtmToken;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.sourcePage;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        View view = this.b;
        int iHashCode8 = (iHashCode7 + (view == null ? 0 : view.hashCode())) * 31;
        Long l = this.initPlayPosition;
        int iHashCode9 = (iHashCode8 + (l == null ? 0 : l.hashCode())) * 31;
        String str7 = this.aid;
        return ((iHashCode9 + (str7 != null ? str7.hashCode() : 0)) * 31) + (this.skipSort ? 1231 : 1237);
    }

    public final String getAid() {
        return this.aid;
    }

    public final View getAnimatorView() {
        return this.b;
    }

    public final boolean getAutoShowCollectionPanel() {
        return this.autoShowCollectionPanel;
    }

    public final Aweme getAweme() {
        return this.a;
    }

    public final boolean getClearCacheOnDestroy() {
        return this.clearCacheOnDestroy;
    }

    public final String getCollectionInfoStr() {
        return this.collectionInfoStr;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getForceIds() {
        return this.forceIds;
    }

    public final String getInitCollectionId() {
        return this.initCollectionId;
    }

    public final Long getInitPlayPosition() {
        return this.initPlayPosition;
    }

    public final boolean getSkipSort() {
        return this.skipSort;
    }

    public final String getSourceBtmToken() {
        return this.sourceBtmToken;
    }

    public final String getSourcePage() {
        return this.sourcePage;
    }

    public InterestVideoDetailParams() {
        this(null, null, false, null, null, null, false, "", "", null, null, null, false);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DetailPageRouter: {force_ids =  ");
        sb.append(this.forceIds);
        sb.append(",enterFrom =  ");
        sb.append(this.enterFrom);
        sb.append(",clearCacheOnDestroy =  ");
        sb.append(this.clearCacheOnDestroy);
        sb.append(",autoShowCollectionPanel =  ");
        sb.append(this.autoShowCollectionPanel);
        sb.append(",collectionInfo =  ");
        sb.append(this.collectionInfoStr);
        sb.append(",sourceBtmToken =  ");
        sb.append(this.sourceBtmToken);
        sb.append(",sourcePage =  ");
        sb.append(this.sourcePage);
        sb.append(",}");
        return StringBuilderCache.release(sb);
    }

    public final void setAid(String str) {
        this.aid = str;
    }

    public final void setAnimatorView(View view) {
        this.b = view;
    }

    public final void setCollectionInfoStr(String str) {
        this.collectionInfoStr = str;
    }

    public final void setForceIds(String str) {
        this.forceIds = str;
    }

    public final void setInitPlayPosition(Long l) {
        this.initPlayPosition = l;
    }

    public final void setSkipSort(boolean z) {
        this.skipSort = z;
    }

    public final void setSourceBtmToken(String str) {
        this.sourceBtmToken = str;
    }

    public final void setSourcePage(String str) {
        this.sourcePage = str;
    }

    public InterestVideoDetailParams(Aweme aweme, String str, boolean z, String str2, String str3, String str4, boolean z2, String str5, String str6, View view, Long l, String str7, boolean z3) {
        this.a = aweme;
        this.enterFrom = str;
        this.autoShowCollectionPanel = z;
        this.forceIds = str2;
        this.initCollectionId = str3;
        this.collectionInfoStr = str4;
        this.clearCacheOnDestroy = z2;
        this.sourceBtmToken = str5;
        this.sourcePage = str6;
        this.b = view;
        this.initPlayPosition = l;
        this.aid = str7;
        this.skipSort = z3;
    }
}
