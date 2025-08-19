package com.bytedance.kmp.live.ug.livetab.base.modifier;

import X.C0F0E;
import X.C0F5S;
import X.C0F5X;
import X.C0F5Y;
import X.C387080Ezn;
import X.InterfaceC387190Ezy;
import androidx.compose.runtime.ActualAndroid_androidKt;
import androidx.compose.runtime.ParcelableSnapshotMutableLongState;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS54S0200100_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes54.dex */
public final class ModifierUtilsKt$throttleClick$1 extends Lambda implements Function3<InterfaceC387190Ezy, C0F5S, Integer, InterfaceC387190Ezy> {
    public final /* synthetic */ long $interval;
    public final /* synthetic */ Function0<Unit> $onClick;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ModifierUtilsKt$throttleClick$1(long j, Function0<Unit> function0) {
        super(3);
        this.$interval = j;
        this.$onClick = function0;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ InterfaceC387190Ezy invoke(InterfaceC387190Ezy interfaceC387190Ezy, C0F5S c0f5s, Integer num) {
        InterfaceC387190Ezy composed = interfaceC387190Ezy;
        C0F5S c0f5s2 = c0f5s;
        num.intValue();
        Intrinsics.checkNotNullParameter(composed, "$this$composed");
        c0f5s2.LJIILJJIL(-1985656383);
        c0f5s2.LJIILJJIL(-890329513);
        Object objLJII = c0f5s2.LJII();
        C0F5S.LIZ.getClass();
        C0F5Y c0f5y = C0F5X.LIZIZ;
        if (objLJII == c0f5y) {
            Lazy lazy = ActualAndroid_androidKt.LIZ;
            objLJII = new ParcelableSnapshotMutableLongState(0L);
            c0f5s2.LJIILIIL(objLJII);
        }
        C0F0E c0f0e = (C0F0E) objLJII;
        c0f5s2.LJJIJIIJI();
        c0f5s2.LJIILJJIL(-890327763);
        boolean zLJJIIJZLJL = c0f5s2.LJJIIJZLJL(this.$interval) | c0f5s2.LJIIJJI(this.$onClick);
        long j = this.$interval;
        Function0<Unit> function0 = this.$onClick;
        Object objLJII2 = c0f5s2.LJII();
        if (zLJJIIJZLJL || objLJII2 == c0f5y) {
            objLJII2 = new ALambdaS54S0200100_8(j, (long) function0, (Function0<Unit>) c0f0e, (C0F0E) 1);
            c0f5s2.LJIILIIL(objLJII2);
        }
        c0f5s2.LJJIJIIJI();
        InterfaceC387190Ezy interfaceC387190EzyLIZJ = C387080Ezn.LIZJ(composed, false, (Function0) objLJII2, 7);
        c0f5s2.LJJIJIIJI();
        return interfaceC387190EzyLIZJ;
    }
}
