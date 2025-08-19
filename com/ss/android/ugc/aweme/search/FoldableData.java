package com.ss.android.ugc.aweme.search;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class FoldableData implements Serializable {

    @SerializedName("deep_re_answer_height")
    public Integer deepReAnswerHeight;

    @SerializedName("fold_button_expand_text")
    public String foldButtonExpandText;

    @SerializedName("fold_button_text")
    public String foldButtonText;

    @SerializedName("fold_height")
    public int foldHeight;

    @SerializedName("init_height")
    public int initHeight;

    @SerializedName("re_answer_height")
    public Integer reAnswerHeight;

    @SerializedName("scroll_threshold")
    public int scrollThreshold;
    public String searchId;

    @SerializedName("is_fold")
    public boolean isFold = true;

    @SerializedName("is_scroll_pause")
    public boolean isScrollPause = true;

    @SerializedName("expand_count")
    public int expandCount = 2;

    @SerializedName("expand_height")
    public int expandHeight = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;

    @SerializedName("fold_button_style_info")
    public FoldButtonStyleInfo foldButtonStyleInfo = new FoldButtonStyleInfo();

    @SerializedName("expand_if_last_card_fold")
    public boolean expandIfLastCardFold = true;

    public final Integer getDeepReAnswerHeight() {
        return this.deepReAnswerHeight;
    }

    public final int getExpandCount() {
        return this.expandCount;
    }

    public final int getExpandHeight() {
        return this.expandHeight;
    }

    public final boolean getExpandIfLastCardFold() {
        return this.expandIfLastCardFold;
    }

    public final String getFoldButtonExpandText() {
        return this.foldButtonExpandText;
    }

    public final FoldButtonStyleInfo getFoldButtonStyleInfo() {
        return this.foldButtonStyleInfo;
    }

    public final String getFoldButtonText() {
        return this.foldButtonText;
    }

    public final int getFoldHeight() {
        return this.foldHeight;
    }

    public final int getInitHeight() {
        return this.initHeight;
    }

    public final Integer getReAnswerHeight() {
        return this.reAnswerHeight;
    }

    public final int getScrollThreshold() {
        return this.scrollThreshold;
    }

    public final String getSearchId() {
        return this.searchId;
    }

    public final boolean isFold() {
        return this.isFold;
    }

    public final boolean isScrollPause() {
        return this.isScrollPause;
    }

    public final void setDeepReAnswerHeight(Integer num) {
        this.deepReAnswerHeight = num;
    }

    public final void setExpandCount(int i) {
        this.expandCount = i;
    }

    public final void setExpandHeight(int i) {
        this.expandHeight = i;
    }

    public final void setExpandIfLastCardFold(boolean z) {
        this.expandIfLastCardFold = z;
    }

    public final void setFold(boolean z) {
        this.isFold = z;
    }

    public final void setFoldButtonExpandText(String str) {
        this.foldButtonExpandText = str;
    }

    public final void setFoldButtonStyleInfo(FoldButtonStyleInfo foldButtonStyleInfo) {
        this.foldButtonStyleInfo = foldButtonStyleInfo;
    }

    public final void setFoldButtonText(String str) {
        this.foldButtonText = str;
    }

    public final void setFoldHeight(int i) {
        this.foldHeight = i;
    }

    public final void setInitHeight(int i) {
        this.initHeight = i;
    }

    public final void setReAnswerHeight(Integer num) {
        this.reAnswerHeight = num;
    }

    public final void setScrollPause(boolean z) {
        this.isScrollPause = z;
    }

    public final void setScrollThreshold(int i) {
        this.scrollThreshold = i;
    }

    public final void setSearchId(String str) {
        this.searchId = str;
    }
}
