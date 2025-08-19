package com.ss.android.ugc.aweme.shortvideo.editmodel;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.aigc.LocalAigcResource;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessRequest;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcProcessInfo;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AigcProcessInfo implements Parcelable, Serializable {
    public static final Parcelable.Creator<AigcProcessInfo> CREATOR = new Parcelable.Creator<AigcProcessInfo>() { // from class: X.0GFa
        @Override // android.os.Parcelable.Creator
        public final AigcProcessInfo[] newArray(int i) {
            return new AigcProcessInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AigcProcessInfo createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            AigcProcessRequest aigcProcessRequest = (AigcProcessRequest) parcel.readParcelable(AigcProcessInfo.class.getClassLoader());
            String string = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(LocalAigcResource.CREATOR.createFromParcel(parcel));
                }
            }
            return new AigcProcessInfo(aigcProcessRequest, string, arrayList);
        }
    };

    @SerializedName("aigc_process_request_info")
    public AigcProcessRequest aigcProcessRequest;

    @SerializedName("aigc_process_resource_list")
    public List<LocalAigcResource> resourceList;

    @SerializedName("aigc_temp_task_id")
    public String tempTaskId;

    public final AigcProcessInfo copy(AigcProcessRequest aigcProcessRequest, String str, List<LocalAigcResource> list) {
        return new AigcProcessInfo(aigcProcessRequest, str, list);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AigcProcessInfo)) {
            return false;
        }
        AigcProcessInfo aigcProcessInfo = (AigcProcessInfo) obj;
        return Intrinsics.areEqual(this.aigcProcessRequest, aigcProcessInfo.aigcProcessRequest) && Intrinsics.areEqual(this.tempTaskId, aigcProcessInfo.tempTaskId) && Intrinsics.areEqual(this.resourceList, aigcProcessInfo.resourceList);
    }

    public int hashCode() {
        AigcProcessRequest aigcProcessRequest = this.aigcProcessRequest;
        int iHashCode = (aigcProcessRequest == null ? 0 : aigcProcessRequest.hashCode()) * 31;
        String str = this.tempTaskId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<LocalAigcResource> list = this.resourceList;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AigcProcessInfo(aigcProcessRequest=");
        sb.append(this.aigcProcessRequest);
        sb.append(", tempTaskId=");
        sb.append(this.tempTaskId);
        sb.append(", resourceList=");
        sb.append(this.resourceList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.aigcProcessRequest, i);
        dest.writeString(this.tempTaskId);
        List<LocalAigcResource> list = this.resourceList;
        if (list == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list.size());
        Iterator<LocalAigcResource> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, i);
        }
    }

    public final AigcProcessRequest getAigcProcessRequest() {
        return this.aigcProcessRequest;
    }

    public final List<LocalAigcResource> getResourceList() {
        return this.resourceList;
    }

    public final String getTempTaskId() {
        return this.tempTaskId;
    }

    public AigcProcessInfo() {
        this(null, null, null);
    }

    public final void setAigcProcessRequest(AigcProcessRequest aigcProcessRequest) {
        this.aigcProcessRequest = aigcProcessRequest;
    }

    public final void setResourceList(List<LocalAigcResource> list) {
        this.resourceList = list;
    }

    public final void setTempTaskId(String str) {
        this.tempTaskId = str;
    }

    public AigcProcessInfo(AigcProcessRequest aigcProcessRequest, String str, List<LocalAigcResource> list) {
        this.aigcProcessRequest = aigcProcessRequest;
        this.tempTaskId = str;
        this.resourceList = list;
    }
}
