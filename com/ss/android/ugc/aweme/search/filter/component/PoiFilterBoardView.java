package com.ss.android.ugc.aweme.search.filter.component;

import X.C1186910gso;
import X.C14HI;
import X.C1972707hK;
import X.C882420Ycn;
import X.InterfaceC1186810gse;
import X.InterfaceC1187200gtH;
import X.InterfaceC1188230guw;
import Y.ACListenerS63S0100000_26;
import android.graphics.Outline;
import android.text.TextPaint;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.drawable.RotatingDrawable;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.commodity.select.BusinessItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectItemStatus;
import com.ss.android.ugc.aweme.search.components.filter.FilterBoard;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import com.ss.android.ugc.aweme.search.components.filter.mob.SearchFilterBackAreaClick;
import com.ss.android.ugc.aweme.search.mob.ClickSearchFilterMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes20.dex */
public final class PoiFilterBoardView extends FilterBoardView {
    public static final /* synthetic */ int G = 0;
    public final Lazy F;

    @Override // com.ss.android.ugc.aweme.search.filter.component.FilterBoardView
    public final Map<String, InterfaceC1187200gtH> LJJJJLL() {
        Map<String, InterfaceC1187200gtH> map = C1186910gso.LIZ;
        return C1186910gso.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.filter.component.FilterBoardView, com.ss.android.ugc.aweme.search.filter.component.BaseFilterSubBoardView, X.AbstractViewOnClickListenerC1187620gtx, com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
    public final void onPutCachedPool() {
        super.onPutCachedPool();
        if (this.b == null) {
            return;
        }
        this.z = null;
    }

    public final List<String> LJJJLZIJ() {
        List<RenderItem> childrenComponent;
        ArrayList arrayList = new ArrayList();
        RenderItem renderItemLIZ = LIZ();
        if (renderItemLIZ != null && (childrenComponent = renderItemLIZ.getChildrenComponent()) != null) {
            Iterator<T> it = childrenComponent.iterator();
            while (it.hasNext()) {
                Iterator<T> it2 = ((RenderItem) it.next()).getSubSelectStatus().iterator();
                while (it2.hasNext()) {
                    String text = ((SelectItemStatus) it2.next()).getText();
                    if (text != null) {
                        arrayList.add(text);
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.search.filter.component.FilterBoardView, com.ss.android.ugc.aweme.search.filter.component.BaseFilterSubBoardView
    public final View LJJJ() throws Throwable {
        if (this.z == null) {
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a.getContext()), R.layout.__res_0x7f0d2fe7, null, false);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b11);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            this.v = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b1__res_0x7f0a115f);
            this.w = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b15);
            this.x = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b17);
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b16);
            this.y = imageView;
            if (imageView != null) {
                RotatingDrawable rotatingDrawable = new RotatingDrawable(ContextCompat.getDrawable(this.f.getContext(), R.drawable.__res_0x7f0854ed));
                rotatingDrawable.start();
                imageView.setImageDrawable(rotatingDrawable);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b13);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
            }
            if (recyclerView != null) {
                recyclerView.setAdapter(this.B);
            }
            if (recyclerView != null) {
                recyclerView.setLayoutManager(new LinearLayoutManager(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext(), 1, false));
                recyclerView.setItemAnimator(null);
            }
            DmtTextView dmtTextView = this.v;
            if (dmtTextView != null) {
                dmtTextView.setOutlineProvider(new ViewOutlineProvider() { // from class: X.046C
                    @Override // android.view.ViewOutlineProvider
                    public final void getOutline(View view, Outline outline) {
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(outline, "outline");
                        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), UIUtils.dip2Px(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext(), 6.0f));
                    }
                });
            }
            ViewGroup viewGroup = this.w;
            if (viewGroup != null) {
                viewGroup.setOutlineProvider(new ViewOutlineProvider() { // from class: X.046D
                    @Override // android.view.ViewOutlineProvider
                    public final void getOutline(View view, Outline outline) {
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(outline, "outline");
                        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), UIUtils.dip2Px(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext(), 6.0f));
                    }
                });
            }
            DmtTextView dmtTextView2 = this.v;
            if (dmtTextView2 != null) {
                dmtTextView2.setClipToOutline(true);
            }
            ViewGroup viewGroup2 = this.w;
            if (viewGroup2 != null) {
                viewGroup2.setClipToOutline(true);
            }
            DmtTextView dmtTextView3 = this.v;
            if (dmtTextView3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView3, new ACListenerS63S0100000_26(this, 56));
            }
            DmtTextView dmtTextView4 = this.x;
            if (dmtTextView4 != null) {
                TextPaint paint = dmtTextView4.getPaint();
                if (paint != null) {
                    paint.setFakeBoldText(true);
                }
                dmtTextView4.setText(R.string.__res_0x7f11787b);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView4, new ACListenerS63S0100000_26(this, 57));
                FilterViewModel filterViewModel = this.b;
                if (filterViewModel != null) {
                    filterViewModel.n = new WeakReference<>(dmtTextView4);
                }
            }
            this.z = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        View view = this.z;
        Intrinsics.checkNotNull(view);
        return view;
    }

    @Override // com.ss.android.ugc.aweme.search.filter.component.FilterBoardView, com.ss.android.ugc.aweme.search.filter.component.BaseFilterSubBoardView
    public final void LJJJJ() {
        InterfaceC1188230guw mob;
        String enterFrom;
        String type;
        String strW0;
        String strW02;
        String keyword;
        String strSubstring;
        InterfaceC1186810gse interfaceC1186810gse;
        InterfaceC1188230guw mob2;
        SearchResultParam searchResultParamI0;
        List<RenderItem> childrenComponent;
        RenderItem renderItem;
        BusinessItem businessItem;
        InterfaceC1186810gse interfaceC1186810gse2;
        List<String> listLJJJLZIJ = LJJJLZIJ();
        FilterViewModel filterViewModel = this.b;
        String searchType = null;
        if (filterViewModel != null && (interfaceC1186810gse2 = filterViewModel.p) != null) {
            mob = interfaceC1186810gse2.getMob();
        } else {
            mob = null;
        }
        SearchFilterBackAreaClick searchFilterBackAreaClick = new SearchFilterBackAreaClick();
        if (mob != null) {
            enterFrom = mob.getEnterFrom();
        } else {
            enterFrom = null;
        }
        searchFilterBackAreaClick.LJJ(enterFrom);
        RenderItem renderItemLIZ = LIZ();
        if (renderItemLIZ != null && (childrenComponent = renderItemLIZ.getChildrenComponent()) != null && (renderItem = (RenderItem) CollectionsKt___CollectionsKt.getOrNull(childrenComponent, 0)) != null && (businessItem = renderItem.getBusinessItem()) != null) {
            type = businessItem.getType();
        } else {
            type = null;
        }
        searchFilterBackAreaClick.LJIJJLI("filter_type", type);
        ArrayList arrayList = (ArrayList) listLJJJLZIJ;
        searchFilterBackAreaClick.LJIJJLI("filter_option_num", String.valueOf(arrayList.size()));
        Intrinsics.checkNotNull(searchFilterBackAreaClick, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.components.filter.mob.BaseFilterMobEvent");
        if (mob != null) {
            strW0 = mob.w0();
        } else {
            strW0 = null;
        }
        searchFilterBackAreaClick.LJJIIZ(strW0);
        if (mob != null) {
            strW02 = mob.w0();
        } else {
            strW02 = null;
        }
        searchFilterBackAreaClick.LJJIII(strW02);
        if (mob != null && (searchResultParamI0 = mob.i0()) != null) {
            keyword = searchResultParamI0.getKeyword();
        } else {
            keyword = null;
        }
        searchFilterBackAreaClick.LJJIIZI(keyword);
        searchFilterBackAreaClick.LJJIIJ(ProfileManager.VERSION);
        FilterViewModel filterViewModel2 = this.b;
        if (filterViewModel2 != null && (interfaceC1186810gse = filterViewModel2.p) != null && (mob2 = interfaceC1186810gse.getMob()) != null) {
            searchType = mob2.getSearchType();
        }
        searchFilterBackAreaClick.LJIJJLI("search_type", searchType);
        Intrinsics.checkNotNull(searchFilterBackAreaClick, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.components.filter.mob.BaseFilterMobEvent");
        if (arrayList.size() > 0) {
            String string = listLJJJLZIJ.toString();
            int length = string.length();
            if (length < 2) {
                strSubstring = "";
            } else {
                strSubstring = string.substring(1, length - 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            }
            searchFilterBackAreaClick.LJIJJLI("filter_option_list", strSubstring);
            Intrinsics.checkNotNull(searchFilterBackAreaClick, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.components.filter.mob.BaseFilterMobEvent");
        }
        searchFilterBackAreaClick.post();
    }

    @Override // com.ss.android.ugc.aweme.search.filter.component.BaseFilterSubBoardView
    public final void LJJJJI() {
        InterfaceC1188230guw mob;
        String type;
        String searchType;
        String strW0;
        String strW02;
        SearchResultParam searchResultParamI0;
        InterfaceC1186810gse interfaceC1186810gse;
        InterfaceC1188230guw mob2;
        List<RenderItem> childrenComponent;
        RenderItem renderItem;
        BusinessItem businessItem;
        InterfaceC1186810gse interfaceC1186810gse2;
        FilterViewModel filterViewModel = this.b;
        String keyword = null;
        if (filterViewModel != null && (interfaceC1186810gse2 = filterViewModel.p) != null) {
            mob = interfaceC1186810gse2.getMob();
        } else {
            mob = null;
        }
        ClickSearchFilterMobEvent clickSearchFilterMobEvent = new ClickSearchFilterMobEvent();
        RenderItem renderItemLIZ = LIZ();
        if (renderItemLIZ != null && (childrenComponent = renderItemLIZ.getChildrenComponent()) != null && (renderItem = (RenderItem) CollectionsKt___CollectionsKt.getOrNull(childrenComponent, 0)) != null && (businessItem = renderItem.getBusinessItem()) != null) {
            type = businessItem.getType();
        } else {
            type = null;
        }
        clickSearchFilterMobEvent.LJJI("filter_type", type);
        clickSearchFilterMobEvent.LJJI("button_type", "close_filter");
        FilterViewModel filterViewModel2 = this.b;
        if (filterViewModel2 != null && (interfaceC1186810gse = filterViewModel2.p) != null && (mob2 = interfaceC1186810gse.getMob()) != null) {
            searchType = mob2.getSearchType();
        } else {
            searchType = null;
        }
        clickSearchFilterMobEvent.LJLIIIL(searchType);
        if (mob != null) {
            strW0 = mob.w0();
        } else {
            strW0 = null;
        }
        clickSearchFilterMobEvent.LJJLL(strW0);
        clickSearchFilterMobEvent.LJJI("is_hidden", ProfileManager.VERSION);
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        if (mob != null) {
            strW02 = mob.w0();
        } else {
            strW02 = null;
        }
        clickSearchFilterMobEvent.LJJLIIIJL(c882420Ycn.LJFF(strW02));
        if (mob != null && (searchResultParamI0 = mob.i0()) != null) {
            keyword = searchResultParamI0.getKeyword();
        }
        clickSearchFilterMobEvent.LJJZ(keyword);
        clickSearchFilterMobEvent.post();
    }

    @Override // com.ss.android.ugc.aweme.search.filter.component.BaseFilterSubBoardView
    public final void LJJJJIZL() {
        InterfaceC1188230guw mob;
        String type;
        String searchType;
        String strW0;
        String strW02;
        SearchResultParam searchResultParamI0;
        InterfaceC1186810gse interfaceC1186810gse;
        InterfaceC1188230guw mob2;
        List<RenderItem> childrenComponent;
        RenderItem renderItem;
        BusinessItem businessItem;
        InterfaceC1186810gse interfaceC1186810gse2;
        FilterViewModel filterViewModel = this.b;
        String keyword = null;
        if (filterViewModel != null && (interfaceC1186810gse2 = filterViewModel.p) != null) {
            mob = interfaceC1186810gse2.getMob();
        } else {
            mob = null;
        }
        ClickSearchFilterMobEvent clickSearchFilterMobEvent = new ClickSearchFilterMobEvent();
        RenderItem renderItemLIZ = LIZ();
        if (renderItemLIZ != null && (childrenComponent = renderItemLIZ.getChildrenComponent()) != null && (renderItem = (RenderItem) CollectionsKt___CollectionsKt.getOrNull(childrenComponent, 0)) != null && (businessItem = renderItem.getBusinessItem()) != null) {
            type = businessItem.getType();
        } else {
            type = null;
        }
        clickSearchFilterMobEvent.LJJI("filter_type", type);
        clickSearchFilterMobEvent.LJJI("button_type", "open_filter");
        FilterViewModel filterViewModel2 = this.b;
        if (filterViewModel2 != null && (interfaceC1186810gse = filterViewModel2.p) != null && (mob2 = interfaceC1186810gse.getMob()) != null) {
            searchType = mob2.getSearchType();
        } else {
            searchType = null;
        }
        clickSearchFilterMobEvent.LJLIIIL(searchType);
        if (mob != null) {
            strW0 = mob.w0();
        } else {
            strW0 = null;
        }
        clickSearchFilterMobEvent.LJJLL(strW0);
        clickSearchFilterMobEvent.LJJI("is_hidden", ProfileManager.VERSION);
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        if (mob != null) {
            strW02 = mob.w0();
        } else {
            strW02 = null;
        }
        clickSearchFilterMobEvent.LJJLIIIJL(c882420Ycn.LJFF(strW02));
        if (mob != null && (searchResultParamI0 = mob.i0()) != null) {
            keyword = searchResultParamI0.getKeyword();
        }
        clickSearchFilterMobEvent.LJJZ(keyword);
        clickSearchFilterMobEvent.post();
    }

    @Override // com.ss.android.ugc.aweme.search.filter.component.FilterBoardView, com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
    public final void LJIIIZ(List<? extends SelectItemStatus> subSelectItemStatus) {
        Intrinsics.checkNotNullParameter(subSelectItemStatus, "subSelectItemStatus");
        RenderItem renderItemLIZ = LIZ();
        if (renderItemLIZ != null) {
            LJIIJ(renderItemLIZ);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.filter.component.FilterBoardView, X.C1187580gtt, com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
    public final void LJIIJ(RenderItem renderItem) {
        Intrinsics.checkNotNullParameter(renderItem, "renderItem");
        super.LJIIJ(renderItem);
        ImageView imageView = this.f12121t;
        Intrinsics.checkNotNullExpressionValue(imageView, "<get-freshIcon>(...)");
        LJJ(imageView, false);
    }

    @Override // X.C1187580gtt, X.AbstractViewOnClickListenerC1187620gtx
    public final void LJIJJLI(FilterViewModel viewModel, RenderItem renderItem) {
        ViewGroup.LayoutParams layoutParams;
        Object layoutParams2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(renderItem, "renderItem");
        super.LJIJJLI(viewModel, renderItem);
        SmartImageView smartImageView = this.i;
        ViewGroup.MarginLayoutParams marginLayoutParams = null;
        if (smartImageView != null) {
            layoutParams = smartImageView.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            SmartImageView smartImageView2 = this.i;
            if (smartImageView2 != null) {
                layoutParams2 = smartImageView2.getLayoutParams();
            } else {
                layoutParams2 = null;
            }
            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                marginLayoutParams.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 2.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            SmartImageView smartImageView3 = this.i;
            if (smartImageView3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView3, marginLayoutParams);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.search.filter.component.BaseFilterSubBoardView
    public final void LJJJJL(View view, boolean z) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        ViewParent parent;
        FilterBoard filterBoard;
        FilterBoard filterBoard2;
        FilterBoard filterBoard3;
        FilterBoard filterBoard4;
        FilterBoard filterBoard5;
        FilterBoard filterBoard6;
        super.LJJJJL(view, z);
        FilterViewModel filterViewModel = this.b;
        if (filterViewModel != null && (filterBoard6 = filterViewModel.g) != null) {
            filterBoard6.setContentType("poi_multi_dropdown");
        }
        if (((Boolean) this.F.getValue()).booleanValue()) {
            View view2 = this.z;
            Object parent2 = null;
            if (view2 != null) {
                layoutParams = view2.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if (layoutParams instanceof LinearLayout.LayoutParams) {
                FilterViewModel filterViewModel2 = this.b;
                if (filterViewModel2 != null && (filterBoard5 = filterViewModel2.g) != null) {
                    layoutParams2 = filterBoard5.getLayoutParams();
                } else {
                    layoutParams2 = null;
                }
                if (layoutParams2 instanceof FrameLayout.LayoutParams) {
                    LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(C14HI.LIZIZ(this.a.getContext(), null, null), -2);
                    layoutParams4.gravity = 17;
                    View view3 = this.z;
                    Intrinsics.checkNotNull(view3, "null cannot be cast to non-null type android.widget.LinearLayout");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams4);
                    FilterViewModel filterViewModel3 = this.b;
                    if (filterViewModel3 != null && (filterBoard4 = filterViewModel3.g) != null) {
                        layoutParams3 = filterBoard4.getLayoutParams();
                    } else {
                        layoutParams3 = null;
                    }
                    if (layoutParams3 instanceof FrameLayout.LayoutParams) {
                        ((FrameLayout.LayoutParams) layoutParams3).gravity = 17;
                        FilterViewModel filterViewModel4 = this.b;
                        if (filterViewModel4 != null && (filterBoard3 = filterViewModel4.g) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(filterBoard3, layoutParams3);
                        }
                    }
                    FilterViewModel filterViewModel5 = this.b;
                    if (filterViewModel5 != null && (filterBoard2 = filterViewModel5.g) != null) {
                        parent = filterBoard2.getParent();
                    } else {
                        parent = null;
                    }
                    if (parent instanceof View) {
                        FilterViewModel filterViewModel6 = this.b;
                        if (filterViewModel6 != null && (filterBoard = filterViewModel6.g) != null) {
                            parent2 = filterBoard.getParent();
                        }
                        Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.View");
                        View view4 = (View) parent2;
                        ViewGroup.LayoutParams layoutParams5 = view4.getLayoutParams();
                        layoutParams5.width = -1;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, layoutParams5);
                    }
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiFilterBoardView(View root, SmartImageView rightIcon, TextView text) {
        super(root, rightIcon, text);
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(rightIcon, "rightIcon");
        Intrinsics.checkNotNullParameter(text, "text");
        this.F = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(826));
    }
}
