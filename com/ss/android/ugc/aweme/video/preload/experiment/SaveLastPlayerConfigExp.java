package com.ss.android.ugc.aweme.video.preload.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("player_setting_save_last_player_config")
/* loaded from: classes36.dex */
public final class SaveLastPlayerConfigExp {
    public static final SaveLastPlayerConfigExp LIZ = new SaveLastPlayerConfigExp();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((SaveLastPlayerConfigExp$expValue$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.video.preload.experiment.SaveLastPlayerConfigExp$expValue$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "player_setting_save_last_player_config", 31744, false));
        }
    });
}
