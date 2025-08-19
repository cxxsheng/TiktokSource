package com.ss.android.ugc.aweme.services.composer.flow;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class FlowEditor implements Parcelable, Serializable {
    public static final Parcelable.Creator<FlowEditor> CREATOR = new Creator();

    @SerializedName("back_flow_control")
    public FlowControl backFlowControl;

    @SerializedName("init_flow_control")
    public FlowControl initFlowControl;

    @SerializedName("next_flow_control")
    public FlowControl nextFlowControl;

    public static final class Creator implements Parcelable.Creator<FlowEditor> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FlowEditor createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new FlowEditor((FlowControl) parcel.readParcelable(FlowEditor.class.getClassLoader()), (FlowControl) parcel.readParcelable(FlowEditor.class.getClassLoader()), (FlowControl) parcel.readParcelable(FlowEditor.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FlowEditor[] newArray(int i) {
            return new FlowEditor[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.backFlowControl, i);
        dest.writeParcelable(this.nextFlowControl, i);
        dest.writeParcelable(this.initFlowControl, i);
    }

    public final FlowControl getBackFlowControl() {
        return this.backFlowControl;
    }

    public final FlowControl getInitFlowControl() {
        return this.initFlowControl;
    }

    public final FlowControl getNextFlowControl() {
        return this.nextFlowControl;
    }

    public FlowEditor() {
        this(null, null, null);
    }

    public final void setBackFlowControl(FlowControl flowControl) {
        this.backFlowControl = flowControl;
    }

    public final void setInitFlowControl(FlowControl flowControl) {
        this.initFlowControl = flowControl;
    }

    public final void setNextFlowControl(FlowControl flowControl) {
        this.nextFlowControl = flowControl;
    }

    public FlowEditor(FlowControl flowControl, FlowControl flowControl2, FlowControl flowControl3) {
        this.backFlowControl = flowControl;
        this.nextFlowControl = flowControl2;
        this.initFlowControl = flowControl3;
    }
}
