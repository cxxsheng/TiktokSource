package com.ss.ugc.aweme.creative.component;

import X.C1369700ldd;
import X.C1369910ldy;
import X.C764110TrS;
import X.InterfaceC1369320ld1;
import X.InterfaceC383470Ety;
import X.InterfaceC760420TlV;
import com.bytedance.creationmodel.lite.DataComponent;
import com.ss.ugc.aweme.creative.FilterModel;
import com.ss.ugc.aweme.creative.InfiniFilterData;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public abstract class AbsInfiniFilterDataComponent<T extends InterfaceC383470Ety> extends DataComponent<T, InfiniFilterData> implements InterfaceC1369320ld1 {
    public final Lazy d;

    @Override // X.InterfaceC1369320ld1
    public final C1369700ldd<List<FilterModel>> LLLLLLLLLL() {
        return (C1369700ldd) this.d.getValue();
    }

    public AbsInfiniFilterDataComponent() {
        super(InfiniFilterData.class);
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29((AbsInfiniFilterDataComponent) this, 1284));
    }

    @Override // X.InterfaceC1369320ld1
    public final List<FilterModel> getFilters() {
        return ((InfiniFilterData) ((InterfaceC760420TlV) ((C764110TrS) this.b.getValue()).LIZIZ.invoke())).getFilters();
    }

    public static InfiniFilterData u0(InfiniFilterData initial, Function1 block) {
        Intrinsics.checkNotNullParameter(initial, "initial");
        Intrinsics.checkNotNullParameter(block, "block");
        C1369910ldy c1369910ldy = new C1369910ldy(initial);
        block.invoke(c1369910ldy);
        return c1369910ldy.LIZ.copy(c1369910ldy.LIZIZ);
    }
}
