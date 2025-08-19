package com.bytedance.scx.core;

import X.AbstractC19797012Qz;
import X.C12SA;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.scx.core.CreateSCEngineData;
import com.bytedance.scx.core.SCXMgr;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class CreateSCEngineData extends AbstractC19797012Qz implements Parcelable {
    public static final C12SA CREATOR = new Parcelable.Creator<CreateSCEngineData>() { // from class: X.12SA
        @Override // android.os.Parcelable.Creator
        public final CreateSCEngineData[] newArray(int i) {
            return new CreateSCEngineData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CreateSCEngineData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CreateSCEngineData(parcel);
        }
    };
    public final String apkMd5;
    public final String commonLibDir;
    public final String gameLibDir;
    public final boolean isSinglePkg;
    public final NotificationData notificationData;
    public final Boolean npthSignalRecover;
    public final String pkgDir;
    public final String sandboxRootDir;
    public final String scLibDir;
    public final ServiceInfo serviceInfo;
    public final String unityRecorderType;

    public final CreateSCEngineData copy(boolean z, String pkgDir, String str, String str2, String str3, String str4, NotificationData notificationData, ServiceInfo serviceInfo, String str5, String str6, Boolean bool) {
        Intrinsics.checkNotNullParameter(pkgDir, "pkgDir");
        return new CreateSCEngineData(z, pkgDir, str, str2, str3, str4, notificationData, serviceInfo, str5, str6, bool);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CreateSCEngineData)) {
            return false;
        }
        CreateSCEngineData createSCEngineData = (CreateSCEngineData) obj;
        return this.isSinglePkg == createSCEngineData.isSinglePkg && Intrinsics.areEqual(this.pkgDir, createSCEngineData.pkgDir) && Intrinsics.areEqual(this.commonLibDir, createSCEngineData.commonLibDir) && Intrinsics.areEqual(this.gameLibDir, createSCEngineData.gameLibDir) && Intrinsics.areEqual(this.sandboxRootDir, createSCEngineData.sandboxRootDir) && Intrinsics.areEqual(this.scLibDir, createSCEngineData.scLibDir) && Intrinsics.areEqual(this.notificationData, createSCEngineData.notificationData) && Intrinsics.areEqual(this.serviceInfo, createSCEngineData.serviceInfo) && Intrinsics.areEqual(this.unityRecorderType, createSCEngineData.unityRecorderType) && Intrinsics.areEqual(this.apkMd5, createSCEngineData.apkMd5) && Intrinsics.areEqual(this.npthSignalRecover, createSCEngineData.npthSignalRecover);
    }

    public int hashCode() {
        int iHashCode = (((this.isSinglePkg ? 1231 : 1237) * 31) + this.pkgDir.hashCode()) * 31;
        String str = this.commonLibDir;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.gameLibDir;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.sandboxRootDir;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.scLibDir;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        NotificationData notificationData = this.notificationData;
        int iHashCode6 = (iHashCode5 + (notificationData == null ? 0 : notificationData.hashCode())) * 31;
        ServiceInfo serviceInfo = this.serviceInfo;
        int iHashCode7 = (iHashCode6 + (serviceInfo == null ? 0 : serviceInfo.hashCode())) * 31;
        String str5 = this.unityRecorderType;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.apkMd5;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Boolean bool = this.npthSignalRecover;
        return iHashCode9 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "CreateSCEngineData(isSinglePkg=" + this.isSinglePkg + ", pkgDir=" + this.pkgDir + ", commonLibDir=" + this.commonLibDir + ", gameLibDir=" + this.gameLibDir + ", sandboxRootDir=" + this.sandboxRootDir + ", scLibDir=" + this.scLibDir + ", notificationData=" + this.notificationData + ", serviceInfo=" + this.serviceInfo + ", unityRecorderType=" + this.unityRecorderType + ", apkMd5=" + this.apkMd5 + ", npthSignalRecover=" + this.npthSignalRecover + ')';
    }

    public final String getApkMd5() {
        return this.apkMd5;
    }

    public final String getCommonLibDir() {
        return this.commonLibDir;
    }

    public final String getGameLibDir() {
        return this.gameLibDir;
    }

    public final NotificationData getNotificationData() {
        return this.notificationData;
    }

    public final Boolean getNpthSignalRecover() {
        return this.npthSignalRecover;
    }

    public final String getPkgDir() {
        return this.pkgDir;
    }

    public final String getSandboxRootDir() {
        return this.sandboxRootDir;
    }

    public final String getScLibDir() {
        return this.scLibDir;
    }

    public final ServiceInfo getServiceInfo() {
        return this.serviceInfo;
    }

    public final String getUnityRecorderType() {
        return this.unityRecorderType;
    }

    public final boolean isSinglePkg() {
        return this.isSinglePkg;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public CreateSCEngineData(Parcel parcel) {
        boolean z;
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        String string = parcel.readString();
        this(z, string == null ? "" : string, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), (NotificationData) parcel.readParcelable(NotificationData.class.getClassLoader()), (ServiceInfo) parcel.readParcelable(ServiceInfo.class.getClassLoader()), parcel.readString(), parcel.readString(), Boolean.valueOf(parcel.readByte() != 0));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeByte(this.isSinglePkg ? (byte) 1 : (byte) 0);
        parcel.writeString(this.pkgDir);
        parcel.writeString(this.commonLibDir);
        parcel.writeString(this.gameLibDir);
        parcel.writeString(this.sandboxRootDir);
        parcel.writeString(this.scLibDir);
        parcel.writeParcelable(this.notificationData, i);
        parcel.writeParcelable(this.serviceInfo, i);
        parcel.writeString(this.unityRecorderType);
        parcel.writeString(this.apkMd5);
        parcel.writeByte(Intrinsics.areEqual(this.npthSignalRecover, Boolean.TRUE) ? (byte) 1 : (byte) 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreateSCEngineData(boolean z, String pkgDir, String str, String str2, String str3, String str4, NotificationData notificationData, ServiceInfo serviceInfo, String str5, String str6, Boolean bool) {
        super(SCXMgr.EngineType.SC);
        Intrinsics.checkNotNullParameter(pkgDir, "pkgDir");
        this.isSinglePkg = z;
        this.pkgDir = pkgDir;
        this.commonLibDir = str;
        this.gameLibDir = str2;
        this.sandboxRootDir = str3;
        this.scLibDir = str4;
        this.notificationData = notificationData;
        this.serviceInfo = serviceInfo;
        this.unityRecorderType = str5;
        this.apkMd5 = str6;
        this.npthSignalRecover = bool;
    }
}
