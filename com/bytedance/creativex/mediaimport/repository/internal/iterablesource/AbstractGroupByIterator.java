package com.bytedance.creativex.mediaimport.repository.internal.iterablesource;

import X.C0IFC;
import X.C0M8W;
import X.InterfaceC567510M7m;
import X.InterfaceC567540M7p;
import X.InterfaceC567620M7x;
import X.InterfaceC568000M9j;
import com.bytedance.creativex.mediaimport.repository.api.AbstractMaterialIterator;
import io.reactivex.Single;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public abstract class AbstractGroupByIterator<DATA, REGROUP_PARAM> extends AbstractMaterialIterator<DATA, C0IFC, Unit> implements C0M8W<DATA, REGROUP_PARAM> {
    public final Map<Class<Object>, Function0<Object>> c;
    public final Lazy d;
    public InterfaceC567510M7m e;

    @Override // X.C0M8W
    public InterfaceC567540M7p LIZJ() {
        return (InterfaceC567540M7p) this.d.getValue();
    }

    @Override // X.C0M8W
    public Single<? extends List<DATA>> LIZIZ(List<? extends InterfaceC568000M9j> materialList) {
        Intrinsics.checkNotNullParameter(materialList, "materialList");
        Single<? extends List<DATA>> singleNever = Single.never();
        Intrinsics.checkNotNullExpressionValue(singleNever, "never(...)");
        return singleNever;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AbstractGroupByIterator(InterfaceC567620M7x<InterfaceC568000M9j> broadcastSource, Map<Class<Object>, ? extends Function0<Object>> processorProvider, C0IFC startCursor) {
        super(startCursor);
        Intrinsics.checkNotNullParameter(broadcastSource, "broadcastSource");
        Intrinsics.checkNotNullParameter(processorProvider, "processorProvider");
        Intrinsics.checkNotNullParameter(startCursor, "startCursor");
        this.c = processorProvider;
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(115));
        new LinkedHashMap();
    }
}
