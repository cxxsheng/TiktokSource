package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component;

import X.C0G0D;
import X.C0ME3;
import X.C1B63;
import X.C1B8J;
import X.C1B9Q;
import X.C1B9R;
import X.C1BCQ;
import X.C20293214Lv;
import X.C21629519e6;
import X.C569080MDn;
import X.InterfaceC1231840i3H;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.C2FeedBaseViewHolder;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.base.cover.CoverLoadPresenter;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.FeatureUploadComponent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2VariableStore;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.TraitData;
import com.ss.android.ugc.aweme.search.entrance.api.SearchEntranceService;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.List;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes42.dex */
public final class FeatureUploadComponent extends C1B8J implements InterfaceC1231840i3H {
    public final C1B9Q b = new C1BCQ() { // from class: X.1B9Q
        @Override // X.C1BCQ
        public final void LIZIZ(C2ItemViewHolder vh) {
            Intrinsics.checkNotNullParameter(vh, "vh");
        }

        @Override // X.C1BCQ
        public final void LIZJ(RecyclerView.ViewHolder vh) {
            Intrinsics.checkNotNullParameter(vh, "vh");
        }

        @Override // X.C1BCQ
        public final void LIZLLL(RecyclerView.ViewHolder vh, C2Model c2Model, int i) {
            Intrinsics.checkNotNullParameter(vh, "vh");
        }

        @Override // X.C1BCQ
        public final void onViewRecycled(RecyclerView.ViewHolder vh) {
            Intrinsics.checkNotNullParameter(vh, "vh");
        }

        @Override // X.C1BCQ
        public final void LIZ(RecyclerView.ViewHolder vh) {
            C2ItemViewHolder c2ItemViewHolder;
            C1B9D c1b9d;
            Aweme aweme;
            String aid;
            C1B9D c1b9d2;
            Aweme aweme2;
            Intrinsics.checkNotNullParameter(vh, "vh");
            String desc = null;
            if ((vh instanceof C2ItemViewHolder) && (c2ItemViewHolder = (C2ItemViewHolder) vh) != null) {
                C2Model mCurrentData = c2ItemViewHolder.getMCurrentData();
                if ((mCurrentData instanceof C1B9D) && (c1b9d = (C1B9D) mCurrentData) != null && (aweme = c1b9d.b) != null && (aid = aweme.getAid()) != null && StringExtKt.isNotNullOrEmpty(aid)) {
                    FeatureUploadComponent featureUploadComponent = this.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("exit ");
                    sb.append(aid);
                    sb.append(' ');
                    C2Model mCurrentData2 = c2ItemViewHolder.getMCurrentData();
                    if ((mCurrentData2 instanceof C1B9D) && (c1b9d2 = (C1B9D) mCurrentData2) != null && (aweme2 = c1b9d2.b) != null) {
                        desc = aweme2.getDesc();
                    }
                    sb.append(desc);
                    StringBuilderCache.release(sb);
                    featureUploadComponent.LJJIIJZLJL(aid);
                }
            }
        }
    };

    @Override // X.InterfaceC1231840i3H
    public final void handlePageResume(boolean z) {
    }

    @Override // X.InterfaceC1231840i3H
    public final void handlePageStop(boolean z) {
    }

    @Override // X.C1B8J
    public final void onResume() {
        SearchEntranceService.INSTANCE.getSearchC2VariableCollector().LIZJ(C569080MDn.LIZ(LJIILIIL()));
    }

    @Override // X.C1B8J
    public final void onDestroy() {
        C1B63 c1b63 = LJIILIIL().getViewContext().LIZ;
        if (c1b63 != null) {
            c1b63.LIZIZ(this.b);
        }
        C2VariableStore c2VariableStore = C2VariableStore.INSTANCE;
        String eventType = C569080MDn.LIZ(LJIILIIL());
        c2VariableStore.getClass();
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        C20293214Lv c20293214LvLJIIIZ = C2VariableStore.LJIIIZ(eventType);
        c20293214LvLJIIIZ.LJIIJJI.clear();
        c20293214LvLJIIIZ.LJIIL.clear();
        c20293214LvLJIIIZ.LJIILIIL.evictAll();
        SearchEntranceService.INSTANCE.getSearchC2VariableCollector().LJI(C569080MDn.LIZ(LJIILIIL()));
    }

    @Override // X.C1B8J
    public final void setUserVisibleHint(boolean z) {
        if (!z) {
            SearchEntranceService.INSTANCE.getSearchC2VariableCollector().LJI(C569080MDn.LIZ(LJIILIIL()));
        }
    }

