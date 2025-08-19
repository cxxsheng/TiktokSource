package com.ss.android.ugc.aweme.services.composer.camera;

import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.ugc.aweme.creation.camera.Mode;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class ModeDsl extends Mode implements Slab {
    public ModeDsl() {
        super(null, new LinkedHashMap(), null, new LinkedHashMap(), new ArrayList(), new ArrayList());
    }

    public final List<String> allowMode(Function1<? super List<String>, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        List<String> allowMode = getAllowMode();
        allowMode.clear();
        init.invoke(allowMode);
        return allowMode;
    }

    public final List<String> blockMode(Function1<? super List<String>, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        List<String> blockMode = getBlockMode();
        blockMode.clear();
        init.invoke(blockMode);
        return blockMode;
    }

    public final Map<String, String> modeName(Function1<? super Map<String, String>, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        Map<String, String> modeName = getModeName();
        modeName.clear();
        init.invoke(modeName);
        return modeName;
    }

    public final Map<String, String> subModeIndicator(Function1<? super Map<String, String>, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        Map<String, String> subModeIndicator = getSubModeIndicator();
        subModeIndicator.clear();
        init.invoke(subModeIndicator);
        return subModeIndicator;
    }
}
