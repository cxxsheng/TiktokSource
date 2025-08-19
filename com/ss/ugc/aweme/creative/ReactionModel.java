package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.reaction.ReactionParams;
import com.ss.ugc.aweme.creative.ReactionModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class ReactionModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<ReactionModel> CREATOR = new Parcelable.Creator<ReactionModel>() { // from class: X.0TOz
        @Override // android.os.Parcelable.Creator
        public final ReactionModel[] newArray(int i) {
            return new ReactionModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ReactionModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ReactionModel((ReactionParams) parcel.readParcelable(ReactionModel.class.getClassLoader()));
        }
    };

    @SerializedName("reactionParams")
    public ReactionParams reactionparams;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.reactionparams, i);
    }

    public final ReactionParams getReactionparams() {
        return this.reactionparams;
    }

    public ReactionModel() {
        this(null);
    }

    public final void setReactionparams(ReactionParams reactionParams) {
        this.reactionparams = reactionParams;
    }

    public ReactionModel(ReactionParams reactionParams) {
        this.reactionparams = reactionParams;
    }
}
