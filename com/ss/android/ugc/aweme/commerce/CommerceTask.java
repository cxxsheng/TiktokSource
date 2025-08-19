package com.ss.android.ugc.aweme.commerce;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CommerceTask implements Serializable, Parcelable {
    public static final Parcelable.Creator<CommerceTask> CREATOR = new C445510HSg(CommerceTask.class);

    @SerializedName("desc")
    public final String desc;

    @SerializedName("head_image_url")
    public final UrlModel headImageUrl;

    @SerializedName("name")
    public final String name;

    @SerializedName("open_url")
    public final String openUrl;

    @SerializedName("task_id")
    public final Long taskId;

    public CommerceTask(Parcel parcel) {
        this.name = parcel.readString();
        this.desc = parcel.readString();
        this.headImageUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.taskId = parcel.readByte() == 0 ? null : Long.valueOf(parcel.readLong());
        this.openUrl = parcel.readString();
    }

    public final CommerceTask copy(String str, String str2, UrlModel urlModel, Long l, String str3) {
        return new CommerceTask(str, str2, urlModel, l, str3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommerceTask)) {
            return false;
        }
        CommerceTask commerceTask = (CommerceTask) obj;
        return Intrinsics.areEqual(this.name, commerceTask.name) && Intrinsics.areEqual(this.desc, commerceTask.desc) && Intrinsics.areEqual(this.headImageUrl, commerceTask.headImageUrl) && Intrinsics.areEqual(this.taskId, commerceTask.taskId) && Intrinsics.areEqual(this.openUrl, commerceTask.openUrl);
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.desc;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        UrlModel urlModel = this.headImageUrl;
        int iHashCode3 = (iHashCode2 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        Long l = this.taskId;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        String str3 = this.openUrl;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommerceTask(name=");
        sb.append(this.name);
        sb.append(", desc=");
        sb.append(this.desc);
        sb.append(", headImageUrl=");
        sb.append(this.headImageUrl);
        sb.append(", taskId=");
        sb.append(this.taskId);
        sb.append(", openUrl=");
        sb.append(this.openUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.name);
        parcel.writeString(this.desc);
        parcel.writeParcelable(this.headImageUrl, i);
        if (this.taskId == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.taskId.longValue());
        }
        parcel.writeString(this.openUrl);
    }

    public final String getDesc() {
        return this.desc;
    }

    public final UrlModel getHeadImageUrl() {
        return this.headImageUrl;
    }

    public final String getName() {
        return this.name;
    }

    public final String getOpenUrl() {
        return this.openUrl;
    }

    public final Long getTaskId() {
        return this.taskId;
    }

    public CommerceTask(String str, String str2, UrlModel urlModel, Long l, String str3) {
        this.name = str;
        this.desc = str2;
        this.headImageUrl = urlModel;
        this.taskId = l;
        this.openUrl = str3;
    }
}
