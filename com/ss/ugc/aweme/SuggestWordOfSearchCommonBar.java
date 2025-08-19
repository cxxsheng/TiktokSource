package com.ss.ugc.aweme;

import X.InterfaceC20352514dc;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class SuggestWordOfSearchCommonBar implements Serializable, InterfaceC20352514dc {

    @SerializedName("bar_type")
    public int barType;

    @SerializedName("extra_info")
    public SuggestWordOfSearchCommonBarExtraInfo extraInfo;

    @SerializedName("ui_info")
    public UiInfoOfCommonSearchBar uiInfo;

    @SerializedName("words")
    public List<SuggestOneWordOfSearchCommonBar> words;

    public final SuggestWordOfSearchCommonBar copy(List<SuggestOneWordOfSearchCommonBar> list, int i, UiInfoOfCommonSearchBar uiInfoOfCommonSearchBar, SuggestWordOfSearchCommonBarExtraInfo suggestWordOfSearchCommonBarExtraInfo) {
        return new SuggestWordOfSearchCommonBar(list, i, uiInfoOfCommonSearchBar, suggestWordOfSearchCommonBarExtraInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SuggestWordOfSearchCommonBar)) {
            return false;
        }
        SuggestWordOfSearchCommonBar suggestWordOfSearchCommonBar = (SuggestWordOfSearchCommonBar) obj;
        return Intrinsics.areEqual(this.words, suggestWordOfSearchCommonBar.words) && this.barType == suggestWordOfSearchCommonBar.barType && Intrinsics.areEqual(this.uiInfo, suggestWordOfSearchCommonBar.uiInfo) && Intrinsics.areEqual(this.extraInfo, suggestWordOfSearchCommonBar.extraInfo);
    }

    public int hashCode() {
        List<SuggestOneWordOfSearchCommonBar> list = this.words;
        int iHashCode = (((list == null ? 0 : list.hashCode()) * 31) + this.barType) * 31;
        UiInfoOfCommonSearchBar uiInfoOfCommonSearchBar = this.uiInfo;
        int iHashCode2 = (iHashCode + (uiInfoOfCommonSearchBar == null ? 0 : uiInfoOfCommonSearchBar.hashCode())) * 31;
        SuggestWordOfSearchCommonBarExtraInfo suggestWordOfSearchCommonBarExtraInfo = this.extraInfo;
        return iHashCode2 + (suggestWordOfSearchCommonBarExtraInfo != null ? suggestWordOfSearchCommonBarExtraInfo.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SuggestWordOfSearchCommonBar(words=");
        sb.append(this.words);
        sb.append(", barType=");
        sb.append(this.barType);
        sb.append(", uiInfo=");
        sb.append(this.uiInfo);
        sb.append(", extraInfo=");
        sb.append(this.extraInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getBarType() {
        return this.barType;
    }

    public final SuggestWordOfSearchCommonBarExtraInfo getExtraInfo() {
        return this.extraInfo;
    }

    public final UiInfoOfCommonSearchBar getUiInfo() {
        return this.uiInfo;
    }

    public final List<SuggestOneWordOfSearchCommonBar> getWords() {
        return this.words;
    }

    public SuggestWordOfSearchCommonBar() {
        this(null, 0, null, null);
    }

    public final boolean isCommerceBar() {
        if (this.barType == 2) {
            return true;
        }
        return false;
    }

    public final boolean isCommerceMultiBar() {
        if (this.barType == 3) {
            return true;
        }
        return false;
    }

    public final boolean isMarketingBar() {
        if (this.barType == 4) {
            return true;
        }
        return false;
    }

    public final void setBarType(int i) {
        this.barType = i;
    }

    public final void setExtraInfo(SuggestWordOfSearchCommonBarExtraInfo suggestWordOfSearchCommonBarExtraInfo) {
        this.extraInfo = suggestWordOfSearchCommonBarExtraInfo;
    }

    public final void setUiInfo(UiInfoOfCommonSearchBar uiInfoOfCommonSearchBar) {
        this.uiInfo = uiInfoOfCommonSearchBar;
    }

    public final void setWords(List<SuggestOneWordOfSearchCommonBar> list) {
        this.words = list;
    }

    public SuggestWordOfSearchCommonBar(List<SuggestOneWordOfSearchCommonBar> list, int i, UiInfoOfCommonSearchBar uiInfoOfCommonSearchBar, SuggestWordOfSearchCommonBarExtraInfo suggestWordOfSearchCommonBarExtraInfo) {
        this.words = list;
        this.barType = i;
        this.uiInfo = uiInfoOfCommonSearchBar;
        this.extraInfo = suggestWordOfSearchCommonBarExtraInfo;
    }
}
