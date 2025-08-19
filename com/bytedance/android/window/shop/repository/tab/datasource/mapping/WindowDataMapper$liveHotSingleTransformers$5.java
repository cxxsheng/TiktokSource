package com.bytedance.android.window.shop.repository.tab.datasource.mapping;

import X.C0NPE;
import X.C606080Nj9;
import X.C607570NlY;
import X.C608240Nmd;
import X.C608890Nng;
import X.C608920Nnj;
import X.C608930Nnk;
import X.C608940Nnl;
import X.C608970Nno;
import X.C609020Nnt;
import com.bytedance.android.ec.window.base.repository.dto.WindowV2ProductItemDTO;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class WindowDataMapper$liveHotSingleTransformers$5 extends FunctionReferenceImpl implements Function1<Object, C0NPE> {
    public WindowDataMapper$liveHotSingleTransformers$5(Object obj) {
        super(1, obj, C607570NlY.class, "liveTopSellingProductDto2Vo", "liveTopSellingProductDto2Vo(Ljava/lang/Object;)Lcom/bytedance/android/window/shop/repository/tab/entity/ShopWindowItemVO;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function1
    public final C0NPE invoke(Object p0) {
        List<WindowV2ProductItemDTO.WindowCardHeaderLabelInfo> listLIZLLL;
        C606080Nj9 c606080Nj9;
        C606080Nj9 c606080Nj92;
        C606080Nj9 c606080Nj93;
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        C608920Nnj dto = (C608920Nnj) p0;
        Intrinsics.checkNotNullParameter(dto, "dto");
        WindowV2ProductItemDTO windowV2ProductItemDTO = dto.LIZ;
        if (windowV2ProductItemDTO != null) {
            listLIZLLL = windowV2ProductItemDTO.LIZLLL();
        } else {
            listLIZLLL = null;
        }
        C608970Nno c608970Nno = new C608970Nno(listLIZLLL);
        WindowV2ProductItemDTO windowV2ProductItemDTO2 = dto.LIZ;
        if (windowV2ProductItemDTO2 != null) {
            C609020Nnt.LIZ(windowV2ProductItemDTO2, c608970Nno);
        }
        C608940Nnl c608940NnlLIZ = dto.LIZ();
        if (c608940NnlLIZ != null) {
            c608970Nno.S = C608930Nnk.LIZ(c608940NnlLIZ);
        }
        C608890Nng c608890Nng = new C608890Nng(c608970Nno);
        C608970Nno c608970Nno2 = c608890Nng.j;
        if (c608970Nno2 != null && (c606080Nj93 = c608970Nno2.C) != null) {
            c606080Nj93.LIZIZ(C608240Nmd.LIZ, "live_order");
        }
        C608970Nno c608970Nno3 = c608890Nng.j;
        if (c608970Nno3 != null && (c606080Nj92 = c608970Nno3.C) != null) {
            c606080Nj92.LIZIZ(C608240Nmd.LJ, "112002");
        }
        C608970Nno c608970Nno4 = c608890Nng.j;
        if (c608970Nno4 != null && (c606080Nj9 = c608970Nno4.C) != null) {
            c606080Nj9.LIZIZ(C608240Nmd.LJJIIJ, c608890Nng);
        }
        return c608890Nng;
    }
}
