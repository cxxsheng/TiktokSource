package com.ss.android.ugc.aweme.services.composer.track;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraMob;
import com.ss.ugc.aweme.creation.BizData;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public interface TrackingContext extends Serializable {
    BizData getBizData();

    FeatureConfig getFeatureConfig();

    Map<String, Map<String, String>> getPresetTrackParams();

    boolean isNewStory();

    boolean isSocialCamera();

    String shootWay();

    public static final class DefaultImpls {
        public static BizData getBizData(TrackingContext trackingContext) {
            return null;
        }

        public static boolean isNewStory(TrackingContext trackingContext) {
            return false;
        }

        public static String shootWay(TrackingContext trackingContext) {
            return "";
        }

        public static boolean isSocialCamera(TrackingContext trackingContext) {
            String str;
            PageCamera pageCamera;
            FeatureCamera feature;
            FeatureCameraMob mob;
            Map<String, String> items;
            FeatureConfig featureConfig = trackingContext.getFeatureConfig();
            if (featureConfig != null && (pageCamera = featureConfig.getPageCamera()) != null && (feature = pageCamera.getFeature()) != null && (mob = feature.getMob()) != null && (items = mob.getItems()) != null) {
                str = items.get("is_social_camera");
            } else {
                str = null;
            }
            return Intrinsics.areEqual(str, ProfileManager.VERSION);
        }
    }
}
