package com.ss.android.ugc.aweme.discover.model.suggest;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes20.dex */
public final class SugExtraInfo implements Serializable {
    public static final Companion Companion = new Companion();

    @SerializedName("can_use_long_tag")
    public final boolean canUseLongTag;

    @SerializedName("client_server_extra")
    public final String clientServerExtra;

    @SerializedName("tag_icon")
    public UrlModel dynamicIcon;

    @SerializedName("tag_icon_long")
    public UrlModel dynamicIconLong;

    @SerializedName("ecom_search_slice_data")
    public EcSearchSliceBffData ecSearchSliceBffData;

    @SerializedName("ecom_intervene_query_spread_ids")
    public ArrayList<String> ecomInterveneQuerySpreadIds;

    @SerializedName("ecom_product_sug")
    public final Integer ecomProductSug;

    @SerializedName("ecom_search_lynx_data")
    public EcomSearchLynxData ecomSearchLynxData;

    @SerializedName("ecommerce_sug_type")
    public final Integer ecommerceSugType;

    @SerializedName("entry_type")
    public final EntryType entryType;

    @SerializedName("exper_query_tag")
    public final String experQueryTag;

    @SerializedName("feeds_icon_text")
    public String feedsIconText;

    @SerializedName("guide_image")
    public final UrlModel guideImage;

    @SerializedName("sug_tag_icon_info")
    public UrlModel hotIcon;

    @SerializedName("icon_desc")
    public final String iconDesc;

    @SerializedName("icon_text")
    public final SugIconText iconText;

    @SerializedName("poi_id")
    public final String poiId;

    @SerializedName("poi_location_recall_log_id")
    public final String poiLocationRecallLogId;

    @SerializedName("query_tab")
    public final String queryTab;

    @SerializedName("query_tab_exp")
    public final String queryTabExp;

    @SerializedName("rich_sug_header_img")
    public final String richSugHeaderImg;

    @SerializedName("rich_sug_header_type")
    public final String richSugHeaderType;

    @SerializedName("rich_sug_id")
    public final String richSugId;

    @SerializedName("rich_poi_info")
    public final RichSugInfo richSugInfo;

    @SerializedName("rich_sug_router")
    public final String richSugRouter;

    @SerializedName("rich_sug_style")
    public final String richSugStyle;

    @SerializedName("rich_sug_sub_title")
    public final String richSugSubTitle;

    @SerializedName("rich_sug_title")
    public final String richSugTitle;

    @SerializedName("robot_link")
    public final String robotLink;

    @SerializedName("safe_image")
    public final UrlModel safeImage;

    @SerializedName("sale_type")
    public final String saleType;

    @SerializedName("special_type")
    public final String specialType;

    @SerializedName("tab_order")
    public final SugTabOrder sugTabOrder;

    @SerializedName("tag_text")
    public final String tagText;

    @SerializedName("tag_type")
    public final String tagType;

    @SerializedName("tail_type")
    public final String tailType;

    @SerializedName("target_tab")
    public final String targetTab;

    @SerializedName("target_tab_info")
    public final String targetTabInfo;

    @SerializedName("target_tab_type")
    public final String targetTabType;
    public Map<String, String> trackerExtra;

    @SerializedName("suggest_tracker_extra")
    public String trackerExtraRaw;

    @SerializedName("is_rich_sug")
    public String _isRichSug = "";

    @SerializedName("rich_sug_type")
    public String _richSugType = "";

    @SerializedName("search_params")
    public String searchParams = "";

    @SerializedName("schema_client_engine_extra")
    public String schemaClientEngineExtra = "";

    @SerializedName("rich_sug_avatar_uri")
    public String richSugAvatarUri = "";

    @SerializedName("rich_sug_nickname")
    public String richSugNickname = "";

    @SerializedName("account_cert_info")
    public String accountCertInfo = "";

    @SerializedName("rich_sug_match_type")
    public String richSugMatchType = "";

    @SerializedName("rich_sug_remarkname")
    public String richSugRemarkName = "";

    @SerializedName("rich_sug_short_id")
    public String richSugShortId = "";

    @SerializedName("rich_sug_cert_name")
    public String richSugCertName = "";

