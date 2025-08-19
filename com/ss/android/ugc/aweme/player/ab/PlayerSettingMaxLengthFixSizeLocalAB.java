package com.ss.android.ugc.aweme.player.ab;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.ClientExpManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoExpKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey(clientExperiment = true, exposure = true, value = "player_setting_max_length_fix_size_local_ab_3450")
/* loaded from: classes.dex */
public final class PlayerSettingMaxLengthFixSizeLocalAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((PlayerSettingMaxLengthFixSizeLocalAB$size$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.player.ab.PlayerSettingMaxLengthFixSizeLocalAB$size$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return (Integer) PlayerJatoExpKt.LIZ(0, (AnonymousClass1) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.player.ab.PlayerSettingMaxLengthFixSizeLocalAB$size$2.1
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Integer invoke() {
                    return Integer.valueOf(ABManager.getInstance().getIntValue(true, "player_setting_max_length_fix_size_local_ab_3450", ClientExpManager.player_setting_max_length_fix_size_local_ab_3450()));
                }
            });
        }
    });
}
