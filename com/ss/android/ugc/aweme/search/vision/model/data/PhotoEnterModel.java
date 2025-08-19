package com.ss.android.ugc.aweme.search.vision.model.data;

import X.C1198690hBo;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.search.vision.ScanPageParams;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes20.dex */
public final class PhotoEnterModel implements Serializable {
    public static final C1198690hBo Companion = new Object() { // from class: X.0hBo
    };

    @SerializedName("anchor_id")
    public String anchorId;

    @SerializedName("author_id")
    public String authorId;

    @SerializedName("aweme_id")
    public String awemeId;

    @SerializedName("category_id")
    public String categoryId;

    @SerializedName("chnid")
    public String chnid;

    @SerializedName("client_engine_extra")
    public String clientEngineExtra;

    @SerializedName("client_extra")
    public String clientExtra;

    @SerializedName("client_params")
    public String clientParams;

    @SerializedName("delivery_session_id")
    public String deliverySessionId;

    @SerializedName("ecom_scene_id")
    public String ecomSceneId;

    @SerializedName("enable_prefetch")
    public boolean enablePrefetch;

    @SerializedName("enter_from")
    public String enterFrom;

    @SerializedName("enter_from_second")
    public String enterFromSecond;

    @SerializedName("enter_method")
    public String enterMethod;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;

    @SerializedName("search_passthrough_params")
    public String extraTrackParams;

    @SerializedName("federation_info")
    public String federationInfo;

    @SerializedName("forbid_background_anim")
    public boolean forbidBackgroundAnim;

    @SerializedName("forbid_first_enter_anim")
    public boolean forbidFirstEnterAnim;

    @SerializedName("group_id")
    public String groupId;

    @SerializedName("item_play_time")
    public Integer itemPlayTime;

    @SerializedName("file_path")
    public String localFilePath;

    @SerializedName("lynx_extra")
    public String lynxExtra;

    @SerializedName("need_send_close_message")
    public boolean needSendCloseMessage;

    @SerializedName("no_crop_images_card")
    public boolean noCropImagesCard;

    @SerializedName("product_id")
    public String productId;

    @SerializedName("product_id_list")
    public List<String> productIdList;

    @SerializedName("product_name")
    public String productName;

    @SerializedName("start_live_window")
    public Integer productPrice;

    @SerializedName("request_id")
    public String requestId;

    @SerializedName("room_id")
    public String roomId;

    @SerializedName("search_scan_params")
    public ScanPageParams scanPageParams;

    @SerializedName("search_channel")
    public String searchChannel;

    @SerializedName("enter_from")
    public String searchEnterFrom;

    @SerializedName("search_entrance")
    public String searchEntrance;

    @SerializedName("search_type")
    public String searchEventSearchType;

    @SerializedName("search_image_url")
    public String searchImageUrl;

    @SerializedName("search_image_url_list")
    public List<String> searchImageUrlList;

    @SerializedName("search_type")
    public String searchType;

    @SerializedName("shop_id")
    public String shopId;

    @SerializedName("shot_file_path")
    public String shotFilePath;

    @SerializedName("show_enter_toast")
    public boolean showEnterToast;

    @SerializedName("show_screen_shot_panel")
    public boolean showScreenShotPanel;

    @SerializedName("sku_id")
    public String skuId;

    @SerializedName("source_btm_token")
    public String sourceBtmToken;

    @SerializedName("special_interaction_type")
    public Integer specialInteractionType;

    @SerializedName("start_live_window")
    public boolean startLiveWindow;

    @SerializedName("tab_name")
    public List<String> tabNameList;

    @SerializedName("trans_event_extra")
    public String transEventExtra;

    @SerializedName("photo_search_type_detail")
    public String typeDetail;

    @SerializedName("video_guide_mall")
    public String videoGuideMall;

    @SerializedName("video_play_time")
    public int videoPlayTime = -1;

    public final String getAnchorId() {
        return this.anchorId;
    }

