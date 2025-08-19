package com.ss.ugc.effectplatform;

import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.LinkedHashMap;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class DownloadABTest {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final String[] LIZLLL;

    public DownloadABTest(String[] testPanels) {
        Intrinsics.checkNotNullParameter(testPanels, "testPanels");
        this.LIZ = true;
        this.LIZIZ = true;
        this.LIZJ = false;
        this.LIZLLL = testPanels;
        new LinkedHashMap();
    }

    public final boolean LIZ(Effect effect) {
        if (effect == null || !ArraysKt___ArraysKt.contains(this.LIZLLL, effect.getPanel()) || !this.LIZ || !this.LIZIZ) {
            return false;
        }
        return true;
    }
}
