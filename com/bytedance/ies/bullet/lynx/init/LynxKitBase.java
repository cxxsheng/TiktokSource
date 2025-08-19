package com.bytedance.ies.bullet.lynx.init;

import android.app.Application;
import com.lynx.tasm.LynxEnv;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class LynxKitBase {
    public static final LynxKitBase INSTANCE = new LynxKitBase();
    public static Application LIZ;
    public static boolean LIZIZ;
    public static boolean LIZJ;
    public static Float LIZLLL;
    public static Float LJ;

    public final Float getFontScale() {
        return LIZLLL;
    }

    public final Float getViewZoom() {
        return LJ;
    }

    public final Application getContext() {
        Application application = LIZ;
        if (application != null) {
            return application;
        }
        Intrinsics.throwUninitializedPropertyAccessException("context");
        return null;
    }

    static {
        Intrinsics.checkNotNullExpressionValue(LynxEnv.inst().getLynxVersion(), "inst().lynxVersion");
    }
}
