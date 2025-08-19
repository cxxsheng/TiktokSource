package com.ss.android.ugc.aweme.playlet.cinema.card;

import X.C1700390uF0;
import X.C1B1H;
import X.InterfaceC1700700uFV;
import android.view.View;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelKt;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.playlet.cinema.card.holder.TripleColumnPlayletCoverCardHolder;
import com.ss.android.ugc.aweme.playlet.cinema.common.PlayletCardScene;
import com.ss.android.ugc.aweme.playlet.model.PlayletCinemaCardFeedStruct;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes28.dex */
public final class TripleColumnPlayletCoverCard extends AbsCard implements InterfaceC1700700uFV {
    public final C1B1H d;
    public final String e;

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final int layoutId() {
        return R.layout.__res_0x7f0d282c;
    }

    public TripleColumnPlayletCoverCard(C1B1H mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.d = mContext;
        this.e = mContext.getPageName();
        mContext.getFragment();
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final boolean isMeetCondition(C2Model c2Model) {
        C1700390uF0 c1700390uF0;
        PlayletCinemaCardFeedStruct playletCinemaCardFeedStruct;
        if (c2Model != null && (c2Model instanceof C1700390uF0) && (c1700390uF0 = (C1700390uF0) c2Model) != null && (playletCinemaCardFeedStruct = c1700390uF0.a) != null) {
            int i = playletCinemaCardFeedStruct.cardScene;
            if (i == PlayletCardScene.SeriesOnly.getValue() || i == PlayletCardScene.SeriesWithAweme.getValue()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard
    public final void onHolderCreated(View itemView, C2ItemViewHolder holder) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.e = this;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2ClickListener
    public final boolean onLongClick(C2Model c2Model, C2ItemViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof TripleColumnPlayletCoverCardHolder) {
            return false;
        }
        return super.onLongClick(c2Model, holder);
    }

    @Override // X.InterfaceC1700700uFV
    public final C2ItemViewHolder LIZ(View itemView, AbsCard card) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(card, "card");
        return new TripleColumnPlayletCoverCardHolder(this.d.getViewModel(), this.e, itemView, card);
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2DisplayListener
    public final void onCardGone(CardContextState contextState, C2ItemViewHolder c2ItemViewHolder) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        super.onCardGone(contextState, c2ItemViewHolder);
        if (IPadCommonServiceDelegate.INSTANCE.LJII()) {
            DuxWindowAdaptManager.INSTANCE.getClass();
        }
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2ClickListener
    public final void onClick(C2Model c2Model, C2ItemViewHolder holder) {
        TripleColumnPlayletCoverCardHolder tripleColumnPlayletCoverCardHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if ((holder instanceof TripleColumnPlayletCoverCardHolder) && (tripleColumnPlayletCoverCardHolder = (TripleColumnPlayletCoverCardHolder) holder) != null) {
            tripleColumnPlayletCoverCardHolder.onClick(c2Model, holder);
        }
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final void onBindData(C2Model c2Model, C2ItemViewHolder c2ItemViewHolder) {
        TripleColumnPlayletCoverCardHolder tripleColumnPlayletCoverCardHolder;
        C1700390uF0 c1700390uF0;
        if ((c2ItemViewHolder instanceof TripleColumnPlayletCoverCardHolder) && (tripleColumnPlayletCoverCardHolder = (TripleColumnPlayletCoverCardHolder) c2ItemViewHolder) != null && c2Model != null && (c2Model instanceof C1700390uF0) && (c1700390uF0 = (C1700390uF0) c2Model) != null) {
            tripleColumnPlayletCoverCardHolder.k2(c1700390uF0);
            if (IPadCommonServiceDelegate.INSTANCE.LJII()) {
                DuxWindowAdaptManager.INSTANCE.getClass();
                tripleColumnPlayletCoverCardHolder.l2(DuxWindowAdaptManager.LJIIIZ());
                BuildersKt__Builders_commonKt.launch$default(QViewModelKt.getViewModelScope(this.d.getViewModel()), null, null, new TripleColumnPlayletCoverCard$onBindData$1$1$1(this, tripleColumnPlayletCoverCardHolder, null), 3, null);
            }
        }
    }
}
