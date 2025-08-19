package com.ss.android.ugc.aweme.nita.inflate;

import X.C934210aJE;
import android.app.Activity;
import android.view.View;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.nita.api.AbsNitaView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class DynamicInflateImpl implements IDynamicInflate {
    public static volatile DynamicInflateImpl LIZJ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(738));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(963));

    public static DynamicInflateImpl LIZ() {
        if (LIZJ == null) {
            synchronized (DynamicInflateImpl.class) {
                if (LIZJ == null) {
                    LIZJ = new DynamicInflateImpl();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.nita.inflate.IDynamicInflate
    public final int findLayoutIdByName(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Integer num = (Integer) ((HashMap) this.LIZ.getValue()).get(name);
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.nita.inflate.IDynamicInflate
    public final void inflateForName(List<String> nameList) {
        Intrinsics.checkNotNullParameter(nameList, "nameList");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = nameList.iterator();
        while (it.hasNext()) {
            int iFindLayoutIdByName = findLayoutIdByName((String) it.next());
            if (iFindLayoutIdByName != -1) {
                arrayList.add(Integer.valueOf(iFindLayoutIdByName));
            }
        }
        Nita nita = Nita.INSTANCE;
        if (!nita.hasNitaView("dynamic_nita_view_tag")) {
            nita.addNitaView((AbsNitaView) this.LIZIZ.getValue());
        }
        C934210aJE c934210aJE = (C934210aJE) this.LIZIZ.getValue();
        c934210aJE.getClass();
        c934210aJE.a.clear();
        c934210aJE.a.addAll(arrayList);
        nita.preCreateView("dynamic_nita_view_tag", 1, null);
    }

    @Override // com.ss.android.ugc.aweme.nita.inflate.IDynamicInflate
    public final View getView(int i, Activity replaceActivity) {
        Intrinsics.checkNotNullParameter(replaceActivity, "replaceActivity");
        Nita nita = Nita.INSTANCE;
        if (!nita.hasNitaView("dynamic_nita_view_tag") || !Nita.LJIIJJI(i, null, "dynamic_nita_view_tag")) {
            return null;
        }
        return ((AbsGlobalNitaView) nita.getNitaView("dynamic_nita_view_tag")).getReuseViewWithActvity(i, replaceActivity, true);
    }
}
