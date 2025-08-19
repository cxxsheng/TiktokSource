package com.ss.android.ugc.gamora.editor.effectsticker.ui;

import android.app.Activity;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS881S0100000_50;

/* loaded from: classes47.dex */
public final class EditPageSlideEffectUIConfig {
    public static final /* synthetic */ int LJIIIZ = 0;
    public final Activity LIZ;
    public Function0<Boolean> LIZIZ = AFLambdaS348S0000000_50.get$arr$(679);
    public Function0<Boolean> LIZJ;
    public Function0<Pair<Boolean, Integer>> LIZLLL;
    public Function0<Boolean> LJ;
    public Function0<? extends SlipEffect> LJFF;
    public Function0<Integer> LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;

    public EditPageSlideEffectUIConfig(Activity activity) {
        this.LIZ = activity;
        AFLambdaS348S0000000_50.get$arr$(682);
        this.LIZJ = AFLambdaS348S0000000_50.get$arr$(681);
        this.LIZLLL = (EditPageSlideEffectUIConfig$noteTemplateRecommendConfig$1) new Function0<Pair<? extends Boolean, ? extends Integer>>() { // from class: com.ss.android.ugc.gamora.editor.effectsticker.ui.EditPageSlideEffectUIConfig$noteTemplateRecommendConfig$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Pair<? extends Boolean, ? extends Integer> invoke() {
                return new Pair<>(Boolean.FALSE, 10);
            }
        };
        this.LJ = AFLambdaS348S0000000_50.get$arr$(680);
        this.LJFF = AFLambdaS348S0000000_50.get$arr$(678);
        this.LJI = AFLambdaS323S0000000_25.get$arr$(565);
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 384));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 385));
    }
}
