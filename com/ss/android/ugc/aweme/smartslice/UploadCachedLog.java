package com.ss.android.ugc.aweme.smartslice;

import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;

/* loaded from: classes11.dex */
public final class UploadCachedLog {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(480));

    @JvmStatic
    public static final long LIZ() {
        return ((Keva) LIZ.getValue()).getLong("upload_finish_timestamp", -1L);
    }

    @JvmStatic
    public static final long LIZIZ(long j) {
        return ((Keva) LIZ.getValue()).getLong("upload_speed", j);
    }
}
