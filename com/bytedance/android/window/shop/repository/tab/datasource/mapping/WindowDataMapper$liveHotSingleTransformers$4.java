package com.bytedance.android.window.shop.repository.tab.datasource.mapping;

import X.C0NPE;
import X.C607570NlY;
import X.C607620Nld;
import X.C608900Nnh;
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
public /* synthetic */ class WindowDataMapper$liveHotSingleTransformers$4 extends FunctionReferenceImpl implements Function1<Object, C0NPE> {
    public WindowDataMapper$liveHotSingleTransformers$4(Object obj) {
        super(1, obj, C607570NlY.class, "liveRecommendProductDto2Vo", "liveRecommendProductDto2Vo(Ljava/lang/Object;)Lcom/bytedance/android/window/shop/repository/tab/entity/ShopWindowItemVO;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function1
    public final C0NPE invoke(Object p0) {
        List<WindowV2ProductItemDTO.WindowCardHeaderLabelInfo> listLIZLLL;
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        C608900Nnh dto = (C608900Nnh) p0;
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
        c608970Nno.T = dto.LIZ();
        C608940Nnl c608940NnlLIZIZ = dto.LIZIZ();
        if (c608940NnlLIZIZ != null) {
            c608970Nno.S = C608930Nnk.LIZ(c608940NnlLIZIZ);
        }
        return new C607620Nld(c608970Nno);
    }
}
