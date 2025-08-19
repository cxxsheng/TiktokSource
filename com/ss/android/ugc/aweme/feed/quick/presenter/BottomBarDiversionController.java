package com.ss.android.ugc.aweme.feed.quick.presenter;

import X.C19MO;
import X.C19MP;
import X.C19MQ;
import X.C19MR;
import android.content.Context;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class BottomBarDiversionController {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(545));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(544));

    public static int LIZ(int i) {
        return LIZIZ(i).getEnterType();
    }

    public static C19MQ LIZIZ(int i) {
        if (i != 1) {
            if (i == 2) {
                return (C19MO) LIZIZ.getValue();
            }
            throw new IllegalArgumentException("Unknown business. ");
        }
        return (C19MR) LIZ.getValue();
    }

    public static void LIZLLL(int i, int i2) {
        LIZIZ(i).LIZ(i2);
    }

    public static void LIZJ(Context context, int i, Aweme aweme, C19MP callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (aweme == null) {
            return;
        }
        LIZIZ(i).LIZIZ(context, aweme, callback);
    }
}
