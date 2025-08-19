package com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix;

import X.AbstractC878530YRs;
import Y.ACListenerS34S0200000_21;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.discover.absettings.FixBindCardNonPlayErrorExperiment;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMusicAladdinViewHolder;
import com.ss.android.ugc.aweme.discover.mob.helpers.MusicAladdinMobHelper;
import com.ss.android.ugc.aweme.discover.model.MusicList;
import com.ss.android.ugc.aweme.discover.model.SearchMusicAladdin;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchResultShowMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MixMusicRankCardFactory extends AbstractC878530YRs<SearchMixFeed> {
    public static volatile MixMusicRankCardFactory LIZIZ;

    public static MixMusicRankCardFactory LIZ() {
        if (LIZIZ == null) {
            synchronized (MixMusicRankCardFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new MixMusicRankCardFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return "6493824";
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(final CachalotContext cachalotContext, final ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new MixBaseViewHolderCard(parent, cachalotContext) { // from class: X.0YSE
            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixBaseViewHolderCard
            public final void LJLJJL(SearchMixFeed searchMixFeed) throws Resources.NotFoundException {
                SearchResultParam searchResultParam;
                String docId;
                MusicList musicList;
                LinearLayout linearLayout;
                List<MusicList> musicList2;
                String title;
                if (searchMixFeed == null) {
                    return;
                }
                RecyclerView.ViewHolder holder = getHolder();
                Intrinsics.checkNotNull(holder, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMusicAladdinViewHolder");
                final SearchMusicAladdinViewHolder searchMusicAladdinViewHolder = (SearchMusicAladdinViewHolder) holder;
                C0Z14 c0z14LIZ = C0YSH.LIZ(LJJLJ().LIZIZ);
                final List<MusicList> musicList3 = null;
                if (c0z14LIZ != null) {
                    searchResultParam = c0z14LIZ.a;
                } else {
                    searchResultParam = null;
                }
                int bindPosition = getBindPosition();
                searchMusicAladdinViewHolder.getClass();
                MusicAladdinMobHelper musicAladdinMobHelperS2 = searchMusicAladdinViewHolder.s2();
                searchMixFeed.getLobPb();
                musicAladdinMobHelperS2.getClass();
                searchMusicAladdinViewHolder.s2().b = Integer.valueOf(bindPosition);
                searchMusicAladdinViewHolder.s2().getClass();
                MusicAladdinMobHelper musicAladdinMobHelperS22 = searchMusicAladdinViewHolder.s2();
                SearchMusicAladdin searchMusicAladdin = searchMixFeed.getSearchMusicAladdin();
                if (searchMusicAladdin != null) {
                    docId = searchMusicAladdin.getDocId();
                } else {
                    docId = null;
                }
                musicAladdinMobHelperS22.a = docId;
                MusicAladdinMobHelper musicAladdinMobHelperS23 = searchMusicAladdinViewHolder.s2();
                ItemMobParam itemMobParam = searchMusicAladdinViewHolder.LJJJIL();
                musicAladdinMobHelperS23.getClass();
                Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
                SearchResultShowMobEvent searchResultShowMobEventLIZJ = C862750XmA.LIZJ(itemMobParam);
                searchResultShowMobEventLIZJ.LJJLIIJ(musicAladdinMobHelperS23.b);
                searchResultShowMobEventLIZJ.LJZ("music_top_list");
                searchResultShowMobEventLIZJ.LJLI(musicAladdinMobHelperS23.a);
                searchResultShowMobEventLIZJ.post();
                SearchMusicAladdin searchMusicAladdin2 = searchMixFeed.getSearchMusicAladdin();
                ((DataCenter) ViewModelProviders.of(searchMusicAladdinViewHolder.i2()).get(DataCenter.class)).lambda$put$1("search_music_list_search_result_params", searchResultParam);
                if (searchMusicAladdin2 != null && (title = searchMusicAladdin2.getTitle()) != null) {
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(searchMusicAladdinViewHolder.itemView, R.id.gmq)).setText(title);
                }
                if (searchMusicAladdin2 != null && (musicList2 = searchMusicAladdin2.getMusicList()) != null) {
                    ViewPager viewPager = (ViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(searchMusicAladdinViewHolder.itemView, R.id.flb);
                    FragmentManager supportFragmentManager = searchMusicAladdinViewHolder.i2().getSupportFragmentManager();
                    Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                    viewPager.setAdapter(new SearchMusicAladdinViewHolder.SearchMusicListFragmentPageAdapter(musicList2, supportFragmentManager, searchMusicAladdinViewHolder.LJJJIL(), searchMusicAladdin2));
                }
                SearchMusicAladdin searchMusicAladdin3 = searchMixFeed.getSearchMusicAladdin();
                if (searchMusicAladdin3 != null) {
                    musicList3 = searchMusicAladdin3.getMusicList();
                }
                DmtTabLayout dmtTabLayout = (DmtTabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(searchMusicAladdinViewHolder.itemView, R.id.gkq);
                dmtTabLayout.setCustomTabViewResId(R.layout.__res_0x7f0d308a);
                int i = 0;
                dmtTabLayout.setTabMode(0);
                dmtTabLayout.setAutoFillWhenScrollable(false);
                dmtTabLayout.LJIJJLI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(searchMusicAladdinViewHolder.itemView.getContext(), R.color.__res_0x7f060198), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(searchMusicAladdinViewHolder.itemView.getContext(), R.color.TextPrimary));
                dmtTabLayout.setSelectedTabIndicatorHeight(0);
                dmtTabLayout.LJIJJ(UnitUtils.dp2px(-4.0d), 0);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(searchMusicAladdinViewHolder.itemView, R.id.gkq), 0);
                if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof LinearLayout) && (linearLayout = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
                    linearLayout.setShowDividers(2);
                    linearLayout.setDividerDrawable(ContextCompat.getDrawable(searchMusicAladdinViewHolder.itemView.getContext(), R.drawable.__res_0x7f08541c));
                    linearLayout.setDividerPadding(UnitUtils.dp2px(16.0d));
                }
                ((DmtTabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(searchMusicAladdinViewHolder.itemView, R.id.gkq)).setupWithViewPager((ViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(searchMusicAladdinViewHolder.itemView, R.id.flb));
                ((DmtTabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(searchMusicAladdinViewHolder.itemView, R.id.gkq)).setOnTabClickListener(new InterfaceC1214170ham() { // from class: X.0YSF
                    @Override // X.InterfaceC1214170ham
                    public final void LIZ(DmtTabLayout.Tab tab) {
                        MusicList musicList4;
                        String name;
                        if (tab != null) {
                            List<MusicList> list = musicList3;
                            SearchMusicAladdinViewHolder searchMusicAladdinViewHolder2 = searchMusicAladdinViewHolder;
                            if (!tab.LIZ()) {
                                tab.LIZIZ();
                                if (list != null && (musicList4 = list.get(tab.getPosition())) != null && (name = musicList4.getName()) != null) {
                                    searchMusicAladdinViewHolder2.s2().al1(searchMusicAladdinViewHolder2.LJJJIL(), name);
                                }
                            }
                        }
                    }
                });
                ((DmtTabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(searchMusicAladdinViewHolder.itemView, R.id.gkq)).addOnTabSelectedListener(new DmtTabLayout.OnTabSelectedListener() { // from class: X.0YSG
                    @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.OnTabSelectedListener
                    public final void onTabReselected(DmtTabLayout.Tab tab) {
                    }

                    @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.OnTabSelectedListener
                    public final void onTabUnselected(DmtTabLayout.Tab tab) {
                    }

                    @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.OnTabSelectedListener
                    public final void onTabSelected(DmtTabLayout.Tab tab) throws Resources.NotFoundException {
                        if (tab != null) {
                            ((ViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(searchMusicAladdinViewHolder.itemView, R.id.flb)).setCurrentItem(tab.getPosition());
                        }
                    }
                });
                if (musicList3 != null) {
                    int i2 = 0;
                    for (Object obj : musicList3) {
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        Boolean boolIsSelected = ((MusicList) obj).isSelected();
                        if (boolIsSelected != null && boolIsSelected.booleanValue()) {
                            i = i2;
                        }
                        i2 = i3;
                    }
                }
                DmtTabLayout.Tab tabAt = ((DmtTabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(searchMusicAladdinViewHolder.itemView, R.id.gkq)).getTabAt(i);
                if (tabAt != null) {
                    tabAt.LIZIZ();
                }
                if (musicList3 != null && (musicList = musicList3.get(i)) != null) {
                    searchMusicAladdinViewHolder.s2().Zk1(musicList, searchMusicAladdinViewHolder.LJJJIL());
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(searchMusicAladdinViewHolder.itemView, new ACListenerS34S0200000_21(searchMusicAladdinViewHolder, musicList3, 34));
                if (FixBindCardNonPlayErrorExperiment.LIZ()) {
                    searchMusicAladdinViewHolder.h2(this.j);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(cachalotContext, parent, null);
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixBaseViewHolderCard
            public final RecyclerView.ViewHolder LJLJJLL(InterfaceC872300Y3t interfaceC872300Y3t, a0 a0Var, C1074360dxH c1074360dxH, SearchRecomWordModel searchRecomWordModel, C0ZHL c0zhl, Function0 positionProvider) throws Throwable {
                Intrinsics.checkNotNullParameter(positionProvider, "positionProvider");
                int i = SearchMusicAladdinViewHolder.k;
                ViewGroup parent2 = this.z;
                Intrinsics.checkNotNullParameter(parent2, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent2.getContext()), R.layout.__res_0x7f0d3086, parent2, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new SearchMusicAladdinViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }
        };
    }
}
