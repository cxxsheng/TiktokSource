package com.ss.android.ugc.aweme.im.sdk.huawei.xiaoyi;

import com.bytedance.keva.Keva;
import java.util.Calendar;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

/* loaded from: classes36.dex */
public final class DonationStatusStore {
    public static final long LIZ;
    public static final Lazy LIZIZ;

    public static Keva LIZ() {
        return (Keva) LIZIZ.getValue();
    }

    static {
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        LIZ = calendar.getTimeInMillis();
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(576));
    }
}
