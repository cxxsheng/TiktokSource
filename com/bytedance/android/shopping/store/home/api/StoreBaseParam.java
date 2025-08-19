package com.bytedance.android.shopping.store.home.api;

import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.ec.store.common.param.ECShareParam;
import com.bytedance.android.ec.store.common.param.ProductBasicRequestParam;
import com.bytedance.android.ec.store.common.param.StoreAccountParam;
import com.bytedance.android.ec.store.common.param.StoreNaviParam;
import com.bytedance.android.shopping.store.home.entity.FansClubInfo;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public class StoreBaseParam implements Serializable {
    public ECAdLogExtra adLogExtra;
    public String bcm;
    public String debugUrl;
    public String ecomJsonStr;
    public String ecomPitayaJsonStr;
    public String enterStoreEvent;
    public String extraSchema;
    public FansClubInfo fansInfo;
    public boolean fromProfile;
    public boolean isEcShare;
    public final boolean isLuban;
    public String liveAnchorId;
    public String moduleLabel;
    public String pageFrom;
    public String pageType;
    public String productId;
    public String searchHint;
    public String searchParams;
    public String shareContent;
    public String shareObject;
    public String storeDetailUrl;
    public String storeGroupType;
    public String storeHomePageUrl;
    public String storeSourceMethod;
    public String storeSourcePage;
    public Integer tabId;
    public String taskEnterFrom;
    public String taskType;
    public String tempId;
    public String whichAccount;
    public final Lazy storeAccountParam$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(378));
    public final boolean isV3Store = this instanceof ECStoreParam;
    public final Lazy productBasicRequestParam$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(376));
    public final Lazy storeUIParam$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(380));
    public final Lazy shareInfo$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(377));
    public final Lazy storeNaviParam$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(379));
    public final Map<String, Object> passThroughParams = new LinkedHashMap();
    public String enterFrom = "open_url";
    public String pageName = "store_page";
    public String enterMethod = "click_comment";
    public String entranceLocation = "open_url";
    public Integer followStatus = -1;
    public String roomId = "";
    public String anchorId = "";
    public String preGroupId = "";
    public String preProductId = "";
    public String preRoomId = "";

    public final ECAdLogExtra getAdLogExtra() {
        return this.adLogExtra;
    }

    public final String getAnchorId() {
        return this.anchorId;
    }

    public final String getBcm() {
        return this.bcm;
    }

    public final String getDebugUrl() {
        return this.debugUrl;
    }

    public final String getEcomJsonStr() {
        return this.ecomJsonStr;
    }

    public final String getEcomPitayaJsonStr() {
        return this.ecomPitayaJsonStr;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getEnterStoreEvent() {
        return this.enterStoreEvent;
    }

    public final String getEntranceLocation() {
        return this.entranceLocation;
    }

    public final String getExtraSchema() {
        return this.extraSchema;
    }

    public final FansClubInfo getFansInfo() {
        return this.fansInfo;
    }

    public final Integer getFollowStatus() {
        return this.followStatus;
    }

    public final boolean getFromProfile() {
        return this.fromProfile;
    }

    public final String getLiveAnchorId() {
        return this.liveAnchorId;
    }

    public final String getModuleLabel() {
        return this.moduleLabel;
    }

    public final String getPageFrom() {
        return this.pageFrom;
    }

    public final String getPageName() {
        return this.pageName;
    }

    public final String getPageType() {
        return this.pageType;
    }

    public final Map<String, Object> getPassThroughParams() {
        return this.passThroughParams;
    }

    public final String getPreGroupId() {
        return this.preGroupId;
    }

    public final String getPreProductId() {
        return this.preProductId;
    }

    public final String getPreRoomId() {
        return this.preRoomId;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getRoomId() {
        return this.roomId;
    }

    public final String getSearchHint() {
        return this.searchHint;
    }

    public final String getSearchParams() {
        return this.searchParams;
    }

    public final String getShareContent() {
        return this.shareContent;
    }

    public final String getShareObject() {
        return this.shareObject;
    }

    public final String getStoreDetailUrl() {
        return this.storeDetailUrl;
    }

    public final String getStoreGroupType() {
        return this.storeGroupType;
    }

    public final String getStoreHomePageUrl() {
        return this.storeHomePageUrl;
    }

    public final String getStoreSourceMethod() {
        return this.storeSourceMethod;
    }

    public final String getStoreSourcePage() {
        return this.storeSourcePage;
    }

    public final Integer getTabId() {
        return this.tabId;
    }

    public final String getTaskEnterFrom() {
        return this.taskEnterFrom;
    }

    public final String getTaskType() {
        return this.taskType;
    }

    public final String getTempId() {
        return this.tempId;
    }

    public final String getWhichAccount() {
        return this.whichAccount;
    }

    public final boolean isEcShare() {
        return this.isEcShare;
    }

    public final boolean isLuban() {
        return this.isLuban;
    }

    public final boolean isV3Store() {
        return this.isV3Store;
    }

    public final ProductBasicRequestParam getProductBasicRequestParam() {
        return (ProductBasicRequestParam) this.productBasicRequestParam$delegate.getValue();
    }

    public final ECShareParam getShareInfo() {
        return (ECShareParam) this.shareInfo$delegate.getValue();
    }

    public final StoreAccountParam getStoreAccountParam() {
        return (StoreAccountParam) this.storeAccountParam$delegate.getValue();
    }

    public final StoreNaviParam getStoreNaviParam() {
        return (StoreNaviParam) this.storeNaviParam$delegate.getValue();
    }

    public final StoreUIParam getStoreUIParam() {
        return (StoreUIParam) this.storeUIParam$delegate.getValue();
    }

    public final boolean isPreview() {
        String tmpId = getProductBasicRequestParam().getTmpId();
        if (tmpId == null || tmpId.length() == 0) {
            String token = getProductBasicRequestParam().getToken();
            if (token == null || token.length() == 0) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void setAdLogExtra(ECAdLogExtra eCAdLogExtra) {
        this.adLogExtra = eCAdLogExtra;
    }

    public final void setBcm(String str) {
        this.bcm = str;
    }

    public final void setDebugUrl(String str) {
        this.debugUrl = str;
    }

    public final void setEcShare(boolean z) {
        this.isEcShare = z;
    }

    public final void setEcomJsonStr(String str) {
        this.ecomJsonStr = str;
    }

    public final void setEcomPitayaJsonStr(String str) {
        this.ecomPitayaJsonStr = str;
    }

    public final void setEnterStoreEvent(String str) {
        this.enterStoreEvent = str;
    }

    public final void setExtraSchema(String str) {
        this.extraSchema = str;
    }

    public final void setFansInfo(FansClubInfo fansClubInfo) {
        this.fansInfo = fansClubInfo;
    }

    public final void setFollowStatus(Integer num) {
        this.followStatus = num;
    }

    public final void setFromProfile(boolean z) {
        this.fromProfile = z;
    }

    public final void setLiveAnchorId(String str) {
        this.liveAnchorId = str;
    }

    public final void setModuleLabel(String str) {
        this.moduleLabel = str;
    }

    public final void setPageFrom(String str) {
        this.pageFrom = str;
    }

    public final void setPageType(String str) {
        this.pageType = str;
    }

    public final void setProductId(String str) {
        this.productId = str;
    }

    public final void setSearchHint(String str) {
        this.searchHint = str;
    }

    public final void setSearchParams(String str) {
        this.searchParams = str;
    }

    public final void setShareContent(String str) {
        this.shareContent = str;
    }

    public final void setShareObject(String str) {
        this.shareObject = str;
    }

    public final void setStoreDetailUrl(String str) {
        this.storeDetailUrl = str;
    }

    public final void setStoreGroupType(String str) {
        this.storeGroupType = str;
    }

    public final void setStoreHomePageUrl(String str) {
        this.storeHomePageUrl = str;
    }

    public final void setStoreSourceMethod(String str) {
        this.storeSourceMethod = str;
    }

    public final void setStoreSourcePage(String str) {
        this.storeSourcePage = str;
    }

    public final void setTabId(Integer num) {
        this.tabId = num;
    }

    public final void setTaskEnterFrom(String str) {
        this.taskEnterFrom = str;
    }

    public final void setTaskType(String str) {
        this.taskType = str;
    }

    public final void setTempId(String str) {
        this.tempId = str;
    }

    public final void setWhichAccount(String str) {
        this.whichAccount = str;
    }

    public final void setAnchorId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.anchorId = str;
    }

    public final void setEnterFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterFrom = str;
    }

    public final void setEnterMethod(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterMethod = str;
    }

    public final void setEntranceLocation(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.entranceLocation = str;
    }

    public final void setPageName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.pageName = str;
    }

    public final void setPreGroupId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.preGroupId = str;
    }

    public final void setPreProductId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.preProductId = str;
    }

    public final void setPreRoomId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.preRoomId = str;
    }

    public final void setRoomId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.roomId = str;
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
}
