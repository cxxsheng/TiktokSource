package com.bytedance.user.engagement.service.model;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class ServiceCard {
    public final Integer cardId;
    public final String cardInfo;
    public final String host;
    public final Integer indexId;
    public final String serviceId;
    public final String serviceName;

    public final ServiceCard copy(String str, String str2, Integer num, Integer num2, String str3, String str4) {
        return new ServiceCard(str, str2, num, num2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ServiceCard)) {
            return false;
        }
        ServiceCard serviceCard = (ServiceCard) obj;
        return Intrinsics.areEqual(this.serviceId, serviceCard.serviceId) && Intrinsics.areEqual(this.serviceName, serviceCard.serviceName) && Intrinsics.areEqual(this.cardId, serviceCard.cardId) && Intrinsics.areEqual(this.indexId, serviceCard.indexId) && Intrinsics.areEqual(this.cardInfo, serviceCard.cardInfo) && Intrinsics.areEqual(this.host, serviceCard.host);
    }

    public int hashCode() {
        String str = this.serviceId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.serviceName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.cardId;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.indexId;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str3 = this.cardInfo;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.host;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public final Integer getCardId() {
        return this.cardId;
    }

    public final String getCardInfo() {
        return this.cardInfo;
    }

    public final String getHost() {
        return this.host;
    }

    public final Integer getIndexId() {
        return this.indexId;
    }

    public final String getServiceId() {
        return this.serviceId;
    }

    public final String getServiceName() {
        return this.serviceName;
    }

    public String toString() {
        String json = GsonProtectorUtils.toJson(new Gson(), this);
        Intrinsics.checkNotNullExpressionValue(json, "Gson().toJson(this)");
        return json;
    }

    public ServiceCard(String str, String str2, Integer num, Integer num2, String str3, String str4) {
        this.serviceId = str;
        this.serviceName = str2;
        this.cardId = num;
        this.indexId = num2;
        this.cardInfo = str3;
        this.host = str4;
    }
}
