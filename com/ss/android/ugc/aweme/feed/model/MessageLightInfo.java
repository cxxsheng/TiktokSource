package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MessageLightInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<MessageLightInfo> CREATOR = new C445510HSg(MessageLightInfo.class);

    @SerializedName("message_light_30s")
    public final List<Double> lightInfoIn30;

    @SerializedName("message_light_60s")
    public final List<Double> lightInfoIn60;

    public final MessageLightInfo copy(List<Double> list, List<Double> list2) {
        return new MessageLightInfo(list, list2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MessageLightInfo)) {
            return false;
        }
        MessageLightInfo messageLightInfo = (MessageLightInfo) obj;
        return Intrinsics.areEqual(this.lightInfoIn30, messageLightInfo.lightInfoIn30) && Intrinsics.areEqual(this.lightInfoIn60, messageLightInfo.lightInfoIn60);
    }

    public int hashCode() {
        List<Double> list = this.lightInfoIn30;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<Double> list2 = this.lightInfoIn60;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MessageLightInfo(lightInfoIn30=");
        sb.append(this.lightInfoIn30);
        sb.append(", lightInfoIn60=");
        sb.append(this.lightInfoIn60);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeList(this.lightInfoIn30);
        parcel.writeList(this.lightInfoIn60);
    }

    public final List<Double> getLightInfoIn30() {
        return this.lightInfoIn30;
    }

    public final List<Double> getLightInfoIn60() {
        return this.lightInfoIn60;
    }

    public MessageLightInfo() {
        this(null, null);
    }

    public MessageLightInfo(Parcel parcel) {
        this(null, null);
        this.lightInfoIn30 = parcel.readArrayList(MessageLightInfo.class.getClassLoader());
        this.lightInfoIn60 = parcel.readArrayList(MessageLightInfo.class.getClassLoader());
    }

    public MessageLightInfo(List<Double> list, List<Double> list2) {
        this.lightInfoIn30 = list;
        this.lightInfoIn60 = list2;
    }
}
