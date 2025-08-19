package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.unslidablevideo.common;

import X.RunnableC713540Rs5;
import Y.AConsumerS126S0100000_39;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.unslidablevideo.utils.UnslidableAppUtilsKt;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.ALambdaS26S0001000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class UnslidableTaskExecutor {
    public static final Map<Integer, Runnable> LIZ;
    public static final List<Runnable> LIZIZ;
    public static final Lazy LIZJ;

    static {
        new HashMap();
        LIZ = new HashMap();
        LIZIZ = new ArrayList();
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(406));
    }

    public static void LIZ(RunnableC713540Rs5 runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        int iIdentityCode = UnslidableAppUtilsKt.identityCode(runnable);
        ((HashMap) LIZ).put(Integer.valueOf(iIdentityCode), runnable);
        Observable.just("io delay").delay(ImSdkSlowDbOpCostLimitSettings.DEFAULT, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS26S0001000_11(iIdentityCode, 3), 131), new AConsumerS126S0100000_39((Function1) AFLambdaS397S0000000_39.get$arr$(214), 131));
    }
}
