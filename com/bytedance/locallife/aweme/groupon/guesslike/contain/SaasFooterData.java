package com.bytedance.locallife.aweme.groupon.guesslike.contain;

import X.C962920b3X;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class SaasFooterData {

    @SerializedName("has_more")
    public final boolean hasMore;

    @SerializedName("loading_text")
    public final String loadingText;

    @SerializedName("next_pull_index")
    public final int nextPullIndex;

    @SerializedName("no_more_style")
    public final C962920b3X noMoreBottomBar;

    @SerializedName("no_more_text")
    public final String noMoreText;

    @SerializedName("pull_up_text")
    public final String pullUpText;

    public final SaasFooterData copy(String str, String str2, String str3, boolean z, int i, C962920b3X c962920b3X) {
        return new SaasFooterData(str, str2, str3, z, i, c962920b3X);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SaasFooterData)) {
            return false;
        }
        SaasFooterData saasFooterData = (SaasFooterData) obj;
        return Intrinsics.areEqual(this.pullUpText, saasFooterData.pullUpText) && Intrinsics.areEqual(this.loadingText, saasFooterData.loadingText) && Intrinsics.areEqual(this.noMoreText, saasFooterData.noMoreText) && this.hasMore == saasFooterData.hasMore && this.nextPullIndex == saasFooterData.nextPullIndex && Intrinsics.areEqual(this.noMoreBottomBar, saasFooterData.noMoreBottomBar);
    }

    public int hashCode() {
        String str = this.pullUpText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.loadingText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.noMoreText;
        int iHashCode3 = (((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + (this.hasMore ? 1231 : 1237)) * 31) + this.nextPullIndex) * 31;
        C962920b3X c962920b3X = this.noMoreBottomBar;
        return iHashCode3 + (c962920b3X != null ? c962920b3X.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SaasFooterData(pullUpText=");
        sb.append(this.pullUpText);
        sb.append(", loadingText=");
        sb.append(this.loadingText);
        sb.append(", noMoreText=");
        sb.append(this.noMoreText);
        sb.append(", hasMore=");
        sb.append(this.hasMore);
        sb.append(", nextPullIndex=");
        sb.append(this.nextPullIndex);
        sb.append(", noMoreBottomBar=");
        sb.append(this.noMoreBottomBar);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final String getLoadingText() {
        return this.loadingText;
    }

    public final int getNextPullIndex() {
        return this.nextPullIndex;
    }

    public final C962920b3X getNoMoreBottomBar() {
        return this.noMoreBottomBar;
    }

    public final String getNoMoreText() {
        return this.noMoreText;
    }

    public final String getPullUpText() {
        return this.pullUpText;
    }

    public SaasFooterData() {
        this(null, null, null, false, 0, null);
    }

    public SaasFooterData(String str, String str2, String str3, boolean z, int i, C962920b3X c962920b3X) {
        this.pullUpText = str;
        this.loadingText = str2;
        this.noMoreText = str3;
        this.hasMore = z;
        this.nextPullIndex = i;
        this.noMoreBottomBar = c962920b3X;
    }
}
