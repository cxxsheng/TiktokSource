package com.ss.ugc.aweme.editflowcontrol;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.editflowcontrol.EditFlowControl;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class EditFlowControl implements Parcelable, Serializable {
    public static final Parcelable.Creator<EditFlowControl> CREATOR = new Parcelable.Creator<EditFlowControl>() { // from class: X.0zy9
        @Override // android.os.Parcelable.Creator
        public final EditFlowControl[] newArray(int i) {
            return new EditFlowControl[i];
        }

        @Override // android.os.Parcelable.Creator
        public final EditFlowControl createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new EditFlowControl(parcel.readString());
        }
    };

    @SerializedName("actionTitle")
    public String actiontitle;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.actiontitle);
    }

    public final String getActiontitle() {
        return this.actiontitle;
    }

    public EditFlowControl() {
        this(null);
    }

    public final void setActiontitle(String str) {
        this.actiontitle = str;
    }

    public EditFlowControl(String str) {
        this.actiontitle = str;
    }
}
