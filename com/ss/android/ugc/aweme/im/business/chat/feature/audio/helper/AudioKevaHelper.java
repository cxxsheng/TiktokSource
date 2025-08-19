package com.ss.android.ugc.aweme.im.business.chat.feature.audio.helper;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class AudioKevaHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(131));

    @JvmStatic
    public static final void LIZ(int i, byte[] bufferData) {
        Intrinsics.checkNotNullParameter(bufferData, "bufferData");
        Keva keva = (Keva) LIZ.getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("audio_asr_buffer_data_key_");
        sb.append(i);
        keva.storeBytesJustDisk(StringBuilderCache.release(sb), bufferData);
    }
}
