package com.bytedance.android.window.shop.repository.tab.datasource.mapping;

import X.C0NPE;
import X.C2246508kO;
import X.C607600Nlb;
import X.C609730Np2;
import X.C609830NpC;
import X.C609860NpF;
import X.C609900NpJ;
import X.C610070Npa;
import X.C610290Npw;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class WindowDataMapper$headerTransformers$3 extends FunctionReferenceImpl implements Function1<Object, C0NPE> {
    public WindowDataMapper$headerTransformers$3(Object obj) {
        super(1, obj, C607600Nlb.class, "everyoneTalkDto2Vo", "everyoneTalkDto2Vo(Ljava/lang/Object;)Lcom/bytedance/android/window/shop/repository/tab/entity/ShopWindowItemVO;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function1
    public final C0NPE invoke(Object p0) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        C609730Np2 dto = (C609730Np2) p0;
        Intrinsics.checkNotNullParameter(dto, "dto");
        C609900NpJ c609900NpJ = new C609900NpJ();
        List<C609830NpC> listLIZIZ = dto.LIZIZ();
        C610290Npw c610290NpwLIZ = null;
        if (listLIZIZ != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ, 10));
            for (C609830NpC dto2 : listLIZIZ) {
                Intrinsics.checkNotNullParameter(dto2, "dto");
                C2246508kO c2246508kO = new C2246508kO();
                c2246508kO.LIZ = dto2.LIZIZ();
                c2246508kO.LIZIZ = dto2.LIZ();
                arrayList.add(c2246508kO);
            }
        } else {
            arrayList = null;
        }
        c609900NpJ.j = arrayList;
        C609860NpF c609860NpFLIZ = dto.LIZ();
        if (c609860NpFLIZ != null) {
            c610290NpwLIZ = C610070Npa.LIZ(c609860NpFLIZ);
        }
        c609900NpJ.k = c610290NpwLIZ;
        return c609900NpJ;
    }
}
