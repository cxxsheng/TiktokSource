package com.ss.android.ugc.aweme.im.abtest;

import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

/* loaded from: classes29.dex */
public final class ActiveStatusV2Experiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(271));

    public static boolean LIZ(UserActiveFetchScene userActiveFetchScene) {
        if (userActiveFetchScene == null) {
            return false;
        }
        Long l = (Long) ((HashMap) LIZ.getValue()).get(userActiveFetchScene.getValue());
        if (l == null) {
            return true;
        }
        long jLongValue = l.longValue();
        if ((1560 & jLongValue) != jLongValue) {
            return false;
        }
        return true;
    }
}
