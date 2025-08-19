package com.ss.android.ugc.aweme.detail.model;

import X.AbstractC888220Ym9;
import X.AbstractC897200Z1n;
import X.C0YDW;
import X.C0YEH;
import X.C0YOB;
import X.C0YZ9;
import X.InterfaceC2264641Ddj;
import X.InterfaceC410620Fwf;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchCommonDetailModel extends SearchCommonDetailBaseModel {
    public final List<C0YEH> handlers;
    public final int searchType;

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.AbstractC897200Z1n
    public final int LJJJJJ() {
        return this.searchType;
    }

    public final C0YEH LJJLL() {
        List<C0YEH> list = this.handlers;
        if (list != null) {
            for (C0YEH c0yeh : list) {
                if (c0yeh instanceof C0YZ9) {
                    return c0yeh;
                }
            }
            return null;
        }
        return null;
    }

    public final boolean LJJZZI() {
        List<C0YEH> list = this.handlers;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((C0YEH) it.next()).LIZLLL) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        List<C0YEH> list = this.handlers;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((C0YEH) it.next()).LIZJ) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public final class LoadMoreListener extends C0YDW {
        public LoadMoreListener() {
        }

        @Override // X.C0YDW
        public final void LIZ(List<? extends Aweme> list) {
            Intrinsics.checkNotNullParameter(list, "list");
            SearchCommonDetailModel.this.LJIIZILJ(null, list);
            List<InterfaceC410620Fwf> list2 = SearchCommonDetailModel.this.mNotifyListeners;
            if (list2 != null) {
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    ((InterfaceC410620Fwf) it.next()).onSuccess();
                }
            }
        }
    }

    public final void LJJZ(Fragment owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        List<C0YEH> list = this.handlers;
        if (list != null) {
            for (C0YEH c0yeh : list) {
                if (c0yeh instanceof C0YZ9) {
                    C0YZ9 c0yz9 = (C0YZ9) c0yeh;
                    c0yz9.getClass();
                    AbstractC888220Ym9<?> abstractC888220Ym9 = c0yz9.LJFF;
                    if (abstractC888220Ym9 != null) {
                        abstractC888220Ym9.init(owner);
                    }
                }
            }
        }
    }

    public final void bindView(InterfaceC2264641Ddj detailPageOperator) {
        Intrinsics.checkNotNullParameter(detailPageOperator, "detailPageOperator");
        List<C0YEH> list = this.handlers;
        if (list != null) {
            for (C0YEH c0yeh : list) {
                if (c0yeh instanceof C0YZ9) {
                    C0YZ9 c0yz9 = (C0YZ9) c0yeh;
                    c0yz9.getClass();
                    AbstractC888220Ym9<?> abstractC888220Ym9 = c0yz9.LJFF;
                    if (abstractC888220Ym9 != null) {
                        abstractC888220Ym9.d = detailPageOperator;
                    }
                }
            }
        }
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        List<C0YEH> list = this.handlers;
        if (list != null) {
            for (C0YEH c0yeh : list) {
                if (c0yeh.LIZLLL) {
                    return;
                }
                if (c0yeh.LIZJ) {
                    c0yeh.LIZLLL = true;
                    c0yeh.LIZ();
                    return;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SearchCommonDetailModel(List<? extends Aweme> list, List<? extends C0YEH> list2) {
        List<?> listEmptyList;
        ArrayList arrayList;
        this.handlers = list2;
        LJJLIIIJ(null, list);
        LoadMoreListener loadMoreListener = new LoadMoreListener();
        if (list2 != 0) {
            for (C0YEH c0yeh : list2) {
                c0yeh.getClass();
                c0yeh.LIZIZ.add(loadMoreListener);
                if (c0yeh instanceof C0YZ9) {
                    C0YZ9 c0yz9 = (C0YZ9) c0yeh;
                    AbstractC888220Ym9<?> abstractC888220Ym9 = c0yz9.LJFF;
                    if (abstractC888220Ym9 != null) {
                        listEmptyList = abstractC888220Ym9.LJIIJJI();
                    } else {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    if (c0yz9.LJ <= 0) {
                        arrayList = null;
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList = new ArrayList();
                        int i = c0yz9.LJ;
                        for (int i2 = 0; i2 < i; i2++) {
                            Object orNull = CollectionsKt___CollectionsKt.getOrNull(listEmptyList, i2);
                            if (orNull != null) {
                                arrayList2.clear();
                                arrayList2.add(orNull);
                                List<Aweme> listLJJZZIII = C0YOB.LJJZZIII(arrayList2, true);
                                Intrinsics.checkNotNullExpressionValue(listLJJZZIII, "getAwemesInCachalot(...)");
                                Iterator it = ((ArrayList) listLJJZZIII).iterator();
                                while (it.hasNext()) {
                                    Aweme aweme = (Aweme) it.next();
                                    if (aweme != null) {
                                        aweme.setSearchPosition(i2);
                                        arrayList.add(aweme);
                                    }
                                }
                            }
                        }
                        C0YZ9.LIZJ(arrayList);
                    }
                    try {
                        LJJIJIIJIL().al1(arrayList);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.pre.sea21", "alitfir", "java/lang/Throwable", ProfileManager.VERSION);
                        AbstractC897200Z1n.LJJI(this, th);
                    }
                }
            }
        }
        this.searchType = 4;
    }
}
