package com.ss.android.ugc.aweme.settings;

import X.C19548211Th;
import X.C2201461Az7;
import X.C963240b43;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.dsp.entrance.DspHelper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("dsp_target_34_adaption")
/* loaded from: classes42.dex */
public final class Target34AdaptionSettings {
    public static final Target34AdaptionSettings INSTANCE = new Target34AdaptionSettings();

    @Group(isDefault = true, value = "默认")
    public static final C2201461Az7 LIZ = new C2201461Az7(null, null, null, new C963240b43(true, CollectionsKt__CollectionsJVMKt.listOf(new C19548211Th("", "33", "", "", "", "", "vivo", ""))));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(553));

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final boolean applyRule(String ruleName, boolean z) {
        C963240b43 c963240b43LIZ;
        Intrinsics.checkNotNullParameter(ruleName, "ruleName");
        switch (ruleName.hashCode()) {
            case -1776646602:
                if (ruleName.equals("old_foreground_api")) {
                    c963240b43LIZ = ((C2201461Az7) LIZIZ.getValue()).LIZ();
                    break;
                }
                return z;
            case -1460140007:
                if (ruleName.equals("use_notification_large_icon")) {
                    c963240b43LIZ = ((C2201461Az7) LIZIZ.getValue()).LIZLLL();
                    break;
                }
                return z;
            case 40664664:
                if (ruleName.equals("old_notification_intent")) {
                    c963240b43LIZ = ((C2201461Az7) LIZIZ.getValue()).LIZIZ();
                    break;
                }
                return z;
            case 426372725:
                if (ruleName.equals("old_notification_style")) {
                    c963240b43LIZ = ((C2201461Az7) LIZIZ.getValue()).LIZJ();
                    break;
                }
                return z;
            default:
                return z;
        }
        if (c963240b43LIZ != null && DspHelper.LJIIJ().LJIIIIZZ(c963240b43LIZ.LIZ())) {
            return c963240b43LIZ.LIZIZ();
        }
        return z;
    }
}
