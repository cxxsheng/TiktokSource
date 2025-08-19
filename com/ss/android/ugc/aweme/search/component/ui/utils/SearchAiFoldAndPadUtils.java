package com.ss.android.ugc.aweme.search.component.ui.utils;

import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAiFoldExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAiPadExperiment;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

/* loaded from: classes20.dex */
public final class SearchAiFoldAndPadUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(705));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(706));

    public static boolean LIZIZ() {
        if (((Boolean) SearchAiFoldExperiment.LIZ.getValue()).booleanValue() && ((Boolean) LIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ() {
        if (((Boolean) SearchAiPadExperiment.LIZ.getValue()).booleanValue() && ((Boolean) LIZIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }

    public static float LIZ(Float f) {
        float width;
        if (f != null) {
            width = f.floatValue();
        } else {
            DuxWindowAdaptManager.INSTANCE.getClass();
            width = DuxWindowAdaptManager.LJI(null).getWidth();
        }
        if (width < BreakPointClass.LJI.LIZ) {
            return 1.0f;
        }
        if (width < BreakPointClass.LJII.LIZ) {
            return 0.8f;
        }
        return 0.65f;
    }
}
