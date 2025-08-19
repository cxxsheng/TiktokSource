package com.oplus.pantanal.seedling.bean;

import X.C2214691BfM;
import com.bytedance.memoryx.StringBuilderCache;
import com.oplus.pantanal.seedling.convertor.ConvertorFactory;
import com.oplus.pantanal.seedling.convertor.WidgetCodeToSeedlingCardConvertor;
import java.util.Arrays;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class SeedlingCard {
    public static final Companion Companion = new Companion();
    public final int cardId;
    public final int cardIndex;
    public String clientName;
    public JSONObject extraData;
    public final SeedlingHostEnum host;
    public final int hostId;
    public final String pageId;
    public final String serviceId;
    public String serviceInstanceId;
    public final SeedlingCardSizeEnum size;
    public final SeedlingSubscribeTypeEnum subscribeType;
    public final long upkVersionCode;
    public final String widgetCode;

    public static final class Companion {
        @JvmStatic
        public final SeedlingCard build(String seedlingCardId) {
            Intrinsics.checkNotNullParameter(seedlingCardId, "seedlingCardId");
            return (SeedlingCard) ConvertorFactory.INSTANCE.get(WidgetCodeToSeedlingCardConvertor.class).to(seedlingCardId);
        }
    }

    @JvmStatic
    public static final SeedlingCard build(String str) {
        return Companion.build(str);
    }

    public final SeedlingCard copy(String serviceId, int i, int i2, int i3, SeedlingHostEnum host, SeedlingSubscribeTypeEnum subscribeType, SeedlingCardSizeEnum size, String pageId, long j) {
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(subscribeType, "subscribeType");
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(pageId, "pageId");
        return new SeedlingCard(serviceId, i, i2, i3, host, subscribeType, size, pageId, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(SeedlingCard.class, obj == null ? null : obj.getClass())) {
            return false;
        }
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.oplus.pantanal.seedling.bean.SeedlingCard");
        }
        SeedlingCard seedlingCard = (SeedlingCard) obj;
        return Intrinsics.areEqual(this.serviceId, seedlingCard.serviceId) && this.cardId == seedlingCard.cardId && this.cardIndex == seedlingCard.cardIndex && this.hostId == seedlingCard.hostId && this.host == seedlingCard.host && Intrinsics.areEqual(this.serviceInstanceId, seedlingCard.serviceInstanceId);
    }

    public final int getCardId() {
        return this.cardId;
    }

    public final int getCardIndex() {
        return this.cardIndex;
    }

    public final String getClientName$seedling_support_liteRelease() {
        return this.clientName;
    }

    public final JSONObject getExtraData() {
        return this.extraData;
    }

    public final SeedlingHostEnum getHost() {
        return this.host;
    }

    public final int getHostId$seedling_support_liteRelease() {
        return this.hostId;
    }

    public final String getPageId() {
        return this.pageId;
    }

    public final String getSeedlingCardId() {
        return (String) ConvertorFactory.INSTANCE.get(WidgetCodeToSeedlingCardConvertor.class).from(this);
    }

    public final String getServiceId() {
        return this.serviceId;
    }

    public final String getServiceInstanceId() {
        return this.serviceInstanceId;
    }

    public final SeedlingCardSizeEnum getSize() {
        return this.size;
    }

    public final SeedlingSubscribeTypeEnum getSubscribeType() {
        return this.subscribeType;
    }

    public final long getUpkVersionCode() {
        return this.upkVersionCode;
    }

    public final String getWidgetCode() {
        return this.widgetCode;
    }

    public int hashCode() {
        return (((((((((this.serviceId.hashCode() * 31) + this.cardId) * 31) + this.cardIndex) * 31) + this.hostId) * 31) + this.host.hashCode()) * 31) + this.serviceInstanceId.hashCode();
    }

    public final void setClientName$seedling_support_liteRelease(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.clientName = str;
    }

    public final void setExtraData(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<set-?>");
        this.extraData = jSONObject;
    }

    public final void setServiceInstanceId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.serviceInstanceId = str;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SeedlingCard(serviceId=");
        sb.append(this.serviceId);
        sb.append(", cardId=");
        sb.append(this.cardId);
        sb.append(", cardIndex=");
        sb.append(this.cardIndex);
        sb.append(", hostId=");
        sb.append(this.hostId);
        sb.append(", host=");
        sb.append(this.host);
        sb.append(", subscribeType=");
        sb.append(this.subscribeType);
        sb.append(", size=");
        sb.append(this.size);
        sb.append(", pageId=");
        sb.append(this.pageId);
        sb.append(", upkVersionCode=");
        sb.append(this.upkVersionCode);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final SeedlingCard update(SeedlingHostEnum host, String pageId, long j) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(pageId, "pageId");
        return new SeedlingCard(this.serviceId, this.cardId, this.cardIndex, this.hostId, host, this.subscribeType, this.size, pageId, j);
    }

    public SeedlingCard(String serviceId, int i, int i2, int i3, SeedlingHostEnum host, SeedlingSubscribeTypeEnum subscribeType, SeedlingCardSizeEnum size, String pageId, long j) {
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(subscribeType, "subscribeType");
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(pageId, "pageId");
        this.serviceId = serviceId;
        this.cardId = i;
        this.cardIndex = i2;
        this.hostId = i3;
        this.host = host;
        this.subscribeType = subscribeType;
        this.size = size;
        this.pageId = pageId;
        this.upkVersionCode = j;
        this.clientName = "";
        this.serviceInstanceId = "";
        this.widgetCode = C2214691BfM.LIZJ("card:", Arrays.copyOf(new Object[]{Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)}, 3));
        this.extraData = new JSONObject();
    }
}
