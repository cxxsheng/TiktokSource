package com.ss.android.ugc.aweme.settings;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.services.bean.EffectPathCameraWidgetGuideFrequencySettings;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

@SettingsKey("camera_app_widget_effect_path_guide_frequency")
/* loaded from: classes40.dex */
public final class CameraAppWidgetEffectPathGuideFrequency {

    @Group(isDefault = true, value = "线上")
    public static final EffectPathCameraWidgetGuideFrequencySettings LIZ = new EffectPathCameraWidgetGuideFrequencySettings(0, 0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(877));
}
