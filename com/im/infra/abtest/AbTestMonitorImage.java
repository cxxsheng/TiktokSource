package com.im.infra.abtest;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;

@SettingsKey("im_monitor_image_by_scene_tag")
/* loaded from: classes14.dex */
public final class AbTestMonitorImage {
    public static final AbTestMonitorImage LIZ = new AbTestMonitorImage();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(157));

    public static boolean LIZ() {
        return ((Boolean) LIZIZ.getValue()).booleanValue();
    }
}
