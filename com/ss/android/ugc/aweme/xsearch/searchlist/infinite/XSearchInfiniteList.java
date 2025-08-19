package com.ss.android.ugc.aweme.xsearch.searchlist.infinite;

import X.C2288961Ebr;
import X.InterfaceC2290431EeE;
import Y.ASListenerS32S0100000_46;
import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.ui.list.AppearEventCourier;
import com.lynx.tasm.behavior.ui.list.UIListAdapter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.xsearch.searchlist.SearchListAdapter;
import com.ss.android.ugc.aweme.xsearch.searchlist.SearchListData;
import com.ss.android.ugc.aweme.xsearch.searchlist.SearchListManager;
import com.ss.android.ugc.aweme.xsearch.searchlist.SearchListPlayManager;
import com.ss.android.ugc.aweme.xsearch.searchlist.XSearchList;
import com.ss.android.ugc.aweme.xsearch.searchlist.infinite.XSearchInfiniteList;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public final class XSearchInfiniteList extends XSearchList {
    public double mMaxScale;

    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View] */
    @Override // com.ss.android.ugc.aweme.xsearch.searchlist.XSearchList, com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void initialize() {
        final C2288961Ebr c2288961Ebr;
        super.initialize();
        getView().addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.1Eby
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                C2288961Ebr c2288961Ebr2;
                int realItemCount;
                Intrinsics.checkNotNullParameter(v, "v");
                UIListAdapter adapter = this.a.getAdapter();
                if (!(adapter instanceof C2288961Ebr) || (c2288961Ebr2 = (C2288961Ebr) adapter) == null || (realItemCount = c2288961Ebr2.getRealItemCount()) == 0) {
                    return;
                }
                XSearchInfiniteList xSearchInfiniteList = this.a;
                T view = xSearchInfiniteList.getView();
                Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
                xSearchInfiniteList.scrollToPositionWithCenterAlign((RecyclerView) view, (1073741823 / realItemCount) * realItemCount);
            }
        });
        Set<InterfaceC2290431EeE> set = getSearchListManager().d;
        for (Object obj : CollectionsKt___CollectionsKt.toSet(set)) {
            if (obj instanceof SearchListPlayManager) {
                set.remove(obj);
            }
        }
        SearchListManager searchListManager = getSearchListManager();
        UIListAdapter adapter = getAdapter();
        if (adapter instanceof C2288961Ebr) {
            c2288961Ebr = (C2288961Ebr) adapter;
        } else {
            c2288961Ebr = null;
        }
        final SearchListData searchListDataLIZIZ = searchListManager.LIZIZ();
        final XSearchList xSearchList = searchListManager.a;
        searchListManager.LIZJ(new SearchListPlayManager(c2288961Ebr, searchListDataLIZIZ, xSearchList) { // from class: X.1Ebz
            public final C2288961Ebr k;

            @Override // com.ss.android.ugc.aweme.xsearch.searchlist.SearchListPlayManager
            public final int LJ(Aweme aweme, C21629419e5 event) {
                int realItemCount;
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                Intrinsics.checkNotNullParameter(event, "event");
                int iLJ = super.LJ(aweme, event);
                C2288961Ebr c2288961Ebr2 = this.k;
                if (c2288961Ebr2 == null || (realItemCount = c2288961Ebr2.getRealItemCount()) == 0) {
                    return iLJ;
                }
                return iLJ + ((1073741823 / realItemCount) * realItemCount);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(searchListDataLIZIZ, xSearchList);
                Intrinsics.checkNotNullParameter(searchListDataLIZIZ, "listData");
                Intrinsics.checkNotNullParameter(xSearchList, "searchList");
                this.k = c2288961Ebr;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.xsearch.searchlist.XSearchList, com.lynx.tasm.behavior.ui.list.UIList, com.lynx.tasm.behavior.ui.LynxUI
    public /* bridge */ /* synthetic */ View createView(Context context) {
        return createView(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XSearchInfiniteList(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mMaxScale = 1.0d;
    }

    @Override // com.ss.android.ugc.aweme.xsearch.searchlist.XSearchList, com.lynx.tasm.behavior.ui.list.UIList, com.lynx.tasm.behavior.ui.LynxUI
    public RecyclerView createView(Context context) {
        RecyclerView recyclerViewCreateView = super.createView(context);
        recyclerViewCreateView.setClipChildren(false);
        recyclerViewCreateView.addOnScrollListener(new ASListenerS32S0100000_46(this, 18));
        return recyclerViewCreateView;
    }

    @Override // com.ss.android.ugc.aweme.xsearch.searchlist.XSearchList
    public SearchListAdapter getAdapter(AppearEventCourier courier) {
        Intrinsics.checkNotNullParameter(courier, "courier");
        return new C2288961Ebr(this, courier, getSearchListManager().LIZIZ());
    }

    @Override // com.ss.android.ugc.aweme.xsearch.searchlist.XSearchList
    @LynxProp(name = "horizontalstyle")
    public void horizontalStyleFromLynx(ReadableMap readableMap) {
        double d;
        if (readableMap != null) {
            d = readableMap.getDouble("scaleValue");
        } else {
            d = 1.0d;
        }
        this.mMaxScale = d;
        super.horizontalStyleFromLynx(readableMap);
    }

    public final void scrollToPositionWithCenterAlign(final RecyclerView recyclerView, final int i) {
        if (i < 0) {
            return;
        }
        TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.08kv
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                ((LinearLayoutManager) layoutManager).scrollToPositionWithOffset(i, (recyclerView.getWidth() / 4) - 3);
            }
        });
    }
}
