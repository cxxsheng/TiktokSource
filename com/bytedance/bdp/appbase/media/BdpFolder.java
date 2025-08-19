package com.bytedance.bdp.appbase.media;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.bdp.appbase.media.BdpFolder;
import java.util.ArrayList;

/* loaded from: classes30.dex */
public class BdpFolder implements Parcelable {
    public static final Parcelable.Creator<BdpFolder> CREATOR = new Parcelable.Creator<BdpFolder>() { // from class: X.0wN1
        @Override // android.os.Parcelable.Creator
        public final BdpFolder[] newArray(int i) {
            return new BdpFolder[i];
        }

        @Override // android.os.Parcelable.Creator
        public final BdpFolder createFromParcel(Parcel parcel) {
            return new BdpFolder(parcel);
        }
    };
    public final String a;
    public final int b;
    public final ArrayList<BdpMediaEntity> c;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final void LIZ(BdpMediaEntity bdpMediaEntity) {
        this.c.add(bdpMediaEntity);
    }

    public BdpFolder(String str) {
        this.c = new ArrayList<>();
        this.a = str;
    }

    public BdpFolder(Parcel parcel) {
        this.c = new ArrayList<>();
        this.a = parcel.readString();
        this.b = parcel.readInt();
        this.c = parcel.createTypedArrayList(BdpMediaEntity.CREATOR);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeInt(this.b);
        parcel.writeTypedList(this.c);
    }
}
