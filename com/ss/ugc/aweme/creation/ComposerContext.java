package com.ss.ugc.aweme.creation;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.ComposerContext;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class ComposerContext implements Parcelable, Serializable {
    public static final Parcelable.Creator<ComposerContext> CREATOR = new Parcelable.Creator<ComposerContext>() { // from class: X.0zy2
        @Override // android.os.Parcelable.Creator
        public final ComposerContext[] newArray(int i) {
            return new ComposerContext[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ComposerContext createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ComposerContext(parcel.readString());
        }
    };

    @SerializedName("creation_id")
    public String creationId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.creationId);
    }

    public final String getCreationId() {
        return this.creationId;
    }

    public ComposerContext() {
        this(null);
    }

    public final void setCreationId(String str) {
        this.creationId = str;
    }

    public ComposerContext(String str) {
        this.creationId = str;
    }
}
