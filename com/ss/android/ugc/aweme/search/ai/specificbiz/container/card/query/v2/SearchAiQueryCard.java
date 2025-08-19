package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2;

import X.AbstractC1206410hOG;
import X.C09CR;
import X.C0KIM;
import X.C0Z4V;
import X.C0Z4X;
import X.C0Z6S;
import X.C1200530hEm;
import X.C1201570hGS;
import X.C1201890hGy;
import X.C1202560hI3;
import X.C1203130hIy;
import X.C1205140hMD;
import X.C1205550hMs;
import X.C1205590hMw;
import X.C1205740hNB;
import X.C1207240hPb;
import X.C517530KBg;
import X.C517580KBl;
import X.C895680YyB;
import X.C896600Yzf;
import X.C897720Z3n;
import X.C898510Z6o;
import X.InterfaceC1200920hFP;
import X.InterfaceC1206070hNi;
import X.InterfaceC1208200hR9;
import X.InterfaceC887880Ylb;
import X.InterfaceC891850Ys0;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.ies.xbridge.XReadableMap;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.search.ai.EnterMobParams;
import com.ss.android.ugc.aweme.search.ai.data.AiStatusRecordInfo;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiViewModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.AiQueryCardState;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.SearchAiQueryData;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.module.AiQueryRootModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.viewmodule.QueryBindingStateViewModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.data.AiDataHolderViewModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchAiModuleShow;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.api.ICachalotCard;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* loaded from: classes20.dex */
public final class SearchAiQueryCard extends AbstractC1206410hOG<SearchAiQueryData> implements InterfaceC1200920hFP, InterfaceC1206070hNi {
    public SearchAiQueryData o;

    @Override // X.InterfaceC1206070hNi
    public final SearchAiQueryData LIZ() {
        return this.o;
    }

    @Override // X.InterfaceC1206070hNi
    public final InterfaceC1208200hR9 LJII() {
        return (InterfaceC1208200hR9) getContext().LIZLLL(InterfaceC1208200hR9.class);
    }

    @Override // X.InterfaceC1206070hNi
    public final AiQueryCardState LJJIL() {
        AiQueryCardState aiQueryCardState;
        QueryBindingStateViewModel queryBindingStateViewModelLJJZZI = LJJZZI();
        if (queryBindingStateViewModelLJJZZI == null || (aiQueryCardState = queryBindingStateViewModelLJJZZI.b) == null) {
            return AiQueryCardState.LOADING;
        }
        return aiQueryCardState;
    }

    @Override // X.InterfaceC1206070hNi
    @Deprecated(message = "目前是通过 Activity 获取，仅 AI 搜主 bot 可使用，详见 [AiCommonAbilityViewModel.getViewModel(activity)]")
    public final C1205140hMD LJJJJIZL() {
        C0Z4V c0z4vLJJZ = LJJZ();
        if (c0z4vLJJZ != null) {
            return c0z4vLJJZ.b;
        }
        return null;
    }

    public final QueryBindingStateViewModel LJJZZI() {
        return (QueryBindingStateViewModel) C09CR.LIZ(this.l, QueryBindingStateViewModel.class);
    }

