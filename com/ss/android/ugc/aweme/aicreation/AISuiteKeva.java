package com.ss.android.ugc.aweme.aicreation;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AISuiteKeva {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(63));

    public static void LIZ(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        String json = GsonUtil.toJson(effect);
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("effect_");
        sb.append(effect.getEffect_id());
        ((Keva) value).storeString(StringBuilderCache.release(sb), json);
    }
}
