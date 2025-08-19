package com.ss.android.ugc.aweme.tools.infini.perf;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.performance.PerformanceMonitor;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.tools.infini.perf.InfiniPerfMonitorConst;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class InfiniPerfMonitorConst implements PerformanceMonitor {
    public static final Parcelable.Creator<InfiniPerfMonitorConst> CREATOR = new Parcelable.Creator<InfiniPerfMonitorConst>() { // from class: X.0QbX
        @Override // android.os.Parcelable.Creator
        public final InfiniPerfMonitorConst[] newArray(int i) {
            return new InfiniPerfMonitorConst[i];
        }

        @Override // android.os.Parcelable.Creator
        public final InfiniPerfMonitorConst createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new InfiniPerfMonitorConst((CreationData) parcel.readParcelable(InfiniPerfMonitorConst.class.getClassLoader()));
        }
    };
    public final CreationData a;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.performance.PerformanceMonitor
    public final String getCreationId() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.performance.PerformanceMonitor
    public final String getSubType() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.performance.PerformanceMonitor
    public final String getType() {
        return "av_video_infini_edit_first_frame";
    }

    @Override // com.ss.android.ugc.aweme.performance.PerformanceMonitor
    public final int iS() {
        return -1;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.a, i);
    }

    @Override // com.ss.android.ugc.aweme.performance.PerformanceMonitor
    public final List<String> RO() {
        return new ArrayList();
    }

    @Override // com.ss.android.ugc.aweme.performance.PerformanceMonitor
    public final String getContentSource() {
        return CreationReviewerExtKt.LJJIJLIJ(this.a);
    }

    @Override // com.ss.android.ugc.aweme.performance.PerformanceMonitor
    public final String getContentType() {
        return CreationReviewerExtKt.LJJIL(this.a);
    }

    @Override // com.ss.android.ugc.aweme.performance.PerformanceMonitor
    public final String getEnterFrom() {
        return this.a.getEditReportModel().getEnterFrom();
    }

    @Override // com.ss.android.ugc.aweme.performance.PerformanceMonitor
    public final String getShootWay() {
        String shootWay = this.a.getEditReportModel().getShootWay();
        if (shootWay == null) {
            return "";
        }
        return shootWay;
    }

    public InfiniPerfMonitorConst(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.a = creationData;
    }
}
