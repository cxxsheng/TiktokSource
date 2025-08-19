package com.ss.android.ugc.aweme.shortvideo.cocreate.creatoredit;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.shortvideo.cocreate.creatoredit.ICoCreatorEditActivityLauncher$PageResult;
import com.ss.ugc.aweme.creative.CoCreatorModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class ICoCreatorEditActivityLauncher$PageResult implements Parcelable {
    public static final Parcelable.Creator<ICoCreatorEditActivityLauncher$PageResult> CREATOR = new Parcelable.Creator<ICoCreatorEditActivityLauncher$PageResult>() { // from class: X.0FgI
        @Override // android.os.Parcelable.Creator
        public final ICoCreatorEditActivityLauncher$PageResult[] newArray(int i) {
            return new ICoCreatorEditActivityLauncher$PageResult[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ICoCreatorEditActivityLauncher$PageResult createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(parcel.readParcelable(ICoCreatorEditActivityLauncher$PageResult.class.getClassLoader()));
            }
            return new ICoCreatorEditActivityLauncher$PageResult(arrayList);
        }
    };
    public List<CoCreatorModel> selectedResult;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<CoCreatorModel> list = this.selectedResult;
        dest.writeInt(list.size());
        Iterator<CoCreatorModel> it = list.iterator();
        while (it.hasNext()) {
            dest.writeParcelable(it.next(), i);
        }
    }

    public final List<CoCreatorModel> getSelectedResult() {
        return this.selectedResult;
    }

    public final void setSelectedResult(List<CoCreatorModel> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.selectedResult = list;
    }

    public ICoCreatorEditActivityLauncher$PageResult(List<CoCreatorModel> selectedResult) {
        Intrinsics.checkNotNullParameter(selectedResult, "selectedResult");
        this.selectedResult = selectedResult;
    }
}
