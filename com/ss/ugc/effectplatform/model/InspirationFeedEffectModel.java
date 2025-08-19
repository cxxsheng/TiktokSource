package com.ss.ugc.effectplatform.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.effectplatform.model.InspirationFeedEffectModel;
import com.ss.ugc.effectplatform.model.InspirationModel;
import com.ss.ugc.effectplatform.model.MaterialModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class InspirationFeedEffectModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<InspirationFeedEffectModel> CREATOR = new Parcelable.Creator<InspirationFeedEffectModel>() { // from class: X.0Fg8
        @Override // android.os.Parcelable.Creator
        public final InspirationFeedEffectModel[] newArray(int i) {
            return new InspirationFeedEffectModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final InspirationFeedEffectModel createFromParcel(Parcel parcel) {
            InspirationModel inspirationModelCreateFromParcel;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            ArrayList arrayList = null;
            if (parcel.readInt() == 0) {
                inspirationModelCreateFromParcel = null;
            } else {
                inspirationModelCreateFromParcel = InspirationModel.CREATOR.createFromParcel(parcel);
            }
            InspirationModel inspirationModel = inspirationModelCreateFromParcel;
            if (parcel.readInt() != 0) {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(MaterialModel.CREATOR.createFromParcel(parcel));
                }
            }
            return new InspirationFeedEffectModel(inspirationModel, arrayList);
        }
    };
    public InspirationModel aweme;
    public List<MaterialModel> materials;

    public final InspirationFeedEffectModel copy(InspirationModel inspirationModel, List<MaterialModel> list) {
        return new InspirationFeedEffectModel(inspirationModel, list);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InspirationFeedEffectModel)) {
            return false;
        }
        InspirationFeedEffectModel inspirationFeedEffectModel = (InspirationFeedEffectModel) obj;
        return Intrinsics.areEqual(this.aweme, inspirationFeedEffectModel.aweme) && Intrinsics.areEqual(this.materials, inspirationFeedEffectModel.materials);
    }

    public int hashCode() {
        InspirationModel inspirationModel = this.aweme;
        int iHashCode = (inspirationModel == null ? 0 : inspirationModel.hashCode()) * 31;
        List<MaterialModel> list = this.materials;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InspirationFeedEffectModel(aweme=");
        sb.append(this.aweme);
        sb.append(", materials=");
        sb.append(this.materials);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i) {
        Intrinsics.checkNotNullParameter(out, "out");
        InspirationModel inspirationModel = this.aweme;
        if (inspirationModel == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            inspirationModel.writeToParcel(out, i);
        }
        List<MaterialModel> list = this.materials;
        if (list == null) {
            out.writeInt(0);
            return;
        }
        out.writeInt(1);
        out.writeInt(list.size());
        Iterator<MaterialModel> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(out, i);
        }
    }

    public final InspirationModel getAweme() {
        return this.aweme;
    }

    public final List<MaterialModel> getMaterials() {
        return this.materials;
    }

    public InspirationFeedEffectModel() {
        this(null, null);
    }

    public final void setAweme(InspirationModel inspirationModel) {
        this.aweme = inspirationModel;
    }

    public final void setMaterials(List<MaterialModel> list) {
        this.materials = list;
    }

    public InspirationFeedEffectModel(InspirationModel inspirationModel, List<MaterialModel> list) {
        this.aweme = inspirationModel;
        this.materials = list;
    }
}