    @Override // X.InterfaceC1206070hNi
    public final C1200530hEm LIZLLL() {
        FragmentActivity fragmentActivity;
        Context context = getContext().LIZJ;
        if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null) {
            return null;
        }
        return C895680YyB.LIZ(fragmentActivity);
    }

    @Override // X.InterfaceC1206070hNi
    public final C1201570hGS LJJIIJZLJL() {
        FragmentActivity fragmentActivity;
        Context context = getContext().LIZJ;
        if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null) {
            return null;
        }
        return C0KIM.LIZ(fragmentActivity);
    }

    @Override // X.InterfaceC1206070hNi
    public final C1203130hIy LJJIJLIJ() {
        FragmentActivity fragmentActivity;
        Context context = getContext().LIZJ;
        if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null) {
            return null;
        }
        return C897720Z3n.LIZ(fragmentActivity);
    }

    @Override // X.InterfaceC1206070hNi
    @Deprecated(message = "仅 AI 搜主 bot 老框架可使用")
    public final SearchAiViewModel LJJJ() {
        FragmentActivity fragmentActivity;
        Context context = getContext().LIZJ;
        if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null) {
            return null;
        }
        return C517580KBl.LIZ(fragmentActivity);
    }

    @Override // X.AbstractC1206410hOG
    public final QUIModule LJJLIL() {
        CachalotContext context = getContext();
        Intrinsics.checkNotNullParameter(context, "<this>");
        return new AiQueryRootModule((C896600Yzf) context.LIZLLL(C896600Yzf.class));
    }

    public final C0Z4V LJJZ() {
        FragmentActivity fragmentActivity;
        Context context = getContext().LIZJ;
        if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null) {
            return null;
        }
        return C0Z4X.LIZIZ(fragmentActivity);
    }

    @Override // X.AbstractC1206410hOG, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onViewRecycled() throws JSONException {
        super.onViewRecycled();
        QueryBindingStateViewModel queryBindingStateViewModelLJJZZI = LJJZZI();
        if (queryBindingStateViewModelLJJZZI != null) {
            QueryBindingStateViewModel.BindStat newState = QueryBindingStateViewModel.BindStat.ON_VIEW_RECYCLED;
            Intrinsics.checkNotNullParameter(newState, "newState");
            queryBindingStateViewModelLJJZZI.e.setValue(newState);
        }
    }

    @Override // com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard, X.AbstractC893690Yuy, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onAttachedToWindow() {
        List listEmptyList;
        String str;
        String enterFrom;
        FragmentActivity fragmentActivity;
        C1201890hGy c1201890hGyLIZ;
        FragmentActivity fragmentActivity2;
        C1200530hEm c1200530hEmLIZ;
        C1202560hI3 c1202560hI3Yk1;
        EnterMobParams enterMobParams;
        Integer type;
        Object data;
        C1205140hMD c1205140hMD;
        InterfaceC887880Ylb<Object, C898510Z6o> interfaceC887880YlbLJII;
        C898510Z6o c898510Z6oH;
        List<FeedStructModel> flatList;
        AiCardClientDataHolder localData;
        C1205590hMw c1205590hMwLIZIZ;
        AiStatusRecordInfo aiStatusRecordInfo;
        AiCardClientDataHolder localData2;
        AiStatusRecordInfo aiStatusRecordInfoLJII;
        SearchAiQueryData searchAiQueryData;
        AiCardClientDataHolder localData3;
        AiStatusRecordInfo aiStatusRecordInfoLJII2;
        super.onAttachedToWindow();
        SearchAiQueryData searchAiQueryData2 = this.o;
        if (searchAiQueryData2 != null && (localData2 = searchAiQueryData2.getLocalData()) != null && (aiStatusRecordInfoLJII = localData2.LJII()) != null && aiStatusRecordInfoLJII.getTs_show_query() == 0 && (searchAiQueryData = this.o) != null && (localData3 = searchAiQueryData.getLocalData()) != null && (aiStatusRecordInfoLJII2 = localData3.LJII()) != null) {
            aiStatusRecordInfoLJII2.setTs_show_query(System.currentTimeMillis());
        }
        SearchAiQueryData searchAiQueryData3 = this.o;
        if (searchAiQueryData3 != null && (localData = searchAiQueryData3.getLocalData()) != null && (c1205590hMwLIZIZ = localData.LIZIZ()) != null && (aiStatusRecordInfo = c1205590hMwLIZIZ.LIZ) != null) {
            aiStatusRecordInfo.setTs_show_query(C1205550hMs.LJI(Long.valueOf(aiStatusRecordInfo.getTs_show_query())));
        }
        C0Z4V c0z4vLJJZ = LJJZ();
        if (c0z4vLJJZ == null || (c1205140hMD = c0z4vLJJZ.b) == null || (interfaceC887880YlbLJII = c1205140hMD.LJII()) == null || (c898510Z6oH = interfaceC887880YlbLJII.h()) == null || (flatList = c898510Z6oH.getFlatList()) == null || (listEmptyList = CollectionsKt___CollectionsKt.reversed(flatList)) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        Iterator it = listEmptyList.iterator();
        int i = -1;
        while (true) {
            str = null;
            if (!it.hasNext()) {
                break;
            }
            FeedStructModel feedStructModel = (FeedStructModel) it.next();
            BusinessDataItem businessDataItem = feedStructModel.getBusinessDataItem();
            if (businessDataItem != null && (type = businessDataItem.getType()) != null && type.intValue() == 666779) {
                i++;
                BusinessDataItem businessDataItem2 = feedStructModel.getBusinessDataItem();
                if (businessDataItem2 != null) {
                    data = businessDataItem2.getData();
                } else {
                    data = null;
                }
                if (Intrinsics.areEqual(data, this.o)) {
                    break;
                }
            }
        }
        if (i > 0) {
            SearchAiModuleShow searchAiModuleShow = new SearchAiModuleShow();
            searchAiModuleShow.LJJI("module_name", "ai_chat_history");
            searchAiModuleShow.LJJI("page_name", "ai_chat");
            searchAiModuleShow.LJJLIIJ(Integer.valueOf(i));
            Context context = getContext().LIZJ;
            if ((context instanceof FragmentActivity) && (fragmentActivity2 = (FragmentActivity) context) != null && (c1200530hEmLIZ = C895680YyB.LIZ(fragmentActivity2)) != null && (c1202560hI3Yk1 = c1200530hEmLIZ.Yk1()) != null && (enterMobParams = c1202560hI3Yk1.LIZ) != null) {
                enterFrom = enterMobParams.getEnterFrom();
            } else {
                enterFrom = null;
            }
            searchAiModuleShow.LJJIJIIJI(enterFrom);
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            Context context2 = getContext().LIZJ;
            if ((context2 instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context2) != null && (c1201890hGyLIZ = C0Z6S.LIZ(fragmentActivity)) != null) {
                str = c1201890hGyLIZ.b;
            }
            PageFinder pageFinderVia = PageFinder.via(str);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            searchAiModuleShow.LJJIIZ(btmSDK.createReportParams("a1128.b91781.c0.d0", pageFinderVia));
            searchAiModuleShow.post();
        }
    }

    @Override // X.InterfaceC1206070hNi
    public final ICachalotCard LJJIII(FeedStructModel node) {
        C1205140hMD c1205140hMD;
        InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys0LJIILIIL;
        Intrinsics.checkNotNullParameter(node, "node");
        C0Z4V c0z4vLJJZ = LJJZ();
        if (c0z4vLJJZ != null && (c1205140hMD = c0z4vLJJZ.b) != null && (interfaceC891850Ys0LJIILIIL = c1205140hMD.LJIILIIL()) != null) {
            return interfaceC891850Ys0LJIILIIL.LJJIII(node);
        }
        return null;
    }

    @Override // X.InterfaceC1200920hFP
    public final void LJJIJ(XReadableMap params) {
        Intrinsics.checkNotNullParameter(params, "params");
        QueryBindingStateViewModel queryBindingStateViewModelLJJZZI = LJJZZI();
        if (queryBindingStateViewModelLJJZZI != null) {
            queryBindingStateViewModelLJJZZI.c.setValue(new C1205740hNB(params));
        }
    }

    @Override // X.InterfaceC1206070hNi
    public final boolean LJIJJ(boolean z) {
        AiCardClientDataHolder localData;
        FragmentActivity fragmentActivity;
        AiDataHolderViewModel aiDataHolderViewModelLIZ;
        SearchAiQueryData searchAiQueryData = this.o;
        if (searchAiQueryData != null && (localData = searchAiQueryData.getLocalData()) != null) {
            Context context = getContext().LIZJ;
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (aiDataHolderViewModelLIZ = C517530KBg.LIZ(fragmentActivity)) != null) {
                return aiDataHolderViewModelLIZ.fl1(localData, z);
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1206070hNi
    public final FeedStructModel LJJIJL(Function1<? super FeedStructModel, Boolean> receiver) {
        AiCardClientDataHolder localData;
        FeedStructModel feedStructModel;
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        SearchAiQueryData searchAiQueryData = this.o;
        if (searchAiQueryData != null && (localData = searchAiQueryData.getLocalData()) != null && (feedStructModel = localData.h) != null) {
            feedStructModel.traverseLeafNode(new ALambdaS485S0200000_12(receiver, (Function1<? super FeedStructModel, Boolean>) objectRef, (Ref.ObjectRef<FeedStructModel>) 262));
        }
        return (FeedStructModel) objectRef.element;
    }

    @Override // X.InterfaceC1206070hNi
    public final void LJJL(View view) {
        AiCardClientDataHolder localData;
        FragmentActivity fragmentActivity;
        C1203130hIy c1203130hIyLIZ;
        QueryBindingStateViewModel queryBindingStateViewModelLJJZZI = LJJZZI();
        if (queryBindingStateViewModelLJJZZI != null) {
            AiQueryCardState newState = AiQueryCardState.LOADING;
            Intrinsics.checkNotNullParameter(newState, "newState");
            queryBindingStateViewModelLJJZZI.b = newState;
        }
        if (view != null) {
            view.setVisibility(8);
        }
        SearchAiQueryData searchAiQueryData = this.o;
        if (searchAiQueryData != null && (localData = searchAiQueryData.getLocalData()) != null) {
            Context context = getContext().LIZJ;
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (c1203130hIyLIZ = C897720Z3n.LIZ(fragmentActivity)) != null) {
                c1203130hIyLIZ.b.setValue(Integer.valueOf(localData.a));
            }
        }
    }

    @Override // X.AbstractC1206410hOG, X.AbstractC1207230hPa
    public final void LJJLIIJ(final C1207240hPb<SearchAiQueryData> model) {
        String str;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(model, "model");
        SearchAiQueryData searchAiQueryData = model.c;
        this.o = searchAiQueryData;
        if (searchAiQueryData == null) {
            return;
        }
        if (!SearchTool.LJIIJ()) {
            SearchTool.LJIILJJIL(new Runnable() { // from class: X.03gM
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    super/*X.0hOG*/.LJJLIIJ(model);
                }
            });
        } else {
            super.LJJLIIJ(model);
        }
        Object objLJFF = getContext().LJFF("transition_name");
        if ((objLJFF instanceof String) && (str = (String) objLJFF) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.abc)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setTransitionName(str);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchAiQueryCard(CachalotContext context, ViewGroup parent) {
        super(context, parent);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        QueryBindingStateViewModel queryBindingStateViewModelLJJZZI = LJJZZI();
        if (queryBindingStateViewModelLJJZZI != null) {
            queryBindingStateViewModelLJJZZI.a = this;
        }
    }
}
