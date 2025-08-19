package com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix;

import X.AbstractC878530YRs;
import Y.ACListenerS58S0100000_21;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.common.CenterImageSpan;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchRefreshTipsShowMobEvent;
import com.ss.android.ugc.aweme.search.performance.SearchPerformanceHelper;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PullRefreshCardFactory extends AbstractC878530YRs<SearchMixFeed> {
    public static volatile PullRefreshCardFactory LIZIZ;

    public static PullRefreshCardFactory LIZ() {
        if (LIZIZ == null) {
            synchronized (PullRefreshCardFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new PullRefreshCardFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return "1319040";
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(CachalotContext cachalotContext, ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new MixBaseViewHolderCard(parent, cachalotContext) { // from class: X.0Xrr
            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixBaseViewHolderCard
            public final void LJLJJL(SearchMixFeed searchMixFeed) {
                if (searchMixFeed == null) {
                    return;
                }
                RecyclerView.ViewHolder holder = getHolder();
                Intrinsics.checkNotNull(holder, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixPullRefreshCardViewHolder");
                C866300Xrt c866300Xrt = (C866300Xrt) holder;
                ItemMobParam itemMobParam = this.q;
                if (itemMobParam != null) {
                    c866300Xrt.getClass();
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c866300Xrt.itemView, R.id._1x3_res_0x7f0ab58a);
                    if (textView != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(textView.getContext().getString(R.string.__res_0x7f11796d));
                        sb.append(' ');
                        sb.append("tag");
                        SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
                        Drawable drawable = ContextCompat.getDrawable(textView.getContext(), R.drawable.__res_0x7f0855d2);
                        if (drawable != null) {
                            int iLIZ = (int) C938603ev.LIZ(15);
                            drawable.setBounds(0, 0, iLIZ, iLIZ);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new CenterImageSpan(drawable), spannableString.length() - 3, spannableString.length(), 17);
                            textView.setText(spannableString);
                        }
                    }
                    c866300Xrt.LJJII(itemMobParam);
                    SearchRefreshTipsShowMobEvent searchRefreshTipsShowMobEvent = new SearchRefreshTipsShowMobEvent();
                    searchRefreshTipsShowMobEvent.LJJIJIIJI("general_search");
                    searchRefreshTipsShowMobEvent.LJJZ(c866300Xrt.LJJJIL().LJFF);
                    searchRefreshTipsShowMobEvent.LJJI("tips_id", c866300Xrt.LJJJIL().LJIIL);
                    Intrinsics.checkNotNull(searchRefreshTipsShowMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent");
                    searchRefreshTipsShowMobEvent.post();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c866300Xrt.itemView, new ACListenerS58S0100000_21(c866300Xrt, 47));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(cachalotContext, parent, null);
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixBaseViewHolderCard
            public final RecyclerView.ViewHolder LJLJJLL(InterfaceC872300Y3t interfaceC872300Y3t, a0 a0Var, C1074360dxH c1074360dxH, SearchRecomWordModel searchRecomWordModel, C0ZHL c0zhl, Function0 positionProvider) {
                Intrinsics.checkNotNullParameter(positionProvider, "positionProvider");
                int i = C866300Xrt.h;
                ViewGroup parent2 = this.z;
                final ALambdaS852S0100000_21 aLambdaS852S0100000_21 = new ALambdaS852S0100000_21(this, 591);
                Intrinsics.checkNotNullParameter(parent2, "parent");
                final View viewLIZJ = SearchPerformanceHelper.LIZJ(R.layout.__res_0x7f0d306b, parent2);
                return new C866300Xrt(viewLIZJ) { // from class: X.0Xrs
                    @Override // X.C866300Xrt
                    public final void s2() {
                        aLambdaS852S0100000_21.invoke();
                    }
                };
            }
        };
    }
}
