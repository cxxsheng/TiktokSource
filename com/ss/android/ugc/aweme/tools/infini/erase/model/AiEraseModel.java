package com.ss.android.ugc.aweme.tools.infini.erase.model;

import X.C1096950eXi;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.tools.infini.erase.model.AiEraseModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class AiEraseModel implements Parcelable, Serializable {
    public static final long serialVersionUID = 1;
    public boolean isAiSelectUsed;
    public boolean isManualSelectUsed;
    public static final C1096950eXi Companion = new Object() { // from class: X.0eXi
    };
    public static final Parcelable.Creator<AiEraseModel> CREATOR = new Parcelable.Creator<AiEraseModel>() { // from class: X.0eXh
        @Override // android.os.Parcelable.Creator
        public final AiEraseModel[] newArray(int i) {
            return new AiEraseModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AiEraseModel createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            boolean z2 = true;
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            if (parcel.readInt() == 0) {
                z2 = false;
            }
            return new AiEraseModel(z, z2);
        }
    };

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.isManualSelectUsed), Boolean.valueOf(this.isAiSelectUsed)};
    }

    public final AiEraseModel copy(boolean z, boolean z2) {
        return new AiEraseModel(z, z2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AiEraseModel) {
            return CheckNpe.checkEqual(((AiEraseModel) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AiEraseModel:%s,%s", LIZ());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.isManualSelectUsed ? 1 : 0);
        dest.writeInt(this.isAiSelectUsed ? 1 : 0);
    }

    public final boolean isAiSelectUsed() {
        return this.isAiSelectUsed;
    }

    public final boolean isManualSelectUsed() {
        return this.isManualSelectUsed;
    }

    public AiEraseModel() {
        this(false, false);
    }

    public final void setAiSelectUsed(boolean z) {
        this.isAiSelectUsed = z;
    }

    public final void setManualSelectUsed(boolean z) {
        this.isManualSelectUsed = z;
    }

    public AiEraseModel(boolean z, boolean z2) {
        this.isManualSelectUsed = z;
        this.isAiSelectUsed = z2;
    }
}
