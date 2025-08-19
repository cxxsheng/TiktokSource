package com.ss.ugc.aweme.creation.base;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.base.InteractArea;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class InteractArea implements Parcelable, Serializable {
    public static final Parcelable.Creator<InteractArea> CREATOR = new Parcelable.Creator<InteractArea>() { // from class: X.0FlF
        @Override // android.os.Parcelable.Creator
        public final InteractArea[] newArray(int i) {
            return new InteractArea[i];
        }

        @Override // android.os.Parcelable.Creator
        public final InteractArea createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(parcel.readParcelable(InteractArea.class.getClassLoader()));
            }
            return new InteractArea(arrayList);
        }
    };

    @SerializedName("areas")
    public List<Area> areas;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<Area> list = this.areas;
        dest.writeInt(list.size());
        Iterator<Area> it = list.iterator();
        while (it.hasNext()) {
            dest.writeParcelable(it.next(), i);
        }
    }

    public final List<Area> getAreas() {
        return this.areas;
    }

    public InteractArea() {
        this(new ArrayList());
    }

    public final void setAreas(List<Area> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.areas = list;
    }

    public InteractArea(List<Area> areas) {
        Intrinsics.checkNotNullParameter(areas, "areas");
        this.areas = areas;
    }
}
