package com.ss.android.ugc.aweme.shortvideo.editmodel;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.editmodel.UGCFusionAIIntentExtra;
import com.ss.android.ugc.aweme.shortvideo.editmodel.UGCFusionResultAlgorithmLabel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class UGCFusionAIIntentExtra implements Parcelable, Serializable {
    public static final Parcelable.Creator<UGCFusionAIIntentExtra> CREATOR = new Parcelable.Creator<UGCFusionAIIntentExtra>() { // from class: X.0Fp2
        @Override // android.os.Parcelable.Creator
        public final UGCFusionAIIntentExtra[] newArray(int i) {
            return new UGCFusionAIIntentExtra[i];
        }

        @Override // android.os.Parcelable.Creator
        public final UGCFusionAIIntentExtra createFromParcel(Parcel parcel) {
            UGCFusionResultAlgorithmLabel uGCFusionResultAlgorithmLabelCreateFromParcel;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() == 0) {
                uGCFusionResultAlgorithmLabelCreateFromParcel = null;
            } else {
                uGCFusionResultAlgorithmLabelCreateFromParcel = UGCFusionResultAlgorithmLabel.CREATOR.createFromParcel(parcel);
            }
            return new UGCFusionAIIntentExtra(uGCFusionResultAlgorithmLabelCreateFromParcel);
        }
    };

    @SerializedName("algorithm_label")
    public final UGCFusionResultAlgorithmLabel algorithmLabel;

    public final UGCFusionAIIntentExtra copy(UGCFusionResultAlgorithmLabel uGCFusionResultAlgorithmLabel) {
        return new UGCFusionAIIntentExtra(uGCFusionResultAlgorithmLabel);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof UGCFusionAIIntentExtra) && Intrinsics.areEqual(this.algorithmLabel, ((UGCFusionAIIntentExtra) obj).algorithmLabel);
    }

    public int hashCode() {
        UGCFusionResultAlgorithmLabel uGCFusionResultAlgorithmLabel = this.algorithmLabel;
        if (uGCFusionResultAlgorithmLabel == null) {
            return 0;
        }
        return uGCFusionResultAlgorithmLabel.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UGCFusionAIIntentExtra(algorithmLabel=");
        sb.append(this.algorithmLabel);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        UGCFusionResultAlgorithmLabel uGCFusionResultAlgorithmLabel = this.algorithmLabel;
        if (uGCFusionResultAlgorithmLabel == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            uGCFusionResultAlgorithmLabel.writeToParcel(dest, i);
        }
    }

    public final UGCFusionResultAlgorithmLabel getAlgorithmLabel() {
        return this.algorithmLabel;
    }

    public UGCFusionAIIntentExtra() {
        this(null);
    }

    public UGCFusionAIIntentExtra(UGCFusionResultAlgorithmLabel uGCFusionResultAlgorithmLabel) {
        this.algorithmLabel = uGCFusionResultAlgorithmLabel;
    }
}
