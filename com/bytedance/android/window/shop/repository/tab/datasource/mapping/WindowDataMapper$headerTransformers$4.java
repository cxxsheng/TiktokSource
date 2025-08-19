package com.bytedance.android.window.shop.repository.tab.datasource.mapping;

import X.C0NPE;
import X.C416801cx;
import X.C607600Nlb;
import X.C610080Npb;
import X.C615870Nyw;
import X.C615890Nyy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class WindowDataMapper$headerTransformers$4 extends FunctionReferenceImpl implements Function1<Object, C0NPE> {
    public WindowDataMapper$headerTransformers$4(Object obj) {
        super(1, obj, C607600Nlb.class, "bubble2Vo", "bubble2Vo(Ljava/lang/Object;)Lcom/bytedance/android/window/shop/repository/tab/entity/ShopWindowItemVO;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function1
    public final C0NPE invoke(Object p0) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        C416801cx dto = (C416801cx) p0;
        Intrinsics.checkNotNullParameter(dto, "dto");
        C610080Npb c610080Npb = new C610080Npb();
        List<C615890Nyy> listLIZ = dto.LIZ();
        if (listLIZ != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10));
            Iterator<T> it = listLIZ.iterator();
            while (it.hasNext()) {
                arrayList.add(C615870Nyw.LIZ((C615890Nyy) it.next()));
            }
        } else {
            arrayList = null;
        }
        c610080Npb.j = arrayList;
        return c610080Npb;
    }
}
