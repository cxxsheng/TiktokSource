package com.ss.android.ugc.aweme.services.composer.feature.publish;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.android.ugc.aweme.services.composer.feature.publish.features.PublishPermissionConfig;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class PublishPermissionConfigDSL extends PublishPermissionConfig implements Slab {
    public static final Parcelable.Creator<PublishPermissionConfigDSL> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<PublishPermissionConfigDSL> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PublishPermissionConfigDSL createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new PublishPermissionConfigDSL();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PublishPermissionConfigDSL[] newArray(int i) {
            return new PublishPermissionConfigDSL[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.publish.features.PublishPermissionConfig, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.publish.features.PublishPermissionConfig, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public PublishPermissionConfigDSL() {
        super(false);
    }
}
