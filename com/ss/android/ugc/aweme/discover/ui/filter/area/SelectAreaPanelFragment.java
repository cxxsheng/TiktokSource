package com.ss.android.ugc.aweme.discover.ui.filter.area;

import X.AbstractViewOnClickListenerC1187620gtx;
import X.C09E0;
import X.C0UYA;
import X.C1182750gm6;
import X.C1187680gu3;
import X.C1187690gu4;
import X.C1187770guC;
import X.C1187950guU;
import X.C1188030guc;
import X.C1188450gvI;
import X.C1EDE;
import X.C850710XIs;
import X.InterfaceC1186710gsU;
import X.InterfaceC1186810gse;
import X.InterfaceC1187200gtH;
import X.InterfaceC1187890guO;
import X.InterfaceC1188120gul;
import X.InterfaceC1188230guw;
import X.InterfaceC1188420gvF;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.panel.BottomSheetBehavior;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bullet.utils.DefaultPathUtils;
import com.ss.android.ugc.aweme.discover.commodity.holder.selects.filters.items.FilterCornerBg;
import com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectInfo;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.SearchRequestTrigger;
import com.ss.android.ugc.aweme.life.service.SearchLifeService;
import com.ss.android.ugc.aweme.search.components.filter.FilterBoard;
import com.ss.android.ugc.aweme.search.filter.component.panel.HeadLineFilterMultiSelectPanel;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class SelectAreaPanelFragment extends BottomSheetDialogFragment implements InterfaceC1186810gse, InterfaceC1186710gsU, SceneInterface {
    public static final C1188450gvI Companion = new Object() { // from class: X.0gvI
    };
    public final Map<String, InterfaceC1187200gtH> houseComponents = MapsKt__MapsKt.mapOf(new Pair("c_dropdown_with_multiple_column", new InterfaceC1187200gtH() { // from class: X.0guH
        @Override // X.InterfaceC1187200gtH
        public final AbstractViewOnClickListenerC1187620gtx LIZ(ViewGroup parent) throws Throwable {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2fe2, null, false);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.in1);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.in2);
            SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.in0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.inw).setVisibility(8);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            return new C1187680gu3(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, smartImageView, textView);
        }
    }), new Pair("c_vertical_line", new InterfaceC1187200gtH() { // from class: X.0gst
        @Override // X.InterfaceC1187200gtH
        public final AbstractViewOnClickListenerC1187620gtx LIZ(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            return C05NH.LIZ(parent);
        }
    }), new Pair("c_head_line", new InterfaceC1187200gtH() { // from class: X.0guK
        @Override // X.InterfaceC1187200gtH
        public final AbstractViewOnClickListenerC1187620gtx LIZ(ViewGroup parent) throws Throwable {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2fe1, parent, false);
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.in1);
            final LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.inx);
            final SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.iny);
            final TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.in2);
            final SmartImageView smartImageView2 = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.in0);
            final FilterCornerBg filterCornerBg = (FilterCornerBg) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.inw);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            return new C1187580gtt(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, linearLayout, smartImageView, smartImageView2, textView, filterCornerBg) { // from class: X.0gua
                public static final /* synthetic */ int s = 0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, linearLayout, smartImageView, smartImageView2, null, textView, filterCornerBg);
                    Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "root");
                }
            };
        }
    }), new Pair("c_default", new InterfaceC1187200gtH() { // from class: X.0gsg
        @Override // X.InterfaceC1187200gtH
        public final AbstractViewOnClickListenerC1187620gtx LIZ(ViewGroup parent) throws Throwable {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2fe1, parent, false);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.in1);
            LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.inx);
            SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.iny);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.in2);
            SmartImageView smartImageView2 = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.in0);
            FilterCornerBg filterCornerBg = (FilterCornerBg) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.inw);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            return new C1187580gtt(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, linearLayout, smartImageView, smartImageView2, null, textView, filterCornerBg);
        }
    }), new Pair("c_dropdown_text_default", SearchLifeService.LJIIJ().LJIIIIZZ()), new Pair("c_address_edit_board", SearchLifeService.LJIIJ().LIZLLL()));
    public CompletionBlock<InterfaceC1187890guO> selectCallback;

    @Override // X.InterfaceC1186710gsU
    public void changeShowFormat(C1182750gm6 param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // X.InterfaceC1186810gse
    public String fetchLabelName() {
        return null;
    }

    @Override // X.InterfaceC1186810gse
    public int getBoardExtraHeight() {
        return 0;
    }

    @Override // X.InterfaceC1186710gsU
    public String getCurrentFormat() {
        return null;
    }

    @Override // X.InterfaceC1186810gse
    public InterfaceC1186710gsU getLayoutFormatSwitch() {
        return this;
    }

    @Override // X.InterfaceC1186810gse
    public InterfaceC1188230guw getMob() {
        return null;
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/discover/ui/filter/area/SelectAreaPanelFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "SelectAreaPanelFragment";
    }

    @Override // X.InterfaceC1186810gse
    public InterfaceC1188120gul getTabFilterAbility() {
        return null;
    }

    @Override // X.InterfaceC1186810gse
    public boolean hasRemoveCard() {
        return false;
    }

    @Override // X.InterfaceC1186810gse
    public boolean needStickFilter(float f) {
        return false;
    }

    @Override // X.InterfaceC1186810gse
    public boolean onRefreshLoading() {
        return false;
    }

    @Override // X.InterfaceC1186810gse
    public void scrollToFilterViewHolder(float f) {
    }

    @Override // X.InterfaceC1186810gse
    public void scrollToSortsViewHolder(float f) {
    }

    @Override // X.InterfaceC1186810gse
    public void scrollWithOffset(float f) {
    }

    @Override // X.InterfaceC1186810gse
    public void setScrollable(boolean z) {
    }

    public final Map<String, InterfaceC1187200gtH> getHouseComponents() {
        return this.houseComponents;
    }

    @Override // X.InterfaceC1186810gse
    public View getContainerView() {
        return getView();
    }

    @Override // X.InterfaceC1186810gse
    public Integer getFilterOffsetPanY(View feedView) {
        Intrinsics.checkNotNullParameter(feedView, "feedView");
        return null;
    }

    public void setAreaSelectCallback(CompletionBlock<InterfaceC1187890guO> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.selectCallback = callback;
    }

    @Override // X.InterfaceC1186810gse
    public void setFilterInfoToast(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d2ff1, (ViewGroup) null);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._1_3_res_0x7f0ab7e3);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.sf5);
        textView.setText(R.string.__res_0x7f1178b2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.mrn), new ACListenerS40S0100000_2(this, 1876));
        dialogOnCreateDialog.setContentView(viewInflate);
        Intrinsics.checkNotNull(viewInflate);
        createAreaFilterView(this, viewInflate);
        View viewFindViewById = dialogOnCreateDialog.findViewById(R.id.ehu);
        if (viewFindViewById != null) {
            viewFindViewById.setBackgroundResource(R.color.transparent);
            BottomSheetBehavior bottomSheetBehaviorLJI = BottomSheetBehavior.LJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            if (bottomSheetBehaviorLJI != null) {
                bottomSheetBehaviorLJI.setPeekHeight((int) C850710XIs.LIZIZ(386));
                bottomSheetBehaviorLJI.setState(3);
                bottomSheetBehaviorLJI.f7510m = false;
                bottomSheetBehaviorLJI.LJFF(new C1EDE() { // from class: X.0gv2
                    @Override // X.C1EDE
                    public final void LIZJ(View bottomSheet, float f) {
                        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    }

                    @Override // X.C1EDE
                    public final void LIZLLL(View bottomSheet, int i) {
                        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                        if (i == 5) {
                            this.a.dismiss();
                        }
                    }
                });
            }
        }
        return dialogOnCreateDialog;
    }

    @Override // X.InterfaceC1186810gse
    public void refresh(String searchSource, SearchRequestTrigger trigger) {
        Intrinsics.checkNotNullParameter(searchSource, "searchSource");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
    }

    @Override // X.InterfaceC1186810gse
    public void searchWithCustomizeSortParam(String sortParams, SearchResultParam searchResultParam) {
        Intrinsics.checkNotNullParameter(sortParams, "sortParams");
        Intrinsics.checkNotNullParameter(searchResultParam, "searchResultParam");
    }

    @Override // X.InterfaceC1186810gse
    public void sendGlobalEvent(String eventName, JSONObject param) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(param, "param");
    }

    public View createAreaFilterView(Fragment fragment, View view) {
        SelectInfo selectInfo;
        C1187680gu3 c1187680gu3;
        HeadLineFilterMultiSelectPanel.FilterMultiSelectAdapter filterMultiSelectAdapter;
        Collection collection;
        final RecyclerView recyclerView;
        C1187690gu4 c1187690gu4;
        LinearLayout linearLayout;
        List<RenderItem> childrenComponent;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(view, "view");
        Gson gsonLIZ = C09E0.LIZ();
        if (gsonLIZ != null) {
            selectInfo = (SelectInfo) GsonProtectorUtils.fromJson(gsonLIZ, FormatExtensionKtKt.toJSONString(C0UYA.LIZIZ), SelectInfo.class);
        } else {
            selectInfo = null;
        }
        C1188030guc c1188030guc = new C1188030guc(fragment, new HashMap(this.houseComponents), this, null);
        c1188030guc.LJIIZILJ(selectInfo, false);
        C1187770guC.LIZIZ(this).g = (FilterBoard) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xn3);
        AbstractViewOnClickListenerC1187620gtx abstractViewOnClickListenerC1187620gtx = c1188030guc.LJ.get("c_dropdown_with_multiple_column");
        if ((abstractViewOnClickListenerC1187620gtx instanceof C1187680gu3) && (c1187680gu3 = (C1187680gu3) abstractViewOnClickListenerC1187620gtx) != null) {
            c1187680gu3.f3026t = new InterfaceC1188420gvF() { // from class: X.0gv3
                @Override // X.InterfaceC1188420gvF
                public final void LIZIZ() {
                }

                @Override // X.InterfaceC1188420gvF
                public final void LIZ() {
                    this.LIZ.dismiss();
                }
            };
            c1187680gu3.onClick(view);
            RenderItem renderItemLIZ = c1187680gu3.LIZ();
            if (renderItemLIZ != null && (childrenComponent = renderItemLIZ.getChildrenComponent()) != null) {
                Iterator<T> it = childrenComponent.iterator();
                while (it.hasNext()) {
                    recursiveInject(c1187680gu3, (RenderItem) it.next(), 0);
                }
            }
            if (selectInfo != null && selectInfo.getRenderInfo() != null) {
                HeadLineFilterMultiSelectPanel headLineFilterMultiSelectPanelLJJJJLI = c1187680gu3.LJJJJLI();
                ArrayList<String> preSelectedDataIds = C0UYA.LIZ;
                headLineFilterMultiSelectPanelLJJJJLI.getClass();
                Intrinsics.checkNotNullParameter(preSelectedDataIds, "preSelectedDataIds");
                int size = ((ArrayList) headLineFilterMultiSelectPanelLJJJJLI.LIZLLL).size();
                for (int i = 0; i < size; i++) {
                    C1187950guU c1187950guU = (C1187950guU) CollectionsKt___CollectionsKt.getOrNull(headLineFilterMultiSelectPanelLJJJJLI.LIZLLL, i);
                    if (c1187950guU != null && (linearLayout = c1187950guU.LIZIZ) != null) {
                        linearLayout.setVisibility(0);
                    }
                    Iterator<String> it2 = preSelectedDataIds.iterator();
                    while (it2.hasNext()) {
                        String next = it2.next();
                        C1187950guU c1187950guU2 = (C1187950guU) CollectionsKt___CollectionsKt.getOrNull(headLineFilterMultiSelectPanelLJJJJLI.LIZLLL, i);
                        if (c1187950guU2 != null && (filterMultiSelectAdapter = c1187950guU2.LIZJ) != null && (collection = filterMultiSelectAdapter.a) != null) {
                            final int i2 = 0;
                            for (Object obj : collection) {
                                int i3 = i2 + 1;
                                if (i2 < 0) {
                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                }
                                RenderItem renderItem = (RenderItem) obj;
                                if (Intrinsics.areEqual(renderItem.getDataId(), next)) {
                                    if (renderItem.getRenderView() != null) {
                                        BaseSelectItemView renderView = renderItem.getRenderView();
                                        if ((renderView instanceof C1187690gu4) && (c1187690gu4 = (C1187690gu4) renderView) != null) {
                                            c1187690gu4.LJJJI();
                                        }
                                    } else {
                                        headLineFilterMultiSelectPanelLJJJJLI.LIZ.l.LJIL(renderItem.getStatusPath(), headLineFilterMultiSelectPanelLJJJJLI.LIZ.l.LIZ(renderItem), false);
                                    }
                                    C1187950guU c1187950guU3 = (C1187950guU) CollectionsKt___CollectionsKt.getOrNull(headLineFilterMultiSelectPanelLJJJJLI.LIZLLL, i);
                                    if (c1187950guU3 != null && (recyclerView = c1187950guU3.LIZ) != null) {
                                        TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0QMN
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                                                if (layoutManager != null) {
                                                    layoutManager.scrollToPosition(i2);
                                                }
                                            }
                                        });
                                    }
                                }
                                i2 = i3;
                            }
                        }
                    }
                }
            }
        }
        return c1188030guc.LJI;
    }

    public final void recursiveInject(C1187680gu3 c1187680gu3, RenderItem renderItem, int i) {
        Intrinsics.checkNotNullParameter(c1187680gu3, "<this>");
        if (renderItem != null && renderItem.getChildrenComponent() != null) {
            List<RenderItem> childrenComponent = renderItem.getChildrenComponent();
            Intrinsics.checkNotNull(childrenComponent);
            int size = childrenComponent.size();
            for (int i2 = 0; i2 < size; i2++) {
                List<RenderItem> childrenComponent2 = renderItem.getChildrenComponent();
                Intrinsics.checkNotNull(childrenComponent2);
                RenderItem renderItem2 = childrenComponent2.get(i2);
                if (CollectionsKt___CollectionsKt.contains(C0UYA.LIZ, renderItem.getDataId())) {
                    renderItem.setCurSelected(true);
                    c1187680gu3.LJJJJLI().LJ(i + 1, renderItem);
                }
                recursiveInject(c1187680gu3, renderItem2, i + 1);
            }
        }
    }

    @Override // X.InterfaceC1186810gse
    public void search(boolean z, boolean z2, SearchResultParam searchResultParam, boolean z3) {
        CompletionBlock<InterfaceC1187890guO> completionBlock;
        List listSplit$default;
        Intrinsics.checkNotNullParameter(searchResultParam, "searchResultParam");
        String currentRenderItemDataId = searchResultParam.getCurrentRenderItemDataId();
        if (DefaultPathUtils.INSTANCE.isNotNullOrEmpty(currentRenderItemDataId) && (completionBlock = this.selectCallback) != null) {
            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1187890guO.class));
            InterfaceC1187890guO interfaceC1187890guO = (InterfaceC1187890guO) xBaseModelCreateXModel;
            interfaceC1187890guO.setSelectedData(CollectionsKt__CollectionsKt.arrayListOf(String.valueOf(currentRenderItemDataId)));
            String currentRenderItemDataIds = searchResultParam.getCurrentRenderItemDataIds();
            if (currentRenderItemDataIds != null) {
                listSplit$default = StringsKt__StringsKt.split$default((CharSequence) currentRenderItemDataIds, new String[]{"#"}, false, 0, 6, (Object) null);
            } else {
                listSplit$default = null;
            }
            ArrayList arrayList = new ArrayList();
            if (listSplit$default != null) {
                arrayList.addAll(listSplit$default);
            }
            interfaceC1187890guO.setAllSelectedData(arrayList);
            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
        }
    }
}
