package com.minigame.merge.miniapp.business.permission;

import android.os.Parcel;
import android.os.Parcelable;
import com.minigame.merge.miniapp.business.permission.MultiplePermissionEntity;
import java.util.List;

/* loaded from: classes4.dex */
public class MultiplePermissionEntity implements Parcelable {
    public static final Parcelable.Creator<MultiplePermissionEntity> CREATOR = new Parcelable.Creator<MultiplePermissionEntity>() { // from class: X.0JM7
        @Override // android.os.Parcelable.Creator
        public final MultiplePermissionEntity[] newArray(int i) {
            return new MultiplePermissionEntity[i];
        }

        @Override // android.os.Parcelable.Creator
        public final MultiplePermissionEntity createFromParcel(Parcel parcel) {
            return new MultiplePermissionEntity(parcel);
        }
    };
    public final boolean a;
    public final List<String> b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public MultiplePermissionEntity(Parcel parcel) {
        boolean z;
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.a = z;
        this.b = parcel.createStringArrayList();
    }

    public MultiplePermissionEntity(boolean z, List<String> list) {
        this.a = z;
        this.b = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.a ? (byte) 1 : (byte) 0);
        parcel.writeStringList(this.b);
    }
}
