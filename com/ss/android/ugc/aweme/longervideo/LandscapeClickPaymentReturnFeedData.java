package com.ss.android.ugc.aweme.longervideo;

import java.io.Serializable;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class LandscapeClickPaymentReturnFeedData implements Serializable {
    public String clickEntrance;
    public boolean isLandscapeClickAdsUnlockReturnFeed;
    public boolean isLandscapeClickBuySeriesVipCardReturnFeed;
    public boolean isLandscapeClickLVideoAdsUnlockReturnFeed;
    public boolean isLandscapeClickLongVideoVipReturnFeed;
    public boolean isLandscapeClickPaymentReturnFeed;
    public boolean isLandscapeClickPlayAheadReturnFeed;
    public Integer isShowLimitedFreeNotice;
    public String landscapeEnterFrom;
    public String landscapeFromGroupId;
    public String landscapePreviousPage;
    public String logPb;
    public String longVideoVipSchema;
    public Map<String, String> mobMap = MapsKt__MapsKt.emptyMap();
    public String paymentSchema;
    public String seriesPlayAheadTaskSchema;
    public String seriesVipCardSchema;

    public final String getClickEntrance() {
        return this.clickEntrance;
    }

    public final String getLandscapeEnterFrom() {
        return this.landscapeEnterFrom;
    }

    public final String getLandscapeFromGroupId() {
        return this.landscapeFromGroupId;
    }

    public final String getLandscapePreviousPage() {
        return this.landscapePreviousPage;
    }

    public final String getLogPb() {
        return this.logPb;
    }

    public final String getLongVideoVipSchema() {
        return this.longVideoVipSchema;
    }

    public final Map<String, String> getMobMap() {
        return this.mobMap;
    }

    public final String getPaymentSchema() {
        return this.paymentSchema;
    }

    public final String getSeriesPlayAheadTaskSchema() {
        return this.seriesPlayAheadTaskSchema;
    }

    public final String getSeriesVipCardSchema() {
        return this.seriesVipCardSchema;
    }

    public final boolean isLandscapeClickAdsUnlockReturnFeed() {
        return this.isLandscapeClickAdsUnlockReturnFeed;
    }

    public final boolean isLandscapeClickBuySeriesVipCardReturnFeed() {
        return this.isLandscapeClickBuySeriesVipCardReturnFeed;
    }

    public final boolean isLandscapeClickLVideoAdsUnlockReturnFeed() {
        return this.isLandscapeClickLVideoAdsUnlockReturnFeed;
    }

    public final boolean isLandscapeClickLongVideoVipReturnFeed() {
        return this.isLandscapeClickLongVideoVipReturnFeed;
    }

    public final boolean isLandscapeClickPaymentReturnFeed() {
        return this.isLandscapeClickPaymentReturnFeed;
    }

    public final boolean isLandscapeClickPlayAheadReturnFeed() {
        return this.isLandscapeClickPlayAheadReturnFeed;
    }

    public final Integer isShowLimitedFreeNotice() {
        return this.isShowLimitedFreeNotice;
    }

    public final void setClickEntrance(String str) {
        this.clickEntrance = str;
    }

    public final void setLandscapeClickAdsUnlockReturnFeed(boolean z) {
        this.isLandscapeClickAdsUnlockReturnFeed = z;
    }

    public final void setLandscapeClickBuySeriesVipCardReturnFeed(boolean z) {
        this.isLandscapeClickBuySeriesVipCardReturnFeed = z;
    }

    public final void setLandscapeClickLVideoAdsUnlockReturnFeed(boolean z) {
        this.isLandscapeClickLVideoAdsUnlockReturnFeed = z;
    }

    public final void setLandscapeClickLongVideoVipReturnFeed(boolean z) {
        this.isLandscapeClickLongVideoVipReturnFeed = z;
    }

    public final void setLandscapeClickPaymentReturnFeed(boolean z) {
        this.isLandscapeClickPaymentReturnFeed = z;
    }

    public final void setLandscapeClickPlayAheadReturnFeed(boolean z) {
        this.isLandscapeClickPlayAheadReturnFeed = z;
    }

    public final void setLandscapeEnterFrom(String str) {
        this.landscapeEnterFrom = str;
    }

    public final void setLandscapeFromGroupId(String str) {
        this.landscapeFromGroupId = str;
    }

    public final void setLandscapePreviousPage(String str) {
        this.landscapePreviousPage = str;
    }

    public final void setLogPb(String str) {
        this.logPb = str;
    }

    public final void setLongVideoVipSchema(String str) {
        this.longVideoVipSchema = str;
    }

    public final void setPaymentSchema(String str) {
        this.paymentSchema = str;
    }

    public final void setSeriesPlayAheadTaskSchema(String str) {
        this.seriesPlayAheadTaskSchema = str;
    }

    public final void setSeriesVipCardSchema(String str) {
        this.seriesVipCardSchema = str;
    }

    public final void setShowLimitedFreeNotice(Integer num) {
        this.isShowLimitedFreeNotice = num;
    }

    public final void setMobMap(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.mobMap = map;
    }
}
