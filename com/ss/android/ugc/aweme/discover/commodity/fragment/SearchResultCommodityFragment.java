package com.ss.android.ugc.aweme.discover.commodity.fragment;

import X.AbstractC2128308Fi;
import X.C0KHZ;
import X.C0L0Z;
import X.C0Z5C;
import X.C0Z8X;
import X.C1162640gFf;
import X.C1162650gFg;
import X.C1163800gHX;
import X.C1163990gHq;
import X.C1164050gHw;
import X.C1164080gHz;
import X.C1164670gIw;
import X.C1165780gKj;
import X.C1166270gLW;
import X.C1166280gLX;
import X.C1166300gLZ;
import X.C1168060gOP;
import X.C1168140gOX;
import X.C1168970gPs;
import X.C1170200gRr;
import X.C1170220gRt;
import X.C1170630gSY;
import X.C1175810gau;
import X.C1181120gjT;
import X.C1195900h7J;
import X.C1209850hTo;
import X.C1440650nU4;
import X.C1BTA;
import X.C895310Yxa;
import X.InterfaceC1164140gI5;
import X.InterfaceC1168100gOT;
import Y.AObjectS164S0100000_26;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.drawee.generic.RoundingParams;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.absettings.ECSearchEnableFixDefaultLandingTabSettings;
import com.ss.android.ugc.aweme.discover.commodity.api.EcomSearchPathHintCard;
import com.ss.android.ugc.aweme.discover.commodity.api.PromptData;
import com.ss.android.ugc.aweme.discover.commodity.api.SuspensionItemsSection;
import com.ss.android.ugc.aweme.discover.commodity.experiment.ECSearchAmbientOptAB;
import com.ss.android.ugc.aweme.discover.commodity.fragment.SearchResultCommodityFragment;
import com.ss.android.ugc.aweme.discover.commodity.helper.CommodityHasMoreTabHelper;
import com.ss.android.ugc.aweme.discover.commodity.mob.ECSearchQueryErrorEvent;
import com.ss.android.ugc.aweme.discover.commodity.mob.EcNoSaasSearchQueryEmptyEvent;
import com.ss.android.ugc.aweme.discover.commodity.settings.SearchCommodityTarget15AB;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.ui.SearchResultFragment;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.framework.tabfeed.TabFeedManager;
import com.ss.android.ugc.aweme.search.activity.SearchResultForCommodityActivity;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.search.helper.SearchSpanLinkMovementMethod;
import com.ss.android.ugc.aweme.search.mob.PhotoSearchIconClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.PhotoSearchIconShowMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchWordsMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.search.vision.ScanPageParams;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.settings.OrderCenterTabSettings;
import com.ss.android.ugc.aweme.settings.SearchTargetTabLandingSettings;
import com.ss.android.ugc.aweme.settings.newdesgin.SearchNewDesignEraAB;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS249S0300000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS963S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public class SearchResultCommodityFragment extends SearchResultFragment {
    public TabFeedManager K4;
    public C1164080gHz L4;
    public final int M4 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public boolean N4;
    public final Lazy O4;
    public final Lazy P4;
    public boolean Q4;
    public InterfaceC1164140gI5 R4;
    public C1168970gPs S4;
    public boolean T4;
    public final C0L0Z U4;

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchResultFragment
    public final void IW() {
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchResultFragment
    public final void IX() {
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchResultFragment
    public final String aX(String currentTabName, SearchResultParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(currentTabName, "currentTabName");
        return currentTabName;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchResultFragment, com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/discover/commodity/fragment/SearchResultCommodityFragment";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchResultFragment, com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "SearchResultCommodityFragment";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchResultFragment, com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.N4 = false;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchResultFragment
    public final void FW() {
        super.FW();
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.l, new AbstractC2128308Fi() { // from class: X.0gHd
            public String b;

            @Override // X.AbstractViewOnTouchListenerC2128208Fh
            public final void LIZIZ(MotionEvent event, View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(event, "event");
                if (this.b != null) {
                    this.b = null;
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:42:0x00e3  */
            /* JADX WARN: Removed duplicated region for block: B:65:0x013e  */
            @Override // X.AbstractViewOnTouchListenerC2128208Fh
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZJ(android.view.MotionEvent r11, android.view.View r12) {
                /*
                    Method dump skipped, instructions count: 340
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1163860gHd.LIZJ(android.view.MotionEvent, android.view.View):void");
            }

            @Override // X.AbstractViewOnTouchListenerC2128208Fh
            public final void LIZ(boolean z, View view, MotionEvent event) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(event, "event");
                if (!z) {
                    if (this.b != null) {
                        this.b = null;
                    }
                } else {
                    System.currentTimeMillis();
                    this.c.oX(Long.valueOf(this.a));
                }
                this.a = 0L;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchResultFragment
    public final String bX() {
        Set<String> set = C1164050gHw.LIZ;
        if (C1164050gHw.LIZ(C1168140gOX.LJIJJLI(getActivity()))) {
            return "2";
        }
        return "0";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchResultFragment, com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        if (this.T4) {
            EventCenter.unregisterJsEventSubscriber("ecom_search_float_close_event", this.U4);
            this.T4 = false;
        }
        C0Z5C.LIZ.clear();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchResultFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        NextLiveData<Integer> nextLiveDataYl1;
        Integer value;
        super.onResume();
        SearchIntermediateViewModel searchIntermediateViewModel = this.A;
        if (searchIntermediateViewModel != null && (nextLiveDataYl1 = searchIntermediateViewModel.yl1()) != null && (value = nextLiveDataYl1.getValue()) != null && value.intValue() == 1) {
            tryShowPhotoSearchGuide();
        }
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [X.0L0Z] */
    public SearchResultCommodityFragment() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.O4 = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS297S0000000_1.get$arr$(182));
        this.P4 = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS297S0000000_1.get$arr$(181));
        this.U4 = new JsEventSubscriber() { // from class: X.0L0Z
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                FragmentActivity activity;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                FragmentActivity activity2 = this.a.getActivity();
                if (activity2 != null && !activity2.isDestroyed() && (activity = this.a.getActivity()) != null) {
                    activity.onBackPressed();
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchResultFragment
    public final void EW() {
        Editable text;
        Set<String> set = C1164050gHw.LIZ;
        if (C1164050gHw.LIZIZ(C1168140gOX.LJIJJLI(getActivity()))) {
            EditText editText = this.f;
            if (editText != null) {
                text = editText.getText();
            } else {
                text = null;
            }
            zV(text);
            return;
        }
        super.EW();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchResultFragment
    public final String getScanPageParams() {
        String str;
        NextLiveData<Integer> nextLiveDataYl1;
        Integer value;
        Set<String> set = C1164050gHw.LIZ;
        if (C1164050gHw.LIZ(C1168140gOX.LJIJJLI(getActivity()))) {
            ScanPageParams initScanPageParams = getInitScanPageParams();
            SearchIntermediateViewModel searchIntermediateViewModel = this.A;
            if (searchIntermediateViewModel != null && (nextLiveDataYl1 = searchIntermediateViewModel.yl1()) != null && (value = nextLiveDataYl1.getValue()) != null && value.intValue() == 0) {
                str = "search_result_page";
            } else {
                str = "search_middle_page";
            }
            initScanPageParams.setPhotoSearchPreviousPage(str);
            return GsonUtil.toJson(initScanPageParams);
        }
        return super.getScanPageParams();
    }

    public final void tryShowPhotoSearchGuide() {
        FragmentActivity activity = getActivity();
        if (activity != null && C1168060gOP.LIZ(getContext()).LJ(activity)) {
            InterfaceC1168100gOT interfaceC1168100gOTLIZ = C1168060gOP.LIZ(getContext());
            FrameLayout mBtnScan = this.k;
            Intrinsics.checkNotNullExpressionValue(mBtnScan, "mBtnScan");
            interfaceC1168100gOTLIZ.LIZJ(activity, getScanPageParams(), mBtnScan);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment
    public final void gW() {
        String searchChannel;
        EcNoSaasSearchQueryEmptyEvent ecNoSaasSearchQueryEmptyEvent = new EcNoSaasSearchQueryEmptyEvent();
        ecNoSaasSearchQueryEmptyEvent.LJIJJLI(getEnterFrom());
        ecNoSaasSearchQueryEmptyEvent.enterFromSecond(getEnterFromSecond());
        SearchEnterParam searchEnterParamLJIJJLI = C1168140gOX.LJIJJLI(getActivity());
        if (searchEnterParamLJIJJLI != null) {
            searchChannel = searchEnterParamLJIJJLI.getSearchChannel();
        } else {
            searchChannel = null;
        }
        String enterFrom = getEnterFrom();
        ecNoSaasSearchQueryEmptyEvent.getClass();
        if (((searchChannel != null && !StringsKt__StringsKt.isBlank(searchChannel)) || (searchChannel = enterFrom) != null) && !StringsKt__StringsKt.isBlank(searchChannel)) {
            ecNoSaasSearchQueryEmptyEvent.appendCustomParams("search_channel", searchChannel);
        }
        ecNoSaasSearchQueryEmptyEvent.post();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchResultFragment
    public final void mX() {
        String str;
        super.mX();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            if (Build.VERSION.SDK_INT >= 33 && ((Number) SearchCommodityTarget15AB.LIZ.getValue()).intValue() == 1) {
                str = "android.permission.READ_MEDIA_IMAGES";
            } else {
                str = "android.permission.READ_EXTERNAL_STORAGE";
            }
            if (ContextCompat.checkSelfPermission(activity, str) == 0) {
                IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).albumService().getAlbumPhotoMedia(1, 0, new ALambdaS963S0100000_26(this, 2));
                return;
            }
            C1164080gHz c1164080gHz = this.L4;
            if (c1164080gHz == null) {
                return;
            }
            PhotoSearchIconClickMobEvent photoSearchIconClickMobEvent = new PhotoSearchIconClickMobEvent();
            c1164080gHz.LIZ(photoSearchIconClickMobEvent);
            photoSearchIconClickMobEvent.post();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchResultFragment, com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment
    public final void nW(Integer num) {
        super.nW(num);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchResultFragment
    public final C1175810gau wX(SearchResultParam searchResultParam) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("search_param", searchResultParam);
        SearchContainerCommodityFragment searchContainerCommodityFragment = new SearchContainerCommodityFragment();
        searchContainerCommodityFragment.setArguments(bundle);
        return searchContainerCommodityFragment;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchResultFragment
    public final boolean UX(String str) {
        String searchFrom;
        if ((!Intrinsics.areEqual(str, "search_order_center") && !Intrinsics.areEqual(str, "search_product_detail") && !Intrinsics.areEqual(str, "search_order_center_feed") && !Intrinsics.areEqual(str, "search_order_center_ecom_brand_channel") && !Intrinsics.areEqual(str, "ecom_billion_subsidy")) || this.p.getOpenSugFromState() != 3) {
            SearchResultParam searchResultParamLJJ = LJJ();
            if (searchResultParamLJJ != null) {
                searchFrom = searchResultParamLJJ.getSearchFrom();
            } else {
                searchFrom = null;
            }
            if (!bY(searchFrom)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final boolean bY(String str) {
        EcommerceService.LIZ.getClass();
        EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
        if (ecommerceServiceLIZIZ == null || !ecommerceServiceLIZIZ.LJJIIZ(getContext()) || Intrinsics.areEqual(getEnterFrom(), "ecom_billion_subsidy") || C1162650gFg.LIZ(getActivity()).b || (!Intrinsics.areEqual(str, "normal_search") && !Intrinsics.areEqual(str, "search_sug"))) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchResultFragment, X.InterfaceC1163280gGh
    public final String getTargetTabName(SearchResultParam param) {
        TabFeedManager tabFeedManager;
        TabFeedModel tabFeedModelZk1;
        String str;
        Intrinsics.checkNotNullParameter(param, "param");
        if (!TextUtils.isEmpty(param.targetTab) && SearchTargetTabLandingSettings.isOpen() && C1165780gKj.LIZIZ(param.targetTab) >= 0) {
            String targetTab = param.targetTab;
            Intrinsics.checkNotNullExpressionValue(targetTab, "targetTab");
            return targetTab;
        }
        if ((CommodityHasMoreTabHelper.LIZ(param.getSearchEnterParam(), false) || OrderCenterTabSettings.LIZ()) && (((Intrinsics.areEqual(param.getSearchFrom(), "recom_search") && !SearchTargetTabLandingSettings.isOpen()) || param.isOpenNewSearchContainer() || Intrinsics.areEqual(param.getSearchFrom(), "default_search_keyword")) && (tabFeedManager = this.K4) != null && (tabFeedModelZk1 = tabFeedManager.Zk1(0)) != null && (str = tabFeedModelZk1.tabType) != null)) {
            return str;
        }
        return super.getTargetTabName(param);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchResultFragment, com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment
    public final void lW(SearchResultParam param) throws Resources.NotFoundException {
        String next;
        String string;
        String enterSearchFrom;
        Intrinsics.checkNotNullParameter(param, "param");
        super.lW(param);
        if (param.getKeywordList().size() > 1) {
            Iterator<String> it = param.getKeywordList().iterator();
            while (true) {
                String enterFromSecond = null;
                if (it.hasNext() && (next = it.next()) != null) {
                    String keyword = param.getKeyword();
                    if (keyword != null && !StringsKt__StringsKt.contains$default((CharSequence) keyword, (CharSequence) next, false, 2, (Object) null)) {
                        ECSearchQueryErrorEvent eCSearchQueryErrorEvent = new ECSearchQueryErrorEvent();
                        List<String> keywordList = param.getKeywordList();
                        if (keywordList != null) {
                            string = keywordList.toString();
                        } else {
                            string = null;
                        }
                        eCSearchQueryErrorEvent.appendCustomParams("keyword_list", string);
                        eCSearchQueryErrorEvent.searchKeyword(param.getKeyword());
                        SearchEnterParam searchEnterParam = param.getSearchEnterParam();
                        if (searchEnterParam != null) {
                            enterSearchFrom = searchEnterParam.getEnterSearchFrom();
                        } else {
                            enterSearchFrom = null;
                        }
                        eCSearchQueryErrorEvent.LJIJJLI(enterSearchFrom);
                        SearchEnterParam searchEnterParam2 = param.getSearchEnterParam();
                        if (searchEnterParam2 != null) {
                            enterFromSecond = searchEnterParam2.getEnterFromSecond();
                        }
                        eCSearchQueryErrorEvent.enterFromSecond(enterFromSecond);
                        eCSearchQueryErrorEvent.post();
                        return;
                    }
                } else {
                    return;
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchResultFragment, com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment
    public final void xV(View view) {
        SearchIntermediateViewModel searchIntermediateViewModel;
        NextLiveData<Integer> nextLiveDataYl1;
        super.xV(view);
        Set<String> set = C1164050gHw.LIZ;
        if (C1164050gHw.LIZ(C1168140gOX.LJIJJLI(getActivity()))) {
            this.r.setBackgroundResource(R.drawable.__res_0x7f0855c1);
            ImageButton imageButton = this.r;
            ViewGroup.LayoutParams layoutParams = imageButton.getLayoutParams();
            int i = this.M4;
            layoutParams.width = i;
            layoutParams.height = i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageButton, layoutParams);
            FrameLayout frameLayout = this.k;
            ViewGroup.LayoutParams layoutParams2 = frameLayout.getLayoutParams();
            layoutParams2.width = this.M4;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams2);
        }
        if (C1164050gHw.LIZIZ(C1168140gOX.LJIJJLI(getActivity())) && (searchIntermediateViewModel = this.A) != null && (nextLiveDataYl1 = searchIntermediateViewModel.yl1()) != null) {
            nextLiveDataYl1.observe(this, new AObjectS164S0100000_26((Object) this, 6));
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchResultFragment
    public final void zX(SearchResultParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        if (Intrinsics.areEqual(param.getSearchFrom(), "normal_search") && VW() == null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParamIfNotNull("search_keyword", param.getKeyword());
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long mLastKeywordInBarTime = this.M;
            Intrinsics.checkNotNullExpressionValue(mLastKeywordInBarTime, "mLastKeywordInBarTime");
            eventMapBuilderNewBuilder.appendParamIfNotNull("duration", String.valueOf(jCurrentTimeMillis - mLastKeywordInBarTime.longValue()));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("first_normal_search_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.discover.commodity.fragment.SearchResultCommodityFragment", "com.ss.android.ugc.aweme.discover.commodity.fragment.SearchResultCommodityFragment", "mobFirstNormalSearchTime", "(Lcom/ss/android/ugc/aweme/search/model/SearchResultParam;)V", "0");
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchResultFragment
    public final void BW(SearchResultParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        if (!TextUtils.isEmpty(param.targetTab)) {
            SearchEnterParam searchEnterParam = param.getSearchEnterParam();
            if (searchEnterParam != null) {
                HashSet hashSet = new HashSet();
                int i = 0;
                String targetTabName = null;
                if (CommodityHasMoreTabHelper.LIZ(searchEnterParam, false)) {
                    C1170200gRr.LIZIZ = Intrinsics.areEqual(searchEnterParam.getTargetTabName(), "ecom_content");
                    C1170200gRr.LIZJ = Intrinsics.areEqual(searchEnterParam.getTargetTabName(), "ecom_instant");
                    Iterator it = ((ArrayList) new C1170200gRr().LIZ()).iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        TabFeedModel tabFeedModel = (TabFeedModel) next;
                        if (i == 0) {
                            targetTabName = tabFeedModel.tabType;
                        }
                        hashSet.add(tabFeedModel.tabType);
                        i = i2;
                    }
                } else if (OrderCenterTabSettings.LIZ()) {
                    targetTabName = "goods";
                    if (ECSearchEnableFixDefaultLandingTabSettings.LIZ()) {
                        C1170220gRt.LIZJ = searchEnterParam.getTargetTabName();
                        hashSet.add(searchEnterParam.getTargetTabName());
                    } else {
                        hashSet.add("goods");
                    }
                }
                if (!hashSet.contains(searchEnterParam.getTargetTabName())) {
                    if (targetTabName == null) {
                        targetTabName = searchEnterParam.getTargetTabName();
                    }
                    searchEnterParam.setTargetTabName(targetTabName);
                }
            }
            FragmentActivity activity = getActivity();
            if (activity != null) {
                C1163990gHq.LIZ(activity).cl1().LJ();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment
    public final void zV(CharSequence charSequence) {
        boolean z;
        C1164080gHz c1164080gHz;
        NextLiveData<Integer> nextLiveDataYl1;
        Integer value;
        Set<String> set = C1164050gHw.LIZ;
        if (C1164050gHw.LIZIZ(C1168140gOX.LJIJJLI(getActivity()))) {
            if (this.k == null || this.g == null) {
                return;
            }
            if (C0KHZ.LIZ(charSequence, this.A)) {
                this.g.setVisibility(0);
                this.k.setVisibility(8);
                this.k.setEnabled(false);
                int iIntValue = ((Number) this.P4.getValue()).intValue();
                EditText editText = this.f;
                if (editText != null) {
                    editText.setPadding(editText.getPaddingLeft(), editText.getPaddingTop(), iIntValue, editText.getPaddingBottom());
                    return;
                }
                return;
            }
            int visibility = this.k.getVisibility();
            SearchIntermediateViewModel searchIntermediateViewModel = this.A;
            if (searchIntermediateViewModel != null && (nextLiveDataYl1 = searchIntermediateViewModel.yl1()) != null && (value = nextLiveDataYl1.getValue()) != null && value.intValue() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!C0KHZ.LIZ(charSequence, this.A) && ((visibility == 8 || this.Q4 != z) && (c1164080gHz = this.L4) != null)) {
                PhotoSearchIconShowMobEvent photoSearchIconShowMobEvent = new PhotoSearchIconShowMobEvent();
                c1164080gHz.LIZ(photoSearchIconShowMobEvent);
                photoSearchIconShowMobEvent.post();
            }
            this.Q4 = z;
            if (BV()) {
                this.k.setVisibility(0);
                this.k.setEnabled(true);
            } else {
                this.k.setVisibility(8);
                this.k.setEnabled(false);
            }
            this.g.setVisibility(8);
            int iIntValue2 = ((Number) this.O4.getValue()).intValue();
            EditText editText2 = this.f;
            if (editText2 != null) {
                editText2.setPadding(editText2.getPaddingLeft(), editText2.getPaddingTop(), iIntValue2, editText2.getPaddingBottom());
                return;
            }
            return;
        }
        super.zV(charSequence);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchResultFragment
    public final boolean jX(final SearchResultParam searchResultParam) throws Resources.NotFoundException {
        Context context;
        final EditText editText;
        double d;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
        int i;
        String string;
        NextLiveData<Integer> nextLiveDataYl1;
        Integer value;
        NextLiveData<Integer> nextLiveDataYl12;
        Integer value2;
        int i2 = 0;
        if (searchResultParam == null || (context = getContext()) == null) {
            return false;
        }
        SearchIntermediateViewModel searchIntermediateViewModel = this.A;
        boolean z = true;
        if (searchIntermediateViewModel != null && (nextLiveDataYl12 = searchIntermediateViewModel.yl1()) != null && (value2 = nextLiveDataYl12.getValue()) != null && value2.intValue() == 1) {
            return false;
        }
        SearchIntermediateViewModel searchIntermediateViewModel2 = this.A;
        if ((searchIntermediateViewModel2 != null && (nextLiveDataYl1 = searchIntermediateViewModel2.yl1()) != null && (value = nextLiveDataYl1.getValue()) != null && value.intValue() == 2) || (editText = this.f) == null) {
            return false;
        }
        if (searchResultParam.getKeywordList().size() == 1) {
            Editable text = editText.getText();
            if (text != null) {
                text.clearSpans();
            }
            String keyword = searchResultParam.getKeyword();
            if (keyword != null) {
                string = StringsKt__StringsKt.trim((CharSequence) keyword).toString();
            } else {
                string = null;
            }
            editText.setText(string);
            editText.setSelection(editText.length());
            return true;
        }
        if (searchResultParam.getKeywordList().size() <= 1) {
            return false;
        }
        editText.clearFocus();
        editText.setCursorVisible(false);
        SearchTool.LIZ(new ALambdaS857S0100000_26(editText, 67));
        Editable text2 = editText.getText();
        if (text2 != null) {
            text2.clearSpans();
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (SearchNewDesignEraAB.INSTANCE.enable()) {
            d = 100.0d;
        } else {
            d = 6.0d;
        }
        float fDp2px = UnitUtils.dp2px(d);
        int textSize = ((int) editText.getTextSize()) + (((int) editText.getLineSpacingExtra()) * 2);
        if (this.H1 == 1) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061826);
        } else if (this.C1 != 1) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = -1;
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061825);
        }
        List<String> keywordList = searchResultParam.getKeywordList();
        Intrinsics.checkNotNullExpressionValue(keywordList, "getKeywordList(...)");
        int i3 = 0;
        int length = 0;
        for (String str : keywordList) {
            if (str != null && str.length() != 0) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Integer.valueOf(UnitUtils.dp2px(12.0d)));
                arrayList.add(Integer.valueOf(UnitUtils.dp2px(16.0d)));
                int iDp2px = UnitUtils.dp2px(164.0d);
                TextPaint paint = editText.getPaint();
                Intrinsics.checkNotNullExpressionValue(paint, "getPaint(...)");
                String strLIZJ = C1209850hTo.LIZJ(str, iDp2px, arrayList, paint);
                if (this.H1 != z && (C0Z8X.LIZ(context) || this.C1 == z)) {
                    i = R.drawable.__res_0x7f0854b8;
                } else {
                    i = R.drawable.__res_0x7f0854b7;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strLIZJ);
                sb.append(' ');
                spannableStringBuilder.append((CharSequence) StringBuilderCache.release(sb));
                spannableStringBuilder.append((CharSequence) "\u200b");
                spannableStringBuilder.setSpan(new C1195900h7J(context, new C1164670gIw(i3, UnitUtils.dp2px(24.0d), textSize, i, UnitUtils.dp2px(12.0d), UnitUtils.dp2px(12.0d), fDp2px, UnitUtils.dp2px(16.0d), iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor)), length, strLIZJ.length() + length, 33);
                spannableStringBuilder.setSpan(new ClickableSpan() { // from class: X.0gMf
                    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                    public final void updateDrawState(TextPaint ds) {
                        Intrinsics.checkNotNullParameter(ds, "ds");
                        ds.setColor(0);
                        ds.setUnderlineText(false);
                    }

                    @Override // android.text.style.ClickableSpan
                    public final void onClick(View widget) {
                        Intrinsics.checkNotNullParameter(widget, "widget");
                        Editable text3 = editText.getText();
                        if (text3 != null) {
                            SearchResultParam searchResultParam2 = searchResultParam;
                            SearchResultCommodityFragment searchResultCommodityFragment = this;
                            int spanStart = text3.getSpanStart(this);
                            int spanEnd = text3.getSpanEnd(this);
                            text3.removeSpan(this);
                            Object[] spans = text3.getSpans(spanStart - 1, spanEnd + 1, C1195900h7J.class);
                            Intrinsics.checkNotNull(spans);
                            C1195900h7J c1195900h7J = (C1195900h7J) ArraysKt___ArraysKt.firstOrNull(spans);
                            if (c1195900h7J != null) {
                                String keyword2 = searchResultParam2.getKeyword();
                                if (keyword2 != null) {
                                    String str2 = searchResultParam2.getKeywordList().get(c1195900h7J.b.LIZ);
                                    Intrinsics.checkNotNullExpressionValue(str2, "get(...)");
                                    searchResultCommodityFragment.AX(c1195900h7J.b.LIZ, str2, keyword2);
                                }
                                if (c1195900h7J.b.LIZ == searchResultParam2.getKeywordList().size() - 1) {
                                    FragmentActivity activity = searchResultCommodityFragment.getActivity();
                                    if (activity != null) {
                                        activity.finish();
                                        return;
                                    }
                                    return;
                                }
                                text3.removeSpan(c1195900h7J);
                                searchResultParam2.getKeywordList().remove(c1195900h7J.b.LIZ);
                            }
                            SearchResultParam searchResultParamCopy = searchResultParam2.copy();
                            StringBuilder sb2 = new StringBuilder();
                            List<String> keywordList2 = searchResultParam2.getKeywordList();
                            Intrinsics.checkNotNullExpressionValue(keywordList2, "getKeywordList(...)");
                            int i4 = 0;
                            for (Object obj : keywordList2) {
                                int i5 = i4 + 1;
                                if (i4 < 0) {
                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                }
                                String str3 = (String) obj;
                                if (i4 != 0) {
                                    sb2.append(" ");
                                }
                                sb2.append(str3);
                                i4 = i5;
                            }
                            searchResultParamCopy.setKeyword(sb2.toString());
                            searchResultParamCopy.setSearchFrom("search_words_delete");
                            searchResultCommodityFragment.lW(searchResultParamCopy);
                        }
                    }
                }, length + 1, strLIZJ.length() + length + 1, 33);
                length += strLIZJ.length() + 2;
                i3++;
            }
            i2 = 0;
            z = true;
        }
        editText.setText(spannableStringBuilder);
        editText.setHighlightColor(i2);
        editText.setMovementMethod(SearchSpanLinkMovementMethod.LIZJ.getValue());
        editText.setSelection(spannableStringBuilder.length());
        return z;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchResultFragment, com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment
    public final void rW(String str, SearchResultParam searchResultParam) {
        SearchResultParam searchResultParamTW = TW();
        if (getCurrentState() == 2 && searchResultParamTW != null && Intrinsics.areEqual(searchResultParamTW.getKeyword(), str) && searchResultParam != null) {
            searchResultParam.setKeywordList(searchResultParamTW.getKeywordList());
            searchResultParam.setBaseKeyword(searchResultParamTW.getBaseKeyword());
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchResultFragment
    public final void lX(boolean z, boolean z2) {
        String searchFrom;
        List<C1166300gLZ> listLIZJ;
        List<C1166300gLZ> listLIZIZ;
        SearchResultParam searchResultParamLJJ = LJJ();
        if (searchResultParamLJJ != null) {
            searchFrom = searchResultParamLJJ.getSearchFrom();
        } else {
            searchFrom = null;
        }
        if (bY(searchFrom) && CV()) {
            C1162640gFf c1162640gFfLIZ = C1162650gFg.LIZ(getActivity());
            c1162640gFfLIZ.c = true;
            c1162640gFfLIZ.a.setValue(Boolean.TRUE);
            SearchTool.LIZ(new ALambdaS857S0100000_26(this, 68));
            C1166280gLX c1166280gLX = C1166270gLW.LIZ;
            if (c1166280gLX != null && (listLIZIZ = c1166280gLX.LIZIZ()) != null) {
                listLIZIZ.clear();
            }
            C1166280gLX c1166280gLX2 = C1166270gLW.LIZ;
            if (c1166280gLX2 != null && (listLIZJ = c1166280gLX2.LIZJ()) != null) {
                listLIZJ.clear();
            }
            SearchEnterParam searchEnterParam = C1168140gOX.LJIJI(getActivity()).a;
            if (searchEnterParam != null) {
                C1166270gLW.LIZIZ(searchEnterParam, true);
            }
            super.nW(2);
            kW("open_sug");
            EditText editText = this.f;
            if (editText != null) {
                editText.setCursorVisible(true);
            }
            EditText editText2 = this.f;
            if (editText2 != null) {
                editText2.setSelection(editText2.getText().length());
            }
            C1181120gjT.LIZLLL("SearchLog", "handleBackPressed return true, 当前在结果页, 返回sug.");
            if (SearchResultFragment.LW()) {
                MX("sug", "result_page");
                return;
            }
            return;
        }
        super.lX(z, z2);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment
    public final void tW(String str, SearchResultParam searchResultParam) {
        String json;
        JsonObject jsonObject;
        JsonObject jsonObject2;
        if (searchResultParam != null) {
            String transEventExtra = searchResultParam.getTransEventExtra();
            if (str != null && str.length() != 0) {
                new JsonObject();
                try {
                    JsonElement jsonElement = new JsonParser().parse(str);
                    if (!(jsonElement instanceof JsonObject) || (jsonObject = (JsonObject) jsonElement) == null) {
                        jsonObject = new JsonObject();
                    }
                    if (transEventExtra != null && transEventExtra.length() != 0) {
                        JsonElement jsonElement2 = new JsonParser().parse(transEventExtra);
                        if (!(jsonElement2 instanceof JsonObject) || (jsonObject2 = (JsonObject) jsonElement2) == null) {
                            jsonObject2 = new JsonObject();
                        }
                    } else {
                        jsonObject2 = new JsonObject();
                    }
                    for (String str2 : jsonObject.keySet()) {
                        jsonObject2.add(str2, jsonObject.get(str2));
                    }
                    json = GsonUtil.getGson().toJson((JsonElement) jsonObject2);
                    Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.fra.sea322", "ghinwotra5", "java/lang/Exception", ProfileManager.VERSION);
                    if (transEventExtra == null) {
                    }
                }
            } else {
                if (transEventExtra == null) {
                    transEventExtra = "";
                }
                json = transEventExtra;
            }
            searchResultParam.setTransEventExtra(json);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchResultFragment, X.InterfaceC1163280gGh
    public final boolean Fo(boolean z, boolean z2) {
        PromptData promptData;
        String keyword;
        String schema;
        String schema2;
        String strLJJJJZ;
        String enterFromSecond;
        String keyword2;
        boolean z3;
        String str;
        LogPbBean logPb;
        LogPbBean logPb2;
        NextLiveData<Integer> nextLiveDataYl1;
        Integer value;
        NextLiveData<Integer> nextLiveDataYl12;
        Integer value2;
        EcomSearchPathHintCard ecomSearchPathHintCard;
        if (getActivity() instanceof SearchResultForCommodityActivity) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.activity.SearchResultForCommodityActivity");
            SearchResultForCommodityActivity searchResultForCommodityActivity = (SearchResultForCommodityActivity) activity;
            SuspensionItemsSection suspensionItemsSection = searchResultForCommodityActivity.f11991O;
            if (suspensionItemsSection != null && (ecomSearchPathHintCard = suspensionItemsSection.getEcomSearchPathHintCard()) != null) {
                promptData = ecomSearchPathHintCard.getPromptData();
            } else {
                promptData = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("keyword = ");
            sb.append(MV());
            sb.append(", resultKeyword = ");
            SearchResultParam searchResultParamLJJ = LJJ();
            if (searchResultParamLJJ != null) {
                keyword = searchResultParamLJJ.getKeyword();
            } else {
                keyword = null;
            }
            sb.append(keyword);
            Logger.d("EcSearchTraining", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onBackPressed schema = ");
            if (promptData != null) {
                schema = promptData.getSchema();
            } else {
                schema = null;
            }
            sb2.append(schema);
            Logger.d("EcSearchTraining", StringBuilderCache.release(sb2));
            if (promptData != null && (schema2 = promptData.getSchema()) != null && schema2.length() != 0) {
                C1BTA c1bta = C1BTA.LIZIZ;
                if (c1bta.LJIIJ("homepage_mall", "homepage_home") || c1bta.LJIIJ("homepage_mall", "homepage_bottom")) {
                    this.T4 = true;
                    EventCenter.registerJsEventSubscriber("ecom_search_float_close_event", this.U4);
                    String schema3 = promptData.getSchema();
                    if (schema3 == null) {
                        schema3 = "";
                    }
                    C1440650nU4 c1440650nU4 = new C1440650nU4(schema3);
                    EcommerceService.LIZ.getClass();
                    EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
                    if (ecommerceServiceLIZIZ != null) {
                        strLJJJJZ = ecommerceServiceLIZIZ.LJJJJZ(searchResultForCommodityActivity);
                    } else {
                        strLJJJJZ = null;
                    }
                    c1440650nU4.LIZLLL("enter_from", strLJJJJZ);
                    SearchEnterParam searchEnterParamLJIJJLI = C1168140gOX.LJIJJLI(searchResultForCommodityActivity);
                    if (searchEnterParamLJIJJLI != null) {
                        enterFromSecond = searchEnterParamLJIJJLI.getEnterFromSecond();
                    } else {
                        enterFromSecond = null;
                    }
                    c1440650nU4.LIZLLL("enter_from_second", enterFromSecond);
                    SearchResultParam searchResultParamLJJ2 = LJJ();
                    if (searchResultParamLJJ2 != null) {
                        keyword2 = searchResultParamLJJ2.getKeyword();
                    } else {
                        keyword2 = null;
                    }
                    c1440650nU4.LIZLLL("search_keyword", keyword2);
                    SearchIntermediateViewModel searchIntermediateViewModel = this.A;
                    if (searchIntermediateViewModel != null && (nextLiveDataYl12 = searchIntermediateViewModel.yl1()) != null && (value2 = nextLiveDataYl12.getValue()) != null && value2.intValue() == 1) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    String str2 = ProfileManager.VERSION;
                    if (!z3) {
                        str = "0";
                    } else {
                        str = ProfileManager.VERSION;
                    }
                    c1440650nU4.LIZLLL("is_middle_page_showing", str);
                    SearchIntermediateViewModel searchIntermediateViewModel2 = this.A;
                    if (searchIntermediateViewModel2 == null || (nextLiveDataYl1 = searchIntermediateViewModel2.yl1()) == null || (value = nextLiveDataYl1.getValue()) == null || value.intValue() != 2) {
                        str2 = "0";
                    }
                    c1440650nU4.LIZLLL("is_sug_page_showing", str2);
                    SuspensionItemsSection suspensionItemsSection2 = searchResultForCommodityActivity.f11991O;
                    if (suspensionItemsSection2 != null && (logPb = suspensionItemsSection2.getLogPb()) != null) {
                        Gson gson = new Gson();
                        SuspensionItemsSection suspensionItemsSection3 = searchResultForCommodityActivity.f11991O;
                        if (suspensionItemsSection3 != null) {
                            logPb2 = suspensionItemsSection3.getLogPb();
                        } else {
                            logPb2 = null;
                        }
                        c1440650nU4.LIZLLL("log_pb", GsonProtectorUtils.toJson(gson, logPb2));
                        c1440650nU4.LIZLLL("impr_id", logPb.getImprId());
                        c1440650nU4.LIZLLL("search_id", logPb.getImprId());
                    }
                    SmartRouter.buildRoute(searchResultForCommodityActivity, c1440650nU4.LJ()).open();
                    searchResultForCommodityActivity.f11991O = null;
                    return true;
                }
            }
        }
        return super.Fo(z, z2);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchResultFragment, com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        float f;
        ViewGroup viewGroup;
        Drawable normalSearchBoxBg;
        NextLiveData<Integer> nextLiveDataYl1;
        String enterFromSecond;
        Intrinsics.checkNotNullParameter(view, "view");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.K4 = C1163990gHq.LIZ(activity);
        }
        super.onViewCreated(view, bundle);
        SearchEnterParam searchEnterParamLJIJJLI = C1168140gOX.LJIJJLI(getActivity());
        Resources resources = null;
        if (C1164050gHw.LIZ(searchEnterParamLJIJJLI)) {
            C1164080gHz c1164080gHz = new C1164080gHz();
            c1164080gHz.LIZ = getContext();
            if (searchEnterParamLJIJJLI != null) {
                enterFromSecond = searchEnterParamLJIJJLI.getEnterFromSecond();
            } else {
                enterFromSecond = null;
            }
            c1164080gHz.LIZIZ = enterFromSecond;
            c1164080gHz.LIZJ = this.A;
            PhotoSearchIconShowMobEvent photoSearchIconShowMobEvent = new PhotoSearchIconShowMobEvent();
            c1164080gHz.LIZ(photoSearchIconShowMobEvent);
            photoSearchIconShowMobEvent.post();
            this.L4 = c1164080gHz;
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            SearchIntermediateViewModel searchIntermediateViewModel = this.A;
            if (searchIntermediateViewModel != null && (nextLiveDataYl1 = searchIntermediateViewModel.yl1()) != null) {
                nextLiveDataYl1.observe(activity2, new AObjectS164S0100000_26((Object) this, 7));
            }
            this.S4 = (C1168970gPs) ViewModelProviders.of(activity2).get(C1168970gPs.class);
        }
        if ((getActivity() instanceof SearchResultForCommodityActivity) && (viewGroup = this.f9497Y) != null) {
            ViewGroup.LayoutParams layoutParams2 = viewGroup.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            SearchNewDesignEraAB searchNewDesignEraAB = SearchNewDesignEraAB.INSTANCE;
            if (searchNewDesignEraAB.enable()) {
                ECSearchAmbientOptAB eCSearchAmbientOptAB = ECSearchAmbientOptAB.LIZ;
                String enterFrom = getEnterFrom();
                eCSearchAmbientOptAB.getClass();
                normalSearchBoxBg = ECSearchAmbientOptAB.LIZIZ(enterFrom);
            } else {
                normalSearchBoxBg = ECSearchAmbientOptAB.LIZ.getNormalSearchBoxBg(null, null);
            }
            viewGroup.setBackground(normalSearchBoxBg);
            searchNewDesignEraAB.enable();
        }
        this.N4 = true;
        SearchNewDesignEraAB searchNewDesignEraAB2 = SearchNewDesignEraAB.INSTANCE;
        if (searchNewDesignEraAB2.enable()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ka__res_0x7f0a4648);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                Context context = getContext();
                if (searchNewDesignEraAB2.enable()) {
                    f = 10.0f;
                } else {
                    f = 8.0f;
                }
                marginLayoutParams.setMarginStart((int) UIUtils.dip2Px(context, f));
            }
            if (C1163800gHX.LIZ(cX())) {
                this.R4 = C1170630gSY.LIZ;
                C1170630gSY.LIZ = null;
                final SmartImageView smartImageView = new SmartImageView(getContext());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jww).setBackgroundColor(0);
                smartImageView.setVisibility(0);
                if (view instanceof FrameLayout) {
                    ((ViewGroup) view).addView(smartImageView, 0);
                }
                ViewGroup.LayoutParams layoutParams3 = smartImageView.getLayoutParams();
                int screenWidth = UIUtils.getScreenWidth(getContext());
                float fDip2Px = UIUtils.dip2Px(getContext(), 12.0f);
                if (layoutParams3 != null) {
                    layoutParams3.width = screenWidth;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams3);
                Context context2 = getContext();
                if (context2 != null) {
                    resources = context2.getResources();
                }
                GenericDraweeHierarchy genericDraweeHierarchyBuild = new GenericDraweeHierarchyBuilder(resources).build();
                RoundingParams roundingParams = new RoundingParams();
                roundingParams.setCornersRadii(fDip2Px, fDip2Px, 0.0f, 0.0f);
                genericDraweeHierarchyBuild.setRoundingParams(roundingParams);
                smartImageView.setHierarchy(genericDraweeHierarchyBuild);
                ViewGroup viewGroup2 = this.f9497Y;
                if (viewGroup2 != null) {
                    TimonTransmit.android_view_View_post(viewGroup2, new Runnable() { // from class: X.0gI4
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C1170640gSZ c1170640gSZLIZIZ;
                            int bottom;
                            InterfaceC1164140gI5 interfaceC1164140gI5;
                            MutableLiveData<C1170640gSZ> mutableLiveDataLIZ;
                            MutableLiveData<C1170640gSZ> mutableLiveDataLIZ2;
                            InterfaceC1164140gI5 interfaceC1164140gI52 = this.a.R4;
                            if (interfaceC1164140gI52 == null || (c1170640gSZLIZIZ = interfaceC1164140gI52.LIZJ()) == null) {
                                c1170640gSZLIZIZ = C1170630gSY.LIZIZ();
                            }
                            InterfaceC1164140gI5 interfaceC1164140gI53 = this.a.R4;
                            C1170640gSZ value = null;
                            if (interfaceC1164140gI53 != null && (mutableLiveDataLIZ2 = interfaceC1164140gI53.LIZ()) != null) {
                                value = mutableLiveDataLIZ2.getValue();
                            }
                            if (this.a.f9497Y != null) {
                                bottom = (int) (r0.getBottom() + UIUtils.dip2Px(this.a.getContext(), 20.0f));
                            } else {
                                bottom = 0;
                            }
                            SearchResultCommodityFragment searchResultCommodityFragment = this.a;
                            C1168970gPs c1168970gPs = searchResultCommodityFragment.S4;
                            if (c1168970gPs != null) {
                                c1168970gPs.Yk1(smartImageView, searchResultCommodityFragment.l, searchResultCommodityFragment.f9480m, c1170640gSZLIZIZ, value, searchResultCommodityFragment.getActivity(), bottom, this.a.R4);
                            }
                            if (value == null) {
                                SearchResultCommodityFragment searchResultCommodityFragment2 = this.a;
                                SmartImageView smartImageView2 = smartImageView;
                                if (searchResultCommodityFragment2.isViewValid() && (interfaceC1164140gI5 = searchResultCommodityFragment2.R4) != null && (mutableLiveDataLIZ = interfaceC1164140gI5.LIZ()) != null) {
                                    mutableLiveDataLIZ.observe(searchResultCommodityFragment2.getViewLifecycleOwner(), new C509730Js8(new ALambdaS249S0300000_26(c1170640gSZLIZIZ, searchResultCommodityFragment2, smartImageView2, 2)));
                                }
                            }
                        }
                    });
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchResultFragment
    public final void AX(int i, String searchKeyword, String rawQuery) {
        Intrinsics.checkNotNullParameter(searchKeyword, "searchKeyword");
        Intrinsics.checkNotNullParameter(rawQuery, "rawQuery");
        SearchWordsMobEvent searchWordsMobEvent = new SearchWordsMobEvent();
        searchWordsMobEvent.LJJJJI("clear");
        searchWordsMobEvent.LJJZ(searchKeyword);
        searchWordsMobEvent.LJZ(rawQuery);
        searchWordsMobEvent.LLIIJLIL(Integer.valueOf(i));
        searchWordsMobEvent.post();
    }
}
