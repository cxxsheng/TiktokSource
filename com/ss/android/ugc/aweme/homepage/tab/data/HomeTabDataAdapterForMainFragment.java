package com.ss.android.ugc.aweme.homepage.tab.data;

import X.C2208231BNy;
import X.C2208361BOl;
import X.C2208411BOq;
import X.C2208461BOv;
import X.C806920VeJ;
import X.InterfaceC2208311BOg;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.homepage.api.constant.Quadruple;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes42.dex */
public final class HomeTabDataAdapterForMainFragment extends TabCacheAdapter<Quadruple<? extends List<? extends String>, ? extends List<? extends Integer>, ? extends List<? extends String>, ? extends List<? extends String>>> {
    @Override // com.ss.android.ugc.aweme.homepage.tab.data.TabCacheAdapter
    /* renamed from: realConvert, reason: merged with bridge method [inline-methods] */
    public Quadruple<? extends List<? extends String>, ? extends List<? extends Integer>, ? extends List<? extends String>, ? extends List<? extends String>> realConvert2() {
        Quadruple<? extends List<? extends String>, ? extends List<? extends Integer>, ? extends List<? extends String>, ? extends List<? extends String>> quadruple = new Quadruple<>(new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList());
        C2208461BOv c2208461BOv = C2208461BOv.LIZ;
        InterfaceC2208311BOg interfaceC2208311BOgLIZIZ = C2208461BOv.LIZIZ();
        for (String str : interfaceC2208311BOgLIZIZ.LIZLLL()) {
            C2208411BOq c2208411BOqLIZIZ = C2208361BOl.LIZIZ(str);
            C2208231BNy c2208231BNyLJIIJJI = interfaceC2208311BOgLIZIZ.LJIIJJI(str);
            if (c2208231BNyLJIIJJI != null) {
                List<? extends String> first = quadruple.getFirst();
                String strLJ = c2208231BNyLJIIJJI.LJ();
                if (strLJ == null) {
                    strLJ = "";
                }
                first.add(strLJ);
                quadruple.getSecond().add(Integer.valueOf(c2208411BOqLIZIZ.LIZJ));
                quadruple.getThird().add(c2208411BOqLIZIZ.LIZLLL);
                quadruple.getForth().add(str);
            }
        }
        C806920VeJ c806920VeJ = C806920VeJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("realConvert ");
        sb.append(quadruple.getSecond());
        c806920VeJ.LIZLLL("HomeTabDataAdapterForMainFragment", StringBuilderCache.release(sb));
        return quadruple;
    }
}
