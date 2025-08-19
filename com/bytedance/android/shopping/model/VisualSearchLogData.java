package com.bytedance.android.shopping.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.shopping.model.VisualSearchLogData;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class VisualSearchLogData implements Parcelable {
    public static final Parcelable.Creator<VisualSearchLogData> CREATOR = new Parcelable.Creator<VisualSearchLogData>() { // from class: X.1Dlk
        @Override // android.os.Parcelable.Creator
        public final VisualSearchLogData[] newArray(int i) {
            return new VisualSearchLogData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VisualSearchLogData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new VisualSearchLogData(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }
    };
    public final String enterFrom;
    public final String groupId;
    public final String labLuckPigObjString;
    public final String sessionId;

    private Object[] getObjects() {
        return new Object[]{this.groupId, this.sessionId, this.enterFrom, this.labLuckPigObjString};
    }

    public final VisualSearchLogData copy(String groupId, String sessionId, String enterFrom, String labLuckPigObjString) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(labLuckPigObjString, "labLuckPigObjString");
        return new VisualSearchLogData(groupId, sessionId, enterFrom, labLuckPigObjString);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof VisualSearchLogData) {
            return CheckNpe.checkEqual(((VisualSearchLogData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("VisualSearchLogData:%s,%s,%s,%s", getObjects());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.groupId);
        dest.writeString(this.sessionId);
        dest.writeString(this.enterFrom);
        dest.writeString(this.labLuckPigObjString);
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final String getLabLuckPigObjString() {
        return this.labLuckPigObjString;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public VisualSearchLogData() {
        this("", "", "", "");
    }

    public VisualSearchLogData(String groupId, String sessionId, String enterFrom, String labLuckPigObjString) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(labLuckPigObjString, "labLuckPigObjString");
        this.groupId = groupId;
        this.sessionId = sessionId;
        this.enterFrom = enterFrom;
        this.labLuckPigObjString = labLuckPigObjString;
    }
}
