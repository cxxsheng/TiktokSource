package com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix;

import X.AbstractC878530YRs;
import Y.ACListenerS42S0100000_4;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.ISmartImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.discover.absettings.FixBindCardNonPlayErrorExperiment;
import com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder;
import com.ss.android.ugc.aweme.discover.alading.ScrollToOpenLayout;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchCarBrandAladdinViewHolder;
import com.ss.android.ugc.aweme.discover.model.Car;
import com.ss.android.ugc.aweme.discover.model.SearchCarBrandAladdin;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchResultShowMobEvent;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SearchCarBrandCardFactory extends AbstractC878530YRs<SearchMixFeed> {
    public static volatile SearchCarBrandCardFactory LIZIZ;

    public static SearchCarBrandCardFactory LIZ() {
        if (LIZIZ == null) {
            synchronized (SearchCarBrandCardFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SearchCarBrandCardFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return "1334784";
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(final CachalotContext cachalotContext, final ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new MixBaseViewHolderCard(parent, cachalotContext) { // from class: X.0YA6
            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixBaseViewHolderCard
            public final void LJLJJL(SearchMixFeed searchMixFeed) {
                String docId;
                List<Car> carInfo;
                AbsSearchViewHolder absSearchViewHolder;
                List<Car> listSubList;
                ScrollToOpenLayout scrollToOpenLayout;
                UrlModel cardIcon;
                String src;
                String hotTag;
                String name;
                if (searchMixFeed == null) {
                    return;
                }
                RecyclerView.ViewHolder holder = getHolder();
                Intrinsics.checkNotNull(holder, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchCarBrandAladdinViewHolder");
                SearchCarBrandAladdinViewHolder searchCarBrandAladdinViewHolder = (SearchCarBrandAladdinViewHolder) holder;
                int bindPosition = getBindPosition();
                searchCarBrandAladdinViewHolder.getClass();
                C0YA8 c0ya8S2 = searchCarBrandAladdinViewHolder.s2();
                searchMixFeed.getLobPb();
                c0ya8S2.getClass();
                C0YA8 c0ya8S22 = searchCarBrandAladdinViewHolder.s2();
                SearchCarBrandAladdin searchCarBrandAladdin = searchMixFeed.getSearchCarBrandAladdin();
                if (searchCarBrandAladdin != null) {
                    docId = searchCarBrandAladdin.getDocId();
                } else {
                    docId = null;
                }
                c0ya8S22.a = docId;
                searchCarBrandAladdinViewHolder.s2().b = Integer.valueOf(bindPosition);
                searchCarBrandAladdinViewHolder.s2().getClass();
                searchCarBrandAladdinViewHolder.i = searchMixFeed.getSearchCarBrandAladdin();
                StringBuilder sb = new StringBuilder();
                SearchCarBrandAladdin searchCarBrandAladdin2 = searchCarBrandAladdinViewHolder.i;
                if (searchCarBrandAladdin2 != null && (name = searchCarBrandAladdin2.getName()) != null) {
                    sb.append(name);
                }
                SearchCarBrandAladdin searchCarBrandAladdin3 = searchCarBrandAladdinViewHolder.i;
                if (searchCarBrandAladdin3 != null && (hotTag = searchCarBrandAladdin3.getHotTag()) != null && sb.length() > 0) {
                    sb.append("·");
                    sb.append(hotTag);
                }
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(searchCarBrandAladdinViewHolder.itemView, R.id.gk7)).setText(sb);
                SearchCarBrandAladdin searchCarBrandAladdin4 = searchCarBrandAladdinViewHolder.i;
                if (searchCarBrandAladdin4 != null && (src = searchCarBrandAladdin4.getSrc()) != null) {
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(searchCarBrandAladdinViewHolder.itemView, R.id.gmi)).setText(src);
                }
                SearchCarBrandAladdin searchCarBrandAladdin5 = searchCarBrandAladdinViewHolder.i;
                if (searchCarBrandAladdin5 != null && (cardIcon = searchCarBrandAladdin5.getCardIcon()) != null) {
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(cardIcon);
                    lightenImageRequestBuilderLoad.into((ISmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(searchCarBrandAladdinViewHolder.itemView, R.id.nj7));
                    lightenImageRequestBuilderLoad.display();
                } else {
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(R.drawable.__res_0x7f08310d);
                    lightenImageRequestBuilderLoad2.into((ISmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(searchCarBrandAladdinViewHolder.itemView, R.id.nj7));
                    lightenImageRequestBuilderLoad2.display();
                }
                SearchCarBrandAladdin searchCarBrandAladdin6 = searchCarBrandAladdinViewHolder.i;
                if (searchCarBrandAladdin6 != null) {
                    carInfo = searchCarBrandAladdin6.getCarInfo();
                } else {
                    carInfo = null;
                }
                if (carInfo != null && (true ^ carInfo.isEmpty())) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(searchCarBrandAladdinViewHolder.itemView, R.id.iwc).setVisibility(0);
                    if (searchCarBrandAladdinViewHolder.j == null) {
                        View viewInflate = ((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(searchCarBrandAladdinViewHolder.itemView, R.id._44m_res_0x7f0ac97d)).inflate();
                        if (viewInflate instanceof ScrollToOpenLayout) {
                            scrollToOpenLayout = (ScrollToOpenLayout) viewInflate;
                        } else {
                            scrollToOpenLayout = null;
                        }
                        searchCarBrandAladdinViewHolder.j = scrollToOpenLayout;
                    }
                    ScrollToOpenLayout scrollToOpenLayout2 = searchCarBrandAladdinViewHolder.j;
                    if (scrollToOpenLayout2 != null) {
                        if (carInfo.size() > 10) {
                            listSubList = carInfo.subList(0, 10);
                        } else {
                            listSubList = carInfo;
                        }
                        ScrollToOpenLayout scrollToOpenLayout3 = (ScrollToOpenLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(scrollToOpenLayout2, R.id.y5__res_0x7f0aa3dd);
                        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(scrollToOpenLayout2, R.id.y5__res_0x7f0aa3dd) == null && (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(scrollToOpenLayout2, R.id.wqd).getParent() instanceof ScrollToOpenLayout)) {
                            ViewParent parent2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(scrollToOpenLayout2, R.id.wqd).getParent();
                            Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.alading.ScrollToOpenLayout");
                            scrollToOpenLayout3 = (ScrollToOpenLayout) parent2;
                        }
                        if (carInfo.size() > 10) {
                            searchCarBrandAladdinViewHolder.u2(0);
                            if (scrollToOpenLayout3 != null) {
                                scrollToOpenLayout3.setOnScrollToEndListener(searchCarBrandAladdinViewHolder);
                            }
                        } else {
                            searchCarBrandAladdinViewHolder.u2(8);
                            if (scrollToOpenLayout3 != null) {
                                scrollToOpenLayout3.setOnScrollToEndListener(null);
                            }
                        }
                        ((RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(scrollToOpenLayout2, R.id.wqd)).setLayoutManager(new LinearLayoutManager(searchCarBrandAladdinViewHolder.itemView.getContext(), 0, false));
                        ((RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(scrollToOpenLayout2, R.id.wqd)).setAdapter(new C0YA5(listSubList, searchCarBrandAladdinViewHolder.i2()));
                    }
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(searchCarBrandAladdinViewHolder.itemView, R.id.iwc).setVisibility(8);
                }
                if (searchCarBrandAladdinViewHolder.h) {
                    searchCarBrandAladdinViewHolder.k.setVisibility(8);
                } else {
                    searchCarBrandAladdinViewHolder.k.setVisibility(0);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(searchCarBrandAladdinViewHolder.itemView, new ACListenerS42S0100000_4(searchCarBrandAladdinViewHolder, 232));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(searchCarBrandAladdinViewHolder.itemView, R.id.gmi), new View.OnClickListener() { // from class: X.04io
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, ViewOnClickListenerC1217504io.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC1217504io viewOnClickListenerC1217504io, View view) {
                        String simpleName;
                        viewOnClickListenerC1217504io.getClass();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(System.currentTimeMillis());
                                sb2.append(",2,");
                                sb2.append(viewOnClickListenerC1217504io.toString());
                                sb2.append(',');
                                if (view == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb2.append(simpleName);
                                sb2.append(',');
                                sb2.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb2.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.vie.SearchCarBrandAladdinViewHolder$bind$5", "com_ss_android_ugc_aweme_discover_mixfeed_viewholder_SearchCarBrandAladdinViewHolder$bind$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
                C0YA8 c0ya8S23 = searchCarBrandAladdinViewHolder.s2();
                ItemMobParam itemMobParam = searchCarBrandAladdinViewHolder.LJJJIL();
                c0ya8S23.getClass();
                Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
                SearchResultShowMobEvent searchResultShowMobEventLIZJ = C862750XmA.LIZJ(itemMobParam);
                searchResultShowMobEventLIZJ.LJZ("vehicle_brand");
                searchResultShowMobEventLIZJ.LJJLIIJ(c0ya8S23.b);
                searchResultShowMobEventLIZJ.post();
                if (FixBindCardNonPlayErrorExperiment.LIZ()) {
                    RecyclerView.ViewHolder holder2 = getHolder();
                    if ((holder2 instanceof AbsSearchViewHolder) && (absSearchViewHolder = (AbsSearchViewHolder) holder2) != null) {
                        absSearchViewHolder.h2(this.j);
                    }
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
                int i = SearchCarBrandAladdinViewHolder.n;
                ViewGroup parent2 = this.z;
                Intrinsics.checkNotNullParameter(parent2, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent2.getContext()), R.layout.__res_0x7f0d3070, parent2, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new SearchCarBrandAladdinViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, false);
            }
        };
    }
}
