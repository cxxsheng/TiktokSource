package com.ss.android.ugc.aweme.infini;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;

@ABKey("studio_single_live_photo_compile_switch")
/* loaded from: classes11.dex */
public final class StudioLivePhotoCompileSwitch {

    @Group("默认不开启")
    public static final LivePhotoCompileSwitchConfig LIZ = new LivePhotoCompileSwitchConfig(false, Float.valueOf(0.0f), Float.valueOf(0.0f), false, false, false, false, false, null, true, true);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(123));

    public static LivePhotoCompileSwitchConfig LIZ() {
        return (LivePhotoCompileSwitchConfig) LIZIZ.getValue();
    }

    public static boolean LIZIZ() {
        return LIZ().getEnableCompileSeparate();
    }
}
