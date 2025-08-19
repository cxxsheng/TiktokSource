package com.ss.android.ugc.aweme.utils;

import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class EffectParamUtils {
    public static final EffectParamUtils INSTANCE = new EffectParamUtils();

    public final String getPropProvider(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        return String.valueOf(effect.getProvider());
    }

    public final String getPropZipSize(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        return String.valueOf(effect.getZipSize());
    }
}