    @Override // X.InterfaceC1231840i3H
    public final void LJIIIIZZ(Integer num) {
        List<C2ItemViewHolder> listLJI;
        C2FeedBaseViewHolder c2FeedBaseViewHolder;
        CoverLoadPresenter coverLoadPresenter;
        Aweme aweme;
        C1B63 c1b63 = LJIILIIL().getViewContext().LIZ;
        if (c1b63 != null && (listLJI = c1b63.LJI()) != null) {
            for (C2ItemViewHolder c2ItemViewHolder : listLJI) {
                if ((c2ItemViewHolder instanceof C2FeedBaseViewHolder) && (c2FeedBaseViewHolder = (C2FeedBaseViewHolder) c2ItemViewHolder) != null && (coverLoadPresenter = (CoverLoadPresenter) c2FeedBaseViewHolder.h.LJJIJL(Reflection.getOrCreateKotlinClass(CoverLoadPresenter.class))) != null && coverLoadPresenter.g == 0 && (aweme = c2FeedBaseViewHolder.h.b) != null && (C21629519e6.LJJJIL(aweme) || C21629519e6.LJJLIIJ(aweme))) {
                    String aid = aweme.getAid();
                    if (aid != null) {
                        LJJIIJZLJL(aid);
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC1231840i3H
    public final void LJIIJ(Integer num) {
        List<C2ItemViewHolder> listLJI;
        C2FeedBaseViewHolder c2FeedBaseViewHolder;
        CoverLoadPresenter coverLoadPresenter;
        Aweme aweme;
        C1B63 c1b63 = LJIILIIL().getViewContext().LIZ;
        if (c1b63 != null && (listLJI = c1b63.LJI()) != null) {
            for (C2ItemViewHolder c2ItemViewHolder : listLJI) {
                if ((c2ItemViewHolder instanceof C2FeedBaseViewHolder) && (c2FeedBaseViewHolder = (C2FeedBaseViewHolder) c2ItemViewHolder) != null && (coverLoadPresenter = (CoverLoadPresenter) c2FeedBaseViewHolder.h.LJJIJL(Reflection.getOrCreateKotlinClass(CoverLoadPresenter.class))) != null && coverLoadPresenter.g == 0 && (aweme = c2FeedBaseViewHolder.h.b) != null && (C21629519e6.LJJJIL(aweme) || C21629519e6.LJJLIIJ(aweme))) {
                    String aid = aweme.getAid();
                    if (aid != null) {
                        C2VariableStore c2VariableStore = C2VariableStore.INSTANCE;
                        String eventType = C569080MDn.LIZ(LJIILIIL());
                        c2VariableStore.getClass();
                        Intrinsics.checkNotNullParameter(eventType, "eventType");
                        if (!C2VariableStore.LJIIIZ(eventType).LJIIJJI.contains(aid)) {
                            C2VariableStore.LJIIIZ(eventType).LJIIL.put(aid, Long.valueOf(System.currentTimeMillis()));
                        }
                        SearchEntranceService.INSTANCE.getSearchC2VariableCollector().LIZIZ(C569080MDn.LIZ(LJIILIIL()), aid);
                    }
                }
            }
        }
    }

    public final void LJJIIJZLJL(String aid) {
        Long l;
        C2VariableStore c2VariableStore = C2VariableStore.INSTANCE;
        String eventType = C569080MDn.LIZ(LJIILIIL());
        c2VariableStore.getClass();
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(aid, "aid");
        if (!C2VariableStore.LJIIIZ(eventType).LJIIJJI.contains(aid) && (l = C2VariableStore.LJIIIZ(eventType).LJIIL.get(aid)) != null) {
            long jLongValue = l.longValue();
            TraitData traitData = C2VariableStore.LJIIIZ(eventType).LJIILIIL.get(aid);
            if (traitData == null) {
                if (System.currentTimeMillis() - jLongValue < 9999000) {
                    C2VariableStore.LJIIIZ(eventType).LJIILIIL.put(aid, new TraitData(aid, Long.valueOf(System.currentTimeMillis() - jLongValue)));
                }
            } else {
                long jCurrentTimeMillis = (System.currentTimeMillis() - jLongValue) + C0G0D.LJII(traitData.getDuration());
                if (jCurrentTimeMillis < 9999000) {
                    C2VariableStore.LJIIIZ(eventType).LJIILIIL.put(aid, new TraitData(aid, Long.valueOf(jCurrentTimeMillis)));
                }
            }
            C2VariableStore.LJIIIZ(eventType).LJIIL.remove(aid);
        }
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        C1B63 c1b63 = LJIILIIL().getViewContext().LIZ;
        if (c1b63 != null) {
            c1b63.LJII(this.b);
        }
        C0ME3 c0me3LJIILIIL = LJIILIIL();
        c0me3LJIILIIL.WE0(Reflection.getOrCreateKotlinClass(C1B9R.class), c0me3LJIILIIL.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS930S0100000_46(this, 109));
    }
}
