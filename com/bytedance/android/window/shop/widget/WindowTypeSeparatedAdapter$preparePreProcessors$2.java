package com.bytedance.android.window.shop.widget;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes7.dex */
public final /* synthetic */ class WindowTypeSeparatedAdapter$preparePreProcessors$2 extends FunctionReferenceImpl implements Function1<Integer, Integer> {
    public WindowTypeSeparatedAdapter$preparePreProcessors$2(Object obj) {
        super(1, obj, WindowTypeSeparatedAdapter.class, "getBusinessPosition", "getBusinessPosition(I)I", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
        return invoke(num.intValue());
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0033, code lost:
    
        r3 = 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Integer invoke(int r8) {
        /*
            r7 = this;
            java.lang.Object r4 = r7.receiver
            com.bytedance.android.window.shop.widget.WindowTypeSeparatedAdapter r4 = (com.bytedance.android.window.shop.widget.WindowTypeSeparatedAdapter) r4
            java.util.List<X.0NPE> r0 = r4.l
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r0 = r0.size()
            r6 = -1
            if (r8 >= r0) goto L53
            int r3 = r8 + (-1)
        L11:
            r5 = 0
            if (r6 >= r3) goto L33
            java.util.List<X.0NPE> r0 = r4.l
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r0, r3)
            X.0NPE r0 = (X.C0NPE) r0
            if (r0 == 0) goto L33
            int r2 = r0.a
            java.util.Set<java.lang.Integer> r1 = X.C437601gJ.LIZIZ
            r0 = -1073741825(0xffffffffbfffffff, float:-1.9999999)
            r2 = r2 & r0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L34
            int r3 = r3 + (-1)
            goto L11
        L33:
            r3 = 0
        L34:
            int r2 = r3 + 1
        L36:
            if (r2 >= r8) goto L50
            java.util.List<X.0NPE> r0 = r4.l
            java.lang.Object r1 = kotlin.collections.CollectionsKt.getOrNull(r0, r2)
            X.0NPE r1 = (X.C0NPE) r1
            if (r1 == 0) goto L50
            boolean r0 = r1 instanceof X.C0NL0
            if (r0 == 0) goto L4d
            X.0NL0 r1 = (X.C0NL0) r1
            int r0 = r1.l
            int r0 = r0 + (-1)
            int r5 = r5 + r0
        L4d:
            int r2 = r2 + 1
            goto L36
        L50:
            int r8 = r8 - r3
            int r6 = r8 + r5
        L53:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r6)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.window.shop.widget.WindowTypeSeparatedAdapter$preparePreProcessors$2.invoke(int):java.lang.Integer");
    }
}
