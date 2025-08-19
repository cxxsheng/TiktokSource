package com.ss.android.ugc.aweme.aigc_kmp.server.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcRetryInfo;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AigcRetryInfo implements Parcelable, Serializable {
    public static final Parcelable.Creator<AigcRetryInfo> CREATOR = new Parcelable.Creator<AigcRetryInfo>() { // from class: X.0GFb
        @Override // android.os.Parcelable.Creator
        public final AigcRetryInfo[] newArray(int i) {
            return new AigcRetryInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AigcRetryInfo createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(parcel.readSerializable());
                }
            }
            return new AigcRetryInfo(string, string2, arrayList);
        }
    };

    @SerializedName("image_retry_resource_list")
    public final List<UrlModel> imageRetryResourceList;

    @SerializedName("req_json")
    public final String reqJson;

    @SerializedName("retry_task_id")
    public final String retryTaskId;

    public final AigcRetryInfo copy(String str, String str2, List<? extends UrlModel> list) {
        return new AigcRetryInfo(str, str2, list);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AigcRetryInfo)) {
            return false;
        }
        AigcRetryInfo aigcRetryInfo = (AigcRetryInfo) obj;
        return Intrinsics.areEqual(this.retryTaskId, aigcRetryInfo.retryTaskId) && Intrinsics.areEqual(this.reqJson, aigcRetryInfo.reqJson) && Intrinsics.areEqual(this.imageRetryResourceList, aigcRetryInfo.imageRetryResourceList);
    }

    public int hashCode() {
        String str = this.retryTaskId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.reqJson;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<UrlModel> list = this.imageRetryResourceList;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AigcRetryInfo(retryTaskId=");
        sb.append(this.retryTaskId);
        sb.append(", reqJson=");
        sb.append(this.reqJson);
        sb.append(", imageRetryResourceList=");
        sb.append(this.imageRetryResourceList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.retryTaskId);
        dest.writeString(this.reqJson);
        List<UrlModel> list = this.imageRetryResourceList;
        if (list == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list.size());
        Iterator<UrlModel> it = list.iterator();
        while (it.hasNext()) {
            dest.writeSerializable(it.next());
        }
    }

    public final List<UrlModel> getImageRetryResourceList() {
        return this.imageRetryResourceList;
    }

    public final List<UrlModel> getImageRetryResourceListImpl() {
        return this.imageRetryResourceList;
    }

    public final String getReqJson() {
        return this.reqJson;
    }

    public final String getReqJsonImpl() {
        return this.reqJson;
    }

    public final String getRetryTaskId() {
        return this.retryTaskId;
    }

    public final String getRetryTaskIdImpl() {
        return this.retryTaskId;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AigcRetryInfo(String str, String str2, List<? extends UrlModel> list) {
        this.retryTaskId = str;
        this.reqJson = str2;
        this.imageRetryResourceList = list;
    }
}
