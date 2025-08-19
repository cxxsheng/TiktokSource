package com.ss.android.ugc.aweme.shortvideo.ui;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;

@ABKey("shoot_position_create_enable_smart_recognition")
/* loaded from: classes35.dex */
public final class PublishShootPositionAutoFillExp {
    public static final Lazy LIZ;
    public static final boolean LIZIZ;

    static {
        boolean z;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(746));
        LIZ = lazy;
        if (((Number) lazy.getValue()).intValue() > 0) {
            z = true;
        } else {
            z = false;
        }
        LIZIZ = z;
    }
}
