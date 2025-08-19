package com.bytedance.android.window.shop.repository.tab.datasource.mapping;

import X.C0NOH;
import X.C0NPE;
import X.C607020Nkf;
import X.C607040Nkh;
import X.C607060Nkj;
import X.C607280Nl5;
import X.C607550NlW;
import X.C607570NlY;
import X.C608240Nmd;
import X.C608870Nne;
import X.C608970Nno;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class WindowDataMapper$multiTransformers$2 extends FunctionReferenceImpl implements Function1<Object, List<? extends C0NPE>> {
    public WindowDataMapper$multiTransformers$2(Object obj) {
        super(1, obj, C607550NlW.class, "hotsaleProductListDto2VoList", "hotsaleProductListDto2VoList(Ljava/lang/Object;)Ljava/util/List;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final List<? extends C0NPE> invoke(Object p0) {
        Object next;
        C607280Nl5 c607280Nl5;
        int size;
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        C607020Nkf c607020Nkf = (C607020Nkf) p0;
        ArrayList arrayList = new ArrayList();
        C607060Nkj c607060NkjLIZIZ = c607020Nkf.LIZIZ();
        boolean zBooleanValue = false;
        if (c607060NkjLIZIZ != null) {
            String strLIZIZ = c607060NkjLIZIZ.LIZIZ();
            String str = "";
            if (strLIZIZ == null) {
                strLIZIZ = "";
            }
            String strLIZJ = c607060NkjLIZIZ.LIZJ();
            if (strLIZJ == null) {
                strLIZJ = "";
            }
            String strLIZ = c607060NkjLIZIZ.LIZ();
            if (strLIZ != null) {
                str = strLIZ;
            }
            List<C607040Nkh> listLIZJ = c607020Nkf.LIZJ();
            if (listLIZJ != null) {
                size = listLIZJ.size();
            } else {
                size = 0;
            }
            arrayList.add(new C0NOH(strLIZIZ, strLIZJ, str, size));
        }
        List<C607040Nkh> listLIZJ2 = c607020Nkf.LIZJ();
        if (listLIZJ2 != null) {
            for (C607040Nkh item : listLIZJ2) {
                C607570NlY.LIZ.getClass();
                Intrinsics.checkNotNullParameter(item, "item");
                C608970Nno c608970NnoLIZ = C608870Nne.LIZ(item);
                c608970NnoLIZ.y = item.LIZIZ();
                c608970NnoLIZ.C.LIZIZ(C608240Nmd.LJJIII, Integer.valueOf(item.LIZIZ()));
                arrayList.add(new C607280Nl5(c608970NnoLIZ));
            }
        }
        Iterator it = arrayList.iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
        } while (!(next instanceof C607280Nl5));
        if ((next instanceof C607280Nl5) && (c607280Nl5 = (C607280Nl5) next) != null) {
            Boolean boolLIZ = c607020Nkf.LIZ();
            if (boolLIZ != null) {
                zBooleanValue = boolLIZ.booleanValue();
            }
            c607280Nl5.o = zBooleanValue;
        }
        return arrayList;
    }
}
