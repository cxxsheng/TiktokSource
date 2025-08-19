package com.ss.android.ugc.aweme.shortvideo.util.performance;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.performance.PerformanceMonitor;
import com.ss.android.ugc.aweme.shortvideo.util.performance.CameraFirstFramePerformanceMonitor;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class CameraFirstFramePerformanceMonitor implements PerformanceMonitor {
    public static final CameraFirstFramePerformanceMonitor a = new CameraFirstFramePerformanceMonitor();
    public static final Parcelable.Creator<CameraFirstFramePerformanceMonitor> CREATOR = new Parcelable.Creator<CameraFirstFramePerformanceMonitor>() { // from class: X.0RcG
        @Override // android.os.Parcelable.Creator
        public final CameraFirstFramePerformanceMonitor[] newArray(int i) {
            return new CameraFirstFramePerformanceMonitor[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CameraFirstFramePerformanceMonitor createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return CameraFirstFramePerformanceMonitor.a;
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
        return "av_video_record_init";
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
        return CollectionsKt__CollectionsKt.arrayListOf("mobRecordCameraFirstFrame", "mobRecordUIFirstFrame");
    }
}
