package com.ss.android.ugc.aweme.ml.video.channel.pad.v1.card.history;

import X.AnonymousClass0976;
import X.C0M4N;
import X.C1687160ttf;
import X.C1687180tth;
import X.C1700480uF9;
import X.C1B53;
import X.C1B7M;
import X.C2203451B5o;
import X.C2384211IEu;
import X.InterfaceC1700550uFG;
import X.InterfaceC1700700uFV;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LifecycleOwnerKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QStateViewModel;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS446S0000000_33;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.ALambdaS970S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes28.dex */
public final class PadWatchHistoryCard extends AbsCard implements InterfaceC1700700uFV {
    public final Fragment d;
    public final Lazy e;
    public final MutableStateFlow<C1687180tth> f;

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final int layoutId() {
        return R.layout.__res_0x7f0d25fe;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final boolean isMeetCondition(C2Model c2Model) {
        return c2Model instanceof C1700480uF9;
    }

    public PadWatchHistoryCard(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.d = fragment;
        Lazy lazyCreateViewModelLazy = FragmentViewModelLazyKt.createViewModelLazy(fragment, Reflection.getOrCreateKotlinClass(C1B53.class), new ALambdaS838S0100000_7(fragment, 1076), null);
        this.e = lazyCreateViewModelLazy;
        this.f = StateFlowKt.MutableStateFlow(new C1687180tth(false, CollectionsKt__CollectionsKt.emptyList()));
        QStateViewModel qStateViewModel = (QStateViewModel) lazyCreateViewModelLazy.getValue();
        if (qStateViewModel != null) {
            C1B7M.LIZIZ(qStateViewModel, fragment, Reflection.getOrCreateKotlinClass(C1687180tth.class), new ALambdaS892S0100000_8(this, 343));
        }
    }

    @Override // X.InterfaceC1700700uFV
    public final C2ItemViewHolder LIZ(View itemView, AbsCard card) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(card, "card");
        return new C1687160ttf(itemView, this.d, getDispatcher(), card);
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final void onBindData(C2Model c2Model, C2ItemViewHolder c2ItemViewHolder) {
        List<Aweme> listLJIIZILJ;
        C1687160ttf c1687160ttf;
        InterfaceC1700550uFG interfaceC1700550uFG;
        C1700480uF9 c1700480uF9;
        if ((((c2Model instanceof C1700480uF9) && (c1700480uF9 = (C1700480uF9) c2Model) != null && (listLJIIZILJ = c1700480uF9.a) != null) || (listLJIIZILJ = C2384211IEu.LIZIZ.LJIIZILJ()) != null) && (c2ItemViewHolder instanceof C1687160ttf) && (c1687160ttf = (C1687160ttf) c2ItemViewHolder) != null && (interfaceC1700550uFG = c1687160ttf.k) != null) {
            interfaceC1700550uFG.LIZ(listLJIIZILJ);
        }
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2DisplayListener
    public final void onCardDisplay(CardContextState contextState, C2ItemViewHolder c2ItemViewHolder) {
        int adapterPosition;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        C0M4N dispatcher = getDispatcher();
        if (dispatcher != null) {
            Aweme aweme = new Aweme();
            aweme.setAid("pad_ml_watch_history_data");
            aweme.putOtherParams("pad_card_type", "history_watch");
            String strLJIILLIIL = C2384211IEu.LIZIZ.LJIILLIIL();
            if (c2ItemViewHolder != null) {
                adapterPosition = c2ItemViewHolder.getAdapterPosition();
            } else {
                adapterPosition = 0;
            }
            dispatcher.Ej0(new C2203451B5o(aweme, strLJIILLIIL, adapterPosition, null, contextState.LIZIZ, this.d), false);
        }
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard
    public final void onHolderCreated(View itemView, C2ItemViewHolder holder) {
        C1687160ttf c1687160ttf;
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onHolderCreated(itemView, holder);
        AnonymousClass0976.LJFF(8, itemView);
        if ((holder instanceof C1687160ttf) && (c1687160ttf = (C1687160ttf) holder) != null) {
            MutableStateFlow<C1687180tth> stateFlow = this.f;
            Intrinsics.checkNotNullParameter(stateFlow, "stateFlow");
            if (c1687160ttf.k == null) {
                C2384211IEu c2384211IEu = C2384211IEu.LIZIZ;
                Context context = c1687160ttf.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                InterfaceC1700550uFG interfaceC1700550uFGLIZJ = c2384211IEu.LIZJ(context, AFLambdaS446S0000000_33.get$arr$(36), new ALambdaS970S0100000_33(c1687160ttf, 53));
                if (interfaceC1700550uFGLIZJ != null) {
                    c1687160ttf.k = interfaceC1700550uFGLIZJ;
                    View view = c1687160ttf.itemView;
                    if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
                        viewGroup.addView(interfaceC1700550uFGLIZJ.getSectionView());
                    }
                    BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(c1687160ttf.h), null, null, new PadWatchHistoryCardHolder$addGridSection$2(c1687160ttf, stateFlow, null), 3, null);
                }
            }
        }
    }
}
