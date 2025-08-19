package com.ss.android.ugc.aweme.forward.entrance;

import X.C1086660eH7;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.extension.LPPModuleExtension;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPForward2StoryModuleExtension implements LPPModuleExtension {
    public static volatile LPPForward2StoryModuleExtension LIZ;

    public static LPPForward2StoryModuleExtension LIZJ() {
        if (LIZ == null) {
            synchronized (LPPForward2StoryModuleExtension.class) {
                if (LIZ == null) {
                    LIZ = new LPPForward2StoryModuleExtension();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.extension.LPPModuleExtension
    public final int type() {
        return 10;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.extension.LPPModuleExtension
    public final boolean LIZIZ(LongPressPanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.extension.LPPModuleExtension
    public final LongPressPanelAbsModule LIZ(LongPressPanelParams param) {
        Intrinsics.checkNotNullParameter(param, "param");
        if (C1086660eH7.LIZ(param)) {
            return new LPPForward2StoryModule();
        }
        return null;
    }
}
