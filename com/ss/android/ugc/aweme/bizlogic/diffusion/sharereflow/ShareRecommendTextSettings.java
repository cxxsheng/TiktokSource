package com.ss.android.ugc.aweme.bizlogic.diffusion.sharereflow;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("afd_share_recommend_text_config")
/* loaded from: classes49.dex */
public final class ShareRecommendTextSettings {

    @Group(isDefault = true, value = "Default")
    public static final ShareRecommendTextConfig LIZ = new ShareRecommendTextConfig(null, null, null, null, null, null);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS350S0000000_52.get$arr$(318));

    public static final class ShareRecommendTextConfig {

        @SerializedName("switch_subTitle")
        public final String switchSubTitle;

        @SerializedName("switch_title")
        public final String switchTitle;

        @SerializedName("tips_content_share")
        public final String tipsContentShare;

        @SerializedName("tips_content_reflow")
        public final String tipsContentShareFrom;

        @SerializedName("tips_highlight_share")
        public final String tipsHighlightShare;

        @SerializedName("tips_highlight_reflow")
        public final String tipsHighlightShare_from;

        public final ShareRecommendTextConfig copy(String str, String str2, String str3, String str4, String str5, String str6) {
            return new ShareRecommendTextConfig(str, str2, str3, str4, str5, str6);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ShareRecommendTextConfig)) {
                return false;
            }
            ShareRecommendTextConfig shareRecommendTextConfig = (ShareRecommendTextConfig) obj;
            return Intrinsics.areEqual(this.switchSubTitle, shareRecommendTextConfig.switchSubTitle) && Intrinsics.areEqual(this.switchTitle, shareRecommendTextConfig.switchTitle) && Intrinsics.areEqual(this.tipsContentShare, shareRecommendTextConfig.tipsContentShare) && Intrinsics.areEqual(this.tipsHighlightShare, shareRecommendTextConfig.tipsHighlightShare) && Intrinsics.areEqual(this.tipsContentShareFrom, shareRecommendTextConfig.tipsContentShareFrom) && Intrinsics.areEqual(this.tipsHighlightShare_from, shareRecommendTextConfig.tipsHighlightShare_from);
        }

        public int hashCode() {
            String str = this.switchSubTitle;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.switchTitle;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.tipsContentShare;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.tipsHighlightShare;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.tipsContentShareFrom;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.tipsHighlightShare_from;
            return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ShareRecommendTextConfig(switchSubTitle=");
            sb.append(this.switchSubTitle);
            sb.append(", switchTitle=");
            sb.append(this.switchTitle);
            sb.append(", tipsContentShare=");
            sb.append(this.tipsContentShare);
            sb.append(", tipsHighlightShare=");
            sb.append(this.tipsHighlightShare);
            sb.append(", tipsContentShareFrom=");
            sb.append(this.tipsContentShareFrom);
            sb.append(", tipsHighlightShare_from=");
            sb.append(this.tipsHighlightShare_from);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getSwitchSubTitle() {
            return this.switchSubTitle;
        }

        public final String getSwitchTitle() {
            return this.switchTitle;
        }

        public final String getTipsContentShare() {
            return this.tipsContentShare;
        }

        public final String getTipsContentShareFrom() {
            return this.tipsContentShareFrom;
        }

        public final String getTipsHighlightShare() {
            return this.tipsHighlightShare;
        }

        public final String getTipsHighlightShare_from() {
            return this.tipsHighlightShare_from;
        }

        public ShareRecommendTextConfig() {
            this(null, null, null, null, null, null);
        }

        public ShareRecommendTextConfig(String str, String str2, String str3, String str4, String str5, String str6) {
            this.switchSubTitle = str;
            this.switchTitle = str2;
            this.tipsContentShare = str3;
            this.tipsHighlightShare = str4;
            this.tipsContentShareFrom = str5;
            this.tipsHighlightShare_from = str6;
        }
    }

    public static ShareRecommendTextConfig LIZ() {
        return (ShareRecommendTextConfig) LIZIZ.getValue();
    }
}
