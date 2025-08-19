package com.ss.android.ugc.aweme.search.common.tab;

import X.C0ZJ9;
import X.C1174170gYG;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class ECTabFeedManager extends ViewModel implements C0ZJ9 {
    public static final /* synthetic */ int c = 0;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(689));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(688));

    public final C1174170gYG al1() {
        return (C1174170gYG) this.a.getValue();
    }

    @Override // X.C0ZJ9
    public final List<TabFeedModel> m9() {
        return al1().LIZIZ();
    }

    public final TabFeedModel Yk1(int i) {
        List<TabFeedModel> listLIZIZ = al1().LIZIZ();
        if (i < listLIZIZ.size() && i >= 0) {
            return listLIZIZ.get(i);
        }
        return null;
    }

    public final TabFeedModel Zk1(int i) {
        C1174170gYG c1174170gYGAl1 = al1();
        if (i >= 0) {
            if (i < c1174170gYGAl1.LIZIZ().size()) {
                return c1174170gYGAl1.LIZIZ().get(i);
            }
            return null;
        }
        c1174170gYGAl1.getClass();
        return null;
    }

    @Override // X.C0ZJ9
    public final TabFeedModel w40(String tabType) {
        Object next;
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        C1174170gYG c1174170gYGAl1 = al1();
        c1174170gYGAl1.getClass();
        Iterator<T> it = c1174170gYGAl1.LIZIZ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (tabType.equals(((TabFeedModel) next).tabType)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (TabFeedModel) next;
    }

    @Override // X.C0ZJ9
    public final int z80(String tabType) {
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        C1174170gYG c1174170gYGAl1 = al1();
        c1174170gYGAl1.getClass();
        Iterator<TabFeedModel> it = c1174170gYGAl1.LIZIZ().iterator();
        int i = 0;
        while (it.hasNext()) {
            if (!Intrinsics.areEqual(it.next().tabType, tabType)) {
                i++;
            } else {
                return i;
            }
        }
        return -1;
    }
}
