package com.ss.android.ugc.aweme.im.abtest;

import X.C1732790v5G;
import X.C2019207op;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.im.core.model.Message;
import com.im.infra.utils.IMExtKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.Intrinsics;

@ABKey("im_aweme_detail_optimize")
/* loaded from: classes29.dex */
public final class IMAbAwemeDetailOptimize {

    @Group(isDefault = true, value = "线上对照")
    public static final C2019207op LIZ = new C2019207op(false, 0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(159));

    public static boolean LIZ(Message msg) {
        Long lSafeToLong;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Lazy lazy = LIZIZ;
        if (!((C2019207op) lazy.getValue()).LIZ()) {
            return false;
        }
        C1732790v5G.LIZ.getClass();
        String strLJFF = C1732790v5G.LJFF(msg);
        if (strLJFF == null || strLJFF.length() == 0 || (lSafeToLong = IMExtKt.safeToLong(strLJFF)) == null) {
            return false;
        }
        lSafeToLong.longValue();
        if (System.currentTimeMillis() - lSafeToLong.longValue() >= ((C2019207op) lazy.getValue()).LIZIZ() * 1000) {
            return false;
        }
        return true;
    }
}
