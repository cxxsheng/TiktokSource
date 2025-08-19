package com.ss.ugc.aweme.creation;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.LandingStrategy;
import com.ss.ugc.aweme.creation.ToastTypeAfterPublish;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class LandingStrategy implements Parcelable, Serializable {
    public static final Parcelable.Creator<LandingStrategy> CREATOR = new Parcelable.Creator<LandingStrategy>() { // from class: X.0L6A
        @Override // android.os.Parcelable.Creator
        public final LandingStrategy[] newArray(int i) {
            return new LandingStrategy[i];
        }

        @Override // android.os.Parcelable.Creator
        public final LandingStrategy createFromParcel(Parcel parcel) {
            boolean z;
            ToastTypeAfterPublish toastTypeAfterPublishValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            String string = parcel.readString();
            if (parcel.readInt() == 0) {
                toastTypeAfterPublishValueOf = null;
            } else {
                toastTypeAfterPublishValueOf = ToastTypeAfterPublish.valueOf(parcel.readString());
            }
            return new LandingStrategy(z, string, toastTypeAfterPublishValueOf);
        }
    };

    @SerializedName("no_landing")
    public boolean noLanding;

    @SerializedName("scheme")
    public String scheme;

    @SerializedName("toast_type_after_publish")
    public ToastTypeAfterPublish toastTypeAfterPublish;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.noLanding ? 1 : 0);
        dest.writeString(this.scheme);
        ToastTypeAfterPublish toastTypeAfterPublish = this.toastTypeAfterPublish;
        if (toastTypeAfterPublish == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(toastTypeAfterPublish.name());
        }
    }

    public final boolean getNoLanding() {
        return this.noLanding;
    }

    public final String getScheme() {
        return this.scheme;
    }

    public final ToastTypeAfterPublish getToastTypeAfterPublish() {
        return this.toastTypeAfterPublish;
    }

    public LandingStrategy() {
        this(false, null, null);
    }

    public final void setNoLanding(boolean z) {
        this.noLanding = z;
    }

    public final void setScheme(String str) {
        this.scheme = str;
    }

    public final void setToastTypeAfterPublish(ToastTypeAfterPublish toastTypeAfterPublish) {
        this.toastTypeAfterPublish = toastTypeAfterPublish;
    }

    public LandingStrategy(boolean z, String str, ToastTypeAfterPublish toastTypeAfterPublish) {
        this.noLanding = z;
        this.scheme = str;
        this.toastTypeAfterPublish = toastTypeAfterPublish;
    }
}
