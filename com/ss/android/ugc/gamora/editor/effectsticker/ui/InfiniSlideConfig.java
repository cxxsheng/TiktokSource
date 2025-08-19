package com.ss.android.ugc.gamora.editor.effectsticker.ui;

import android.app.Activity;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS881S0100000_50;

/* loaded from: classes47.dex */
public final class InfiniSlideConfig {
    public final Activity LIZ;
    public Function0<Boolean> LIZIZ = AFLambdaS348S0000000_50.get$arr$(683);
    public Function0<Boolean> LIZJ = AFLambdaS348S0000000_50.get$arr$(688);
    public final Pair<String, String> LIZLLL = new Pair<>("特效面板，打开", "特效面板，关闭");
    public final Function0<Pair<String, String>> LJ = AFLambdaS348S0000000_50.get$arr$(684);
    public Function0<Pair<String, String>> LJFF = AFLambdaS321S0000000_23.get$arr$(870);
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 391));
    public final Lazy LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 386));

    public InfiniSlideConfig(Activity activity) {
        this.LIZ = activity;
    }
}
