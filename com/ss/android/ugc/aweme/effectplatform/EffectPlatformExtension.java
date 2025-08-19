package com.ss.android.ugc.aweme.effectplatform;

import X.C0GU1;
import android.content.Context;
import com.ss.android.ugc.aweme.effectplatforn.EffectPlatformFactory;
import com.ss.android.ugc.aweme.services.effectplatform.EffectPlatformBuilder;
import com.ss.android.ugc.aweme.services.effectplatform.IEffectPlatformFactory;
import com.ss.android.ugc.aweme.setting.EpBusinessBoard;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class EffectPlatformExtension {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(251));

    public static final C0GU1 LIZLLL() {
        return (C0GU1) LIZ.getValue();
    }

    public static final C0GU1 LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return LIZIZ(context, true, null);
    }

    public static final void LJ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (EpBusinessBoard.isEnabled()) {
            LIZLLL().LJJIJIIJIL(scene);
        }
    }

    public static final C0GU1 LIZIZ(Context context, boolean z, Function1<? super EffectPlatformBuilder, Unit> function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        IEffectPlatformFactory iEffectPlatformFactoryLIZ = EffectPlatformFactory.LIZ();
        EffectPlatformBuilder effectPlatformBuilder = new EffectPlatformBuilder();
        effectPlatformBuilder.setContext(context);
        if (function1 != null) {
            function1.invoke(effectPlatformBuilder);
        }
        return iEffectPlatformFactoryLIZ.create(effectPlatformBuilder, z);
    }

    public static final void LJFF(Effect effect, String scene, boolean z) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(scene, "scene");
        LIZLLL().LJJII(z, effect, scene);
    }
}
