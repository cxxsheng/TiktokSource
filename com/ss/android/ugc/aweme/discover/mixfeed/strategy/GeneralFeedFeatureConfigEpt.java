package com.ss.android.ugc.aweme.discover.mixfeed.strategy;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

@ABKey("general_feed_feature_config")
/* loaded from: classes.dex */
public final class GeneralFeedFeatureConfigEpt {
    public static final Config LIZ = (Config) ABManager.getInstance().getValueSafely(true, "general_feed_feature_config", 31744, Config.class, null);

    /* loaded from: classes20.dex */
    public static final class Config implements Serializable {

        @SerializedName("enable_feature_upload")
        public boolean enableFeatureUpload;

        @SerializedName("feature_sequence_feed_length")
        public int featureSequenceFeedLength;

        public final boolean getEnableFeatureUpload() {
            return this.enableFeatureUpload;
        }

        public final int getFeatureSequenceFeedLength() {
            return this.featureSequenceFeedLength;
        }

        public final void setEnableFeatureUpload(boolean z) {
            this.enableFeatureUpload = z;
        }

        public final void setFeatureSequenceFeedLength(int i) {
            this.featureSequenceFeedLength = i;
        }
    }
}
