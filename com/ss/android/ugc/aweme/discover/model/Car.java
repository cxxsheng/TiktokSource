package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class Car implements Serializable {

    @SerializedName("car_icon")
    public UrlModel carIcon;

    @SerializedName("car_items")
    public List<? extends Aweme> carItems;

    @SerializedName("desc")
    public String desc;

    @SerializedName("micro_app_schema_model")
    public String microAppSchemaModel;

    @SerializedName("price")
    public String price;

    @SerializedName("rank_list")
    public String rankList;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public final UrlModel getCarIcon() {
        return this.carIcon;
    }

    public final List<Aweme> getCarItems() {
        return this.carItems;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getMicroAppSchemaModel() {
        return this.microAppSchemaModel;
    }

    public final String getPrice() {
        return this.price;
    }

    public final String getRankList() {
        return this.rankList;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        String str = this.title;
        int iHashCode6 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        String str2 = this.price;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        String str3 = this.desc;
        if (str3 != null) {
            iHashCode3 = str3.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i3 = (i2 + iHashCode3) * 31;
        String str4 = this.rankList;
        if (str4 != null) {
            iHashCode4 = str4.hashCode();
        } else {
            iHashCode4 = 0;
        }
        int i4 = (i3 + iHashCode4) * 31;
        UrlModel urlModel = this.carIcon;
        if (urlModel != null) {
            iHashCode5 = urlModel.hashCode();
        } else {
            iHashCode5 = 0;
        }
        int i5 = (i4 + iHashCode5) * 31;
        String str5 = this.microAppSchemaModel;
        if (str5 != null) {
            iHashCode6 = str5.hashCode();
        }
        return i5 + iHashCode6;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Car(title=");
        sb.append(this.title);
        sb.append(", price=");
        sb.append(this.price);
        sb.append(", desc=");
        sb.append(this.desc);
        sb.append(", rankList=");
        sb.append(this.rankList);
        sb.append(", carIcon=");
        sb.append(this.carIcon);
        sb.append(", microAppSchemaModelList=");
        sb.append(this.microAppSchemaModel);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setCarIcon(UrlModel urlModel) {
        this.carIcon = urlModel;
    }

    public final void setCarItems(List<? extends Aweme> list) {
        this.carItems = list;
    }

    public final void setDesc(String str) {
        this.desc = str;
    }

    public final void setMicroAppSchemaModel(String str) {
        this.microAppSchemaModel = str;
    }

    public final void setPrice(String str) {
        this.price = str;
    }

    public final void setRankList(String str) {
        this.rankList = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(Car.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.model.Car");
        Car car = (Car) obj;
        if (Intrinsics.areEqual(this.title, car.title) && Intrinsics.areEqual(this.price, car.price) && Intrinsics.areEqual(this.desc, car.desc) && Intrinsics.areEqual(this.rankList, car.rankList) && Intrinsics.areEqual(this.carIcon, car.carIcon) && Intrinsics.areEqual(this.microAppSchemaModel, car.microAppSchemaModel)) {
            return true;
        }
        return false;
    }
}
