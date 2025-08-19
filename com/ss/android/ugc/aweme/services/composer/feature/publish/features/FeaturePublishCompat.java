package com.ss.android.ugc.aweme.services.composer.feature.publish.features;

import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.settings.FeatureCameraCustomStorage;

/* loaded from: classes33.dex */
public class FeaturePublishCompat extends FeaturePublish {

    @SerializedName("custom_storage")
    public FeatureCameraCustomStorage customStorage;

    public final FeatureCameraCustomStorage getCustomStorage() {
        return this.customStorage;
    }

    public FeaturePublishCompat() {
        this(null);
    }

    public final void setCustomStorage(FeatureCameraCustomStorage featureCameraCustomStorage) {
        this.customStorage = featureCameraCustomStorage;
    }

    public FeaturePublishCompat(FeatureCameraCustomStorage featureCameraCustomStorage) {
        super(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
        this.customStorage = featureCameraCustomStorage;
    }
}
