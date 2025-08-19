package com.bytedance.creativex.mediaimport.view.internal.pager;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.creativex.mediaimport.view.internal.pager.ConcatenateAdapter;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public interface ConcatenateAdapter {
    boolean LIZ(Object obj);

    public static final class ConcatenateState implements Parcelable {
        public static final Parcelable.Creator<ConcatenateState> CREATOR = new Parcelable.Creator<ConcatenateState>() { // from class: X.0Fkh
            @Override // android.os.Parcelable.Creator
            public final ConcatenateAdapter.ConcatenateState[] newArray(int i) {
                return new ConcatenateAdapter.ConcatenateState[i];
            }

            @Override // android.os.Parcelable.Creator
            public final ConcatenateAdapter.ConcatenateState createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                int i = parcel.readInt();
                ArrayList arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(parcel.readParcelable(ConcatenateAdapter.ConcatenateState.class.getClassLoader()));
                }
                return new ConcatenateAdapter.ConcatenateState(arrayList);
            }
        };
        public final List<Parcelable> a;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            List<Parcelable> list = this.a;
            dest.writeInt(list.size());
            Iterator<Parcelable> it = list.iterator();
            while (it.hasNext()) {
                dest.writeParcelable(it.next(), i);
            }
        }

        public final int hashCode() {
            return Objects.hash(this.a);
        }

        public final String toString() {
            return CheckNpe.toStringFormat("ConcatenateAdapter$ConcatenateState:%s", this.a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public ConcatenateState(List<? extends Parcelable> states) {
            Intrinsics.checkNotNullParameter(states, "states");
            this.a = states;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ConcatenateState)) {
                return false;
            }
            return CheckNpe.checkEqual(new Object[]{((ConcatenateState) obj).a}, new Object[]{this.a});
        }
    }
}
