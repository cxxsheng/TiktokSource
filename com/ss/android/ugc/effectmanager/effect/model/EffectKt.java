package com.ss.android.ugc.effectmanager.effect.model;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class EffectKt {
    public static final String expectedMd5(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        if (Intrinsics.areEqual(effect.getFile_url().getUri(), "")) {
            return null;
        }
        return effect.getFile_url().getUri();
    }
}
