package com.ss.android.ugc.aweme.xsearch.searchlist;

import X.C0XNK;
import X.C1077710e2g;
import X.C2290811Eeq;
import X.C617840O5b;
import X.InterfaceC2288871Ebi;
import X.InterfaceC2290431EeE;
import Y.ASListenerS35S0100000_49;
import android.os.Trace;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.tasm.behavior.ui.list.ListViewHolder;
import com.lynx.tasm.behavior.ui.view.UIComponent;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.xsearch.searchlist.SearchListBounceManager;
import com.ss.android.ugc.aweme.xsearch.searchlist.SearchListData;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class SearchListBounceManager implements InterfaceC2290431EeE {
    public final SearchListData a;
    public final XSearchList b;
    public float c;
    public float d;
    public final int e;
    public int f;
    public int g;
    public C2290811Eeq h;

    @Override // X.InterfaceC2290431EeE
    public final void destroy() {
    }

    /* loaded from: classes19.dex */
    public static final class BounceViewPreDrawListener implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {
        public static final /* synthetic */ int d = 0;
        public final View a;
        public final Function1<Function0<Unit>, Boolean> b;
        public ViewTreeObserver c;

        public final void LIZ() {
            if (this.c.isAlive()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(this.c, this);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(this.a.getViewTreeObserver(), this);
            }
            this.a.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            boolean zBooleanValue = this.b.invoke(new ALambdaS856S0100000_25(this, 389)).booleanValue();
            if (!zBooleanValue) {
                String strCheckClassName = OnPreDrawLancet.checkClassName(BounceViewPreDrawListener.class.getName());
                StringBuilder sb = StringBuilderCache.get();
                sb.append("predraw false ");
                sb.append(strCheckClassName);
                Trace.beginSection(StringBuilderCache.release(sb));
                OnPreDrawLancet.cancelCount++;
                C0XNK.LJII.LJIILIIL("onPreDraw", false, "false");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("predraw false ");
                sb2.append(strCheckClassName);
                ALog.e("OnPreDrawLancet", StringBuilderCache.release(sb2));
                if (C1077710e2g.LIZ() && OnPreDrawLancet.cancelCount >= C1077710e2g.LIZ) {
                    OnPreDrawLancet.cancelCount = 0;
                    int i = OnPreDrawLancet.reportCount;
                    OnPreDrawLancet.reportCount = i + 1;
                    if (i % ReportExperiment.MASK_REPORT == 0) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("OnPreDrawLancet ");
                        sb3.append(strCheckClassName);
                        Ensure.ensureNotReachHere(StringBuilderCache.release(sb3));
                        FeedCommonLogger.LIZ.e("OnPreDrawLancet", strCheckClassName, new Throwable());
                    }
                }
                Trace.endSection();
                return zBooleanValue;
            }
            OnPreDrawLancet.cancelCount = 0;
            return zBooleanValue;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View v) {
            Intrinsics.checkNotNullParameter(v, "v");
            LIZ();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View v) {
            Intrinsics.checkNotNullParameter(v, "v");
            ViewTreeObserver viewTreeObserver = v.getViewTreeObserver();
            Intrinsics.checkNotNullExpressionValue(viewTreeObserver, "getViewTreeObserver(...)");
            this.c = viewTreeObserver;
        }

        public BounceViewPreDrawListener(View view, Function1 function1) {
            this.a = view;
            this.b = function1;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            Intrinsics.checkNotNullExpressionValue(viewTreeObserver, "getViewTreeObserver(...)");
            this.c = viewTreeObserver;
        }
    }

    public final ListViewHolder LIZ(RecyclerView recyclerView) {
        View childAt;
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager == null || (childAt = layoutManager.getChildAt(layoutManager.getChildCount() - 1)) == null) {
            return null;
        }
        int childAdapterPosition = recyclerView.getChildAdapterPosition(childAt);
        JavaOnlyArray javaOnlyArray = this.a.LJJ;
        if (javaOnlyArray == null || !javaOnlyArray.contains(Integer.valueOf(childAdapterPosition))) {
            return null;
        }
        RecyclerView.ViewHolder childViewHolder = recyclerView.getChildViewHolder(childAt);
        if (!(childViewHolder instanceof ListViewHolder)) {
            return null;
        }
        return (ListViewHolder) childViewHolder;
    }

    public final boolean LIZIZ(RecyclerView recyclerView) {
        View childAt;
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager == null || (childAt = layoutManager.getChildAt(layoutManager.getChildCount() - 1)) == null) {
            return false;
        }
        int childAdapterPosition = recyclerView.getChildAdapterPosition(childAt);
        JavaOnlyArray javaOnlyArray = this.a.LJJ;
        if (javaOnlyArray == null) {
            return false;
        }
        return javaOnlyArray.contains(Integer.valueOf(childAdapterPosition));
    }

    public final void LIZJ(boolean z) {
        if (z) {
            C617840O5b c617840O5b = this.a.LJIJJ;
            if (c617840O5b != null) {
                c617840O5b.onEvent("bounceViewStatus", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("type", "show")), null);
                return;
            }
            return;
        }
        C617840O5b c617840O5b2 = this.a.LJIJJ;
        if (c617840O5b2 == null) {
            return;
        }
        c617840O5b2.onEvent("bounceViewStatus", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("type", "hide")), null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SearchListBounceManager(SearchListData searchListData, XSearchList xSearchList) {
        Intrinsics.checkNotNullParameter(searchListData, "searchListData");
        Intrinsics.checkNotNullParameter(xSearchList, "xSearchList");
        this.a = searchListData;
        this.b = xSearchList;
        this.c = -1.0f;
        this.d = -1.0f;
        this.e = ViewConfiguration.get(xSearchList.getLynxContext()).getScaledTouchSlop();
        T view = xSearchList.getView();
        Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
        final RecyclerView recyclerView = (RecyclerView) view;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        searchListData.LJJIII = new InterfaceC2288871Ebi() { // from class: X.1Eer
            @Override // X.InterfaceC2288871Ebi
            public final void onTouch(MotionEvent event) {
                UIComponent uIComponent;
                Intrinsics.checkNotNullParameter(event, "event");
                SearchListData searchListData2 = this.LIZ.a;
                if (searchListData2.LJIIJJI && searchListData2.LJJ != null && event.getActionIndex() == 0) {
                    boolean z = false;
                    if (event.getAction() != 1 && event.getAction() != 3) {
                        if ((event.getAction() == 0 || (event.getAction() == 2 && this.LIZ.c == -1.0f)) && this.LIZ.LIZIZ(recyclerView)) {
                            SearchListBounceManager searchListBounceManager = this.LIZ;
                            searchListBounceManager.a.LJJIIZ = true;
                            searchListBounceManager.c = event.getX();
                            this.LIZ.d = event.getY();
                            recyclerView.requestDisallowInterceptTouchEvent(true);
                            return;
                        }
                        SearchListBounceManager searchListBounceManager2 = this.LIZ;
                        if (searchListBounceManager2.a.LJJIIZ && searchListBounceManager2.c != -1.0f) {
                            float x = event.getX() - this.LIZ.c;
                            float y = event.getY();
                            SearchListBounceManager searchListBounceManager3 = this.LIZ;
                            float f = y - searchListBounceManager3.d;
                            searchListBounceManager3.c = event.getX();
                            this.LIZ.d = event.getY();
                            boolean zLIZIZ = this.LIZ.LIZIZ(recyclerView);
                            if (Math.abs(f) > this.LIZ.e && Math.abs(f) > Math.abs(x) * 0.5d && !zLIZIZ) {
                                recyclerView.getParent().requestDisallowInterceptTouchEvent(false);
                                return;
                            }
                            SearchListBounceManager searchListBounceManager4 = this.LIZ;
                            if (searchListBounceManager4.f == 1 && zLIZIZ) {
                                ListViewHolder listViewHolderLIZ = searchListBounceManager4.LIZ(recyclerView);
                                float f2 = -x;
                                searchListBounceManager4.getClass();
                                if (listViewHolderLIZ != null && (uIComponent = listViewHolderLIZ.getUIComponent()) != null && f2 != 0.0f) {
                                    if (f2 > 0.0f) {
                                        z = true;
                                    }
                                    searchListBounceManager4.LIZJ(z);
                                    uIComponent.setWidth((int) Math.max(Math.min(uIComponent.getWidth() + f2 + f2, searchListBounceManager4.a.LJJIIJZLJL), 0.0f));
                                    listViewHolderLIZ.itemView.requestLayout();
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    SearchListBounceManager searchListBounceManager5 = this.LIZ;
                    searchListBounceManager5.a.LJJIIZ = false;
                    searchListBounceManager5.c = -1.0f;
                    searchListBounceManager5.d = -1.0f;
                }
            }
        };
        recyclerView.addOnScrollListener(new ASListenerS35S0100000_49(this, 10));
    }
}
