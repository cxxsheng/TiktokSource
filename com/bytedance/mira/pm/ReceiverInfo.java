package com.bytedance.mira.pm;

import android.content.IntentFilter;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.bytedance.mira.pm.ReceiverInfo;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class ReceiverInfo implements Parcelable {
    public static final Parcelable.Creator<ReceiverInfo> CREATOR = new Parcelable.Creator<ReceiverInfo>() { // from class: X.0HrF
        @Override // android.os.Parcelable.Creator
        public final ReceiverInfo[] newArray(int i) {
            return new ReceiverInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ReceiverInfo createFromParcel(Parcel parcel) {
            return new ReceiverInfo(parcel);
        }
    };
    public final String a;
    public final List<IntentFilter> b;
    public final boolean c;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public ReceiverInfo(Parcel parcel) {
        this.a = "";
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        this.c = false;
        this.a = parcel.readString();
        parcel.readList(arrayList, IntentFilter.class.getClassLoader());
        this.c = parcel.readInt() == 1;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeList(this.b);
        parcel.writeInt(this.c ? 1 : 0);
    }

    public ReceiverInfo(String str, List<IntentFilter> list, boolean z) {
        this.a = "";
        this.b = new ArrayList();
        this.c = false;
        if (!TextUtils.isEmpty(str)) {
            this.a = str;
        }
        if (((ArrayList) list).size() > 0) {
            this.b = list;
        }
        this.c = z;
    }
}
