package com.ss.android.ugc.aweme.im.abtest;

import X.C0M25;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

@ABKey("im_album_gesture_config_key")
/* loaded from: classes6.dex */
public final class ImAlbumGestureExp {

    @Group(isDefault = true, value = "不支持手势")
    public static final C0M25 LIZ = new C0M25(true, true, true, 10.0f, 0.7f, 3.0f);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(171));
    public static final boolean LIZJ;
    public static final boolean LIZLLL;

    public static C0M25 LIZ() {
        return (C0M25) LIZIZ.getValue();
    }

    static {
        LIZ().getClass();
        LIZJ = LIZ().LIZIZ();
        LIZLLL = LIZ().LIZJ();
    }
}
