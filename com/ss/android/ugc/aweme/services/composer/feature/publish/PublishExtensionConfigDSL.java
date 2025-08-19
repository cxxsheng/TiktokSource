package com.ss.android.ugc.aweme.services.composer.feature.publish;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.android.ugc.aweme.services.composer.feature.publish.features.PublishExtensionConfig;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class PublishExtensionConfigDSL extends PublishExtensionConfig implements Slab {
    public static final Parcelable.Creator<PublishExtensionConfigDSL> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<PublishExtensionConfigDSL> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PublishExtensionConfigDSL createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new PublishExtensionConfigDSL();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PublishExtensionConfigDSL[] newArray(int i) {
            return new PublishExtensionConfigDSL[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.publish.features.PublishExtensionConfig, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.publish.features.PublishExtensionConfig, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public PublishExtensionConfigDSL() {
        super(true, false, false);
    }
}
