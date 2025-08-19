package com.ss.android.ugc.aweme.services.composer.edit;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.ugc.aweme.DownloadInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class DownloadInfoCompat extends DownloadInfo {
    public static final Parcelable.Creator<DownloadInfoCompat> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<DownloadInfoCompat> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DownloadInfoCompat createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new DownloadInfoCompat();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DownloadInfoCompat[] newArray(int i) {
            return new DownloadInfoCompat[i];
        }
    }

    @Override // com.ss.ugc.aweme.DownloadInfo, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public DownloadInfoCompat() {
        super(null, null, null);
    }
}
