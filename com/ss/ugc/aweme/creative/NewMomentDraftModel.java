package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.NewMomentDraftModel;
import com.ss.ugc.aweme.creative.NewMomentSpringParam;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class NewMomentDraftModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<NewMomentDraftModel> CREATOR = new Parcelable.Creator<NewMomentDraftModel>() { // from class: X.0RBq
        @Override // android.os.Parcelable.Creator
        public final NewMomentDraftModel[] newArray(int i) {
            return new NewMomentDraftModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final NewMomentDraftModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new NewMomentDraftModel((NewMomentSpringParam) parcel.readParcelable(NewMomentDraftModel.class.getClassLoader()));
        }
    };

    @SerializedName("spring_param")
    public NewMomentSpringParam springParam;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.springParam, i);
    }

    public final NewMomentSpringParam getSpringParam() {
        return this.springParam;
    }

    public NewMomentDraftModel() {
        this(null);
    }

    public final void setSpringParam(NewMomentSpringParam newMomentSpringParam) {
        this.springParam = newMomentSpringParam;
    }

    public NewMomentDraftModel(NewMomentSpringParam newMomentSpringParam) {
        this.springParam = newMomentSpringParam;
    }
}
