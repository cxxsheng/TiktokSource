package com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix;

import X.AbstractC878530YRs;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.AccurateQuestionAnswerViewHolder;
import com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedLayout;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AccurateQuestionAnswerCardFactory extends AbstractC878530YRs<SearchMixFeed> {
    public static volatile AccurateQuestionAnswerCardFactory LIZIZ;

    public static AccurateQuestionAnswerCardFactory LIZ() {
        if (LIZIZ == null) {
            synchronized (AccurateQuestionAnswerCardFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new AccurateQuestionAnswerCardFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return "8579584";
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(final CachalotContext cachalotContext, final ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new MixVideoCard(parent, cachalotContext) { // from class: X.0Xpx
            /* JADX WARN: Removed duplicated region for block: B:100:0x01b2  */
            /* JADX WARN: Removed duplicated region for block: B:103:0x01bd  */
            /* JADX WARN: Removed duplicated region for block: B:106:0x01cb  */
            /* JADX WARN: Removed duplicated region for block: B:108:0x01e6  */
            /* JADX WARN: Removed duplicated region for block: B:109:0x01e8  */
            /* JADX WARN: Removed duplicated region for block: B:112:0x01f3  */
            /* JADX WARN: Removed duplicated region for block: B:114:0x01f9  */
            /* JADX WARN: Removed duplicated region for block: B:118:0x0205  */
            /* JADX WARN: Removed duplicated region for block: B:119:0x0209  */
            /* JADX WARN: Removed duplicated region for block: B:120:0x020c  */
            /* JADX WARN: Removed duplicated region for block: B:121:0x020f  */
            /* JADX WARN: Removed duplicated region for block: B:122:0x0212  */
            /* JADX WARN: Removed duplicated region for block: B:213:0x03d6 A[RETURN] */
            /* JADX WARN: Removed duplicated region for block: B:26:0x005d  */
            /* JADX WARN: Removed duplicated region for block: B:51:0x00a5  */
            /* JADX WARN: Removed duplicated region for block: B:54:0x00ad  */
            /* JADX WARN: Removed duplicated region for block: B:57:0x00bb  */
            /* JADX WARN: Removed duplicated region for block: B:60:0x00c5  */
            /* JADX WARN: Removed duplicated region for block: B:92:0x0160  */
            /* JADX WARN: Removed duplicated region for block: B:95:0x017e  */
            /* JADX WARN: Removed duplicated region for block: B:97:0x0195  */
            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixVideoCard, com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixBaseViewHolderCard
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJLJJL(com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed r24) {
                /*
                    Method dump skipped, instructions count: 983
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C865100Xpx.LJLJJL(com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed):void");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(cachalotContext, parent, null);
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixVideoCard, com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixBaseViewHolderCard
            public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder LJLJJLL(InterfaceC872300Y3t interfaceC872300Y3t, a0 a0Var, C1074360dxH c1074360dxH, SearchRecomWordModel searchRecomWordModel, C0ZHL c0zhl, Function0 function0) {
                return LJLJJLL(interfaceC872300Y3t, a0Var, c1074360dxH, searchRecomWordModel, c0zhl, function0);
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixVideoCard
            /* renamed from: LJLLI */
            public final C868340XvB LJLJJLL(InterfaceC872300Y3t interfaceC872300Y3t, a0 a0Var, C1074360dxH c1074360dxH, SearchRecomWordModel searchRecomWordModel, C0ZHL c0zhl, Function0 positionProvider) throws Throwable {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                Intrinsics.checkNotNullParameter(positionProvider, "positionProvider");
                int i = AccurateQuestionAnswerViewHolder.n6;
                ViewGroup parent2 = this.z;
                Intrinsics.checkNotNullParameter(parent2, "parent");
                if (C148500am.LIZ) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = C2234501CQz.LIZIZ(parent2.getContext(), R.layout.__res_0x7f0d302e, parent2, false, -1);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent2.getContext()), R.layout.__res_0x7f0d302e, parent2, false);
                }
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedLayout");
                AccurateQuestionAnswerViewHolder accurateQuestionAnswerViewHolder = new AccurateQuestionAnswerViewHolder((FollowFeedLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, interfaceC872300Y3t, a0Var, c1074360dxH);
                accurateQuestionAnswerViewHolder.p1 = "general_search";
                return accurateQuestionAnswerViewHolder;
            }
        };
    }
}
