package com.ss.android.ugc.aweme.framework.tabfeed;

import X.AbstractC1170380gS9;
import X.C0ZJ9;
import X.C1165780gKj;
import X.C1170370gS8;
import X.C1170430gSE;
import androidx.lifecycle.ViewModel;
import com.bytedance.apm.ApmAgent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.ITabFeed;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.search.mob.SearchBasicStrategyAbnormalFlowEvent;
import com.ss.android.ugc.aweme.search.op.utils.SearchJson;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class TabFeedManager extends ViewModel implements C0ZJ9 {
    public static final /* synthetic */ int d = 0;
    public AbstractC1170380gS9 a;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 296));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(371));

    public final C1170370gS8 cl1() {
        return (C1170370gS8) this.b.getValue();
    }

    @Override // X.C0ZJ9
    public final List<TabFeedModel> m9() {
        return cl1().LIZIZ();
    }

    public final TabFeedModel al1(int i) {
        C1170370gS8 c1170370gS8Cl1 = cl1();
        if (i >= 0) {
            if (i < c1170370gS8Cl1.LIZJ()) {
                return c1170370gS8Cl1.LIZIZ().get(i);
            }
            return null;
        }
        c1170370gS8Cl1.getClass();
        return null;
    }

    public final void el1(AbstractC1170380gS9 tabSource) {
        Intrinsics.checkNotNullParameter(tabSource, "tabSource");
        this.a = tabSource;
        C1170370gS8 c1170370gS8Cl1 = cl1();
        c1170370gS8Cl1.getClass();
        c1170370gS8Cl1.LJFF = tabSource;
        c1170370gS8Cl1.LJ();
        C1165780gKj.LJFF(null);
    }

    public final ITabFeed Yk1(TabFeedModel tabFeedModel) {
        Intrinsics.checkNotNullParameter(tabFeedModel, "tabFeedModel");
        C1170430gSE c1170430gSE = (C1170430gSE) this.c.getValue();
        c1170430gSE.getClass();
        Integer num = tabFeedModel.feedType;
        if (num != null) {
            num.intValue();
            Map<String, ITabFeed> map = c1170430gSE.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(tabFeedModel.tabType);
            sb.append('_');
            sb.append(tabFeedModel.feedType);
            return (ITabFeed) ((ConcurrentHashMap) map).get(StringBuilderCache.release(sb));
        }
        return null;
    }

    public final int bl1(TabFeedModel tabFeedModel) {
        Intrinsics.checkNotNullParameter(tabFeedModel, "tabFeedModel");
        C1170370gS8 c1170370gS8Cl1 = cl1();
        c1170370gS8Cl1.getClass();
        List<TabFeedModel> listLIZIZ = c1170370gS8Cl1.LIZIZ();
        int iIndexOf = listLIZIZ.indexOf(tabFeedModel);
        if (iIndexOf < 0) {
            Iterator<TabFeedModel> it = listLIZIZ.iterator();
            int i = 0;
            while (it.hasNext()) {
                if (!Intrinsics.areEqual(it.next().tabType, tabFeedModel.tabType)) {
                    i++;
                } else {
                    return i;
                }
            }
            return -1;
        }
        return iIndexOf;
    }

    @Override // X.C0ZJ9
    public final TabFeedModel w40(String tabType) {
        Object next;
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        C1170370gS8 c1170370gS8Cl1 = cl1();
        c1170370gS8Cl1.getClass();
        Iterator<T> it = c1170370gS8Cl1.LIZIZ().iterator();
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
        C1170370gS8 c1170370gS8Cl1 = cl1();
        c1170370gS8Cl1.getClass();
        Iterator<TabFeedModel> it = c1170370gS8Cl1.LIZIZ().iterator();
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

    public final TabFeedModel Zk1(int i) {
        List<TabFeedModel> listLIZIZ = cl1().LIZIZ();
        if (i < listLIZIZ.size() && i >= 0) {
            return listLIZIZ.get(i);
        }
        SearchBasicStrategyAbnormalFlowEvent searchBasicStrategyAbnormalFlowEvent = new SearchBasicStrategyAbnormalFlowEvent();
        searchBasicStrategyAbnormalFlowEvent.LJLL(Integer.valueOf(i));
        searchBasicStrategyAbnormalFlowEvent.LJLJLLL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("position is invalid . size=");
        sb.append(listLIZIZ.size());
        sb.append(" position=");
        sb.append(i);
        searchBasicStrategyAbnormalFlowEvent.LJLJLJ(StringBuilderCache.release(sb));
        searchBasicStrategyAbnormalFlowEvent.LJLJL("10015");
        searchBasicStrategyAbnormalFlowEvent.post();
        return null;
    }

    public final boolean dl1(int i, String tabType) {
        boolean z;
        List<? extends TabFeedModel> list;
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        C1170370gS8 c1170370gS8Cl1 = cl1();
        c1170370gS8Cl1.getClass();
        List<? extends TabFeedModel> list2 = c1170370gS8Cl1.LIZJ;
        boolean zLJI = false;
        if (list2 != null && !list2.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        List<? extends TabFeedModel> mutableList = null;
        if (z) {
            SearchJson.LIZ.getClass();
            ApmAgent.monitorEvent("search_tab_manager", SearchJson.LJFF(null, "method", "reorderCurrentPageTabs"), SearchJson.LJFF(null, "msg", "current page tab models is empty"), null);
        } else {
            List<? extends TabFeedModel> listEmptyList = c1170370gS8Cl1.LIZJ;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            int i2 = 0;
            int i3 = -1;
            for (Object obj : listEmptyList) {
                int i4 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (Intrinsics.areEqual(((TabFeedModel) obj).tabType, tabType)) {
                    i3 = i2;
                }
                i2 = i4;
            }
            if (i3 == -1) {
                SearchJson.LIZ.getClass();
                ApmAgent.monitorEvent("search_tab_manager", SearchJson.LJFF(null, "method", "reorderCurrentPageTabs"), SearchJson.LJFF(null, "msg", "can't find target tab type at current PageTabs!"), null);
                return false;
            }
            List<? extends TabFeedModel> mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) listEmptyList);
            mutableList2.add(i, mutableList2.remove(i3));
            List<? extends TabFeedModel> list3 = c1170370gS8Cl1.LIZJ;
            if (list3 != null) {
                mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list3);
            }
            zLJI = c1170370gS8Cl1.LJI(mutableList2);
            if (zLJI) {
                if (!c1170370gS8Cl1.LIZLLL || (list = c1170370gS8Cl1.LJ) == null || list.isEmpty()) {
                    c1170370gS8Cl1.LJ = mutableList;
                }
                c1170370gS8Cl1.LIZLLL = true;
                return zLJI;
            }
        }
        return zLJI;
    }
}
