package com.ss.android.ugc.aweme.discover.viewmodel;

import X.C0DWW;
import X.C1183670gna;
import X.C1183900gnx;
import X.C1217300hfp;
import X.C2361091HNw;
import android.text.TextUtils;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.ext.list.DistinctBoolean;
import com.bytedance.jedi.arch.ext.list.ListMiddleware;
import com.bytedance.jedi.arch.ext.list.ListState;
import com.ss.android.ugc.aweme.discover.jedi.viewmodel.SearchMusicViewModel_MiddlewareBinding;
import com.ss.android.ugc.aweme.discover.model.SearchMusic;
import com.ss.android.ugc.aweme.discover.model.SearchMusicList;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.search.op.standard.SearchNiceRequestTools;
import com.ss.android.ugc.aweme.search.op.standard.SearchToken;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes48.dex */
public final class SearchMusicViewModel extends JediViewModel<SearchMusicListState> {
    public final ListMiddleware<SearchMusicListState, SearchMusic, C2361091HNw> a = new ListMiddleware<>(12, new ALambdaS935S0100000_51(this, 182), new ALambdaS935S0100000_51(this, 184), (Function2) null);

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final void onStart() {
        super.onStart();
        new SearchMusicViewModel_MiddlewareBinding().binding(this);
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new SearchMusicListState(new ListState(new C2361091HNw(0), CollectionsKt__CollectionsKt.emptyList(), C0DWW.LIZ, C0DWW.LIZ, new DistinctBoolean(false)), new C1217300hfp("", 0, 126));
    }

    public final void al1(C1217300hfp param) {
        Intrinsics.checkNotNullParameter(param, "param");
        setState(new ALambdaS935S0100000_51(param, 185));
    }

    public static void Zk1(SearchMusicList searchMusicList) {
        List<SearchMusic> listLJJLIIJ;
        String imprId;
        if (searchMusicList != null && (listLJJLIIJ = searchMusicList.LJJLIIJ()) != null) {
            for (SearchMusic searchMusic : listLJJLIIJ) {
                if (!TextUtils.isEmpty(searchMusicList.getRequestId())) {
                    imprId = searchMusicList.getRequestId();
                } else {
                    LogPbBean logPbBean = searchMusicList.logPb;
                    if (logPbBean == null || (imprId = logPbBean.getImprId()) == null) {
                        imprId = "";
                    }
                }
                searchMusic.setRequestId(imprId);
            }
        }
    }

    public static Observable Yk1(C1217300hfp c1217300hfp, String str, int i) {
        C1183670gna c1183670gna = new C1183670gna(c1217300hfp.LIZ);
        c1183670gna.LJJIZ(i);
        c1183670gna.LJIILL(20);
        int i2 = c1217300hfp.LIZIZ;
        C1183900gnx c1183900gnx = c1183670gna.LJ;
        KProperty<?>[] kPropertyArr = C1183670gna.LJIILJJIL;
        c1183900gnx.setValue(c1183670gna, kPropertyArr[1], Integer.valueOf(i2));
        c1183670gna.LJFF.setValue(c1183670gna, kPropertyArr[2], Integer.valueOf(c1217300hfp.LIZLLL));
        c1183670gna.LJJIIZI(str);
        c1183670gna.LJJIL(c1217300hfp.LJ);
        c1183670gna.LJIIJJI.setValue(c1183670gna, kPropertyArr[8], 1);
        Observable observableLIZLLL = SearchNiceRequestTools.LIZLLL(SearchToken.LIZJ, c1183670gna);
        if (observableLIZLLL == null) {
            observableLIZLLL = Observable.just(new SearchMusicList());
            Intrinsics.checkNotNullExpressionValue(observableLIZLLL, "just(...)");
        }
        Observable observableSubscribeOn = observableLIZLLL.subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        return observableSubscribeOn;
    }
}
