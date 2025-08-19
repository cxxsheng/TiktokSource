package com.ss.android.vesdk.filterparam;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.vesdk.filterparam.VETransitionFilterParam;

/* loaded from: classes19.dex */
public class VETransitionFilterParam extends VEBaseFilterParam {
    public static final Parcelable.Creator<VETransitionFilterParam> CREATOR = new Parcelable.Creator<VETransitionFilterParam>() { // from class: X.0eWO
        @Override // android.os.Parcelable.Creator
        public final VETransitionFilterParam[] newArray(int i) {
            return new VETransitionFilterParam[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VETransitionFilterParam createFromParcel(Parcel parcel) {
            return new VETransitionFilterParam(parcel);
        }
    };
    public int tranDuration;
    public int tranType;
    public String transName;

    public enum TransitionType {
        TransitionType_DEFAULT,
        TransitionType_VARIABLE_TIME,
        TransitionType_SINGLE
    }

    @Override // com.ss.android.vesdk.filterparam.VEBaseFilterParam, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public VETransitionFilterParam() {
        this.filterName = "tran filter";
        this.filterType = 14;
        this.transName = "";
        this.tranType = TransitionType.TransitionType_DEFAULT.ordinal();
        this.tranDuration = LivePhotoEditExperiments.DEFAULT;
    }

    @Override // com.ss.android.vesdk.filterparam.VEBaseFilterParam
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VETransitionFilterParam{transName='");
        sb.append(this.transName);
        sb.append('\'');
        sb.append(", tranType=");
        sb.append(this.tranType);
        sb.append(", tranDuration=");
        sb.append(this.tranDuration);
        sb.append(", filterType=");
        sb.append(this.filterType);
        sb.append(", filterName='");
        sb.append(this.filterName);
        sb.append('\'');
        sb.append(", filterDurationType=");
        sb.append(this.filterDurationType);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public VETransitionFilterParam(Parcel parcel) {
        super(parcel);
        this.transName = parcel.readString();
        this.tranType = parcel.readInt();
        this.tranDuration = parcel.readInt();
    }

    @Override // com.ss.android.vesdk.filterparam.VEBaseFilterParam, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.transName);
        parcel.writeInt(this.tranType);
        parcel.writeInt(this.tranDuration);
    }
}
