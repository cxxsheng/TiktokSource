package com.ss.android.ugc.aweme.im.format.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class FormatChatExt implements Serializable {

    @SerializedName("format_click_time")
    public long formatClickTime;

    @SerializedName("format_id")
    public long formatId;

    @SerializedName("format_owner_uid")
    public long formatOwnerUid;

    @SerializedName("format_bot_id")
    public String formatBotId = "";

    @SerializedName("format_action_type")
    public String formatActionType = "";

    @SerializedName("format_previous_page")
    public String formatPreviousPage = "";

    @SerializedName("format_log_extra")
    public String formatLogExtra = "";

    @SerializedName("format_business_extra")
    public String formatBusinessExtra = "";

    @SerializedName("format_pop_up_keyboard")
    public String formatPopUpKeyboard = "";

    @SerializedName("format_sayhi_data")
    public String formatSayhiData = "";

    @SerializedName("format_search_id")
    public String formatSearchId = "";

    @SerializedName("format_search_result_id")
    public String formatSearchResultId = "";

    @SerializedName("format_group_id")
    public String formatGroupId = "";

    @SerializedName("format_cache_data")
    public String formatCacheData = "";

    @SerializedName("format_cache_key")
    public String formatCacheKey = "";

    @SerializedName("format_enter_from")
    public String formatEnterFrom = "";

    @SerializedName("format_enter_method")
    public String formatEnterMethod = "";

    @SerializedName("format_page_config")
    public String formatPageConfig = "";

    @SerializedName("format_item_from")
    public String formatItemFrom = "";

    public final String getFormatActionType() {
        return this.formatActionType;
    }

    public final String getFormatBotId() {
        return this.formatBotId;
    }

    public final String getFormatBusinessExtra() {
        return this.formatBusinessExtra;
    }

    public final String getFormatCacheData() {
        return this.formatCacheData;
    }

    public final String getFormatCacheKey() {
        return this.formatCacheKey;
    }

    public final long getFormatClickTime() {
        return this.formatClickTime;
    }

    public final String getFormatEnterFrom() {
        return this.formatEnterFrom;
    }

    public final String getFormatEnterMethod() {
        return this.formatEnterMethod;
    }

    public final String getFormatGroupId() {
        return this.formatGroupId;
    }

    public final long getFormatId() {
        return this.formatId;
    }

    public final String getFormatItemFrom() {
        return this.formatItemFrom;
    }

    public final String getFormatLogExtra() {
        return this.formatLogExtra;
    }

    public final long getFormatOwnerUid() {
        return this.formatOwnerUid;
    }

    public final String getFormatPageConfig() {
        return this.formatPageConfig;
    }

    public final String getFormatPopUpKeyboard() {
        return this.formatPopUpKeyboard;
    }

    public final String getFormatPreviousPage() {
        return this.formatPreviousPage;
    }

    public final String getFormatSayhiData() {
        return this.formatSayhiData;
    }

    public final String getFormatSearchId() {
        return this.formatSearchId;
    }

    public final String getFormatSearchResultId() {
        return this.formatSearchResultId;
    }

    public final void setFormatClickTime(long j) {
        this.formatClickTime = j;
    }

    public final void setFormatId(long j) {
        this.formatId = j;
    }

    public final void setFormatOwnerUid(long j) {
        this.formatOwnerUid = j;
    }

    public final void setFormatActionType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.formatActionType = str;
    }

    public final void setFormatBotId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.formatBotId = str;
    }

    public final void setFormatBusinessExtra(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.formatBusinessExtra = str;
    }

    public final void setFormatCacheData(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.formatCacheData = str;
    }

    public final void setFormatCacheKey(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.formatCacheKey = str;
    }

    public final void setFormatEnterFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.formatEnterFrom = str;
    }

    public final void setFormatEnterMethod(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.formatEnterMethod = str;
    }

    public final void setFormatGroupId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.formatGroupId = str;
    }

    public final void setFormatItemFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.formatItemFrom = str;
    }

    public final void setFormatLogExtra(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.formatLogExtra = str;
    }

    public final void setFormatPageConfig(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.formatPageConfig = str;
    }

    public final void setFormatPopUpKeyboard(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.formatPopUpKeyboard = str;
    }

    public final void setFormatPreviousPage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.formatPreviousPage = str;
    }

    public final void setFormatSayhiData(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.formatSayhiData = str;
    }

    public final void setFormatSearchId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.formatSearchId = str;
    }

    public final void setFormatSearchResultId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.formatSearchResultId = str;
    }
}
