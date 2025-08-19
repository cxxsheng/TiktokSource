package com.bytedance.bmf_mods_lite.helper;

import X.C1FEE;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class b implements C1FEE {
    public final /* synthetic */ Function2 LIZ;
    public final /* synthetic */ StringBuilder LIZIZ;

    public b(Function2 function2, StringBuilder sb) {
        this.LIZ = function2;
        this.LIZIZ = sb;
    }

    @Override // X.C1FEE
    public final void callback(int i) {
        Function2 function2 = this.LIZ;
        Integer numValueOf = Integer.valueOf(i);
        String string = this.LIZIZ.toString();
        Intrinsics.checkNotNullExpressionValue(string, "modelPathBuilder.toString()");
        function2.invoke(numValueOf, string);
    }
}
