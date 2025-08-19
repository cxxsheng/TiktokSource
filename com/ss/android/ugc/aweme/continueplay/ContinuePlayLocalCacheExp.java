package com.ss.android.ugc.aweme.continueplay;

import X.C0KKE;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;

@ABKey("revisit_video_record_local_play")
/* loaded from: classes5.dex */
public final class ContinuePlayLocalCacheExp {

    @Group(isDefault = true, value = "关闭本地缓存")
    public static final C0KKE LIZ = new C0KKE(0, 128, 5000);
    public static final Lazy LIZIZ;

    static {
        new C0KKE(1, 128, 1000);
        new C0KKE(2, 128, 1000);
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(106));
    }
}
