package com.bytedance.android.window.shop.repository.tab.datasource.mapping;

import X.AnonymousClass0303;
import X.C0NPE;
import X.C607600Nlb;
import X.C609680Nox;
import X.C609710Np0;
import X.C609740Np3;
import X.C609780Np7;
import X.C609790Np8;
import X.C609810NpA;
import X.C609860NpF;
import X.C609870NpG;
import X.C610070Npa;
import X.C610140Nph;
import X.C610180Npl;
import X.C610200Npn;
import X.C610290Npw;
import com.bytedance.android.ec.model.response.anchorv3.AuthorReputationDTO;
import com.bytedance.android.ec.window.base.repository.vo.WindowAuthorReputationVO;
import com.bytedance.android.window.shop.repository.vo.PopularRankInfoVO;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class WindowDataMapper$headerTransformers$1 extends FunctionReferenceImpl implements Function1<Object, C0NPE> {
    public WindowDataMapper$headerTransformers$1(Object obj) {
        super(1, obj, C607600Nlb.class, "authorInfo2Vo", "authorInfo2Vo(Ljava/lang/Object;)Lcom/bytedance/android/window/shop/repository/tab/entity/ShopWindowItemVO;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function1
    public final C0NPE invoke(Object p0) {
        C610180Npl c610180Npl;
        C610290Npw c610290NpwLIZ;
        ArrayList arrayList;
        ArrayList arrayList2;
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        C609680Nox dto = (C609680Nox) p0;
        Intrinsics.checkNotNullParameter(dto, "dto");
        C609740Np3 c609740Np3 = new C609740Np3();
        c609740Np3.k = dto.LIZIZ();
        C609790Np8 c609790Np8LJIIL = dto.LJIIL();
        if (c609790Np8LJIIL != null) {
            PopularRankInfoVO.Companion.getClass();
            String strLIZIZ = c609790Np8LJIIL.LIZIZ();
            if (strLIZIZ != null && strLIZIZ.length() != 0) {
                PopularRankInfoVO popularRankInfoVO = new PopularRankInfoVO();
                popularRankInfoVO.setRankId(c609790Np8LJIIL.LIZ());
                popularRankInfoVO.setRankText(c609790Np8LJIIL.LIZJ());
                popularRankInfoVO.setRankSchema(c609790Np8LJIIL.LIZIZ());
                popularRankInfoVO.setTrackId(c609790Np8LJIIL.LIZLLL());
            }
        }
        C609870NpG c609870NpG = WindowAuthorReputationVO.Companion;
        AuthorReputationDTO authorReputationDTOLJIILIIL = dto.LJIILIIL();
        c609870NpG.getClass();
        C609870NpG.LIZ(authorReputationDTOLJIILIIL);
        C609780Np7 c609780Np7LJIIJJI = dto.LJIIJJI();
        ArrayList arrayList3 = null;
        if (c609780Np7LJIIJJI != null) {
            c610180Npl = new C610180Npl();
            c610180Npl.LIZ = c609780Np7LJIIJJI.LIZIZ();
            c610180Npl.LIZIZ = c609780Np7LJIIJJI.LIZ();
        } else {
            c610180Npl = null;
        }
        c609740Np3.l = c610180Npl;
        C609860NpF c609860NpFLIZLLL = dto.LIZLLL();
        if (c609860NpFLIZLLL != null) {
            c610290NpwLIZ = C610070Npa.LIZ(c609860NpFLIZLLL);
        } else {
            c610290NpwLIZ = null;
        }
        c609740Np3.f1893m = c610290NpwLIZ;
        c609740Np3.s = dto.LJFF();
        c609740Np3.u = dto.LJI();
        List<C609810NpA> listLJIIIIZZ = dto.LJIIIIZZ();
        if (listLJIIIIZZ != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIIIIZZ, 10));
            for (C609810NpA dto2 : listLJIIIIZZ) {
                Intrinsics.checkNotNullParameter(dto2, "dto");
                C610200Npn c610200Npn = new C610200Npn();
                c610200Npn.LIZ = dto2.LIZ();
                c610200Npn.LIZIZ = dto2.LIZJ();
                c610200Npn.LIZJ = dto2.LIZIZ();
                arrayList.add(c610200Npn);
            }
        } else {
            arrayList = null;
        }
        c609740Np3.o = arrayList;
        List<AnonymousClass0303> listLJIIJ = dto.LJIIJ();
        if (listLJIIJ != null) {
            arrayList2 = new ArrayList();
            Iterator<T> it = listLJIIJ.iterator();
            while (it.hasNext()) {
                C610140Nph c610140NphLIZ = C609710Np0.LIZ((AnonymousClass0303) it.next());
                if (c610140NphLIZ != null) {
                    arrayList2.add(c610140NphLIZ);
                }
            }
        } else {
            arrayList2 = null;
        }
        c609740Np3.p = arrayList2;
        List<AnonymousClass0303> listLJIIIZ = dto.LJIIIZ();
        if (listLJIIIZ != null) {
            arrayList3 = new ArrayList();
            Iterator<T> it2 = listLJIIIZ.iterator();
            while (it2.hasNext()) {
                C610140Nph c610140NphLIZ2 = C609710Np0.LIZ((AnonymousClass0303) it2.next());
                if (c610140NphLIZ2 != null) {
                    arrayList3.add(c610140NphLIZ2);
                }
            }
        }
        c609740Np3.q = arrayList3;
        c609740Np3.n = dto.LJII();
        c609740Np3.v = dto.LIZJ();
        c609740Np3.f1894t = dto.LJ();
        c609740Np3.r = dto.LIZ();
        return c609740Np3;
    }
}
