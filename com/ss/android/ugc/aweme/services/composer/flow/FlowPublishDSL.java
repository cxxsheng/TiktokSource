package com.ss.android.ugc.aweme.services.composer.flow;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class FlowPublishDSL extends FlowPublish implements Slab {
    public static final Parcelable.Creator<FlowPublishDSL> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<FlowPublishDSL> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FlowPublishDSL createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new FlowPublishDSL();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FlowPublishDSL[] newArray(int i) {
            return new FlowPublishDSL[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.FlowPublish, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.FlowPublish, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public FlowPublishDSL() {
        super(null, null, null, null, null, null);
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

    public final FlowControl preview(Function1<? super FlowControlDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FlowControlDSL flowControlDSL = new FlowControlDSL();
        init.invoke(flowControlDSL);
        setPreviewFlowControl(flowControlDSL);
        return flowControlDSL;
    }
}
