package com.ss.android.ugc.aweme.aigc.utils;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.aigc.utils.AigcFeedBackInput;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class AigcFeedBackInput implements Parcelable, Serializable {
    public static final Parcelable.Creator<AigcFeedBackInput> CREATOR = new Parcelable.Creator<AigcFeedBackInput>() { // from class: X.0TQE
        @Override // android.os.Parcelable.Creator
        public final AigcFeedBackInput[] newArray(int i) {
            return new AigcFeedBackInput[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AigcFeedBackInput createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AigcFeedBackInput(parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("event_info")
    public final String eventInfo;

    @SerializedName("event_name")
    public final String eventName;

    private Object[] getObjects() {
        return new Object[]{this.eventName, this.eventInfo};
    }

    public final AigcFeedBackInput copy(String eventName, String eventInfo) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventInfo, "eventInfo");
        return new AigcFeedBackInput(eventName, eventInfo);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AigcFeedBackInput) {
            return CheckNpe.checkEqual(((AigcFeedBackInput) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AigcFeedBackInput:%s,%s", getObjects());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.eventName);
        dest.writeString(this.eventInfo);
    }

    public final String getEventInfo() {
        return this.eventInfo;
    }

    public final String getEventName() {
        return this.eventName;
    }

    public AigcFeedBackInput() {
        this("", "");
    }

    public AigcFeedBackInput(String eventName, String eventInfo) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventInfo, "eventInfo");
        this.eventName = eventName;
        this.eventInfo = eventInfo;
    }
}
