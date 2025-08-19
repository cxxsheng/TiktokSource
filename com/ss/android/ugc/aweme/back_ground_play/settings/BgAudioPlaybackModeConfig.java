package com.ss.android.ugc.aweme.back_ground_play.settings;

import X.C1CY6;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;

@ABKey("bg_audio_playback_mode_config")
/* loaded from: classes44.dex */
public final class BgAudioPlaybackModeConfig {

    @Group(isDefault = true, value = "线上对照")
    public static final C1CY6 LIZ = new C1CY6(0, 0, 0, 0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(41));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(42));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(45));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(44));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(43));

    public static C1CY6 LIZ() {
        return (C1CY6) LIZIZ.getValue();
    }

    public static boolean LIZIZ() {
        return ((Boolean) LIZJ.getValue()).booleanValue();
    }

    public static boolean LIZJ() {
        return ((Boolean) LJ.getValue()).booleanValue();
    }

    public static boolean LIZLLL() {
        return ((Boolean) LIZLLL.getValue()).booleanValue();
    }
}
