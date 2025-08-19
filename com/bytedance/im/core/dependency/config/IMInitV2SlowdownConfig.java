package com.bytedance.im.core.dependency.config;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes37.dex */
public final class IMInitV2SlowdownConfig implements Parcelable {
    public static final Parcelable.Creator<IMInitV2SlowdownConfig> CREATOR = new C445510HSg(IMInitV2SlowdownConfig.class);
    public boolean enableSlowdown;
    public int slowdownLevel1Duration;
    public int slowdownLevel1PageSize;
    public int slowdownLevel2Duration;
    public int slowdownLevel2PageSize;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.enableSlowdown ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.slowdownLevel1PageSize);
        parcel.writeInt(this.slowdownLevel1Duration);
        parcel.writeInt(this.slowdownLevel2Duration);
        parcel.writeInt(this.slowdownLevel2PageSize);
    }

    public IMInitV2SlowdownConfig() {
        this.slowdownLevel1PageSize = -1;
        this.slowdownLevel1Duration = -1;
        this.slowdownLevel2Duration = -1;
        this.slowdownLevel2PageSize = -1;
    }

    public IMInitV2SlowdownConfig(Parcel parcel) {
        boolean z;
        this.slowdownLevel1PageSize = -1;
        this.slowdownLevel1Duration = -1;
        this.slowdownLevel2Duration = -1;
        this.slowdownLevel2PageSize = -1;
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.enableSlowdown = z;
        this.slowdownLevel1PageSize = parcel.readInt();
        this.slowdownLevel1Duration = parcel.readInt();
        this.slowdownLevel2Duration = parcel.readInt();
        this.slowdownLevel2PageSize = parcel.readInt();
    }
}
