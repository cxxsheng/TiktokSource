package com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.genre.user_profile.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ABKey("pad_profile_multi_screen")
/* loaded from: classes.dex */
public final class PadProfileMultiScreenExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((PadProfileMultiScreenExperiment$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.genre.user_profile.experiment.PadProfileMultiScreenExperiment$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            IPadCommonServiceDelegate iPadCommonServiceDelegate = IPadCommonServiceDelegate.INSTANCE;
            boolean z = false;
            if (iPadCommonServiceDelegate.LJFF()) {
                String stringValue = ABManager.getInstance().getStringValue(true, "pad_profile_multi_screen", 31744, "");
                Lazy lazy = PadProfileMultiScreenExperiment.LIZ;
                if (Intrinsics.areEqual(stringValue, "")) {
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (iPadCommonServiceDelegate.LJFF()) {
                        z = true;
                    }
                } else {
                    z = Boolean.parseBoolean(stringValue);
                }
            }
            return Boolean.valueOf(z);
        }
    });

    public static final boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
