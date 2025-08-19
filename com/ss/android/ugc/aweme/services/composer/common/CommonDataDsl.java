package com.ss.android.ugc.aweme.services.composer.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.ugc.aweme.creation.CommonData;
import com.ss.ugc.aweme.creation.InitialScene;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class CommonDataDsl extends CommonData implements Slab {
    public static final Parcelable.Creator<CommonDataDsl> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<CommonDataDsl> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CommonDataDsl createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new CommonDataDsl();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CommonDataDsl[] newArray(int i) {
            return new CommonDataDsl[i];
        }
    }

    @Override // com.ss.ugc.aweme.creation.CommonData, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public CommonDataDsl() {
        super(InitialScene.INITIALSCENE_INVALID, 0);
    }
}
