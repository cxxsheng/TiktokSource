package com.ss.android.ugc.aweme.ml.video.channel.experiment;

import X.C1B7G;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;

@SettingsKey("homepage_mediumvideo_preload_settings")
/* loaded from: classes42.dex */
public final class PreloadSetting {

    @Group(isDefault = true, value = "线上对照")
    public static final C1B7G LIZ = new C1B7G();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(440));

    public static C1B7G LIZ() {
        return (C1B7G) LIZIZ.getValue();
    }
}
