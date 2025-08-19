package com.ss.android.ugc.aweme.shortvideo.editmodel;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCNewPipelineData;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AIGCNewPipelineData implements Parcelable, Serializable {
    public static final Parcelable.Creator<AIGCNewPipelineData> CREATOR = new Parcelable.Creator<AIGCNewPipelineData>() { // from class: X.0GJM
        @Override // android.os.Parcelable.Creator
        public final AIGCNewPipelineData[] newArray(int i) {
            return new AIGCNewPipelineData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AIGCNewPipelineData createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            return new AIGCNewPipelineData(boolValueOf);
        }
    };

    @SerializedName("current_new_pipeline")
    public Boolean currentNewPipeLine;

    public final AIGCNewPipelineData copy(Boolean bool) {
        return new AIGCNewPipelineData(bool);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AIGCNewPipelineData) && Intrinsics.areEqual(this.currentNewPipeLine, ((AIGCNewPipelineData) obj).currentNewPipeLine);
    }

    public int hashCode() {
        Boolean bool = this.currentNewPipeLine;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIGCNewPipelineData(currentNewPipeLine=");
        sb.append(this.currentNewPipeLine);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        int iBooleanValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        Boolean bool = this.currentNewPipeLine;
        if (bool == null) {
            iBooleanValue = 0;
        } else {
            dest.writeInt(1);
            iBooleanValue = bool.booleanValue();
        }
        dest.writeInt(iBooleanValue);
    }

    public final Boolean getCurrentNewPipeLine() {
        return this.currentNewPipeLine;
    }

    public AIGCNewPipelineData() {
        this(Boolean.FALSE);
    }

    public final void setCurrentNewPipeLine(Boolean bool) {
        this.currentNewPipeLine = bool;
    }

    public AIGCNewPipelineData(Boolean bool) {
        this.currentNewPipeLine = bool;
    }
}
