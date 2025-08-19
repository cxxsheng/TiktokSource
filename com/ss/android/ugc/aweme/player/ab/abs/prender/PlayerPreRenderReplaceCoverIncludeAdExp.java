package com.ss.android.ugc.aweme.player.ab.abs.prender;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("player_disable_ad_cover")
/* loaded from: classes.dex */
public final class PlayerPreRenderReplaceCoverIncludeAdExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((PlayerPreRenderReplaceCoverIncludeAdExp$include$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.player.ab.abs.prender.PlayerPreRenderReplaceCoverIncludeAdExp$include$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z = true;
            if (ABManager.getInstance().getIntValue(true, "player_disable_ad_cover", 31744, 0) != 1) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });
}
