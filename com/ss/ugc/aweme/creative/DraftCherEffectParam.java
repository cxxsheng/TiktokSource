package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.DraftCherEffectParam;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class DraftCherEffectParam implements Parcelable, Serializable {
    public static final Parcelable.Creator<DraftCherEffectParam> CREATOR = new Parcelable.Creator<DraftCherEffectParam>() { // from class: X.0FgF
        @Override // android.os.Parcelable.Creator
        public final DraftCherEffectParam[] newArray(int i) {
            return new DraftCherEffectParam[i];
        }

        @Override // android.os.Parcelable.Creator
        public final DraftCherEffectParam createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(Double.valueOf(parcel.readDouble()));
            }
            int i3 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                arrayList2.add(Boolean.valueOf(z));
            }
            return new DraftCherEffectParam(arrayListCreateStringArrayList, arrayList, arrayList2);
        }
    };

    @SerializedName("duration")
    public List<Double> duration;

    @SerializedName("matrix")
    public List<String> matrix;

    @SerializedName("seg_user_cher")
    public List<Boolean> segUserCher;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeStringList(this.matrix);
        List<Double> list = this.duration;
        dest.writeInt(list.size());
        Iterator<Double> it = list.iterator();
        while (it.hasNext()) {
            dest.writeDouble(it.next().doubleValue());
        }
        List<Boolean> list2 = this.segUserCher;
        dest.writeInt(list2.size());
        Iterator<Boolean> it2 = list2.iterator();
        while (it2.hasNext()) {
            dest.writeInt(it2.next().booleanValue() ? 1 : 0);
        }
    }

    public final List<Double> getDuration() {
        return this.duration;
    }

    public final List<String> getMatrix() {
        return this.matrix;
    }

    public final List<Boolean> getSegUserCher() {
        return this.segUserCher;
    }

    public DraftCherEffectParam() {
        this(new ArrayList(), new ArrayList(), new ArrayList());
    }

    public final void setDuration(List<Double> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.duration = list;
    }

    public final void setMatrix(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.matrix = list;
    }

    public final void setSegUserCher(List<Boolean> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.segUserCher = list;
    }

    public DraftCherEffectParam(List<String> matrix, List<Double> duration, List<Boolean> segUserCher) {
        Intrinsics.checkNotNullParameter(matrix, "matrix");
        Intrinsics.checkNotNullParameter(duration, "duration");
        Intrinsics.checkNotNullParameter(segUserCher, "segUserCher");
        this.matrix = matrix;
        this.duration = duration;
        this.segUserCher = segUserCher;
    }
}
