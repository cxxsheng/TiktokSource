package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@SettingsKey("take_photo_animation_config")
/* loaded from: classes17.dex */
public final class TakePhotoAnimationConfigExperiment {
    public static final TakePhotoAnimationConfigExperiment INSTANCE = new TakePhotoAnimationConfigExperiment();

    @Group(isDefault = true)
    public static final TakePhotoAnimationSettingsModel DEFAULT = new TakePhotoAnimationSettingsModel(80, 0.9f);
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(838));

    public final TakePhotoAnimationSettingsModel getDEFAULT() {
        return DEFAULT;
    }

    private final TakePhotoAnimationSettingsModel getValue() {
        return (TakePhotoAnimationSettingsModel) value$delegate.getValue();
    }

    public final TakePhotoAnimationSettingsModel getConfig() {
        TakePhotoAnimationSettingsModel value = getValue();
        if (value == null) {
            return DEFAULT;
        }
        return value;
    }
}
