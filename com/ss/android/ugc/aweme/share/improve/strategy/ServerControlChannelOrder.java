package com.ss.android.ugc.aweme.share.improve.strategy;

import X.InterfaceC1094210eTI;
import java.util.Comparator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ServerControlChannelOrder implements Comparator<InterfaceC1094210eTI> {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(594));

    @Override // java.util.Comparator
    public final int compare(InterfaceC1094210eTI interfaceC1094210eTI, InterfaceC1094210eTI interfaceC1094210eTI2) {
        boolean z;
        int iIntValue;
        InterfaceC1094210eTI lhs = interfaceC1094210eTI;
        InterfaceC1094210eTI rhs = interfaceC1094210eTI2;
        Intrinsics.checkNotNullParameter(lhs, "lhs");
        Intrinsics.checkNotNullParameter(rhs, "rhs");
        Integer numValueOf = Integer.valueOf(((List) this.a.getValue()).indexOf(lhs.key()));
        if (numValueOf.intValue() != -1) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            numValueOf = null;
        }
        int iIntValue2 = 1000;
        if (numValueOf != null) {
            iIntValue = numValueOf.intValue();
        } else {
            iIntValue = 1000;
        }
        Integer numValueOf2 = Integer.valueOf(((List) this.a.getValue()).indexOf(rhs.key()));
        if (numValueOf2.intValue() != -1) {
            iIntValue2 = numValueOf2.intValue();
        }
        return iIntValue - iIntValue2;
    }
}
