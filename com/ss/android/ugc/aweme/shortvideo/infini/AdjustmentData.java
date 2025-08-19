package com.ss.android.ugc.aweme.shortvideo.infini;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.filter.repository.api.FilterState;
import com.ss.android.ugc.aweme.shortvideo.infini.AdjustmentData;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.CCG;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class AdjustmentData implements Parcelable, Serializable {
    public static final Parcelable.Creator<AdjustmentData> CREATOR = new Parcelable.Creator<AdjustmentData>() { // from class: X.0lbA
        @Override // android.os.Parcelable.Creator
        public final AdjustmentData[] newArray(int i) {
            return new AdjustmentData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AdjustmentData createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            FilterBean filterBean = (FilterBean) parcel.readParcelable(AdjustmentData.class.getClassLoader());
            float f = parcel.readFloat();
            float f2 = parcel.readFloat();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            FilterState filterStateValueOf = FilterState.valueOf(parcel.readString());
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            return new AdjustmentData(filterBean, f, f2, z, filterStateValueOf, z2);
        }
    };

    @CCG(draftName = "cancel", owner = "fanxiafei")
    public boolean cancel;

    /* renamed from: default, reason: not valid java name */
    @CCG(draftName = "default", owner = "fanxiafei")
    public float f68default;

    @CCG(draftName = "filterBean", owner = "fanxiafei")
    public FilterBean filterBean;

    @CCG(draftName = "intensity", owner = "fanxiafei")
    public float intensity;

    @CCG(draftName = "slideType", owner = "fanxiafei")
    public final boolean slideTypeDoubleDirection;

    @CCG(draftName = "state", owner = "fanxiafei")
    public FilterState state;

    public final AdjustmentData copy(FilterBean filterBean, float f, float f2, boolean z, FilterState state, boolean z2) {
        Intrinsics.checkNotNullParameter(state, "state");
        return new AdjustmentData(filterBean, f, f2, z, state, z2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdjustmentData)) {
            return false;
        }
        AdjustmentData adjustmentData = (AdjustmentData) obj;
        return Intrinsics.areEqual(this.filterBean, adjustmentData.filterBean) && Float.compare(this.intensity, adjustmentData.intensity) == 0 && Float.compare(this.f68default, adjustmentData.f68default) == 0 && this.slideTypeDoubleDirection == adjustmentData.slideTypeDoubleDirection && this.state == adjustmentData.state && this.cancel == adjustmentData.cancel;
    }

    public int hashCode() {
        FilterBean filterBean = this.filterBean;
        return ((((((((((filterBean == null ? 0 : filterBean.hashCode()) * 31) + Float.floatToIntBits(this.intensity)) * 31) + Float.floatToIntBits(this.f68default)) * 31) + (this.slideTypeDoubleDirection ? 1231 : 1237)) * 31) + this.state.hashCode()) * 31) + (this.cancel ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdjustmentData(filterBean=");
        sb.append(this.filterBean);
        sb.append(", intensity=");
        sb.append(this.intensity);
        sb.append(", default=");
        sb.append(this.f68default);
        sb.append(", slideTypeDoubleDirection=");
        sb.append(this.slideTypeDoubleDirection);
        sb.append(", state=");
        sb.append(this.state);
        sb.append(", cancel=");
        sb.append(this.cancel);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.filterBean, i);
        dest.writeFloat(this.intensity);
        dest.writeFloat(this.f68default);
        dest.writeInt(this.slideTypeDoubleDirection ? 1 : 0);
        dest.writeString(this.state.name());
        dest.writeInt(this.cancel ? 1 : 0);
    }

    public final boolean getCancel() {
        return this.cancel;
    }

    public final float getDefault() {
        return this.f68default;
    }

    public final FilterBean getFilterBean() {
        return this.filterBean;
    }

    public final float getIntensity() {
        return this.intensity;
    }

    public final boolean getSlideTypeDoubleDirection() {
        return this.slideTypeDoubleDirection;
    }

    public final FilterState getState() {
        return this.state;
    }

    public AdjustmentData() {
        this(null, 0.0f, 0.0f, false, FilterState.FILTER_STATE_UNKNOWN, false);
    }

    public final void setCancel(boolean z) {
        this.cancel = z;
    }

    public final void setDefault(float f) {
        this.f68default = f;
    }

    public final void setFilterBean(FilterBean filterBean) {
        this.filterBean = filterBean;
    }

    public final void setIntensity(float f) {
        this.intensity = f;
    }

    public final void setState(FilterState filterState) {
        Intrinsics.checkNotNullParameter(filterState, "<set-?>");
        this.state = filterState;
    }

    public AdjustmentData(FilterBean filterBean, float f, float f2, boolean z, FilterState state, boolean z2) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.filterBean = filterBean;
        this.intensity = f;
        this.f68default = f2;
        this.slideTypeDoubleDirection = z;
        this.state = state;
        this.cancel = z2;
    }
}
