package com.ss.android.ugc.aweme.tools.infini.music.edit;

import com.bytedance.keva.Keva;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;

/* loaded from: classes9.dex */
public final class VolumePromptFrequencyControl {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(789));
    public static long LIZIZ = TimeUnit.DAYS.toMillis(3);
    public static boolean LIZJ;

    public static boolean LIZ(boolean z) {
        boolean z2;
        Lazy lazy = LIZ;
        long j = ((Keva) lazy.getValue()).getLong("music_entrance_prompt_frequency_keva_key", 0L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (j == 0) {
            if (z) {
                ((Keva) lazy.getValue()).storeLong("music_entrance_prompt_frequency_keva_key", System.currentTimeMillis());
            }
        } else if (jCurrentTimeMillis - j >= LIZIZ) {
            if (z) {
                ((Keva) lazy.getValue()).storeLong("music_entrance_prompt_frequency_keva_key", System.currentTimeMillis());
            }
        } else {
            z2 = false;
            LIZJ = z2;
            return z2;
        }
        z2 = true;
        LIZJ = z2;
        return z2;
    }
}
