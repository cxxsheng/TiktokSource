package com.bytedance.locallife.tempo2.utils;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewStub;
import android.widget.ProgressBar;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ContextReplaceUtilsKt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ContextReplaceUtilsKt$contextField$2) new Function0<Field>() { // from class: com.bytedance.locallife.tempo2.utils.ContextReplaceUtilsKt$contextField$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Field invoke() {
            try {
                return View.class.getDeclaredField("mContext");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.tempo2.ut.ContextReplaceUtilsKt$contextField$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((ContextReplaceUtilsKt$sMetaGetDeclaredField$2) new Function0<Method>() { // from class: com.bytedance.locallife.tempo2.utils.ContextReplaceUtilsKt$sMetaGetDeclaredField$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Method invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = Class.class.getDeclaredMethod("getDeclaredField", String.class);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.tempo2.ut.ContextReplaceUtilsKt$sMetaGetDeclaredField$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            return (Method) objCreateFailure;
        }
    });

    public static final Object LIZ(Class cls) throws SecurityException {
        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
        try {
            Method method = (Method) LIZIZ.getValue();
            if (method != null) {
                objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, cls, new Object[]{"mUiThreadId"});
            } else {
                objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = null;
            }
            Intrinsics.checkNotNull(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, "null cannot be cast to non-null type java.lang.reflect.Field");
            Field field = (Field) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
            field.setAccessible(true);
            return field;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.tempo2.ut.ContextReplaceUtilsKt", "reflectHideField", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static final void LIZIZ(Context context, View view) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        Field field;
        try {
            Field field2 = (Field) LIZ.getValue();
            if (view instanceof ViewStub) {
                ((ViewStub) view).setLayoutInflater(LayoutInflater.from(context).cloneInContext(context));
            }
            if ((view instanceof ProgressBar) && (field = (Field) LIZ(ProgressBar.class)) != null) {
                field.setAccessible(true);
                field.set(view, Long.valueOf(ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()).getId()));
            }
            if (field2 != null) {
                field2.setAccessible(true);
                field2.set(view, context);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.tempo2.ut.ContextReplaceUtilsKt", "rep", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0015 A[Catch: all -> 0x003e, TryCatch #0 {, blocks: (B:4:0x0003, B:8:0x000b, B:10:0x0015, B:11:0x001b, B:13:0x001f, B:15:0x0029), top: B:21:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x001f A[Catch: all -> 0x003e, TryCatch #0 {, blocks: (B:4:0x0003, B:8:0x000b, B:10:0x0015, B:11:0x001b, B:13:0x001f, B:15:0x0029), top: B:21:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZJ(android.view.View r4, android.content.Context r5, java.util.Set<android.view.View> r6, java.util.concurrent.atomic.AtomicInteger r7) {
        /*
            monitor-enter(r4)
            if (r6 == 0) goto Lb
            boolean r0 = r6.add(r4)     // Catch: java.lang.Throwable -> L3e
            if (r0 != 0) goto Lb
            monitor-exit(r4)
            return
        Lb:
            android.content.Context r0 = r4.getContext()     // Catch: java.lang.Throwable -> L3e
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)     // Catch: java.lang.Throwable -> L3e
            if (r0 != 0) goto L1b
            r7.incrementAndGet()     // Catch: java.lang.Throwable -> L3e
            LIZIZ(r5, r4)     // Catch: java.lang.Throwable -> L3e
        L1b:
            boolean r0 = r4 instanceof android.view.ViewGroup     // Catch: java.lang.Throwable -> L3e
            if (r0 == 0) goto L3c
            r0 = r4
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0     // Catch: java.lang.Throwable -> L3e
            int r3 = r0.getChildCount()     // Catch: java.lang.Throwable -> L3e
            r2 = 0
        L27:
            if (r2 >= r3) goto L3c
            r0 = r4
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0     // Catch: java.lang.Throwable -> L3e
            android.view.View r1 = r0.getChildAt(r2)     // Catch: java.lang.Throwable -> L3e
            java.lang.String r0 = "view.getChildAt(i)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Throwable -> L3e
            LIZJ(r1, r5, r6, r7)     // Catch: java.lang.Throwable -> L3e
            int r2 = r2 + 1
            goto L27
        L3c:
            monitor-exit(r4)
            return
        L3e:
            r0 = move-exception
            monitor-exit(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.tempo2.utils.ContextReplaceUtilsKt.LIZJ(android.view.View, android.content.Context, java.util.Set, java.util.concurrent.atomic.AtomicInteger):void");
    }
}
