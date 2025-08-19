package com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.vh;

import X.C09CR;
import X.C0Y11;
import X.C0ZHL;
import X.C1074360dxH;
import X.C867380Xtd;
import X.C878160YQh;
import X.InterfaceC872300Y3t;
import X.InterfaceC872790Y5q;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.base.card.CardLifeCycle;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.model.SearchCardStaggerModel;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.AbsSearchStaggerViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.lang.ref.WeakReference;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class SearchStaggerBaseStaggerQuickViewHolder extends AbsSearchStaggerViewHolder {
    public final Fragment h;
    public final View i;
    public final InterfaceC872300Y3t j;
    public final a0 k;
    public final C0Y11 l;

    /* renamed from: m, reason: collision with root package name */
    public final SearchRecomWordModel f9473m;
    public final InterfaceC872790Y5q n;
    public final String o;
    public final C0ZHL p;
    public Aweme q;
    public SearchMixFeed r;
    public final Set<QUIManager> s;

    /* renamed from: t, reason: collision with root package name */
    public final QUIManager f9474t;
    public final Lazy u;
    public Function0<Integer> v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;
    public final Lazy z;

    public void j2(SearchCardStaggerModel qModel) {
        Intrinsics.checkNotNullParameter(qModel, "qModel");
    }

    public void k2() {
    }

    public void l2() {
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.AbsSearchStaggerViewHolder, android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        QArchLiveData<CardLifeCycle.CARD_LIFE_STATE> qArchLiveData;
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewDetachedFromWindow(v);
        CardLifeCycle cardLifeCycle = (CardLifeCycle) C09CR.LIZ(this.f9474t, CardLifeCycle.class);
        if (cardLifeCycle != null && (qArchLiveData = cardLifeCycle.a) != null) {
            qArchLiveData.setValue(CardLifeCycle.CARD_LIFE_STATE.CARD_DETACH);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.AbsSearchStaggerViewHolder, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        String aid;
        QArchLiveData<CardLifeCycle.CARD_LIFE_STATE> qArchLiveData;
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewAttachedToWindow(v);
        CardLifeCycle cardLifeCycle = (CardLifeCycle) C09CR.LIZ(this.f9474t, CardLifeCycle.class);
        if (cardLifeCycle != null && (qArchLiveData = cardLifeCycle.a) != null) {
            qArchLiveData.setValue(CardLifeCycle.CARD_LIFE_STATE.CARD_ATTACH);
        }
        Aweme aweme = this.q;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            C878160YQh.LIZ.getClass();
            C878160YQh.LJJJJ.put(aid, new WeakReference<>(LJJJIL()));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0109  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void i2(com.ss.android.ugc.aweme.feed.model.Aweme r8, X.InterfaceC868510XvS r9, com.ss.android.ugc.aweme.search.model.SearchResultParam r10, int r11) {
        /*
            Method dump skipped, instructions count: 296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.vh.SearchStaggerBaseStaggerQuickViewHolder.i2(com.ss.android.ugc.aweme.feed.model.Aweme, X.0XvS, com.ss.android.ugc.aweme.search.model.SearchResultParam, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchStaggerBaseStaggerQuickViewHolder(View mItemView, Fragment fragment, SearchRecomWordModel searchRecomWordModel, C0ZHL c0zhl, C1074360dxH c1074360dxH, InterfaceC872300Y3t interfaceC872300Y3t, C0Y11 c0y11, a0 a0Var, String mEventType) {
        super(mItemView);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(mItemView, "mItemView");
        Intrinsics.checkNotNullParameter(mEventType, "mEventType");
        this.h = fragment;
        this.i = mItemView;
        this.j = interfaceC872300Y3t;
        this.k = a0Var;
        this.l = c0y11;
        this.f9473m = searchRecomWordModel;
        this.n = c1074360dxH;
        this.o = mEventType;
        this.p = c0zhl;
        C867380Xtd.LIZ(fragment);
        this.s = new LinkedHashSet();
        this.f9474t = new QUIManager();
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 499));
        this.v = AFLambdaS319S0000000_21.get$arr$(283);
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 496));
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, LivePhotoEditExperiments.DEFAULT));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 498));
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 497));
        k2();
    }
}
