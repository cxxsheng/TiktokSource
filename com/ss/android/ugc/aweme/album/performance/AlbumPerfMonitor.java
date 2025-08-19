package com.ss.android.ugc.aweme.album.performance;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.album.performance.AlbumPerfMonitor;
import com.ss.android.ugc.aweme.performance.PerformanceMonitor;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class AlbumPerfMonitor implements PerformanceMonitor {
    public static final Parcelable.Creator<AlbumPerfMonitor> CREATOR = new Parcelable.Creator<AlbumPerfMonitor>() { // from class: X.0QPu
        @Override // android.os.Parcelable.Creator
        public final AlbumPerfMonitor[] newArray(int i) {
            return new AlbumPerfMonitor[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AlbumPerfMonitor createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AlbumPerfMonitor((AvAlbumModel) parcel.readParcelable(AlbumPerfMonitor.class.getClassLoader()));
        }
    };
    public final AvAlbumModel a;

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
        return "tool_performance_open_album_panel";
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
        String str;
        AvAlbumModel avAlbumModel = this.a;
        if (avAlbumModel == null || (str = avAlbumModel.g) == null) {
            return "";
        }
        return str;
    }

    @Override // com.ss.android.ugc.aweme.performance.PerformanceMonitor
    public final String getContentType() {
        String str;
        AvAlbumModel avAlbumModel = this.a;
        if (avAlbumModel == null || (str = avAlbumModel.h) == null) {
            return "";
        }
        return str;
    }

    @Override // com.ss.android.ugc.aweme.performance.PerformanceMonitor
    public final String getEnterFrom() {
        String str;
        AvAlbumModel avAlbumModel = this.a;
        if (avAlbumModel == null || (str = avAlbumModel.d) == null) {
            return "";
        }
        return str;
    }

    @Override // com.ss.android.ugc.aweme.performance.PerformanceMonitor
    public final String getShootWay() {
        String str;
        AvAlbumModel avAlbumModel = this.a;
        if (avAlbumModel == null || (str = avAlbumModel.c) == null) {
            return "";
        }
        return str;
    }

    @Override // com.ss.android.ugc.aweme.performance.PerformanceMonitor
    public final int iS() {
        AvAlbumModel avAlbumModel = this.a;
        if (avAlbumModel != null) {
            return avAlbumModel.a;
        }
        return -1;
    }

    public AlbumPerfMonitor(AvAlbumModel avAlbumModel) {
        this.a = avAlbumModel;
    }
}
