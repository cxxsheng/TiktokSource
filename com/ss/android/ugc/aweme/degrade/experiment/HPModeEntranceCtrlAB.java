package com.ss.android.ugc.aweme.degrade.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("hp_mode_switch_ab")
/* loaded from: classes12.dex */
public final class HPModeEntranceCtrlAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((HPModeEntranceCtrlAB$isOpen$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.degrade.experiment.HPModeEntranceCtrlAB$isOpen$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hp_mode_switch_ab", 31744, false));
        }
    });
}
