package com.ss.android.ugc.aweme.im.sdk.module.session.rips.list;

import X.AbstractC1864240yVH;
import X.C01G4;
import X.RunnableC788370UpU;
import Y.AConsumerS123S0100000_36;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.recuser.RecUserManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class RecUserManagerPreloader extends AbstractC1864240yVH {
    public static RecUserManager LJFF;
    public static Disposable LJIIIIZZ;
    public static final RecUserManagerPreloader LJ = new RecUserManagerPreloader();
    public static boolean LJI = true;
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(581));

    public RecUserManagerPreloader() {
        super(0);
    }

    public static void LJI(Context context) {
        if (LJI) {
            RecUserManager recUserManager = new RecUserManager(context, null, null, null);
            LJFF = recUserManager;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("recUserConfig = ");
            sb.append(recUserManager.LJII.getValue());
            sb.append(" preload success");
            IMLog.i("ImLog_Preloader", StringBuilderCache.release(sb));
        }
        LJI = false;
    }

    @Override // X.AbstractC1864240yVH
    public final void LIZJ(Context activity, RunnableC788370UpU taskCollector) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(taskCollector, "taskCollector");
        if (C01G4.LIZ(15)) {
            LJIIIIZZ = Observable.just("Task on singleScheduler").subscribeOn((Scheduler) LJII.getValue()).subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS920S0100000_36(activity, 283), 50));
        } else {
            taskCollector.LIZ(new ALambdaS867S0100000_36(activity, 578));
        }
    }
}
