package com.ss.android.ugc.aweme.ml.video.channel.experiment;

import X.C1B40;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;

@SettingsKey("homepage_mediumvideo_cache_config")
/* loaded from: classes42.dex */
public final class CacheSetting {

    @Group(isDefault = true, value = "线上对照")
    public static final C1B40 LIZ = new C1B40();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(429));

    public static C1B40 LIZ() {
        return (C1B40) LIZIZ.getValue();
    }
}
