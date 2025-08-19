package com.ss.android.ugc.aweme.detail.model;

import X.AbstractC897200Z1n;
import X.C0YZI;
import com.ss.android.ugc.aweme.discover.model.SearchApiResult;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public abstract class SearchCommonDetailBaseModel extends AbstractC897200Z1n<Aweme, SearchApiResult> {
    public C0YZI<Aweme> itemDataModel = new C0YZI<Aweme>() { // from class: X.0YZB
        @Override // X.C0YZI
        public final void al1(List<? extends Aweme> list) {
            if (list != null && !list.isEmpty()) {
                if (this.c) {
                    list = gl1(list);
                }
                super.al1(list);
            }
        }

        public final List<Aweme> gl1(List<? extends Aweme> list) {
            ArrayList arrayList = new ArrayList();
            for (Aweme aweme : list) {
                arrayList.add(aweme);
                List list2 = (List) this.b.getValue();
                if (list2 != null) {
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        if (Intrinsics.areEqual(((Aweme) it.next()).getAid(), aweme.getAid())) {
                            arrayList.remove(aweme);
                        }
                    }
                }
            }
            return arrayList;
        }

        @Override // X.C0YZI
        public final void Zk1(String str, List list) {
            if (list != null && !list.isEmpty()) {
                if (this.c) {
                    list = gl1(list);
                }
                super.Zk1(str, list);
            }
        }
    };

    @Override // X.AbstractC897200Z1n
    public final C0YZI<Aweme> LJJIJIIJIL() {
        return this.itemDataModel;
    }
}
