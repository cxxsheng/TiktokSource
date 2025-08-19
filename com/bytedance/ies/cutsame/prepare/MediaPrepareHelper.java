package com.bytedance.ies.cutsame.prepare;

import X.C1098900ear;
import X.C1098930eau;
import X.C1098950eaw;
import X.C757760ThD;
import X.InterfaceC1098910eas;
import android.content.Context;
import com.ss.android.vesdk.VEEditor;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS30S0100001_25;
import kotlin.jvm.internal.ALambdaS498S0200000_25;
import kotlin.jvm.internal.ALambdaS8S0200001_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes19.dex */
public final class MediaPrepareHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(89));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(88));

    public static void LIZ() {
        LIZ.getValue().getClass();
        VEEditor vEEditor = C1098900ear.LIZ;
        if (vEEditor != null) {
            vEEditor.destroy();
        }
        C1098950eaw c1098950eaw = (C1098950eaw) LIZIZ.getValue();
        c1098950eaw.LIZ = true;
        C1098930eau c1098930eau = c1098950eaw.LIZIZ;
        if (c1098930eau != null) {
            c1098930eau.LIZ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0110  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(final android.content.Context r17, java.util.List r18, java.util.List r19, final java.util.List r20, final X.InterfaceC1098910eas r21) {
        /*
            Method dump skipped, instructions count: 516
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.cutsame.prepare.MediaPrepareHelper.LIZIZ(android.content.Context, java.util.List, java.util.List, java.util.List, X.0eas):void");
    }

    public static void LIZJ(Context context, List list, List list2, float f, float f2, InterfaceC1098910eas interfaceC1098910eas) {
        if (list2.isEmpty()) {
            interfaceC1098910eas.onSucceed(list);
            return;
        }
        Ref.FloatRef floatRef = new Ref.FloatRef();
        floatRef.element = f;
        ReverseVideoHelper reverseVideoHelper = (ReverseVideoHelper) LIZ.getValue();
        ALambdaS498S0200000_25 aLambdaS498S0200000_25 = new ALambdaS498S0200000_25(interfaceC1098910eas, (InterfaceC1098910eas) list, (List<C757760ThD>) 4);
        ALambdaS8S0200001_25 aLambdaS8S0200001_25 = new ALambdaS8S0200001_25(interfaceC1098910eas, floatRef, f2, 1);
        ALambdaS30S0100001_25 aLambdaS30S0100001_25 = new ALambdaS30S0100001_25(floatRef, f2, 1);
        reverseVideoHelper.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        reverseVideoHelper.b = CollectionsKt___CollectionsKt.toMutableList((Collection) list2);
        BuildersKt__Builders_commonKt.launch$default(reverseVideoHelper, null, null, new ReverseVideoHelper$startReverse$1(list2, reverseVideoHelper, context, aLambdaS498S0200000_25, aLambdaS8S0200001_25, aLambdaS30S0100001_25, null), 3, null);
    }
}
