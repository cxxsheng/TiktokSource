package com.bytedance.android.livesdk.livecommerce.utils;

import android.content.Context;
import android.os.Looper;
import android.util.DisplayMetrics;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.opt.asynctask.IReady;
import com.bytedance.android.ec.opt.asynctask.Policy;
import com.bytedance.android.ec.opt.asynctask.ShoppingAsyncTask;
import com.bytedance.android.ec.opt.asynctask.Task;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class UtilityKotlinExtentionsKt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(24));
    public static final TransmitHandler LIZIZ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "UtilityKotlinExtentionsKt_<clinit>_uiHandler");
        LIZIZ = transmitHandler;
    }

    public static final int LIZJ(Number number) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        return (int) LIZIZ(number);
    }

    public static final void LJFF(final Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        ShoppingAsyncTask.INSTANCE.run(new Task() { // from class: X.0D4K
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                action.invoke();
            }

            @Override // com.bytedance.android.ec.opt.asynctask.Task
            public final IReady policy() {
                return Policy.Companion.get().background();
            }
        });
    }

    public static final float LIZIZ(Number number) {
        float fFloatValue;
        Intrinsics.checkNotNullParameter(number, "<this>");
        if (ECLiveABUtils.INSTANCE.getLIST_FPS_OPT_CONFIG().getEnableCacheDensity()) {
            fFloatValue = ((Number) LIZ.getValue()).floatValue();
        } else {
            fFloatValue = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density;
        }
        return (fFloatValue * number.floatValue()) + 0.5f;
    }

    public static final float LIZ(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        int i2 = displayMetrics.widthPixels;
        float f = displayMetrics.density;
        float f2 = 0.0f;
        if (f > 0.0f) {
            f2 = i2 / f;
        }
        return LIZIZ(Float.valueOf(i * (f2 / 375.0f)));
    }

    public static final <T1, T2, R> R LIZLLL(T1 t1, T2 t2, Function2<? super T1, ? super T2, ? extends R> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (t1 != null && t2 != null) {
            return block.invoke(t1, t2);
        }
        return null;
    }

    public static void LJI(long j, final Function0 action, int i) {
        if ((i & 1) != 0) {
            j = 0;
        }
        Intrinsics.checkNotNullParameter(action, "action");
        if (j <= 0) {
            if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                action.invoke();
                return;
            } else {
                LIZIZ.post(new Runnable(action) { // from class: X.0OQb
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ Function0 a;

                    {
                        Intrinsics.checkNotNullParameter(action, "function");
                        this.a = action;
                    }

                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.a.invoke();
                    }
                });
                return;
            }
        }
        LIZIZ.postDelayed(new Runnable(action) { // from class: X.0OQb
            public CallbackRunnable _d_p;
            public final /* synthetic */ Function0 a;

            {
                Intrinsics.checkNotNullParameter(action, "function");
                this.a = action;
            }

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.a.invoke();
            }
        }, j);
    }

    public static final void LJ(Object obj, Object obj2, Object obj3, Function3 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (obj != null && obj2 != null && obj3 != null) {
            block.invoke(obj, obj2, obj3);
        }
    }
}
