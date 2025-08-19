package com.ss.android.ugc.aweme.smartvideo;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.smartvideo.MobCutsameData;
import com.ss.android.ugc.aweme.smartvideo.MvMobData;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class MvMobData implements Parcelable, Serializable {
    public static final Parcelable.Creator<MvMobData> CREATOR = new Parcelable.Creator<MvMobData>() { // from class: X.0TVo
        @Override // android.os.Parcelable.Creator
        public final MvMobData[] newArray(int i) {
            return new MvMobData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final MvMobData createFromParcel(Parcel parcel) {
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            MobCutsameData mobCutsameDataCreateFromParcel = null;
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            if (parcel.readInt() != 0) {
                mobCutsameDataCreateFromParcel = MobCutsameData.CREATOR.createFromParcel(parcel);
            }
            return new MvMobData(string, numValueOf, string2, string3, string4, mobCutsameDataCreateFromParcel);
        }
    };
    public MobCutsameData cutsameData;
    public Integer mvLocation;
    public String mvRequestId;
    public String mvSource;
    public String mvTab;
    public String videocutGroupId;

    public final MvMobData copy(String str, Integer num, String str2, String str3, String str4, MobCutsameData mobCutsameData) {
        return new MvMobData(str, num, str2, str3, str4, mobCutsameData);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MvMobData)) {
            return false;
        }
        MvMobData mvMobData = (MvMobData) obj;
        return Intrinsics.areEqual(this.mvSource, mvMobData.mvSource) && Intrinsics.areEqual(this.mvLocation, mvMobData.mvLocation) && Intrinsics.areEqual(this.mvTab, mvMobData.mvTab) && Intrinsics.areEqual(this.mvRequestId, mvMobData.mvRequestId) && Intrinsics.areEqual(this.videocutGroupId, mvMobData.videocutGroupId) && Intrinsics.areEqual(this.cutsameData, mvMobData.cutsameData);
    }

    public int hashCode() {
        String str = this.mvSource;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.mvLocation;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.mvTab;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.mvRequestId;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.videocutGroupId;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        MobCutsameData mobCutsameData = this.cutsameData;
        return iHashCode5 + (mobCutsameData != null ? mobCutsameData.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MvMobData(mvSource=");
        sb.append(this.mvSource);
        sb.append(", mvLocation=");
        sb.append(this.mvLocation);
        sb.append(", mvTab=");
        sb.append(this.mvTab);
        sb.append(", mvRequestId=");
        sb.append(this.mvRequestId);
        sb.append(", videocutGroupId=");
        sb.append(this.videocutGroupId);
        sb.append(", cutsameData=");
        sb.append(this.cutsameData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.mvSource);
        Integer num = this.mvLocation;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        dest.writeString(this.mvTab);
        dest.writeString(this.mvRequestId);
        dest.writeString(this.videocutGroupId);
        MobCutsameData mobCutsameData = this.cutsameData;
        if (mobCutsameData == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            mobCutsameData.writeToParcel(dest, i);
        }
    }

    public final MobCutsameData getCutsameData() {
        return this.cutsameData;
    }

    public final Integer getMvLocation() {
        return this.mvLocation;
    }

    public final String getMvRequestId() {
        return this.mvRequestId;
    }

    public final String getMvSource() {
        return this.mvSource;
    }

    public final String getMvTab() {
        return this.mvTab;
    }

    public final String getVideocutGroupId() {
        return this.videocutGroupId;
    }

    public MvMobData() {
        this(null, null, null, null, null, null);
    }

    public final void setCutsameData(MobCutsameData mobCutsameData) {
        this.cutsameData = mobCutsameData;
    }

    public final void setMvLocation(Integer num) {
        this.mvLocation = num;
    }

    public final void setMvRequestId(String str) {
        this.mvRequestId = str;
    }

    public final void setMvSource(String str) {
        this.mvSource = str;
    }

    public final void setMvTab(String str) {
        this.mvTab = str;
    }

    public final void setVideocutGroupId(String str) {
        this.videocutGroupId = str;
    }

    public MvMobData(String str, Integer num, String str2, String str3, String str4, MobCutsameData mobCutsameData) {
        this.mvSource = str;
        this.mvLocation = num;
        this.mvTab = str2;
        this.mvRequestId = str3;
        this.videocutGroupId = str4;
        this.cutsameData = mobCutsameData;
    }
}
