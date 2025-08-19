package com.ss.android.ugc.aweme.bizlogic.diffusion.sharereflow;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@SettingsKey("afd_share_recommend_frequency_config")
/* loaded from: classes33.dex */
public final class ShareRecommendFrequency {

    @Group(isDefault = true, value = "Default")
    public static final ShareRecommendFrequencyConfig LIZ = new ShareRecommendFrequencyConfig(1, 1, 6);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(99));

    public static final class ShareRecommendFrequencyConfig {

        @SerializedName("reflow_count_limit")
        public final int reflowCountLimit;

        @SerializedName("share_count_limit")
        public final int shareCountLimit;

        @SerializedName("snack_bar_duration")
        public final int snackBarDuration;

        private Object[] getObjects() {
            return new Object[]{Integer.valueOf(this.shareCountLimit), Integer.valueOf(this.reflowCountLimit), Integer.valueOf(this.snackBarDuration)};
        }

        public final ShareRecommendFrequencyConfig copy(int i, int i2, int i3) {
            return new ShareRecommendFrequencyConfig(i, i2, i3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof ShareRecommendFrequencyConfig) {
                return CheckNpe.checkEqual(((ShareRecommendFrequencyConfig) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("ShareRecommendFrequency$ShareRecommendFrequencyConfig:%s,%s,%s", getObjects());
        }

        public final int getReflowCountLimit() {
            return this.reflowCountLimit;
        }

        public final int getShareCountLimit() {
            return this.shareCountLimit;
        }

        public final int getSnackBarDuration() {
            return this.snackBarDuration;
        }

        public ShareRecommendFrequencyConfig() {
            this(1, 1, 6);
        }

        public ShareRecommendFrequencyConfig(int i, int i2, int i3) {
            this.shareCountLimit = i;
            this.reflowCountLimit = i2;
            this.snackBarDuration = i3;
        }
    }
}
