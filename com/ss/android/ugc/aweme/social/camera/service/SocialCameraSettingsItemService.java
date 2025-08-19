package com.ss.android.ugc.aweme.social.camera.service;

import com.ss.android.ugc.aweme.services.composer.feature.settings.ICameraSettingsItemService;
import com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem;
import com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsStorage;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS464S0000000_50;

/* loaded from: classes47.dex */
public final class SocialCameraSettingsItemService implements ICameraSettingsItemService {
    public static volatile SocialCameraSettingsItemService LIZ;

    public static SocialCameraSettingsItemService LIZ() {
        if (LIZ == null) {
            synchronized (SocialCameraSettingsItemService.class) {
                if (LIZ == null) {
                    LIZ = new SocialCameraSettingsItemService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ICameraSettingsItemService
    public final String tag() {
        return "social_camera_repo";
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ICameraSettingsItemService
    public final Function2<List<ISettingsItem<? extends Object, ? extends Object>>, ISettingsStorage, Unit> items() {
        return AFLambdaS464S0000000_50.get$arr$(13);
    }
}
