package com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.animate;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.commerce.mall.homepage.bubble.MallTabBubbleCID;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("mall_sp_card_animate_config")
/* loaded from: classes45.dex */
public final class MallSpCardAnimateSetting {

    @Group(isDefault = true, value = "默认配置")
    public static final MallSpCardAnimateConfig LIZ = new MallSpCardAnimateConfig(604800000, MallTabBubbleCID.MALL_VOUCHER_BUBBLE.getCid(), "更多好物尽在抖音商城", 600, 600, 400);

    public static final class MallSpCardAnimateConfig {

        @SerializedName("dislike_animation_duration")
        public final long dislikeAnimationDuration;

        @SerializedName("dislike_animation_frequency_time")
        public final long dislikeAnimationFrequencyTime;

        @SerializedName("dislike_bubble_component_id")
        public final String dislikeBubbleComponentId;

        @SerializedName("dislike_bubble_text")
        public final String dislikeBubbleText;

        @SerializedName("enter_bottom_mall_animation_duration")
        public final long enterBottomMallAnimationDuration;

        @SerializedName("enter_top_mall_animation_duration")
        public final long enterTopMallAnimationDuration;

        private Object[] getObjects() {
            return new Object[]{Long.valueOf(this.dislikeAnimationFrequencyTime), this.dislikeBubbleComponentId, this.dislikeBubbleText, Long.valueOf(this.dislikeAnimationDuration), Long.valueOf(this.enterBottomMallAnimationDuration), Long.valueOf(this.enterTopMallAnimationDuration)};
        }

        public final MallSpCardAnimateConfig copy(long j, String dislikeBubbleComponentId, String dislikeBubbleText, long j2, long j3, long j4) {
            Intrinsics.checkNotNullParameter(dislikeBubbleComponentId, "dislikeBubbleComponentId");
            Intrinsics.checkNotNullParameter(dislikeBubbleText, "dislikeBubbleText");
            return new MallSpCardAnimateConfig(j, dislikeBubbleComponentId, dislikeBubbleText, j2, j3, j4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof MallSpCardAnimateConfig) {
                return CheckNpe.checkEqual(((MallSpCardAnimateConfig) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("MallSpCardAnimateSetting$MallSpCardAnimateConfig:%s,%s,%s,%s,%s,%s", getObjects());
        }

        public final long getDislikeAnimationDuration() {
            return this.dislikeAnimationDuration;
        }

        public final long getDislikeAnimationFrequencyTime() {
            return this.dislikeAnimationFrequencyTime;
        }

        public final String getDislikeBubbleComponentId() {
            return this.dislikeBubbleComponentId;
        }

        public final String getDislikeBubbleText() {
            return this.dislikeBubbleText;
        }

        public final long getEnterBottomMallAnimationDuration() {
            return this.enterBottomMallAnimationDuration;
        }

        public final long getEnterTopMallAnimationDuration() {
            return this.enterTopMallAnimationDuration;
        }

        public MallSpCardAnimateConfig() {
            this(604800000L, MallTabBubbleCID.MALL_VOUCHER_BUBBLE.getCid(), "更多好物尽在抖音商城", 600L, 600L, 400L);
        }

        public MallSpCardAnimateConfig(long j, String dislikeBubbleComponentId, String dislikeBubbleText, long j2, long j3, long j4) {
            Intrinsics.checkNotNullParameter(dislikeBubbleComponentId, "dislikeBubbleComponentId");
            Intrinsics.checkNotNullParameter(dislikeBubbleText, "dislikeBubbleText");
            this.dislikeAnimationFrequencyTime = j;
            this.dislikeBubbleComponentId = dislikeBubbleComponentId;
            this.dislikeBubbleText = dislikeBubbleText;
            this.dislikeAnimationDuration = j2;
            this.enterBottomMallAnimationDuration = j3;
            this.enterTopMallAnimationDuration = j4;
        }
    }

    public static MallSpCardAnimateConfig LIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        MallSpCardAnimateConfig mallSpCardAnimateConfig = LIZ;
        MallSpCardAnimateConfig mallSpCardAnimateConfig2 = (MallSpCardAnimateConfig) settingsManager.getValueSafely("mall_sp_card_animate_config", MallSpCardAnimateConfig.class, mallSpCardAnimateConfig);
        if (mallSpCardAnimateConfig2 != null) {
            return mallSpCardAnimateConfig2;
        }
        return mallSpCardAnimateConfig;
    }
}
