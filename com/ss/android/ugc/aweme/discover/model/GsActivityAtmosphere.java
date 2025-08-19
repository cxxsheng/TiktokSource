package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class GsActivityAtmosphere implements Serializable {

    @SerializedName("countdown")
    public final GsCountdown countdown;

    @SerializedName("reminder_type")
    public final Integer reminderType;

    @SerializedName("sales")
    public final GsSalesInfo sales;

    @SerializedName("slogan")
    public final GsIconStruct slogan;

    public final GsActivityAtmosphere copy(Integer num, GsIconStruct gsIconStruct, GsCountdown gsCountdown, GsSalesInfo gsSalesInfo) {
        return new GsActivityAtmosphere(num, gsIconStruct, gsCountdown, gsSalesInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GsActivityAtmosphere)) {
            return false;
        }
        GsActivityAtmosphere gsActivityAtmosphere = (GsActivityAtmosphere) obj;
        return Intrinsics.areEqual(this.reminderType, gsActivityAtmosphere.reminderType) && Intrinsics.areEqual(this.slogan, gsActivityAtmosphere.slogan) && Intrinsics.areEqual(this.countdown, gsActivityAtmosphere.countdown) && Intrinsics.areEqual(this.sales, gsActivityAtmosphere.sales);
    }

    public int hashCode() {
        Integer num = this.reminderType;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        GsIconStruct gsIconStruct = this.slogan;
        int iHashCode2 = (iHashCode + (gsIconStruct == null ? 0 : gsIconStruct.hashCode())) * 31;
        GsCountdown gsCountdown = this.countdown;
        int iHashCode3 = (iHashCode2 + (gsCountdown == null ? 0 : gsCountdown.hashCode())) * 31;
        GsSalesInfo gsSalesInfo = this.sales;
        return iHashCode3 + (gsSalesInfo != null ? gsSalesInfo.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GsActivityAtmosphere(reminderType=");
        sb.append(this.reminderType);
        sb.append(", slogan=");
        sb.append(this.slogan);
        sb.append(", countdown=");
        sb.append(this.countdown);
        sb.append(", sales=");
        sb.append(this.sales);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final GsCountdown getCountdown() {
        return this.countdown;
    }

    public final Integer getReminderType() {
        return this.reminderType;
    }

    public final GsSalesInfo getSales() {
        return this.sales;
    }

    public final GsIconStruct getSlogan() {
        return this.slogan;
    }

    public GsActivityAtmosphere() {
        this(null, null, null, null);
    }

    public GsActivityAtmosphere(Integer num, GsIconStruct gsIconStruct, GsCountdown gsCountdown, GsSalesInfo gsSalesInfo) {
        this.reminderType = num;
        this.slogan = gsIconStruct;
        this.countdown = gsCountdown;
        this.sales = gsSalesInfo;
    }
}
