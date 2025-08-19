package com.ss.android.ugc.aweme.shortvideo.aigc.model.ret;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.aigc.model.ret.AigcEnhanceAlgorithmModel;
import com.ss.android.ugc.aweme.shortvideo.aigc.model.ret.AigcEnhanceAlgorithmResult;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class AigcEnhanceAlgorithmResult implements Parcelable, Serializable {
    public static final Parcelable.Creator<AigcEnhanceAlgorithmResult> CREATOR = new Parcelable.Creator<AigcEnhanceAlgorithmResult>() { // from class: X.0eYn
        @Override // android.os.Parcelable.Creator
        public final AigcEnhanceAlgorithmResult[] newArray(int i) {
            return new AigcEnhanceAlgorithmResult[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AigcEnhanceAlgorithmResult createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(AigcEnhanceAlgorithmModel.CREATOR.createFromParcel(parcel));
            }
            return new AigcEnhanceAlgorithmResult(arrayList);
        }
    };

    @SerializedName("models")
    public final List<AigcEnhanceAlgorithmModel> models;

    private Object[] getObjects() {
        return new Object[]{this.models};
    }

    public final AigcEnhanceAlgorithmResult copy(List<AigcEnhanceAlgorithmModel> models) {
        Intrinsics.checkNotNullParameter(models, "models");
        return new AigcEnhanceAlgorithmResult(models);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AigcEnhanceAlgorithmResult) {
            return CheckNpe.checkEqual(((AigcEnhanceAlgorithmResult) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AigcEnhanceAlgorithmResult:%s", getObjects());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<AigcEnhanceAlgorithmModel> list = this.models;
        dest.writeInt(list.size());
        Iterator<AigcEnhanceAlgorithmModel> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, i);
        }
    }

    public final List<AigcEnhanceAlgorithmModel> getModels() {
        return this.models;
    }

    public AigcEnhanceAlgorithmResult() {
        this(CollectionsKt__CollectionsKt.emptyList());
    }

    public AigcEnhanceAlgorithmResult(List<AigcEnhanceAlgorithmModel> models) {
        Intrinsics.checkNotNullParameter(models, "models");
        this.models = models;
    }
}
