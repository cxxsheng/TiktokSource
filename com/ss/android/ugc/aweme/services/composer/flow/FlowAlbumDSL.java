package com.ss.android.ugc.aweme.services.composer.flow;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class FlowAlbumDSL extends FlowAlbum implements Slab {
    public static final Parcelable.Creator<FlowAlbumDSL> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<FlowAlbumDSL> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FlowAlbumDSL createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new FlowAlbumDSL();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FlowAlbumDSL[] newArray(int i) {
            return new FlowAlbumDSL[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.FlowAlbum, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.FlowAlbum, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public FlowAlbumDSL() {
        super(null, null, null);
    }

    public final FlowControl back(Function1<? super FlowControlDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FlowControlDSL flowControlDSL = new FlowControlDSL();
        init.invoke(flowControlDSL);
        setBackFlowControl(flowControlDSL);
        return flowControlDSL;
    }

    public final FlowControl init(Function1<? super FlowControlDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FlowControlDSL flowControlDSL = new FlowControlDSL();
        init.invoke(flowControlDSL);
        setInitFlowControl(flowControlDSL);
        return flowControlDSL;
    }

    public final FlowControl next(Function1<? super FlowControlDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FlowControlDSL flowControlDSL = new FlowControlDSL();
        init.invoke(flowControlDSL);
        setNextFlowControl(flowControlDSL);
        return flowControlDSL;
    }
}
