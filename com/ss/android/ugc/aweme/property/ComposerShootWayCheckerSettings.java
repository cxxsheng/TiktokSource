package com.ss.android.ugc.aweme.property;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.creation.CameraComposerSettings;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;

@SettingsKey("debug_camera_composer_settings")
/* loaded from: classes5.dex */
public final class ComposerShootWayCheckerSettings {

    @Group(isDefault = true, value = "默认")
    public static final CameraComposerSettings LIZ = new CameraComposerSettings(null, null, null, null, null, null);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(372));

    public static CameraComposerSettings LIZ() {
        return (CameraComposerSettings) LIZIZ.getValue();
    }
}
