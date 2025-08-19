package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes20.dex */
public final class AiStreamCommandArgs {

    @SerializedName("cmd_wait_count")
    public Integer cmdWaitCount;

    @SerializedName("cmd_wait_id")
    public String cmdWaitId;
    public String id;

    @SerializedName("is_ai_search_loading_card")
    public Boolean isAiSearchLoadingCard;

    @SerializedName("is_first_card_data")
    public Boolean isFirstCardData;

    @SerializedName("is_not_stats_text_card")
    public Boolean isNotStatsTextCard;
    public String key;

    @SerializedName("next_key")
    public String nextKey;

    @SerializedName("not_merge_to_ai_search_monitor")
    public boolean noMergeToAiSearchMonitor;

    @SerializedName("parent_id")
    public String parentId;

    @SerializedName("rank")
    public Integer rank;

    @SerializedName("render_next_after_finished")
    public Boolean renderNextAfterFinished;

    @SerializedName("replace_id")
    public String replaceId;

    public final Integer getCmdWaitCount() {
        return this.cmdWaitCount;
    }

    public final String getCmdWaitId() {
        return this.cmdWaitId;
    }

    public final String getId() {
        return this.id;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getNextKey() {
        return this.nextKey;
    }

    public final boolean getNoMergeToAiSearchMonitor() {
        return this.noMergeToAiSearchMonitor;
    }

    public final String getParentId() {
        return this.parentId;
    }

    public final Integer getRank() {
        return this.rank;
    }

    public final Boolean getRenderNextAfterFinished() {
        return this.renderNextAfterFinished;
    }

    public final String getReplaceId() {
        return this.replaceId;
    }

    public final Boolean isAiSearchLoadingCard() {
        return this.isAiSearchLoadingCard;
    }

    public final Boolean isFirstCardData() {
        return this.isFirstCardData;
    }

    public final Boolean isNotStatsTextCard() {
        return this.isNotStatsTextCard;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AiStreamCommandArgs(id=");
        sb.append(this.id);
        sb.append(", parentId=");
        sb.append(this.parentId);
        sb.append(", renderNextAfterFinished=");
        sb.append(this.renderNextAfterFinished);
        sb.append(", key=");
        sb.append(this.key);
        sb.append(", nextKey=");
        sb.append(this.nextKey);
        sb.append(" cmdWaitId=");
        sb.append(this.cmdWaitId);
        sb.append("), rank=");
        sb.append(this.rank);
        sb.append(" isFirstCardData=");
        sb.append(this.isFirstCardData);
        return StringBuilderCache.release(sb);
    }

    public final void setAiSearchLoadingCard(Boolean bool) {
        this.isAiSearchLoadingCard = bool;
    }

    public final void setCmdWaitCount(Integer num) {
        this.cmdWaitCount = num;
    }

    public final void setCmdWaitId(String str) {
        this.cmdWaitId = str;
    }

    public final void setFirstCardData(Boolean bool) {
        this.isFirstCardData = bool;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setKey(String str) {
        this.key = str;
    }

    public final void setNextKey(String str) {
        this.nextKey = str;
    }

    public final void setNoMergeToAiSearchMonitor(boolean z) {
        this.noMergeToAiSearchMonitor = z;
    }

    public final void setNotStatsTextCard(Boolean bool) {
        this.isNotStatsTextCard = bool;
    }

    public final void setParentId(String str) {
        this.parentId = str;
    }

    public final void setRank(Integer num) {
        this.rank = num;
    }

    public final void setRenderNextAfterFinished(Boolean bool) {
        this.renderNextAfterFinished = bool;
    }

    public final void setReplaceId(String str) {
        this.replaceId = str;
    }
}
