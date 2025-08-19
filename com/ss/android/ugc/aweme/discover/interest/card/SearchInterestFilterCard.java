package com.ss.android.ugc.aweme.discover.interest.card;

import X.C0Z68;
import X.C0ZEZ;
import X.C0ZFA;
import X.C1181120gjT;
import X.C1193730h3o;
import X.C2080507yi;
import X.C407700Frx;
import X.C898510Z6o;
import android.animation.Animator;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.discover.interest.viewholder.SearchInterestFilterViewHolder;
import com.ss.android.ugc.aweme.discover.interest.viewmodel.SearchInterestChannelViewModel;
import com.ss.android.ugc.aweme.discover.mob.MobUtilsKt;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.monitor.CachalotEvent;
import com.ss.ugc.android.cachalot.core.renderpipeline.ICardLocationHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class SearchInterestFilterCard extends SearchCommonCard<C407700Frx> implements C0Z68, C0ZFA {
    public final RecyclerView A;
    public final Lazy B;
    public final ViewGroup z;

    @Override // X.C0ZFA
    public final void onScrollStateChanged(int i) {
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard, X.AbstractC887460Ykv, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onViewRecycled() {
        super.onViewRecycled();
    }

    @Override // com.ss.ugc.android.cachalot.api.IContainerGetter
    public final Object getContainer() {
        return LJLJJL();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard
    public final View LJJLIIJ() {
        View itemView = LJLJJL().itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        return itemView;
    }

    public final SearchInterestFilterViewHolder LJLJJL() {
        return (SearchInterestFilterViewHolder) this.B.getValue();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard, com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C0ZEZ.LIZIZ(getContext(), this);
    }

    @Override // X.C0Z68
    public final void LJIL() {
        SearchInterestFilterViewHolder searchInterestFilterViewHolderLJLJJL = LJLJJL();
        if (searchInterestFilterViewHolderLJLJJL.j.getVisibility() == 0) {
            searchInterestFilterViewHolderLJLJJL.v2();
        }
        SearchInterestChannelViewModel searchInterestChannelViewModel = searchInterestFilterViewHolderLJLJJL.A;
        if (searchInterestChannelViewModel != null) {
            searchInterestChannelViewModel.o = searchInterestChannelViewModel.Yk1();
            SearchInterestChannelViewModel.p = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard, com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard, X.AbstractC893690Yuy, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C0ZEZ.LIZIZ(getContext(), this);
        C0ZEZ.LIZ(getContext(), this);
    }

    @Override // X.C0Z68
    public final void LJIJJLI() {
        SearchInterestFilterViewHolder searchInterestFilterViewHolderLJLJJL = LJLJJL();
        if (searchInterestFilterViewHolderLJLJJL.j.getVisibility() == 0) {
            searchInterestFilterViewHolderLJLJJL.f9403t = true;
            if (searchInterestFilterViewHolderLJLJJL.r != 0) {
                Iterator it = ((ArrayList) searchInterestFilterViewHolderLJLJJL.l).iterator();
                int i = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    List list = (List) next;
                    Integer num = (Integer) ((LinkedHashMap) searchInterestFilterViewHolderLJLJJL.f9402m).get(Integer.valueOf(i));
                    if (num != null) {
                        ((Animator) ((List) list.get(searchInterestFilterViewHolderLJLJJL.n)).get(num.intValue())).resume();
                    }
                    i = i2;
                }
            } else {
                ThreadUtils.LIZJ(1000L, searchInterestFilterViewHolderLJLJJL.H);
            }
        }
        SearchInterestChannelViewModel searchInterestChannelViewModel = searchInterestFilterViewHolderLJLJJL.A;
        if (searchInterestChannelViewModel != null) {
            SearchInterestChannelViewModel.p = searchInterestChannelViewModel.o;
            searchInterestChannelViewModel.o = null;
        }
    }

    @Override // X.C0Z68
    public final void LJJIJIL() {
        RecyclerView.Adapter adapter;
        SearchInterestFilterViewHolder searchInterestFilterViewHolderLJLJJL = LJLJJL();
        searchInterestFilterViewHolderLJLJJL.f9403t = false;
        searchInterestFilterViewHolderLJLJJL.p = -1;
        Iterator it = ((ArrayList) searchInterestFilterViewHolderLJLJJL.l).iterator();
        while (it.hasNext()) {
            Iterator it2 = ((List) it.next()).iterator();
            while (it2.hasNext()) {
                Iterator it3 = ((List) it2.next()).iterator();
                while (it3.hasNext()) {
                    ((Animator) it3.next()).end();
                }
            }
        }
        try {
            RecyclerView recyclerView = this.A;
            if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null) {
                adapter.unregisterAdapterDataObserver(new C1193730h3o(this));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.int27.car.sea97", "ocon4des", "java/lang/Exception", ProfileManager.VERSION);
            C1181120gjT.LIZLLL("SearchInterestFilterCard", "onContainerDestroy() unregisterAdapterDataObserver error: " + e);
        }
    }

    @Override // X.C0ZFA
    public final void LIZIZ(int i, int i2) {
        try {
            if (getCardLocationHelper().getCardTop() != 0) {
                if (LJLJJL().B) {
                    SearchInterestFilterViewHolder searchInterestFilterViewHolderLJLJJL = LJLJJL();
                    searchInterestFilterViewHolderLJLJJL.B = false;
                    searchInterestFilterViewHolderLJLJJL.z2();
                    return;
                }
                return;
            }
            if (!LJLJJL().B) {
                SearchInterestFilterViewHolder searchInterestFilterViewHolderLJLJJL2 = LJLJJL();
                searchInterestFilterViewHolderLJLJJL2.B = true;
                searchInterestFilterViewHolderLJLJJL2.z2();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.int27.car.sea97", "oscr3", "java/lang/Exception", ProfileManager.VERSION);
            C1181120gjT.LIZJ("SearchInterestFilterCard", "Catch exception onScrolled: ", e);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public SearchInterestFilterCard(android.view.ViewGroup r6, com.ss.ugc.android.cachalot.core.CachalotContext r7) {
        /*
            r5 = this;
            java.lang.String r0 = "parent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r5.<init>(r6, r7)
            r5.z = r6
            java.lang.Class<X.0ZHL> r0 = X.C0ZHL.class
            java.lang.Object r0 = r7.LIZLLL(r0)
            X.0ZHL r0 = (X.C0ZHL) r0
            r3 = 0
            if (r0 == 0) goto L4f
            X.0YAt r0 = r0.LIZLLL
            if (r0 == 0) goto L4f
            java.util.List r0 = r0.LIZIZ()
            java.util.Iterator r2 = r0.iterator()
        L26:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L4d
            java.lang.Object r1 = r2.next()
            boolean r0 = r1 instanceof X.InterfaceC891850Ys0
            if (r0 == 0) goto L26
        L34:
            boolean r0 = r1 instanceof X.InterfaceC891850Ys0
            if (r0 != 0) goto L39
            r1 = r3
        L39:
            X.0Ys0 r1 = (X.InterfaceC891850Ys0) r1
            if (r1 == 0) goto L4f
            android.view.View r1 = r1.LJJIJL()
        L41:
            boolean r0 = r1 instanceof androidx.recyclerview.widget.RecyclerView
            if (r0 == 0) goto L48
            r3 = r1
            androidx.recyclerview.widget.RecyclerView r3 = (androidx.recyclerview.widget.RecyclerView) r3
        L48:
            r5.A = r3
            if (r3 == 0) goto L81
            goto L51
        L4d:
            r1 = r3
            goto L34
        L4f:
            r1 = r3
            goto L41
        L51:
            androidx.recyclerview.widget.RecyclerView$Adapter r1 = r3.getAdapter()     // Catch: java.lang.Exception -> L60
            if (r1 == 0) goto L81
            X.0h3o r0 = new X.0h3o     // Catch: java.lang.Exception -> L60
            r0.<init>(r5)     // Catch: java.lang.Exception -> L60
            r1.registerAdapterDataObserver(r0)     // Catch: java.lang.Exception -> L60
            goto L81
        L60:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.d.int27.car.sea97"
            java.lang.String r2 = "<i"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "init{} registerAdapterDataObserver error: "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "SearchInterestFilterCard"
            X.C1181120gjT.LIZLLL(r0, r1)
        L81:
            kotlin.jvm.internal.ALambdaS551S0200000_26 r1 = new kotlin.jvm.internal.ALambdaS551S0200000_26
            r0 = 7
            r1.<init>(r5, r7, r0)
            kotlin.Lazy r0 = kotlin.LazyKt__LazyJVMKt.lazy(r1)
            r5.B = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.interest.card.SearchInterestFilterCard.<init>(android.view.ViewGroup, com.ss.ugc.android.cachalot.core.CachalotContext):void");
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onBindData(Object obj, JSONObject jSONObject) {
        LogPbBean logPb;
        List<C2080507yi> listLIZIZ;
        SearchInterestChannelViewModel searchInterestChannelViewModel;
        C407700Frx c407700Frx = (C407700Frx) obj;
        CachalotContext context = getContext();
        int bindPosition = getBindPosition();
        C898510Z6o c898510Z6oLJJZZI = LJJZZI();
        String strYk1 = null;
        if (c898510Z6oLJJZZI != null) {
            logPb = c898510Z6oLJJZZI.getLogPb();
        } else {
            logPb = null;
        }
        ItemMobParam itemMob = MobUtilsKt.LIZIZ(context, bindPosition, jSONObject, logPb);
        SearchInterestFilterViewHolder searchInterestFilterViewHolderLJLJJL = LJLJJL();
        ICardLocationHelper cardLocationHelper = getCardLocationHelper();
        searchInterestFilterViewHolderLJLJJL.getClass();
        Intrinsics.checkNotNullParameter(cardLocationHelper, "cardLocationHelper");
        Intrinsics.checkNotNullParameter(itemMob, "itemMob");
        if (searchInterestFilterViewHolderLJLJJL.s) {
            if (SettingsManager.getInstance().getIntValue("discuss_data_prefetch_settings", 0) == 1 && (searchInterestChannelViewModel = searchInterestFilterViewHolderLJLJJL.A) != null) {
                searchInterestChannelViewModel.bl1();
            }
            searchInterestFilterViewHolderLJLJJL.v = c407700Frx;
            searchInterestFilterViewHolderLJLJJL.y = jSONObject;
            searchInterestFilterViewHolderLJLJJL.B = false;
            ((ArrayList) searchInterestFilterViewHolderLJLJJL.w).clear();
            searchInterestFilterViewHolderLJLJJL.x.clear();
            searchInterestFilterViewHolderLJLJJL.v2();
            ((LinkedHashMap) searchInterestFilterViewHolderLJLJJL.f9402m).clear();
            searchInterestFilterViewHolderLJLJJL.f9403t = false;
            searchInterestFilterViewHolderLJLJJL.o = 0;
            searchInterestFilterViewHolderLJLJJL.q = 0;
            searchInterestFilterViewHolderLJLJJL.p = -1;
            searchInterestFilterViewHolderLJLJJL.n = 0;
            searchInterestFilterViewHolderLJLJJL.r = 0;
            searchInterestFilterViewHolderLJLJJL.u = 0.0f;
            C407700Frx c407700Frx2 = searchInterestFilterViewHolderLJLJJL.v;
            if (c407700Frx2 != null && (listLIZIZ = c407700Frx2.LIZIZ()) != null) {
                Iterator<T> it = listLIZIZ.iterator();
                while (it.hasNext()) {
                    User userLIZ = ((C2080507yi) it.next()).LIZ();
                    if (userLIZ != null && !userLIZ.isBlock() && !userLIZ.isBlocked() && searchInterestFilterViewHolderLJLJJL.x.add(userLIZ.getUid())) {
                        ((ArrayList) searchInterestFilterViewHolderLJLJJL.w).add(userLIZ);
                    }
                }
            }
            Iterator it2 = ((ArrayList) searchInterestFilterViewHolderLJLJJL.k).iterator();
            int i = 0;
            while (it2.hasNext()) {
                Object next = it2.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                CircleImageView circleImageView = (CircleImageView) next;
                searchInterestFilterViewHolderLJLJJL.s2(circleImageView);
                if (i == ((ArrayList) searchInterestFilterViewHolderLJLJJL.k).size() - 1) {
                    circleImageView.setAlpha(0.0f);
                    circleImageView.setScaleX(0.1f);
                    circleImageView.setScaleY(0.1f);
                } else {
                    circleImageView.setAlpha(1.0f);
                    circleImageView.setScaleX(1.0f);
                    circleImageView.setScaleY(1.0f);
                }
                circleImageView.setTranslationX(0.0f);
                searchInterestFilterViewHolderLJLJJL.f9402m.put(Integer.valueOf(i), 0);
                i = i2;
            }
            searchInterestFilterViewHolderLJLJJL.z2();
            searchInterestFilterViewHolderLJLJJL.E = cardLocationHelper;
            searchInterestFilterViewHolderLJLJJL.s = false;
            searchInterestFilterViewHolderLJLJJL.D = itemMob;
        } else {
            searchInterestFilterViewHolderLJLJJL.z2();
        }
        SearchInterestChannelViewModel searchInterestChannelViewModel2 = searchInterestFilterViewHolderLJLJJL.A;
        if (searchInterestChannelViewModel2 != null) {
            strYk1 = searchInterestChannelViewModel2.Yk1();
        }
        SearchInterestChannelViewModel.p = strYk1;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard, X.AbstractC887460Ykv, com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onBindFinish(CachalotEvent cachalotEvent, FeedStructModel model, Object obj) {
        Intrinsics.checkNotNullParameter(cachalotEvent, "cachalotEvent");
        Intrinsics.checkNotNullParameter(model, "model");
        super.onBindFinish(cachalotEvent, model, obj);
    }
}
