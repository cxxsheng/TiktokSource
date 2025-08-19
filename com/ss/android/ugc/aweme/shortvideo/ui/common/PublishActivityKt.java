package com.ss.android.ugc.aweme.shortvideo.ui.common;

import X.C0R7M;
import X.C0TEN;
import X.C2311791FUg;
import X.C2311821FUj;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.publish.PagePublish;
import com.ss.android.ugc.aweme.services.composer.feature.publish.features.FeaturePublish;
import com.ss.android.ugc.aweme.services.composer.feature.publish.features.FeaturePublishCompat;
import com.ss.android.ugc.aweme.services.composer.feature.settings.CameraSettingsPage;
import com.ss.android.ugc.aweme.services.composer.feature.settings.DefaultSettingsProvider;
import com.ss.android.ugc.aweme.services.composer.feature.settings.DefaultSettingsStorage;
import com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.ugc.aweme.creation.settings.CameraSettingsKey;
import com.ss.ugc.aweme.creation.settings.FeatureCameraCustomStorage;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS464S0000000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class PublishActivityKt {
    /* JADX WARN: Type inference failed for: r1v2, types: [X.1FUj] */
    public static final C2311821FUj LIZ(PublishPageParams pageParams) {
        FeaturePublish feature;
        String repoName;
        DefaultSettingsStorage c0r7m;
        FeaturePublishCompat featurePublishCompat;
        final FeatureCameraCustomStorage customStorage;
        String repoName2;
        FeatureConfig featureConfig;
        PagePublish pagePublish;
        FeaturePublishCompat featurePublishCompat2;
        FeatureCameraCustomStorage customStorage2;
        FeatureConfig featureConfig2;
        PagePublish pagePublish2;
        Intrinsics.checkNotNullParameter(pageParams, "pageParams");
        Creation creationSr = C0TEN.LIZJ(pageParams.a).sr();
        FeaturePublish feature2 = null;
        if (creationSr != null && (featureConfig2 = creationSr.getFeatureConfig()) != null && (pagePublish2 = featureConfig2.getPagePublish()) != null) {
            feature = pagePublish2.getFeature();
        } else {
            feature = null;
        }
        if ((feature instanceof FeaturePublishCompat) && (featurePublishCompat2 = (FeaturePublishCompat) feature) != null && (customStorage2 = featurePublishCompat2.getCustomStorage()) != null) {
            repoName = customStorage2.getRepoName();
        } else {
            repoName = null;
        }
        Creation creationSr2 = C0TEN.LIZJ(pageParams.a).sr();
        if (creationSr2 != null && (featureConfig = creationSr2.getFeatureConfig()) != null && (pagePublish = featureConfig.getPagePublish()) != null) {
            feature2 = pagePublish.getFeature();
        }
        if ((feature2 instanceof FeaturePublishCompat) && (featurePublishCompat = (FeaturePublishCompat) feature2) != null && (customStorage = featurePublishCompat.getCustomStorage()) != null && (repoName2 = customStorage.getRepoName()) != null && repoName2.length() > 0) {
            c0r7m = new DefaultSettingsStorage() { // from class: X.0REs
                @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.DefaultSettingsStorage
                public final String getDEFAULT_SETTINGS_REPO() {
                    String repoName3 = customStorage.getRepoName();
                    Intrinsics.checkNotNull(repoName3);
                    return repoName3;
                }
            };
        } else {
            c0r7m = new C0R7M();
        }
        AFLambdaS464S0000000_50 addItem = AFLambdaS464S0000000_50.get$arr$(11);
        Intrinsics.checkNotNullParameter(addItem, "addItem");
        return new DefaultSettingsProvider(C2311791FUg.LIZ(repoName, CameraSettingsPage.PUBLISH, c0r7m, addItem)) { // from class: X.1FUj
            public final Map<CameraSettingsKey, ISettingsItem<? extends Object, ? extends Object>> LIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.LIZ = map;
            }

            @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.DefaultSettingsProvider
            public final <T extends ISettingsItem<?, ?>> T getSettingItem(CameraSettingsKey key) {
                ISettingsItem<? extends Object, ? extends Object> iSettingsItem;
                Intrinsics.checkNotNullParameter(key, "key");
                Map<CameraSettingsKey, ISettingsItem<? extends Object, ? extends Object>> map = this.LIZ;
                if (map != null) {
                    iSettingsItem = map.get(key);
                } else {
                    iSettingsItem = null;
                }
                if (!(iSettingsItem instanceof ISettingsItem)) {
                    return null;
                }
                return iSettingsItem;
            }
        };
    }
}
