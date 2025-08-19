package com.ss.android.ugc.aweme.search.ai.entrance.sidebar;

import X.C0WE3;
import X.C0WE4;
import X.C0WRB;
import X.C0XD3;
import X.C829490WZc;
import X.C849860XFl;
import X.InterfaceC21628319du;
import X.InterfaceC849650XEq;
import Y.ACListenerS57S0100000_20;
import Y.AObjectS158S0100000_20;
import Y.AObserverS250S0100000_20;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.search.entrance.sidebar.model.SearchAiSideBarModel;
import com.ss.android.ugc.aweme.search.entrance.sidebar.module.SearchAiSideBarRootModule;
import com.ss.android.ugc.aweme.search.entrance.sidebar.module.bottom.SearchAiSlideBarBottomBtnUiModule;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarDataViewModel;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes14.dex */
public final class SearchAiSideBarComponent extends BaseSideBarCellComponent {
    public final C849860XFl p;
    public HomeSideBarDataViewModel q;
    public InterfaceC849650XEq<C829490WZc> r;
    public final QUIManager s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f12003t;
    public final Gson u;
    public final Lazy v;

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final boolean LJIJJ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIIZ() {
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ai_chat_button_show", LJJJJL().builder(), "com.ss.android.ugc.aweme.search.ai.entrance.sidebar.SearchAiSideBarComponent", "com.ss.android.ugc.aweme.search.ai.entrance.sidebar.SearchAiSideBarComponent", "mobShow", "()V", "0");
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIIZI() {
        QLiveData<C0WE3> qLiveData;
        FragmentActivity activity = this.a.LIZ.getActivity();
        if (activity != null) {
            this.q = (HomeSideBarDataViewModel) ViewModelProviders.of(activity).get(HomeSideBarDataViewModel.class);
            C0WRB c0wrb = (C0WRB) this.f12003t.getValue();
            if (c0wrb != null && (qLiveData = c0wrb.b) != null) {
                qLiveData.observe(this, new AObserverS250S0100000_20(this, 37));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIL() {
        HomeSideBarDataViewModel homeSideBarDataViewModel = this.q;
        if (homeSideBarDataViewModel != null) {
            homeSideBarDataViewModel.bl1(this.a.LIZJ, this, new AObjectS158S0100000_20(this, 84));
        }
        InterfaceC849650XEq<C829490WZc> interfaceC849650XEq = this.r;
        if (interfaceC849650XEq != null) {
            interfaceC849650XEq.setClickListener(new ACListenerS57S0100000_20(this, 153));
        }
    }

    public final EventMapBuilder LJJJJL() {
        String strCurrentShowTab;
        Aweme selectedAwemeInCurTab;
        String aid;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        String str = "";
        if (bottomTabAbility == null || (strCurrentShowTab = bottomTabAbility.currentShowTab()) == null) {
            strCurrentShowTab = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", strCurrentShowTab);
        InterfaceC21628319du mainPageAbility = EzHomePage.INSTANCE.getMainPageAbility();
        if (mainPageAbility != null && (selectedAwemeInCurTab = mainPageAbility.getSelectedAwemeInCurTab()) != null && (aid = selectedAwemeInCurTab.getAid()) != null) {
            str = aid;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str);
        eventMapBuilderNewBuilder.appendParam("ai_chat_button_position", "sidebar");
        return eventMapBuilderNewBuilder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchAiSideBarComponent(C849860XFl context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.p = context;
        this.s = new QUIManager();
        this.f12003t = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 656));
        Gson gson = GsonHolder.LIZIZ().getGson();
        Intrinsics.checkNotNullExpressionValue(gson, "getGson(...)");
        this.u = gson;
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 655));
    }

    public final void LJJJJLI(String str, String str2) {
        String str3 = str;
        if (str3 == null) {
            str3 = "ai_search_card";
        }
        HomeSideBarServiceProxy homeSideBarServiceProxy = HomeSideBarServiceProxy.INSTANCE;
        C0XD3 c0xd3 = new C0XD3();
        c0xd3.LIZLLL(this.a.LIZJ);
        c0xd3.LIZJ = str3;
        if (str2 == null) {
            str2 = "AI卡片其他区域";
        }
        c0xd3.LIZIZ = str2;
        homeSideBarServiceProxy.mobSideBarCellClick(c0xd3.LIZ(), false, null, null);
        EventMapBuilder eventMapBuilderLJJJJL = LJJJJL();
        eventMapBuilderLJJJJL.appendParam("button_type", StringsKt__StringsJVMKt.replace$default(str3, "ai_search_", "", false, 4, (Object) null));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ai_chat_button_click", eventMapBuilderLJJJJL.builder(), "com.ss.android.ugc.aweme.search.ai.entrance.sidebar.SearchAiSideBarComponent", "com.ss.android.ugc.aweme.search.ai.entrance.sidebar.SearchAiSideBarComponent", "mobClick", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final View LJJIJIIJI(Bundle bundle, ViewGroup viewGroup) {
        ViewGroup viewGroup2;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        InterfaceC849650XEq<C829490WZc> interfaceC849650XEqCreateCardModuleView = HomeSideBarServiceProxy.INSTANCE.createCardModuleView(this.a);
        this.r = interfaceC849650XEqCreateCardModuleView;
        if (viewGroup == null) {
            return null;
        }
        if (interfaceC849650XEqCreateCardModuleView != null) {
            interfaceC849650XEqCreateCardModuleView.LLIL();
        }
        InterfaceC849650XEq<C829490WZc> interfaceC849650XEq = this.r;
        if (interfaceC849650XEq != null) {
            interfaceC849650XEq.y0();
        }
        Object obj = this.r;
        if ((obj instanceof ViewGroup) && (viewGroup2 = (ViewGroup) obj) != null) {
            float f = 12;
            viewGroup2.setPadding(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            SearchAiSideBarModel searchAiSideBarModel = (SearchAiSideBarModel) this.v.getValue();
            if (searchAiSideBarModel != null) {
                QUIManager qUIManager = this.s;
                List list = (List) searchAiSideBarModel.g.getValue();
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new SearchAiSlideBarBottomBtnUiModule((C0WE4) it.next()));
                }
                SearchAiSideBarRootModule searchAiSideBarRootModule = new SearchAiSideBarRootModule(arrayList, viewGroup2);
                Context context = viewGroup2.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                qUIManager.init(searchAiSideBarRootModule, context, this.p.LIZ, true);
                this.s.bind(SearchAiSideBarRootModule.class, searchAiSideBarModel);
            }
        }
        Object obj2 = this.r;
        if (!(obj2 instanceof View)) {
            return null;
        }
        return (View) obj2;
    }
}
