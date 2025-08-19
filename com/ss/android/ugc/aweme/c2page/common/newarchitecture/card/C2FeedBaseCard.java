package com.ss.android.ugc.aweme.c2page.common.newarchitecture.card;

import X.C0ME3;
import X.C1B7U;
import X.C1B7W;
import X.C1B86;
import X.C1B9D;
import X.InterfaceC2204151B8g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2CardContext;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public class C2FeedBaseCard<CARD extends C2Card> extends AbsCard implements C1B7W, C1B86 {
    public final C0ME3 d;
    public final Function0<CARD> e;
    public final Function1<CARD, Unit> f;
    public final Function1<? super Aweme, Boolean> g;
    public final int h;
    public boolean i;

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final int layoutId() {
        return -1;
    }

    @Override // X.C1B7W
    public final int getCardType() {
        return this.h;
    }

    public final CARD LIZLLL() {
        CARD cardInvoke = this.e.invoke();
        C2CardContext c2CardContext = new C2CardContext(cardInvoke, this.d);
        String strLJJIJIIJIL = cardInvoke.LJJIJIIJIL();
        Intrinsics.checkNotNullParameter(strLJJIJIIJIL, "<set-?>");
        c2CardContext.j = strLJJIJIIJIL;
        this.i = cardInvoke.LJJIL();
        this.d.getFragment().getLifecycle().addObserver(c2CardContext);
        cardInvoke.c = c2CardContext;
        C0ME3 c0me3 = this.d;
        Intrinsics.checkNotNullParameter(c0me3, "<set-?>");
        cardInvoke.d = c0me3;
        this.f.invoke(cardInvoke);
        return cardInvoke;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final boolean isMeetCondition(C2Model c2Model) {
        C1B9D c1b9d;
        Aweme aweme;
        if ((c2Model instanceof C1B9D) && (c1b9d = (C1B9D) c2Model) != null && (aweme = c1b9d.b) != null) {
            return this.g.invoke(aweme).booleanValue();
        }
        return false;
    }

    @Override // X.C1B86
    public final C2FeedBaseViewHolder LIZIZ(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        C2Card c2CardLIZLLL = LIZLLL();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        View viewLJIILLIIL = c2CardLIZLLL.LJIILLIIL(layoutInflaterFrom, -1, parent, false);
        c2CardLIZLLL.LJJIIJZLJL(viewLJIILLIIL);
        if (c2CardLIZLLL instanceof InterfaceC2204151B8g) {
            return new C2FeedFocusedViewHolder(c2CardLIZLLL, viewLJIILLIIL, this);
        }
        return new C2FeedBaseViewHolder(c2CardLIZLLL, viewLJIILLIIL, this);
    }

    public /* synthetic */ C2FeedBaseCard(C0ME3 c0me3, Function0 function0) {
        this(c0me3, function0, AFLambdaS405S0000000_46.get$arr$(78));
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard
    public final void onViewAttachedToWindow(C2Model c2Model, C2ItemViewHolder holder) {
        C2FeedBaseViewHolder c2FeedBaseViewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(c2Model, holder);
        if ((holder instanceof C2FeedBaseViewHolder) && (c2FeedBaseViewHolder = (C2FeedBaseViewHolder) holder) != null) {
            c2FeedBaseViewHolder.h.LJJIIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard
    public final void onViewDetachedFromWindow(C2Model c2Model, C2ItemViewHolder holder) {
        C2FeedBaseViewHolder c2FeedBaseViewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(c2Model, holder);
        if ((holder instanceof C2FeedBaseViewHolder) && (c2FeedBaseViewHolder = (C2FeedBaseViewHolder) holder) != null) {
            c2FeedBaseViewHolder.h.LJJIIZI();
        }
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final void onBindData(C2Model c2Model, C2ItemViewHolder c2ItemViewHolder) {
        C1B9D c1b9d;
        Aweme aweme;
        C2FeedBaseViewHolder c2FeedBaseViewHolder;
        C2FeedBaseViewHolder c2FeedBaseViewHolder2;
        C2Card c2Card;
        C2CardContext c2CardContextLJIJ;
        boolean z = c2Model instanceof C1B9D;
        if (z && (c1b9d = (C1B9D) c2Model) != null && (aweme = c1b9d.b) != null) {
            if (z && c2Model != null && (c2ItemViewHolder instanceof C2FeedBaseViewHolder) && (c2FeedBaseViewHolder2 = (C2FeedBaseViewHolder) c2ItemViewHolder) != null && (c2Card = c2FeedBaseViewHolder2.h) != null && (c2CardContextLJIJ = c2Card.LJIJ()) != null) {
                c2CardContextLJIJ.LIZLLL(c2Model);
            }
            if ((c2ItemViewHolder instanceof C2FeedBaseViewHolder) && (c2FeedBaseViewHolder = (C2FeedBaseViewHolder) c2ItemViewHolder) != null) {
                c2FeedBaseViewHolder.h.LJJ(aweme);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2FeedBaseCard(C0ME3 archContext, Function0<? extends CARD> c2CardBuilder, Function1<? super CARD, Unit> cardGenerated) {
        Intrinsics.checkNotNullParameter(archContext, "archContext");
        Intrinsics.checkNotNullParameter(c2CardBuilder, "c2CardBuilder");
        Intrinsics.checkNotNullParameter(cardGenerated, "cardGenerated");
        this.d = archContext;
        this.e = c2CardBuilder;
        this.f = cardGenerated;
        C2Card c2CardLIZLLL = LIZLLL();
        this.g = new C2FeedBaseCard$2$1(c2CardLIZLLL);
        C1B7U c1b7u = C1B7U.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c2CardLIZLLL.getClass().getName());
        sb.append(c2CardLIZLLL.LJJIJIIJIL());
        String strRelease = StringBuilderCache.release(sb);
        c1b7u.getClass();
        this.h = C1B7U.LIZIZ(strRelease);
    }
}
