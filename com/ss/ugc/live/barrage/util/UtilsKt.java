package com.ss.ugc.live.barrage.util;

import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public final class UtilsKt {
    public static final /* synthetic */ KProperty[] LIZ;
    public static final Lazy LIZIZ;

    static {
        PropertyReference0Impl propertyReference0Impl = new PropertyReference0Impl(Reflection.getOrCreateKotlinPackage(UtilsKt.class, "barrage_release"), "mainThreadHandler", "getMainThreadHandler()Landroid/os/Handler;");
        Reflection.property0(propertyReference0Impl);
        LIZ = new KProperty[]{propertyReference0Impl};
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(1034));
        new ReentrantLock();
    }

    public static void LIZ() {
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        Intrinsics.checkExpressionValueIsNotNull(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "Looper.getMainLooper()");
        if (Intrinsics.areEqual(threadCurrentThread, ThreadMethodProxy.getLooperThread(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper))) {
            return;
        }
        "Main thread ONLY!".toString();
        throw new IllegalStateException("Main thread ONLY!");
    }

    public static final void LIZIZ(View view) {
        view.forceLayout();
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
                Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "getChildAt(i)");
                LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
            }
        }
    }
}
