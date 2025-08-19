package com.ss.android.ugc.aweme.search.filter.good;

import X.C0XNL;
import X.C1180830gj0;
import X.C1184560gp1;
import X.C1185850gr6;
import X.C1187600gtv;
import X.C895310Yxa;
import X.C901003Xh;
import X.C938603ev;
import X.InterfaceC1185820gr3;
import X.InterfaceC1186800gsd;
import X.InterfaceC1186810gse;
import X.InterfaceC1188230guw;
import Y.ACListenerS11S1200000_26;
import Y.ACListenerS39S0200000_26;
import Y.ATListenerS632S0100000_26;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.drawable.RotatingDrawable;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderLine;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectInfo;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectItemStatus;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import com.ss.android.ugc.aweme.search.components.filter.mob.SearchFilterClearShow;
import com.ss.android.ugc.aweme.search.components.filter.mob.TrendingShowMobEvent;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.search.filter.component.FilterBoardView;
import com.ss.android.ugc.aweme.search.filter.component.FilterBoardView$adapter$1;
import com.ss.android.ugc.aweme.search.filter.good.GoodFilterBoardView;
import com.ss.android.ugc.aweme.search.mob.BaseFilterMobEvent;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class GoodFilterBoardView extends FilterBoardView {

    /* renamed from: J, reason: collision with root package name */
    public static final /* synthetic */ int f12127J = 0;
    public int F;
    public C1185850gr6 G;
    public boolean H;
    public View I;

    public static final class Companion {

        public static final class Event extends BaseFilterMobEvent<Event> {
            public Event() {
                super("search_filter_click_more");
            }
        }
    }

    public final boolean LJJJZ() {
        RenderItem renderItemLIZ = LIZ();
        if (renderItemLIZ == null || !renderItemLIZ.getFilterBoardNewStyle()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.search.filter.component.FilterBoardView, com.ss.android.ugc.aweme.search.filter.component.BaseFilterSubBoardView, X.AbstractViewOnClickListenerC1187620gtx, com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
    public final void onPutCachedPool() {
        super.onPutCachedPool();
        IMExtKt.LJIILJJIL(this.a, 0);
        IMExtKt.setLeftMargin(this.a, 0);
        this.F = 0;
        this.G = null;
        this.H = false;
        this.I = null;
        this.A = new LinkedHashMap();
    }

    @Override // com.ss.android.ugc.aweme.search.filter.component.BaseFilterSubBoardView
    public final boolean LJJJJJL() {
        FilterViewModel filterViewModel;
        InterfaceC1186810gse interfaceC1186810gse;
        if (LJJJZ() || (filterViewModel = this.b) == null || (interfaceC1186810gse = filterViewModel.p) == null || !interfaceC1186810gse.needStickFilter(C938603ev.LIZ(505))) {
            return false;
        }
        interfaceC1186810gse.scrollToSortsViewHolder(Float.MAX_VALUE);
        return true;
    }

    @Override // com.ss.android.ugc.aweme.search.filter.component.BaseFilterSubBoardView
    public final float LJJJI() {
        SelectInfo selectInfo;
        List<RenderLine> renderInfo;
        FilterViewModel filterViewModel = this.b;
        if (filterViewModel != null && (selectInfo = filterViewModel.a) != null && (renderInfo = selectInfo.getRenderInfo()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : renderInfo) {
                List<RenderItem> renderItemList = ((RenderLine) obj).getRenderItemList();
                if (renderItemList != null && !renderItemList.isEmpty()) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.size() == 1) {
                return super.LJJJI();
            }
        }
        return super.LJJJI() + C938603ev.LIZ(10);
    }

    public final void LJJL() {
        int size;
        List<SelectItemStatus> subSelectStatus;
        RenderItem renderItemLIZ = LIZ();
        if (renderItemLIZ != null && (subSelectStatus = renderItemLIZ.getSubSelectStatus()) != null) {
            size = subSelectStatus.size();
        } else {
            size = 0;
        }
        Integer uiMode = null;
        if (size == 0) {
            DmtTextView dmtTextView = this.v;
            if (dmtTextView != null) {
                Context context = this.a.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                RenderItem renderItemLIZ2 = LIZ();
                if (renderItemLIZ2 != null) {
                    uiMode = renderItemLIZ2.getUiMode();
                }
                dmtTextView.setTextColor(C1180830gj0.LIZ(R.color.__res_0x7f061856, context, uiMode));
                return;
            }
            return;
        }
        DmtTextView dmtTextView2 = this.v;
        if (dmtTextView2 == null) {
            return;
        }
        Context context2 = this.a.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        RenderItem renderItemLIZ3 = LIZ();
        if (renderItemLIZ3 != null) {
            uiMode = renderItemLIZ3.getUiMode();
        }
        dmtTextView2.setTextColor(C1180830gj0.LIZ(R.color.TextPrimary, context2, uiMode));
    }

    @Override // com.ss.android.ugc.aweme.search.filter.component.FilterBoardView, com.ss.android.ugc.aweme.search.filter.component.BaseFilterSubBoardView
    public final View LJJJ() throws Throwable {
        Integer uiMode;
        SearchResultParam searchResultParamI0;
        String strW0;
        RenderItem renderItemLIZ;
        int size;
        List<RenderItem> childrenComponent;
        Integer uiMode2;
        InterfaceC1186810gse interfaceC1186810gse;
        InterfaceC1188230guw mob;
        InterfaceC1186810gse interfaceC1186810gse2;
        InterfaceC1188230guw mob2;
        if (!LJJJZ()) {
            return super.LJJJ();
        }
        if (this.z == null) {
            Integer uiMode3 = null;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a.getContext()), R.layout.__res_0x7f0d2fe8, null, false);
            RenderItem renderItemLIZ2 = LIZ();
            if (renderItemLIZ2 != null) {
                uiMode = renderItemLIZ2.getUiMode();
            } else {
                uiMode = null;
            }
            if (uiMode != null) {
                Context context = this.a.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setBackgroundColor(C1184560gp1.LIZIZ(context, R.color.BGPrimary, 16, false));
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b11);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            final RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            FilterViewModel filterViewModel = this.b;
            if (filterViewModel != null && (interfaceC1186810gse2 = filterViewModel.p) != null && (mob2 = interfaceC1186810gse2.getMob()) != null) {
                searchResultParamI0 = mob2.i0();
            } else {
                searchResultParamI0 = null;
            }
            FilterViewModel filterViewModel2 = this.b;
            if (filterViewModel2 != null && (interfaceC1186810gse = filterViewModel2.p) != null && (mob = interfaceC1186810gse.getMob()) != null) {
                strW0 = mob.w0();
            } else {
                strW0 = null;
            }
            this.v = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b1__res_0x7f0a115f);
            LJJL();
            this.w = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b15);
            this.x = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b17);
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b16);
            this.y = imageView;
            if (imageView != null) {
                RotatingDrawable rotatingDrawable = new RotatingDrawable(ContextCompat.getDrawable(this.f.getContext(), R.drawable.__res_0x7f0854ed));
                rotatingDrawable.start();
                imageView.setImageDrawable(rotatingDrawable);
            }
            recyclerView.setAdapter(this.B);
            recyclerView.setLayoutManager(new GoodFilterLinearLayoutManager(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext()));
            recyclerView.setItemAnimator(null);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.opy);
            final RecyclerView recyclerView2 = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b12);
            if (LJJJZ() && (renderItemLIZ = LIZ()) != null && renderItemLIZ.getFilterBoardSidebarShow() && this.G != null) {
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
                }
                if (recyclerView2 != null) {
                    recyclerView2.setAdapter(this.G);
                }
                C1185850gr6 c1185850gr6 = this.G;
                if (c1185850gr6 != null) {
                    RenderItem renderItemLIZ3 = LIZ();
                    if (renderItemLIZ3 != null) {
                        uiMode2 = renderItemLIZ3.getUiMode();
                    } else {
                        uiMode2 = null;
                    }
                    c1185850gr6.d = uiMode2;
                }
                C1185850gr6 c1185850gr62 = this.G;
                if (c1185850gr62 != null) {
                    c1185850gr62.e = this.b;
                    RenderItem renderItemLIZ4 = LIZ();
                    if (renderItemLIZ4 != null && (childrenComponent = renderItemLIZ4.getChildrenComponent()) != null) {
                        size = childrenComponent.size();
                    } else {
                        size = 0;
                    }
                    c1185850gr62.f = size;
                }
                C1185850gr6 c1185850gr63 = this.G;
                if (c1185850gr63 != null) {
                    c1185850gr63.g = LJJJIL().LJIIL;
                }
                if (recyclerView2 != null) {
                    recyclerView2.setLayoutManager(new LinearLayoutManager(this.a.getContext(), 1, false));
                    recyclerView2.setItemAnimator(null);
                }
                this.I = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tf9);
                C1185850gr6 c1185850gr64 = this.G;
                if (c1185850gr64 != null) {
                    c1185850gr64.c = new InterfaceC1185820gr3() { // from class: X.0gr7
                        @Override // X.InterfaceC1185820gr3
                        public final void LIZ(int i) {
                            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                            if ((layoutManager instanceof LinearLayoutManager) && layoutManager != null) {
                                GoodFilterBoardView goodFilterBoardView = this;
                                goodFilterBoardView.H = false;
                                C1185850gr6 c1185850gr65 = goodFilterBoardView.G;
                                if (c1185850gr65 != null) {
                                    c1185850gr65.b = i;
                                    c1185850gr65.notifyDataSetChanged();
                                }
                                recyclerView.smoothScrollToPosition(i);
                            }
                        }

                        @Override // X.InterfaceC1185820gr3
                        public final void LIZIZ(boolean z) {
                            Integer uiMode4;
                            GradientDrawable gradientDrawable = new GradientDrawable();
                            if (z) {
                                gradientDrawable.setCornerRadii(new float[]{0.0f, 0.0f, C938603ev.LIZ(8), C938603ev.LIZ(8), 0.0f, 0.0f, 0.0f, 0.0f});
                            } else {
                                gradientDrawable.setCornerRadius(0.0f);
                            }
                            Context context2 = this.a.getContext();
                            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                            RenderItem renderItemLIZ5 = this.LIZ();
                            if (renderItemLIZ5 != null) {
                                uiMode4 = renderItemLIZ5.getUiMode();
                            } else {
                                uiMode4 = null;
                            }
                            gradientDrawable.setColor(C1180830gj0.LIZ(R.color.__res_0x7f061851, context2, uiMode4));
                            View view = this.I;
                            if (view != null) {
                                view.setBackground(gradientDrawable);
                            }
                        }
                    };
                }
                recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: X.0gsK
                    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                    public final void onScrolled(RecyclerView recyclerView3, int i, int i2) {
                        RecyclerView.LayoutManager layoutManager;
                        LinearLayoutManager linearLayoutManager;
                        List<? extends T> list;
                        Intrinsics.checkNotNullParameter(recyclerView3, "recyclerView");
                        super.onScrolled(recyclerView3, i, i2);
                        if (!this.H) {
                            return;
                        }
                        RecyclerView recyclerView4 = recyclerView2;
                        LinearLayoutManager linearLayoutManager2 = null;
                        if (recyclerView4 != null) {
                            layoutManager = recyclerView4.getLayoutManager();
                        } else {
                            layoutManager = null;
                        }
                        if (layoutManager instanceof LinearLayoutManager) {
                            linearLayoutManager = (LinearLayoutManager) layoutManager;
                        } else {
                            linearLayoutManager = null;
                        }
                        RecyclerView.LayoutManager layoutManager2 = recyclerView3.getLayoutManager();
                        if (layoutManager2 instanceof LinearLayoutManager) {
                            linearLayoutManager2 = (LinearLayoutManager) layoutManager2;
                        }
                        if (linearLayoutManager != null && linearLayoutManager2 != null) {
                            this.F = linearLayoutManager2.findFirstVisibleItemPosition();
                            int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                            int i3 = this.F;
                            int size2 = 0;
                            if (iFindFirstVisibleItemPosition > i3) {
                                linearLayoutManager.scrollToPositionWithOffset(i3, 0);
                            } else {
                                int iFindFirstVisibleItemPosition2 = linearLayoutManager.findFirstVisibleItemPosition();
                                int i4 = this.F;
                                if (iFindFirstVisibleItemPosition2 < i4) {
                                    linearLayoutManager.scrollToPositionWithOffset(i4, 0);
                                }
                            }
                            C1185850gr6 c1185850gr65 = this.G;
                            if (c1185850gr65 != null && (list = c1185850gr65.a) != 0) {
                                size2 = list.size();
                            }
                            if (!recyclerView3.canScrollVertically(1)) {
                                this.F = size2 - 1;
                            }
                            GoodFilterBoardView goodFilterBoardView = this;
                            C1185850gr6 c1185850gr66 = goodFilterBoardView.G;
                            if (c1185850gr66 != null) {
                                c1185850gr66.b = goodFilterBoardView.F;
                                c1185850gr66.notifyDataSetChanged();
                            }
                        }
                    }
                });
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(recyclerView, new ATListenerS632S0100000_26(this, 9));
            } else if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
            }
            FilterViewModel filterViewModel3 = this.b;
            if (filterViewModel3 == null || !filterViewModel3.C) {
                EcommerceService.LIZ.getClass();
                EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
                if (ecommerceServiceLIZIZ != null) {
                    ecommerceServiceLIZIZ.fromPhotoSearch(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext());
                }
            }
            ViewGroup viewGroup = this.w;
            if (viewGroup != null) {
                viewGroup.setBackground(ContextCompat.getDrawable(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext(), R.drawable.__res_0x7f0854f0));
            }
            DmtTextView dmtTextView = this.x;
            if (dmtTextView != null) {
                dmtTextView.setBackground(ContextCompat.getDrawable(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext(), R.drawable.__res_0x7f0854f0));
            }
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(UIUtils.dip2Px(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext(), 22.0f));
            Context context2 = this.a.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            RenderItem renderItemLIZ5 = LIZ();
            if (renderItemLIZ5 != null) {
                uiMode3 = renderItemLIZ5.getUiMode();
            }
            gradientDrawable.setColor(C1180830gj0.LIZ(R.color.BGInput, context2, uiMode3));
            DmtTextView dmtTextView2 = this.v;
            if (dmtTextView2 != null) {
                dmtTextView2.setBackground(gradientDrawable);
            }
            SearchFilterClearShow searchFilterClearShow = new SearchFilterClearShow();
            searchFilterClearShow.LJJIIZ(strW0);
            Context context3 = this.a.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            LJJIIZI(searchFilterClearShow, searchResultParamI0, context3);
            searchFilterClearShow.LJJIIJ(ProfileManager.VERSION);
            searchFilterClearShow.post();
            DmtTextView dmtTextView3 = this.v;
            if (dmtTextView3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView3, new ACListenerS11S1200000_26(this, strW0, searchResultParamI0, 1));
            }
            LJJJJZ();
            DmtTextView dmtTextView4 = this.x;
            if (dmtTextView4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView4, new ACListenerS39S0200000_26(this, searchResultParamI0, 26));
                FilterViewModel filterViewModel4 = this.b;
                if (filterViewModel4 != null) {
                    filterViewModel4.n = new WeakReference<>(dmtTextView4);
                }
            }
            this.z = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        View view = this.z;
        Intrinsics.checkNotNull(view);
        return view;
    }

    @Override // com.ss.android.ugc.aweme.search.filter.component.BaseFilterSubBoardView
    public final void LJJJJJ(RenderItem renderItem) {
        Intrinsics.checkNotNullParameter(renderItem, "renderItem");
        if (LJJJZ()) {
            return;
        }
        super.LJJJJJ(renderItem);
    }

    @Override // com.ss.android.ugc.aweme.search.filter.component.FilterBoardView
    public final void LJJJJLI(RenderItem renderItem) {
        boolean filterBoardNewStyle;
        if (renderItem != null) {
            RenderItem renderItemLIZ = LIZ();
            if (renderItemLIZ != null) {
                filterBoardNewStyle = renderItemLIZ.getFilterBoardNewStyle();
            } else {
                filterBoardNewStyle = false;
            }
            renderItem.setFilterBoardNewStyle(filterBoardNewStyle);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.filter.component.FilterBoardView, com.ss.android.ugc.aweme.search.filter.component.BaseFilterSubBoardView, X.C1187580gtt, X.AbstractC1186690gsS, X.AbstractViewOnClickListenerC1187620gtx, android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJJJLZIJ(this, view);
        } else {
            OperateMonitor.onClick(view, GoodFilterBoardView.class.getName());
            LJJJLZIJ(this, view);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.filter.component.FilterBoardView, com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
    public final void LJIIIZ(List<? extends SelectItemStatus> subSelectItemStatus) {
        GoodFilterBoardDialog goodFilterBoardDialog;
        Intrinsics.checkNotNullParameter(subSelectItemStatus, "subSelectItemStatus");
        super.LJIIIZ(subSelectItemStatus);
        if (LJJJZ()) {
            FilterViewModel filterViewModel = this.b;
            if (filterViewModel != null && (goodFilterBoardDialog = filterViewModel.h) != null) {
                goodFilterBoardDialog.showLoading();
            }
            C1185850gr6 c1185850gr6 = this.G;
            if (c1185850gr6 != null) {
                c1185850gr6.notifyDataSetChanged();
            }
            LJJL();
        }
    }

    @Override // com.ss.android.ugc.aweme.search.filter.component.FilterBoardView
    public final void LJJJJZI(float f) {
        ViewGroup viewGroup = this.w;
        if (viewGroup != null) {
            viewGroup.setAlpha(f);
        }
        DmtTextView dmtTextView = this.x;
        if (dmtTextView != null) {
            dmtTextView.setAlpha(f);
        }
        if (f == 1.0f) {
            ImageView imageView = this.y;
            if (imageView != null) {
                imageView.setVisibility(0);
                return;
            }
            return;
        }
        ImageView imageView2 = this.y;
        if (imageView2 == null) {
            return;
        }
        imageView2.setVisibility(4);
    }

    @Override // com.ss.android.ugc.aweme.search.filter.component.FilterBoardView
    public final void LJJJLIIL(RenderItem renderItem) {
        RenderItem renderItemLIZ;
        Object obj;
        C1185850gr6 c1185850gr6;
        Intrinsics.checkNotNullParameter(renderItem, "renderItem");
        if (LJJJZ() && (renderItemLIZ = LIZ()) != null && renderItemLIZ.getFilterBoardSidebarShow()) {
            if (this.G == null) {
                this.G = new C1185850gr6();
            }
            C1185850gr6 c1185850gr62 = this.G;
            if (c1185850gr62 != null) {
                obj = c1185850gr62.a;
            } else {
                obj = null;
            }
            if (!Intrinsics.areEqual(obj, renderItem.getChildrenComponent()) && (c1185850gr6 = this.G) != null) {
                List<RenderItem> childrenComponent = renderItem.getChildrenComponent();
                if (childrenComponent == null) {
                    childrenComponent = new ArrayList<>();
                }
                c1185850gr6.setData(childrenComponent);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.search.filter.component.BaseFilterSubBoardView
    public final void LJJJJL(View view, boolean z) {
        Integer uiMode;
        GoodFilterBoardDialog goodFilterBoardDialog;
        if (LJJJZ()) {
            FilterViewModel filterViewModel = this.b;
            if (filterViewModel != null) {
                View content = LJJJ();
                RenderItem renderItemLIZ = LIZ();
                if (renderItemLIZ != null) {
                    uiMode = renderItemLIZ.getUiMode();
                } else {
                    uiMode = null;
                }
                InterfaceC1186800gsd interfaceC1186800gsd = new InterfaceC1186800gsd() { // from class: X.0gsJ
                    @Override // X.InterfaceC1186800gsd
                    public final boolean LIZ() {
                        return this.LIZ.LJJJZ();
                    }

                    @Override // X.InterfaceC1186800gsd
                    public final void LIZJ() {
                        this.LIZ.LJJJJ();
                    }

                    @Override // X.InterfaceC1186800gsd
                    public final void LJFF() {
                        GoodFilterBoardView goodFilterBoardView = this.LIZ;
                        goodFilterBoardView.s = false;
                        RenderItem renderItemLIZ2 = goodFilterBoardView.LIZ();
                        if (renderItemLIZ2 != null) {
                            this.LIZ.LJIIJ(renderItemLIZ2);
                        }
                    }

                    @Override // X.InterfaceC1186800gsd
                    public final boolean LIZIZ() {
                        List<SelectItemStatus> subSelectStatus;
                        RenderItem renderItemLIZ2 = this.LIZ.LIZ();
                        if (renderItemLIZ2 != null && (subSelectStatus = renderItemLIZ2.getSubSelectStatus()) != null && subSelectStatus.size() != 0) {
                            return false;
                        }
                        DmtTextView dmtTextView = this.LIZ.x;
                        if (dmtTextView != null) {
                            dmtTextView.setText(R.string.__res_0x7f1178b3);
                        }
                        DmtTextView dmtTextView2 = this.LIZ.x;
                        if (dmtTextView2 != null) {
                            dmtTextView2.setAlpha(1.0f);
                            return true;
                        }
                        return true;
                    }

                    @Override // X.InterfaceC1186800gsd
                    public final void LJI() {
                        RecyclerView recyclerView;
                        List list;
                        LinearLayoutManager linearLayoutManager;
                        Integer numValueOf;
                        GoodFilterBoardView goodFilterBoardView = this.LIZ;
                        View view2 = goodFilterBoardView.z;
                        RecyclerView.LayoutManager layoutManager = null;
                        if (view2 != null) {
                            recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.b11);
                        } else {
                            recyclerView = null;
                        }
                        FilterBoardView$adapter$1 filterBoardView$adapter$1 = goodFilterBoardView.B;
                        if (filterBoardView$adapter$1 != null) {
                            list = filterBoardView$adapter$1.a;
                        } else {
                            list = null;
                        }
                        int i = 0;
                        if (list != null) {
                            int size = list.size();
                            int i2 = 0;
                            while (true) {
                                if (i2 >= size) {
                                    break;
                                }
                                if (Intrinsics.areEqual(((RenderItem) list.get(i2)).getComponentType(), "PRICE_FILTER")) {
                                    i = i2;
                                    break;
                                }
                                i2++;
                            }
                        }
                        if (recyclerView != null) {
                            layoutManager = recyclerView.getLayoutManager();
                        }
                        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null && (numValueOf = Integer.valueOf(linearLayoutManager.findFirstVisibleItemPosition())) != null && numValueOf.intValue() == i) {
                            return;
                        }
                        goodFilterBoardView.H = true;
                        if (recyclerView == null) {
                            return;
                        }
                        recyclerView.smoothScrollToPosition(i);
                    }

                    @Override // X.InterfaceC1186800gsd
                    public final void LIZLLL(float f) {
                        this.LIZ.LJJJJZI(f);
                    }

                    @Override // X.InterfaceC1186800gsd
                    public final void LJ(Integer num) {
                        RecyclerView recyclerView;
                        int size;
                        RecyclerView.LayoutManager layoutManager;
                        LinearLayoutManager linearLayoutManager;
                        List<? extends T> list;
                        GoodFilterBoardView goodFilterBoardView = this.LIZ;
                        View view2 = goodFilterBoardView.z;
                        Integer numValueOf = null;
                        if (view2 != null) {
                            recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.b11);
                        } else {
                            recyclerView = null;
                        }
                        FilterBoardView$adapter$1 filterBoardView$adapter$1 = goodFilterBoardView.B;
                        if (filterBoardView$adapter$1 != null && (list = filterBoardView$adapter$1.a) != 0) {
                            size = list.size();
                        } else {
                            size = 0;
                        }
                        if (num != null && num.intValue() >= 0 && num.intValue() < size) {
                            if (recyclerView != null) {
                                layoutManager = recyclerView.getLayoutManager();
                            } else {
                                layoutManager = null;
                            }
                            if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                                numValueOf = Integer.valueOf(linearLayoutManager.findFirstVisibleItemPosition());
                            }
                            if (!Intrinsics.areEqual(numValueOf, num)) {
                                goodFilterBoardView.H = true;
                                if (recyclerView != null) {
                                    recyclerView.smoothScrollToPosition(num.intValue());
                                }
                            }
                        }
                    }
                };
                Intrinsics.checkNotNullParameter(content, "content");
                filterViewModel.i = interfaceC1186800gsd;
                if (filterViewModel.h == null) {
                    Context context = content.getContext();
                    if (context != null) {
                        goodFilterBoardDialog = new GoodFilterBoardDialog(context, R.style.__res_0x7f1207af);
                    } else {
                        goodFilterBoardDialog = null;
                    }
                    filterViewModel.h = goodFilterBoardDialog;
                    View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2fe5, (ViewGroup) null);
                    GoodFilterBoardDialog goodFilterBoardDialog2 = filterViewModel.h;
                    if (goodFilterBoardDialog2 != null) {
                        goodFilterBoardDialog2.setContentView(viewInflate);
                    }
                }
                GoodFilterBoardDialog goodFilterBoardDialog3 = filterViewModel.h;
                if (goodFilterBoardDialog3 != null) {
                    goodFilterBoardDialog3.showDialog(content, uiMode, interfaceC1186800gsd);
                    return;
                }
                return;
            }
            return;
        }
        super.LJJJJL(view, z);
    }

    public static void LJJJLZIJ(GoodFilterBoardView goodFilterBoardView, View view) {
        SearchResultParam searchResultParamI0;
        String imprId;
        String queryId;
        String groupId;
        String text;
        String filterOptionRank;
        String text2;
        RenderItem parentRenderItem;
        InterfaceC1186810gse interfaceC1186810gse;
        InterfaceC1188230guw mob;
        super.onClick(view);
        ItemMobParam itemMobParamLJJJIL = goodFilterBoardView.LJJJIL();
        Companion.Event event = new Companion.Event();
        RenderItem renderItemLIZ = goodFilterBoardView.LIZ();
        goodFilterBoardView.a.getContext();
        C1187600gtv.LIZ(event, itemMobParamLJJJIL, renderItemLIZ, goodFilterBoardView.b);
        event.post();
        FilterViewModel filterViewModel = goodFilterBoardView.b;
        String simpleName = null;
        if (filterViewModel != null && (interfaceC1186810gse = filterViewModel.p) != null && (mob = interfaceC1186810gse.getMob()) != null) {
            searchResultParamI0 = mob.i0();
        } else {
            searchResultParamI0 = null;
        }
        TrendingShowMobEvent trendingShowMobEvent = new TrendingShowMobEvent();
        trendingShowMobEvent.LJJIIZ(itemMobParamLJJJIL.LJIIL);
        RenderItem renderItemLIZ2 = goodFilterBoardView.LIZ();
        if (renderItemLIZ2 != null) {
            imprId = renderItemLIZ2.getImprId();
        } else {
            imprId = null;
        }
        trendingShowMobEvent.LJJIII(imprId);
        RenderItem renderItemLIZ3 = goodFilterBoardView.LIZ();
        if (renderItemLIZ3 != null) {
            queryId = renderItemLIZ3.getQueryId();
        } else {
            queryId = null;
        }
        trendingShowMobEvent.LJJIJL(queryId);
        trendingShowMobEvent.LJJJ("filter_search_words_panel");
        Context context = goodFilterBoardView.a.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        goodFilterBoardView.LJJIIZI(trendingShowMobEvent, searchResultParamI0, context);
        trendingShowMobEvent.LJJIJLIJ(goodFilterBoardView.LJJJIL().LJFF);
        trendingShowMobEvent.LJJIJIIJI(goodFilterBoardView.LJJJIL().LJJLIIIJJI);
        RenderItem renderItemLIZ4 = goodFilterBoardView.LIZ();
        if (renderItemLIZ4 != null) {
            groupId = renderItemLIZ4.getGroupId();
        } else {
            groupId = null;
        }
        trendingShowMobEvent.LJJIJIL(groupId);
        RenderItem renderItemLIZ5 = goodFilterBoardView.LIZ();
        if (renderItemLIZ5 != null) {
            text = renderItemLIZ5.getText();
        } else {
            text = null;
        }
        trendingShowMobEvent.LJJIL(text);
        RenderItem renderItemLIZ6 = goodFilterBoardView.LIZ();
        if (renderItemLIZ6 != null) {
            filterOptionRank = renderItemLIZ6.getFilterOptionRank();
        } else {
            filterOptionRank = null;
        }
        trendingShowMobEvent.LJJIJ(filterOptionRank);
        RenderItem renderItemLIZ7 = goodFilterBoardView.LIZ();
        if (renderItemLIZ7 != null && (parentRenderItem = renderItemLIZ7.getParentRenderItem()) != null) {
            text2 = parentRenderItem.getText();
        } else {
            text2 = null;
        }
        trendingShowMobEvent.LJJIJIIJIL(text2);
        trendingShowMobEvent.post();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(goodFilterBoardView.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.fi.goo3.GoodFilterBoardView", "com_ss_android_ugc_aweme_search_filter_good_GoodFilterBoardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoodFilterBoardView(View root, SmartImageView rightIcon, TextView text) {
        super(root, rightIcon, text);
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(rightIcon, "rightIcon");
        Intrinsics.checkNotNullParameter(text, "text");
    }

    @Override // com.ss.android.ugc.aweme.search.filter.component.FilterBoardView
    public final void LJJJLL(int i, int i2, View itemView) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int iIntValue;
        GoodFilterBoardDialog goodFilterBoardDialog;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        if (!LJJJZ()) {
            super.LJJJLL(i, i2, itemView);
            return;
        }
        ViewGroup.LayoutParams layoutParams = itemView.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            if (i == i2) {
                itemView.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                FilterViewModel filterViewModel = this.b;
                if (filterViewModel != null && (goodFilterBoardDialog = filterViewModel.h) != null && (numValueOf = Integer.valueOf(goodFilterBoardDialog.dialogContentHeight())) != null) {
                    iIntValue = (numValueOf.intValue() - ((int) C938603ev.LIZ(68))) - ((int) C901003Xh.LIZ(3.5f));
                } else {
                    iIntValue = 0;
                }
                marginLayoutParams.setMargins(0, 0, 0, iIntValue - itemView.getMeasuredHeight());
            } else {
                marginLayoutParams.setMargins(0, 0, 0, 0);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(itemView, marginLayoutParams);
        }
    }
}
