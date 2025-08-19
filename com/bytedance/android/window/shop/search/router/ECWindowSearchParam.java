package com.bytedance.android.window.shop.search.router;

import X.C337620D5h;
import X.C606010Nj2;
import com.bytedance.android.ec.window.base.common.param.WindowAccountParam;
import com.bytedance.android.ec.window.base.common.param.WindowProductBasicRequestParam;
import com.bytedance.android.ec.window.base.repository.vo.WindowSearchSuggestWord;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECWindowSearchParam implements Serializable {
    public static final C606010Nj2 Companion = new Object() { // from class: X.0Nj2
    };
    public String anchorId;

    @SerializedName("author_id")
    public final String authorId;
    public boolean enableHideFloatLive;
    public String enterFrom;
    public String enterFromSecond;
    public String enterMethod;
    public String entranceInfo;
    public String entranceLocation;
    public Integer followStatus;
    public String groupId;
    public boolean isEcShare;
    public boolean isFromSug;
    public boolean isHistory;
    public boolean isStoreHotSearch;
    public final String pageName;
    public final Map<String, Object> passThroughParams;
    public final WindowProductBasicRequestParam productBasicRequestParam;
    public String roomId;
    public String searchHint;
    public String searchKeyword;
    public String searchParams;
    public String searchSource;
    public List<WindowSearchSuggestWord> searchSuggestWords;

    @SerializedName("sec_author_id")
    public final String secAuthorId;

    @SerializedName("sec_shop_id")
    public final String secShopId;
    public String shareContent;
    public String shareObject;

    @SerializedName("shop_id")
    public final String shopId;
    public final Lazy storeAccountParam$delegate;
    public String storeGroupType;
    public String storeSourceMethod;
    public String storeSourcePage;
    public String tabLabel;
    public String tabName;
    public String tabNameSecond;
    public String tempId;

    public final String getAnchorId() {
        return this.anchorId;
    }

    public final String getAuthorId() {
        return this.authorId;
    }

    public final boolean getEnableHideFloatLive() {
        return this.enableHideFloatLive;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterFromSecond() {
        return this.enterFromSecond;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getEntranceInfo() {
        return this.entranceInfo;
    }

    public final String getEntranceLocation() {
        return this.entranceLocation;
    }

    public final Integer getFollowStatus() {
        return this.followStatus;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final String getPageName() {
        return this.pageName;
    }

    public final Map<String, Object> getPassThroughParams() {
        return this.passThroughParams;
    }

    public final WindowProductBasicRequestParam getProductBasicRequestParam() {
        return this.productBasicRequestParam;
    }

    public final String getRoomId() {
        return this.roomId;
    }

    public final String getSearchHint() {
        return this.searchHint;
    }

    public final String getSearchKeyword() {
        return this.searchKeyword;
    }

    public final String getSearchParams() {
        return this.searchParams;
    }

    public final String getSearchSource() {
        return this.searchSource;
    }

    public final List<WindowSearchSuggestWord> getSearchSuggestWords() {
        return this.searchSuggestWords;
    }

    public final String getSecAuthorId() {
        return this.secAuthorId;
    }

    public final String getSecShopId() {
        return this.secShopId;
    }

    public final String getShareContent() {
        return this.shareContent;
    }

    public final String getShareObject() {
        return this.shareObject;
    }

    public final String getShopId() {
        return this.shopId;
    }

    public final String getStoreGroupType() {
        return this.storeGroupType;
    }

    public final String getStoreSourceMethod() {
        return this.storeSourceMethod;
    }

    public final String getStoreSourcePage() {
        return this.storeSourcePage;
    }

    public final String getTabLabel() {
        return this.tabLabel;
    }

    public final String getTabName() {
        return this.tabName;
    }

    public final String getTabNameSecond() {
        return this.tabNameSecond;
    }

    public final String getTempId() {
        return this.tempId;
    }

    public final boolean isEcShare() {
        return this.isEcShare;
    }

    public final boolean isFromSug() {
        return this.isFromSug;
    }

    public final boolean isHistory() {
        return this.isHistory;
    }

    public final boolean isStoreHotSearch() {
        return this.isStoreHotSearch;
    }

    public ECWindowSearchParam() {
        this("", "", "", "");
    }

    public final WindowAccountParam getStoreAccountParam() {
        return (WindowAccountParam) this.storeAccountParam$delegate.getValue();
    }

    public final int isFromAd() {
        JSONObject jSONObjectLJIJI = C337620D5h.LJIJI(this.entranceInfo);
        if (jSONObjectLJIJI == null) {
            return 0;
        }
        return jSONObjectLJIJI.optInt("is_from_ad", 0);
    }

    public final boolean isPreview() {
        if (this.productBasicRequestParam.getTmpId() != null) {
            return true;
        }
        String token = this.productBasicRequestParam.getToken();
        if (token != null && token.length() != 0) {
            return true;
        }
        return false;
    }

    public final void setEcShare(boolean z) {
        this.isEcShare = z;
    }

    public final void setEnableHideFloatLive(boolean z) {
        this.enableHideFloatLive = z;
    }

    public final void setFollowStatus(Integer num) {
        this.followStatus = num;
    }

    public final void setFromSug(boolean z) {
        this.isFromSug = z;
    }

    public final void setGroupId(String str) {
        this.groupId = str;
    }

    public final void setHistory(boolean z) {
        this.isHistory = z;
    }

    public final void setSearchParams(String str) {
        this.searchParams = str;
    }

    public final void setSearchSource(String str) {
        this.searchSource = str;
    }

    public final void setSearchSuggestWords(List<WindowSearchSuggestWord> list) {
        this.searchSuggestWords = list;
    }

    public final void setShareContent(String str) {
        this.shareContent = str;
    }

    public final void setShareObject(String str) {
        this.shareObject = str;
    }

    public final void setStoreGroupType(String str) {
        this.storeGroupType = str;
    }

    public final void setStoreHotSearch(boolean z) {
        this.isStoreHotSearch = z;
    }

    public final void setStoreSourceMethod(String str) {
        this.storeSourceMethod = str;
    }

    public final void setStoreSourcePage(String str) {
        this.storeSourcePage = str;
    }

    public final void setTabLabel(String str) {
        this.tabLabel = str;
    }

    public final void setTabName(String str) {
        this.tabName = str;
    }

    public final void setTabNameSecond(String str) {
        this.tabNameSecond = str;
    }

    public final void setTempId(String str) {
        this.tempId = str;
    }

    public final void setAnchorId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.anchorId = str;
    }

    public final void setEnterFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterFrom = str;
    }

    public final void setEnterFromSecond(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterFromSecond = str;
    }

    public final void setEnterMethod(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterMethod = str;
    }

    public final void setEntranceInfo(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.entranceInfo = str;
    }

    public final void setEntranceLocation(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.entranceLocation = str;
    }

    public final void setRoomId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.roomId = str;
    }

    public final void setSearchHint(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.searchHint = str;
    }

    public final void setSearchKeyword(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.searchKeyword = str;
    }

    public final <T> T getPassThroughParam(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        T t2 = (T) this.passThroughParams.get(key);
        if (t2 == null) {
            return null;
        }
        return t2;
    }

    public final void putPassThroughParam(String key, Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.passThroughParams.put(key, value);
    }

    public ECWindowSearchParam(String str, String str2, String str3, String str4) {
        this.authorId = str;
        this.secAuthorId = str2;
        this.shopId = str3;
        this.secShopId = str4;
        this.entranceInfo = "";
        this.searchHint = "";
        this.searchKeyword = "";
        this.storeAccountParam$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(495));
        this.enterMethod = "";
        this.enterFrom = "";
        this.passThroughParams = new LinkedHashMap();
        this.pageName = "store_page";
        this.entranceLocation = "";
        this.enterFromSecond = "";
        this.roomId = "";
        this.anchorId = "";
        this.followStatus = -1;
        this.productBasicRequestParam = new WindowProductBasicRequestParam();
    }
}
