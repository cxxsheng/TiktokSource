package com.bytedance.ies.ezresult;

import X.C540300L0v;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.entry.api.permission.PermissionEntry;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes5.dex */
public final class EzResultFragment extends Fragment implements SceneInterface {
    public static final Companion h = new Companion();
    public final AtomicInteger c = new AtomicInteger(0);
    public final ConcurrentHashMap<Integer, Pair<Function2<Integer, Intent, Object>, Continuation<Object>>> d = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<Integer, Continuation<List<String>>> e = new ConcurrentHashMap<>();
    public final C540300L0v f = new C540300L0v();
    public boolean g;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/ies/ezresult/EzResultFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "EzResultFragment";
    }

    public final int uV() {
        int andIncrement = this.c.getAndIncrement();
        while (this.d.containsKey(Integer.valueOf(andIncrement))) {
            andIncrement = this.c.getAndIncrement();
        }
        if (UserPublishActiveness.INVALID_VALUE - andIncrement < 10) {
            this.c.set(0);
        }
        return andIncrement;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        this.f.LIZLLL(outState);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        boolean z;
        super.onCreate(bundle);
        this.f.LIZJ(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            z = arguments.getBoolean("empty_permission_callback");
        } else {
            z = false;
        }
        this.g = z;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        super.onActivityResult(i, i2, intent);
        Pair<Function2<Integer, Intent, Object>, Continuation<Object>> pairRemove = this.d.remove(Integer.valueOf(i));
        if (pairRemove != null) {
            Continuation<Object> second = pairRemove.getSecond();
            if (second != null) {
                Object objInvoke = pairRemove.getFirst().invoke(Integer.valueOf(i2), intent);
                Result.m1866constructorimpl(objInvoke);
                second.resumeWith(objInvoke);
            }
        } else {
            this.f.LIZIZ(i, i2, intent);
        }
        SceneContextTracker.pop(zPush);
    }

    public final Object wV(List<String> list, Function0<Unit> function0, Continuation<? super List<String>> continuation) {
        int iUV;
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        synchronized (this) {
            iUV = uV();
            this.e.put(Boxing.boxInt(iUV), safeContinuation);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_fragmentRequestPermissions(this, (String[]) list.toArray(new String[0]), iUV);
        if (function0 != null) {
            function0.invoke();
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onRequestPermissionsResult(int i, String[] permissions, int[] grantResults) {
        if (LocationStateOptAB.isCacheEnable()) {
            LocationStateHelper.dispatchStateChanged("permission-fragment");
        }
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        super.onRequestPermissionsResult(i, permissions, grantResults);
        Continuation<List<String>> continuationRemove = this.e.remove(Integer.valueOf(i));
        if (continuationRemove != null) {
            if (permissions.length == 0) {
                if (this.g) {
                    EnsureManager.ensureNotReachHere("permission result array empty");
                    List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    Result.m1866constructorimpl(listEmptyList);
                    continuationRemove.resumeWith(listEmptyList);
                    return;
                }
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (IndexedValue indexedValue : ArraysKt___ArraysKt.withIndex(permissions)) {
                if (grantResults[indexedValue.getIndex()] == 0) {
                    arrayList.add(indexedValue.getValue());
                }
            }
            Result.m1866constructorimpl(arrayList);
            continuationRemove.resumeWith(arrayList);
        }
    }

    public static final class Companion {
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:26:0x00a4  */
        /* JADX WARN: Type inference failed for: r2v0, types: [T, androidx.fragment.app.Fragment, com.bytedance.ies.ezresult.EzResultFragment] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object LIZ(final androidx.fragment.app.FragmentManager r10, boolean r11, kotlin.coroutines.Continuation<? super com.bytedance.ies.ezresult.EzResultFragment> r12) {
            /*
                r9 = this;
                boolean r0 = r12 instanceof com.bytedance.ies.ezresult.EzResultFragment$Companion$getOrInstall$1
                if (r0 == 0) goto La4
                r4 = r12
                com.bytedance.ies.ezresult.EzResultFragment$Companion$getOrInstall$1 r4 = (com.bytedance.ies.ezresult.EzResultFragment$Companion$getOrInstall$1) r4
                int r2 = r4.label
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                r0 = r2 & r1
                if (r0 == 0) goto La4
                int r2 = r2 - r1
                r4.label = r2
            L12:
                java.lang.Object r1 = r4.result
                java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r4.label
                r8 = 1
                if (r0 == 0) goto L29
                if (r0 != r8) goto Lab
                java.lang.Object r3 = r4.L$1
                kotlin.jvm.internal.Ref$ObjectRef r3 = (kotlin.jvm.internal.Ref.ObjectRef) r3
                kotlin.ResultKt.throwOnFailure(r1)
            L26:
                T r0 = r3.element
                return r0
            L29:
                kotlin.ResultKt.throwOnFailure(r1)
                kotlin.jvm.internal.Ref$ObjectRef r3 = new kotlin.jvm.internal.Ref$ObjectRef
                r3.<init>()
                java.lang.String r6 = "EzResultFragment"
                androidx.fragment.app.Fragment r1 = r10.findFragmentByTag(r6)
                boolean r0 = r1 instanceof com.bytedance.ies.ezresult.EzResultFragment
                if (r0 != 0) goto L3c
                r1 = 0
            L3c:
                r3.element = r1
                if (r1 != 0) goto L26
                com.bytedance.ies.ezresult.EzResultFragment r2 = new com.bytedance.ies.ezresult.EzResultFragment
                r2.<init>()
                android.os.Bundle r1 = new android.os.Bundle
                r1.<init>()
                java.lang.String r0 = "empty_permission_callback"
                r1.putBoolean(r0, r11)
                r2.setArguments(r1)
                r3.element = r2
                androidx.fragment.app.FragmentTransaction r1 = r10.beginTransaction()     // Catch: java.lang.IllegalStateException -> L63
                T r0 = r3.element     // Catch: java.lang.IllegalStateException -> L63
                androidx.fragment.app.Fragment r0 = (androidx.fragment.app.Fragment) r0     // Catch: java.lang.IllegalStateException -> L63
                r1.add(r0, r6)     // Catch: java.lang.IllegalStateException -> L63
                r1.commitNowAllowingStateLoss()     // Catch: java.lang.IllegalStateException -> L63
                goto L26
            L63:
                r7 = move-exception
                java.lang.String r6 = "c.b.ie.ezr.ezr2"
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
                java.lang.String r0 = "EzResultFragment$Companion_getOrInstall"
                com.bytedance.qmi.handler.base.QmiHandler.setName2(r1, r0)
                X.0KxS r0 = new X.0KxS
                r0.<init>()
                r1.post(r0)
                java.lang.Object r1 = r2.getOrThrow()
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                if (r1 != r0) goto La1
                kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r4)
            La1:
                if (r1 != r5) goto L26
                return r5
            La4:
                com.bytedance.ies.ezresult.EzResultFragment$Companion$getOrInstall$1 r4 = new com.bytedance.ies.ezresult.EzResultFragment$Companion$getOrInstall$1
                r4.<init>(r9, r12)
                goto L12
            Lab:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ezresult.EzResultFragment.Companion.LIZ(androidx.fragment.app.FragmentManager, boolean, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public final Object vV(List<String> list, Function0<Unit> function0, Cert cert, Continuation<? super List<String>> continuation) {
        int iUV;
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        synchronized (this) {
            iUV = uV();
            this.e.put(Boxing.boxInt(iUV), safeContinuation);
        }
        if (cert == null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_fragmentRequestPermissions(this, (String[]) list.toArray(new String[0]), iUV);
        } else {
            PermissionEntry.Companion.requestPermissions(this, (String[]) list.toArray(new String[0]), iUV, cert);
        }
        if (function0 != null) {
            function0.invoke();
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    public final <T> Object xV(Intent intent, Function0<Unit> function0, String str, Function2<? super Integer, ? super Intent, ? extends T> function2, Continuation<? super T> continuation) {
        int iUV;
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        synchronized (this) {
            iUV = uV();
            ConcurrentHashMap<Integer, Pair<Function2<Integer, Intent, Object>, Continuation<Object>>> concurrentHashMap = this.d;
            Integer numBoxInt = Boxing.boxInt(iUV);
            Intrinsics.checkNotNull(function2, "null cannot be cast to non-null type kotlin.Function2<kotlin.Int, android.content.Intent?, kotlin.Any>");
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2);
            concurrentHashMap.put(numBoxInt, new Pair<>(function2, safeContinuation));
            if (str != null) {
                C540300L0v c540300L0v = this.f;
                c540300L0v.getClass();
                c540300L0v.LIZ(str);
                c540300L0v.LIZLLL.put(str, Integer.valueOf(iUV));
                c540300L0v.LJ.put(Integer.valueOf(iUV), str);
            }
        }
        if (function0 != null) {
            function0.invoke();
        }
        startActivityForResult(intent, iUV);
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }
}
