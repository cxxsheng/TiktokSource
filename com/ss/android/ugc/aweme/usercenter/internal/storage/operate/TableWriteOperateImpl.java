package com.ss.android.ugc.aweme.usercenter.internal.storage.operate;

import X.AbstractC380560EpH;
import X.InterfaceC379210En6;
import X.InterfaceC379220En7;
import X.InterfaceC379550Ene;
import X.InterfaceC381750ErC;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import com.ss.android.ugc.aweme.usercenter.service.UCUserRelationStatusLocalUpdateService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class TableWriteOperateImpl<M extends InterfaceC379220En7, IM, E extends AbstractC380560EpH> implements InterfaceC381750ErC<M> {
    public final String LIZ;
    public final InterfaceC379210En6<M, IM, E> LIZIZ;
    public final Function0<InterfaceC379550Ene<M, E>> LIZJ;
    public final Lazy LIZLLL;

    @Override // X.InterfaceC381750ErC
    public final void delete(List<String> ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        if (!UCUserRelationStatusLocalUpdateService.LJIIIZ(this.LIZ)) {
            return;
        }
        ((InterfaceC379550Ene) this.LIZLLL.getValue()).LIZJ(this.LIZ).LJI(CollectionsKt___CollectionsKt.filterNotNull(ids), null);
    }

    @Override // X.InterfaceC381750ErC
    public final void LIZ(List<? extends M> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        if (!UCUserRelationStatusLocalUpdateService.LJIIIZ(this.LIZ)) {
            return;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(items, 10));
        Iterator<? extends M> it = items.iterator();
        while (it.hasNext()) {
            arrayList.add(this.LIZIZ.LJFF(it.next()));
        }
        ((InterfaceC379550Ene) this.LIZLLL.getValue()).LIZJ(this.LIZ).LIZ(arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TableWriteOperateImpl(UCTable table, String scene, InterfaceC379210En6<M, IM, E> modelConverter, Function0<? extends InterfaceC379550Ene<M, E>> storageProvider) {
        Intrinsics.checkNotNullParameter(table, "table");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(modelConverter, "modelConverter");
        Intrinsics.checkNotNullParameter(storageProvider, "storageProvider");
        this.LIZ = scene;
        this.LIZIZ = modelConverter;
        this.LIZJ = storageProvider;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 420));
    }
}
