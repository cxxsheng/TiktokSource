package com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.strategy.data;

import X.AnonymousClass0321;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ExplainCardPopStrategyConfig implements Serializable {

    @SerializedName("ec_live_pop_card_show_automatic_config")
    public final AnonymousClass0321 autoPopConfig;

    @SerializedName("ec_live_card_same_card_continuous_control")
    public final int cardContinuousControl;

    @SerializedName("ec_live_card_same_card_density_control")
    public final ExplainCardDensityControl cardDensityControl;

    @SerializedName("ec_live_card_pop_up_type")
    public final int cardPopupType;

    public final ExplainCardPopStrategyConfig copy(int i, int i2, ExplainCardDensityControl explainCardDensityControl, AnonymousClass0321 anonymousClass0321) {
        return new ExplainCardPopStrategyConfig(i, i2, explainCardDensityControl, anonymousClass0321);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ExplainCardPopStrategyConfig)) {
            return false;
        }
        ExplainCardPopStrategyConfig explainCardPopStrategyConfig = (ExplainCardPopStrategyConfig) obj;
        return this.cardPopupType == explainCardPopStrategyConfig.cardPopupType && this.cardContinuousControl == explainCardPopStrategyConfig.cardContinuousControl && Intrinsics.areEqual(this.cardDensityControl, explainCardPopStrategyConfig.cardDensityControl) && Intrinsics.areEqual(this.autoPopConfig, explainCardPopStrategyConfig.autoPopConfig);
    }

    public int hashCode() {
        int i = ((this.cardPopupType * 31) + this.cardContinuousControl) * 31;
        ExplainCardDensityControl explainCardDensityControl = this.cardDensityControl;
        int iHashCode = (i + (explainCardDensityControl == null ? 0 : explainCardDensityControl.hashCode())) * 31;
        AnonymousClass0321 anonymousClass0321 = this.autoPopConfig;
        return iHashCode + (anonymousClass0321 != null ? anonymousClass0321.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExplainCardPopStrategyConfig(cardPopupType=");
        sb.append(this.cardPopupType);
        sb.append(", cardContinuousControl=");
        sb.append(this.cardContinuousControl);
        sb.append(", cardDensityControl=");
        sb.append(this.cardDensityControl);
        sb.append(", autoPopConfig=");
        sb.append(this.autoPopConfig);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final AnonymousClass0321 getAutoPopConfig() {
        return this.autoPopConfig;
    }

    public final int getCardContinuousControl() {
        return this.cardContinuousControl;
    }

    public final ExplainCardDensityControl getCardDensityControl() {
        return this.cardDensityControl;
    }

    public final int getCardPopupType() {
        return this.cardPopupType;
    }

    public ExplainCardPopStrategyConfig() {
        this(0, 0, null, null);
    }

    public ExplainCardPopStrategyConfig(int i, int i2, ExplainCardDensityControl explainCardDensityControl, AnonymousClass0321 anonymousClass0321) {
        this.cardPopupType = i;
        this.cardContinuousControl = i2;
        this.cardDensityControl = explainCardDensityControl;
        this.autoPopConfig = anonymousClass0321;
    }
}
