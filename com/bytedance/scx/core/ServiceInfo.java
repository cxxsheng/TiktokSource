package com.bytedance.scx.core;

import X.C12SB;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.scx.core.ServiceInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class ServiceInfo implements Parcelable {
    public static final C12SB CREATOR = new Parcelable.Creator<ServiceInfo>() { // from class: X.12SB
        @Override // android.os.Parcelable.Creator
        public final ServiceInfo[] newArray(int i) {
            return new ServiceInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ServiceInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ServiceInfo(parcel);
        }
    };
    public final String process;
    public final String serviceClassName;

    private Object[] getObjects() {
        return new Object[]{this.serviceClassName, this.process};
    }

    public final ServiceInfo copy(String serviceClassName, String process) {
        Intrinsics.checkNotNullParameter(serviceClassName, "serviceClassName");
        Intrinsics.checkNotNullParameter(process, "process");
        return new ServiceInfo(serviceClassName, process);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ServiceInfo) {
            return CheckNpe.checkEqual(((ServiceInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ServiceInfo:%s,%s", getObjects());
    }

    public final String getProcess() {
        return this.process;
    }

    public final String getServiceClassName() {
        return this.serviceClassName;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ServiceInfo(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String string = parcel.readString();
        string = string == null ? "" : string;
        String string2 = parcel.readString();
        this(string, string2 != null ? string2 : "");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.serviceClassName);
        parcel.writeString(this.process);
    }

    public ServiceInfo(String serviceClassName, String process) {
        Intrinsics.checkNotNullParameter(serviceClassName, "serviceClassName");
        Intrinsics.checkNotNullParameter(process, "process");
        this.serviceClassName = serviceClassName;
        this.process = process;
    }
}
