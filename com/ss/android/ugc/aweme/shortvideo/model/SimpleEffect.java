package com.ss.android.ugc.aweme.shortvideo.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class SimpleEffect implements Parcelable, Serializable {
    public static final Parcelable.Creator<SimpleEffect> CREATOR = new Creator();

    @SerializedName(alternate = {"designer_uid"}, value = "designerUid")
    public final String designerUid;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String extra;

    @SerializedName(alternate = {"icon_url"}, value = "iconUrl")
    public final UrlModel iconUrl;

    @SerializedName("name")
    public final String name;

    @SerializedName("publishTime")
    public final Long publishTime;

    @SerializedName(alternate = {"resource_id"}, value = "resourceId")
    public final String resourceId;

    @SerializedName("types")
    public final List<String> types;

    public final SimpleEffect copy(UrlModel iconUrl, String name, String str, String str2, List<String> list, String str3, Long l) {
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        Intrinsics.checkNotNullParameter(name, "name");
        return new SimpleEffect(iconUrl, name, str, str2, list, str3, l);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SimpleEffect)) {
            return false;
        }
        SimpleEffect simpleEffect = (SimpleEffect) obj;
        return Intrinsics.areEqual(this.iconUrl, simpleEffect.iconUrl) && Intrinsics.areEqual(this.name, simpleEffect.name) && Intrinsics.areEqual(this.extra, simpleEffect.extra) && Intrinsics.areEqual(this.designerUid, simpleEffect.designerUid) && Intrinsics.areEqual(this.types, simpleEffect.types) && Intrinsics.areEqual(this.resourceId, simpleEffect.resourceId) && Intrinsics.areEqual(this.publishTime, simpleEffect.publishTime);
    }

    public int hashCode() {
        int iHashCode = ((this.iconUrl.hashCode() * 31) + this.name.hashCode()) * 31;
        String str = this.extra;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.designerUid;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.types;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.resourceId;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l = this.publishTime;
        return iHashCode5 + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SimpleEffect(iconUrl=");
        sb.append(this.iconUrl);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(", designerUid=");
        sb.append(this.designerUid);
        sb.append(", types=");
        sb.append(this.types);
        sb.append(", resourceId=");
        sb.append(this.resourceId);
        sb.append(", publishTime=");
        sb.append(this.publishTime);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeSerializable(this.iconUrl);
        dest.writeString(this.name);
        dest.writeString(this.extra);
        dest.writeString(this.designerUid);
        dest.writeStringList(this.types);
        dest.writeString(this.resourceId);
        Long l = this.publishTime;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
    }

    public final String getDesignerUid() {
        return this.designerUid;
    }

    public final String getExtra() {
        return this.extra;
    }

    public final UrlModel getIconUrl() {
        return this.iconUrl;
    }

    public final String getName() {
        return this.name;
    }

    public final Long getPublishTime() {
        return this.publishTime;
    }

    public final String getResourceId() {
        return this.resourceId;
    }

    public final List<String> getTypes() {
        return this.types;
    }

    public static final class Creator implements Parcelable.Creator<SimpleEffect> {
        @Override // android.os.Parcelable.Creator
        public final SimpleEffect[] newArray(int i) {
            return new SimpleEffect[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SimpleEffect createFromParcel(Parcel parcel) {
            Long lValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            UrlModel urlModel = (UrlModel) parcel.readSerializable();
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            String string4 = parcel.readString();
            if (parcel.readInt() == 0) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(parcel.readLong());
            }
            return new SimpleEffect(urlModel, string, string2, string3, arrayListCreateStringArrayList, string4, lValueOf);
        }
    }

    public SimpleEffect(UrlModel iconUrl, String name, String str, String str2, List<String> list, String str3, Long l) {
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        Intrinsics.checkNotNullParameter(name, "name");
        this.iconUrl = iconUrl;
        this.name = name;
        this.extra = str;
        this.designerUid = str2;
        this.types = list;
        this.resourceId = str3;
        this.publishTime = l;
    }
}
