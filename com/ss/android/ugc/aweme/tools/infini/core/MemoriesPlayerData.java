package com.ss.android.ugc.aweme.tools.infini.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import com.ss.android.ugc.aweme.tools.infini.core.MemoriesPlayerData;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class MemoriesPlayerData extends BussinessData {
    public static final Parcelable.Creator<MemoriesPlayerData> CREATOR = new Parcelable.Creator<MemoriesPlayerData>() { // from class: X.0Rzi
        @Override // android.os.Parcelable.Creator
        public final MemoriesPlayerData[] newArray(int i) {
            return new MemoriesPlayerData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final MemoriesPlayerData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new MemoriesPlayerData((LaunchConfig) parcel.readSerializable());
        }
    };
    public final LaunchConfig a;

    @Override // com.ss.android.ugc.aweme.tools.infini.core.BussinessData, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.BussinessData, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeSerializable(this.a);
    }

    public MemoriesPlayerData(LaunchConfig launchConfig) {
        Intrinsics.checkNotNullParameter(launchConfig, "launchConfig");
        this.a = launchConfig;
    }
}
