package com.ss.android.ugc.aweme.story.shootvideo;

import com.ss.android.ugc.aweme.services.composer.feature.settings.ICameraSettingsItemService;
import com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem;
import com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsStorage;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS464S0000000_50;

/* loaded from: classes47.dex */
public final class IMCameraSettingsItemService implements ICameraSettingsItemService {
    public static volatile IMCameraSettingsItemService LIZ;

    public static IMCameraSettingsItemService LIZ() {
        if (LIZ == null) {
            synchronized (IMCameraSettingsItemService.class) {
                if (LIZ == null) {
                    LIZ = new IMCameraSettingsItemService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ICameraSettingsItemService
    public final String tag() {
        return "im_camera_repo_name";
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ICameraSettingsItemService
    public final Function2<List<ISettingsItem<? extends Object, ? extends Object>>, ISettingsStorage, Unit> items() {
        return AFLambdaS464S0000000_50.get$arr$(14);
    }
}
