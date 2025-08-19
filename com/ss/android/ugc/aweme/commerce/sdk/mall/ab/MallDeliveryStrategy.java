package com.ss.android.ugc.aweme.commerce.sdk.mall.ab;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class MallDeliveryStrategy {

    @SerializedName("delivery_lazy_load_time")
    public final Integer deliveryLazyLoadTime;

    @SerializedName("enable_mall_delivery_strategy")
    public final Integer enableMallDeliveryStrategy;

    @SerializedName("marketing_compensate")
    public final Integer marketingCompensate;

    @SerializedName("supported_delivery_channel_tags")
    public final Map<String, Integer> supportedDeliveryChannelTags;

    public final MallDeliveryStrategy copy(Map<String, Integer> map, Integer num, Integer num2, Integer num3) {
        return new MallDeliveryStrategy(map, num, num2, num3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MallDeliveryStrategy)) {
            return false;
        }
        MallDeliveryStrategy mallDeliveryStrategy = (MallDeliveryStrategy) obj;
        return Intrinsics.areEqual(this.supportedDeliveryChannelTags, mallDeliveryStrategy.supportedDeliveryChannelTags) && Intrinsics.areEqual(this.enableMallDeliveryStrategy, mallDeliveryStrategy.enableMallDeliveryStrategy) && Intrinsics.areEqual(this.deliveryLazyLoadTime, mallDeliveryStrategy.deliveryLazyLoadTime) && Intrinsics.areEqual(this.marketingCompensate, mallDeliveryStrategy.marketingCompensate);
    }

    public int hashCode() {
        Map<String, Integer> map = this.supportedDeliveryChannelTags;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Integer num = this.enableMallDeliveryStrategy;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.deliveryLazyLoadTime;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.marketingCompensate;
        return iHashCode3 + (num3 != null ? num3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MallDeliveryStrategy(supportedDeliveryChannelTags=");
        sb.append(this.supportedDeliveryChannelTags);
        sb.append(", enableMallDeliveryStrategy=");
        sb.append(this.enableMallDeliveryStrategy);
        sb.append(", deliveryLazyLoadTime=");
        sb.append(this.deliveryLazyLoadTime);
        sb.append(", marketingCompensate=");
        sb.append(this.marketingCompensate);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getDeliveryLazyLoadTime() {
        return this.deliveryLazyLoadTime;
    }

    public final Integer getEnableMallDeliveryStrategy() {
        return this.enableMallDeliveryStrategy;
    }

    public final Integer getMarketingCompensate() {
        return this.marketingCompensate;
    }

    public final Map<String, Integer> getSupportedDeliveryChannelTags() {
        return this.supportedDeliveryChannelTags;
    }

    public MallDeliveryStrategy() {
        this(null, 0, Integer.valueOf(ReportExperiment.REPORT_RANDOM_MAX), 0);
    }

    public MallDeliveryStrategy(Map<String, Integer> map, Integer num, Integer num2, Integer num3) {
        this.supportedDeliveryChannelTags = map;
        this.enableMallDeliveryStrategy = num;
        this.deliveryLazyLoadTime = num2;
        this.marketingCompensate = num3;
    }
}
