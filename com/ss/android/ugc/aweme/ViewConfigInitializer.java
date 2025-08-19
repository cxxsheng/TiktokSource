package com.ss.android.ugc.aweme;

import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.tools.AVViewConfig;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class ViewConfigInitializer {
    @JvmStatic
    public static final void LIZ(AVViewConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        config.getClass();
        config.LIZ = true;
        config.LIZIZ = false;
        config.LIZJ = 0L;
        ViewConfigInitializer$init$1$1 viewConfigInitializer$init$1$1 = (ViewConfigInitializer$init$1$1) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.ViewConfigInitializer$init$1$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("long_video_permitted", false));
            }
        };
        Intrinsics.checkNotNullParameter(viewConfigInitializer$init$1$1, "<set-?>");
        config.LIZLLL = viewConfigInitializer$init$1$1;
        AFLambdaS314S0000000_16 aFLambdaS314S0000000_16 = AFLambdaS314S0000000_16.get$arr$(44);
        Intrinsics.checkNotNullParameter(aFLambdaS314S0000000_16, "<set-?>");
        config.LJ = aFLambdaS314S0000000_16;
        AFLambdaS315S0000000_17 aFLambdaS315S0000000_17 = AFLambdaS315S0000000_17.get$arr$(3);
        Intrinsics.checkNotNullParameter(aFLambdaS315S0000000_17, "<set-?>");
        config.LJFF = aFLambdaS315S0000000_17;
    }
}
