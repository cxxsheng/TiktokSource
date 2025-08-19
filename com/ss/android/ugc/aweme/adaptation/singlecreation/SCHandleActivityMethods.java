package com.ss.android.ugc.aweme.adaptation.singlecreation;

import X.C2274471Dta;
import X.InterfaceC699930RQu;
import android.app.Activity;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.als.ThreadUtility;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.singlecreation.ToolOptiCheckRelease;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.tools.CukaieManifest;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS168S1200000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes46.dex */
public final class SCHandleActivityMethods {
    public int LIZJ;
    public Activity LJ;
    public Class<? extends Annotation> LJFF;
    public final AtomicBoolean LIZ = new AtomicBoolean(true);
    public final AtomicBoolean LIZIZ = new AtomicBoolean(false);
    public final HashMap<SCForbiddenMethods, Boolean> LIZLLL = new HashMap<>();
    public boolean LJI = true;
    public final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(165));
    public final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(245));
    public final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy((SCHandleActivityMethods$methodsStringWhiteList$2) new Function0<ArrayList<String>>() { // from class: com.ss.android.ugc.aweme.adaptation.singlecreation.SCHandleActivityMethods$methodsStringWhiteList$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ArrayList<String> invoke() {
            return CollectionsKt__CollectionsKt.arrayListOf("android.app.Activity.performCreate", "android.app.Activity.performStart", "android.app.Activity.performResume", "android.app.Activity.performStop", "android.app.Activity.performPause", "android.app.Activity.performDestroy", "android.app.Activity.performSaveInstanceState", "androidx.lifecycle.LiveData.setValue");
        }
    });

    public final void LIZIZ() {
        this.LIZJ--;
    }

    public final void LIZJ() {
        this.LIZJ++;
    }

    public final void LIZ() {
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("single_creation: beginThrowExceptionIfMethodIsForbidden, beginRemind=");
        sb.append(this.LIZ.get());
        sb.append(", thread=");
        sb.append(ThreadMethodProxy.currentThread().getName());
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        this.LIZ.set(true);
    }

    public final void LIZLLL() {
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("single_creation: stopThrowExceptionIfMethodIsForbidden, beginRemind=");
        sb.append(this.LIZ.get());
        sb.append(", thread=");
        sb.append(ThreadMethodProxy.currentThread().getName());
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        this.LIZ.set(false);
    }

    public final void LJ(SCForbiddenMethods method, String exceptionMsg) {
        Object objFirstOrNull;
        List listSplit$default;
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(exceptionMsg, "exceptionMsg");
        if (!this.LIZ.get()) {
            return;
        }
        if (((Boolean) ToolOptiCheckRelease.LIZ.getValue()).booleanValue() && this.LIZIZ.get()) {
            return;
        }
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("single_creation: throwExceptionIfMethodIsForbidden, beginRemind=");
        sb.append(this.LIZ.get());
        sb.append(", safeInvokeMark=");
        sb.append(this.LIZIZ.get());
        sb.append(", method=");
        sb.append(method);
        sb.append(", thread=");
        sb.append(ThreadMethodProxy.currentThread().getName());
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        if (ArraysKt___ArraysKt.contains(C2274471Dta.LIZ, method)) {
            if (ThreadUtility.LIZIZ() && this.LIZJ > 0) {
                Boolean bool = this.LIZLLL.get(method);
                Boolean bool2 = Boolean.FALSE;
                if (Intrinsics.areEqual(bool, bool2)) {
                    Intrinsics.areEqual(this.LIZLLL.get(method), bool2);
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("SingleCreationMethod Method ");
                    sb2.append(method);
                    sb2.append(" cannot be called directly in ");
                    sb2.append(this.LJ);
                    sb2.append(". ");
                    sb2.append(exceptionMsg);
                    throw new RuntimeException(StringBuilderCache.release(sb2));
                }
            }
        } else {
            Boolean bool3 = this.LIZLLL.get(method);
            Boolean bool4 = Boolean.FALSE;
            if (Intrinsics.areEqual(bool3, bool4)) {
                Intrinsics.areEqual(this.LIZLLL.get(method), bool4);
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("SingleCreationMethod ");
                sb3.append(method);
                sb3.append(" cannot be called directly in ");
                sb3.append(this.LJ);
                sb3.append(". ");
                sb3.append(exceptionMsg);
                throw new RuntimeException(StringBuilderCache.release(sb3));
            }
        }
        if (CukaieManifest.LIZJ() && this.LJI) {
            String stackTraceString = Log.getStackTraceString(new Throwable());
            Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
            Iterator it = ((ArrayList) this.LJIIIZ.getValue()).iterator();
            do {
                int i = 2;
                if (!it.hasNext()) {
                    StackTraceElement[] stackTrace = ThreadMethodProxy.currentThread().getStackTrace();
                    Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
                    int length = stackTrace.length;
                    int i2 = 0;
                    while (i2 < length) {
                        StackTraceElement stackTraceElement = stackTrace[i2];
                        if (Intrinsics.areEqual(stackTraceElement.getFileName(), "SourceFile")) {
                            return;
                        }
                        Iterator it2 = ((ArrayList) this.LJII.getValue()).iterator();
                        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                        while (true) {
                            if (it2.hasNext()) {
                                Object next = it2.next();
                                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                                String fileName = stackTraceElement.getFileName();
                                if (fileName != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) fileName, new String[]{"."}, false, 0, 6, (Object) null)) != null) {
                                    objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) listSplit$default);
                                } else {
                                    objFirstOrNull = null;
                                }
                                if (Intrinsics.areEqual(objFirstOrNull, next)) {
                                    break;
                                }
                            } else {
                                ArrayList arrayList = (ArrayList) this.LJIIIIZZ.getValue();
                                if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                                    Iterator it3 = arrayList.iterator();
                                    while (it3.hasNext()) {
                                        String str = (String) it3.next();
                                        String fileName2 = stackTraceElement.getFileName();
                                        if (fileName2 != null && StringsKt__StringsKt.contains$default((CharSequence) fileName2, (CharSequence) str, false, i, (Object) null)) {
                                            return;
                                        }
                                    }
                                }
                                try {
                                    String className = stackTraceElement.getClassName();
                                    Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
                                    if (GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName((String) CollectionsKt___CollectionsKt.getOrNull(StringsKt__StringsKt.split$default((CharSequence) className, new String[]{"$"}, false, 0, 6, (Object) null), 0)).getAnnotation(this.LJFF) != null) {
                                        return;
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ada1.singlecreation.SCHandleActivityMethods", "checkAnnotationsInCallStack", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        }
                        i2++;
                        i = 2;
                    }
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("SingleCreationMethod ");
                    sb4.append(method);
                    sb4.append(" cannot be called directly. ");
                    sb4.append(exceptionMsg);
                    RuntimeException runtimeException = new RuntimeException(StringBuilderCache.release(sb4));
                    Boolean bool5 = this.LIZLLL.get(method);
                    Boolean bool6 = Boolean.FALSE;
                    if (!Intrinsics.areEqual(bool5, bool6)) {
                        String stackTraceString2 = Log.getStackTraceString(runtimeException);
                        Intrinsics.checkNotNullExpressionValue(stackTraceString2, "getStackTraceString(...)");
                        ThreadExtensionKt.LIZLLL(0L, new ALambdaS168S1200000_42(this, runtimeException, stackTraceString2, 1));
                        return;
                    }
                    Intrinsics.areEqual(this.LIZLLL.get(method), bool6);
                    return;
                }
            } while (!StringsKt__StringsKt.contains$default((CharSequence) stackTraceString, (CharSequence) it.next(), false, 2, (Object) null));
        }
    }
}
