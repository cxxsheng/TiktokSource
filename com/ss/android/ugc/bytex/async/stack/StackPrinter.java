package com.ss.android.ugc.bytex.async.stack;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContextLegacy;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContextManager;
import com.ss.android.ugc.bytex.async.stack.transmitter.StackManager;
import com.ss.android.ugc.bytex.async.stack.transmitter.TransmitDataHolder;
import com.ss.android.ugc.bytex.async.stack.transmitter2.StackManager2;
import com.ss.android.ugc.bytex.async.stack.transmitter2.StackNode;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes21.dex */
public final class StackPrinter {
    public static final StackPrinter INSTANCE = new StackPrinter();

    @JvmStatic
    public static final List<Throwable> getStackTrace() {
        Integer index;
        int iIntValue = 0;
        if (ConfigCenter.enableNodeMode) {
            List listNode = TransmitDataHolder.getListNode("stack");
            if (listNode != null) {
                ArrayList arrayList = new ArrayList();
                if (listNode.size() > 11) {
                    List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listNode.subList(0, 10));
                    Object objLastOrNull = CollectionsKt___CollectionsKt.lastOrNull((List<? extends Object>) listNode);
                    if (objLastOrNull != null) {
                        mutableList.add(objLastOrNull);
                    }
                    listNode = mutableList;
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : listNode) {
                    if (obj instanceof StackNode) {
                        arrayList2.add(obj);
                    }
                }
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    arrayList3.add(((StackNode) it.next()).getStack());
                }
                arrayList.addAll(arrayList3);
                return arrayList;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("0:");
            sb.append(System.currentTimeMillis());
            return CollectionsKt__CollectionsJVMKt.listOf(new Throwable(StringBuilderCache.release(sb)));
        }
        StackManager stackManager = StackManager.INSTANCE;
        LinkedList<Throwable> stackList = stackManager.getStackList();
        if (stackList == null) {
            stackList = new LinkedList<>();
        }
        LinkedList linkedList = new LinkedList(stackList);
        AsyncContext context = AsyncContextManager.INSTANCE.getContext();
        if (!(context instanceof AsyncContextLegacy)) {
            context = null;
        }
        AsyncContextLegacy asyncContextLegacy = (AsyncContextLegacy) context;
        StringBuilder sb2 = StringBuilderCache.get();
        if (asyncContextLegacy != null && (index = stackManager.getIndex(asyncContextLegacy)) != null) {
            iIntValue = index.intValue();
        }
        sb2.append(iIntValue);
        sb2.append(':');
        sb2.append(System.currentTimeMillis());
        linkedList.addLast(new Throwable(StringBuilderCache.release(sb2)));
        return linkedList;
    }

    @JvmStatic
    public static final String getFullStack(String str) {
        if (ConfigCenter.enable && ConfigCenter.enableStack) {
            if (ConfigCenter.enableNodeMode && !ConfigCenter.enableTestMode) {
                return StackManager2.getFullStack(str);
            }
            try {
                StackPrinter stackPrinter = INSTANCE;
                LinkedList<Throwable> stackList = StackManager.INSTANCE.getStackList();
                if (stackList == null) {
                    return null;
                }
                return stackPrinter.getStackStr(stackList, str);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.byt9.asy.stack.StackPrinter", "getFullStack", "java/lang/Throwable", ProfileManager.VERSION);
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
                if (!StringsKt__StringsKt.contains$default((CharSequence) className2, (CharSequence) com.ss.android.ugc.bytex.pthread.base.BuildConfig.APPLICATION_ID, false, 2, (Object) null)) {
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

    @JvmStatic
    public static final String printStackTrace(List<? extends Throwable> list) {
        List listSplit$default;
        Integer numValueOf;
        String str;
        StringBuilder sb = new StringBuilder();
        if (!ConfigCenter.enableNodeMode) {
            list = CollectionsKt___CollectionsKt.reversed(list);
        }
        int i = -1;
        for (Throwable th : list) {
            String message = th.getMessage();
            String str2 = null;
            if (message != null) {
                listSplit$default = StringsKt__StringsKt.split$default((CharSequence) message, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null);
            } else {
                listSplit$default = null;
            }
            int iIntValue = 0;
            if (listSplit$default != null && (str = (String) listSplit$default.get(0)) != null) {
                numValueOf = Integer.valueOf(Integer.parseInt(str));
            } else {
                numValueOf = null;
            }
            if (i == -1) {
                if (numValueOf != null) {
                    iIntValue = numValueOf.intValue();
                }
                i = iIntValue + 1;
            }
            if (listSplit$default != null) {
                str2 = (String) listSplit$default.get(1);
            }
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
        }
        String string = sb.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "sb.toString()");
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.String getStackStr(java.util.LinkedList<java.lang.Throwable> r16, java.lang.String r17) {
        /*
            r15 = this;
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext r1 = com.ss.android.ugc.bytex.async.stack.transmitter.TransmitDataHolder.getCurrentContext()
            boolean r0 = r1 instanceof com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContextLegacy
            r8 = 0
            if (r0 != 0) goto Lf
            r1 = r8
        Lf:
            com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContextLegacy r1 = (com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContextLegacy) r1
            r11 = 0
            if (r1 == 0) goto Lbe
            com.ss.android.ugc.bytex.async.stack.transmitter.StackManager r0 = com.ss.android.ugc.bytex.async.stack.transmitter.StackManager.INSTANCE
            java.lang.Integer r0 = r0.getIndex(r1)
            if (r0 == 0) goto Lbe
            int r2 = r0.intValue()
        L20:
            java.util.List r0 = kotlin.collections.CollectionsKt.reversed(r16)
            java.util.Iterator r7 = r0.iterator()
        L28:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto Lc1
            java.lang.Object r4 = r7.next()
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            java.lang.String r9 = r4.getMessage()
            if (r9 == 0) goto Lbb
            java.lang.String r0 = ":"
            java.lang.String[] r10 = new java.lang.String[]{r0}
            r13 = 6
            r14 = 0
            r12 = r11
            java.util.List r1 = kotlin.text.StringsKt.split$default(r9, r10, r11, r12, r13, r14)
            if (r1 == 0) goto Lbc
            java.lang.Object r0 = r1.get(r11)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto Lbc
            int r0 = java.lang.Integer.parseInt(r0)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r0)
        L59:
            r0 = 1
            if (r1 == 0) goto Lb9
            java.lang.Object r5 = r1.get(r0)
            java.lang.String r5 = (java.lang.String) r5
        L62:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "max_stack_count:"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = ", cur_index:"
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = ", timestamp:"
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r3.append(r0)
            int r1 = r2 + (-1)
            if (r6 == 0) goto Lab
            int r0 = r6.intValue()
            if (r0 != r1) goto Lab
            r5 = r17
            if (r5 == 0) goto Lab
            java.lang.String r0 = "\n"
            r3.append(r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "at "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r3.append(r0)
        Lab:
            com.ss.android.ugc.bytex.async.stack.StackPrinter r0 = com.ss.android.ugc.bytex.async.stack.StackPrinter.INSTANCE
            java.lang.String r0 = r0.getAndRemoveSelfStack(r4)
            r3.append(r0)
            kotlin.text.StringsKt.appendln(r3)
            goto L28
        Lb9:
            r5 = r8
            goto L62
        Lbb:
            r1 = r8
        Lbc:
            r6 = r8
            goto L59
        Lbe:
            r2 = 0
            goto L20
        Lc1:
            java.lang.String r1 = r3.toString()
            java.lang.String r0 = "sb.toString()"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.bytex.async.stack.StackPrinter.getStackStr(java.util.LinkedList, java.lang.String):java.lang.String");
    }
}
