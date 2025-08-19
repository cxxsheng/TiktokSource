package com.ss.android.ugc.aweme.search.filter.good;

import X.C0XNL;
import X.C1187600gtv;
import X.C1214150hak;
import X.C938603ev;
import X.InterfaceC1186810gse;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderLine;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectInfo;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import com.ss.android.ugc.aweme.search.filter.component.FilterSingleSelectView;
import com.ss.android.ugc.aweme.search.mob.BaseSubFilterMobEvent;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class GoodFilterSingleSelectView extends FilterSingleSelectView {
    public static final /* synthetic */ int v = 0;
    public final DuxImageView u;

    public static final class Companion {

        public static final class EventSortClickMore extends BaseSubFilterMobEvent<EventSortClickMore> {
            public EventSortClickMore() {
                super("search_sort_click_more");
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.search.filter.component.BaseFilterSubBoardView
    public final boolean LJJJJJL() {
        InterfaceC1186810gse interfaceC1186810gse;
        FilterViewModel filterViewModel = this.b;
        if (filterViewModel != null) {
            interfaceC1186810gse = filterViewModel.p;
        } else {
            interfaceC1186810gse = null;
        }
        if (interfaceC1186810gse == null || !interfaceC1186810gse.needStickFilter(C938603ev.LIZ(279))) {
            return false;
        }
        interfaceC1186810gse.scrollToSortsViewHolder(Float.MAX_VALUE);
        return true;
    }

    @Override // com.ss.android.ugc.aweme.search.filter.component.FilterSingleSelectView, com.ss.android.ugc.aweme.search.filter.component.BaseFilterSubBoardView, X.AbstractViewOnClickListenerC1187620gtx, com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
    public final void onPutCachedPool() {
        super.onPutCachedPool();
        C1214150hak.LJII(this.a, 0);
        C1214150hak.LJI(this.a, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a, new FrameLayout.LayoutParams(-2, -2));
    }

    @Override // com.ss.android.ugc.aweme.search.filter.component.BaseFilterSubBoardView
    public final float LJJJI() {
        RenderLine renderLine;
        SelectInfo selectInfo;
        List<RenderLine> renderInfo;
        FilterViewModel filterViewModel = this.b;
        int bottomPadding = 0;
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
        RenderItem renderItemLIZ = LIZ();
        if (renderItemLIZ != null && renderItemLIZ.getAvoidBoardBottomPadding()) {
            return super.LJJJI();
        }
        RenderItem renderItemLIZ2 = LIZ();
        if (renderItemLIZ2 != null && renderItemLIZ2.getNewStyleWithTab()) {
            float fLJJJI = super.LJJJI();
            RenderItem renderItemLIZ3 = LIZ();
            if (renderItemLIZ3 != null && (renderLine = renderItemLIZ3.getRenderLine()) != null) {
                bottomPadding = renderLine.getBottomPadding();
            }
            return (float) Math.floor(fLJJJI + DuxUnitExtensionKt.dp2px(bottomPadding));
        }
        return super.LJJJI() + C938603ev.LIZ(10);
    }

    @Override // com.ss.android.ugc.aweme.search.filter.component.BaseFilterSubBoardView, X.C1187580gtt, X.AbstractC1186690gsS, X.AbstractViewOnClickListenerC1187620gtx, android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJJJJLI(this, view);
        } else {
            OperateMonitor.onClick(view, GoodFilterSingleSelectView.class.getName());
            LJJJJLI(this, view);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.filter.component.FilterSingleSelectView, X.C1187580gtt, com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
    public final void LJIIJ(RenderItem renderItem) {
        Intrinsics.checkNotNullParameter(renderItem, "renderItem");
        if (renderItem.getNewStyleWithTab()) {
            SmartImageView smartImageView = this.i;
            if (smartImageView != null) {
                C1214150hak.LJI(smartImageView, DuxUnitExtensionKt.dp2px(3));
            }
            SmartImageView smartImageView2 = this.i;
            if (smartImageView2 != null) {
                IMExtKt.LJIILIIL(smartImageView2, DuxUnitExtensionKt.dp2px(3));
            }
        }
        super.LJIIJ(renderItem);
    }

    public static void LJJJJLI(GoodFilterSingleSelectView goodFilterSingleSelectView, View view) {
        String simpleName;
        super.onClick(view);
        Companion.EventSortClickMore eventSortClickMore = new Companion.EventSortClickMore();
        ItemMobParam itemMobParamLJJJIL = goodFilterSingleSelectView.LJJJIL();
        RenderItem renderItemLIZ = goodFilterSingleSelectView.LIZ();
        goodFilterSingleSelectView.a.getContext();
        C1187600gtv.LIZ(eventSortClickMore, itemMobParamLJJJIL, renderItemLIZ, goodFilterSingleSelectView.b);
        eventSortClickMore.LJLLI("0");
        eventSortClickMore.post();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(goodFilterSingleSelectView.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.fi.goo3.GoodFilterSingleSelectView", "com_ss_android_ugc_aweme_search_filter_good_GoodFilterSingleSelectView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoodFilterSingleSelectView(View root, SmartImageView smartImageView, TextView textView, DuxImageView duxImageView) {
        super(root, null, smartImageView, null, textView);
        Intrinsics.checkNotNullParameter(root, "root");
        this.u = duxImageView;
    }
}
