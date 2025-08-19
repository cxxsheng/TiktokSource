package com.bytedance.locallife.aweme.groupon.bizmodule.feed.model;

import X.C021T;
import X.C1009520cGh;
import X.C1910480zhr;
import X.C994140brt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* loaded from: classes17.dex */
public final class NearbyC2DynamicCard {

    @SerializedName("absolute_index")
    public final boolean absoluteIndex;
    public AwemeRawAd adData;

    @SerializedName("aweme_id")
    public String awemeId;

    @SerializedName("cache_disable")
    public final boolean cacheDisable;

    @SerializedName("can_play")
    public final boolean canPlay;

    @SerializedName("card_context_info")
    public C994140brt cardContextInfo;

    @SerializedName("card_data")
    public String cardData;

    @SerializedName("card_id")
    public String cardId;

    @SerializedName("card_index")
    public int cardIndex;

    @SerializedName("card_type")
    public int cardType;

    @SerializedName("is_ad")
    public boolean isAd;
    public boolean isAdGet;
    public transient int lastMeasureHeight;
    public transient String latestImpressionTransportInfo;

    @SerializedName("poi_id")
    public String poiId;

    @SerializedName("predict_height")
    public int predictHeight;

    @SerializedName("preload_covers")
    public List<? extends UrlModel> preloadCovers;

    @SerializedName("product_id")
    public String productId;

    @SerializedName("raw_ad_data")
    public String rawAdData;

    @SerializedName("render_type")
    public int renderType;

    @SerializedName("room_id")
    public String roomId;

    @SerializedName("schema")
    public String schema;
    public transient C1910480zhr style;
    public transient String subType = "";

    public final boolean getAbsoluteIndex() {
        return this.absoluteIndex;
    }

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final boolean getCacheDisable() {
        return this.cacheDisable;
    }

    public final boolean getCanPlay() {
        return this.canPlay;
    }

    public final C994140brt getCardContextInfo() {
        return this.cardContextInfo;
    }

    public final String getCardData() {
        return this.cardData;
    }

    public final String getCardId() {
        return this.cardId;
    }

    public final int getCardIndex() {
        return this.cardIndex;
    }

    public final int getCardType() {
        return this.cardType;
    }

    public final int getLastMeasureHeight() {
        return this.lastMeasureHeight;
    }

    public final String getLatestImpressionTransportInfo() {
        return this.latestImpressionTransportInfo;
    }

    public final String getPoiId() {
        return this.poiId;
    }

    public final int getPredictHeight() {
        return this.predictHeight;
    }

    public final List<UrlModel> getPreloadCovers() {
        return this.preloadCovers;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getRawAdData() {
        return this.rawAdData;
    }

    public final int getRenderType() {
        return this.renderType;
    }

    public final String getRoomId() {
        return this.roomId;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final C1910480zhr getStyle() {
        return this.style;
    }

    public final String getSubType() {
        return this.subType;
    }

    public final boolean isAd() {
        return this.isAd;
    }

    public final boolean isAdCard() {
        return this.isAd;
    }

    public final boolean isAdGet() {
        return this.isAdGet;
    }

    public final AwemeRawAd getAdData() {
        if (this.isAdGet) {
            return this.adData;
        }
        if (C1009520cGh.LIZ(this.rawAdData)) {
            try {
                this.adData = ((AwemeRawAd) C021T.LIZ(this.rawAdData, AwemeRawAd.class)).convertAwemeRawAd();
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.f.mo.nea159", "gadd", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            this.isAdGet = true;
        }
        return this.adData;
    }

    public final void setAd(boolean z) {
        this.isAd = z;
    }

    public final void setAdGet(boolean z) {
        this.isAdGet = z;
    }

    public final void setAwemeId(String str) {
        this.awemeId = str;
    }

    public final void setCardContextInfo(C994140brt c994140brt) {
        this.cardContextInfo = c994140brt;
    }

    public final void setCardData(String str) {
        this.cardData = str;
    }

    public final void setCardId(String str) {
        this.cardId = str;
    }

    public final void setCardIndex(int i) {
        this.cardIndex = i;
    }

    public final void setCardType(int i) {
        this.cardType = i;
    }

    public final void setLastMeasureHeight(int i) {
        this.lastMeasureHeight = i;
    }

    public final void setLatestImpressionTransportInfo(String str) {
        this.latestImpressionTransportInfo = str;
    }

    public final void setPoiId(String str) {
        this.poiId = str;
    }

    public final void setPredictHeight(int i) {
        this.predictHeight = i;
    }

    public final void setPreloadCovers(List<? extends UrlModel> list) {
        this.preloadCovers = list;
    }

    public final void setProductId(String str) {
        this.productId = str;
    }

    public final void setRawAdData(String str) {
        this.rawAdData = str;
    }

    public final void setRenderType(int i) {
        this.renderType = i;
    }

    public final void setRoomId(String str) {
        this.roomId = str;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setStyle(C1910480zhr c1910480zhr) {
        this.style = c1910480zhr;
    }

    public final void setSubType(String str) {
        this.subType = str;
    }
}
