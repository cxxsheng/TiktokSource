package com.ss.ugc.aweme.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.common.CommentSocialModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class CommentSocialModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<CommentSocialModel> CREATOR = new Parcelable.Creator<CommentSocialModel>() { // from class: X.0T9x
        @Override // android.os.Parcelable.Creator
        public final CommentSocialModel[] newArray(int i) {
            return new CommentSocialModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CommentSocialModel createFromParcel(Parcel parcel) {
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
            return new CommentSocialModel(boolValueOf);
        }
    };

    @SerializedName("is_allow_ai_clone")
    public Boolean isAllowAiClone;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        int iBooleanValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        Boolean bool = this.isAllowAiClone;
        if (bool == null) {
            iBooleanValue = 0;
        } else {
            dest.writeInt(1);
            iBooleanValue = bool.booleanValue();
        }
        dest.writeInt(iBooleanValue);
    }

    public final Boolean isAllowAiClone() {
        return this.isAllowAiClone;
    }

    public CommentSocialModel() {
        this(null);
    }

    public final void setAllowAiClone(Boolean bool) {
        this.isAllowAiClone = bool;
    }

    public CommentSocialModel(Boolean bool) {
        this.isAllowAiClone = bool;
    }
}