    @SerializedName("rich_sug_relation_type")
    public String relationType = "";

    @SerializedName("rich_sug_user_id")
    public String richSugUid = "";

    @SerializedName("rich_sug_sec_uid")
    public String richSugSecUid = "";

    @SerializedName("rich_sug_user_type")
    public String _richSugUserType = "";

    public static final class Companion {
    }

    public final String getAccountCertInfo() {
        return this.accountCertInfo;
    }

    public final boolean getCanUseLongTag() {
        return this.canUseLongTag;
    }

    public final String getClientServerExtra() {
        return this.clientServerExtra;
    }

    public final UrlModel getDynamicIcon() {
        return this.dynamicIcon;
    }

    public final UrlModel getDynamicIconLong() {
        return this.dynamicIconLong;
    }

    public final EcSearchSliceBffData getEcSearchSliceBffData() {
        return this.ecSearchSliceBffData;
    }

    public final ArrayList<String> getEcomInterveneQuerySpreadIds() {
        return this.ecomInterveneQuerySpreadIds;
    }

    public final Integer getEcomProductSug() {
        return this.ecomProductSug;
    }

    public final EcomSearchLynxData getEcomSearchLynxData() {
        return this.ecomSearchLynxData;
    }

    public final Integer getEcommerceSugType() {
        return this.ecommerceSugType;
    }

    public final EntryType getEntryType() {
        return this.entryType;
    }

    public final String getExperQueryTag() {
        return this.experQueryTag;
    }

    public final String getFeedsIconText() {
        return this.feedsIconText;
    }

    public final UrlModel getGuideImage() {
        return this.guideImage;
    }

    public final UrlModel getHotIcon() {
        return this.hotIcon;
    }

    public final String getIconDesc() {
        return this.iconDesc;
    }

    public final SugIconText getIconText() {
        return this.iconText;
    }

    public final String getPoiId() {
        return this.poiId;
    }

    public final String getPoiLocationRecallLogId() {
        return this.poiLocationRecallLogId;
    }

    public final String getQueryTab() {
        return this.queryTab;
    }

    public final String getQueryTabExp() {
        return this.queryTabExp;
    }

    public final String getRelationType() {
        return this.relationType;
    }

    public final String getRichSugAvatarUri() {
        return this.richSugAvatarUri;
    }

    public final String getRichSugCertName() {
        return this.richSugCertName;
    }

    public final String getRichSugHeaderImg() {
        return this.richSugHeaderImg;
    }

    public final String getRichSugHeaderType() {
        return this.richSugHeaderType;
    }

    public final String getRichSugId() {
        return this.richSugId;
    }

    public final RichSugInfo getRichSugInfo() {
        return this.richSugInfo;
    }

    public final String getRichSugMatchType() {
        return this.richSugMatchType;
    }

    public final String getRichSugNickname() {
        return this.richSugNickname;
    }

    public final String getRichSugRemarkName() {
        return this.richSugRemarkName;
    }

    public final String getRichSugRouter() {
        return this.richSugRouter;
    }

    public final String getRichSugSecUid() {
        return this.richSugSecUid;
    }

    public final String getRichSugShortId() {
        return this.richSugShortId;
    }

    public final String getRichSugStyle() {
        return this.richSugStyle;
    }

    public final String getRichSugSubTitle() {
        return this.richSugSubTitle;
    }

    public final String getRichSugTitle() {
        return this.richSugTitle;
    }

    public final String getRichSugUid() {
        return this.richSugUid;
    }

    public final String getRobotLink() {
        return this.robotLink;
    }

    public final UrlModel getSafeImage() {
        return this.safeImage;
    }

    public final String getSaleType() {
        return this.saleType;
    }

    public final String getSchemaClientEngineExtra() {
        return this.schemaClientEngineExtra;
    }

    public final String getSearchParams() {
        return this.searchParams;
    }

    public final String getSpecialType() {
        return this.specialType;
    }

    public final SugTabOrder getSugTabOrder() {
        return this.sugTabOrder;
    }

    public final String getTagText() {
        return this.tagText;
    }

    public final String getTagType() {
        return this.tagType;
    }

    public final String getTailType() {
        return this.tailType;
    }

