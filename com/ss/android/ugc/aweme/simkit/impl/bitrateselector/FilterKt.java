package com.ss.android.ugc.aweme.simkit.impl.bitrateselector;

import X.C13NO;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS398S0000000_40;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes36.dex */
public final class FilterKt {
    public static final String LIZIZ(C13NO c13no) {
        Intrinsics.checkNotNullParameter(c13no, "<this>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c13no.getGearName());
        sb.append(" -> ");
        sb.append(c13no.getBitRate());
        sb.append(" -> ");
        sb.append(c13no.isBytevc1());
        sb.append(" -> ");
        sb.append(c13no.getQualityType());
        return StringBuilderCache.release(sb);
    }

    public static final <T> Sequence<T> LIZ(Sequence<? extends T> sequence, Function1<? super T, Unit> action) {
        Intrinsics.checkNotNullParameter(sequence, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        if (PlayerSettingCenter.isEnableOddOptpt2().booleanValue()) {
            return SequencesKt___SequencesKt.map(sequence, AFLambdaS398S0000000_40.get$arr$(122));
        }
        return SequencesKt___SequencesKt.map(sequence, new ALambdaS907S0100000_23(action, (Function1<Object, ? extends Object>) 462));
    }
}
