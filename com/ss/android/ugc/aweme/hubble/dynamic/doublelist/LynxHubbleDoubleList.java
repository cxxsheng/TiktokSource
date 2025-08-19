package com.ss.android.ugc.aweme.hubble.dynamic.doublelist;

import X.C02Q0;
import X.C1230210i0e;
import X.C1231270i2M;
import X.C1B63;
import X.InterfaceC534800KrT;
import X.InterfaceC569000MDf;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.RecyclerView;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.Dynamic;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxContext;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.aweme.hubble.dynamic.doublelist.HubbleDoubleListForLynx;
import com.ss.android.ugc.aweme.hubble.dynamic.doublelist.ListEventManager;
import com.ss.android.ugc.aweme.hubble.dynamic.doublelist.LynxHubbleDoubleList;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2VariableStore;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class LynxHubbleDoubleList extends ILynxHubbleDoubleList<HubbleDoubleListForLynx> {
    public static Map<String, ? extends Object> a;

    @Override // com.ss.android.ugc.aweme.hubble.dynamic.doublelist.ILynxHubbleDoubleList
    public final void setCommonRequestParams(Dynamic commonRequestParams) {
        Intrinsics.checkNotNullParameter(commonRequestParams, "commonRequestParams");
    }

    @Override // com.ss.android.ugc.aweme.hubble.dynamic.doublelist.ILynxHubbleDoubleList
    public final void setCommonTrackParams(Dynamic commonTrackParams) {
        Intrinsics.checkNotNullParameter(commonTrackParams, "commonTrackParams");
    }

    @Override // com.ss.android.ugc.aweme.hubble.dynamic.doublelist.ILynxHubbleDoubleList
    public final void setPreloadLoadMoreConfig(Dynamic config) {
        Intrinsics.checkNotNullParameter(config, "config");
    }

    @Override // com.ss.android.ugc.aweme.hubble.dynamic.doublelist.ILynxHubbleDoubleList
    public final void setStickyTop(int i) {
    }

    @Override // com.ss.android.ugc.aweme.hubble.dynamic.doublelist.ILynxHubbleDoubleList
    public final void setSupportPullRefresh(boolean z) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void destroy() {
        super.destroy();
        HubbleDoubleListForLynx hubbleDoubleListForLynx = (HubbleDoubleListForLynx) getView();
        hubbleDoubleListForLynx.a = false;
        if (hubbleDoubleListForLynx.c.isAdded()) {
            FragmentManager parentFragmentManager = hubbleDoubleListForLynx.c.getParentFragmentManager();
            if (!parentFragmentManager.isDestroyed()) {
                if (C02Q0.LIZ(parentFragmentManager)) {
                    FragmentTransaction fragmentTransactionBeginTransaction = parentFragmentManager.beginTransaction();
                    fragmentTransactionBeginTransaction.remove(hubbleDoubleListForLynx.c);
                    fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                } else {
                    FragmentTransaction fragmentTransactionBeginTransaction2 = parentFragmentManager.beginTransaction();
                    fragmentTransactionBeginTransaction2.remove(hubbleDoubleListForLynx.c);
                    fragmentTransactionBeginTransaction2.commitNowAllowingStateLoss();
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxHubbleDoubleList(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public final View createView(Context context) {
        if (context != null) {
            HubbleDoubleListForLynx hubbleDoubleListForLynx = new HubbleDoubleListForLynx(context);
            hubbleDoubleListForLynx.LIZ(new Runnable() { // from class: X.0i2R
                public CallbackRunnable _d_p;

                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public final void run() {
                    LynxHubbleDoubleList lynxHubbleDoubleList = this.a;
                    new ListEventManager(lynxHubbleDoubleList, ((HubbleDoubleListForLynx) lynxHubbleDoubleList.getView()).getFragment().CV());
                    lynxHubbleDoubleList.getClass();
                }
            });
            return hubbleDoubleListForLynx;
        }
        "Required value was null.".toString();
        throw new IllegalArgumentException("Required value was null.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.hubble.dynamic.doublelist.ILynxHubbleDoubleList
    public final void appear(Callback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((HubbleDoubleListForLynx) getView()).getFragment().CV().M70(new InterfaceC534800KrT() { // from class: X.0i2T
        }, IDispatcher.EventType.NONE);
        callback.invoke(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.hubble.dynamic.doublelist.ILynxHubbleDoubleList
    public final void disappear(Callback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((HubbleDoubleListForLynx) getView()).getFragment().CV().M70(new InterfaceC534800KrT() { // from class: X.0i2U
        }, IDispatcher.EventType.NONE);
        callback.invoke(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.hubble.dynamic.doublelist.ILynxHubbleDoubleList
    public final void scrollToTop(Callback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1B63 c1b63 = ((HubbleDoubleListForLynx) getView()).getFragment().CV().getViewContext().LIZ;
        if (c1b63 != null) {
            c1b63.LIZ();
        }
        callback.invoke(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.hubble.dynamic.doublelist.ILynxHubbleDoubleList
    public final void scrollEnable(ReadableMap params, Callback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (params.getInt("enableScroll") == 1) {
            ((HubbleDoubleListForLynx) getView()).getFragment().BV(false);
            callback.invoke(0);
        } else {
            ((HubbleDoubleListForLynx) getView()).getFragment().BV(true);
            callback.invoke(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.hubble.dynamic.doublelist.ILynxHubbleDoubleList
    public final void refresh(ReadableMap params, final Callback callback) {
        RecyclerView recyclerView;
        RecyclerView.LayoutManager layoutManager;
        RecyclerView recyclerView2;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1231270i2M fragment = ((HubbleDoubleListForLynx) getView()).getFragment();
        boolean z = params.getBoolean("enableAnimation");
        int i = (int) params.getDouble("refreshType");
        SmartRefreshLayout smartRefreshLayout = fragment.CV().getViewContext().LIZIZ;
        if (z) {
            if (smartRefreshLayout != null) {
                smartRefreshLayout.setEnableRefresh(true);
                if (smartRefreshLayout.LJIIJJI(0.0f, 0, 300, false)) {
                    C1B63 c1b63 = fragment.CV().getViewContext().LIZ;
                    if (c1b63 != null && (recyclerView2 = c1b63.getRecyclerView()) != null) {
                        recyclerView2.stopScroll();
                    }
                    C1B63 c1b632 = fragment.CV().getViewContext().LIZ;
                    if (c1b632 != null && (recyclerView = c1b632.getRecyclerView()) != null && (layoutManager = recyclerView.getLayoutManager()) != null) {
                        layoutManager.scrollToPosition(0);
                    }
                } else {
                    smartRefreshLayout.finishLoadMore();
                    C2VariableStore c2VariableStore = C2VariableStore.INSTANCE;
                    String value = fragment.CV().getScene().getValue();
                    c2VariableStore.getClass();
                    C2VariableStore.LJIJI(value, true);
                }
            } else {
                C2VariableStore c2VariableStore2 = C2VariableStore.INSTANCE;
                String value2 = fragment.CV().getScene().getValue();
                c2VariableStore2.getClass();
                C2VariableStore.LJIJI(value2, true);
            }
        } else {
            fragment.CV().vl0().qU(MapsKt__MapsKt.hashMapOf(TuplesKt.to("refresh_type", Integer.valueOf(i))));
        }
        ((LinkedHashMap) C1230210i0e.a).clear();
        a = params.getMap("requestParams").asHashMap();
        ((HubbleDoubleListForLynx) getView()).getFragment().f3100m = new InterfaceC569000MDf() { // from class: X.0i2S
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC569000MDf
            public final void LIZ(boolean z2) {
                if (z2) {
                    callback.invoke(0);
                } else {
                    callback.invoke(1);
                }
                SmartRefreshLayout smartRefreshLayout2 = ((HubbleDoubleListForLynx) this.getView()).getFragment().CV().getViewContext().LIZIZ;
                if (smartRefreshLayout2 != null) {
                    smartRefreshLayout2.setEnableRefresh(false);
                }
            }
        };
    }
}
