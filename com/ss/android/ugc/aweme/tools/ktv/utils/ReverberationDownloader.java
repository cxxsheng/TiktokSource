package com.ss.android.ugc.aweme.tools.ktv.utils;

import X.C1G59;
import X.C423330Gc4;
import bolts.TaskCompletionSource;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ktv.ReverberationData;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;

/* loaded from: classes10.dex */
public final class ReverberationDownloader {
    public static TaskCompletionSource<Void> LIZ;
    public static int LIZIZ;
    public static ReverberationData LIZJ;
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(349));

    public static void LIZ(String str) {
        C423330Gc4 c423330Gc4 = C423330Gc4.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("download failed source: ");
        sb.append("other");
        sb.append(", msg: ");
        sb.append(str);
        C1G59.LJI(c423330Gc4, StringBuilderCache.release(sb));
        LIZIZ = -1;
        TaskCompletionSource<Void> taskCompletionSource = LIZ;
        if (taskCompletionSource != null) {
            taskCompletionSource.trySetResult(null);
        }
    }

    public static void LIZIZ(Effect effect) {
        C1G59.LIZJ(C423330Gc4.LIZIZ, "setupReverberation");
        ReverberationData reverberationData = new ReverberationData();
        reverberationData.setId(effect.getEffectId());
        reverberationData.setResId(effect.getResourceId());
        reverberationData.setPath(effect.getUnzipPath());
        reverberationData.setIndex(-1);
        LIZJ = reverberationData;
        LIZIZ = 2;
        TaskCompletionSource<Void> taskCompletionSource = LIZ;
        if (taskCompletionSource != null) {
            taskCompletionSource.trySetResult(null);
        }
    }
}
