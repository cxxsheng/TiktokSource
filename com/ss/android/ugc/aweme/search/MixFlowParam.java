package com.ss.android.ugc.aweme.search;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class MixFlowParam implements Serializable, Parcelable {
    public static final Parcelable.Creator<MixFlowParam> CREATOR = new C445510HSg(MixFlowParam.class);
    public final String eventType;
    public final String from;

    public MixFlowParam(Parcel parcel) {
        this.eventType = parcel.readString();
        this.from = parcel.readString();
    }

    public final Object[] LIZ() {
        return new Object[]{this.eventType, this.from};
    }

    public final MixFlowParam copy(String eventType, String from) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(from, "from");
        return new MixFlowParam(eventType, from);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MixFlowParam) {
            return CheckNpe.checkEqual(((MixFlowParam) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("MixFlowParam:%s,%s", LIZ());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.eventType);
        parcel.writeString(this.from);
    }

    public final String getEventType() {
        return this.eventType;
    }

    public final String getFrom() {
        return this.from;
    }

    public MixFlowParam(String eventType, String from) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(from, "from");
        this.eventType = eventType;
        this.from = from;
    }
}
