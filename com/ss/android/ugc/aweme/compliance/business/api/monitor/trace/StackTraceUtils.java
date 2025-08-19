package com.ss.android.ugc.aweme.compliance.business.api.monitor.trace;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compliance.business.api.monitor.ApiCallMonitorImpl;
import com.ss.android.ugc.aweme.compliance.business.api.monitor.annotation.SafeCheck;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class StackTraceUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0<String>() { // from class: com.ss.android.ugc.aweme.compliance.business.api.monitor.trace.StackTraceUtils$reportMethodSig$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() throws SecurityException {
            String name = ApiCallMonitorImpl.class.getName();
            Method[] declaredMethods = ApiCallMonitorImpl.class.getDeclaredMethods();
            Intrinsics.checkNotNullExpressionValue(declaredMethods, "getDeclaredMethods(...)");
            ArrayList arrayList = new ArrayList();
            for (Method method : declaredMethods) {
                if (method.isAnnotationPresent(SafeCheck.class)) {
                    arrayList.add(method);
                }
            }
            ListIterator listIterator = arrayList.listIterator(arrayList.size());
            if (listIterator.hasPrevious()) {
                Method method2 = (Method) listIterator.previous();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(name);
                sb.append('.');
                sb.append(method2.getName());
                return StringBuilderCache.release(sb);
            }
            throw new NoSuchElementException("List contains no element matching the predicate.");
        }
    });
}
