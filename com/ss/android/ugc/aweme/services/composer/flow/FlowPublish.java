package com.ss.android.ugc.aweme.services.composer.flow;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class FlowPublish implements Parcelable, Serializable {
    public static final Parcelable.Creator<FlowPublish> CREATOR = new Creator();

    @SerializedName("back_flow_control")
    public FlowControl backFlowControl;

    @SerializedName("bottom_bar_component_tag")
    public String bottomBarComponentTag;

    @SerializedName("enable_draft")
    public Boolean enableDraft;

    @SerializedName("init_flow_control")
    public FlowControl initFlowControl;

    @SerializedName("next_flow_control")
    public FlowControl nextFlowControl;

    @SerializedName("preview_flow_control")
    public FlowControl previewFlowControl;

    public static final class Creator implements Parcelable.Creator<FlowPublish> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FlowPublish createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            FlowControl flowControl = (FlowControl) parcel.readParcelable(FlowPublish.class.getClassLoader());
            FlowControl flowControl2 = (FlowControl) parcel.readParcelable(FlowPublish.class.getClassLoader());
            FlowControl flowControl3 = (FlowControl) parcel.readParcelable(FlowPublish.class.getClassLoader());
            FlowControl flowControl4 = (FlowControl) parcel.readParcelable(FlowPublish.class.getClassLoader());
            String string = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new FlowPublish(flowControl, flowControl2, flowControl3, flowControl4, string, boolValueOf);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FlowPublish[] newArray(int i) {
            return new FlowPublish[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        int iBooleanValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.backFlowControl, i);
        dest.writeParcelable(this.nextFlowControl, i);
        dest.writeParcelable(this.initFlowControl, i);
        dest.writeParcelable(this.previewFlowControl, i);
        dest.writeString(this.bottomBarComponentTag);
        Boolean bool = this.enableDraft;
        if (bool == null) {
            iBooleanValue = 0;
        } else {
            dest.writeInt(1);
            iBooleanValue = bool.booleanValue();
        }
        dest.writeInt(iBooleanValue);
    }

    public final FlowControl getBackFlowControl() {
        return this.backFlowControl;
    }

    public final String getBottomBarComponentTag() {
        return this.bottomBarComponentTag;
    }

    public final Boolean getEnableDraft() {
        return this.enableDraft;
    }

    public final FlowControl getInitFlowControl() {
        return this.initFlowControl;
    }

    public final FlowControl getNextFlowControl() {
        return this.nextFlowControl;
    }

    public final FlowControl getPreviewFlowControl() {
        return this.previewFlowControl;
    }

    public FlowPublish() {
        this(null, null, null, null, null, null);
    }

    public final void setBackFlowControl(FlowControl flowControl) {
        this.backFlowControl = flowControl;
    }

    public final void setBottomBarComponentTag(String str) {
        this.bottomBarComponentTag = str;
    }

    public final void setEnableDraft(Boolean bool) {
        this.enableDraft = bool;
    }

    public final void setInitFlowControl(FlowControl flowControl) {
        this.initFlowControl = flowControl;
    }

    public final void setNextFlowControl(FlowControl flowControl) {
        this.nextFlowControl = flowControl;
    }

    public final void setPreviewFlowControl(FlowControl flowControl) {
        this.previewFlowControl = flowControl;
    }

    public FlowPublish(FlowControl flowControl, FlowControl flowControl2, FlowControl flowControl3, FlowControl flowControl4, String str, Boolean bool) {
        this.backFlowControl = flowControl;
        this.nextFlowControl = flowControl2;
        this.initFlowControl = flowControl3;
        this.previewFlowControl = flowControl4;
        this.bottomBarComponentTag = str;
        this.enableDraft = bool;
    }
}
