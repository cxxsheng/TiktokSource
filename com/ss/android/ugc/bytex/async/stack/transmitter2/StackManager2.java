package com.ss.android.ugc.bytex.async.stack.transmitter2;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.ConfigCenter;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContextManager;
import com.ss.android.ugc.bytex.pthread.base.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import java.util.LinkedList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes21.dex */
public final class StackManager2 {
    public static final StackManager2 INSTANCE = new StackManager2();

    @JvmStatic
    public static final String getFullStack(String str) {
        if (ConfigCenter.enable && ConfigCenter.enableStack) {
            try {
                StackManager2 stackManager2 = INSTANCE;
                AsyncContext nodeContext = AsyncContextManager.INSTANCE.getNodeContext();
                if (nodeContext == null) {
                    return null;
                }
                return stackManager2.getStackStr(nodeContext, str);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.byt9.asy.stack.transmitter2.StackManager2", "getFullStack", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        return null;
    }

    private final String getAndRemoveSelfStack(Throwable th) {
        StringBuilder sb = new StringBuilder("\n");
        StackTraceElement[] stackTrace = th.getStackTrace();
        Intrinsics.checkExpressionValueIsNotNull(stackTrace, "throwable.stackTrace");
        for (StackTraceElement element : stackTrace) {
            Intrinsics.checkExpressionValueIsNotNull(element, "element");
            String className = element.getClassName();
            Intrinsics.checkExpressionValueIsNotNull(className, "element.className");
            if (!StringsKt__StringsKt.contains$default((CharSequence) className, (CharSequence) "com.ss.android.ugc.bytex.async.stack", false, 2, (Object) null)) {
                String className2 = element.getClassName();
                Intrinsics.checkExpressionValueIsNotNull(className2, "element.className");
                if (!StringsKt__StringsKt.contains$default((CharSequence) className2, (CharSequence) BuildConfig.APPLICATION_ID, false, 2, (Object) null)) {
                    String methodName = element.getMethodName();
                    Intrinsics.checkExpressionValueIsNotNull(methodName, "element.methodName");
                    if (!StringsKt__StringsKt.contains$default((CharSequence) methodName, (CharSequence) "onPThreadPoolExecute", false, 2, (Object) null)) {
                        String methodName2 = element.getMethodName();
                        Intrinsics.checkExpressionValueIsNotNull(methodName2, "element.methodName");
                        if (!StringsKt__StringsKt.contains$default((CharSequence) methodName2, (CharSequence) "onPScheduledThreadPoolExecute", false, 2, (Object) null)) {
                            String className3 = element.getClassName();
                            Intrinsics.checkExpressionValueIsNotNull(className3, "element.className");
                            if (!StringsKt__StringsJVMKt.startsWith$default(className3, "kotlinx.coroutines.", false, 2, null)) {
                                String className4 = element.getClassName();
                                Intrinsics.checkExpressionValueIsNotNull(className4, "element.className");
                                if (!StringsKt__StringsJVMKt.startsWith$default(className4, "com.bytedance.qmi.handler.", false, 2, null)) {
                                    sb.append("at ");
                                    sb.append(element);
                                    sb.append("\n");
                                }
                            }
                        }
                    }
                }
            }
        }
        String string = sb.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "sb.toString()");
        return string;
    }

    private final String getLegacyStackStr(int i, LinkedList<Throwable> linkedList) {
        List listSplit$default;
        Integer numValueOf;
        String str;
        StringBuilder sb = new StringBuilder();
        for (Throwable th : CollectionsKt___CollectionsKt.reversed(linkedList)) {
            String message = th.getMessage();
            String str2 = null;
            if (message != null) {
                listSplit$default = StringsKt__StringsKt.split$default((CharSequence) message, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null);
                if (listSplit$default != null && (str = (String) listSplit$default.get(0)) != null) {
                    numValueOf = Integer.valueOf(Integer.parseInt(str));
                }
                str2 = (String) listSplit$default.get(1);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("max_stack_count:");
                sb2.append(i);
                sb2.append(", cur_index:");
                sb2.append(numValueOf);
                sb2.append(", timestamp:");
                sb2.append(str2);
                sb.append(StringBuilderCache.release(sb2));
                sb.append(INSTANCE.getAndRemoveSelfStack(th));
                StringsKt.appendln(sb);
            } else {
                listSplit$default = null;
            }
            numValueOf = null;
            if (listSplit$default != null) {
                str2 = (String) listSplit$default.get(1);
            }
            StringBuilder sb22 = StringBuilderCache.get();
            sb22.append("max_stack_count:");
            sb22.append(i);
            sb22.append(", cur_index:");
            sb22.append(numValueOf);
            sb22.append(", timestamp:");
            sb22.append(str2);
            sb.append(StringBuilderCache.release(sb22));
            sb.append(INSTANCE.getAndRemoveSelfStack(th));
            StringsKt.appendln(sb);
        }
        String string = sb.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "sb.toString()");
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.String getStackStr(com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext r19, java.lang.String r20) {
        /*
            Method dump skipped, instructions count: 356
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.bytex.async.stack.transmitter2.StackManager2.getStackStr(com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext, java.lang.String):java.lang.String");
    }
}
