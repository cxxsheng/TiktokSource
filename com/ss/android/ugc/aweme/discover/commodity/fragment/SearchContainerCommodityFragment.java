package com.ss.android.ugc.aweme.discover.commodity.fragment;

import X.AbstractC1175210gZw;
import X.C0ZIW;
import X.C1163990gHq;
import X.C1170360gS7;
import X.C1170460gSH;
import X.C1171604bP;
import X.C1175300ga5;
import X.C1175700gaj;
import X.C1175720gal;
import X.C1175810gau;
import X.C1176270gbe;
import X.C1178580gfN;
import X.C1181120gjT;
import X.C1185950grG;
import X.C1185960grH;
import X.C1972707hK;
import X.C641502Vm;
import X.C641702Vo;
import X.C895610Yy4;
import X.InterfaceC897950Z4k;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.view.ViewGroupKt;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.commodity.absettings.ECSearchTabFilterExperimrnt;
import com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityCoinTaskBannerResponse;
import com.ss.android.ugc.aweme.discover.commodity.util.ICommodityTabScrollListener;
import com.ss.android.ugc.aweme.discover.commodity.view.CommodityNoneScrollViewPager;
import com.ss.android.ugc.aweme.discover.tabguide.TabGuideHelper;
import com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment;
import com.ss.android.ugc.aweme.discover.ui.visionsearch.SearchFilterViewHelper;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.legou.biz.api.goldbooster.ILegouGoldBoosterBizService;
import com.ss.android.ugc.aweme.o.oseekbar.util.ExtKt;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.search.mob.CoinActivityFinishMobEvent;
import com.ss.android.ugc.aweme.search.mob.EcomSearchTabSwitchMobEvent;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.RepairTabCreationMonitorEvent;
import com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam;
import com.ss.android.ugc.aweme.search.mob.TrendingShowMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.tabguide.model.GuideIconInfo;
import com.ss.android.ugc.aweme.search.tabguide.model.IconInfo;
import com.ss.android.ugc.aweme.settings.SearchCommodityTabRequestRollBackSettings;
import com.ss.android.ugc.aweme.settings.SearchTabIndexRollbackSwitchSettings;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class SearchContainerCommodityFragment extends C1175810gau {
    public C1175300ga5 g1;
    public C1175700gaj p1;
    public ViewGroup u1;

    @Override // X.C1175810gau, com.ss.android.ugc.aweme.search.swipeback.SearchSwipeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/discover/commodity/fragment/SearchContainerCommodityFragment";
    }

    @Override // X.C1175810gau, com.ss.android.ugc.aweme.search.swipeback.SearchSwipeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SearchContainerCommodityFragment";
    }

    @Override // X.C1175810gau
    public final void uW(boolean z) {
    }

    @Override // X.C1175810gau
    public final Boolean HV() {
        return Boolean.TRUE;
    }

    @Override // X.C1175810gau
    public final void XV() {
        C1175300ga5 c1175300ga5;
        if (C0ZIW.LIZ(getContext()) && (c1175300ga5 = this.g1) != null) {
            ICommodityTabScrollListener.DefaultImpls.resetTabLayout$default(c1175300ga5, null, 1, null);
        }
    }

    @Override // X.C1175810gau
    public final void EV() {
        Integer numValueOf;
        DmtTabLayout dmtTabLayout;
        Context context = getContext();
        if (context != null && (numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f06189f))) != null && (dmtTabLayout = this.f2986m) != null) {
            dmtTabLayout.setSelectedTabIndicatorColor(numValueOf.intValue());
        }
        DmtTabLayout dmtTabLayout2 = this.f2986m;
        if (dmtTabLayout2 != null) {
            dmtTabLayout2.setSelectedTabIndicatorRadius(UnitUtils.dp2px(1.0d));
        }
        DmtTabLayout dmtTabLayout3 = this.f2986m;
        if (dmtTabLayout3 != null) {
            dmtTabLayout3.setSelectedTabIndicatorWidth(UnitUtils.dp2px(18.0d));
        }
    }

    @Override // X.C1175810gau
    public final void FV() {
        super.FV();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.I.d.removeObservers(activity);
            this.I.d.observe(activity, new C1171604bP(new ALambdaS910S0100000_26(this, 30)));
        }
    }

    @Override // X.C1175810gau
    public final void ZV() {
        boolean z;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        C1175300ga5 c1175300ga5 = this.g1;
        if (c1175300ga5 != null) {
            View view = c1175300ga5.LIZIZ;
            int measuredHeight = 0;
            if (view != null && view.getMeasuredHeight() != 0) {
                ViewGroup viewGroup = c1175300ga5.LIZ;
                if (viewGroup != null && viewGroup.getVisibility() == 8) {
                    z = true;
                } else {
                    z = false;
                }
                Integer numValueOf = null;
                if (z) {
                    ViewGroup viewGroup2 = c1175300ga5.LIZJ;
                    if (viewGroup2 != null) {
                        layoutParams2 = viewGroup2.getLayoutParams();
                        if (layoutParams2 != null) {
                            View view2 = c1175300ga5.LIZIZ;
                            if (view2 != null) {
                                measuredHeight = view2.getMeasuredHeight();
                            }
                            layoutParams2.height = measuredHeight + c1175300ga5.LJ;
                        }
                    } else {
                        layoutParams2 = null;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("resetViewpagerHeight tabLayoutContainer不可见 ");
                    if (layoutParams2 != null) {
                        numValueOf = Integer.valueOf(layoutParams2.height);
                    }
                    sb.append(numValueOf);
                    StringBuilderCache.release(sb);
                    ViewGroup viewGroup3 = c1175300ga5.LIZJ;
                    if (viewGroup3 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup3, layoutParams2);
                        return;
                    }
                    return;
                }
                ViewGroup viewGroup4 = c1175300ga5.LIZJ;
                if (viewGroup4 != null) {
                    layoutParams = viewGroup4.getLayoutParams();
                    if (layoutParams != null) {
                        View view3 = c1175300ga5.LIZIZ;
                        if (view3 != null) {
                            measuredHeight = view3.getMeasuredHeight();
                        }
                        layoutParams.height = (measuredHeight - c1175300ga5.LIZLLL) + c1175300ga5.LJ;
                    }
                } else {
                    layoutParams = null;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("resetViewpagerHeight tabLayoutContainer可见 ");
                if (layoutParams != null) {
                    numValueOf = Integer.valueOf(layoutParams.height);
                }
                sb2.append(numValueOf);
                StringBuilderCache.release(sb2);
                ViewGroup viewGroup5 = c1175300ga5.LIZJ;
                if (viewGroup5 == null) {
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup5, layoutParams);
            }
        }
    }

    @Override // X.C1175810gau
    public final void eW(Boolean bool) {
        CommodityNoneScrollViewPager commodityNoneScrollViewPager;
        if (ECSearchTabFilterExperimrnt.LIZ() == 1 && Intrinsics.areEqual(bool, Boolean.TRUE)) {
            ViewPager viewPager = this.f;
            if ((viewPager instanceof CommodityNoneScrollViewPager) && (commodityNoneScrollViewPager = (CommodityNoneScrollViewPager) viewPager) != null) {
                commodityNoneScrollViewPager.setScroll(false);
            }
        }
    }

    @Override // X.C1175810gau
    public final void hW(GuideIconInfo guideIconInfo) {
        if (guideIconInfo != null && guideIconInfo.getIconList() != null) {
            List<IconInfo> iconList = guideIconInfo.getIconList();
            Intrinsics.checkNotNull(iconList);
            for (IconInfo iconInfo : iconList) {
                iconInfo.setFromCommodityCenter(true);
                jW(iconInfo);
            }
        }
    }

    public final String vW(String str) {
        SearchEnterParam searchEnterParam;
        String enterSearchFrom;
        if (Intrinsics.areEqual(str, "shop")) {
            return "search_order_center_tab_shop";
        }
        if (Intrinsics.areEqual(str, "ecom_live")) {
            return "search_order_center_tab_live";
        }
        SearchResultParam searchResultParam = this.d;
        if (searchResultParam != null && (searchEnterParam = searchResultParam.getSearchEnterParam()) != null && (enterSearchFrom = searchEnterParam.getEnterSearchFrom()) != null) {
            return enterSearchFrom;
        }
        return "";
    }

    @Override // X.C1175810gau
    public final void rW(boolean z) {
        C1185950grG c1185950grG;
        List<C1175720gal> listLIZIZ;
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        TextView textView;
        String strLIZ;
        Map<String, C1185960grH> mapLJFF;
        C1185960grH c1185960grH;
        Map<String, C1185960grH> mapLJFF2;
        C1185960grH c1185960grH2;
        ViewGroup viewGroup;
        C1175700gaj c1175700gaj = this.p1;
        if (c1175700gaj != null) {
            FrameLayout frameLayout = c1175700gaj.LIZIZ;
            if ((frameLayout != null && frameLayout.getVisibility() == 8) || (c1185950grG = c1175700gaj.LJFF) == null || (listLIZIZ = c1185950grG.LIZIZ()) == null) {
                return;
            }
            int i = 0;
            for (Object obj : listLIZIZ) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C1175720gal c1175720gal = (C1175720gal) obj;
                if (Intrinsics.areEqual(c1175720gal.LIZIZ(), "text") || Intrinsics.areEqual(c1175720gal.LIZIZ(), "countdown")) {
                    FrameLayout frameLayout2 = c1175700gaj.LIZIZ;
                    String strLIZIZ = null;
                    if (frameLayout2 != null) {
                        view = (View) CollectionsKt___CollectionsKt.first(new C641702Vo(frameLayout2));
                    } else {
                        view = null;
                    }
                    if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
                    }
                    if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof DmtTextView) && (textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
                        C1185950grG c1185950grG2 = c1175700gaj.LJFF;
                        if (c1185950grG2 != null && (mapLJFF2 = c1185950grG2.LJFF()) != null && (c1185960grH2 = mapLJFF2.get(c1175720gal.LIZ())) != null) {
                            strLIZ = c1185960grH2.LIZ();
                        } else {
                            strLIZ = null;
                        }
                        C1185950grG c1185950grG3 = c1175700gaj.LJFF;
                        if (c1185950grG3 != null && (mapLJFF = c1185950grG3.LJFF()) != null && (c1185960grH = mapLJFF.get(c1175720gal.LIZ())) != null) {
                            strLIZIZ = c1185960grH.LIZIZ();
                        }
                        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.__res_0x7f0617a8);
                        if ((strLIZ != null && strLIZ.length() != 0) || (strLIZIZ != null && strLIZIZ.length() != 0)) {
                            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = z ? C1175700gaj.LIZ(strLIZIZ, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2) : C1175700gaj.LIZ(strLIZ, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                        }
                        textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                    }
                }
                i = i2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d5  */
    @org.greenrobot.eventbus.Subscribe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void switchEcomTabEvent(X.C1175710gak r15) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.commodity.fragment.SearchContainerCommodityFragment.switchEcomTabEvent(X.0gak):void");
    }

    @Override // X.C1175810gau
    public final void pW(int i, boolean z) {
        CountDownTimer countDownTimer;
        CountDownTimer countDownTimer2;
        DmtTextView dmtTextView;
        C1175700gaj c1175700gaj = this.p1;
        if (c1175700gaj != null) {
            Boolean boolValueOf = Boolean.valueOf(z);
            if (i == 0) {
                CountDownTimer countDownTimer3 = c1175700gaj.LIZJ;
                if (countDownTimer3 != null && countDownTimer3.isRunning()) {
                    View view = c1175700gaj.LJ;
                    CharSequence text = null;
                    if ((view instanceof DmtTextView) && (dmtTextView = (DmtTextView) view) != null) {
                        text = dmtTextView.getText();
                    }
                    if (!Intrinsics.areEqual(text, "0") && (countDownTimer2 = c1175700gaj.LIZJ) != null) {
                        countDownTimer2.pause();
                        return;
                    }
                    return;
                }
                return;
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
                return;
            }
            CountDownTimer countDownTimer4 = c1175700gaj.LIZJ;
            if (countDownTimer4 != null && !countDownTimer4.isRunning()) {
                CountDownTimer countDownTimer5 = c1175700gaj.LIZJ;
                if (countDownTimer5 == null) {
                    return;
                }
                countDownTimer5.start();
                return;
            }
            CountDownTimer countDownTimer6 = c1175700gaj.LIZJ;
            if (countDownTimer6 == null || !countDownTimer6.isPaused() || (countDownTimer = c1175700gaj.LIZJ) == null) {
                return;
            }
            countDownTimer.resume();
        }
    }

    /* JADX WARN: Type inference failed for: r0v21, types: [T, kotlin.Unit] */
    @Override // X.C1175810gau, com.ss.android.ugc.aweme.search.swipeback.SearchSwipeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        ViewGroup viewGroup;
        String enterSearchFrom;
        String searchFrom;
        ILegouGoldBoosterBizService iLegouGoldBoosterBizService;
        SearchEnterParam searchEnterParam;
        CommodityNoneScrollViewPager commodityNoneScrollViewPager;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.u1 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bvq);
        String searchFrom2 = null;
        if (C0ZIW.LIZ(getContext())) {
            this.g1 = new C1175300ga5((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zuy), this.u1, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4t1_res_0x7f0ac7d0));
            ((C895610Yy4) ViewModelProviders.of(requireActivity()).get(C895610Yy4.class)).a = this.g1;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4t1_res_0x7f0ac7d0);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof CommodityNoneScrollViewPager) && (commodityNoneScrollViewPager = (CommodityNoneScrollViewPager) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
                commodityNoneScrollViewPager.setScroll(true);
            }
        }
        ViewParent parent = view.getParent();
        if ((parent instanceof FrameLayout) && parent != null) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Unit.INSTANCE;
            }
            callScope.getCallResult();
        }
        ViewParent parent2 = view.getParent();
        if ((parent2 instanceof FrameLayout) && (viewGroup = (ViewGroup) parent2) != null) {
            SearchResultParam searchResultParam = this.d;
            if (searchResultParam != null && (searchEnterParam = searchResultParam.getSearchEnterParam()) != null) {
                enterSearchFrom = searchEnterParam.getEnterSearchFrom();
            } else {
                enterSearchFrom = null;
            }
            if (Intrinsics.areEqual("search_task_legou_task_page", enterSearchFrom)) {
                SearchResultParam searchResultParam2 = this.d;
                if (searchResultParam2 != null) {
                    searchFrom = searchResultParam2.getSearchFrom();
                } else {
                    searchFrom = null;
                }
                if (!Intrinsics.areEqual("related_search_keywords", searchFrom)) {
                    SearchResultParam searchResultParam3 = this.d;
                    if (searchResultParam3 != null) {
                        searchFrom2 = searchResultParam3.getSearchFrom();
                    }
                    if (!Intrinsics.areEqual("related_search", searchFrom2) && (iLegouGoldBoosterBizService = ILegouGoldBoosterBizService.Companion.get()) != null) {
                        iLegouGoldBoosterBizService.initGoldCoinSearchPendant(getActivity(), viewGroup);
                    }
                }
            }
        }
    }

    @Override // X.C1175810gau
    public final void VV(boolean z, boolean z2) throws JSONException, Resources.NotFoundException {
        ViewPager viewPager;
        TabFeedModel tabFeedModelZk1;
        boolean z3;
        DmtTabLayout dmtTabLayout;
        String str;
        String targetTabName;
        SearchEnterParam searchEnterParam;
        if (SearchTabIndexRollbackSwitchSettings.isRepairTabCreationSwitchOpen()) {
            if (this.g != null && this.f2986m != null && (viewPager = this.f) != null) {
                int currentItem = viewPager.getCurrentItem();
                TabFeedModel tabFeedModel = this.j.d;
                FragmentActivity activity = getActivity();
                String str2 = null;
                if (activity != null) {
                    tabFeedModelZk1 = C1163990gHq.LIZ(activity).Zk1(cF());
                } else {
                    tabFeedModelZk1 = null;
                }
                if (z && tabFeedModel != null && tabFeedModelZk1 != null && !TextUtils.equals(tabFeedModel.getTabType(), tabFeedModelZk1.getTabType())) {
                    FragmentActivity activity2 = getActivity();
                    if (activity2 != null) {
                        currentItem = C1163990gHq.LIZ(activity2).bl1(tabFeedModel);
                    }
                    if (this.g instanceof AbstractC1175210gZw) {
                        RepairTabCreationMonitorEvent repairTabCreationMonitorEvent = new RepairTabCreationMonitorEvent();
                        repairTabCreationMonitorEvent.LJJI("target_tab", tabFeedModel.tabType);
                        repairTabCreationMonitorEvent.LJJI("error_tab", tabFeedModelZk1.tabType);
                        repairTabCreationMonitorEvent.LJJI("is_saas", "0");
                        repairTabCreationMonitorEvent.post();
                        C1170460gSH c1170460gSH = this.g;
                        boolean z4 = c1170460gSH instanceof AbstractC1175210gZw;
                        if (z4) {
                            if (c1170460gSH != null) {
                                c1170460gSH.c = currentItem;
                            }
                            if (z4 && c1170460gSH != null) {
                                c1170460gSH.d = Boolean.TRUE;
                            }
                        }
                    }
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (SearchCommodityTabRequestRollBackSettings.INSTANCE.getChangeConfig() && z3 && this.f2984X.booleanValue() && currentItem >= 0 && z2) {
                    if (tabFeedModel != null) {
                        str = tabFeedModel.tabType;
                    } else {
                        str = null;
                    }
                    SearchResultParam searchResultParam = this.d;
                    if (searchResultParam != null && (searchEnterParam = searchResultParam.getSearchEnterParam()) != null) {
                        targetTabName = searchEnterParam.getTargetTabName();
                    } else {
                        targetTabName = null;
                    }
                    if (TextUtils.equals(str, targetTabName)) {
                        InterfaceC897950Z4k interfaceC897950Z4k = (InterfaceC897950Z4k) this.g.LJJII(cF());
                        if (interfaceC897950Z4k != null) {
                            interfaceC897950Z4k.ik();
                        }
                        RepairTabCreationMonitorEvent repairTabCreationMonitorEvent2 = new RepairTabCreationMonitorEvent();
                        if (tabFeedModel != null) {
                            str2 = tabFeedModel.tabType;
                        }
                        repairTabCreationMonitorEvent2.LJJI("first_landing_index_inconsistent", str2);
                        repairTabCreationMonitorEvent2.post();
                    }
                }
                this.g.notifyDataSetChanged();
                if (z3) {
                    aW(currentItem, false);
                    RepairTabCreationMonitorEvent repairTabCreationMonitorEvent3 = new RepairTabCreationMonitorEvent();
                    repairTabCreationMonitorEvent3.LJJI("client_jump_target_tab", ProfileManager.VERSION);
                    repairTabCreationMonitorEvent3.post();
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    FragmentActivity activity3 = getActivity();
                    if (activity3 != null) {
                        jSONObject.put("count", C1163990gHq.LIZ(activity3).cl1().LIZJ());
                    } else {
                        jSONObject.put("count", C1170360gS7.LIZJ().size());
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.fra.sea352", "reftablayfocom16", "org/json/JSONException", ProfileManager.VERSION);
                    C1181120gjT.LIZLLL("SearchLog", "get TabFeedList failed");
                }
                TrackerAttributionWrapper.appLogNewUtilsOnEventV3("search_tab_show", jSONObject, "com.ss.android.ugc.aweme.discover.commodity.fragment.SearchContainerCommodityFragment", "com.ss.android.ugc.aweme.discover.commodity.fragment.SearchContainerCommodityFragment", "refreshTabLayoutForCommodity", "(ZZ)V", "0");
                SearchFilterViewHelper searchFilterViewHelper = this.G;
                if (searchFilterViewHelper != null) {
                    ((LayoutTransition) searchFilterViewHelper.LJIIZILJ.getValue()).setDuration(0L);
                    this.G.getClass();
                }
                this.G.LJIIL();
                ViewPager viewPager2 = this.f;
                if (viewPager2 != null) {
                    C1176270gbe.LJIIL = viewPager2.getCurrentItem();
                }
                FragmentActivity activity4 = getActivity();
                if (activity4 != null && (dmtTabLayout = this.f2986m) != null) {
                    Set<Integer> set = TabGuideHelper.LIZ;
                    TabGuideHelper.LJIIIIZZ(activity4, dmtTabLayout);
                    return;
                }
                return;
            }
            return;
        }
        super.VV(z, z2);
    }

    @Override // X.C1175810gau, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3004, viewGroup, false);
    }

    @Override // X.C1175810gau
    public final void sW(int i, SearchCommodityCoinTaskBannerResponse searchCommodityCoinTaskBannerResponse, SearchCommodityCoinTaskBannerResponse searchCommodityCoinTaskBannerResponse2) {
        String strLJJLL;
        Object obj;
        String str;
        final String imprId;
        View view;
        View view2;
        Integer numLJ;
        ViewGroup viewGroup;
        Sequence<View> children;
        View next;
        String toast;
        FrameLayout frameLayout;
        if (getContext() == null) {
            return;
        }
        String imprId2 = null;
        if (this.p1 == null) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            View view3 = getView();
            if (view3 != null) {
                frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.cbb);
            } else {
                frameLayout = null;
            }
            this.p1 = new C1175700gaj(contextRequireContext, frameLayout);
        }
        final C1175700gaj c1175700gaj = this.p1;
        if (c1175700gaj != null) {
            c1175700gaj.LJI = new ALambdaS857S0100000_26(this, 64);
            if (i != 2) {
                if (i == 4 && searchCommodityCoinTaskBannerResponse2 != null && (toast = searchCommodityCoinTaskBannerResponse2.getToast()) != null && toast.length() != 0) {
                    FrameLayout frameLayout2 = new FrameLayout(c1175700gaj.LIZ);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, new ViewGroup.LayoutParams(-2, -2));
                    final C1185950grG c1185950grGLJLI = searchCommodityCoinTaskBannerResponse2.LJLI();
                    final Context context = frameLayout2.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    LinearLayout linearLayout = new LinearLayout(c1185950grGLJLI, context) { // from class: X.0grE
                        public final C1185950grG a;
                        public final String b;

                        public final C1185950grG getData() {
                            return this.a;
                        }

                        @Override // android.view.View
                        public final boolean onTouchEvent(MotionEvent motionEvent) {
                            Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                            if (boolValueOf != null) {
                                boolean zBooleanValue = boolValueOf.booleanValue();
                                try {
                                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                        v2.LIZJ(zBooleanValue, motionEvent, this);
                                        return zBooleanValue;
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.v.com252", "com_ss_android_ugc_aweme_discover_commodity_view_CommodityBrowseGoldCoin_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                }
                                return zBooleanValue;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                        }

                        public static int LIZJ(String str2, int i2) {
                            if (str2 != null) {
                                try {
                                    if (str2.length() != 0) {
                                        i2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2);
                                        return i2;
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.v.com252", "gcol", "java/lang/Exception", ProfileManager.VERSION);
                                    CrashlyticsWrapper.log("CommodityBrowseGoldCoinLinearLayout", e.toString());
                                }
                            }
                            return i2;
                        }

                        @Override // android.widget.LinearLayout, android.view.View
                        public final void onMeasure(int i2, int i3) {
                            super.onMeasure(i2, i3);
                            int size = View.MeasureSpec.getSize(i2);
                            int size2 = View.MeasureSpec.getSize(i3);
                            int mode = View.MeasureSpec.getMode(i2);
                            int mode2 = View.MeasureSpec.getMode(i3);
                            measureChildren(i2, i3);
                            int childCount = getChildCount();
                            int measuredHeight = 0;
                            int iMax = 0;
                            for (int i4 = 0; i4 < childCount; i4++) {
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i4);
                                int measuredWidth = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth();
                                measuredHeight += viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight();
                                iMax = Math.max(iMax, measuredWidth);
                            }
                            if (mode2 == Integer.MIN_VALUE) {
                                if (mode == Integer.MIN_VALUE) {
                                    setMeasuredDimension(iMax, measuredHeight);
                                    return;
                                }
                            } else if (mode2 != Integer.MIN_VALUE) {
                                if (mode != Integer.MIN_VALUE) {
                                    return;
                                }
                                setMeasuredDimension(iMax, size2);
                                return;
                            }
                            setMeasuredDimension(size, measuredHeight);
                        }

                        public final DmtTextView LIZIZ(C1185960grH c1185960grH, Integer num) {
                            float fIntValue;
                            String strLIZ;
                            String string;
                            Typeface typefaceDefaultFromStyle;
                            int i2;
                            Integer numLIZJ;
                            DmtTextView dmtTextView = new DmtTextView(getContext());
                            if (c1185960grH != null && (numLIZJ = c1185960grH.LIZJ()) != null) {
                                fIntValue = numLIZJ.intValue();
                            } else {
                                fIntValue = 13.0f;
                            }
                            dmtTextView.setTextSize(fIntValue);
                            List<Integer> listLIZLLL = null;
                            if (c1185960grH != null) {
                                strLIZ = c1185960grH.LIZ();
                            } else {
                                strLIZ = null;
                            }
                            dmtTextView.setTextColor(LIZJ(strLIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView.getContext(), R.color.__res_0x7f0617a8)));
                            if (c1185960grH == null || (string = c1185960grH.LJ()) == null) {
                                if (num != null) {
                                    string = num.toString();
                                } else {
                                    string = null;
                                }
                            }
                            dmtTextView.setText(string);
                            dmtTextView.setMaxLines(1);
                            dmtTextView.setEllipsize(TextUtils.TruncateAt.END);
                            if (c1185960grH != null && Intrinsics.areEqual(c1185960grH.LJFF(), Boolean.TRUE)) {
                                typefaceDefaultFromStyle = Typeface.defaultFromStyle(1);
                            } else {
                                typefaceDefaultFromStyle = Typeface.defaultFromStyle(0);
                            }
                            dmtTextView.setTypeface(typefaceDefaultFromStyle);
                            dmtTextView.setGravity(17);
                            if (c1185960grH != null) {
                                listLIZLLL = c1185960grH.LIZLLL();
                            }
                            if (Intrinsics.areEqual(this.b, "banner")) {
                                i2 = -2;
                            } else {
                                i2 = -1;
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView, LIZ(i2, -2, listLIZLLL));
                            return dmtTextView;
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r5v2, types: [android.view.View, android.widget.ImageView, com.bytedance.lighten.loader.SmartImageView, com.facebook.drawee.view.SimpleDraweeView] */
                        /* JADX WARN: Type inference failed for: r9v0, types: [X.0grE, android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
                        {
                            String strLIZJ;
                            Integer numLJ2;
                            String strLIZ;
                            List<C1175720gal> listLIZIZ;
                            C1185960grH c1185960grH;
                            Integer numLJ3;
                            Map<String, C1185960grH> mapLJFF;
                            C1185950grG c1185950grG;
                            Map<String, C1185970grI> mapLIZLLL;
                            C1185970grI c1185970grI;
                            int iIntValue;
                            int iIntValue2;
                            DmtTextView dmtTextView;
                            C1185960grH c1185960grH2;
                            Map<String, C1185960grH> mapLJFF2;
                            String strLIZ2;
                            super(context, null);
                            Intrinsics.checkNotNullParameter(context, "context");
                            this.a = c1185950grGLJLI;
                            this.b = "banner";
                            if (c1185950grGLJLI != null) {
                                strLIZJ = c1185950grGLJLI.LIZJ();
                            } else {
                                strLIZJ = null;
                            }
                            setOrientation(!Intrinsics.areEqual(strLIZJ, "horizontal") ? 1 : 0);
                            setGravity(17);
                            if (c1185950grGLJLI != null) {
                                numLJ2 = c1185950grGLJLI.LJ();
                            } else {
                                numLJ2 = null;
                            }
                            if (numLJ2 == null) {
                                this.b = "toast";
                                GradientDrawable gradientDrawable = new GradientDrawable();
                                gradientDrawable.setCornerRadius(12.0f);
                                if (c1185950grGLJLI != null) {
                                    strLIZ2 = c1185950grGLJLI.LIZ();
                                } else {
                                    strLIZ2 = null;
                                }
                                gradientDrawable.setColor(LIZJ(strLIZ2, 0));
                                setBackground(gradientDrawable);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new LinearLayout.LayoutParams((int) C850710XIs.LIZIZ(123), (int) C850710XIs.LIZIZ(119)));
                                setPaddingRelative((int) C850710XIs.LIZIZ(16), 0, (int) C850710XIs.LIZIZ(16), 0);
                            } else {
                                this.b = "banner";
                                GradientDrawable gradientDrawable2 = new GradientDrawable();
                                if (c1185950grGLJLI != null) {
                                    strLIZ = c1185950grGLJLI.LIZ();
                                } else {
                                    strLIZ = null;
                                }
                                gradientDrawable2.setColor(LIZJ(strLIZ, 0));
                                setBackground(gradientDrawable2);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new LinearLayout.LayoutParams(-1, -1));
                            }
                            if (c1185950grGLJLI != null && (listLIZIZ = c1185950grGLJLI.LIZIZ()) != null) {
                                for (C1175720gal c1175720gal : listLIZIZ) {
                                    String strLIZIZ = c1175720gal.LIZIZ();
                                    if (strLIZIZ != null) {
                                        int iHashCode = strLIZIZ.hashCode();
                                        if (iHashCode != 3556653) {
                                            if (iHashCode != 100313435) {
                                                if (iHashCode == 1352226353 && strLIZIZ.equals("countdown")) {
                                                    C1185950grG c1185950grG2 = this.a;
                                                    if (c1185950grG2 != null && (mapLJFF = c1185950grG2.LJFF()) != null) {
                                                        c1185960grH = mapLJFF.get(c1175720gal.LIZ());
                                                    } else {
                                                        c1185960grH = null;
                                                    }
                                                    C1185950grG c1185950grG3 = this.a;
                                                    if (c1185950grG3 != null) {
                                                        numLJ3 = c1185950grG3.LJ();
                                                    } else {
                                                        numLJ3 = null;
                                                    }
                                                    DmtTextView dmtTextViewLIZIZ = LIZIZ(c1185960grH, numLJ3);
                                                    dmtTextViewLIZIZ.setTag(c1175720gal.LIZIZ());
                                                    dmtTextView = dmtTextViewLIZIZ;
                                                    addView(dmtTextView);
                                                }
                                            } else if (strLIZIZ.equals("image") && (c1185950grG = this.a) != null && (mapLIZLLL = c1185950grG.LIZLLL()) != null && (c1185970grI = mapLIZLLL.get(c1175720gal.LIZ())) != null && c1185970grI.LIZIZ() != null) {
                                                ?? smartImageView = new SmartImageView(getContext());
                                                smartImageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                                                setGravity(17);
                                                List<Integer> listLIZJ = c1185970grI.LIZJ();
                                                Integer numLIZLLL = c1185970grI.LIZLLL();
                                                if (numLIZLLL != null) {
                                                    iIntValue = numLIZLLL.intValue();
                                                } else {
                                                    iIntValue = 0;
                                                }
                                                int iLJ = ExtKt.LJ(iIntValue);
                                                Integer numLIZ = c1185970grI.LIZ();
                                                if (numLIZ != null) {
                                                    iIntValue2 = numLIZ.intValue();
                                                } else {
                                                    iIntValue2 = 0;
                                                }
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, LIZ(iLJ, ExtKt.LJ(iIntValue2), listLIZJ));
                                                smartImageView.setImageURI(c1185970grI.LIZIZ());
                                                smartImageView.setTag(c1175720gal.LIZ());
                                                dmtTextView = smartImageView;
                                                addView(dmtTextView);
                                            }
                                        } else if (strLIZIZ.equals("text")) {
                                            C1185950grG c1185950grG4 = this.a;
                                            if (c1185950grG4 != null && (mapLJFF2 = c1185950grG4.LJFF()) != null) {
                                                c1185960grH2 = mapLJFF2.get(c1175720gal.LIZ());
                                            } else {
                                                c1185960grH2 = null;
                                            }
                                            DmtTextView dmtTextViewLIZIZ2 = LIZIZ(c1185960grH2, null);
                                            dmtTextViewLIZIZ2.setTag(c1175720gal.LIZ());
                                            dmtTextView = dmtTextViewLIZIZ2;
                                            addView(dmtTextView);
                                        }
                                    }
                                }
                            }
                            invalidate();
                        }

                        public final LinearLayout.LayoutParams LIZ(int i2, int i3, List list) {
                            int iLIZIZ;
                            int iLIZIZ2;
                            if (list != null) {
                                iLIZIZ = (int) C850710XIs.LIZIZ(((Number) list.get(0)).intValue());
                            } else {
                                iLIZIZ = 0;
                            }
                            int i4 = 1;
                            if (list != null) {
                                iLIZIZ2 = (int) C850710XIs.LIZIZ(((Number) list.get(1)).intValue());
                            } else {
                                iLIZIZ2 = 0;
                            }
                            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i2, i3);
                            if (getOrientation() == 0) {
                                layoutParams.setMargins(iLIZIZ, 0, iLIZIZ2, 0);
                            } else {
                                layoutParams.setMargins(0, iLIZIZ, 0, iLIZIZ2);
                            }
                            if (!Intrinsics.areEqual(this.b, "toast")) {
                                i4 = 16;
                            }
                            layoutParams.gravity = i4;
                            return layoutParams;
                        }
                    };
                    linearLayout.setId(R.id.eji);
                    SceneContextHookUtil.setViewInvokePoint(linearLayout, "com.ss.android.ugc.aweme.discover.commodity.helper.CommodityBrowseGoldCoinHelper.createBanner()");
                    frameLayout2.addView(linearLayout);
                    Toast toast2 = new Toast(c1175700gaj.LIZ);
                    toast2.setGravity(17, 0, 0);
                    toast2.setDuration(0);
                    toast2.setView(frameLayout2);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(toast2);
                    return;
                }
                return;
            }
            FrameLayout frameLayout3 = c1175700gaj.LIZIZ;
            if (frameLayout3 != null) {
                frameLayout3.setVisibility(8);
            }
            FrameLayout frameLayout4 = c1175700gaj.LIZIZ;
            if (frameLayout4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout4);
            }
            if (searchCommodityCoinTaskBannerResponse == null || Intrinsics.areEqual(searchCommodityCoinTaskBannerResponse.LJJZZIII(), Boolean.FALSE) || (strLJJLL = searchCommodityCoinTaskBannerResponse.LJJLL()) == null || strLJJLL.length() == 0) {
                return;
            }
            c1175700gaj.LJFF = searchCommodityCoinTaskBannerResponse.LJJLJLI();
            Map<String, Object> mapLJJZZI = searchCommodityCoinTaskBannerResponse.LJJZZI();
            if (mapLJJZZI != null) {
                obj = mapLJJZZI.get("activity_id");
            } else {
                obj = null;
            }
            if (!(obj instanceof String) || (str = (String) obj) == null) {
                str = "";
            }
            c1175700gaj.LIZLLL = str;
            FrameLayout frameLayout5 = c1175700gaj.LIZIZ;
            if (frameLayout5 != null) {
                final C1185950grG c1185950grGLJJLJLI = searchCommodityCoinTaskBannerResponse.LJJLJLI();
                final Context context2 = c1175700gaj.LIZ;
                LinearLayout linearLayout2 = new LinearLayout(c1185950grGLJJLJLI, context2) { // from class: X.0grE
                    public final C1185950grG a;
                    public final String b;

                    public final C1185950grG getData() {
                        return this.a;
                    }

                    @Override // android.view.View
                    public final boolean onTouchEvent(MotionEvent motionEvent) {
                        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                        if (boolValueOf != null) {
                            boolean zBooleanValue = boolValueOf.booleanValue();
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    v2.LIZJ(zBooleanValue, motionEvent, this);
                                    return zBooleanValue;
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.v.com252", "com_ss_android_ugc_aweme_discover_commodity_view_CommodityBrowseGoldCoin_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }

                    public static int LIZJ(String str2, int i2) {
                        if (str2 != null) {
                            try {
                                if (str2.length() != 0) {
                                    i2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2);
                                    return i2;
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.v.com252", "gcol", "java/lang/Exception", ProfileManager.VERSION);
                                CrashlyticsWrapper.log("CommodityBrowseGoldCoinLinearLayout", e.toString());
                            }
                        }
                        return i2;
                    }

                    @Override // android.widget.LinearLayout, android.view.View
                    public final void onMeasure(int i2, int i3) {
                        super.onMeasure(i2, i3);
                        int size = View.MeasureSpec.getSize(i2);
                        int size2 = View.MeasureSpec.getSize(i3);
                        int mode = View.MeasureSpec.getMode(i2);
                        int mode2 = View.MeasureSpec.getMode(i3);
                        measureChildren(i2, i3);
                        int childCount = getChildCount();
                        int measuredHeight = 0;
                        int iMax = 0;
                        for (int i4 = 0; i4 < childCount; i4++) {
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i4);
                            int measuredWidth = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth();
                            measuredHeight += viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight();
                            iMax = Math.max(iMax, measuredWidth);
                        }
                        if (mode2 == Integer.MIN_VALUE) {
                            if (mode == Integer.MIN_VALUE) {
                                setMeasuredDimension(iMax, measuredHeight);
                                return;
                            }
                        } else if (mode2 != Integer.MIN_VALUE) {
                            if (mode != Integer.MIN_VALUE) {
                                return;
                            }
                            setMeasuredDimension(iMax, size2);
                            return;
                        }
                        setMeasuredDimension(size, measuredHeight);
                    }

                    public final DmtTextView LIZIZ(C1185960grH c1185960grH, Integer num) {
                        float fIntValue;
                        String strLIZ;
                        String string;
                        Typeface typefaceDefaultFromStyle;
                        int i2;
                        Integer numLIZJ;
                        DmtTextView dmtTextView = new DmtTextView(getContext());
                        if (c1185960grH != null && (numLIZJ = c1185960grH.LIZJ()) != null) {
                            fIntValue = numLIZJ.intValue();
                        } else {
                            fIntValue = 13.0f;
                        }
                        dmtTextView.setTextSize(fIntValue);
                        List<Integer> listLIZLLL = null;
                        if (c1185960grH != null) {
                            strLIZ = c1185960grH.LIZ();
                        } else {
                            strLIZ = null;
                        }
                        dmtTextView.setTextColor(LIZJ(strLIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView.getContext(), R.color.__res_0x7f0617a8)));
                        if (c1185960grH == null || (string = c1185960grH.LJ()) == null) {
                            if (num != null) {
                                string = num.toString();
                            } else {
                                string = null;
                            }
                        }
                        dmtTextView.setText(string);
                        dmtTextView.setMaxLines(1);
                        dmtTextView.setEllipsize(TextUtils.TruncateAt.END);
                        if (c1185960grH != null && Intrinsics.areEqual(c1185960grH.LJFF(), Boolean.TRUE)) {
                            typefaceDefaultFromStyle = Typeface.defaultFromStyle(1);
                        } else {
                            typefaceDefaultFromStyle = Typeface.defaultFromStyle(0);
                        }
                        dmtTextView.setTypeface(typefaceDefaultFromStyle);
                        dmtTextView.setGravity(17);
                        if (c1185960grH != null) {
                            listLIZLLL = c1185960grH.LIZLLL();
                        }
                        if (Intrinsics.areEqual(this.b, "banner")) {
                            i2 = -2;
                        } else {
                            i2 = -1;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView, LIZ(i2, -2, listLIZLLL));
                        return dmtTextView;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r5v2, types: [android.view.View, android.widget.ImageView, com.bytedance.lighten.loader.SmartImageView, com.facebook.drawee.view.SimpleDraweeView] */
                    /* JADX WARN: Type inference failed for: r9v0, types: [X.0grE, android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
                    {
                        String strLIZJ;
                        Integer numLJ2;
                        String strLIZ;
                        List<C1175720gal> listLIZIZ;
                        C1185960grH c1185960grH;
                        Integer numLJ3;
                        Map<String, C1185960grH> mapLJFF;
                        C1185950grG c1185950grG;
                        Map<String, C1185970grI> mapLIZLLL;
                        C1185970grI c1185970grI;
                        int iIntValue;
                        int iIntValue2;
                        DmtTextView dmtTextView;
                        C1185960grH c1185960grH2;
                        Map<String, C1185960grH> mapLJFF2;
                        String strLIZ2;
                        super(context2, null);
                        Intrinsics.checkNotNullParameter(context2, "context");
                        this.a = c1185950grGLJJLJLI;
                        this.b = "banner";
                        if (c1185950grGLJJLJLI != null) {
                            strLIZJ = c1185950grGLJJLJLI.LIZJ();
                        } else {
                            strLIZJ = null;
                        }
                        setOrientation(!Intrinsics.areEqual(strLIZJ, "horizontal") ? 1 : 0);
                        setGravity(17);
                        if (c1185950grGLJJLJLI != null) {
                            numLJ2 = c1185950grGLJJLJLI.LJ();
                        } else {
                            numLJ2 = null;
                        }
                        if (numLJ2 == null) {
                            this.b = "toast";
                            GradientDrawable gradientDrawable = new GradientDrawable();
                            gradientDrawable.setCornerRadius(12.0f);
                            if (c1185950grGLJJLJLI != null) {
                                strLIZ2 = c1185950grGLJJLJLI.LIZ();
                            } else {
                                strLIZ2 = null;
                            }
                            gradientDrawable.setColor(LIZJ(strLIZ2, 0));
                            setBackground(gradientDrawable);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new LinearLayout.LayoutParams((int) C850710XIs.LIZIZ(123), (int) C850710XIs.LIZIZ(119)));
                            setPaddingRelative((int) C850710XIs.LIZIZ(16), 0, (int) C850710XIs.LIZIZ(16), 0);
                        } else {
                            this.b = "banner";
                            GradientDrawable gradientDrawable2 = new GradientDrawable();
                            if (c1185950grGLJJLJLI != null) {
                                strLIZ = c1185950grGLJJLJLI.LIZ();
                            } else {
                                strLIZ = null;
                            }
                            gradientDrawable2.setColor(LIZJ(strLIZ, 0));
                            setBackground(gradientDrawable2);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new LinearLayout.LayoutParams(-1, -1));
                        }
                        if (c1185950grGLJJLJLI != null && (listLIZIZ = c1185950grGLJJLJLI.LIZIZ()) != null) {
                            for (C1175720gal c1175720gal : listLIZIZ) {
                                String strLIZIZ = c1175720gal.LIZIZ();
                                if (strLIZIZ != null) {
                                    int iHashCode = strLIZIZ.hashCode();
                                    if (iHashCode != 3556653) {
                                        if (iHashCode != 100313435) {
                                            if (iHashCode == 1352226353 && strLIZIZ.equals("countdown")) {
                                                C1185950grG c1185950grG2 = this.a;
                                                if (c1185950grG2 != null && (mapLJFF = c1185950grG2.LJFF()) != null) {
                                                    c1185960grH = mapLJFF.get(c1175720gal.LIZ());
                                                } else {
                                                    c1185960grH = null;
                                                }
                                                C1185950grG c1185950grG3 = this.a;
                                                if (c1185950grG3 != null) {
                                                    numLJ3 = c1185950grG3.LJ();
                                                } else {
                                                    numLJ3 = null;
                                                }
                                                DmtTextView dmtTextViewLIZIZ = LIZIZ(c1185960grH, numLJ3);
                                                dmtTextViewLIZIZ.setTag(c1175720gal.LIZIZ());
                                                dmtTextView = dmtTextViewLIZIZ;
                                                addView(dmtTextView);
                                            }
                                        } else if (strLIZIZ.equals("image") && (c1185950grG = this.a) != null && (mapLIZLLL = c1185950grG.LIZLLL()) != null && (c1185970grI = mapLIZLLL.get(c1175720gal.LIZ())) != null && c1185970grI.LIZIZ() != null) {
                                            ?? smartImageView = new SmartImageView(getContext());
                                            smartImageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                                            setGravity(17);
                                            List<Integer> listLIZJ = c1185970grI.LIZJ();
                                            Integer numLIZLLL = c1185970grI.LIZLLL();
                                            if (numLIZLLL != null) {
                                                iIntValue = numLIZLLL.intValue();
                                            } else {
                                                iIntValue = 0;
                                            }
                                            int iLJ = ExtKt.LJ(iIntValue);
                                            Integer numLIZ = c1185970grI.LIZ();
                                            if (numLIZ != null) {
                                                iIntValue2 = numLIZ.intValue();
                                            } else {
                                                iIntValue2 = 0;
                                            }
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, LIZ(iLJ, ExtKt.LJ(iIntValue2), listLIZJ));
                                            smartImageView.setImageURI(c1185970grI.LIZIZ());
                                            smartImageView.setTag(c1175720gal.LIZ());
                                            dmtTextView = smartImageView;
                                            addView(dmtTextView);
                                        }
                                    } else if (strLIZIZ.equals("text")) {
                                        C1185950grG c1185950grG4 = this.a;
                                        if (c1185950grG4 != null && (mapLJFF2 = c1185950grG4.LJFF()) != null) {
                                            c1185960grH2 = mapLJFF2.get(c1175720gal.LIZ());
                                        } else {
                                            c1185960grH2 = null;
                                        }
                                        DmtTextView dmtTextViewLIZIZ2 = LIZIZ(c1185960grH2, null);
                                        dmtTextViewLIZIZ2.setTag(c1175720gal.LIZ());
                                        dmtTextView = dmtTextViewLIZIZ2;
                                        addView(dmtTextView);
                                    }
                                }
                            }
                        }
                        invalidate();
                    }

                    public final LinearLayout.LayoutParams LIZ(int i2, int i3, List list) {
                        int iLIZIZ;
                        int iLIZIZ2;
                        if (list != null) {
                            iLIZIZ = (int) C850710XIs.LIZIZ(((Number) list.get(0)).intValue());
                        } else {
                            iLIZIZ = 0;
                        }
                        int i4 = 1;
                        if (list != null) {
                            iLIZIZ2 = (int) C850710XIs.LIZIZ(((Number) list.get(1)).intValue());
                        } else {
                            iLIZIZ2 = 0;
                        }
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i2, i3);
                        if (getOrientation() == 0) {
                            layoutParams.setMargins(iLIZIZ, 0, iLIZIZ2, 0);
                        } else {
                            layoutParams.setMargins(0, iLIZIZ, 0, iLIZIZ2);
                        }
                        if (!Intrinsics.areEqual(this.b, "toast")) {
                            i4 = 16;
                        }
                        layoutParams.gravity = i4;
                        return layoutParams;
                    }
                };
                linearLayout2.setId(R.id.ejh);
                SceneContextHookUtil.setViewInvokePoint(linearLayout2, "com.ss.android.ugc.aweme.discover.commodity.helper.CommodityBrowseGoldCoinHelper.createBanner()");
                frameLayout5.addView(linearLayout2);
            }
            final C1185950grG c1185950grGLJJLJLI2 = searchCommodityCoinTaskBannerResponse.LJJLJLI();
            LogPbBean logPb = searchCommodityCoinTaskBannerResponse.getLogPb();
            if (logPb != null) {
                imprId = logPb.getImprId();
            } else {
                imprId = null;
            }
            FrameLayout frameLayout6 = c1175700gaj.LIZIZ;
            if (frameLayout6 != null) {
                view = (View) CollectionsKt___CollectionsKt.first(new C641502Vm(frameLayout6));
            } else {
                view = null;
            }
            if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null && (children = ViewGroupKt.getChildren(viewGroup)) != null) {
                Iterator<View> it = children.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(next.getTag(), "countdown")) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                view2 = next;
            } else {
                view2 = null;
            }
            c1175700gaj.LJ = view2;
            if ((view2 instanceof DmtTextView) && c1185950grGLJJLJLI2 != null && (numLJ = c1185950grGLJJLJLI2.LJ()) != null) {
                c1175700gaj.LIZJ = new CountDownTimer(50 + (numLJ.intValue() * 1000), 1000L, new CountDownTimer.CountDownTimerListener() { // from class: X.0gai
                    @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
                    public final void onStart() {
                        TextView textView;
                        Integer numLJ2;
                        View view4 = c1175700gaj.LJ;
                        String string = null;
                        if ((view4 instanceof DmtTextView) && (textView = (TextView) view4) != null) {
                            C1185950grG c1185950grG = c1185950grGLJJLJLI2;
                            if (c1185950grG != null && (numLJ2 = c1185950grG.LJ()) != null) {
                                string = numLJ2.toString();
                            }
                            textView.setText(string);
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
                    public final void onFinish() {
                        C1178130gee c1178130geeLJJJJLL;
                        C1175700gaj c1175700gaj2 = c1175700gaj;
                        c1175700gaj2.LIZJ = null;
                        FrameLayout frameLayout7 = c1175700gaj2.LIZIZ;
                        if (frameLayout7 != null) {
                            frameLayout7.setVisibility(8);
                        }
                        FrameLayout frameLayout8 = c1175700gaj.LIZIZ;
                        if (frameLayout8 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout8);
                        }
                        CoinActivityFinishMobEvent coinActivityFinishMobEvent = new CoinActivityFinishMobEvent();
                        coinActivityFinishMobEvent.LLIIL("coin_banner");
                        coinActivityFinishMobEvent.LJJI("activity_id", c1175700gaj.LIZLLL);
                        Intrinsics.checkNotNull(coinActivityFinishMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
                        coinActivityFinishMobEvent.LJJLIIIJ(imprId);
                        coinActivityFinishMobEvent.LJJI("page_name", "result_page");
                        Intrinsics.checkNotNull(coinActivityFinishMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
                        coinActivityFinishMobEvent.LJLJLJ();
                        coinActivityFinishMobEvent.post();
                        EcommerceService.LIZ.getClass();
                        EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
                        if (ecommerceServiceLIZIZ != null && (c1178130geeLJJJJLL = ecommerceServiceLIZIZ.LJJJJLL()) != null) {
                            c1178130geeLJJJJLL.LIZLLL();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
                    public final void onTick(long j) {
                        TextView textView;
                        View view4 = c1175700gaj.LJ;
                        if ((view4 instanceof DmtTextView) && (textView = (TextView) view4) != null) {
                            textView.setText(String.valueOf(j / 1000));
                        }
                    }
                });
            }
            FrameLayout frameLayout7 = c1175700gaj.LIZIZ;
            if (frameLayout7 != null) {
                frameLayout7.setVisibility(0);
            }
            Function0<Unit> function0 = c1175700gaj.LJI;
            if (function0 != null) {
                function0.invoke();
            }
            TrendingShowMobEvent trendingShowMobEvent = new TrendingShowMobEvent();
            trendingShowMobEvent.LLIIL("coin_banner");
            trendingShowMobEvent.LJJI("activity_id", c1175700gaj.LIZLLL);
            Intrinsics.checkNotNull(trendingShowMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
            LogPbBean logPb2 = searchCommodityCoinTaskBannerResponse.getLogPb();
            if (logPb2 != null) {
                imprId2 = logPb2.getImprId();
            }
            trendingShowMobEvent.LJJLIIIJ(imprId2);
            trendingShowMobEvent.LJJI("page_name", "result_page");
            Intrinsics.checkNotNull(trendingShowMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
            trendingShowMobEvent.LJLJLJ();
            trendingShowMobEvent.post();
        }
    }

    @Override // X.C1175810gau
    public final void KV(int i, int i2, String str, String str2, String str3, String str4, String str5) {
        String str6;
        InterfaceC897950Z4k interfaceC897950Z4k;
        Integer numXV;
        LogPbBean logPbBeanWV;
        String imprId;
        SearchBaseFragment searchBaseFragment;
        SearchBaseFragment searchBaseFragment2;
        SearchBaseFragment searchBaseFragment3;
        SearchCommonMobParam searchCommonMobParamLJII;
        SearchTabIndexRollbackSwitchSettings.LIZ.getClass();
        if (SearchTabIndexRollbackSwitchSettings.LIZ().getMobTabSwitchOpen()) {
            ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
            String strBV = null;
            if (iSearchCommonMobParamProviderLIZ != null && (searchCommonMobParamLJII = iSearchCommonMobParamProviderLIZ.LJII(i2)) != null) {
                str6 = searchCommonMobParamLJII.LIZ;
            } else {
                str6 = null;
            }
            C1170460gSH c1170460gSH = this.g;
            if (c1170460gSH != null) {
                interfaceC897950Z4k = (InterfaceC897950Z4k) c1170460gSH.LJJII(i2);
            } else {
                interfaceC897950Z4k = null;
            }
            boolean z = interfaceC897950Z4k instanceof SearchBaseFragment;
            if (z && (searchBaseFragment3 = (SearchBaseFragment) interfaceC897950Z4k) != null) {
                numXV = searchBaseFragment3.xV();
            } else {
                numXV = null;
            }
            if (z && (searchBaseFragment2 = (SearchBaseFragment) interfaceC897950Z4k) != null) {
                logPbBeanWV = searchBaseFragment2.wV();
                if (logPbBeanWV != null) {
                    imprId = logPbBeanWV.getImprId();
                }
                String strLJ = C1972707hK.LIZ.LJ(logPbBeanWV);
                if (z && (searchBaseFragment = (SearchBaseFragment) interfaceC897950Z4k) != null) {
                    strBV = searchBaseFragment.BV();
                }
                EcomSearchTabSwitchMobEvent ecomSearchTabSwitchMobEvent = new EcomSearchTabSwitchMobEvent();
                ecomSearchTabSwitchMobEvent.LJJLIIIJL(strLJ);
                ecomSearchTabSwitchMobEvent.LJJLIIIJ(imprId);
                ecomSearchTabSwitchMobEvent.LJJLL(str6);
                ecomSearchTabSwitchMobEvent.LJJZ(getKeyWord());
                ecomSearchTabSwitchMobEvent.LJJLIIJ(numXV);
                ecomSearchTabSwitchMobEvent.LJJIJIIJI(vW(str4));
                ecomSearchTabSwitchMobEvent.LJJI("tab_key", str5);
                ecomSearchTabSwitchMobEvent.LJJI("pre_tab_key", str4);
                ecomSearchTabSwitchMobEvent.LJJI("switch_type", str3);
                ecomSearchTabSwitchMobEvent.LJJI("show_format", strBV);
                ecomSearchTabSwitchMobEvent.LJJI("tab_position", String.valueOf(i));
                ecomSearchTabSwitchMobEvent.LJJI("tab_name", str);
                ecomSearchTabSwitchMobEvent.LJJI("tab_type", str5);
                ecomSearchTabSwitchMobEvent.LJJI("show_impr_id", str2);
                ecomSearchTabSwitchMobEvent.post();
            }
            logPbBeanWV = null;
            imprId = null;
            String strLJ2 = C1972707hK.LIZ.LJ(logPbBeanWV);
            if (z) {
                strBV = searchBaseFragment.BV();
            }
            EcomSearchTabSwitchMobEvent ecomSearchTabSwitchMobEvent2 = new EcomSearchTabSwitchMobEvent();
            ecomSearchTabSwitchMobEvent2.LJJLIIIJL(strLJ2);
            ecomSearchTabSwitchMobEvent2.LJJLIIIJ(imprId);
            ecomSearchTabSwitchMobEvent2.LJJLL(str6);
            ecomSearchTabSwitchMobEvent2.LJJZ(getKeyWord());
            ecomSearchTabSwitchMobEvent2.LJJLIIJ(numXV);
            ecomSearchTabSwitchMobEvent2.LJJIJIIJI(vW(str4));
            ecomSearchTabSwitchMobEvent2.LJJI("tab_key", str5);
            ecomSearchTabSwitchMobEvent2.LJJI("pre_tab_key", str4);
            ecomSearchTabSwitchMobEvent2.LJJI("switch_type", str3);
            ecomSearchTabSwitchMobEvent2.LJJI("show_format", strBV);
            ecomSearchTabSwitchMobEvent2.LJJI("tab_position", String.valueOf(i));
            ecomSearchTabSwitchMobEvent2.LJJI("tab_name", str);
            ecomSearchTabSwitchMobEvent2.LJJI("tab_type", str5);
            ecomSearchTabSwitchMobEvent2.LJJI("show_impr_id", str2);
            ecomSearchTabSwitchMobEvent2.post();
        }
    }
}
