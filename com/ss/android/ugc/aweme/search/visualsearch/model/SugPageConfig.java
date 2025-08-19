package com.ss.android.ugc.aweme.search.visualsearch.model;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SugPageConfig implements Serializable {
    public final boolean hideAfterInput;
    public final List<SuggestWord> recommendWords;
    public final boolean requestOnce;
    public final boolean useNetworkRequest;

    public final SugPageConfig copy(List<SuggestWord> list, boolean z, boolean z2, boolean z3) {
        return new SugPageConfig(list, z, z2, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SugPageConfig)) {
            return false;
        }
        SugPageConfig sugPageConfig = (SugPageConfig) obj;
        return Intrinsics.areEqual(this.recommendWords, sugPageConfig.recommendWords) && this.useNetworkRequest == sugPageConfig.useNetworkRequest && this.requestOnce == sugPageConfig.requestOnce && this.hideAfterInput == sugPageConfig.hideAfterInput;
    }

    public int hashCode() {
        List<SuggestWord> list = this.recommendWords;
        return ((((((list == null ? 0 : list.hashCode()) * 31) + (this.useNetworkRequest ? 1231 : 1237)) * 31) + (this.requestOnce ? 1231 : 1237)) * 31) + (this.hideAfterInput ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SugPageConfig(recommendWords=");
        sb.append(this.recommendWords);
        sb.append(", useNetworkRequest=");
        sb.append(this.useNetworkRequest);
        sb.append(", requestOnce=");
        sb.append(this.requestOnce);
        sb.append(", hideAfterInput=");
        sb.append(this.hideAfterInput);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getHideAfterInput() {
        return this.hideAfterInput;
    }

    public final List<SuggestWord> getRecommendWords() {
        return this.recommendWords;
    }

    public final boolean getRequestOnce() {
        return this.requestOnce;
    }

    public final boolean getUseNetworkRequest() {
        return this.useNetworkRequest;
    }

    public SugPageConfig() {
        this(null, false, true, true);
    }

    public SugPageConfig(List<SuggestWord> list, boolean z, boolean z2, boolean z3) {
        this.recommendWords = list;
        this.useNetworkRequest = z;
        this.requestOnce = z2;
        this.hideAfterInput = z3;
    }
}
