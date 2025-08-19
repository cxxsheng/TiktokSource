package com.ss.android.ugc.aweme.homepage.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;

@ABKey("hp_tab_image_change_animate_style")
/* loaded from: classes.dex */
public final class HpDotAvatarSwitchEffectExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((HpDotAvatarSwitchEffectExp$group$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.homepage.experiment.HpDotAvatarSwitchEffectExp$group$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int i = 0;
            int intValue = ABManager.getInstance().getIntValue(true, "hp_tab_image_change_animate_style", 31744, 0);
            if (CollectionsKt__CollectionsKt.arrayListOf(0, 1).contains(Integer.valueOf(intValue))) {
                i = intValue;
            }
            return Integer.valueOf(i);
        }
    });
}
