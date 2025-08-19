package kotlin.jvm.internal;

import X.C0Z16;
import X.C1025120cfr;
import X.C1167760gNv;
import X.C1178580gfN;
import X.C1184690gpE;
import X.C1184720gpH;
import X.C1200430hEc;
import X.C1200460hEf;
import X.C1200500hEj;
import X.C1209970hU0;
import X.C1210020hU5;
import X.C1212000hXH;
import X.C177800fV;
import X.C1IUN;
import X.C898510Z6o;
import X.InterfaceC1218860hiL;
import X.InterfaceC1218880hiN;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeExecutor;
import com.ss.android.ugc.aweme.feed.desc.VideoDescConstants$Status;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelViewModel;
import com.ss.android.ugc.aweme.feed.detail_page_panel.pause.quick.DPPPanelHeaderPresenter;
import com.ss.android.ugc.aweme.feed.detail_page_panel.pause.view.DetailPagePausePanelLayout;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.quick.presenter.ClickDescFeedLayerMaskScrollPresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.vm.SearchVTagViewModel;
import com.ss.android.ugc.aweme.helper.ambient.SearchTabStatusViewModel;
import com.ss.android.ugc.aweme.helper.ambient.TabInfo;
import com.ss.android.ugc.aweme.hotspot.hotsearch.model.HotSearchStruct;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.entity.SearchAiEntityViewModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.entity.module.SearchAiEntityDataHandlerModule;
import com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.ui.SearchTagView;
import com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.ui.SearchTagViewGroup;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchModeBtnClickMobEvent;
import com.ss.android.ugc.aweme.search.model.FusionCardData;
import com.ss.android.ugc.aweme.search.model.HotSearchAwemeListModel;
import com.ss.android.ugc.aweme.search.model.SearchAIData;
import com.ss.android.ugc.aweme.search.visualsearch.searchvtag.SearchVTagInfo;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KClass;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public class ALambdaS104S0400000_26 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS104S0400000_26 aLambdaS104S0400000_26, Object obj) {
        DetailPagePausePanelLayout.DetailPagePausePanelState value;
        QArchLiveData<DetailPagePausePanelLayout.DetailPagePausePanelState> qArchLiveData;
        DetailPagePausePanelLayout.DetailPagePausePanelState detailPagePausePanelState = (DetailPagePausePanelLayout.DetailPagePausePanelState) obj;
        if (detailPagePausePanelState == DetailPagePausePanelLayout.DetailPagePausePanelState.STATE_SETTLING) {
            TextView textView = (TextView) aLambdaS104S0400000_26.l2;
            View view = (View) aLambdaS104S0400000_26.l0;
            TextView textView2 = (TextView) aLambdaS104S0400000_26.l1;
            DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ = ((DPPPanelHeaderPresenter) aLambdaS104S0400000_26.l3).LJJJJZ();
            if (detailPagePanelViewModelLJJJJZ != null && (qArchLiveData = detailPagePanelViewModelLJJJJZ.v) != null) {
                value = qArchLiveData.getValue();
            } else {
                value = null;
            }
            DPPPanelHeaderPresenter.LJJJLL(textView, view, textView2, value);
        } else {
            DPPPanelHeaderPresenter.LJJJLL((TextView) aLambdaS104S0400000_26.l2, (View) aLambdaS104S0400000_26.l0, (TextView) aLambdaS104S0400000_26.l1, detailPagePausePanelState);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS104S0400000_26 aLambdaS104S0400000_26, Object obj) {
        SearchAiEntityViewModel.EvaluationTab it = (SearchAiEntityViewModel.EvaluationTab) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RespHandler.onRefresh, onTabCheck: ");
        sb.append(it);
        C1200500hEj.LIZIZ("SearchAiEntityDataHM", StringBuilderCache.release(sb));
        int i = C1210020hU5.LIZ[it.ordinal()];
        if (i != 1) {
            if (i == 2) {
                ((SearchAiEntityDataHandlerModule) aLambdaS104S0400000_26.l2).I0(2);
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            ((SearchAiEntityDataHandlerModule) aLambdaS104S0400000_26.l2).I0(1);
        }
        ((C1209970hU0) aLambdaS104S0400000_26.l3).LIZJ((C898510Z6o) aLambdaS104S0400000_26.l0, (SearchAiEntityViewModel) aLambdaS104S0400000_26.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS104S0400000_26 aLambdaS104S0400000_26, Object obj) {
        Map<String, Object> linkedHashMap;
        FusionCardData fusionCardData;
        SearchAIData searchAIData;
        FeedStructModel struct = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(struct, "struct");
        if (((C1200460hEf) aLambdaS104S0400000_26.l3).O0(struct)) {
            C1200430hEc c1200430hEc = new C1200430hEc(((C0Z16) aLambdaS104S0400000_26.l1).LJ, (C1184690gpE) aLambdaS104S0400000_26.l2, System.currentTimeMillis());
            BusinessDataItem businessDataItem = struct.getBusinessDataItem();
            Object data = null;
            if (businessDataItem != null) {
                data = businessDataItem.getData();
            }
            if (!(data instanceof FusionCardData) || (fusionCardData = (FusionCardData) data) == null || (searchAIData = fusionCardData.getSearchAIData()) == null || (linkedHashMap = searchAIData.getRealTimeReq()) == null) {
                linkedHashMap = new LinkedHashMap<>();
            }
            if (C177800fV.LIZ) {
                ((C1200460hEf) aLambdaS104S0400000_26.l3).J0((C898510Z6o) aLambdaS104S0400000_26.l0, struct, c1200430hEc, linkedHashMap);
                C1212000hXH.LIZIZ();
                ((C1200460hEf) aLambdaS104S0400000_26.l3).P0();
            } else {
                ((C1200460hEf) aLambdaS104S0400000_26.l3).P0();
                ((C1200460hEf) aLambdaS104S0400000_26.l3).J0((C898510Z6o) aLambdaS104S0400000_26.l0, struct, c1200430hEc, linkedHashMap);
            }
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS104S0400000_26 aLambdaS104S0400000_26, Object obj) {
        String string;
        String imprId;
        String imprId2;
        Object obj2;
        String str = (String) obj;
        AhaUtil.Companion.getClass();
        HotSearchStruct hotSearchStruct = (HotSearchStruct) Json.INSTANCE.fromJson(str, HotSearchStruct.class);
        HotSearchAwemeListModel hotSearchAwemeListModel = (HotSearchAwemeListModel) aLambdaS104S0400000_26.l1;
        String key = ((InterfaceC1218860hiL) aLambdaS104S0400000_26.l3).getKey();
        List<Aweme> awemeList = hotSearchStruct.getAwemeList();
        if (awemeList == null) {
            awemeList = CollectionsKt__CollectionsKt.emptyList();
        }
        hotSearchAwemeListModel.setData(key, awemeList);
        Map<String, Object> params = ((InterfaceC1218860hiL) aLambdaS104S0400000_26.l3).getParams();
        if (params != null && (obj2 = params.get("theme_id")) != null) {
            string = obj2.toString();
        } else {
            string = null;
        }
        if (Intrinsics.areEqual(string, "0")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("in getHotSearchStringApi tab_id is 0 params from JSB is ");
            sb.append(((InterfaceC1218860hiL) aLambdaS104S0400000_26.l3).getParams());
            sb.append(", params send to server is ");
            sb.append((HashMap) aLambdaS104S0400000_26.l2);
            sb.append(", log_pb is ");
            LogPbBean logPb = hotSearchStruct.getLogPb();
            if (logPb != null) {
                imprId2 = logPb.getImprId();
            } else {
                imprId2 = null;
            }
            sb.append(imprId2);
            ALog.i("LoadHotSpotDataMethod", StringBuilderCache.release(sb));
        }
        List<Aweme> awemeList2 = hotSearchStruct.getAwemeList();
        if (awemeList2 == null || awemeList2.isEmpty()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("in getHotSearchStringApi awemeList is empty params from JSB is ");
            sb2.append(((InterfaceC1218860hiL) aLambdaS104S0400000_26.l3).getParams());
            sb2.append(", params send to server is ");
            sb2.append((HashMap) aLambdaS104S0400000_26.l2);
            sb2.append(", log_pb is ");
            LogPbBean logPb2 = hotSearchStruct.getLogPb();
            if (logPb2 != null) {
                imprId = logPb2.getImprId();
            } else {
                imprId = null;
            }
            sb2.append(imprId);
            ALog.i("LoadHotSpotDataMethod", StringBuilderCache.release(sb2));
        }
        CompletionBlock completionBlock = (CompletionBlock) aLambdaS104S0400000_26.l0;
        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1218880hiN.class));
        ((InterfaceC1218880hiN) xBaseModelCreateXModel).setDetail(str);
        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ba A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$5(kotlin.jvm.internal.ALambdaS104S0400000_26 r11, java.lang.Object r12) {
        /*
            r8 = r12
            com.ss.ugc.android.cachalot.core.model.FeedStructModel r8 = (com.ss.ugc.android.cachalot.core.model.FeedStructModel) r8
            java.lang.String r0 = "struct"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.Object r0 = r11.l3
            X.0hEf r0 = (X.C1200460hEf) r0
            boolean r0 = r0.O0(r8)
            if (r0 == 0) goto Lc1
            com.ss.ugc.android.cachalot.core.model.FeedModel r0 = r8.getFeedModel()
            com.google.gson.JsonObject r1 = r0.getLog()
            r3 = 0
            if (r1 == 0) goto Lbe
            java.lang.String r0 = "search_id"
            com.google.gson.JsonElement r0 = r1.get(r0)
            if (r0 == 0) goto Lbe
            java.lang.String r6 = r0.getAsString()
            r2 = 1
            if (r6 == 0) goto Lbe
            int r0 = r6.length()
            if (r0 == 0) goto Lbe
            X.0hEc r9 = new X.0hEc
            java.lang.Object r0 = r11.l1
            X.0gpH r0 = (X.C1184720gpH) r0
            X.0gpE r0 = r0.LIZJ
            X.0Z0P r5 = r0.LIZIZ
            java.lang.Object r4 = r11.l2
            X.0gpE r4 = (X.C1184690gpE) r4
            long r0 = java.lang.System.currentTimeMillis()
            r9.<init>(r5, r4, r0)
            com.ss.ugc.android.cachalot.core.model.BusinessDataItem r0 = r8.getBusinessDataItem()
            if (r0 == 0) goto Lbc
            java.lang.Object r1 = r0.getData()
        L51:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.search.model.FusionCardData
            if (r0 == 0) goto L65
            com.ss.android.ugc.aweme.search.model.FusionCardData r1 = (com.ss.android.ugc.aweme.search.model.FusionCardData) r1
            if (r1 == 0) goto L65
            com.ss.android.ugc.aweme.search.model.SearchAIData r0 = r1.getSearchAIData()
            if (r0 == 0) goto L65
            java.util.Map r10 = r0.getRealTimeReq()
            if (r10 != 0) goto L6a
        L65:
            java.util.LinkedHashMap r10 = new java.util.LinkedHashMap
            r10.<init>()
        L6a:
            java.lang.Object r5 = r11.l3
            X.0hEf r5 = (X.C1200460hEf) r5
            java.lang.Object r7 = r11.l0
            X.0Z6o r7 = (X.C898510Z6o) r7
            X.0ZHL r0 = r5.B0()
            if (r0 == 0) goto Lb7
            X.0YAt r1 = r0.LIZLLL
            if (r1 == 0) goto Lb7
            java.util.Map<java.lang.String, com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder> r0 = r5.e
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r4 = r0.get(r6)
            com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder r4 = (com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder) r4
            if (r4 != 0) goto L93
            com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder r4 = r5.M0(r6, r7, r8, r9, r10)
            if (r4 == 0) goto Lb7
            java.util.Map<java.lang.String, com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder> r0 = r5.e
            r0.put(r6, r4)
        L93:
            r4.E = r2
            java.util.List r0 = r1.LIZIZ()
            java.util.Iterator r2 = r0.iterator()
        L9d:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lba
            java.lang.Object r1 = r2.next()
            boolean r0 = r1 instanceof X.InterfaceC1200440hEd
            if (r0 == 0) goto L9d
        Lab:
            boolean r0 = r1 instanceof X.InterfaceC1200440hEd
            if (r0 == 0) goto Lb0
            r3 = r1
        Lb0:
            X.0hEd r3 = (X.InterfaceC1200440hEd) r3
            if (r3 == 0) goto Lb7
            r3.LLLIILIL(r4)
        Lb7:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            return r0
        Lba:
            r1 = r3
            goto Lab
        Lbc:
            r1 = r3
            goto L51
        Lbe:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            return r0
        Lc1:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS104S0400000_26.invoke$5(kotlin.jvm.internal.ALambdaS104S0400000_26, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS104S0400000_26 aLambdaS104S0400000_26, Object obj) {
        MutableLiveData<Pair<VideoDescConstants$Status, Integer>> mutableLiveData;
        NextLiveData<Pair<String, Boolean>> searchVTagVisible;
        if (((Boolean) obj).booleanValue()) {
            ((SearchTagViewGroup) aLambdaS104S0400000_26.l3).LJIIIZ((SearchVTagInfo) aLambdaS104S0400000_26.l1, (List) aLambdaS104S0400000_26.l2, 0);
            SearchTagViewGroup searchTagViewGroup = (SearchTagViewGroup) aLambdaS104S0400000_26.l3;
            Fragment parentFragment = searchTagViewGroup.c;
            if (parentFragment != null) {
                SearchVTagViewModel searchVTagViewModel = SearchVTagViewModel.Companion.get(parentFragment);
                if (searchVTagViewModel != null && (searchVTagVisible = searchVTagViewModel.getSearchVTagVisible()) != null) {
                    searchVTagVisible.observe(parentFragment, searchTagViewGroup.f12120m);
                }
                if (searchTagViewGroup.a == null) {
                    FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) ViewModelProviders.of(parentFragment).get(FeedItemFragmentVM.class);
                    searchTagViewGroup.a = feedItemFragmentVM;
                    if (feedItemFragmentVM != null && (mutableLiveData = feedItemFragmentVM.L5) != null) {
                        mutableLiveData.observe(parentFragment, searchTagViewGroup.n);
                    }
                }
                if (parentFragment instanceof C1025120cfr) {
                    parentFragment = parentFragment.getParentFragment();
                }
                CleanModeExecutor.INSTANCE.observeHolderClean(parentFragment, searchTagViewGroup.getEnterFrom(), searchTagViewGroup.o);
            }
            ((SearchTagViewGroup) aLambdaS104S0400000_26.l3).setSearchTagViews((List) aLambdaS104S0400000_26.l2);
        } else {
            List<SearchTagView> list = ((SearchTagViewGroup) aLambdaS104S0400000_26.l3).e;
            if (list != null) {
                list.clear();
            }
        }
        ((Function1) aLambdaS104S0400000_26.l0).invoke(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x010a A[PHI: r7
      0x010a: PHI (r7v1 java.lang.String) = (r7v0 java.lang.String), (r7v6 java.lang.String) binds: [B:64:0x0106, B:16:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS104S0400000_26 r12, java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 269
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS104S0400000_26.invoke$1(kotlin.jvm.internal.ALambdaS104S0400000_26, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS104S0400000_26 aLambdaS104S0400000_26, Object obj) {
        String str;
        int i;
        final boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String str2 = null;
        if (zBooleanValue) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS104S0400000_26.l0, R.id.w1p);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                GradientDrawable gradientDrawable = (GradientDrawable) aLambdaS104S0400000_26.l2;
                ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.w1s);
                if (imageView != null) {
                    imageView.setImageResource(R.drawable.__res_0x7f082b95);
                    imageView.setVisibility(0);
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(gradientDrawable);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS104S0400000_26.l0, R.id.w1r);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, R.id.w1s);
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackground(null);
            }
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS104S0400000_26.l0, R.id.w1r);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                GradientDrawable gradientDrawable2 = (GradientDrawable) aLambdaS104S0400000_26.l2;
                ImageView imageView3 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, R.id.w1s);
                if (imageView3 != null) {
                    imageView3.setImageResource(R.drawable.__res_0x7f082b95);
                    imageView3.setVisibility(0);
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setBackground(gradientDrawable2);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS104S0400000_26.l0, R.id.w1p);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                ImageView imageView4 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, R.id.w1s);
                if (imageView4 != null) {
                    imageView4.setVisibility(8);
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setBackground(null);
            }
        }
        C1167760gNv c1167760gNv = (C1167760gNv) aLambdaS104S0400000_26.l3;
        if (!c1167760gNv.LIZIZ().Fl1()) {
            if (zBooleanValue) {
                str = "deep_thinking";
            } else {
                str = LiveAudienceAvatarConfig.DEFAULT;
            }
            ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
            if (iSearchCommonMobParamProviderLIZ != null) {
                TabInfo value = ((SearchTabStatusViewModel) c1167760gNv.LJJIJ.getValue()).Zk1().getValue();
                if (value != null) {
                    i = value.LIZ;
                } else {
                    i = 0;
                }
                SearchCommonMobParam searchCommonMobParamLJII = iSearchCommonMobParamProviderLIZ.LJII(i);
                if (searchCommonMobParamLJII != null) {
                    str2 = searchCommonMobParamLJII.LIZ;
                }
            }
            SearchModeBtnClickMobEvent searchModeBtnClickMobEvent = new SearchModeBtnClickMobEvent(0);
            searchModeBtnClickMobEvent.LJJI("btn_type", str);
            searchModeBtnClickMobEvent.LJJLL(str2);
            String searchSessionId = C1IUN.LIZJ.getSearchSessionId();
            Intrinsics.checkNotNullParameter(searchSessionId, "searchSessionId");
            searchModeBtnClickMobEvent.LJJI("search_session_id", searchSessionId);
            searchModeBtnClickMobEvent.LJJI("enter_page_type", "middle_page");
            searchModeBtnClickMobEvent.LJJIIJ("a1128.b9768.c085726.d0");
            searchModeBtnClickMobEvent.post();
        }
        View view = (View) aLambdaS104S0400000_26.l0;
        final C1167760gNv c1167760gNv2 = (C1167760gNv) aLambdaS104S0400000_26.l3;
        final DuxPopover duxPopover = (DuxPopover) aLambdaS104S0400000_26.l1;
        return Boolean.valueOf(TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0gGP
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                c1167760gNv2.LIZIZ().bl1().setValue(Boolean.valueOf(zBooleanValue));
                C1167760gNv c1167760gNv3 = c1167760gNv2;
                int i2 = c1167760gNv3.LJIIJJI;
                if (i2 != 0) {
                    if (i2 == 2 || i2 == 3) {
                        c1167760gNv3.LIZIZ().Nl1(2);
                    }
                } else {
                    c1167760gNv3.LIZIZ().al1().setValue(Boolean.valueOf(zBooleanValue));
                    c1167760gNv2.LIZIZ().cl1().setValue(Boolean.valueOf(zBooleanValue));
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
            }
        }, 200L));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS104S0400000_26(StaggeredGridLayoutManager staggeredGridLayoutManager, StaggeredGridLayoutManager staggeredGridLayoutManager2, ClickDescFeedLayerMaskScrollPresenter clickDescFeedLayerMaskScrollPresenter, List<? extends Aweme> list, RecyclerView recyclerView) {
        super(1);
        this.$t = recyclerView;
        this.l1 = staggeredGridLayoutManager;
        this.l3 = staggeredGridLayoutManager2;
        this.l0 = clickDescFeedLayerMaskScrollPresenter;
        this.l2 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS104S0400000_26(SearchAiEntityDataHandlerModule searchAiEntityDataHandlerModule, C1209970hU0 c1209970hU0, C898510Z6o c898510Z6o, SearchAiEntityViewModel searchAiEntityViewModel, int i) {
        super(1);
        this.$t = i;
        this.l2 = searchAiEntityDataHandlerModule;
        this.l3 = c1209970hU0;
        this.l0 = c898510Z6o;
        this.l1 = searchAiEntityViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS104S0400000_26(HotSearchAwemeListModel hotSearchAwemeListModel, HotSearchAwemeListModel hotSearchAwemeListModel2, InterfaceC1218860hiL interfaceC1218860hiL, HashMap<String, String> map, CompletionBlock<InterfaceC1218880hiN> completionBlock) {
        super(1);
        this.$t = completionBlock;
        this.l1 = hotSearchAwemeListModel;
        this.l3 = hotSearchAwemeListModel2;
        this.l2 = interfaceC1218860hiL;
        this.l0 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS104S0400000_26(C1200460hEf c1200460hEf, C0Z16 c0z16, C1184690gpE c1184690gpE, C898510Z6o c898510Z6o, int i) {
        super(1);
        this.$t = i;
        this.l3 = c1200460hEf;
        this.l1 = c0z16;
        this.l2 = c1184690gpE;
        this.l0 = c898510Z6o;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS104S0400000_26(SearchTagViewGroup searchTagViewGroup, SearchTagViewGroup searchTagViewGroup2, SearchVTagInfo searchVTagInfo, List<SearchTagView> list, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l3 = searchTagViewGroup;
        this.l1 = searchTagViewGroup2;
        this.l2 = searchVTagInfo;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS104S0400000_26(DPPPanelHeaderPresenter dPPPanelHeaderPresenter, TextView textView, View view, TextView textView2, int i) {
        super(1);
        this.$t = i;
        this.l3 = dPPPanelHeaderPresenter;
        this.l2 = textView;
        this.l0 = view;
        this.l1 = textView2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS104S0400000_26(C1200460hEf c1200460hEf, C1200460hEf c1200460hEf2, C1184720gpH<C898510Z6o> c1184720gpH, C1184690gpE c1184690gpE, C898510Z6o c898510Z6o) {
        super(1);
        this.$t = c898510Z6o;
        this.l3 = c1200460hEf;
        this.l1 = c1200460hEf2;
        this.l2 = c1184720gpH;
        this.l0 = c1184690gpE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS104S0400000_26(View view, C1167760gNv c1167760gNv, GradientDrawable gradientDrawable, DuxPopover duxPopover, int i) {
        super(1);
        this.$t = i;
        this.l0 = view;
        this.l3 = c1167760gNv;
        this.l2 = gradientDrawable;
        this.l1 = duxPopover;
    }
}
