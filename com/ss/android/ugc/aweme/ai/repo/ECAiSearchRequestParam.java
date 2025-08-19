package com.ss.android.ugc.aweme.ai.repo;

import X.C1181130gjU;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class ECAiSearchRequestParam implements Serializable {

    @SerializedName("client_engine_extra")
    public String clientEngineExtra;

    @SerializedName("common_search_params")
    public String commonSearchParams;

    @SerializedName("query_correct_type")
    public int correctType;

    @SerializedName("cursor")
    public int cursor;

    @SerializedName("address")
    public String ecomMarketAddress;

    @SerializedName("ecom_scene_id")
    public String ecomSceneId;

    @SerializedName("ecom_search_all_pass_through")
    public String ecomSearchAllPassThrough;

    @SerializedName("ecom_search_pass_through")
    public String ecomSearchPassThrough;

    @SerializedName("ecom_theme")
    public String ecomTheme;

    @SerializedName("enter_from")
    public String enterFrom;

    @SerializedName("enter_from_second")
    public String enterFromSecond;

    @SerializedName("entrance_tab")
    public String entranceTab;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;

    @SerializedName("extra_request_params_str")
    public Map<String, ? extends Object> extraRequestParams;

    @SerializedName("format")
    public String format;

    @SerializedName("instant_address")
    public String instantAddress;

    @SerializedName("level")
    public String level;

    @SerializedName("nice_search_type")
    public String niceSearchType;

    @SerializedName("origin_ai_product_info")
    public String originAiProductInfo;

    @SerializedName("original_search_id")
    public String originalSearchId;

    @SerializedName("prefetch-btm")
    public String preFetchBtm;

    @SerializedName("pre_tab")
    public String preTab;

    @SerializedName("search_channel")
    public String searchChannel;

    @SerializedName("search_scene")
    public String searchScene;

    @SerializedName("search_source")
    public String searchSource;

    @SerializedName("sec_author_id")
    public String secAuthorId;

    @SerializedName("show_docs")
    public String showDocs;

    @SerializedName("shown_count")
    public int shownCount;

    @SerializedName("sort_params")
    public String sortParams;

    @SerializedName("switch_tab_from")
    public String switchTabFrom;

    @SerializedName("target_tab")
    public String targetTab;
    public boolean hasMore = true;

    @SerializedName("keyword")
    public String keyword = "";

    @SerializedName("from_group_id")
    public String fromGroupId = "";

    @SerializedName("count")
    public int count = 10;

    @SerializedName("page_type")
    public int pageType = 1;

    @SerializedName("float_pendant")
    public int floatPendant = 100;

    public final String getEcomMarketAddress() {
        return this.ecomMarketAddress;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int iHashCode6;
        int iHashCode7;
        int i = this.cursor * 31;
        String str = this.keyword;
        int iHashCode8 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i2 = (i + iHashCode) * 31;
        String str2 = this.enterFrom;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i3 = (i2 + iHashCode2) * 31;
        String str3 = this.clientEngineExtra;
        if (str3 != null) {
            iHashCode3 = str3.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i4 = (i3 + iHashCode3) * 31;
        String str4 = this.extra;
        if (str4 != null) {
            iHashCode4 = str4.hashCode();
        } else {
            iHashCode4 = 0;
        }
        int i5 = (i4 + iHashCode4) * 31;
        String str5 = this.searchChannel;
        if (str5 != null) {
            iHashCode5 = str5.hashCode();
        } else {
            iHashCode5 = 0;
        }
        int i6 = (((i5 + iHashCode5) * 31) + this.count) * 31;
        String str6 = this.enterFromSecond;
        if (str6 != null) {
            iHashCode6 = str6.hashCode();
        } else {
            iHashCode6 = 0;
        }
        int i7 = (i6 + iHashCode6) * 31;
        String str7 = this.searchSource;
        if (str7 != null) {
            iHashCode7 = str7.hashCode();
        } else {
            iHashCode7 = 0;
        }
        int i8 = (i7 + iHashCode7) * 31;
        String str8 = this.ecomSceneId;
        if (str8 != null) {
            iHashCode8 = str8.hashCode();
        }
        return ((((i8 + iHashCode8) * 31) + this.pageType) * 31) + this.floatPendant;
    }

    public final void setEcomMarketAddress(String str) {
        this.ecomMarketAddress = str;
    }

    public final void setHasMore(boolean z) {
        this.hasMore = z;
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(ECAiSearchRequestParam.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.ai.repo.ECAiSearchRequestParam");
        ECAiSearchRequestParam eCAiSearchRequestParam = (ECAiSearchRequestParam) obj;
        if (this.cursor != eCAiSearchRequestParam.cursor) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cursor not equal, cursor = ");
            sb.append(this.cursor);
            sb.append(", that.cursor = ");
            sb.append(eCAiSearchRequestParam.cursor);
            C1181130gjU.LIZIZ("ECSearchPrefetch", StringBuilderCache.release(sb), null);
            return false;
        }
        if (!Intrinsics.areEqual(this.keyword, eCAiSearchRequestParam.keyword)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("keyword not equal, keyword = ");
            sb2.append(this.keyword);
            sb2.append(", that.keyword = ");
            sb2.append(eCAiSearchRequestParam.keyword);
            C1181130gjU.LIZIZ("ECSearchPrefetch", StringBuilderCache.release(sb2), null);
            return false;
        }
        if (!StringUtils.equal(this.enterFrom, eCAiSearchRequestParam.enterFrom)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("enterFrom not equal, enterFrom = ");
            sb3.append(this.enterFrom);
            sb3.append(", that.enterFrom = ");
            sb3.append(eCAiSearchRequestParam.enterFrom);
            C1181130gjU.LIZIZ("ECSearchPrefetch", StringBuilderCache.release(sb3), null);
            return false;
        }
        if (!StringUtils.equal(this.clientEngineExtra, eCAiSearchRequestParam.clientEngineExtra)) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("clientEngineExtra not equal, clientEngineExtra = ");
            sb4.append(this.clientEngineExtra);
            sb4.append(", that.clientEngineExtra = ");
            sb4.append(eCAiSearchRequestParam.clientEngineExtra);
            C1181130gjU.LIZIZ("ECSearchPrefetch", StringBuilderCache.release(sb4), null);
            return false;
        }
        if (!StringUtils.equal(this.extra, eCAiSearchRequestParam.extra)) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("extra not equal, extra = ");
            sb5.append(this.extra);
            sb5.append(", that.extra = ");
            sb5.append(eCAiSearchRequestParam.extra);
            C1181130gjU.LIZIZ("ECSearchPrefetch", StringBuilderCache.release(sb5), null);
            return false;
        }
        if (!StringUtils.equal(this.searchChannel, eCAiSearchRequestParam.searchChannel)) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("searchChannel not equal, searchChannel = ");
            sb6.append(this.searchChannel);
            sb6.append(", that.searchChannel = ");
            sb6.append(eCAiSearchRequestParam.searchChannel);
            C1181130gjU.LIZIZ("ECSearchPrefetch", StringBuilderCache.release(sb6), null);
            return false;
        }
        if (this.count != eCAiSearchRequestParam.count) {
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("count not equal, count = ");
            sb7.append(this.count);
            sb7.append(", that.count = ");
            sb7.append(eCAiSearchRequestParam.count);
            C1181130gjU.LIZIZ("ECSearchPrefetch", StringBuilderCache.release(sb7), null);
            return false;
        }
        if (!StringUtils.equal(this.enterFromSecond, eCAiSearchRequestParam.enterFromSecond)) {
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("enterFromSecond not equal, enterFromSecond = ");
            sb8.append(this.enterFromSecond);
            sb8.append(", that.enterFromSecond = ");
            sb8.append(eCAiSearchRequestParam.enterFromSecond);
            C1181130gjU.LIZIZ("ECSearchPrefetch", StringBuilderCache.release(sb8), null);
            return false;
        }
        if (!StringUtils.equal(this.searchSource, eCAiSearchRequestParam.searchSource)) {
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append("searchSource not equal, searchSource = ");
            sb9.append(this.searchSource);
            sb9.append(", that.searchSource = ");
            sb9.append(eCAiSearchRequestParam.searchSource);
            C1181130gjU.LIZIZ("ECSearchPrefetch", StringBuilderCache.release(sb9), null);
            return false;
        }
        if (!StringUtils.equal(this.ecomSceneId, eCAiSearchRequestParam.ecomSceneId)) {
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append("ecomSceneId not equal, ecomSceneId = ");
            sb10.append(this.ecomSceneId);
            sb10.append(", that.ecomSceneId = ");
            sb10.append(eCAiSearchRequestParam.ecomSceneId);
            C1181130gjU.LIZIZ("ECSearchPrefetch", StringBuilderCache.release(sb10), null);
            return false;
        }
        if (this.pageType != eCAiSearchRequestParam.pageType) {
            StringBuilder sb11 = StringBuilderCache.get();
            sb11.append("pageType not equal, pageType = ");
            sb11.append(this.pageType);
            sb11.append(", that.pageType = ");
            sb11.append(eCAiSearchRequestParam.pageType);
            C1181130gjU.LIZIZ("ECSearchPrefetch", StringBuilderCache.release(sb11), null);
            return false;
        }
        if (this.floatPendant == eCAiSearchRequestParam.floatPendant) {
            return true;
        }
        StringBuilder sb12 = StringBuilderCache.get();
        sb12.append("floatPendant not equal, pageType = ");
        sb12.append(this.floatPendant);
        sb12.append(", that.pageType = ");
        sb12.append(eCAiSearchRequestParam.floatPendant);
        C1181130gjU.LIZIZ("ECSearchPrefetch", StringBuilderCache.release(sb12), null);
        return false;
    }
}
