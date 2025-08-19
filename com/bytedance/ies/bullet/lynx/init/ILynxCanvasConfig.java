package com.bytedance.ies.bullet.lynx.init;

import android.app.Application;
import com.lynx.tasm.INativeLibraryLoader;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public abstract class ILynxCanvasConfig {
    public Map<Class<?>, Object> LIZ() {
        return null;
    }

    public void init(Application context, INativeLibraryLoader iNativeLibraryLoader) {
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