    public final String getTargetTab() {
        return this.targetTab;
    }

    public final String getTargetTabInfo() {
        return this.targetTabInfo;
    }

    public final String getTargetTabType() {
        return this.targetTabType;
    }

    public final int getRichSugUserType() {
        Integer intOrNull;
        String str = this._richSugUserType;
        if (str != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
            return intOrNull.intValue();
        }
        return -1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final int getMatchType() {
        String str = this.richSugMatchType;
        if (str != null) {
            switch (str.hashCode()) {
                case 48:
                    str.equals("0");
                    return 0;
                case 49:
                    if (str.equals(ProfileManager.VERSION)) {
                        return 1;
                    }
                    break;
                case 50:
                    if (str.equals("2")) {
                        return 2;
                    }
                    break;
            }
        }
        return 0;
    }

    public final int getRichSugType() {
        String str = this.richSugStyle;
        if (str != null && str.length() != 0) {
            String str2 = this.richSugHeaderType;
            if (Intrinsics.areEqual(str2, "icon")) {
                return 4;
            }
            if (Intrinsics.areEqual(str2, "avatar")) {
                return 3;
            }
            return 0;
        }
        String str3 = this._richSugType;
        if (Intrinsics.areEqual(str3, ProfileManager.VERSION)) {
            return 1;
        }
        if (Intrinsics.areEqual(str3, "2")) {
            return 2;
        }
        return 0;
    }

    public final Map<String, String> getTrackerExtra() {
        if (this.trackerExtra == null && LoaderUtil.INSTANCE.isNotNullOrEmpty(this.trackerExtraRaw)) {
            Map<String, String> linkedHashMap = (Map) GsonProtectorUtils.fromJson(GsonUtil.getGson(), this.trackerExtraRaw, new TypeToken<Map<String, String>>() { // from class: com.ss.android.ugc.aweme.discover.model.suggest.SugExtraInfo$trackerExtra$1
            }.getType());
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap<>();
            }
            this.trackerExtra = linkedHashMap;
        }
        return this.trackerExtra;
    }

    public final void setAccountCertInfo(String str) {
        this.accountCertInfo = str;
    }

    public final void setDynamicIcon(UrlModel urlModel) {
        this.dynamicIcon = urlModel;
    }

    public final void setDynamicIconLong(UrlModel urlModel) {
        this.dynamicIconLong = urlModel;
    }

    public final void setEcSearchSliceBffData(EcSearchSliceBffData ecSearchSliceBffData) {
        this.ecSearchSliceBffData = ecSearchSliceBffData;
    }

    public final void setEcomInterveneQuerySpreadIds(ArrayList<String> arrayList) {
        this.ecomInterveneQuerySpreadIds = arrayList;
    }

    public final void setEcomSearchLynxData(EcomSearchLynxData ecomSearchLynxData) {
        this.ecomSearchLynxData = ecomSearchLynxData;
    }

    public final void setFeedsIconText(String str) {
        this.feedsIconText = str;
    }

    public final void setHotIcon(UrlModel urlModel) {
        this.hotIcon = urlModel;
    }

    public final void setRelationType(String str) {
        this.relationType = str;
    }

    public final void setRichSugAvatarUri(String str) {
        this.richSugAvatarUri = str;
    }

    public final void setRichSugCertName(String str) {
        this.richSugCertName = str;
    }

    public final void setRichSugMatchType(String str) {
        this.richSugMatchType = str;
    }

    public final void setRichSugNickname(String str) {
        this.richSugNickname = str;
    }

    public final void setRichSugRemarkName(String str) {
        this.richSugRemarkName = str;
    }

    public final void setRichSugSecUid(String str) {
        this.richSugSecUid = str;
    }

    public final void setRichSugShortId(String str) {
        this.richSugShortId = str;
    }

    public final void setRichSugUid(String str) {
        this.richSugUid = str;
    }

    public final void setSchemaClientEngineExtra(String str) {
        this.schemaClientEngineExtra = str;
    }

    public final void setSearchParams(String str) {
        this.searchParams = str;
    }

    public final void setTrackerExtra(Map<String, String> map) {
        this.trackerExtra = map;
    }
}
