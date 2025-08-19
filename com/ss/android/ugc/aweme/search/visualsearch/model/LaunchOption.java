package com.ss.android.ugc.aweme.search.visualsearch.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class LaunchOption implements Serializable {
    public final VisualTextPageState defaultPageState;
    public final boolean finishWhenSwitchSearchPage;
    public final String hint;
    public final BoxSuggestWord hintWord;
    public final UrlModel imageUrl;
    public final boolean isOCRMode;
    public final String query;
    public final boolean searchBarUseGradientColor;
    public final SearchType searchType;
    public final boolean showKeyboard;

    public final LaunchOption copy(String str, String str2, BoxSuggestWord boxSuggestWord, SearchType searchType, VisualTextPageState defaultPageState, boolean z, UrlModel urlModel, boolean z2, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(searchType, "searchType");
        Intrinsics.checkNotNullParameter(defaultPageState, "defaultPageState");
        return new LaunchOption(str, str2, boxSuggestWord, searchType, defaultPageState, z, urlModel, z2, z3, z4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LaunchOption)) {
            return false;
        }
        LaunchOption launchOption = (LaunchOption) obj;
        return Intrinsics.areEqual(this.query, launchOption.query) && Intrinsics.areEqual(this.hint, launchOption.hint) && Intrinsics.areEqual(this.hintWord, launchOption.hintWord) && this.searchType == launchOption.searchType && this.defaultPageState == launchOption.defaultPageState && this.showKeyboard == launchOption.showKeyboard && Intrinsics.areEqual(this.imageUrl, launchOption.imageUrl) && this.finishWhenSwitchSearchPage == launchOption.finishWhenSwitchSearchPage && this.searchBarUseGradientColor == launchOption.searchBarUseGradientColor && this.isOCRMode == launchOption.isOCRMode;
    }

    public int hashCode() {
        String str = this.query;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.hint;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        BoxSuggestWord boxSuggestWord = this.hintWord;
        int iHashCode3 = (((((((iHashCode2 + (boxSuggestWord == null ? 0 : boxSuggestWord.hashCode())) * 31) + this.searchType.hashCode()) * 31) + this.defaultPageState.hashCode()) * 31) + (this.showKeyboard ? 1231 : 1237)) * 31;
        UrlModel urlModel = this.imageUrl;
        return ((((((iHashCode3 + (urlModel != null ? urlModel.hashCode() : 0)) * 31) + (this.finishWhenSwitchSearchPage ? 1231 : 1237)) * 31) + (this.searchBarUseGradientColor ? 1231 : 1237)) * 31) + (this.isOCRMode ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LaunchOption(query=");
        sb.append(this.query);
        sb.append(", hint=");
        sb.append(this.hint);
        sb.append(", hintWord=");
        sb.append(this.hintWord);
        sb.append(", searchType=");
        sb.append(this.searchType);
        sb.append(", defaultPageState=");
        sb.append(this.defaultPageState);
        sb.append(", showKeyboard=");
        sb.append(this.showKeyboard);
        sb.append(", imageUrl=");
        sb.append(this.imageUrl);
        sb.append(", finishWhenSwitchSearchPage=");
        sb.append(this.finishWhenSwitchSearchPage);
        sb.append(", searchBarUseGradientColor=");
        sb.append(this.searchBarUseGradientColor);
        sb.append(", isOCRMode=");
        sb.append(this.isOCRMode);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final VisualTextPageState getDefaultPageState() {
        return this.defaultPageState;
    }

    public final boolean getFinishWhenSwitchSearchPage() {
        return this.finishWhenSwitchSearchPage;
    }

    public final String getHint() {
        return this.hint;
    }

    public final BoxSuggestWord getHintWord() {
        return this.hintWord;
    }

    public final UrlModel getImageUrl() {
        return this.imageUrl;
    }

    public final String getQuery() {
        return this.query;
    }

    public final boolean getSearchBarUseGradientColor() {
        return this.searchBarUseGradientColor;
    }

    public final SearchType getSearchType() {
        return this.searchType;
    }

    public final boolean getShowKeyboard() {
        return this.showKeyboard;
    }

    public final boolean isOCRMode() {
        return this.isOCRMode;
    }

    public LaunchOption() {
        this(null, null, null, SearchType.RETURN, VisualTextPageState.SUG, true, null, true, false, false);
    }

    public LaunchOption(String str, String str2, BoxSuggestWord boxSuggestWord, SearchType searchType, VisualTextPageState defaultPageState, boolean z, UrlModel urlModel, boolean z2, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(searchType, "searchType");
        Intrinsics.checkNotNullParameter(defaultPageState, "defaultPageState");
        this.query = str;
        this.hint = str2;
        this.hintWord = boxSuggestWord;
        this.searchType = searchType;
        this.defaultPageState = defaultPageState;
        this.showKeyboard = z;
        this.imageUrl = urlModel;
        this.finishWhenSwitchSearchPage = z2;
        this.searchBarUseGradientColor = z3;
        this.isOCRMode = z4;
    }
}
