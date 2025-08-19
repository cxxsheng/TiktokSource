package com.bytedance.ies.ezresult;

import X.C540300L0v;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class EzResultSupportFragment extends Fragment {
    public static final Companion f = new Companion();
    public final AtomicInteger a = new AtomicInteger(0);
    public final ConcurrentHashMap<Integer, Pair<Function2<Integer, Intent, Object>, Continuation<Object>>> b = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<Integer, Continuation<List<String>>> c = new ConcurrentHashMap<>();
    public final C540300L0v d = new C540300L0v();
    public boolean e;

    public final int LIZ() {
        int andIncrement = this.a.getAndIncrement();
        while (this.b.containsKey(Integer.valueOf(andIncrement))) {
            andIncrement = this.a.getAndIncrement();
        }
        if (UserPublishActiveness.INVALID_VALUE - andIncrement < 10) {
            this.a.set(0);
        }
        return andIncrement;
    }

    @Override // android.app.Fragment
    public final void onSaveInstanceState(Bundle outState) {
        boolean zPush = SceneContextTracker.push(this, "onSaveInstanceState", "fragment");
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        this.d.LIZLLL(outState);
        SceneContextTracker.pop(zPush);
    }

    @Override // android.app.Fragment
    public final void onCreate(Bundle bundle) {
        boolean z;
        boolean zPush = SceneContextTracker.push(this, "onCreate", "fragment");
        super.onCreate(bundle);
        this.d.LIZJ(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            z = arguments.getBoolean("empty_permission_callback");
        } else {
            z = false;
        }
        this.e = z;
        SceneContextTracker.pop(zPush);
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(EzResultSupportFragment.class.getSimpleName());
        }
        super.onActivityResult(i, i2, intent);
        Pair<Function2<Integer, Intent, Object>, Continuation<Object>> pairRemove = this.b.remove(Integer.valueOf(i));
        if (pairRemove != null) {
            Continuation<Object> second = pairRemove.getSecond();
            if (second != null) {
                Object objInvoke = pairRemove.getFirst().invoke(Integer.valueOf(i2), intent);
                Result.m1866constructorimpl(objInvoke);
                second.resumeWith(objInvoke);
            }
        } else {
            this.d.LIZIZ(i, i2, intent);
        }
        SceneContextTracker.pop(zPush);
    }

    public static final class Companion {
        /* JADX WARN: Removed duplicated region for block: B:24:0x009b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object LIZ(final android.app.FragmentManager r10, boolean r11, kotlin.coroutines.Continuation<? super com.bytedance.ies.ezresult.EzResultSupportFragment> r12) {
            /*
                r9 = this;
                boolean r0 = r12 instanceof com.bytedance.ies.ezresult.EzResultSupportFragment$Companion$getOrInstall$1
                if (r0 == 0) goto L9b
                r4 = r12
                com.bytedance.ies.ezresult.EzResultSupportFragment$Companion$getOrInstall$1 r4 = (com.bytedance.ies.ezresult.EzResultSupportFragment$Companion$getOrInstall$1) r4
                int r2 = r4.label
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                r0 = r2 & r1
                if (r0 == 0) goto L9b
                int r2 = r2 - r1
                r4.label = r2
            L12:
                java.lang.Object r1 = r4.result
                java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r4.label
                r8 = 1
                if (r0 == 0) goto L25
                if (r0 != r8) goto La2
                java.lang.Object r3 = r4.L$1
                kotlin.ResultKt.throwOnFailure(r1)
            L24:
                return r3
            L25:
                kotlin.ResultKt.throwOnFailure(r1)
                java.lang.String r2 = "EzResultFragment"
                android.app.Fragment r3 = r10.findFragmentByTag(r2)
                boolean r0 = r3 instanceof com.bytedance.ies.ezresult.EzResultSupportFragment
                if (r0 != 0) goto L33
                r3 = 0
            L33:
                if (r3 != 0) goto L24
                com.bytedance.ies.ezresult.EzResultSupportFragment r3 = new com.bytedance.ies.ezresult.EzResultSupportFragment
                r3.<init>()
                android.os.Bundle r1 = new android.os.Bundle
                r1.<init>()
                java.lang.String r0 = "empty_permission_callback"
                r1.putBoolean(r0, r11)
                r3.setArguments(r1)
                android.app.FragmentTransaction r0 = r10.beginTransaction()
                android.app.FragmentTransaction r0 = com.GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$FragmentLancet_add(r0, r3, r2)
                r0.commitAllowingStateLoss()
                boolean r0 = r10.executePendingTransactions()     // Catch: java.lang.IllegalStateException -> L5a
                kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)     // Catch: java.lang.IllegalStateException -> L5a
                goto Laa
            L5a:
                r7 = move-exception
                java.lang.String r6 = "c.b.ie.ezr.ezr1"
                java.lang.String r2 = "gorins2"
                java.lang.String r1 = "java/lang/IllegalStateException"
                java.lang.String r0 = "1"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r7, r6, r2, r1, r0)
                r4.L$0 = r10
                r4.L$1 = r3
                r4.label = r8
                kotlin.coroutines.SafeContinuation r2 = new kotlin.coroutines.SafeContinuation
                kotlin.coroutines.Continuation r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r4)
                r2.<init>(r0)
                com.ss.android.ugc.bytex.async.stack.TransmitHandler r1 = new com.ss.android.ugc.bytex.async.stack.TransmitHandler
                android.os.Looper r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()
                r1.<init>(r0)
                java.lang.String r0 = "EzResultSupportFragment$Companion_getOrInstall"
                com.bytedance.qmi.handler.base.QmiHandler.setName2(r1, r0)
                X.0L0x r0 = new X.0L0x
                r0.<init>()
                r1.post(r0)
                java.lang.Object r1 = r2.getOrThrow()
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                if (r1 != r0) goto L98
                kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r4)
            L98:
                if (r1 != r5) goto L24
                return r5
            L9b:
                com.bytedance.ies.ezresult.EzResultSupportFragment$Companion$getOrInstall$1 r4 = new com.bytedance.ies.ezresult.EzResultSupportFragment$Companion$getOrInstall$1
                r4.<init>(r9, r12)
                goto L12
            La2:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            Laa:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ezresult.EzResultSupportFragment.Companion.LIZ(android.app.FragmentManager, boolean, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0076  */
    @Override // android.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onRequestPermissionsResult(int r10, java.lang.String[] r11, int[] r12) {
        /*
            r9 = this;
            java.lang.String r0 = "permissions"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "grantResults"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            r3 = 102612(0x190d4, float:1.4379E-40)
            r5 = r9
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r5)
            r2 = 0
            r1 = 1
            if (r0 != 0) goto L76
            r0 = 3
            java.lang.Object[] r6 = new java.lang.Object[r0]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r10)
            r6[r2] = r0
            r6[r1] = r11
            r0 = 2
            r6[r0] = r12
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r5, r6)
            if (r0 != 0) goto L76
            com.bytedance.helios.statichook.api.HeliosApiHook r1 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r1.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r8 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(I[Ljava/lang/String;[I)V"
            r8.<init>(r2, r0)
            r0 = 1891017450(0x70b6a2ea, float:4.521858E29)
            r8.setHashTokenValue(r0)
            r8.psm = r2
            r2 = 102612(0x190d4, float:1.4379E-40)
            java.lang.String r3 = "android/app/Fragment"
            java.lang.String r4 = "onRequestPermissionsResult"
            java.lang.String r7 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r1.preInvoke(r2, r3, r4, r5, r6, r7, r8)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L76
        L51:
            java.util.concurrent.ConcurrentHashMap<java.lang.Integer, kotlin.coroutines.Continuation<java.util.List<java.lang.String>>> r1 = r5.c
            java.lang.Integer r0 = java.lang.Integer.valueOf(r10)
            java.lang.Object r4 = r1.remove(r0)
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            if (r4 == 0) goto L75
            int r0 = r11.length
            if (r0 != 0) goto L7a
            boolean r0 = r5.e
            if (r0 == 0) goto L75
            java.lang.String r0 = "permission result array empty"
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r0)
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            kotlin.Result.m1866constructorimpl(r0)
            r4.resumeWith(r0)
        L75:
            return
        L76:
            super.onRequestPermissionsResult(r10, r11, r12)
            goto L51
        L7a:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.lang.Iterable r0 = kotlin.collections.ArraysKt.withIndex(r11)
            java.util.Iterator r2 = r0.iterator()
        L87:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto La3
            java.lang.Object r1 = r2.next()
            kotlin.collections.IndexedValue r1 = (kotlin.collections.IndexedValue) r1
            int r0 = r1.getIndex()
            r0 = r12[r0]
            if (r0 != 0) goto L87
            java.lang.Object r0 = r1.getValue()
            r3.add(r0)
            goto L87
        La3:
            kotlin.Result.m1866constructorimpl(r3)
            r4.resumeWith(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ezresult.EzResultSupportFragment.onRequestPermissionsResult(int, java.lang.String[], int[]):void");
    }
}
