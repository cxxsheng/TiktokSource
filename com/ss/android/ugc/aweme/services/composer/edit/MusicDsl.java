package com.ss.android.ugc.aweme.services.composer.edit;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class MusicDsl extends MusicCompat {
    public static final Parcelable.Creator<MusicDsl> CREATOR = new Creator();
    public boolean asyncLoad;

    public static final class Creator implements Parcelable.Creator<MusicDsl> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MusicDsl createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new MusicDsl();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MusicDsl[] newArray(int i) {
            return new MusicDsl[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.edit.MusicCompat, com.ss.ugc.aweme.music.Music, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final boolean getAsyncLoad() {
        return this.asyncLoad;
    }

    public final void setAsyncLoad(boolean z) {
        this.asyncLoad = z;
        setPostDownload(Boolean.valueOf(z));
    }
}
