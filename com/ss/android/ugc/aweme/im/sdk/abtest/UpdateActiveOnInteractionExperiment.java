package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_update_active_on_interaction")
/* loaded from: classes.dex */
public final class UpdateActiveOnInteractionExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((UpdateActiveOnInteractionExperiment$enableUpdate$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.im.sdk.abtest.UpdateActiveOnInteractionExperiment$enableUpdate$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z = true;
            int intValue = SettingsManager.getInstance().getIntValue("im_update_active_on_interaction", 1);
            IMLog.i("UpdateActiveExperiment", String.valueOf(intValue));
            if (intValue != 1) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });
}
