package com.ss.android.ugc.aweme.im.sdk.relations.core.active.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class GroupActiveInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<GroupActiveInfo> CREATOR = new C445510HSg(GroupActiveInfo.class);
    public transient long a;

    @SerializedName("active_count")
    public Integer activeCount;

    @SerializedName("active_type")
    public Integer activeType;

    @SerializedName("conv_id")
    public String convId;

    @SerializedName("online")
    public boolean online;

    @SerializedName("toast")
    public List<ToastMap> toast;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.convId);
        parcel.writeByte(this.online ? (byte) 1 : (byte) 0);
        if (this.activeType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.activeType.intValue());
        }
        parcel.writeTypedList(this.toast);
        if (this.activeCount == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.activeCount.intValue());
        }
    }

    public static final class ToastMap implements Parcelable {
        public static final Parcelable.Creator<ToastMap> CREATOR = new C445510HSg(ToastMap.class);

        @SerializedName("lang")
        public String a;

        @SerializedName(MiPushMessage.KEY_CONTENT)
        public String b;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.a);
            parcel.writeString(this.b);
        }

        public final String LIZ() {
            return this.b;
        }

        public final String LIZIZ() {
            return this.a;
        }

        public ToastMap() {
            this.a = "";
            this.b = "";
        }

        public final int hashCode() {
            int iHashCode;
            String str = this.a;
            int iHashCode2 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i = iHashCode * 31;
            String str2 = this.b;
            if (str2 != null) {
                iHashCode2 = str2.hashCode();
            }
            return i + iHashCode2;
        }

        public ToastMap(Parcel parcel) {
            this.a = "";
            this.b = "";
            this.a = parcel.readString();
            this.b = parcel.readString();
        }

        public final boolean equals(Object obj) {
            if (obj == null || !(obj instanceof ToastMap)) {
                return false;
            }
            ToastMap toastMap = (ToastMap) obj;
            if (!Intrinsics.areEqual(this.a, toastMap.a) || !Intrinsics.areEqual(this.b, toastMap.b)) {
                return false;
            }
            return true;
        }
    }

    public final Integer getActiveCount() {
        return this.activeCount;
    }

    public final Integer getActiveType() {
        return this.activeType;
    }

    public final String getConvId() {
        return this.convId;
    }

    public final long getFetchTime() {
        return this.a;
    }

    public final boolean getOnline() {
        return this.online;
    }

    public final List<ToastMap> getToast$im_biz_common_impl_release() {
        return this.toast;
    }

    public GroupActiveInfo() {
        this.convId = "";
        this.toast = new ArrayList();
    }

    public final String getToastContent() {
        for (ToastMap toastMap : this.toast) {
            if (Intrinsics.areEqual(toastMap.LIZIZ(), "zh")) {
                return toastMap.LIZ();
            }
        }
        return null;
    }

    public int hashCode() {
        int iHashCode;
        int i;
        int iHashCode2;
        int iHashCode3;
        String str = this.convId;
        int iHashCode4 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i2 = iHashCode * 31;
        if (this.online) {
            i = 1231;
        } else {
            i = 1237;
        }
        int i3 = (i2 + i) * 31;
        Integer num = this.activeType;
        if (num != null) {
            iHashCode2 = num.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i4 = (i3 + iHashCode2) * 31;
        List<ToastMap> list = this.toast;
        if (list != null) {
            iHashCode3 = list.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i5 = (i4 + iHashCode3) * 31;
        Integer num2 = this.activeCount;
        if (num2 != null) {
            iHashCode4 = num2.hashCode();
        }
        return i5 + iHashCode4;
    }

    public final void setActiveCount(Integer num) {
        this.activeCount = num;
    }

    public final void setActiveType(Integer num) {
        this.activeType = num;
    }

    public final void setConvId(String str) {
        this.convId = str;
    }

    public final void setFetchTime(long j) {
        this.a = j;
    }

    public final void setOnline(boolean z) {
        this.online = z;
    }

    public final void setToast$im_biz_common_impl_release(List<ToastMap> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.toast = list;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof GroupActiveInfo)) {
            return false;
        }
        GroupActiveInfo groupActiveInfo = (GroupActiveInfo) obj;
        if (!Intrinsics.areEqual(this.convId, groupActiveInfo.convId) || this.online != groupActiveInfo.online || !Intrinsics.areEqual(this.activeType, groupActiveInfo.activeType) || !Intrinsics.areEqual(this.toast, groupActiveInfo.toast) || !Intrinsics.areEqual(this.activeCount, groupActiveInfo.activeCount)) {
            return false;
        }
        return true;
    }

    public GroupActiveInfo(Parcel parcel) {
        boolean z;
        this.convId = "";
        this.toast = new ArrayList();
        this.convId = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.online = z;
        if (parcel.readByte() == 0) {
            this.activeType = null;
        } else {
            this.activeType = Integer.valueOf(parcel.readInt());
        }
        this.toast = parcel.createTypedArrayList(ToastMap.CREATOR);
        if (parcel.readByte() == 0) {
            this.activeCount = null;
        } else {
            this.activeCount = Integer.valueOf(parcel.readInt());
        }
    }
}
