package com.ss.android.ugc.aweme.sticker.prop.fragment.half;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.performance.PerformanceMonitor;
import com.ss.android.ugc.aweme.sticker.prop.fragment.half.PropDetailFirstFramePerformanceMonitor;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class PropDetailFirstFramePerformanceMonitor implements PerformanceMonitor {
    public static final Parcelable.Creator<PropDetailFirstFramePerformanceMonitor> CREATOR = new Parcelable.Creator<PropDetailFirstFramePerformanceMonitor>() { // from class: X.0zyG
        @Override // android.os.Parcelable.Creator
        public final PropDetailFirstFramePerformanceMonitor[] newArray(int i) {
            return new PropDetailFirstFramePerformanceMonitor[i];
        }

        @Override // android.os.Parcelable.Creator
        public final PropDetailFirstFramePerformanceMonitor createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PropDetailFirstFramePerformanceMonitor(parcel.readString());
        }
    };
    public final String a;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.performance.PerformanceMonitor
    public final String getContentSource() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.performance.PerformanceMonitor
    public final String getContentType() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.performance.PerformanceMonitor
    public final String getEnterFrom() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.performance.PerformanceMonitor
    public final String getShootWay() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.performance.PerformanceMonitor
    public final String getSubType() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.performance.PerformanceMonitor
    public final String getType() {
        return "prop_page";
    }

    @Override // com.ss.android.ugc.aweme.performance.PerformanceMonitor
    public final int iS() {
        return -1;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
    }

    @Override // com.ss.android.ugc.aweme.performance.PerformanceMonitor
    public final String getCreationId() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.performance.PerformanceMonitor
    public final List<String> RO() {
        return new ArrayList();
    }

    public PropDetailFirstFramePerformanceMonitor(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        this.a = creationId;
    }
}
