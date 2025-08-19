package com.ss.android.ugc.aweme.bigcard.component;

import X.AbstractC1676830td0;
import X.C786302vS;
import X.InterfaceC1659530tB6;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.hunter.base.HunterContainerView;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.bigcard.component.IRecUserBigCardComponentFactory;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardTemplateManager;
import com.ss.android.ugc.aweme.feed.alien_card.template.BusinessIdModel;
import com.ss.android.ugc.aweme.feed.alien_card.template.component.IAlienCardComponentFactory;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class RecUserBigCardComponentGroupFactory implements IAlienCardComponentFactory {
    public static RecUserBigCardComponentGroupFactory LIZJ() {
        return new RecUserBigCardComponentGroupFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.component.IAlienCardComponentFactory
    public final ComponentCreateType createType() {
        return ComponentCreateType.BOOT_START;
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.component.IAlienCardComponentFactory
    public final BusinessIdModel getBusinessId() {
        if (C786302vS.LIZ()) {
            return BusinessIdModel.RECOMMEND_USER_BIG_CARD_V2;
        }
        return BusinessIdModel.RECOMMEND_USER_BIG_CARD;
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.component.IAlienCardComponentFactory
    public final AbstractC1676830td0 LIZIZ(final InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new AbstractC1676830td0(context) { // from class: X.0td1
            public static final /* synthetic */ int d = 0;
            public final InterfaceC1659530tB6 b;
            public final Set<InterfaceC1676850td2> c;

            @Override // X.AbstractC1676830td0
            public void onCurrentPageDataChange() {
                super.onCurrentPageDataChange();
                Iterator<InterfaceC1676850td2> it = this.c.iterator();
                while (it.hasNext()) {
                    it.next().LJIIIZ();
                }
            }

            @Override // X.AbstractC1676830td0
            public void onDestroy() {
                super.onDestroy();
                Iterator<InterfaceC1676850td2> it = this.c.iterator();
                while (it.hasNext()) {
                    it.next().onDestroy();
                }
            }

            @Override // X.AbstractC1676830td0
            public void onDestroyView() {
                super.onDestroyView();
                Iterator<InterfaceC1676850td2> it = this.c.iterator();
                while (it.hasNext()) {
                    it.next().onDestroyView();
                }
            }

            @Override // X.AbstractC1676830td0
            public void onDetach() {
                super.onDetach();
                Iterator<InterfaceC1676850td2> it = this.c.iterator();
                while (it.hasNext()) {
                    it.next().onDetach();
                }
            }

            @Override // X.AbstractC1676830td0
            public void onPause() {
                super.onPause();
                Iterator<InterfaceC1676850td2> it = this.c.iterator();
                while (it.hasNext()) {
                    it.next().onPause();
                }
            }

            @Override // X.AbstractC1676830td0
            public void onResume() {
                super.onResume();
                Iterator<InterfaceC1676850td2> it = this.c.iterator();
                while (it.hasNext()) {
                    it.next().onResume();
                }
            }

            @Override // X.AbstractC1676830td0
            public void onStart() {
                super.onStart();
                Iterator<InterfaceC1676850td2> it = this.c.iterator();
                while (it.hasNext()) {
                    it.next().onStart();
                }
            }

            @Override // X.AbstractC1676830td0
            public void onStop() {
                super.onStop();
                Iterator<InterfaceC1676850td2> it = this.c.iterator();
                while (it.hasNext()) {
                    it.next().onStop();
                }
            }

            {
                Intrinsics.checkNotNullParameter(context, "feedContext");
                this.b = context;
                this.c = new LinkedHashSet();
            }

            @Override // X.AbstractC1676830td0
            public boolean filterCardOnRecommendRefresh(Aweme aweme) {
                Iterator<InterfaceC1676850td2> it = this.c.iterator();
                while (it.hasNext()) {
                    if (it.next().LJIJJ(aweme)) {
                        return true;
                    }
                }
                return false;
            }

            @Override // X.AbstractC1676830td0
            public void handlePauseP(C1690660tzJ params) {
                Intrinsics.checkNotNullParameter(params, "params");
                super.handlePauseP(params);
                Iterator<InterfaceC1676850td2> it = this.c.iterator();
                while (it.hasNext()) {
                    it.next().handlePauseP(params);
                }
            }

            @Override // X.AbstractC1676830td0
            public void handleResumeP(C1690660tzJ params) {
                Intrinsics.checkNotNullParameter(params, "params");
                super.handleResumeP(params);
                Iterator<InterfaceC1676850td2> it = this.c.iterator();
                while (it.hasNext()) {
                    it.next().handleResumeP(params);
                }
            }

            @Override // X.AbstractC1676830td0
            public void onActivityCreated(Bundle bundle) {
                super.onActivityCreated(bundle);
                Iterator<InterfaceC1676850td2> it = this.c.iterator();
                while (it.hasNext()) {
                    it.next().onActivityCreated();
                }
            }

            @Override // X.AbstractC1676830td0
            public void onAppEnterBackground(boolean z) {
                super.onAppEnterBackground(z);
                Iterator<InterfaceC1676850td2> it = this.c.iterator();
                while (it.hasNext()) {
                    it.next().onAppEnterBackground();
                }
            }

            @Override // X.AbstractC1676830td0
            public void onCardAccept(C1675320taZ cardInfo) {
                Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
                super.onCardAccept(cardInfo);
                Iterator<InterfaceC1676850td2> it = this.c.iterator();
                while (it.hasNext()) {
                    it.next().LJIIL(cardInfo);
                }
            }

            @Override // X.AbstractC1676830td0
            public void onCardControl(C1675320taZ cardInfo) {
                Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
                super.onCardControl(cardInfo);
                Iterator<InterfaceC1676850td2> it = this.c.iterator();
                while (it.hasNext()) {
                    it.next().LJIILJJIL(cardInfo);
                }
            }

            @Override // X.AbstractC1676830td0
            public void onCardDelete(C1675320taZ cardInfo) {
                Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
                super.onCardDelete(cardInfo);
                Iterator<InterfaceC1676850td2> it = this.c.iterator();
                while (it.hasNext()) {
                    it.next().LJIILLIIL(cardInfo);
                }
            }

            @Override // X.AbstractC1676830td0
            public void onCardInsert(C1675320taZ cardInfo) {
                Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
                super.onCardInsert(cardInfo);
                Iterator<InterfaceC1676850td2> it = this.c.iterator();
                while (it.hasNext()) {
                    it.next().LJIIJJI(cardInfo);
                }
            }

            @Override // X.AbstractC1676830td0
            public void onCardShow(C1675320taZ cardInfo) {
                Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
                super.onCardShow(cardInfo);
                Iterator<InterfaceC1676850td2> it = this.c.iterator();
                while (it.hasNext()) {
                    it.next().LJIIZILJ(cardInfo);
                }
            }

            @Override // X.AbstractC1676830td0
            public void onCreate(Bundle bundle) {
                super.onCreate(bundle);
                Iterator<InterfaceC1676850td2> it = this.c.iterator();
                while (it.hasNext()) {
                    it.next().onCreate();
                }
            }

            @Override // X.AbstractC1676830td0
            public void onPageScrollStateChanged(int i) {
                super.onPageScrollStateChanged(i);
                Iterator<InterfaceC1676850td2> it = this.c.iterator();
                while (it.hasNext()) {
                    it.next().LIZ();
                }
            }

            @Override // X.AbstractC1676830td0
            public void onPageSelected(int i) {
                super.onPageSelected(i);
                Iterator<InterfaceC1676850td2> it = this.c.iterator();
                while (it.hasNext()) {
                    it.next().onPageSelected();
                }
            }

            @Override // X.AbstractC1676830td0
            public void onPageStartToSettle(int i) {
                super.onPageStartToSettle(i);
                Iterator<InterfaceC1676850td2> it = this.c.iterator();
                while (it.hasNext()) {
                    it.next().LJIILIIL();
                }
            }

            @Override // X.AbstractC1676830td0
            public void onRecommendRefreshResult(C1023090cca refreshInfo) {
                Intrinsics.checkNotNullParameter(refreshInfo, "refreshInfo");
                super.onRecommendRefreshResult(refreshInfo);
                Iterator<InterfaceC1676850td2> it = this.c.iterator();
                while (it.hasNext()) {
                    it.next().LJIJI(refreshInfo);
                }
            }

            @Override // X.AbstractC1676830td0
            public void onRefreshResult(List<? extends Aweme> list) {
                Intrinsics.checkNotNullParameter(list, "list");
                super.onRefreshResult(list);
                Iterator<InterfaceC1676850td2> it = this.c.iterator();
                while (it.hasNext()) {
                    it.next().onRefreshResult(list);
                }
            }

            @Override // X.AbstractC1676830td0
            public void handleLoadMore(List<? extends Aweme> list, boolean z) {
                Intrinsics.checkNotNullParameter(list, "list");
                super.handleLoadMore(list, z);
                Iterator<InterfaceC1676850td2> it = this.c.iterator();
                while (it.hasNext()) {
                    it.next().LJIIJ(list);
                }
            }

            @Override // X.AbstractC1676830td0
            public void handleRefreshResult(List<? extends Aweme> list, boolean z) {
                Intrinsics.checkNotNullParameter(list, "list");
                super.handleRefreshResult(list, z);
                Iterator<InterfaceC1676850td2> it = this.c.iterator();
                while (it.hasNext()) {
                    it.next().LIZIZ(list);
                }
            }

            @Override // X.AbstractC1676830td0
            public void invokeViewHolderSelected(IFeedViewHolder feedViewHolder, int i) {
                Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
                super.invokeViewHolderSelected(feedViewHolder, i);
                Iterator<InterfaceC1676850td2> it = this.c.iterator();
                while (it.hasNext()) {
                    it.next().LJIJ(feedViewHolder);
                }
            }

            @Override // X.AbstractC1676830td0, X.InterfaceC1676910td8
            public void onPreCreateJsBroadCastEvent(String str, JSONObject jSONObject) {
                super.onPreCreateJsBroadCastEvent(str, jSONObject);
                Iterator<InterfaceC1676850td2> it = this.c.iterator();
                while (it.hasNext()) {
                    it.next().onPreCreateJsBroadCastEvent(str, jSONObject);
                }
            }

            @Override // X.AbstractC1676830td0
            public void onPreCreateView(HunterContainerView hunterContainerView, Aweme aweme) {
                super.onPreCreateView(hunterContainerView, aweme);
                Iterator<InterfaceC1676850td2> it = this.c.iterator();
                while (it.hasNext()) {
                    it.next().LJIILL();
                }
            }

            @Override // X.AbstractC1676830td0
            public void onViewCreated(View view, Bundle bundle) {
                super.onViewCreated(view, bundle);
                Iterator<InterfaceC1676850td2> it = this.c.iterator();
                while (it.hasNext()) {
                    it.next().onViewCreated();
                }
            }

            @Override // X.AbstractC1676830td0
            public void onAttach(Activity activity, Fragment fragment) {
                super.onAttach(activity, fragment);
                ServiceManager.get();
                Set setCom_ss_android_ugc_aweme_bigcard_component_IRecUserBigCardComponentFactory = MonsterSingleTon.com_ss_android_ugc_aweme_bigcard_component_IRecUserBigCardComponentFactory(false);
                if (setCom_ss_android_ugc_aweme_bigcard_component_IRecUserBigCardComponentFactory != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : setCom_ss_android_ugc_aweme_bigcard_component_IRecUserBigCardComponentFactory) {
                        if (((IRecUserBigCardComponentFactory) obj).LIZ(this.b.getFeedParamP())) {
                            arrayList.add(obj);
                        }
                    }
                    Set<InterfaceC1676850td2> set = this.c;
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        set.add(((IRecUserBigCardComponentFactory) it.next()).LIZIZ(this.b));
                    }
                }
                Iterator<InterfaceC1676850td2> it2 = this.c.iterator();
                while (it2.hasNext()) {
                    it2.next().onAttach();
                }
            }

            @Override // X.AbstractC1676830td0
            public void onPageScrolled(int i, float f, int i2) {
                super.onPageScrolled(i, f, i2);
                Iterator<InterfaceC1676850td2> it = this.c.iterator();
                while (it.hasNext()) {
                    it.next().onPageScrolled();
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.component.IAlienCardComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        AlienCardTemplateManager.LIZ.getClass();
        if (!AlienCardTemplateManager.LJIL(feedParam) && !Intrinsics.areEqual(feedParam.getEventType(), "homepage_familiar")) {
            return false;
        }
        return true;
    }
}
