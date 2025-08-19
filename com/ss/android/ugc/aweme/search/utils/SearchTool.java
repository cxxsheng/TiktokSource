package com.ss.android.ugc.aweme.search.utils;

import X.C1181120gjT;
import X.C881360Yb5;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.iac.iacGen.api.IaC;
import com.bytedance.iac.iacGen.api.IaCSearchKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.lynx.delegate.BulletWrapperView;
import com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS121S1000000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchTool {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(392));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(834));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(321));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(832));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(833));

    public static Application LJ() {
        return (Application) LIZ.getValue();
    }

    public static Handler LJII() {
        return (Handler) LIZJ.getValue();
    }

    public static boolean LJIIJJI() {
        return ((Boolean) LIZLLL.getValue()).booleanValue();
    }

    public static boolean LJIIIZ() {
        return !IaCSearchKt.getSearch(IaC.INSTANCE).getIntegration_control().getSearch_lite_plugin().getInternal();
    }

    @JvmStatic
    public static final boolean LJIIJ() {
        return Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()));
    }

    public static String LJIIIIZZ(int i) {
        return LJ().getString(i);
    }

    @JvmStatic
    public static final void LIZ(Function0<Unit> func) {
        Intrinsics.checkNotNullParameter(func, "func");
        try {
            func.invoke();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ut.sea36", "cat1rcra", "java/lang/Exception", ProfileManager.VERSION);
            LJIIL("SearchCommonCustomCrash", e);
        }
    }

    public static void LIZIZ(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        LocalTest.get().getSearchInfoView().setSearchInfoViewText(text);
    }

    public static void LIZLLL(final Throwable exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        if (((Boolean) LJ.getValue()).booleanValue()) {
            LJII().post(new Runnable() { // from class: X.0hEp
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    throw exception;
                }
            });
        }
    }

    @JvmStatic
    public static final void LJIILJJIL(Runnable action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (LJIIJ()) {
            action.run();
        } else {
            LJII().post(action);
        }
    }

    public static void LJIILL(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (((Boolean) LJ.getValue()).booleanValue()) {
            ThreadUtilsKt.runOnMainThread(new ALambdaS121S1000000_26(msg, 6));
        }
    }

    public static void LIZJ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (((Boolean) LJ.getValue()).booleanValue()) {
            final RuntimeException runtimeException = new RuntimeException(msg);
            LJII().post(new Runnable() { // from class: X.0hEo
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    throw runtimeException;
                }
            });
        }
    }

    public static FragmentActivity LJFF(Context context) {
        ContextWrapper contextWrapper;
        FragmentActivity fragmentActivity;
        if (!(context instanceof ContextWrapper) || (contextWrapper = (ContextWrapper) context) == null) {
            return null;
        }
        C881360Yb5 c881360Yb5 = new C881360Yb5(50);
        while (c881360Yb5.LIZ()) {
            if ((contextWrapper instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) contextWrapper) != null) {
                return fragmentActivity;
            }
            Context baseContext = contextWrapper.getBaseContext();
            if (!(baseContext instanceof ContextWrapper) || (contextWrapper = (ContextWrapper) baseContext) == null) {
                break;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.ss.android.ugc.aweme.discover.lynx.delegate.BulletWrapperView] */
    /* JADX WARN: Type inference failed for: r3v1, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v3, types: [android.view.View] */
    public static FragmentActivity LJI(BulletWrapperView bulletWrapperView) {
        if (bulletWrapperView == 0) {
            return null;
        }
        C881360Yb5 c881360Yb5 = new C881360Yb5(50);
        while (c881360Yb5.LIZ()) {
            FragmentActivity fragmentActivityLJFF = LJFF(bulletWrapperView.getContext());
            if (fragmentActivityLJFF != null) {
                return fragmentActivityLJFF;
            }
            Object parent = bulletWrapperView.getParent();
            if (!(parent instanceof View) || (bulletWrapperView = (View) parent) == 0) {
                break;
            }
        }
        return null;
    }

    @JvmStatic
    public static final void LJIILIIL(final Function0<Unit> task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            ThreadPoolHelper.getIOExecutor().submit(new Runnable() { // from class: X.0Jc7
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    task.invoke();
                }
            });
        } else {
            task.invoke();
        }
    }

    public static void LJIIL(String message, Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Intrinsics.checkNotNullParameter(message, "message");
        C1181120gjT.LIZJ("SearchCustomCrash", message, throwable);
        Ensure.ensureNotReachHere(throwable, message);
    }
}
