package com.ss.android.ugc.aweme.discover.adapter;

import X.AbstractC1018040cUR;
import X.C0BCZ;
import X.C1018100cUX;
import X.C1165650gKW;
import X.C1165710gKc;
import X.C1165720gKd;
import X.C409401bl;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.discover.adapter.SearchSquareAdapter;
import com.ss.android.ugc.aweme.discover.delegate.intermedaite.HotSearchDelegate;
import com.ss.android.ugc.aweme.discover.delegate.intermedaite.SearchHistoryLastDelegate;
import com.ss.android.ugc.aweme.discover.delegate.intermedaite.SearchSuggestFirstDelegate;
import com.ss.android.ugc.aweme.discover.model.SearchHistory;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestChallenge;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestMusic;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestUser;
import com.ss.android.ugc.aweme.discover.ui.SearchIntermediateFragment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class SearchSquareAdapter<SuggestType> extends C1018100cUX<Object> {
    public final Fragment c;
    public final SearchHistoryLastDelegate d;
    public final C0BCZ e;
    public final C1165720gKd f;
    public final C1165710gKc g;
    public final HotSearchDelegate h;
    public final Lazy i;

    public final SearchSquareAdapter<SuggestType>.DataStore LLLLJI() {
        return (DataStore) this.i.getValue();
    }

    public final class DataStore {
        public final Lazy LIZ = C409401bl.LIZ(AFLambdaS324S0000000_26.get$arr$(134));
        public final Lazy LIZIZ = C409401bl.LIZ(AFLambdaS324S0000000_26.get$arr$(135));
        public SearchHistoryLastDelegate.HistoryLast LIZJ = SearchHistoryLastDelegate.HistoryLast.TYPE_NULL;
        public final Lazy LIZLLL = C409401bl.LIZ(AFLambdaS324S0000000_26.get$arr$(133));
        public final Lazy LJ = C409401bl.LIZ(AFLambdaS324S0000000_26.get$arr$(132));
        public final Lazy LJFF = C409401bl.LIZ(AFLambdaS323S0000000_25.get$arr$(191));

        public final void LIZ() {
            ArrayList arrayList = new ArrayList();
            if (!((ArrayList) this.LIZ.getValue()).isEmpty()) {
                arrayList.add(this.LIZ.getValue());
            }
            if (!((ArrayList) this.LIZIZ.getValue()).isEmpty()) {
                arrayList.add(this.LIZIZ.getValue());
            }
            SearchHistoryLastDelegate.HistoryLast historyLast = this.LIZJ;
            if (historyLast != SearchHistoryLastDelegate.HistoryLast.TYPE_NULL) {
                arrayList.add(historyLast);
            }
            if (!((ArrayList) this.LIZLLL.getValue()).isEmpty()) {
                arrayList.add(this.LIZLLL.getValue());
            }
            if (!((ArrayList) this.LJ.getValue()).isEmpty()) {
                arrayList.add(this.LJ.getValue());
            }
            if (!((ArrayList) this.LJFF.getValue()).isEmpty()) {
                arrayList.add(SearchSuggestFirstDelegate.SuggestFirst.TYPE_LIST);
                arrayList.addAll((ArrayList) this.LJFF.getValue());
            }
            ((ArrayList) SearchSquareAdapter.this.b).clear();
            ((ArrayList) SearchSquareAdapter.this.b).addAll(arrayList);
            FragmentActivity activity = SearchSquareAdapter.this.c.getActivity();
            Intrinsics.checkNotNull(activity);
            final SearchSquareAdapter<SuggestType> searchSquareAdapter = SearchSquareAdapter.this;
            TimonTransmit.android_app_Activity_runOnUiThread(activity, new Runnable() { // from class: X.0gKP
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    searchSquareAdapter.notifyDataSetChanged();
                }
            });
        }

        public final void LIZIZ(List<? extends SearchHistory> list) {
            Intrinsics.checkNotNullParameter(list, "list");
            ((ArrayList) this.LIZIZ.getValue()).clear();
            ((ArrayList) this.LIZIZ.getValue()).addAll(list);
            C1165650gKW.LIZ = !list.isEmpty();
            LIZ();
        }

        public DataStore() {
        }
    }

    public SearchSquareAdapter(SearchIntermediateFragment lifecycleOwner, SearchHistoryLastDelegate mHistoryLastDelegate) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(mHistoryLastDelegate, "mHistoryLastDelegate");
        this.c = lifecycleOwner;
        this.d = mHistoryLastDelegate;
        this.e = new C0BCZ();
        C1165720gKd c1165720gKd = new C1165720gKd();
        this.f = c1165720gKd;
        C1165710gKc c1165710gKc = new C1165710gKc(lifecycleOwner);
        this.g = c1165710gKc;
        AbstractC1018040cUR<List<? extends Object>> abstractC1018040cUR = new AbstractC1018040cUR<List<? extends Object>>(this) { // from class: X.0YRd
            public final SearchSquareAdapter<?> LIZ;
            public AbstractC878390YRe LIZIZ;

            {
                Intrinsics.checkNotNullParameter(this, "adapter");
                this.LIZ = this;
            }

            @Override // X.AbstractC1018040cUR
            public final RecyclerView.ViewHolder LIZJ(ViewGroup parent) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                AbstractC878390YRe abstractC878390YRe = this.LIZIZ;
                if (abstractC878390YRe == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSubDelegate");
                    abstractC878390YRe = null;
                }
                return abstractC878390YRe.LJI(parent);
            }

            @Override // X.AbstractC1018040cUR
            public final boolean LIZ(int i, Object obj) {
                List items = (List) obj;
                Intrinsics.checkNotNullParameter(items, "items");
                Object obj2 = items.get(i);
                if (obj2 instanceof SuggestUser) {
                    this.LIZIZ = new C876040YId(this.LIZ);
                    return true;
                }
                if (obj2 instanceof SuggestMusic) {
                    this.LIZIZ = new C878360YRb(this.LIZ);
                    return true;
                }
                if (obj2 instanceof SuggestChallenge) {
                    this.LIZIZ = new C878410YRg(this.LIZ);
                    return true;
                }
                return false;
            }

            @Override // X.AbstractC1018040cUR
            public final void LIZIZ(int i, RecyclerView.ViewHolder holder, Object obj, List payloads) {
                List<? extends Object> items = (List) obj;
                Intrinsics.checkNotNullParameter(items, "items");
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(payloads, "payloads");
                AbstractC878390YRe abstractC878390YRe = this.LIZIZ;
                if (abstractC878390YRe == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSubDelegate");
                    abstractC878390YRe = null;
                }
                abstractC878390YRe.LJFF(items, i, holder, payloads);
            }
        };
        SearchSuggestFirstDelegate searchSuggestFirstDelegate = new SearchSuggestFirstDelegate(this);
        HotSearchDelegate hotSearchDelegate = new HotSearchDelegate(lifecycleOwner);
        this.h = hotSearchDelegate;
        this.i = C409401bl.LIZ(new ALambdaS857S0100000_26(this, (SearchSquareAdapter<Object>) 50));
        LLLLIL(c1165720gKd);
        LLLLIL(mHistoryLastDelegate);
        LLLLIL(hotSearchDelegate);
        LLLLIL(c1165710gKc);
        LLLLIL(abstractC1018040cUR);
        LLLLIL(searchSuggestFirstDelegate);
    }
}
