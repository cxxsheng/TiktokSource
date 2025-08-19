package com.bytedance.scene.group;

import X.C2273811DsW;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.scene.Scene;
import com.bytedance.scene.group.GroupRecord;

/* loaded from: classes46.dex */
public class GroupRecord implements Parcelable {
    public static final Parcelable.Creator<GroupRecord> CREATOR = new Parcelable.Creator<GroupRecord>() { // from class: X.1Du8
        @Override // android.os.Parcelable.Creator
        public final GroupRecord[] newArray(int i) {
            return new GroupRecord[i];
        }

        @Override // android.os.Parcelable.Creator
        public final GroupRecord createFromParcel(Parcel parcel) {
            return new GroupRecord(parcel);
        }
    };
    public int a;
    public Scene b;
    public String c;
    public boolean d;
    public final boolean e;
    public String f;
    public Bundle g;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public GroupRecord() {
        this.a = -1;
    }

    public GroupRecord(Parcel parcel) {
        boolean z;
        this.a = -1;
        this.a = parcel.readInt();
        String string = parcel.readString();
        C2273811DsW.LJI(string, "tag not found in Parcel");
        this.c = string;
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.d = z;
        this.e = parcel.readByte() != 0;
        String string2 = parcel.readString();
        C2273811DsW.LJI(string2, "class name not found in Parcel");
        this.f = string2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeString(this.c);
        parcel.writeByte(this.d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.e ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f);
    }
}
