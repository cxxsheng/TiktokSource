package com.ss.android.ugc.aweme.ml.video.channel.experiment;

import X.C2202901B3l;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;

@SettingsKey("homepage_mediumvideo_refresh_config")
/* loaded from: classes42.dex */
public final class RefreshOptSetting {

    @Group(isDefault = true, value = "线上对照")
    public static final C2202901B3l LIZ = new C2202901B3l();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(442));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(443));

    public static C2202901B3l LIZ() {
        return (C2202901B3l) LIZIZ.getValue();
    }
}
