package com.ss.android.ugc.aweme.generalpost.loading;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.generalpost.loading.GeneralPostLoadingConfig;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class GeneralPostLoadingConfig implements Parcelable, Serializable {
    public static final Parcelable.Creator<GeneralPostLoadingConfig> CREATOR = new Parcelable.Creator<GeneralPostLoadingConfig>() { // from class: X.0zya
        @Override // android.os.Parcelable.Creator
        public final GeneralPostLoadingConfig[] newArray(int i) {
            return new GeneralPostLoadingConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final GeneralPostLoadingConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new GeneralPostLoadingConfig(parcel.readLong(), parcel.readLong(), parcel.readLong(), parcel.readLong());
        }
    };

    @SerializedName("every_image_duration")
    public final long everyImageDuration;

    @SerializedName("every_video_duration")
    public final long everyVideoDuration;

    @SerializedName("loading_progress_duration")
    public final long loadingProgressDuration;

    @SerializedName("success_progress_duration")
    public final long successProgressDuration;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.loadingProgressDuration), Long.valueOf(this.successProgressDuration), Long.valueOf(this.everyVideoDuration), Long.valueOf(this.everyImageDuration)};
    }

    public final GeneralPostLoadingConfig copy(long j, long j2, long j3, long j4) {
        return new GeneralPostLoadingConfig(j, j2, j3, j4);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GeneralPostLoadingConfig) {
            return CheckNpe.checkEqual(((GeneralPostLoadingConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("GeneralPostLoadingConfig:%s,%s,%s,%s", LIZ());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeLong(this.loadingProgressDuration);
        dest.writeLong(this.successProgressDuration);
        dest.writeLong(this.everyVideoDuration);
        dest.writeLong(this.everyImageDuration);
    }

    public final long getEveryImageDuration() {
        return this.everyImageDuration;
    }

    public final long getEveryVideoDuration() {
        return this.everyVideoDuration;
    }

    public final long getLoadingProgressDuration() {
        return this.loadingProgressDuration;
    }

    public final long getSuccessProgressDuration() {
        return this.successProgressDuration;
    }

    public GeneralPostLoadingConfig() {
        this(PageSessionHandleDelay.DEFAULT, 100L, 500L, 300L);
    }

    public GeneralPostLoadingConfig(long j, long j2, long j3, long j4) {
        this.loadingProgressDuration = j;
        this.successProgressDuration = j2;
        this.everyVideoDuration = j3;
        this.everyImageDuration = j4;
    }
}
