package com.bytedance.android.window.shop.repository.tab.datasource.mapping;

import X.C0NPE;
import X.C606080Nj9;
import X.C607190Nkw;
import X.C607550NlW;
import X.C607680Nlj;
import X.C607700Nll;
import X.C608240Nmd;
import X.C609020Nnt;
import X.C611590Ns2;
import com.bytedance.android.ec.window.base.SyncType;
import com.bytedance.android.ec.window.base.repository.dto.WindowV2ProductItemDTO;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class WindowDataMapper$multiTransformers$1 extends FunctionReferenceImpl implements Function1<Object, List<? extends C0NPE>> {
    public WindowDataMapper$multiTransformers$1(Object obj) {
        super(1, obj, C607550NlW.class, "productSyncDto2VoList", "productSyncDto2VoList(Ljava/lang/Object;)Ljava/util/List;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final List<? extends C0NPE> invoke(Object p0) {
        int size;
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        C607680Nlj c607680Nlj = (C607680Nlj) p0;
        ArrayList arrayList = new ArrayList();
        String strLIZJ = c607680Nlj.LIZJ();
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        List<WindowV2ProductItemDTO> listLIZ = c607680Nlj.LIZ();
        int i = 0;
        if (listLIZ != null) {
            size = listLIZ.size();
        } else {
            size = 0;
        }
        arrayList.add(new C607190Nkw(strLIZJ, size, c607680Nlj.LIZIZ()));
        List<WindowV2ProductItemDTO> listLIZ2 = c607680Nlj.LIZ();
        if (listLIZ2 != null) {
            for (Object obj : listLIZ2) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                WindowV2ProductItemDTO dto = (WindowV2ProductItemDTO) obj;
                Intrinsics.checkNotNullParameter(dto, "dto");
                C611590Ns2 c611590Ns2 = new C611590Ns2(dto.LIZLLL());
                C609020Nnt.LIZ(dto, c611590Ns2);
                C607700Nll c607700Nll = new C607700Nll(c611590Ns2);
                C606080Nj9 c606080Nj9 = c607700Nll.j.C;
                c606080Nj9.LIZIZ(C608240Nmd.LIZLLL, "product_card");
                c606080Nj9.LIZIZ(C608240Nmd.LIZ, "product_card");
                c606080Nj9.LIZIZ(C608240Nmd.LJIJ, Boolean.TRUE);
                c606080Nj9.LIZIZ(C608240Nmd.LJJIII, Integer.valueOf(i2));
                SyncType syncTypeLIZIZ = c607680Nlj.LIZIZ();
                if (syncTypeLIZIZ != null) {
                    c606080Nj9.LIZIZ(C608240Nmd.LJ, syncTypeLIZIZ.getType());
                }
                arrayList.add(c607700Nll);
                i = i2;
            }
        }
        return arrayList;
    }
}
