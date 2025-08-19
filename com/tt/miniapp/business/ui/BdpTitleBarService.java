package com.tt.miniapp.business.ui;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.titlebar.BdpTitleBar;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import com.tt.miniapp.page.MiniAppViewService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS484S0200000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class BdpTitleBarService extends ContextService<BdpAppContext> {
    public static final Companion Companion = new Companion();
    public BdpTitleBar gameTitleBar;
    public final Lazy hasNavigationBarItemVisibilityConfig$delegate;
    public final Lazy isAllowCustomShowCompanyAndBack$delegate;
    public final Lazy isAllowShowFeedbackIcon$delegate;
    public final List<StateObserver> observerList;
    public BdpTitleBarState state;

    public final class StateObserver implements ByteXGenericLifecycleObserver {
        public final Function1<BdpTitleBarState, Unit> onChange;
        public final LifecycleOwner owner;
        public final /* synthetic */ BdpTitleBarService this$0;

        @Override // androidx.lifecycle.LifecycleEventObserver
        public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            if (event == Lifecycle.Event.ON_CREATE) {
                onCreate();
            } else if (event == Lifecycle.Event.ON_DESTROY) {
                onDestroy();
            }
        }

        public final Function1<BdpTitleBarState, Unit> getOnChange() {
            return this.onChange;
        }

        public final LifecycleOwner getOwner() {
            return this.owner;
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
        public final void onCreate() {
            this.this$0.dispatchDataChange(this);
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
        public final void onDestroy() {
            this.owner.getLifecycle().removeObserver(this);
        }

        public final boolean isActive() {
            return this.owner.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.CREATED);
        }

        public StateObserver(BdpTitleBarService bdpTitleBarService, LifecycleOwner owner, Function1<? super BdpTitleBarState, Unit> onDataChange) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            Intrinsics.checkNotNullParameter(onDataChange, "onDataChange");
            this.this$0 = bdpTitleBarService;
            this.owner = owner;
            this.onChange = new ALambdaS484S0200000_11(this, (StateObserver) onDataChange, (Function1<? super BdpTitleBarState, Unit>) 23);
            owner.getLifecycle().addObserver(this);
            bdpTitleBarService.dispatchDataChange(this);
        }
    }

    public final BdpTitleBar getGameTitleBar() {
        return this.gameTitleBar;
    }

    public final BdpTitleBarState getState() {
        return this.state;
    }

    public final boolean getHasNavigationBarItemVisibilityConfig() {
        return ((Boolean) this.hasNavigationBarItemVisibilityConfig$delegate.getValue()).booleanValue();
    }

    public final boolean isAllowCustomShowCompanyAndBack() {
        return ((Boolean) this.isAllowCustomShowCompanyAndBack$delegate.getValue()).booleanValue();
    }

    public final boolean isAllowShowFeedbackIcon() {
        return ((Boolean) this.isAllowShowFeedbackIcon$delegate.getValue()).booleanValue();
    }

    public final BdpTitleBar getTopTitleBar() {
        AppbrandSinglePage currentPage;
        AppbrandViewWindowBase topNormalViewWindow = ((MiniAppViewService) getAppContext().getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow();
        if (topNormalViewWindow != null && (currentPage = topNormalViewWindow.getCurrentPage()) != null) {
            return currentPage.getTitleBar();
        }
        return null;
    }

    public final void setGameTitleBar(BdpTitleBar bdpTitleBar) {
        this.gameTitleBar = bdpTitleBar;
    }

    public static final class Companion {
        public final Function1<BdpTitleBarState, Unit> createDefaultHandler(BdpTitleBar titleBar) {
            Intrinsics.checkNotNullParameter(titleBar, "titleBar");
            return new ALambdaS895S0100000_11(titleBar, 110);
        }
    }

    public final void setState(BdpTitleBarState value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.state = value;
        dispatchDataChange(null);
    }

    public final void dispatchDataChange(StateObserver stateObserver) {
        if (stateObserver == null) {
            Iterator<T> it = this.observerList.iterator();
            while (it.hasNext()) {
                ((StateObserver) it.next()).getOnChange().invoke(this.state);
            }
            return;
        }
        stateObserver.getOnChange().invoke(this.state);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BdpTitleBarService(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.isAllowCustomShowCompanyAndBack$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(appContext, 518));
        this.isAllowShowFeedbackIcon$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(appContext, 519));
        this.hasNavigationBarItemVisibilityConfig$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(appContext, 517));
        this.state = new BdpTitleBarState(true, true, false, false, true);
        this.observerList = new ArrayList();
    }

    public final void observeState(LifecycleOwner lifecycleOwner, Function1<? super BdpTitleBarState, Unit> onDataChange) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(onDataChange, "onDataChange");
        this.observerList.add(new StateObserver(this, lifecycleOwner, onDataChange));
    }
}