    public final String getAuthorId() {
        return this.authorId;
    }

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final String getCategoryId() {
        return this.categoryId;
    }

    public final String getChnid() {
        return this.chnid;
    }

    public final String getClientEngineExtra() {
        return this.clientEngineExtra;
    }

    public final String getClientExtra() {
        return this.clientExtra;
    }

    public final String getClientParams() {
        return this.clientParams;
    }

    public final String getDeliverySessionId() {
        return this.deliverySessionId;
    }

    public final String getEcomSceneId() {
        return this.ecomSceneId;
    }

    public final boolean getEnablePrefetch() {
        return this.enablePrefetch;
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

    public final String getExtra() {
        return this.extra;
    }

    public final String getExtraTrackParams() {
        return this.extraTrackParams;
    }

    public final String getFederationInfo() {
        return this.federationInfo;
    }

    public final boolean getForbidBackgroundAnim() {
        return this.forbidBackgroundAnim;
    }

    public final boolean getForbidFirstEnterAnim() {
        return this.forbidFirstEnterAnim;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final Integer getItemPlayTime() {
        return this.itemPlayTime;
    }

    public final String getLocalFilePath() {
        return this.localFilePath;
    }

    public final String getLynxExtra() {
        return this.lynxExtra;
    }

    public final boolean getNeedSendCloseMessage() {
        return this.needSendCloseMessage;
    }

    public final boolean getNoCropImagesCard() {
        return this.noCropImagesCard;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final List<String> getProductIdList() {
        return this.productIdList;
    }

    public final String getProductName() {
        return this.productName;
    }

    public final Integer getProductPrice() {
        return this.productPrice;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final String getRoomId() {
        return this.roomId;
    }

    public final ScanPageParams getScanPageParams() {
        return this.scanPageParams;
    }

    public final String getSearchChannel() {
        return this.searchChannel;
    }

    public final String getSearchEnterFrom() {
        return this.searchEnterFrom;
    }

    public final String getSearchEntrance() {
        return this.searchEntrance;
    }

    public final String getSearchEventSearchType() {
        return this.searchEventSearchType;
    }

    public final String getSearchImageUrl() {
        return this.searchImageUrl;
    }

    public final List<String> getSearchImageUrlList() {
        return this.searchImageUrlList;
    }

    public final String getSearchType() {
        return this.searchType;
    }

    public final String getShopId() {
        return this.shopId;
    }

    public final String getShotFilePath() {
        return this.shotFilePath;
    }

    public final boolean getShowEnterToast() {
        return this.showEnterToast;
    }

    public final boolean getShowScreenShotPanel() {
        return this.showScreenShotPanel;
    }

    public final String getSkuId() {
        return this.skuId;
    }

    public final String getSourceBtmToken() {
        return this.sourceBtmToken;
    }

    public final Integer getSpecialInteractionType() {
        return this.specialInteractionType;
    }

    public final boolean getStartLiveWindow() {
        return this.startLiveWindow;
    }

    public final List<String> getTabNameList() {
        return this.tabNameList;
    }

    public final String getTransEventExtra() {
        return this.transEventExtra;
    }

    public final String getTypeDetail() {
        return this.typeDetail;
    }

    public final String getVideoGuideMall() {
        return this.videoGuideMall;
    }

    public final int getVideoPlayTime() {
        return this.videoPlayTime;
    }

    public final void setAnchorId(String str) {
        this.anchorId = str;
    }

    public final void setAuthorId(String str) {
        this.authorId = str;
    }

    public final void setAwemeId(String str) {
        this.awemeId = str;
    }

    public final void setCategoryId(String str) {
        this.categoryId = str;
    }

    public final void setChnid(String str) {
        this.chnid = str;
    }

    public final void setClientEngineExtra(String str) {
        this.clientEngineExtra = str;
    }

    public final void setClientExtra(String str) {
        this.clientExtra = str;
    }

    public final void setClientParams(String str) {
        this.clientParams = str;
    }

    public final void setDeliverySessionId(String str) {
        this.deliverySessionId = str;
    }

    public final void setEcomSceneId(String str) {
        this.ecomSceneId = str;
    }

    public final void setEnablePrefetch(boolean z) {
        this.enablePrefetch = z;
    }

    public final void setEnterFrom(String str) {
        this.enterFrom = str;
    }

    public final void setEnterFromSecond(String str) {
        this.enterFromSecond = str;
    }

    public final void setEnterMethod(String str) {
        this.enterMethod = str;
    }

    public final void setExtra(String str) {
        this.extra = str;
    }

    public final void setExtraTrackParams(String str) {
        this.extraTrackParams = str;
    }

    public final void setFederationInfo(String str) {
        this.federationInfo = str;
    }

    public final void setForbidBackgroundAnim(boolean z) {
        this.forbidBackgroundAnim = z;
    }

    public final void setForbidFirstEnterAnim(boolean z) {
        this.forbidFirstEnterAnim = z;
    }

    public final void setGroupId(String str) {
        this.groupId = str;
    }

    public final void setItemPlayTime(Integer num) {
        this.itemPlayTime = num;
    }

    public final void setLocalFilePath(String str) {
        this.localFilePath = str;
    }

    public final void setLynxExtra(String str) {
        this.lynxExtra = str;
    }

    public final void setNeedSendCloseMessage(boolean z) {
        this.needSendCloseMessage = z;
    }

    public final void setNoCropImagesCard(boolean z) {
        this.noCropImagesCard = z;
    }

    public final void setProductId(String str) {
        this.productId = str;
    }

    public final void setProductIdList(List<String> list) {
        this.productIdList = list;
    }

    public final void setProductName(String str) {
        this.productName = str;
    }

    public final void setProductPrice(Integer num) {
        this.productPrice = num;
    }

    public final void setRequestId(String str) {
        this.requestId = str;
    }

    public final void setRoomId(String str) {
        this.roomId = str;
    }

    public final void setScanPageParams(ScanPageParams scanPageParams) {
        this.scanPageParams = scanPageParams;
    }

    public final void setSearchChannel(String str) {
        this.searchChannel = str;
    }

    public final void setSearchEnterFrom(String str) {
        this.searchEnterFrom = str;
    }

    public final void setSearchEntrance(String str) {
        this.searchEntrance = str;
    }

    public final void setSearchEventSearchType(String str) {
        this.searchEventSearchType = str;
    }

    public final void setSearchImageUrl(String str) {
        this.searchImageUrl = str;
    }

    public final void setSearchImageUrlList(List<String> list) {
        this.searchImageUrlList = list;
    }

    public final void setSearchType(String str) {
        this.searchType = str;
    }

    public final void setShopId(String str) {
        this.shopId = str;
    }

    public final void setShotFilePath(String str) {
        this.shotFilePath = str;
    }

    public final void setShowEnterToast(boolean z) {
        this.showEnterToast = z;
    }

    public final void setShowScreenShotPanel(boolean z) {
        this.showScreenShotPanel = z;
    }

    public final void setSkuId(String str) {
        this.skuId = str;
    }

    public final void setSourceBtmToken(String str) {
        this.sourceBtmToken = str;
    }

    public final void setSpecialInteractionType(Integer num) {
        this.specialInteractionType = num;
    }

    public final void setStartLiveWindow(boolean z) {
        this.startLiveWindow = z;
    }

    public final void setTabNameList(List<String> list) {
        this.tabNameList = list;
    }

    public final void setTransEventExtra(String str) {
        this.transEventExtra = str;
    }

    public final void setTypeDetail(String str) {
        this.typeDetail = str;
    }

    public final void setVideoGuideMall(String str) {
        this.videoGuideMall = str;
    }

    public final void setVideoPlayTime(int i) {
        this.videoPlayTime = i;
    }
}
