package com.ss.android.ugc.aweme.im.service.experiment;

import X.C783690Uhw;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.im.platform.PlatformAbility;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@SettingsKey("im_feed_share_and_reply_icon_settings")
/* loaded from: classes13.dex */
public final class ImFeedShareAndReplyIconSettings {
    public static final ImFeedShareAndReplyIconSettings LIZ = new ImFeedShareAndReplyIconSettings();

    @Group(isDefault = true, value = "对照组：当前线上逻辑")
    public static final C783690Uhw LIZIZ = new C783690Uhw();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS317S0000000_19.get$arr$(716));

    public static C783690Uhw LIZJ() {
        return (C783690Uhw) LIZJ.getValue();
    }

    @JvmStatic
    public static final String LIZ() {
        if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
            LIZ.getClass();
            String strLIZIZ = LIZJ().LIZIZ();
            if (strLIZIZ != null) {
                return strLIZIZ;
            }
        } else {
            LIZ.getClass();
            String strLIZ = LIZJ().LIZ();
            if (strLIZ != null) {
                return strLIZ;
            }
        }
        return "";
    }

    @JvmStatic
    public static final String LIZIZ() {
        if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
            LIZ.getClass();
            String strLIZLLL = LIZJ().LIZLLL();
            if (strLIZLLL != null) {
                return strLIZLLL;
            }
        } else {
            LIZ.getClass();
            String strLIZJ = LIZJ().LIZJ();
            if (strLIZJ != null) {
                return strLIZJ;
            }
        }
        return "";
    }
}
