package com.ss.android.ugc.aweme.search.components.filter;

import X.AbstractViewOnClickListenerC1187620gtx;
import X.C083K;
import X.C0IQ4;
import X.C1180830gj0;
import X.C1181120gjT;
import X.C1181590gkE;
import X.C1182650glw;
import X.C1187520gtn;
import X.C1188020gub;
import X.C1214150hak;
import X.C14HI;
import X.C901003Xh;
import X.C938603ev;
import X.InterfaceC1186810gse;
import X.InterfaceC1187090gt6;
import X.InterfaceC1187200gtH;
import X.InterfaceC1188120gul;
import X.InterfaceC1188150guo;
import X.InterfaceC1188440gvH;
import android.content.Context;
import android.graphics.Paint;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderLine;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectInfo;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectItemStatus;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectStatusHelper;
import com.ss.android.ugc.aweme.discover.model.commodity.select.StyleItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.UpdateSelect;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.android.ugc.aweme.search.abtest.experiment.ECSearchTabFilterRealTimeUpdateAB;
import com.ss.android.ugc.aweme.search.components.absettings.SearchFilterCostOptExperiment;
import com.ss.android.ugc.aweme.search.components.filter.mob.FilterPanelPatchMobEvent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes20.dex */
public class EcomSearchFilterPanel implements InterfaceC1188150guo, InterfaceC1188440gvH {
    public final Fragment LIZ;
    public final HashMap<String, InterfaceC1187200gtH> LIZIZ;
    public final InterfaceC1186810gse LIZJ;
    public final Integer LIZLLL;
    public final HashMap<String, AbstractViewOnClickListenerC1187620gtx> LJ;
    public final HashMap<String, AbstractViewOnClickListenerC1187620gtx> LJFF;
    public final int LJI;
    public final int LJII;
    public int LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final List<RenderLine> LJIIJ;
    public final int LJIIJJI;
    public final int LJIIL;
    public final int LJIILIIL;
    public final int LJIILJJIL;
    public final int LJIILL;
    public final int LJIILLIIL;
    public LinearLayout LJIIZILJ;
    public final FilterViewModel LJIJ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:164:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x042d A[PHI: r11
      0x042d: PHI (r11v18 com.ss.android.ugc.aweme.discover.model.commodity.select.CardTitle) = 
      (r11v17 com.ss.android.ugc.aweme.discover.model.commodity.select.CardTitle)
      (r11v22 com.ss.android.ugc.aweme.discover.model.commodity.select.CardTitle)
      (r11v22 com.ss.android.ugc.aweme.discover.model.commodity.select.CardTitle)
     binds: [B:186:0x0429, B:153:0x0393, B:155:0x0399] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r15v1, types: [android.widget.HorizontalScrollView, com.ss.android.ugc.aweme.search.components.filter.FilterContainerView] */
    /* JADX WARN: Type inference failed for: r19v0, types: [com.ss.android.ugc.aweme.search.components.filter.EcomSearchFilterPanel] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.ss.android.ugc.aweme.search.components.filter.FilterContainerView] */
    /* JADX WARN: Type inference failed for: r7v1, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r7v10, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r7v11, types: [android.widget.HorizontalScrollView, com.ss.android.ugc.aweme.search.components.filter.FilterContainerView] */
    /* JADX WARN: Type inference failed for: r7v13, types: [android.widget.HorizontalScrollView, com.ss.android.ugc.aweme.search.components.filter.FilterContainerView] */
    /* JADX WARN: Type inference failed for: r7v14, types: [android.widget.HorizontalScrollView, com.ss.android.ugc.aweme.search.components.filter.FilterContainerView] */
    /* JADX WARN: Type inference failed for: r7v15, types: [android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r7v16, types: [android.widget.HorizontalScrollView, com.ss.android.ugc.aweme.search.components.filter.FilterContainerView] */
    /* JADX WARN: Type inference failed for: r7v17, types: [android.widget.HorizontalScrollView, com.ss.android.ugc.aweme.search.components.filter.FilterContainerView] */
    /* JADX WARN: Type inference failed for: r7v18, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r7v19, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v20, types: [android.widget.HorizontalScrollView, com.ss.android.ugc.aweme.search.components.filter.FilterContainerView] */
    /* JADX WARN: Type inference failed for: r7v21, types: [com.ss.android.ugc.aweme.search.components.filter.FilterContainerView] */
    /* JADX WARN: Type inference failed for: r7v3, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r7v4, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r7v5, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r7v6, types: [android.view.View] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIJ(int r20, int r21, com.ss.android.ugc.aweme.discover.model.commodity.select.RenderLine r22, boolean r23, java.util.List<? extends com.ss.android.ugc.aweme.framework.tab.TabFeedModel> r24) {
        /*
            Method dump skipped, instructions count: 2540
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.components.filter.EcomSearchFilterPanel.LJJIIJ(int, int, com.ss.android.ugc.aweme.discover.model.commodity.select.RenderLine, boolean, java.util.List):void");
    }

    public final void LJI() {
        this.LJIJ.getClass();
    }

    public void LJIL() {
        this.LJIIZILJ.setVisibility(4);
    }

    public void LJJ() {
        this.LJIIZILJ.setVisibility(0);
    }

    public void LJJII() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.LJIIZILJ);
        this.LJFF.clear();
    }

    public void LJJIJL() {
        String updateStrategy;
        C1188020gub c1188020gubLIZ;
        UpdateSelect updateSelectLJIIJ = this.LJIJ.l.LJIIJ();
        if (updateSelectLJIIJ != null) {
            updateStrategy = updateSelectLJIIJ.getUpdateStrategy();
        } else {
            updateStrategy = null;
        }
        if (C1181590gkE.LIZ) {
            if ((Intrinsics.areEqual(updateStrategy, "delete_insert_policy_end_of_selection") || Intrinsics.areEqual(updateStrategy, "update_with_animation")) && (c1188020gubLIZ = C1182650glw.LIZ(this.LIZ)) != null) {
                c1188020gubLIZ.Yk1(this.LJIIZILJ, this.LJIJ, this);
            }
        }
    }

    public void LJJIII(int i) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(this.LJIIZILJ, i);
    }

    public void LJIJJLI(int i) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.LJIIZILJ, i).setVisibility(8);
    }

    public final int LJII(RenderLine renderLine) {
        if (renderLine.getItemGap() >= 0) {
            return renderLine.getItemGap();
        }
        if (renderLine.getMiniSpace() >= 0) {
            return renderLine.getMiniSpace();
        }
        return 4;
    }

    public final List<TabFeedModel> LJIILL(SelectInfo selectInfo) {
        InterfaceC1186810gse interfaceC1186810gse;
        InterfaceC1188120gul tabFilterAbility;
        if (!LJIJJ(selectInfo) || (interfaceC1186810gse = this.LIZJ) == null || (tabFilterAbility = interfaceC1186810gse.getTabFilterAbility()) == null) {
            return null;
        }
        return tabFilterAbility.m9();
    }

    public final LinearLayout LJIILLIIL(Context context) {
        LinearLayout linearLayout = new LinearLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(-2, -1));
        linearLayout.setGravity(16);
        linearLayout.setOrientation(0);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        return linearLayout;
    }

    public static boolean LJIJJ(SelectInfo selectInfo) {
        List<RenderLine> renderInfo;
        RenderLine renderLine;
        String widthStrategy;
        if (selectInfo != null && (renderInfo = selectInfo.getRenderInfo()) != null && (renderLine = (RenderLine) CollectionsKt___CollectionsKt.getOrNull(renderInfo, 0)) != null && (widthStrategy = renderLine.getWidthStrategy()) != null && widthStrategy.equals("tabSortFilterCombined")) {
            return true;
        }
        return false;
    }

    public final FilterContainerView LJIJ(Context context) {
        FilterContainerView filterContainerView = new FilterContainerView(context, null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(filterContainerView, new ViewGroup.LayoutParams(-1, (int) C938603ev.LIZ(45)));
        filterContainerView.setOverScrollMode(2);
        filterContainerView.setHorizontalScrollBarEnabled(false);
        filterContainerView.setVerticalScrollBarEnabled(false);
        filterContainerView.setClipChildren(false);
        filterContainerView.setClipToPadding(false);
        return filterContainerView;
    }

    public final boolean LJJIFFI(SelectInfo selectInfo) {
        InterfaceC1188120gul tabFilterAbility;
        LiveData<Boolean> liveDataLIZ;
        Boolean value;
        InterfaceC1188120gul tabFilterAbility2;
        if (!LJIJJ(selectInfo)) {
            return false;
        }
        InterfaceC1186810gse interfaceC1186810gse = this.LIZJ;
        if (interfaceC1186810gse != null && (tabFilterAbility2 = interfaceC1186810gse.getTabFilterAbility()) != null && !tabFilterAbility2.q9()) {
            return true;
        }
        InterfaceC1186810gse interfaceC1186810gse2 = this.LIZJ;
        if (interfaceC1186810gse2 == null || (tabFilterAbility = interfaceC1186810gse2.getTabFilterAbility()) == null || (liveDataLIZ = tabFilterAbility.LIZ()) == null || (value = liveDataLIZ.getValue()) == null) {
            return false;
        }
        return value.booleanValue();
    }

    public final void LJJIIZ(boolean z) {
        Collection<AbstractViewOnClickListenerC1187620gtx> collectionValues = this.LJFF.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((AbstractViewOnClickListenerC1187620gtx) it.next()).a.setClickable(z);
        }
    }

    public final FilterContainerView LJIIJ(RenderLine renderLine) {
        float fLIZ;
        Context context = this.LIZ.getContext();
        if (context == null) {
            return null;
        }
        FilterContainerView filterContainerViewLJIJ = LJIJ(context);
        LinearLayout linearLayoutLJIILLIIL = LJIILLIIL(context);
        linearLayoutLJIILLIIL.setId(R.id.w83);
        SceneContextHookUtil.setViewInvokePoint(linearLayoutLJIILLIIL, "com.ss.android.ugc.aweme.search.components.filter.EcomSearchFilterPanel.getScrollableContainer()");
        filterContainerViewLJIJ.addView(linearLayoutLJIILLIIL);
        if (renderLine.getItemGap() >= 0) {
            fLIZ = C938603ev.LIZ(renderLine.getItemGap());
        } else if (renderLine.getMiniSpace() >= 0) {
            fLIZ = C938603ev.LIZ(renderLine.getMiniSpace());
        } else {
            fLIZ = C938603ev.LIZ(8);
        }
        int i = (int) fLIZ;
        List<RenderItem> renderItemList = renderLine.getRenderItemList();
        if (renderItemList != null) {
            int i2 = 0;
            int i3 = 0;
            for (Object obj : renderItemList) {
                int i4 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                RenderItem renderItem = (RenderItem) obj;
                String componentId = renderItem.getComponentId();
                if (componentId != null) {
                    AbstractViewOnClickListenerC1187620gtx abstractViewOnClickListenerC1187620gtxLJFF = LJFF(linearLayoutLJIILLIIL, componentId, renderItem.getDataId());
                    abstractViewOnClickListenerC1187620gtxLJFF.LJIILJJIL(i3);
                    linearLayoutLJIILLIIL.addView(abstractViewOnClickListenerC1187620gtxLJFF.a);
                    i3++;
                    int i5 = i2 - 1;
                    if (i5 >= 0) {
                        C1214150hak.LJII(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(linearLayoutLJIILLIIL, i5), i);
                    }
                    renderItem.setRenderLine(renderLine);
                    renderItem.setUiMode(this.LIZLLL);
                    LIZLLL(abstractViewOnClickListenerC1187620gtxLJFF, renderItem);
                }
                i2 = i4;
            }
        }
        return filterContainerViewLJIJ;
    }

    public final View LJIIL(RenderLine renderLine) {
        int size;
        int i;
        int i2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Context context = this.LIZ.getContext();
        if (context == null) {
            return null;
        }
        FilterContainerView filterContainerViewLJIJ = LJIJ(context);
        LinearLayout linearLayoutLJIILLIIL = LJIILLIIL(context);
        filterContainerViewLJIJ.addView(linearLayoutLJIILLIIL);
        List<RenderItem> renderItemList = renderLine.getRenderItemList();
        if (renderItemList != null) {
            size = renderItemList.size();
        } else {
            size = 0;
        }
        ArrayList arrayList = new ArrayList();
        List<RenderItem> renderItemList2 = renderLine.getRenderItemList();
        if (renderItemList2 != null) {
            i = 0;
            i2 = 0;
            int i3 = 0;
            for (Object obj : renderItemList2) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                RenderItem renderItem = (RenderItem) obj;
                String componentId = renderItem.getComponentId();
                if (componentId == null) {
                    componentId = "Stub";
                }
                AbstractViewOnClickListenerC1187620gtx abstractViewOnClickListenerC1187620gtxLJFF = LJFF(linearLayoutLJIILLIIL, componentId, renderItem.getDataId());
                abstractViewOnClickListenerC1187620gtxLJFF.LJIILJJIL(i3);
                View view = abstractViewOnClickListenerC1187620gtxLJFF.a;
                linearLayoutLJIILLIIL.addView(view);
                if (i3 < size - 1) {
                    int iLIZ = (int) C938603ev.LIZ(renderLine.getMiniSpace());
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        if (marginLayoutParams != null) {
                            marginLayoutParams.rightMargin = iLIZ;
                        }
                    } else {
                        marginLayoutParams = null;
                    }
                    i += iLIZ;
                    if (marginLayoutParams != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
                    }
                }
                LJJIIZI(view, null, renderItem.getHeight());
                if (!(abstractViewOnClickListenerC1187620gtxLJFF instanceof InterfaceC1187090gt6)) {
                    arrayList.add(view);
                } else {
                    i2++;
                }
                renderItem.setRenderLine(renderLine);
                renderItem.setUiMode(this.LIZLLL);
                LIZLLL(abstractViewOnClickListenerC1187620gtxLJFF, renderItem);
                i3 = i4;
            }
        } else {
            i = 0;
            i2 = 0;
        }
        this.LJIJ.getClass();
        int iLIZIZ = C14HI.LIZIZ(context, null, null);
        if (arrayList.size() <= 1) {
            return linearLayoutLJIILLIIL;
        }
        float fLIZ = ((((iLIZIZ - i) - C938603ev.LIZ(renderLine.getLeftPadding())) - C938603ev.LIZ(renderLine.getRightPadding())) - i2) / arrayList.size();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            LJJIJ((View) it.next(), Integer.valueOf((int) fLIZ));
        }
        arrayList.clear();
        return filterContainerViewLJIJ;
    }

    public final void LJJIJIIJI(boolean z) {
        SelectStatusHelper selectStatusHelper;
        List<RenderLine> listLJI;
        Integer numValueOf;
        List<RenderItem> childrenComponent;
        RenderItem renderItem;
        SelectItemStatus selectItemStatusLIZ;
        SelectStatusHelper selectStatusHelper2;
        SelectStatusHelper selectStatusHelper3;
        if (z) {
            FilterViewModel filterViewModel = this.LJIJ;
            if (filterViewModel != null && (selectStatusHelper = filterViewModel.l) != null && (listLJI = selectStatusHelper.LJI()) != null) {
                Iterator<T> it = listLJI.iterator();
                while (it.hasNext()) {
                    List<RenderItem> renderItemList = ((RenderLine) it.next()).getRenderItemList();
                    if (renderItemList != null) {
                        for (RenderItem renderItem2 : renderItemList) {
                            if (C1180830gj0.LIZIZ(renderItem2.getComponentId())) {
                                Log log = Log.INSTANCE;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("请求返回成功 侧边栏可见 renderView ");
                                BaseSelectItemView renderView = renderItem2.getRenderView();
                                if (renderView != null) {
                                    numValueOf = Integer.valueOf(renderView.hashCode());
                                } else {
                                    numValueOf = null;
                                }
                                sb.append(numValueOf);
                                sb.append(" renderItem ");
                                sb.append(renderItem2.hashCode());
                                log.d("ec_slide_filter", StringBuilderCache.release(sb));
                                FilterViewModel filterViewModel2 = this.LJIJ;
                                C083K c083k = new C083K(true, Integer.valueOf((int) C938603ev.LIZ(filterViewModel2.c)));
                                if (C0IQ4.LIZ()) {
                                    filterViewModel2.f12088J.setValue(c083k);
                                } else {
                                    filterViewModel2.f12088J.postValue(c083k);
                                }
                                List<SelectItemStatus> subSelectStatus = renderItem2.getSubSelectStatus();
                                if (subSelectStatus != null && subSelectStatus.size() == 0 && (childrenComponent = renderItem2.getChildrenComponent()) != null && (renderItem = (RenderItem) CollectionsKt___CollectionsKt.getOrNull(childrenComponent, 0)) != null) {
                                    FilterViewModel filterViewModel3 = this.LJIJ;
                                    if (filterViewModel3 != null && (selectStatusHelper3 = filterViewModel3.l) != null) {
                                        selectItemStatusLIZ = selectStatusHelper3.LIZ(renderItem);
                                    } else {
                                        selectItemStatusLIZ = null;
                                    }
                                    renderItem.setCurrentStatus(selectItemStatusLIZ);
                                    FilterViewModel filterViewModel4 = this.LJIJ;
                                    if (filterViewModel4 != null && (selectStatusHelper2 = filterViewModel4.l) != null) {
                                        selectStatusHelper2.LJIL(renderItem.getStatusPath(), renderItem.getCurrentStatus(), false);
                                    }
                                }
                            }
                        }
                    }
                }
                return;
            }
            return;
        }
        Log.INSTANCE.d("ec_slide_filter", "请求返回成功 侧边栏不可见");
        FilterViewModel filterViewModel5 = this.LJIJ;
        C083K c083k2 = new C083K(false, null);
        filterViewModel5.getClass();
        if (C0IQ4.LIZ()) {
            filterViewModel5.f12088J.setValue(c083k2);
        } else {
            filterViewModel5.f12088J.postValue(c083k2);
        }
        this.LJIJ.b = false;
    }

    public final View LJIIIZ(RenderLine renderLine) {
        int miniSpace;
        int i;
        float fDp2px;
        int size;
        float fFloatValue;
        String componentId;
        String componentId2;
        float fFloatValue2;
        Context context = this.LIZ.getContext();
        if (context == null) {
            return null;
        }
        int iLIZIZ = C14HI.LIZIZ(context, null, null);
        RangesKt___RangesKt.coerceAtLeast(context.getResources().getConfiguration().fontScale, 1.0f);
        LinearLayout linearLayout = new LinearLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(-1, -1));
        linearLayout.setGravity(16);
        linearLayout.setOrientation(0);
        linearLayout.setClipToPadding(false);
        LinearLayout linearLayoutLJIILLIIL = LJIILLIIL(context);
        LinearLayout linearLayoutLJIILLIIL2 = LJIILLIIL(context);
        if (renderLine.getMiniSpace() >= 0) {
            miniSpace = renderLine.getMiniSpace();
        } else {
            miniSpace = 8;
        }
        int iLIZ = (int) C938603ev.LIZ(miniSpace);
        List<RenderItem> renderItemList = renderLine.getRenderItemList();
        if (renderItemList != null) {
            i = 0;
            int i2 = 0;
            fDp2px = 0.0f;
            for (Object obj : renderItemList) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                RenderItem renderItem = (RenderItem) obj;
                if (renderItem.getFixedPosition() == 2 && (componentId2 = renderItem.getComponentId()) != null && !componentId2.equals("c_vertical_line")) {
                    Float width = renderItem.getWidth();
                    if (width != null) {
                        fFloatValue2 = width.floatValue();
                    } else {
                        fFloatValue2 = 0.0f;
                    }
                    fDp2px += DuxUnitExtensionKt.dp2px(fFloatValue2);
                    i++;
                }
                i2 = i3;
            }
        } else {
            i = 0;
            fDp2px = 0.0f;
        }
        int i4 = (i - 1) * iLIZ;
        float fDp2px2 = ((iLIZIZ - fDp2px) - i4) - DuxUnitExtensionKt.dp2px(renderLine.getLeftPadding() + renderLine.getRightPadding());
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("screenWidth ");
        sb.append(iLIZIZ);
        sb.append(" rightFixedWith ");
        sb.append(fDp2px);
        sb.append(" gap * (rightItemSize - 1) ");
        sb.append(i4);
        sb.append(" padding ");
        sb.append(DuxUnitExtensionKt.dp2px(renderLine.getLeftPadding() + renderLine.getRightPadding()));
        log.d("tabFilter_first_notab", StringBuilderCache.release(sb));
        List<RenderItem> renderItemList2 = renderLine.getRenderItemList();
        if (renderItemList2 != null) {
            size = renderItemList2.size();
        } else {
            size = 0;
        }
        List<RenderItem> renderItemList3 = renderLine.getRenderItemList();
        if (renderItemList3 != null) {
            int i5 = 0;
            int i6 = 0;
            for (Object obj2 : renderItemList3) {
                int i7 = i5 + 1;
                if (i5 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                RenderItem renderItem2 = (RenderItem) obj2;
                String componentId3 = renderItem2.getComponentId();
                if (componentId3 != null) {
                    AbstractViewOnClickListenerC1187620gtx abstractViewOnClickListenerC1187620gtxLJFF = LJFF(linearLayout, componentId3, renderItem2.getDataId());
                    abstractViewOnClickListenerC1187620gtxLJFF.LJIILJJIL(i6);
                    View view = abstractViewOnClickListenerC1187620gtxLJFF.a;
                    i6++;
                    LJJIIZI(view, renderItem2.getWidth(), renderItem2.getHeight());
                    if (i5 != size - 1) {
                        C1214150hak.LJII(view, iLIZ);
                    }
                    if (renderItem2.getFixedPosition() == 2 && (componentId = renderItem2.getComponentId()) != null && !componentId.equals("c_vertical_line")) {
                        linearLayoutLJIILLIIL2.addView(view);
                        if (fDp2px2 > 0.0f) {
                            C1214150hak.LJI(linearLayoutLJIILLIIL2, (int) fDp2px2);
                            Log log2 = Log.INSTANCE;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("添加第一个右布局并设置左padding leftFixWidth ");
                            sb2.append(fDp2px2);
                            sb2.append(' ');
                            log2.d("tabFilter_first_notab", StringBuilderCache.release(sb2));
                            fDp2px2 = 0.0f;
                        }
                    } else if (renderItem2.getFixedPosition() == 1) {
                        Float width2 = renderItem2.getWidth();
                        if (width2 != null) {
                            fFloatValue = width2.floatValue();
                        } else {
                            fFloatValue = 0.0f;
                        }
                        float fDp2px3 = DuxUnitExtensionKt.dp2px(fFloatValue);
                        if (fDp2px3 <= fDp2px2) {
                            linearLayoutLJIILLIIL.addView(view);
                            fDp2px2 = (fDp2px2 - fDp2px3) - iLIZ;
                            Log log3 = Log.INSTANCE;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("添加左布局 leftFixWidth ");
                            sb3.append(fDp2px2);
                            sb3.append(" leftItemWidth ");
                            sb3.append(fDp2px3);
                            sb3.append(" gap ");
                            sb3.append(iLIZ);
                            log3.d("tabFilter_first_notab", StringBuilderCache.release(sb3));
                        }
                    }
                    renderItem2.setRenderLine(renderLine);
                    renderItem2.setUiMode(this.LIZLLL);
                    LIZLLL(abstractViewOnClickListenerC1187620gtxLJFF, renderItem2);
                }
                i5 = i7;
            }
        }
        linearLayout.addView(linearLayoutLJIILLIIL);
        linearLayout.addView(linearLayoutLJIILLIIL2);
        return linearLayout;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0177  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJIIJIL(com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity r10) {
        /*
            Method dump skipped, instructions count: 406
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.components.filter.EcomSearchFilterPanel.LJJIJIIJIL(com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0250  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View LJIIIIZZ(com.ss.android.ugc.aweme.discover.model.commodity.select.RenderLine r23) {
        /*
            Method dump skipped, instructions count: 605
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.components.filter.EcomSearchFilterPanel.LJIIIIZZ(com.ss.android.ugc.aweme.discover.model.commodity.select.RenderLine):android.view.View");
    }

    public final View LJIIJJI(RenderLine renderLine) {
        int i;
        int size;
        float fLIZ;
        float fFloatValue;
        float fFloatValue2;
        int i2;
        float fDp2px;
        float fLIZ2;
        float fFloatValue3;
        List<RenderItem> renderItemList = renderLine.getRenderItemList();
        int i3 = 0;
        if (renderItemList != null) {
            i = 0;
            int i4 = 0;
            for (Object obj : renderItemList) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (((RenderItem) obj).getFixedPosition() != 1) {
                    i++;
                }
                i4 = i5;
            }
        } else {
            i = 0;
        }
        if (i >= 3) {
            Context context = this.LIZ.getContext();
            if (context == null) {
                return null;
            }
            int iLIZIZ = C14HI.LIZIZ(context, null, null);
            RangesKt___RangesKt.coerceAtLeast(context.getResources().getConfiguration().fontScale, 1.0f);
            List<RenderItem> renderItemList2 = renderLine.getRenderItemList();
            if (renderItemList2 != null) {
                i2 = 0;
                int i6 = 0;
                fDp2px = 0.0f;
                for (Object obj2 : renderItemList2) {
                    int i7 = i6 + 1;
                    if (i6 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    RenderItem renderItem = (RenderItem) obj2;
                    if (renderItem.getFixedPosition() == 1) {
                        i2++;
                        Float width = renderItem.getWidth();
                        if (width != null) {
                            fFloatValue3 = width.floatValue();
                        } else {
                            fFloatValue3 = 0.0f;
                        }
                        fDp2px += DuxUnitExtensionKt.dp2px(fFloatValue3);
                    }
                    i6 = i7;
                }
            } else {
                i2 = 0;
                fDp2px = 0.0f;
            }
            int i8 = i2 - 1;
            float fDp2px2 = ((iLIZIZ - fDp2px) - DuxUnitExtensionKt.dp2px(renderLine.getLeftPadding())) - (this.LJIILL * i8);
            Log log = Log.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("screenWidth ");
            sb.append(iLIZIZ);
            sb.append(" leftFixWidth ");
            sb.append(fDp2px);
            sb.append(" padding ");
            sb.append(DuxUnitExtensionKt.dp2px(renderLine.getLeftPadding()));
            sb.append(" gappadding ");
            sb.append(this.LJIILL);
            sb.append(" size ");
            sb.append(i2);
            log.d("tabFilter_second_scroll", StringBuilderCache.release(sb));
            LinearLayout linearLayout = new LinearLayout(context);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(-1, -1));
            linearLayout.setGravity(16);
            linearLayout.setOrientation(0);
            linearLayout.setClipChildren(false);
            linearLayout.setClipToPadding(false);
            LinearLayout linearLayoutLJIILLIIL = LJIILLIIL(context);
            FrameLayout frameLayout = new FrameLayout(context);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-2, -1));
            frameLayout.setClipChildren(true);
            frameLayout.setClipToPadding(false);
            DuxImageView duxImageView = new DuxImageView(context, null, 6, 0);
            duxImageView.setImageResource(R.drawable.__res_0x7f0844e6);
            duxImageView.setScaleType(ImageView.ScaleType.FIT_XY);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView, new LinearLayout.LayoutParams((int) C938603ev.LIZ(17), (int) C938603ev.LIZ(28)));
            FilterContainerView filterContainerView = new FilterContainerView(context, null);
            LayoutParamExtensionsKt.setLayoutWidth(filterContainerView, (int) fDp2px2);
            LayoutParamExtensionsKt.LIZLLL(filterContainerView, -1);
            filterContainerView.setHorizontalScrollBarEnabled(false);
            LinearLayout linearLayoutLJIILLIIL2 = LJIILLIIL(context);
            linearLayoutLJIILLIIL2.setId(R.id.w83);
            SceneContextHookUtil.setViewInvokePoint(linearLayoutLJIILLIIL2, "com.ss.android.ugc.aweme.search.components.filter.EcomSearchFilterPanel.getScrollableContainer()");
            filterContainerView.addView(linearLayoutLJIILLIIL2);
            frameLayout.addView(filterContainerView);
            frameLayout.addView(duxImageView);
            if (renderLine.getItemGap() >= 0) {
                fLIZ2 = C938603ev.LIZ(renderLine.getItemGap());
            } else if (renderLine.getMiniSpace() >= 0) {
                fLIZ2 = C938603ev.LIZ(renderLine.getMiniSpace());
            } else {
                fLIZ2 = C938603ev.LIZ(8);
            }
            int i9 = (int) fLIZ2;
            List<RenderItem> renderItemList3 = renderLine.getRenderItemList();
            if (renderItemList3 != null) {
                int i10 = 0;
                for (Object obj3 : renderItemList3) {
                    int i11 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    RenderItem renderItem2 = (RenderItem) obj3;
                    String componentId = renderItem2.getComponentId();
                    if (componentId != null) {
                        AbstractViewOnClickListenerC1187620gtx abstractViewOnClickListenerC1187620gtxLJFF = LJFF(linearLayoutLJIILLIIL2, componentId, renderItem2.getDataId());
                        abstractViewOnClickListenerC1187620gtxLJFF.LJIILJJIL(i10);
                        View view = abstractViewOnClickListenerC1187620gtxLJFF.a;
                        if (renderItem2.getFixedPosition() == 1) {
                            LJJIIZI(view, renderItem2.getWidth(), renderItem2.getHeight());
                            if (i3 != i8) {
                                C1214150hak.LJII(view, this.LJIILL);
                            }
                            linearLayoutLJIILLIIL.addView(view);
                        } else {
                            if (i3 == i2) {
                                C1214150hak.LJI(view, this.LJIILLIIL);
                            }
                            C1214150hak.LJII(view, i9);
                            linearLayoutLJIILLIIL2.addView(view);
                        }
                        i10++;
                        renderItem2.setRenderLine(renderLine);
                        renderItem2.setUiMode(this.LIZLLL);
                        LIZLLL(abstractViewOnClickListenerC1187620gtxLJFF, renderItem2);
                    }
                    i3 = i11;
                }
            }
            linearLayout.addView(linearLayoutLJIILLIIL);
            linearLayout.addView(frameLayout);
            return linearLayout;
        }
        Context context2 = this.LIZ.getContext();
        if (context2 != null) {
            int iLIZIZ2 = C14HI.LIZIZ(context2, null, null);
            float fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(context2.getResources().getConfiguration().fontScale, 1.0f);
            List<RenderItem> renderItemList4 = renderLine.getRenderItemList();
            if (renderItemList4 != null) {
                size = renderItemList4.size();
            } else {
                size = 0;
            }
            List<RenderItem> renderItemList5 = renderLine.getRenderItemList();
            if (renderItemList5 != null) {
                int i12 = 0;
                int i13 = 0;
                int i14 = 0;
                float fDp2px3 = 0.0f;
                for (Object obj4 : renderItemList5) {
                    int i15 = i14 + 1;
                    if (i14 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    RenderItem renderItem3 = (RenderItem) obj4;
                    if (renderItem3.getFixedPosition() == 1) {
                        Float width2 = renderItem3.getWidth();
                        if (width2 != null) {
                            fFloatValue = width2.floatValue();
                        } else {
                            fFloatValue = 0.0f;
                        }
                        fDp2px3 += DuxUnitExtensionKt.dp2px(fFloatValue);
                        Log log2 = Log.INSTANCE;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("leftItemWidth ");
                        Float width3 = renderItem3.getWidth();
                        if (width3 != null) {
                            fFloatValue2 = width3.floatValue();
                        } else {
                            fFloatValue2 = 0.0f;
                        }
                        sb2.append(DuxUnitExtensionKt.dp2px(fFloatValue2));
                        sb2.append("  ");
                        sb2.append(fCoerceAtLeast);
                        log2.d("tabFilter_second_fixed", StringBuilderCache.release(sb2));
                        i12++;
                    } else {
                        i13++;
                    }
                    i14 = i15;
                }
                if (i13 > 0) {
                    if (renderLine.getMiniSpace() >= 0) {
                        fLIZ = C938603ev.LIZ(renderLine.getMiniSpace());
                    } else {
                        fLIZ = C938603ev.LIZ(8);
                    }
                    int i16 = (int) fLIZ;
                    int i17 = i12 - 1;
                    float fDp2px4 = ((iLIZIZ2 - fDp2px3) - DuxUnitExtensionKt.dp2px(renderLine.getLeftPadding() + renderLine.getRightPadding())) - (this.LJIILL * i17);
                    float f = ((fDp2px4 - ((i13 - 1) * i16)) - this.LJIILLIIL) / i13;
                    Log log3 = Log.INSTANCE;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("screenWidth ");
                    sb3.append(iLIZIZ2);
                    sb3.append(" leftFixWidth ");
                    sb3.append(fDp2px3);
                    sb3.append(" padding ");
                    sb3.append(DuxUnitExtensionKt.dp2px(renderLine.getLeftPadding() + renderLine.getRightPadding()));
                    sb3.append("  innerpadding ");
                    sb3.append(this.LJIILL * i17);
                    sb3.append(" remainWidth ");
                    sb3.append(fDp2px4);
                    log3.d("tabFilter_second_fixed", StringBuilderCache.release(sb3));
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("rightItemSize ");
                    sb4.append(i13);
                    sb4.append(" margin ");
                    sb4.append(i16);
                    sb4.append(" rightItemSize ");
                    sb4.append(i13);
                    sb4.append("  rightItemWidth ");
                    sb4.append(f);
                    log3.d("tabFilter_second_fixed", StringBuilderCache.release(sb4));
                    LinearLayout linearLayout2 = new LinearLayout(context2);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, new LinearLayout.LayoutParams(-1, -1));
                    linearLayout2.setGravity(16);
                    int i18 = 0;
                    linearLayout2.setOrientation(0);
                    linearLayout2.setClipChildren(true);
                    linearLayout2.setClipToPadding(false);
                    LinearLayout linearLayoutLJIILLIIL3 = LJIILLIIL(context2);
                    LinearLayout linearLayoutLJIILLIIL4 = LJIILLIIL(context2);
                    List<RenderItem> renderItemList6 = renderLine.getRenderItemList();
                    if (renderItemList6 != null) {
                        int i19 = 0;
                        for (Object obj5 : renderItemList6) {
                            int i20 = i18 + 1;
                            if (i18 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            RenderItem renderItem4 = (RenderItem) obj5;
                            String componentId2 = renderItem4.getComponentId();
                            if (componentId2 != null) {
                                AbstractViewOnClickListenerC1187620gtx abstractViewOnClickListenerC1187620gtxLJFF2 = LJFF(linearLayout2, componentId2, renderItem4.getDataId());
                                abstractViewOnClickListenerC1187620gtxLJFF2.LJIILJJIL(i19);
                                View view2 = abstractViewOnClickListenerC1187620gtxLJFF2.a;
                                if (renderItem4.getFixedPosition() == 1) {
                                    LJJIIZI(view2, renderItem4.getWidth(), renderItem4.getHeight());
                                    if (i18 != i17) {
                                        C1214150hak.LJII(view2, this.LJIILL);
                                    }
                                    linearLayoutLJIILLIIL3.addView(view2);
                                } else {
                                    if (i18 == i12) {
                                        C1214150hak.LJI(view2, this.LJIILLIIL);
                                    }
                                    if (i18 != size - 1) {
                                        C1214150hak.LJII(view2, i16);
                                    }
                                    LJJIJ(view2, Integer.valueOf((int) f));
                                    linearLayoutLJIILLIIL4.addView(view2);
                                }
                                i19++;
                                renderItem4.setRenderLine(renderLine);
                                renderItem4.setUiMode(this.LIZLLL);
                                LIZLLL(abstractViewOnClickListenerC1187620gtxLJFF2, renderItem4);
                            }
                            i18 = i20;
                        }
                    }
                    linearLayout2.addView(linearLayoutLJIILLIIL3);
                    linearLayout2.addView(linearLayoutLJIILLIIL4);
                    return linearLayout2;
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public final void LIZLLL(AbstractViewOnClickListenerC1187620gtx component, RenderItem renderItem) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(renderItem, "renderItem");
        component.LJIJI(this.LJIJ, renderItem);
        String uniqueId = renderItem.getUniqueId();
        if (uniqueId != null) {
            this.LJFF.put(uniqueId, component);
        }
    }

    public final void LJJIJ(View view, Integer num) {
        if (view.getLayoutParams() == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            if (num != null) {
                layoutParams.width = num.intValue();
            }
        } else {
            layoutParams = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
    }

    public void LIZIZ(RenderLine renderLine, RenderItem renderItem) {
        ViewGroup viewGroup;
        String componentId = renderItem.getComponentId();
        if (componentId == null) {
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIIZILJ, R.id.w83);
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof ViewGroup) && (viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
            String dataId = renderItem.getDataId();
            AbstractViewOnClickListenerC1187620gtx abstractViewOnClickListenerC1187620gtxLJFF = LJFF(viewGroup, componentId, dataId);
            abstractViewOnClickListenerC1187620gtxLJFF.a.setTag(dataId);
            renderItem.setUiMode(this.LIZLLL);
            LIZLLL(abstractViewOnClickListenerC1187620gtxLJFF, renderItem);
        }
    }

    public static int LJIILIIL(float f, String str) {
        Paint paint = new Paint();
        paint.setTextSize(C938603ev.LIZ(15));
        float fMeasureText = (paint.measureText(str) * f) + C938603ev.LIZ(2);
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tabname ");
        sb.append(str);
        sb.append(" width ");
        sb.append(fMeasureText);
        sb.append(" ceil ");
        double d = fMeasureText;
        sb.append((int) Math.ceil(d));
        log.d("tabFilter_first_hastab", StringBuilderCache.release(sb));
        return (int) Math.ceil(d);
    }

    public final void LJ(SelectInfo selectInfo, boolean z) {
        InterfaceC1188120gul tabFilterAbility;
        InterfaceC1188120gul tabFilterAbility2;
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updatePanel viewModel.data ");
        sb.append(this.LJIJ.a);
        sb.append(" isPreChunkData ");
        sb.append(z);
        sb.append(" renderState ");
        sb.append(this.LJIIIIZZ);
        log.d("tabFilter_update", StringBuilderCache.release(sb));
        if (!LJIJJ(selectInfo)) {
            return;
        }
        if (ECSearchTabFilterRealTimeUpdateAB.LIZ()) {
            if (this.LJIIIIZZ == this.LJI && !z) {
                log.d("tabFilter_update", "有--二次渲染逻辑，准备展现时先取消tab请求任务");
                InterfaceC1186810gse interfaceC1186810gse = this.LIZJ;
                if (interfaceC1186810gse != null && (tabFilterAbility2 = interfaceC1186810gse.getTabFilterAbility()) != null) {
                    tabFilterAbility2.o9();
                    return;
                }
                return;
            }
            return;
        }
        if (this.LJIJ.a != null) {
            return;
        }
        log.d("tabFilter_update", "无--二次渲染逻辑，获取tab数据时 先取消tab请求任务");
        InterfaceC1186810gse interfaceC1186810gse2 = this.LIZJ;
        if (interfaceC1186810gse2 == null || (tabFilterAbility = interfaceC1186810gse2.getTabFilterAbility()) == null) {
            return;
        }
        tabFilterAbility.o9();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v18, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r2v20, types: [android.view.View, android.widget.HorizontalScrollView, com.ss.android.ugc.aweme.search.components.filter.FilterContainerView] */
    /* JADX WARN: Type inference failed for: r2v22, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v23, types: [android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r30v0, types: [com.ss.android.ugc.aweme.search.components.filter.EcomSearchFilterPanel] */
    /* JADX WARN: Type inference failed for: r6v0, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r7v0, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    public final View LJIILJJIL(RenderLine renderLine, List<? extends TabFeedModel> list) {
        int miniSpace;
        float fDp2px;
        int i;
        int size;
        int i2;
        String currentTab;
        ?? linearLayout;
        int i3;
        int i4;
        C1187520gtn c1187520gtn;
        InterfaceC1188120gul tabFilterAbility;
        int i5;
        int i6;
        C1187520gtn c1187520gtn2;
        InterfaceC1188120gul tabFilterAbility2;
        InterfaceC1188120gul tabFilterAbility3;
        String componentId;
        float fFloatValue;
        float fFloatValue2;
        Context context = this.LIZ.getContext();
        if (context == null) {
            return null;
        }
        int iLIZIZ = C14HI.LIZIZ(context, null, null);
        float fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(context.getResources().getConfiguration().fontScale, 1.0f);
        ?? linearLayout2 = new LinearLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, new LinearLayout.LayoutParams(-1, -1));
        linearLayout2.setGravity(16);
        linearLayout2.setOrientation(1);
        linearLayout2.setClipToPadding(false);
        ?? linearLayout3 = new LinearLayout(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.weight = 1.0f;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout3, layoutParams);
        linearLayout3.setGravity(48);
        linearLayout3.setOrientation(0);
        linearLayout3.setClipToPadding(false);
        View view = new View(context);
        view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1F161823"));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 0.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        LayoutParamExtensionsKt.setLayoutGravity(view, 80);
        LinearLayout linearLayoutLJIILLIIL = LJIILLIIL(context);
        if (renderLine.getMiniSpace() >= 0) {
            miniSpace = renderLine.getMiniSpace();
        } else {
            miniSpace = 8;
        }
        int iLIZ = (int) C938603ev.LIZ(miniSpace);
        List<RenderItem> renderItemList = renderLine.getRenderItemList();
        float fLJIILIIL = 0.0f;
        if (renderItemList != null) {
            fDp2px = 0.0f;
            i = 0;
            int i7 = 0;
            for (Object obj : renderItemList) {
                int i8 = i7 + 1;
                if (i7 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                RenderItem renderItem = (RenderItem) obj;
                if (renderItem.getFixedPosition() == 2 && (componentId = renderItem.getComponentId()) != null) {
                    AbstractViewOnClickListenerC1187620gtx abstractViewOnClickListenerC1187620gtxLJFF = LJFF(linearLayout2, componentId, renderItem.getDataId());
                    abstractViewOnClickListenerC1187620gtxLJFF.LJIILJJIL(i);
                    View view2 = abstractViewOnClickListenerC1187620gtxLJFF.a;
                    i++;
                    LJJIIZI(view2, renderItem.getWidth(), renderItem.getHeight());
                    if (!(abstractViewOnClickListenerC1187620gtxLJFF instanceof InterfaceC1187090gt6)) {
                        C1214150hak.LJI(view2, iLIZ);
                    }
                    linearLayoutLJIILLIIL.addView(view2);
                    renderItem.setRenderLine(renderLine);
                    renderItem.setUiMode(this.LIZLLL);
                    LIZLLL(abstractViewOnClickListenerC1187620gtxLJFF, renderItem);
                    Float width = renderItem.getWidth();
                    if (width != null) {
                        fFloatValue = width.floatValue();
                    } else {
                        fFloatValue = 0.0f;
                    }
                    fDp2px += DuxUnitExtensionKt.dp2px(fFloatValue);
                    Log log = Log.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("renderItem.width ");
                    Float width2 = renderItem.getWidth();
                    if (width2 != null) {
                        fFloatValue2 = width2.floatValue();
                    } else {
                        fFloatValue2 = 0.0f;
                    }
                    sb.append(DuxUnitExtensionKt.dp2px(fFloatValue2));
                    log.d("tabFilter_first_hastab", StringBuilderCache.release(sb));
                }
                i7 = i8;
            }
        } else {
            fDp2px = 0.0f;
            i = 0;
        }
        int iLIZ2 = (int) C938603ev.LIZ(renderLine.getRightPadding());
        float f = ((iLIZIZ - fDp2px) - ((i - 1) * iLIZ)) - iLIZ2;
        Log log2 = Log.INSTANCE;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(" screenWidth ");
        sb2.append(iLIZIZ);
        sb2.append(" rightFixedWith ");
        sb2.append(fDp2px);
        sb2.append(" rightPadding ");
        sb2.append(iLIZ2);
        sb2.append(" rightFixedItemGap ");
        sb2.append(iLIZ);
        sb2.append(" position ");
        sb2.append(i);
        log2.d("tabFilter_first_hastab", StringBuilderCache.release(sb2));
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = ((TabFeedModel) it.next()).tabName;
                if (str == null) {
                    str = "";
                }
                fLJIILIIL += LJIILIIL(fCoerceAtLeast, str);
            }
        }
        float f2 = ((f - this.LJIILIIL) - fLJIILIIL) - this.LJIILJJIL;
        if (size == 0) {
            linearLayout = new LinearLayout(UGFileUtilsKt.getContext());
        } else {
            if (size == 1) {
                i2 = (int) f2;
            } else if (size > 1) {
                i2 = (int) (f2 / (size - 1));
            } else {
                i2 = 0;
            }
            InterfaceC1186810gse interfaceC1186810gse = this.LIZJ;
            if (interfaceC1186810gse != null && (tabFilterAbility3 = interfaceC1186810gse.getTabFilterAbility()) != null) {
                currentTab = tabFilterAbility3.getCurrentTab();
            } else {
                currentTab = null;
            }
            Log log3 = Log.INSTANCE;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("leftTabWidth ");
            sb3.append(f);
            sb3.append(" tabListWith ");
            sb3.append(fLJIILIIL);
            sb3.append(" size totalGap ");
            sb3.append(f2);
            sb3.append(" gap ");
            sb3.append(i2);
            sb3.append(" padding ");
            sb3.append(this.LJIILIIL + this.LJIILJJIL);
            log3.d("tabFilter_first_hastab", StringBuilderCache.release(sb3));
            if (i2 < this.LJIIL) {
                linearLayout = LJIJ(UGFileUtilsKt.getContext());
                LayoutParamExtensionsKt.setLayoutWidth(linearLayout, (int) f);
                LayoutParamExtensionsKt.LIZLLL(linearLayout, -1);
                LinearLayout linearLayoutLJIILLIIL2 = LJIILLIIL(UGFileUtilsKt.getContext());
                int i9 = 0;
                linearLayout.setPadding(0, 0, this.LJIILJJIL, 0);
                if (list != null) {
                    for (Object obj2 : list) {
                        int i10 = i9 + 1;
                        if (i9 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        TabFeedModel tabFeedModel = (TabFeedModel) obj2;
                        AbstractViewOnClickListenerC1187620gtx abstractViewOnClickListenerC1187620gtxLJFF2 = LJFF(linearLayoutLJIILLIIL2, "c_tab_select", null);
                        View view3 = abstractViewOnClickListenerC1187620gtxLJFF2.a;
                        if (i9 == 0) {
                            i5 = this.LJIILIIL;
                            i6 = this.LJIIL;
                        } else if (i9 != size - 1) {
                            i6 = this.LJIIL;
                            i5 = 0;
                        } else {
                            i5 = 0;
                            i6 = 0;
                        }
                        if ((abstractViewOnClickListenerC1187620gtxLJFF2 instanceof C1187520gtn) && (c1187520gtn2 = (C1187520gtn) abstractViewOnClickListenerC1187620gtxLJFF2) != null) {
                            String str2 = tabFeedModel.tabName;
                            String str3 = tabFeedModel.tabType;
                            InterfaceC1186810gse interfaceC1186810gse2 = this.LIZJ;
                            if (interfaceC1186810gse2 != null) {
                                tabFilterAbility2 = interfaceC1186810gse2.getTabFilterAbility();
                            } else {
                                tabFilterAbility2 = null;
                            }
                            String str4 = tabFeedModel.tabName;
                            if (str4 == null) {
                                str4 = "";
                            }
                            c1187520gtn2.LJJIJIIJIL(str2, str3, currentTab, tabFilterAbility2, LJIILIIL(fCoerceAtLeast, str4), i5, i6);
                        }
                        linearLayoutLJIILLIIL2.addView(view3);
                        i9 = i10;
                    }
                }
                linearLayout.addView(linearLayoutLJIILLIIL2);
            } else {
                int i11 = this.LJIIJJI;
                if (i2 <= i11) {
                    i11 = i2;
                }
                linearLayout = new LinearLayout(UGFileUtilsKt.getContext());
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -1);
                layoutParams2.weight = 1.0f;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams2);
                linearLayout.setGravity(16);
                linearLayout.setOrientation(0);
                linearLayout.setClipToPadding(false);
                linearLayout.setPadding(0, 0, this.LJIILJJIL, 0);
                if (list != null) {
                    int i12 = 0;
                    for (Object obj3 : list) {
                        int i13 = i12 + 1;
                        if (i12 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        TabFeedModel tabFeedModel2 = (TabFeedModel) obj3;
                        AbstractViewOnClickListenerC1187620gtx abstractViewOnClickListenerC1187620gtxLJFF3 = LJFF(linearLayout, "c_tab_select", null);
                        View view4 = abstractViewOnClickListenerC1187620gtxLJFF3.a;
                        if (i12 == 0) {
                            i3 = this.LJIILIIL;
                        } else if (i12 != size - 1) {
                            i3 = 0;
                        } else {
                            i3 = 0;
                            i4 = 0;
                            if (!(abstractViewOnClickListenerC1187620gtxLJFF3 instanceof C1187520gtn) && (c1187520gtn = (C1187520gtn) abstractViewOnClickListenerC1187620gtxLJFF3) != null) {
                                String str5 = tabFeedModel2.tabName;
                                String str6 = tabFeedModel2.tabType;
                                InterfaceC1186810gse interfaceC1186810gse3 = this.LIZJ;
                                if (interfaceC1186810gse3 != null) {
                                    tabFilterAbility = interfaceC1186810gse3.getTabFilterAbility();
                                } else {
                                    tabFilterAbility = null;
                                }
                                String str7 = tabFeedModel2.tabName;
                                if (str7 == null) {
                                    str7 = "";
                                }
                                c1187520gtn.LJJIJIIJIL(str5, str6, currentTab, tabFilterAbility, LJIILIIL(fCoerceAtLeast, str7), i3, i4);
                            }
                            linearLayout.addView(view4);
                            i12 = i13;
                        }
                        i4 = i11;
                        if (!(abstractViewOnClickListenerC1187620gtxLJFF3 instanceof C1187520gtn)) {
                        }
                        linearLayout.addView(view4);
                        i12 = i13;
                    }
                }
            }
        }
        linearLayout3.addView(linearLayout);
        linearLayout3.setPadding(0, 0, iLIZ2, 0);
        linearLayout3.addView(linearLayoutLJIILLIIL);
        linearLayout2.addView(linearLayout3);
        linearLayout2.addView(view);
        return linearLayout2;
    }

    public final void LJJIIZI(View view, Float f, Float f2) {
        if (view.getLayoutParams() == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            if (f != null) {
                layoutParams.width = (int) C901003Xh.LIZ(f.floatValue());
            }
            if (f2 != null) {
                layoutParams.height = (int) C901003Xh.LIZ(f2.floatValue());
            }
        } else {
            layoutParams = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
    }

    public final AbstractViewOnClickListenerC1187620gtx LJFF(ViewGroup parent, String componentName, String str) {
        InterfaceC1187200gtH interfaceC1187200gtH;
        AbstractViewOnClickListenerC1187620gtx abstractViewOnClickListenerC1187620gtxLIZ;
        View view;
        FilterComponentManager filterComponentManager;
        FilterViewModel filterViewModel;
        FilterComponentManager filterComponentManager2;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        Lazy lazy = SearchFilterCostOptExperiment.LIZ;
        if ((!SearchFilterCostOptExperiment.LIZ(this.LIZJ.fetchLabelName()) || (filterViewModel = this.LJIJ) == null || (filterComponentManager2 = filterViewModel.f12089m) == null || (abstractViewOnClickListenerC1187620gtxLIZ = filterComponentManager2.LJ(componentName)) == null) && ((interfaceC1187200gtH = this.LIZIZ.get(componentName)) == null || (abstractViewOnClickListenerC1187620gtxLIZ = interfaceC1187200gtH.LIZ(parent)) == null)) {
            InterfaceC1187200gtH interfaceC1187200gtH2 = this.LIZIZ.get("Stub");
            Intrinsics.checkNotNull(interfaceC1187200gtH2);
            abstractViewOnClickListenerC1187620gtxLIZ = interfaceC1187200gtH2.LIZ(parent);
        }
        FilterViewModel filterViewModel2 = this.LJIJ;
        if (filterViewModel2 != null && (filterComponentManager = filterViewModel2.f12089m) != null) {
            filterComponentManager.LIZLLL(componentName, abstractViewOnClickListenerC1187620gtxLIZ);
        }
        if (abstractViewOnClickListenerC1187620gtxLIZ != null && (view = abstractViewOnClickListenerC1187620gtxLIZ.a) != null) {
            view.setTag(str);
        }
        return abstractViewOnClickListenerC1187620gtxLIZ;
    }

    public final void LJIIZILJ(SelectInfo data, boolean z, List<? extends TabFeedModel> list) {
        int size;
        Intrinsics.checkNotNullParameter(data, "data");
        LJJII();
        Lazy lazy = SearchFilterCostOptExperiment.LIZ;
        if (SearchFilterCostOptExperiment.LIZ(this.LIZJ.fetchLabelName())) {
            this.LJIJ.f12089m.LIZ();
        } else {
            ((LinkedHashMap) this.LJIJ.f12089m.LIZ).clear();
        }
        List<RenderLine> renderInfo = data.getRenderInfo();
        if (renderInfo != null) {
            int i = 0;
            for (Object obj : renderInfo) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                RenderLine renderLine = (RenderLine) obj;
                List<RenderItem> renderItemList = renderLine.getRenderItemList();
                if (renderItemList != null && !renderItemList.isEmpty()) {
                    List<RenderLine> renderInfo2 = data.getRenderInfo();
                    if (renderInfo2 != null) {
                        size = renderInfo2.size();
                    } else {
                        size = 0;
                    }
                    LJJIIJ(i, size, renderLine, z, list);
                }
                i = i2;
            }
        }
    }

    public final void LJIJI(SelectInfo data, boolean z, List<? extends TabFeedModel> list) {
        C1188020gub c1188020gubLIZ;
        RenderLine renderLine;
        Integer pinToTop;
        Intrinsics.checkNotNullParameter(data, "data");
        LJIIZILJ(data, z, list);
        if (C1181590gkE.LIZ && (c1188020gubLIZ = C1182650glw.LIZ(this.LIZ)) != null) {
            ((ArrayList) c1188020gubLIZ.a).clear();
            List<RenderLine> renderInfo = data.getRenderInfo();
            if (renderInfo != null && (renderLine = (RenderLine) CollectionsKt___CollectionsKt.getOrNull(renderInfo, 1)) != null) {
                List<RenderItem> renderItemList = renderLine.getRenderItemList();
                if (renderItemList != null) {
                    for (RenderItem renderItem : renderItemList) {
                        if (renderItem.getFixedPosition() != 1 && ((pinToTop = renderItem.getPinToTop()) == null || pinToTop.intValue() != 2)) {
                            ((ArrayList) c1188020gubLIZ.a).add(renderItem);
                        }
                    }
                }
                c1188020gubLIZ.b = 0;
            }
        }
        this.LJIJ.d = 2;
        if (ECSearchTabFilterRealTimeUpdateAB.LIZ()) {
            FilterViewModel filterViewModel = this.LJIJ;
            filterViewModel.e = list;
            filterViewModel.f = z;
        }
    }

    public final void LJJI(SelectInfo selectInfo, boolean z, List<RenderLine> list) {
        Integer numValueOf;
        Integer numValueOf2;
        SelectInfo selectInfo2;
        List<RenderLine> renderInfo;
        List<RenderLine> renderInfo2;
        ArrayList arrayList;
        ArrayList arrayList2;
        if (!LJIJJ(selectInfo)) {
            return;
        }
        Integer numValueOf3 = null;
        if (list != null) {
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                RenderLine renderLine = (RenderLine) obj;
                if (Intrinsics.areEqual(renderLine.getWidthStrategy(), "tabQuickFilterCombined") && !z && !renderLine.getWithoutQuickFilter()) {
                    Log.INSTANCE.d("tabFilter_update", "无tab 有快筛删除第二行中有左固定的tab");
                    List<RenderItem> renderItemList = renderLine.getRenderItemList();
                    if (renderItemList != null) {
                        arrayList2 = new ArrayList();
                        for (Object obj2 : renderItemList) {
                            if (((RenderItem) obj2).getFixedPosition() != 1) {
                                arrayList2.add(obj2);
                            }
                        }
                    } else {
                        arrayList2 = null;
                    }
                    renderLine.setRenderItemList(arrayList2);
                    renderLine.setWidthStrategy("fromContent");
                }
                i = i2;
            }
        }
        if (selectInfo != null) {
            if (list != null) {
                arrayList = new ArrayList();
                for (Object obj3 : list) {
                    RenderLine renderLine2 = (RenderLine) obj3;
                    if (!Intrinsics.areEqual(renderLine2.getWidthStrategy(), "tabQuickFilterCombined") || z || !renderLine2.getWithoutQuickFilter()) {
                        arrayList.add(obj3);
                    }
                }
            } else {
                arrayList = null;
            }
            selectInfo.setRenderInfo(arrayList);
        }
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("modifyRenderInfo 修改后 renderInfo ");
        if (selectInfo != null && (renderInfo2 = selectInfo.getRenderInfo()) != null) {
            numValueOf = Integer.valueOf(renderInfo2.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" viewModel ");
        FilterViewModel filterViewModel = this.LJIJ;
        if (filterViewModel != null && (selectInfo2 = filterViewModel.a) != null && (renderInfo = selectInfo2.getRenderInfo()) != null) {
            numValueOf2 = Integer.valueOf(renderInfo.size());
        } else {
            numValueOf2 = null;
        }
        sb.append(numValueOf2);
        sb.append(" deepcopy ");
        if (list != null) {
            numValueOf3 = Integer.valueOf(list.size());
        }
        sb.append(numValueOf3);
        log.d("tabFilter_update", StringBuilderCache.release(sb));
    }

    public final void LJJIJIL(SelectInfo selectInfo, boolean z, List list) {
        AbstractViewOnClickListenerC1187620gtx abstractViewOnClickListenerC1187620gtx;
        int size;
        StyleItem styleItem;
        SelectInfo selectInfo2 = this.LJIJ.a;
        if (selectInfo2 != null && !selectInfo2.isPreChunkData()) {
            LJJIJL();
            return;
        }
        if (selectInfo == null) {
            LJJII();
            Lazy lazy = SearchFilterCostOptExperiment.LIZ;
            if (SearchFilterCostOptExperiment.LIZ(this.LIZJ.fetchLabelName())) {
                this.LJIJ.f12089m.LIZ();
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(selectInfo.getDataType(), "brief")) {
            this.LJIJ.l.LJIIL(selectInfo);
            LJJII();
            this.LJIJ.f12089m.LIZ();
            Map<String, StyleItem> styleInfo = selectInfo.getStyleInfo();
            List<RenderLine> renderInfo = selectInfo.getRenderInfo();
            if (renderInfo != null) {
                Iterator<T> it = renderInfo.iterator();
                while (it.hasNext()) {
                    List<RenderItem> renderItemList = ((RenderLine) it.next()).getRenderItemList();
                    if (renderItemList != null) {
                        for (RenderItem renderItem : renderItemList) {
                            if (renderItem.getStyleId() != null) {
                                if (styleInfo != null) {
                                    styleItem = styleInfo.get(renderItem.getStyleId());
                                } else {
                                    styleItem = null;
                                }
                                renderItem.setStyleItem(styleItem);
                            }
                        }
                    }
                }
            }
            List<RenderLine> renderInfo2 = selectInfo.getRenderInfo();
            if (renderInfo2 != null) {
                int i = 0;
                for (Object obj : renderInfo2) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    RenderLine renderLine = (RenderLine) obj;
                    List<RenderItem> renderItemList2 = renderLine.getRenderItemList();
                    if (renderItemList2 != null && !renderItemList2.isEmpty()) {
                        List<RenderLine> renderInfo3 = selectInfo.getRenderInfo();
                        if (renderInfo3 != null) {
                            size = renderInfo3.size();
                        } else {
                            size = 0;
                        }
                        LJJIIJ(i, size, renderLine, false, null);
                    }
                    i = i2;
                }
            }
            LJJIIZ(false);
            return;
        }
        if (Intrinsics.areEqual(selectInfo.getDataType(), "patch")) {
            if (!this.LJFF.isEmpty()) {
                C1181120gjT.LIZ("FilterPanel", "[updatePanel] 首刷PATCH 异步构建状态树");
                FilterViewModel filterViewModel = this.LJIJ;
                filterViewModel.a = selectInfo;
                filterViewModel.j = this.LJIIZILJ;
                filterViewModel.l.LJIIL(selectInfo);
                List<RenderLine> renderInfo4 = selectInfo.getRenderInfo();
                if (renderInfo4 != null) {
                    Iterator<T> it2 = renderInfo4.iterator();
                    while (it2.hasNext()) {
                        List<RenderItem> renderItemList3 = ((RenderLine) it2.next()).getRenderItemList();
                        if (renderItemList3 != null) {
                            for (RenderItem renderItem2 : renderItemList3) {
                                if (renderItem2.getComponentId() != null && (abstractViewOnClickListenerC1187620gtx = this.LJFF.get(renderItem2.getUniqueId())) != null) {
                                    LIZLLL(abstractViewOnClickListenerC1187620gtx, renderItem2);
                                }
                            }
                        }
                    }
                }
                LJJIIZ(true);
                new FilterPanelPatchMobEvent("patchSuccess").post();
                return;
            }
            new FilterPanelPatchMobEvent("patchNoBrief").post();
        }
        if (Intrinsics.areEqual(selectInfo.getDataType(), "place_holder")) {
            return;
        }
        FilterViewModel filterViewModel2 = this.LJIJ;
        filterViewModel2.a = selectInfo;
        filterViewModel2.j = this.LJIIZILJ;
        filterViewModel2.l.LJIIL(selectInfo);
        LJIJI(selectInfo, z, list);
    }

    public void LIZJ(int i, int i2, View view, RenderLine renderLine) {
        Intrinsics.checkNotNullParameter(renderLine, "renderLine");
        FrameLayout frameLayout = new FrameLayout(this.LIZ.requireContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-2, -2));
        if (view.getParent() != null) {
            ViewExtensionsKt.LJIIIZ(view);
        }
        frameLayout.addView(view);
        this.LJIIZILJ.setClipChildren(true);
        this.LJIIZILJ.addView(frameLayout);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00dd A[Catch: all -> 0x00f1, TryCatch #0 {all -> 0x00f1, blocks: (B:12:0x00c6, B:14:0x00ce, B:16:0x00eb, B:15:0x00dd), top: B:21:0x00c6 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public EcomSearchFilterPanel(androidx.fragment.app.Fragment r7, java.util.HashMap<java.lang.String, X.InterfaceC1187200gtH> r8, X.InterfaceC1186810gse r9, java.lang.Integer r10) {
        /*
            Method dump skipped, instructions count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.components.filter.EcomSearchFilterPanel.<init>(androidx.fragment.app.Fragment, java.util.HashMap, X.0gse, java.lang.Integer):void");
    }

    @Override // X.InterfaceC1188150guo
    public final void LIZ(SelectInfo selectInfo, boolean z, Set<RenderLine> set, List<String> list, List<RenderItem> removedRenderItems) {
        int size;
        Intrinsics.checkNotNullParameter(removedRenderItems, "removedRenderItems");
        if (z) {
            if (selectInfo != null) {
                C1181120gjT.LIZ("FilterPanel", "[updatePanelViewAndKeepStatus]");
                FilterViewModel filterViewModel = this.LJIJ;
                filterViewModel.a = selectInfo;
                filterViewModel.j = this.LJIIZILJ;
                filterViewModel.l.LJIJI(selectInfo, set, list);
                Lazy lazy = SearchFilterCostOptExperiment.LIZ;
                if (SearchFilterCostOptExperiment.LIZ(this.LIZJ.fetchLabelName())) {
                    for (RenderItem renderItem : removedRenderItems) {
                        String componentId = renderItem.getComponentId();
                        if (componentId != null) {
                            FilterComponentManager filterComponentManager = this.LJIJ.f12089m;
                            filterComponentManager.LIZJ(componentId, filterComponentManager.LJFF(renderItem));
                        }
                    }
                }
                List<RenderLine> renderInfo = selectInfo.getRenderInfo();
                if (renderInfo != null) {
                    int i = 0;
                    for (Object obj : renderInfo) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        RenderLine renderLine = (RenderLine) obj;
                        if (!set.isEmpty()) {
                            List<RenderItem> renderItemList = renderLine.getRenderItemList();
                            if (renderItemList != null && !renderItemList.isEmpty()) {
                                if (set.contains(renderLine)) {
                                    LJJIII(i);
                                    List<RenderLine> renderInfo2 = selectInfo.getRenderInfo();
                                    if (renderInfo2 != null) {
                                        size = renderInfo2.size();
                                    } else {
                                        size = 0;
                                    }
                                    LJJIIJ(i, size, renderLine, false, null);
                                }
                            } else {
                                LJIJJLI(i);
                            }
                        }
                        i = i2;
                    }
                    return;
                }
                return;
            }
            return;
        }
        LJ(selectInfo, false);
        LJJIJIL(selectInfo, !LJJIFFI(selectInfo), LJIILL(selectInfo));
    }
}
