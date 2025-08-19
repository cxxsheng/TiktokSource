package com.ss.android.ugc.aweme.services.composer.feature.publish;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.android.ugc.aweme.services.composer.feature.publish.features.FeaturePublishSettings;
import com.ss.android.ugc.aweme.services.composer.feature.publish.features.PublishExtensionConfig;
import com.ss.android.ugc.aweme.services.composer.feature.publish.features.PublishPermissionConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class FeaturePublishSettingsDSL extends FeaturePublishSettings implements Slab {
    public static final Parcelable.Creator<FeaturePublishSettingsDSL> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<FeaturePublishSettingsDSL> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeaturePublishSettingsDSL createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new FeaturePublishSettingsDSL();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeaturePublishSettingsDSL[] newArray(int i) {
            return new FeaturePublishSettingsDSL[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.publish.features.FeaturePublishSettings, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.publish.features.FeaturePublishSettings, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public FeaturePublishSettingsDSL() {
        super(null, null, null, null, null);
    }

    public final PublishExtensionConfig extension(Function1<? super PublishExtensionConfigDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        PublishExtensionConfigDSL publishExtensionConfigDSL = new PublishExtensionConfigDSL();
        init.invoke(publishExtensionConfigDSL);
        setExtensionConfig(publishExtensionConfigDSL);
        return publishExtensionConfigDSL;
    }

    public final PublishPermissionConfig permission(Function1<? super PublishPermissionConfigDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        PublishPermissionConfigDSL publishPermissionConfigDSL = new PublishPermissionConfigDSL();
        init.invoke(publishPermissionConfigDSL);
        setPermission(publishPermissionConfigDSL);
        return publishPermissionConfigDSL;
    }
}
