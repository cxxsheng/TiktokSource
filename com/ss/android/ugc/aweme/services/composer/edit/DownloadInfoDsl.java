package com.ss.android.ugc.aweme.services.composer.edit;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class DownloadInfoDsl extends DownloadInfoCompat {
    public static final Parcelable.Creator<DownloadInfoDsl> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<DownloadInfoDsl> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DownloadInfoDsl createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new DownloadInfoDsl();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DownloadInfoDsl[] newArray(int i) {
            return new DownloadInfoDsl[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.edit.DownloadInfoCompat, com.ss.ugc.aweme.DownloadInfo, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }
}
