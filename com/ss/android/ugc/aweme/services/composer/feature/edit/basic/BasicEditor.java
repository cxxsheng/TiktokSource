package com.ss.android.ugc.aweme.services.composer.feature.edit.basic;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class BasicEditor implements Parcelable, Serializable {
    public static final Parcelable.Creator<BasicEditor> CREATOR = new Creator();

    @SerializedName("enable_set_anim")
    public boolean enableAnim;

    @SerializedName("enter_anim")
    public int enterAnim;

    @SerializedName("exit_anim")
    public int exitAnim;

    @SerializedName("finishButtonTitle")
    public String finishbuttontitle;

    public static final class Creator implements Parcelable.Creator<BasicEditor> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BasicEditor createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new BasicEditor(parcel.readString(), parcel.readInt() != 0, parcel.readInt(), parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BasicEditor[] newArray(int i) {
            return new BasicEditor[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.finishbuttontitle);
        dest.writeInt(this.enableAnim ? 1 : 0);
        dest.writeInt(this.enterAnim);
        dest.writeInt(this.exitAnim);
    }

    public final boolean getEnableAnim() {
        return this.enableAnim;
    }

    public final int getEnterAnim() {
        return this.enterAnim;
    }

    public final int getExitAnim() {
        return this.exitAnim;
    }

    public final String getFinishbuttontitle() {
        return this.finishbuttontitle;
    }

    public BasicEditor() {
        this(null, false, 0, 0);
    }

    public final void setEnableAnim(boolean z) {
        this.enableAnim = z;
    }

    public final void setEnterAnim(int i) {
        this.enterAnim = i;
    }

    public final void setExitAnim(int i) {
        this.exitAnim = i;
    }

    public final void setFinishbuttontitle(String str) {
        this.finishbuttontitle = str;
    }

    public BasicEditor(String str, boolean z, int i, int i2) {
        this.finishbuttontitle = str;
        this.enableAnim = z;
        this.enterAnim = i;
        this.exitAnim = i2;
    }
}
