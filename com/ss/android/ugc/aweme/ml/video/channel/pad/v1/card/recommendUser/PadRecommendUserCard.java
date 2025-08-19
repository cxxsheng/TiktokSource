package com.ss.android.ugc.aweme.ml.video.channel.pad.v1.card.recommendUser;

import X.AnonymousClass0976;
import X.C0M4N;
import X.C1700530uFE;
import X.C1700560uFH;
import X.C1700580uFJ;
import X.C1700590uFK;
import X.C1B52;
import X.C1B53;
import X.C1B7M;
import X.C2203451B5o;
import X.C2384211IEu;
import X.C945450abM;
import X.InterfaceC1700550uFG;
import X.InterfaceC1700700uFV;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QStateViewModel;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS446S0000000_33;
import kotlin.jvm.internal.ALambdaS481S0200000_8;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes28.dex */
public final class PadRecommendUserCard extends AbsCard implements InterfaceC1700700uFV {
    public final Fragment d;
    public final C1B52 e;
    public final Lazy f;
    public final MutableStateFlow<C1700560uFH> g;

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final int layoutId() {
        return R.layout.__res_0x7f0d25fc;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final void onBindData(C2Model c2Model, C2ItemViewHolder c2ItemViewHolder) {
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final boolean isMeetCondition(C2Model c2Model) {
        return c2Model instanceof C945450abM;
    }

    @Override // X.InterfaceC1700700uFV
    public final C2ItemViewHolder LIZ(View itemView, AbsCard card) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(card, "card");
        return new C1700530uFE(itemView, card, this.d, getDispatcher(), this.e);
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2DisplayListener
    public final void onCardDisplay(CardContextState contextState, C2ItemViewHolder c2ItemViewHolder) {
        int adapterPosition;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        C0M4N dispatcher = getDispatcher();
        if (dispatcher != null) {
            Aweme aweme = new Aweme();
            aweme.setAid("pad_ml_recommend_user_data");
            aweme.putOtherParams("pad_card_type", "author_card");
            String strLJIILLIIL = C2384211IEu.LIZIZ.LJIILLIIL();
            if (c2ItemViewHolder != null) {
                adapterPosition = c2ItemViewHolder.getAdapterPosition();
            } else {
                adapterPosition = 0;
            }
            dispatcher.Ej0(new C2203451B5o(aweme, strLJIILLIIL, adapterPosition, null, contextState.LIZIZ, this.d), false);
        }
    }

    public PadRecommendUserCard(Fragment fragment, C1B52 viewModel) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.d = fragment;
        this.e = viewModel;
        Lazy lazyCreateViewModelLazy = FragmentViewModelLazyKt.createViewModelLazy(fragment, Reflection.getOrCreateKotlinClass(C1B53.class), new ALambdaS838S0100000_7(fragment, 1077), null);
        this.f = lazyCreateViewModelLazy;
        this.g = StateFlowKt.MutableStateFlow(new C1700560uFH(false, null, 0L));
        QStateViewModel qStateViewModel = (QStateViewModel) lazyCreateViewModelLazy.getValue();
        if (qStateViewModel != null) {
            C1B7M.LIZIZ(qStateViewModel, fragment, Reflection.getOrCreateKotlinClass(C1700560uFH.class), new ALambdaS892S0100000_8(this, 344));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [android.view.ViewGroup$LayoutParams] */
    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard
    public final void onHolderCreated(View itemView, C2ItemViewHolder holder) {
        ViewGroup.MarginLayoutParams layoutParams;
        C1700530uFE c1700530uFE;
        InterfaceC1700550uFG interfaceC1700550uFGLIZLLL;
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onHolderCreated(itemView, holder);
        AnonymousClass0976.LJFF(8, itemView);
        if (C1700580uFJ.LIZ[this.e.bl1().ordinal()] == 1) {
            layoutParams = new ViewGroup.LayoutParams(-1, -1);
        } else {
            itemView.setBackgroundColor(0);
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 275, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 130, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            marginLayoutParams.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            layoutParams = marginLayoutParams;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(itemView, layoutParams);
        if ((holder instanceof C1700530uFE) && (c1700530uFE = (C1700530uFE) holder) != null) {
            MutableStateFlow<C1700560uFH> stateFlow = this.g;
            Intrinsics.checkNotNullParameter(stateFlow, "stateFlow");
            if (c1700530uFE.k != null && c1700530uFE.o == C2384211IEu.LIZIZ.LJ()) {
                return;
            }
            C2384211IEu c2384211IEu = C2384211IEu.LIZIZ;
            c1700530uFE.o = c2384211IEu.LJ();
            if (C1700590uFK.LIZ[c1700530uFE.j.bl1().ordinal()] == 1) {
                Context context = c1700530uFE.h.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                interfaceC1700550uFGLIZLLL = c2384211IEu.LJI(context, AFLambdaS446S0000000_33.get$arr$(37), AFLambdaS446S0000000_33.get$arr$(38), c1700530uFE.o);
            } else {
                Context context2 = c1700530uFE.h.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                interfaceC1700550uFGLIZLLL = c2384211IEu.LIZLLL(context2, AFLambdaS446S0000000_33.get$arr$(39), AFLambdaS446S0000000_33.get$arr$(40));
            }
            if (interfaceC1700550uFGLIZLLL == null) {
                return;
            }
            interfaceC1700550uFGLIZLLL.setRefreshAction(new ALambdaS481S0200000_8(c1700530uFE, interfaceC1700550uFGLIZLLL, 95));
            interfaceC1700550uFGLIZLLL.setWindowConfigChangeListener(new ALambdaS917S0100000_33(c1700530uFE, 475));
            c1700530uFE.k = interfaceC1700550uFGLIZLLL;
            View view = c1700530uFE.h;
            if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
                View view2 = c1700530uFE.q;
                if (view2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view2);
                }
                View sectionView = interfaceC1700550uFGLIZLLL.getSectionView();
                viewGroup.addView(sectionView);
                c1700530uFE.q = sectionView;
            }
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(c1700530uFE.i), null, null, new PadRecommendUserCardHolder$addGridSection$3(c1700530uFE, stateFlow, null), 3, null);
        }
    }
}
