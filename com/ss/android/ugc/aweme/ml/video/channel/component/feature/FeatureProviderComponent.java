package com.ss.android.ugc.aweme.ml.video.channel.component.feature;

import X.C03PM;
import X.C1686410tsS;
import X.C1686420tsT;
import X.C1686430tsU;
import X.C1686440tsV;
import X.C1686860ttB;
import X.C1B6Z;
import X.C1B7M;
import X.C882903Qi;
import X.InterfaceC2203521B5v;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes42.dex */
public final class FeatureProviderComponent extends C1B6Z {
    public final C03PM b;
    public final C882903Qi c;
    public final String d;

    @Override // X.C1B6Z
    public final void onCreate() {
        C1B7M.LIZIZ(LJIIIIZZ(), LJI(), Reflection.getOrCreateKotlinClass(C1686860ttB.class), AFLambdaS405S0000000_46.get$arr$(216));
        C1B7M.LIZIZ(LJIIIIZZ(), LJI(), Reflection.getOrCreateKotlinClass(C1686430tsU.class), new ALambdaS930S0100000_46(this, 593));
        C1B7M.LIZIZ(LJIIIIZZ(), LJI(), Reflection.getOrCreateKotlinClass(C1686410tsS.class), new ALambdaS930S0100000_46(this, 594));
        C1B7M.LIZIZ(LJIIIIZZ(), LJI(), Reflection.getOrCreateKotlinClass(C1686440tsV.class), new ALambdaS930S0100000_46(this, 595));
        C1B7M.LIZIZ(LJIIIIZZ(), LJI(), Reflection.getOrCreateKotlinClass(C1686420tsT.class), new ALambdaS930S0100000_46(this, 596));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeatureProviderComponent(InterfaceC2203521B5v mlContext) {
        super(mlContext);
        Intrinsics.checkNotNullParameter(mlContext, "mlContext");
        this.b = new C03PM();
        this.c = new C882903Qi();
        this.d = "homepage_mediumvideo";
    }
}
