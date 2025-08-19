package com.ss.android.ugc.aweme.sidebar.setting;

import X.C14OT;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

@SettingsKey("home_sidebar_entrance_config")
/* loaded from: classes37.dex */
public final class HomeSideBarEntryConfig {

    @Group(isDefault = true, value = "默认开启")
    public static final C14OT LIZ = new C14OT(false, false, false, false);
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;
    public static final Lazy LIZLLL;
    public static final Lazy LJ;

    public static C14OT LIZ() {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C14OT c14ot = LIZ;
            C14OT c14ot2 = (C14OT) settingsManager.getValueSafely("home_sidebar_entrance_config", C14OT.class, c14ot);
            if (c14ot2 != null) {
                return c14ot2;
            }
            return c14ot;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.set.hom43", "gd", "java/lang/Exception", ProfileManager.VERSION);
            return LIZ;
        }
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        LIZIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS339S0000000_41.get$arr$(609));
        LIZJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS339S0000000_41.get$arr$(610));
        LIZLLL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS339S0000000_41.get$arr$(608));
        LJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS339S0000000_41.get$arr$(611));
    }
}
