package com.ss.android.ugc.aweme.ml.video.channel.utils;

import X.C10933049g;
import X.C942390aWQ;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.view.View;
import android.widget.FrameLayout;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;

/* loaded from: classes16.dex */
public final class VideoChannelLiveAnimUtils {
    public static final Map<FrameLayout, C942390aWQ> LIZ = new LinkedHashMap();
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;
    public static final Lazy LIZLLL;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        LIZIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS320S0000000_22.get$arr$(961));
        LIZJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS320S0000000_22.get$arr$(962));
        LIZLLL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS320S0000000_22.get$arr$(960));
    }

    public static void LIZ(FrameLayout frameLayout, C10933049g c10933049g, View view) {
        if (frameLayout != null) {
            LIZ.put(frameLayout, new C942390aWQ(c10933049g, view));
        }
        if (!LIZ.isEmpty()) {
            Lazy lazy = LIZIZ;
            AnimatorSet animatorSet = (AnimatorSet) lazy.getValue();
            if (animatorSet != null) {
                animatorSet.play((Animator) LIZJ.getValue());
            }
            AnimatorSet animatorSet2 = (AnimatorSet) lazy.getValue();
            if (animatorSet2 != null) {
                animatorSet2.start();
            }
        }
    }
}
