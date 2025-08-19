package com.ss.android.ugc.aweme.services.composer.flow;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class FlowControlDSL extends FlowControl implements Slab {
    public static final Parcelable.Creator<FlowControlDSL> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<FlowControlDSL> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FlowControlDSL createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new FlowControlDSL();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FlowControlDSL[] newArray(int i) {
            return new FlowControlDSL[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.FlowControl, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.FlowControl, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public FlowControlDSL() {
        super(null, null, null, null, null, null, null, null, null, null, null);
    }
}
