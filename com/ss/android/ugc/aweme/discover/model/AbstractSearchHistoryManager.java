package com.ss.android.ugc.aweme.discover.model;

import X.C1167180gMz;
import X.C1221010hlo;
import X.C2201991Azy;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.search.privacy.PrivacySearchManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.JsonParseUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public abstract class AbstractSearchHistoryManager implements ISearchHistoryManager {
    @Override // com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager
    public final void LIZ() {
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager
    public final void LIZLLL(String str) {
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager
    public void LJ() {
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager
    public void LJII(String uid, boolean z) {
        Intrinsics.checkNotNullParameter(uid, "uid");
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager
    public final void LJIIIIZZ() {
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager
    public String getKey() {
        return "recent_history";
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager
    public void LJIIIZ() {
        LJIIL(new ArrayList());
    }

    public AbstractSearchHistoryManager() {
        List<SearchHistory> listLIZJ = LIZJ();
        if (!listLIZJ.isEmpty() && listLIZJ.get(0).LJIIIIZZ() >= 16) {
            LJIIIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager
    public List<SearchHistory> LIZJ() {
        List<SearchHistory> listLIZLLL = C2201991Azy.LJ().LIZLLL(SearchHistory.class, getKey());
        Intrinsics.checkNotNullExpressionValue(listLIZLLL, "getArray(...)");
        return listLIZLLL;
    }

    public final void LJIIL(List<? extends SearchHistory> list) {
        C1221010hlo c1221010hloLJ = C2201991Azy.LJ();
        c1221010hloLJ.LJ().putString(getKey(), JsonParseUtils.LIZLLL(list)).apply();
        EventBusWrapper.postSticky(new C1167180gMz());
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager
    public void LIZIZ(SearchHistory history) {
        Intrinsics.checkNotNullParameter(history, "history");
        List<SearchHistory> listLIZJ = LIZJ();
        Iterator<SearchHistory> it = listLIZJ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            SearchHistory next = it.next();
            if (next.LJIIIIZZ() == history.LJIIIIZZ() && TextUtils.equals(next.LIZLLL(), history.LIZLLL())) {
                it.remove();
                break;
            }
        }
        LJIIL(listLIZJ);
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager
    public List<SearchHistory> LJIIJJI(int i) {
        ArrayList arrayList = new ArrayList();
        for (SearchHistory searchHistory : LIZJ()) {
            if (searchHistory.LJIIIIZZ() == i) {
                arrayList.add(searchHistory);
            }
            if (i == 0 && arrayList.size() == 10) {
                break;
            }
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager
    public void LJI(SearchHistory history) {
        Intrinsics.checkNotNullParameter(history, "history");
        if (PrivacySearchManager.LIZIZ()) {
            return;
        }
        List<SearchHistory> listLIZJ = LIZJ();
        Iterator<SearchHistory> it = listLIZJ.iterator();
        HashMap map = new HashMap();
        map.put(Integer.valueOf(history.LJIIIIZZ()), 1);
        while (it.hasNext()) {
            SearchHistory next = it.next();
            if (next.LJIIIIZZ() == history.LJIIIIZZ() && TextUtils.equals(next.LIZLLL(), history.LIZLLL())) {
                it.remove();
            } else {
                Integer num = (Integer) map.get(Integer.valueOf(next.LJIIIIZZ()));
                if (num == null) {
                    map.put(Integer.valueOf(next.LJIIIIZZ()), 1);
                } else if (next.LJIIIIZZ() == 0 && num.intValue() < 20) {
                    map.put(Integer.valueOf(next.LJIIIIZZ()), Integer.valueOf(num.intValue() + 1));
                } else if (num.intValue() < 10) {
                    map.put(Integer.valueOf(next.LJIIIIZZ()), Integer.valueOf(num.intValue() + 1));
                } else {
                    it.remove();
                }
            }
        }
        history.LJJ(System.currentTimeMillis());
        listLIZJ.add(0, history);
        LJIIL(listLIZJ);
    }
}
