package com.bytedance.creativex.mediaimport.repository.internal.strategy;

import X.C0GRD;
import X.C0I34;
import X.C0M93;
import X.C0M99;
import X.InterfaceC546960LQl;
import X.InterfaceC567750M8k;
import X.InterfaceC567760M8l;
import X.InterfaceC568000M9j;
import com.bytedance.creativex.mediaimport.repository.api.BuiltInMaterialType;
import java.util.Comparator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class DefaultCategoryStrategy implements InterfaceC567760M8l {
    public final List<C0M99> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new C0M99[]{C0M93.LIZ(), C0M93.LIZJ(), C0M93.LIZIZ()});
    public final List<BuiltInMaterialType> LIZIZ;
    public final List<BuiltInMaterialType> LIZJ;
    public final Function1<InterfaceC546960LQl, Class<? extends InterfaceC567750M8k>> LIZLLL;

    @Override // X.InterfaceC567760M8l, X.InterfaceC567550M7q
    public Comparator<InterfaceC546960LQl> getComparator() {
        return null;
    }

    @Override // X.InterfaceC567760M8l
    public final List<C0M99> w1() {
        return this.LIZ;
    }

    @Override // X.InterfaceC567760M8l
    public final Function1<InterfaceC546960LQl, Class<? extends InterfaceC567750M8k>> x1() {
        return this.LIZLLL;
    }

    public DefaultCategoryStrategy() {
        BuiltInMaterialType builtInMaterialType = BuiltInMaterialType.ALL;
        this.LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new BuiltInMaterialType[]{builtInMaterialType, BuiltInMaterialType.VIDEO});
        this.LIZJ = CollectionsKt__CollectionsKt.listOf((Object[]) new BuiltInMaterialType[]{builtInMaterialType, BuiltInMaterialType.IMAGE});
        this.LIZLLL = AFLambdaS367S0000000_13.get$arr$(24);
    }

    @Override // X.InterfaceC567550M7q
    public final List<InterfaceC546960LQl> LIZJ(InterfaceC568000M9j item) {
        Intrinsics.checkNotNullParameter(item, "item");
        C0GRD sourceType = item.getSourceType();
        BuiltInMaterialType builtInMaterialType = BuiltInMaterialType.VIDEO;
        if (sourceType == builtInMaterialType) {
            return this.LIZIZ;
        }
        BuiltInMaterialType builtInMaterialType2 = BuiltInMaterialType.IMAGE;
        if (sourceType == builtInMaterialType2) {
            return this.LIZJ;
        }
        int i = C0I34.LIZ[item.getType().ordinal()];
        if (i != 1) {
            if (i == 2) {
                return CollectionsKt__CollectionsJVMKt.listOf(builtInMaterialType2);
            }
            throw new NoWhenBranchMatchedException();
        }
        return CollectionsKt__CollectionsJVMKt.listOf(builtInMaterialType);
    }
}
