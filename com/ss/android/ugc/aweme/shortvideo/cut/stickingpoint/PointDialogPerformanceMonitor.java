package com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.performance.PerformanceMonitor;
import com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.PointDialogPerformanceMonitor;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class PointDialogPerformanceMonitor implements PerformanceMonitor {
    public static final PointDialogPerformanceMonitor a = new PointDialogPerformanceMonitor();
    public static final Parcelable.Creator<PointDialogPerformanceMonitor> CREATOR = new Parcelable.Creator<PointDialogPerformanceMonitor>() { // from class: X.0zyH
        @Override // android.os.Parcelable.Creator
        public final PointDialogPerformanceMonitor[] newArray(int i) {
            return new PointDialogPerformanceMonitor[i];
        }

        @Override // android.os.Parcelable.Creator
        public final PointDialogPerformanceMonitor createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return PointDialogPerformanceMonitor.a;
        }
    };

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
    public final String getCreationId() {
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
        return "point_dialog_duration";
    }

    @Override // com.ss.android.ugc.aweme.performance.PerformanceMonitor
    public final int iS() {
        return -1;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    @Override // com.ss.android.ugc.aweme.performance.PerformanceMonitor
    public final List<String> RO() {
        return new ArrayList();
    }
}
