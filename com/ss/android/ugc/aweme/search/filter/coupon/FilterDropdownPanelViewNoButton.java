package com.ss.android.ugc.aweme.search.filter.coupon;

import X.C0BFW;
import X.C0YN2;
import X.C1187580gtt;
import X.C1187600gtv;
import X.C1187660gu1;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.commodity.holder.selects.filters.items.FilterCornerBg;
import com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView;
import com.ss.android.ugc.aweme.discover.model.commodity.select.BusinessItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectItemStatus;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectStatusHelper;
import com.ss.android.ugc.aweme.search.components.filter.FilterContainerView;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import com.ss.android.ugc.aweme.search.filter.component.BaseFilterSubBoardView;
import com.ss.android.ugc.aweme.search.filter.component.panel.FilterDropdownPanelNoButton;
import com.ss.android.ugc.aweme.search.mob.BaseFilterMobEvent;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class FilterDropdownPanelViewNoButton extends BaseFilterSubBoardView implements C0BFW {
    public static final /* synthetic */ int w = 0;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f12126t;
    public final int u;
    public boolean v;

    public static final class Companion {

        public static final class EventOuterFilterClick extends BaseFilterMobEvent<EventOuterFilterClick> {
            public EventOuterFilterClick() {
                super("choose_search_filter");
            }
        }

        public static final class EventOuterFilterShow extends BaseFilterMobEvent<EventOuterFilterShow> {
            public EventOuterFilterShow() {
                super("search_filter_show");
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.search.filter.component.BaseFilterSubBoardView, X.AbstractViewOnClickListenerC1187620gtx, com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
    public final void onPutCachedPool() {
        super.onPutCachedPool();
        this.v = false;
    }

    @Override // com.ss.android.ugc.aweme.search.filter.component.BaseFilterSubBoardView
    public final View LJJJ() {
        RenderItem renderItemLIZ = LIZ();
        if (renderItemLIZ != null) {
            ((FilterDropdownPanelNoButton) this.f12126t.getValue()).LIZIZ(renderItemLIZ);
        }
        return ((FilterDropdownPanelNoButton) this.f12126t.getValue()).LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
    public final void LJII() {
        FilterContainerView filterContainerViewLJJIJIL;
        String componentType;
        if (this.v || (filterContainerViewLJJIJIL = C1187580gtt.LJJIJIL(this.a)) == null) {
            return;
        }
        int left = filterContainerViewLJJIJIL.getLeft();
        int right = filterContainerViewLJJIJIL.getRight();
        int i = C0YN2.LIZLLL(this.a)[0];
        if (left <= i && i <= right) {
            this.v = true;
            Companion.EventOuterFilterShow eventOuterFilterShow = new Companion.EventOuterFilterShow();
            ItemMobParam itemMobParamLJJJIL = LJJJIL();
            RenderItem renderItemLIZ = LIZ();
            this.a.getContext();
            C1187600gtv.LIZ(eventOuterFilterShow, itemMobParamLJJJIL, renderItemLIZ, this.b);
            eventOuterFilterShow.LJLLILLLL(String.valueOf(LIZJ()));
            eventOuterFilterShow.LJLLI("0");
            RenderItem renderItemLIZ2 = LIZ();
            if (renderItemLIZ2 != null) {
                componentType = renderItemLIZ2.getComponentType();
            } else {
                componentType = null;
            }
            eventOuterFilterShow.LJLJLLL(componentType);
            eventOuterFilterShow.post();
        }
    }

    @Override // com.ss.android.ugc.aweme.search.filter.component.BaseFilterSubBoardView
    public final void LJJJJI() {
        boolean zIsDisposed;
        List<RenderItem> childrenComponent;
        C1187660gu1 c1187660gu1;
        FilterDropdownPanelNoButton filterDropdownPanelNoButton = (FilterDropdownPanelNoButton) this.f12126t.getValue();
        filterDropdownPanelNoButton.LIZLLL.getRecycledViewPool().clear();
        Disposable disposable = filterDropdownPanelNoButton.LJII;
        if (disposable != null) {
            zIsDisposed = disposable.isDisposed();
        } else {
            zIsDisposed = false;
        }
        if (!zIsDisposed) {
            Disposable disposable2 = filterDropdownPanelNoButton.LJII;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            filterDropdownPanelNoButton.LJII = null;
        }
        RenderItem renderItem = filterDropdownPanelNoButton.LJI;
        if (renderItem != null && (childrenComponent = renderItem.getChildrenComponent()) != null) {
            Iterator<T> it = childrenComponent.iterator();
            while (it.hasNext()) {
                BaseSelectItemView renderView = ((RenderItem) it.next()).getRenderView();
                if ((renderView instanceof C1187660gu1) && (c1187660gu1 = (C1187660gu1) renderView) != null) {
                    c1187660gu1.q = false;
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.search.filter.component.BaseFilterSubBoardView
    public final void LJJJJIZL() {
        final FilterDropdownPanelNoButton filterDropdownPanelNoButton = (FilterDropdownPanelNoButton) this.f12126t.getValue();
        filterDropdownPanelNoButton.LJFF.notifyDataSetChanged();
        Disposable disposable = filterDropdownPanelNoButton.LJII;
        if (disposable == null || !disposable.isDisposed()) {
            Disposable disposable2 = filterDropdownPanelNoButton.LJII;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            filterDropdownPanelNoButton.LJII = null;
        }
        Observable.interval(1000L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<Long>() { // from class: X.0gu9
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
                filterDropdownPanelNoButton.LJII = d;
            }

            @Override // io.reactivex.Observer
            public final void onNext(Long l) throws NumberFormatException {
                long j;
                l.longValue();
                FilterDropdownPanelNoButton filterDropdownPanelNoButton2 = filterDropdownPanelNoButton;
                Collection collection = filterDropdownPanelNoButton2.LJFF.a;
                if (collection != null) {
                    int i = 0;
                    for (Object obj : collection) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        RenderItem renderItem = (RenderItem) obj;
                        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = filterDropdownPanelNoButton2.LIZLLL.findViewHolderForAdapterPosition(i);
                        if (viewHolderFindViewHolderForAdapterPosition != null && (viewHolderFindViewHolderForAdapterPosition instanceof C1187020gsz)) {
                            AbstractViewOnClickListenerC1187620gtx abstractViewOnClickListenerC1187620gtx = ((C1187020gsz) viewHolderFindViewHolderForAdapterPosition).a;
                            if (abstractViewOnClickListenerC1187620gtx instanceof C1187660gu1) {
                                try {
                                    String endTime = renderItem.getEndTime();
                                    if (endTime != null) {
                                        j = Long.parseLong(endTime);
                                    } else {
                                        j = 0;
                                    }
                                    filterDropdownPanelNoButton2.LIZJ(((C1187660gu1) abstractViewOnClickListenerC1187620gtx).o, ((C1187660gu1) abstractViewOnClickListenerC1187620gtx).f3024m, ((C1187660gu1) abstractViewOnClickListenerC1187620gtx).n, filterDropdownPanelNoButton2.LIZ(j));
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.fi.com3.pa.FilterDropdownPanelNoButton$onShow$1", "onex", "java/lang/Exception", ProfileManager.VERSION);
                                }
                                i = i2;
                            } else {
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                }
            }
        });
    }

    @Override // X.C1187580gtt, com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
    public final void LJIIJ(RenderItem renderItem) {
        boolean z;
        Intrinsics.checkNotNullParameter(renderItem, "renderItem");
        if (renderItem.getSelectChildrenComponent() != null) {
            z = true;
        } else {
            z = false;
        }
        LJIILIIL(z);
        super.LJIIJ(renderItem);
        TextView textView = this.k;
        if (textView != null) {
            textView.setText(renderItem.getSelectTagText());
        }
        ((FilterDropdownPanelNoButton) this.f12126t.getValue()).LIZIZ(renderItem);
        LJJJJJ(renderItem);
        if (this.s) {
            View viewLJJIJIL = C1187580gtt.LJJIJIL(this.a);
            if (viewLJJIJIL == null) {
                viewLJJIJIL = this.a;
            }
            int[] iArr = {0, 0};
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewLJJIJIL, iArr);
            int height = iArr[1] + viewLJJIJIL.getHeight();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.a, iArr);
            int height2 = iArr[1] + this.a.getHeight();
            FilterCornerBg filterCornerBg = this.l;
            if (filterCornerBg != null) {
                filterCornerBg.setExpandHeight((height - height2) - 1);
            }
            FilterCornerBg filterCornerBg2 = this.l;
            if (filterCornerBg2 != null) {
                FilterCornerBg.LIZLLL(filterCornerBg2, this.u);
                return;
            }
            return;
        }
        FilterCornerBg filterCornerBg3 = this.l;
        if (filterCornerBg3 == null) {
            return;
        }
        filterCornerBg3.setExpandHeight(0.0f);
    }

    @Override // com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
    public final void LJIIIIZZ(SelectItemStatus selectItemStatus) throws JSONException {
        String dataId;
        boolean zChildrenIsClick;
        List<RenderItem> childrenComponent;
        List<JSONObject> listEmptyList;
        String logText;
        String dataId2;
        String componentType;
        String logText2;
        BusinessItem businessItem;
        BusinessItem businessItem2;
        SelectStatusHelper selectStatusHelper;
        if (selectItemStatus == null || (dataId = selectItemStatus.getDataId()) == null) {
            dataId = "";
        }
        RenderItem renderItemLIZ = LIZ();
        int i = 0;
        if (renderItemLIZ != null) {
            zChildrenIsClick = renderItemLIZ.childrenIsClick();
        } else {
            zChildrenIsClick = false;
        }
        RenderItem renderItemLIZ2 = LIZ();
        if (renderItemLIZ2 != null && (childrenComponent = renderItemLIZ2.getChildrenComponent()) != null) {
            for (Object obj : childrenComponent) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                RenderItem renderItem = (RenderItem) obj;
                if (dataId.equals(renderItem.getDataId())) {
                    if (!zChildrenIsClick) {
                        renderItem.setDefaultSelect(Boolean.TRUE);
                        FilterViewModel filterViewModel = this.b;
                        if (filterViewModel != null && (selectStatusHelper = filterViewModel.l) != null) {
                            listEmptyList = selectStatusHelper.LJIIJJI(dataId);
                        } else {
                            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                        }
                        Companion.EventOuterFilterClick eventOuterFilterClick = new Companion.EventOuterFilterClick();
                        ItemMobParam itemMobParamLJJJIL = LJJJIL();
                        this.a.getContext();
                        C1187600gtv.LIZ(eventOuterFilterClick, itemMobParamLJJJIL, renderItem, this.b);
                        eventOuterFilterClick.LJLLILLLL(String.valueOf(i));
                        eventOuterFilterClick.LJLLI("0");
                        eventOuterFilterClick.LJLLL("selected");
                        RenderItem renderItemLIZ3 = LIZ();
                        String dataId3 = null;
                        if (renderItemLIZ3 != null && (businessItem2 = renderItemLIZ3.getBusinessItem()) != null) {
                            logText = businessItem2.getLogText();
                        } else {
                            logText = null;
                        }
                        eventOuterFilterClick.LJLJL(logText);
                        RenderItem renderItemLIZ4 = LIZ();
                        if (renderItemLIZ4 != null) {
                            dataId2 = renderItemLIZ4.getDataId();
                        } else {
                            dataId2 = null;
                        }
                        eventOuterFilterClick.LJLJLJ(dataId2);
                        eventOuterFilterClick.LJLL(listEmptyList.toString());
                        RenderItem renderItemLIZ5 = LIZ();
                        if (renderItemLIZ5 != null) {
                            componentType = renderItemLIZ5.getComponentType();
                        } else {
                            componentType = null;
                        }
                        eventOuterFilterClick.LJLJLLL(componentType);
                        eventOuterFilterClick.post();
                        FilterDropdownPanelNoButton.EventOuterWordFilterClick eventOuterWordFilterClick = new FilterDropdownPanelNoButton.EventOuterWordFilterClick();
                        ItemMobParam itemMobParamLJJJIL2 = LJJJIL();
                        this.a.getContext();
                        C1187600gtv.LIZ(eventOuterWordFilterClick, itemMobParamLJJJIL2, renderItem, this.b);
                        eventOuterWordFilterClick.LJLLILLLL(String.valueOf(i));
                        eventOuterWordFilterClick.LJLLI("0");
                        eventOuterWordFilterClick.LJLLL("selected");
                        RenderItem renderItemLIZ6 = LIZ();
                        if (renderItemLIZ6 != null && (businessItem = renderItemLIZ6.getBusinessItem()) != null) {
                            logText2 = businessItem.getLogText();
                        } else {
                            logText2 = null;
                        }
                        eventOuterWordFilterClick.LJLJL(logText2);
                        RenderItem renderItemLIZ7 = LIZ();
                        if (renderItemLIZ7 != null) {
                            dataId3 = renderItemLIZ7.getDataId();
                        }
                        eventOuterWordFilterClick.LJLJLJ(dataId3);
                        eventOuterWordFilterClick.LJLLLLLL(String.valueOf(i));
                        eventOuterWordFilterClick.LJLLLL(String.valueOf(i));
                        eventOuterWordFilterClick.LJLL(listEmptyList.toString());
                        eventOuterWordFilterClick.post();
                    }
                } else {
                    renderItem.setDefaultSelect(Boolean.FALSE);
                }
                i = i2;
            }
        }
        RenderItem renderItemLIZ8 = LIZ();
        if (renderItemLIZ8 != null) {
            LJIIJ(renderItemLIZ8);
        }
    }

    @Override // X.C1187580gtt, X.AbstractViewOnClickListenerC1187620gtx
    public final void LJIJJLI(FilterViewModel viewModel, RenderItem renderItem) {
        CopyOnWriteArraySet<C0BFW> scrollChangeListeners;
        CopyOnWriteArraySet<C0BFW> scrollChangeListeners2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(renderItem, "renderItem");
        super.LJIJJLI(viewModel, renderItem);
        if (this.v) {
            return;
        }
        TimonTransmit.android_view_View_post(this.a, new Runnable() { // from class: X.0gv5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.onScrollChanged(0, 0, 0, 0);
            }
        });
        FilterContainerView filterContainerViewLJJIJIL = C1187580gtt.LJJIJIL(this.a);
        if (filterContainerViewLJJIJIL != null && (scrollChangeListeners2 = filterContainerViewLJJIJIL.getScrollChangeListeners()) != null) {
            scrollChangeListeners2.remove(this);
        }
        FilterContainerView filterContainerViewLJJIJIL2 = C1187580gtt.LJJIJIL(this.a);
        if (filterContainerViewLJJIJIL2 != null && (scrollChangeListeners = filterContainerViewLJJIJIL2.getScrollChangeListeners()) != null) {
            scrollChangeListeners.add(this);
        }
    }

    @Override // X.C0BFW
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        FilterContainerView filterContainerViewLJJIJIL;
        CopyOnWriteArraySet<C0BFW> scrollChangeListeners;
        LJII();
        if (this.v && (filterContainerViewLJJIJIL = C1187580gtt.LJJIJIL(this.a)) != null && (scrollChangeListeners = filterContainerViewLJJIJIL.getScrollChangeListeners()) != null) {
            scrollChangeListeners.remove(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FilterDropdownPanelViewNoButton(View root, LinearLayout contentRoot, SmartImageView smartImageView, SmartImageView smartImageView2, TextView textView, FilterCornerBg filterCornerBg) {
        super(root, contentRoot, smartImageView, smartImageView2, null, textView, filterCornerBg);
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(contentRoot, "contentRoot");
        this.f12126t = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 898));
        this.u = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(root.getContext(), R.color.__res_0x7f0600f2);
    }
}
