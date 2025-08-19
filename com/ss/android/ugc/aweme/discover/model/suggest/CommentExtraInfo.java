package com.ss.android.ugc.aweme.discover.model.suggest;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.io.Serializable;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class CommentExtraInfo implements Serializable {

    @SerializedName("offset")
    public final String _iconOffset;

    @SerializedName("aweme_live_status")
    public String awemeLiveStatus;

    @SerializedName("display")
    public boolean display;

    @SerializedName("ecom_cover_image_url")
    public String ecomCoverImageUrl;

    @SerializedName("ecom_search_result_product_id")
    public String ecomSearchResultProductId;

    @SerializedName("highlight")
    public String highlight;

    @SerializedName("icon_desc")
    public String iconDesc;

    @SerializedName("icon_height")
    public String iconHeight;

    @SerializedName("icon_is_dynamic")
    public String iconIsDynamic;
    public int iconOffset;

    @SerializedName("feeds_icon_text")
    public String iconText;

    @SerializedName("icon_url")
    public String iconUrl;

    @SerializedName("icon_width")
    public String iconWidth;

    @SerializedName("qrec_for_search")
    public String qrecForSearch;

    @SerializedName("recommend_reason")
    public String recommendReason;

    @SerializedName("rel_info")
    public String relInfo;

    @SerializedName("related_words_type")
    public String relatedWordsType;

    @SerializedName("sar_from")
    public String sarFrom;

    @SerializedName("search_pass_params_struct")
    public String searchPassParamsStruct;

    @SerializedName("special_type")
    public String specialType;

    @SerializedName("tag_icon")
    public String tagIcon;

    @SerializedName("tag_type")
    public String tagType;

    @SerializedName("word_prefix")
    public String wordPrefix;

    @SerializedName("not_insert_guess_word")
    public String notInsertGuessWord = "";

    @SerializedName("real_search_word")
    public String realSearchWord = "";

    @SerializedName("toast_info")
    public String toastInfo = "";

    public final String getAwemeLiveStatus() {
        return this.awemeLiveStatus;
    }

    public final boolean getDisplay() {
        return this.display;
    }

    public final String getEcomCoverImageUrl() {
        return this.ecomCoverImageUrl;
    }

    public final String getEcomSearchResultProductId() {
        return this.ecomSearchResultProductId;
    }

    public final String getHighlight() {
        return this.highlight;
    }

    public final String getIconDesc() {
        return this.iconDesc;
    }

    public final String getIconHeight() {
        return this.iconHeight;
    }

    public final String getIconIsDynamic() {
        return this.iconIsDynamic;
    }

    public final String getIconText() {
        return this.iconText;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final String getIconWidth() {
        return this.iconWidth;
    }

    public final String getNotInsertGuessWord() {
        return this.notInsertGuessWord;
    }

    public final String getQrecForSearch() {
        return this.qrecForSearch;
    }

    public final String getRealSearchWord() {
        return this.realSearchWord;
    }

    public final String getRecommendReason() {
        return this.recommendReason;
    }

    public final String getRelInfo() {
        return this.relInfo;
    }

    public final String getRelatedWordsType() {
        return this.relatedWordsType;
    }

    public final String getSarFrom() {
        return this.sarFrom;
    }

    public final String getSearchPassParamsStruct() {
        return this.searchPassParamsStruct;
    }

    public final String getSpecialType() {
        return this.specialType;
    }

    public final String getTagIcon() {
        return this.tagIcon;
    }

    public final String getTagType() {
        return this.tagType;
    }

    public final String getToastInfo() {
        return this.toastInfo;
    }

    public final String getWordPrefix() {
        return this.wordPrefix;
    }

    public final int getIconOffset() {
        Integer intOrNull;
        String str = this._iconOffset;
        if (str != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
            return intOrNull.intValue();
        }
        return 0;
    }

    public final CommentExtraInfo copyForStore() throws JSONException {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        CommentExtraInfo commentExtraInfo = new CommentExtraInfo();
        commentExtraInfo.display = this.display;
        commentExtraInfo.highlight = this.highlight;
        commentExtraInfo.relInfo = this.relInfo;
        commentExtraInfo.qrecForSearch = this.qrecForSearch;
        commentExtraInfo.relatedWordsType = this.relatedWordsType;
        commentExtraInfo.sarFrom = this.sarFrom;
        commentExtraInfo.recommendReason = this.recommendReason;
        commentExtraInfo.ecomSearchResultProductId = this.ecomSearchResultProductId;
        commentExtraInfo.ecomCoverImageUrl = this.ecomCoverImageUrl;
        commentExtraInfo.awemeLiveStatus = this.awemeLiveStatus;
        commentExtraInfo.wordPrefix = this.wordPrefix;
        commentExtraInfo.iconOffset = getIconOffset();
        commentExtraInfo.notInsertGuessWord = this.notInsertGuessWord;
        commentExtraInfo.realSearchWord = this.realSearchWord;
        commentExtraInfo.toastInfo = this.toastInfo;
        if (StringExtKt.isNotNullOrEmpty(this.searchPassParamsStruct)) {
            String str = this.searchPassParamsStruct;
            try {
                JSONArray jSONArray = new JSONArray(str);
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    Object obj = jSONArray.get(i);
                    if ((obj instanceof JSONObject) && (jSONObject = (JSONObject) obj) != null && (jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "pass_params_content")) != null) {
                        jSONObject2.remove("params_to_engine");
                    }
                }
                commentExtraInfo.searchPassParamsStruct = String.valueOf(str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mo.suggest.CommentExtraInfo", "copyForStore", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e, O.C("clearTimeSensitiveInfo searchPassParamsStruct", str));
            }
        }
        commentExtraInfo.tagType = this.tagType;
        return commentExtraInfo;
    }

    public final void setAwemeLiveStatus(String str) {
        this.awemeLiveStatus = str;
    }

    public final void setDisplay(boolean z) {
        this.display = z;
    }

    public final void setEcomCoverImageUrl(String str) {
        this.ecomCoverImageUrl = str;
    }

    public final void setEcomSearchResultProductId(String str) {
        this.ecomSearchResultProductId = str;
    }

    public final void setHighlight(String str) {
        this.highlight = str;
    }

    public final void setIconDesc(String str) {
        this.iconDesc = str;
    }

    public final void setIconHeight(String str) {
        this.iconHeight = str;
    }

    public final void setIconIsDynamic(String str) {
        this.iconIsDynamic = str;
    }

    public final void setIconOffset(int i) {
        this.iconOffset = i;
    }

    public final void setIconText(String str) {
        this.iconText = str;
    }

    public final void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public final void setIconWidth(String str) {
        this.iconWidth = str;
    }

    public final void setNotInsertGuessWord(String str) {
        this.notInsertGuessWord = str;
    }

    public final void setQrecForSearch(String str) {
        this.qrecForSearch = str;
    }

    public final void setRealSearchWord(String str) {
        this.realSearchWord = str;
    }

    public final void setRecommendReason(String str) {
        this.recommendReason = str;
    }

    public final void setRelInfo(String str) {
        this.relInfo = str;
    }

    public final void setRelatedWordsType(String str) {
        this.relatedWordsType = str;
    }

    public final void setSarFrom(String str) {
        this.sarFrom = str;
    }

    public final void setSearchPassParamsStruct(String str) {
        this.searchPassParamsStruct = str;
    }

    public final void setSpecialType(String str) {
        this.specialType = str;
    }

    public final void setTagIcon(String str) {
        this.tagIcon = str;
    }

    public final void setTagType(String str) {
        this.tagType = str;
    }

    public final void setToastInfo(String str) {
        this.toastInfo = str;
    }

    public final void setWordPrefix(String str) {
        this.wordPrefix = str;
    }
}
