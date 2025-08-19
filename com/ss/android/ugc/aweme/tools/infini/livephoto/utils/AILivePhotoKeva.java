package com.ss.android.ugc.aweme.tools.infini.livephoto.utils;

import X.C2268221DjV;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

/* loaded from: classes2.dex */
public final class AILivePhotoKeva {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(799));

    public static String LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ai_live_photo_shown_");
        sb.append(C2268221DjV.LIZ().getAccountService().getCurrentUserID());
        return StringBuilderCache.release(sb);
    }
}
