package com.ss.android.ugc.aweme.shortvideo.infini;

import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

/* loaded from: classes2.dex */
public final class CreationDataTemporarySaver {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(576));
    public static volatile String LIZIZ = "";

    public static void LIZ() {
        ((Keva) LIZ.getValue()).storeLong("last_open_edit_page_time_ms", System.currentTimeMillis());
    }
}
