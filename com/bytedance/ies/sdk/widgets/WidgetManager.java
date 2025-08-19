package com.bytedance.ies.sdk.widgets;

import O.O;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.asynclayoutinflater.view.AsyncLayoutInflater;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.api.WidgetService;
import com.bytedance.ies.sdk.widgets.inflater.IAsyncInflater;
import com.bytedance.ies.sdk.widgets.inflater.PriorityAsyncLayoutInflater;
import com.bytedance.ies.sdk.widgets.info.WidgetInfo;
import com.bytedance.ies.sdk.widgets.info.WidgetInfoHelper;
import com.bytedance.ies.sdk.widgets.perf.WidgetPerfManager;
import com.bytedance.ies.sdk.widgets.priority.ContinueLoadTask;
import com.bytedance.ies.sdk.widgets.priority.GroupSchedule;
import com.bytedance.ies.sdk.widgets.priority.ILoadTask;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes46.dex */
public class WidgetManager extends Fragment {
    public static final String TAG = WidgetManager.class.getCanonicalName();
    public IAsyncInflater asyncLayoutInflater;
    public boolean configured;
    public View contentView;
    public Context context;
    public DataCenter dataCenter;
    public Fragment parentFragment;
    public LayoutInflater syncLayoutInflater;
    public Widget.WidgetCallback widgetCallback = new Widget.WidgetCallback() { // from class: com.bytedance.ies.sdk.widgets.WidgetManager.1
        @Override // com.bytedance.ies.sdk.widgets.Widget.WidgetCallback
        public Fragment getFragment() {
            return WidgetManager.this;
        }

        @Override // com.bytedance.ies.sdk.widgets.Widget.WidgetCallback
        public WidgetManager getWidgetManager() {
            return WidgetManager.this;
        }

        @Override // com.bytedance.ies.sdk.widgets.Widget.WidgetCallback
        public void startActivity(Intent intent) {
            WidgetManager.this.startActivity(intent);
        }

        @Override // com.bytedance.ies.sdk.widgets.Widget.WidgetCallback
        public <T extends ViewModel> T getViewModel(Class<T> cls) {
            WidgetManager widgetManager = WidgetManager.this;
            Fragment fragment = widgetManager.parentFragment;
            if (fragment != null) {
                return (T) ViewModelProviders.of(fragment).get(cls);
            }
            return (T) ViewModelProviders.of(widgetManager.getActivity()).get(cls);
        }

        @Override // com.bytedance.ies.sdk.widgets.Widget.WidgetCallback
        public void startActivity(Intent intent, Bundle bundle) {
            WidgetManager.this.startActivity(intent, bundle);
        }

        @Override // com.bytedance.ies.sdk.widgets.Widget.WidgetCallback
        public void startActivityForResult(Intent intent, int i) {
            WidgetManager.this.startActivityForResult(intent, i);
        }

        @Override // com.bytedance.ies.sdk.widgets.Widget.WidgetCallback
        public <T extends ViewModel> T getViewModel(Class<T> cls, ViewModelProvider.Factory factory) {
            WidgetManager widgetManager = WidgetManager.this;
            Fragment fragment = widgetManager.parentFragment;
            if (fragment != null) {
                return (T) ViewModelProviders.of(fragment, factory).get(cls);
            }
            return (T) ViewModelProviders.of(widgetManager.getActivity(), factory).get(cls);
        }

        @Override // com.bytedance.ies.sdk.widgets.Widget.WidgetCallback
        public void startActivityForResult(Intent intent, int i, Bundle bundle) {
            WidgetManager.this.startActivityForResult(intent, i, bundle);
        }
    };
    public List<Widget> widgets = new CopyOnWriteArrayList();
    public Map<Widget, ViewGroup> widgetViewGroupHashMap = new HashMap();
    public FragmentManager.FragmentLifecycleCallbacks parentDestroyedCallback = new FragmentManager.FragmentLifecycleCallbacks() { // from class: com.bytedance.ies.sdk.widgets.WidgetManager.2
        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
        public void onFragmentViewDestroyed(FragmentManager fragmentManager, Fragment fragment) {
            WidgetManager widgetManager = WidgetManager.this;
            if (fragment == widgetManager.parentFragment) {
                fragmentManager.unregisterFragmentLifecycleCallbacks(widgetManager.parentDestroyedCallback);
                FragmentTransaction fragmentTransactionBeginTransaction = fragment.getChildFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction.remove(WidgetManager.this);
                fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
            }
        }
    };
    public IWidgetConfigHandler widgetConfigHandler = null;

    public interface IWidgetConfigHandler {
        void onDestroy(Widget widget);

        void onLoad(Widget widget);

        void onUnload(Widget widget);
    }

    public interface LoadCallback {
        void onLoaded(Widget widget);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        com_bytedance_ies_sdk_widgets_WidgetManager_fork_by_sceneContext_onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }

    public void onLoadByAsync(Widget widget) {
    }

    public void onLoadSuccessByAsync(Widget widget) {
    }

    public DataCenter getDataCenter() {
        return this.dataCenter;
    }

    public IWidgetConfigHandler getWidgetConfigHandler() {
        return this.widgetConfigHandler;
    }

    public Builder builder() {
        return new Builder();
    }

    public class Builder {
        public boolean async;
        public LoadCallback callback;
        public ViewGroup container;
        public boolean highAsyncPriority;
        public Widget widget;

        public void load() {
            if (this.container != null) {
                WidgetManager.this.load(this.container, this.widget, this.async, this.callback);
            } else {
                WidgetManager.this.load(this.widget, this.async, this.highAsyncPriority, this.callback);
            }
        }

        public Builder async(boolean z) {
            this.async = z;
            return this;
        }

        public Builder callback(LoadCallback loadCallback) {
            this.callback = loadCallback;
            return this;
        }

        public Builder container(ViewGroup viewGroup) {
            this.container = viewGroup;
            return this;
        }

        public Builder highAsyncPriority(boolean z) {
            this.highAsyncPriority = z;
            return this;
        }

        public Builder widget(Widget widget) {
            this.widget = widget;
            return this;
        }

        public Builder() {
        }

        public Builder containerId(int i) {
            this.container = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(WidgetManager.this.contentView, i);
            return this;
        }
    }

    public WidgetManager createSubWidgetManager() {
        WidgetManager widgetManagerOf = of(this, this.contentView);
        widgetManagerOf.setDataCenter(this.dataCenter);
        widgetManagerOf.setWidgetConfigHandler(this.widgetConfigHandler);
        return widgetManagerOf;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.parentFragment = null;
        if (this.widgetConfigHandler != null) {
            Iterator<Widget> it = this.widgets.iterator();
            while (it.hasNext()) {
                this.widgetConfigHandler.onDestroy(it.next());
            }
        }
        this.widgets.clear();
        this.widgetViewGroupHashMap.clear();
        this.dataCenter = null;
    }

    /* renamed from: com.bytedance.ies.sdk.widgets.WidgetManager$11, reason: invalid class name */
    /* loaded from: classes34.dex */
    public static /* synthetic */ class AnonymousClass11 {
        public static final /* synthetic */ int[] $SwitchMap$androidx$lifecycle$Lifecycle$State;

        static {
            int[] iArr = new int[Lifecycle.State.values().length];
            $SwitchMap$androidx$lifecycle$Lifecycle$State = iArr;
            try {
                iArr[Lifecycle.State.INITIALIZED.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.sd.wid.WidgetManager$11", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$androidx$lifecycle$Lifecycle$State[Lifecycle.State.DESTROYED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.ie.sd.wid.WidgetManager$11", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$androidx$lifecycle$Lifecycle$State[Lifecycle.State.CREATED.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.b.ie.sd.wid.WidgetManager$11", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$androidx$lifecycle$Lifecycle$State[Lifecycle.State.STARTED.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.b.ie.sd.wid.WidgetManager$11", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$androidx$lifecycle$Lifecycle$State[Lifecycle.State.RESUMED.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.b.ie.sd.wid.WidgetManager$11", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    public WidgetManager setWidgetConfigHandler(IWidgetConfigHandler iWidgetConfigHandler) {
        this.widgetConfigHandler = iWidgetConfigHandler;
        return this;
    }

    public void mayInsertHandlerQueue(Runnable runnable) {
        if (runnable != null) {
            runnable.run();
        }
    }

    public void mayInsertHighPriorityHandlerQueue(Runnable runnable) {
        if (runnable != null) {
            runnable.run();
        }
    }

    public void continueLoad(Widget widget) {
        WidgetPerfManager.getInstance().onPerfStart(widget, "onContinueLoad");
        this.widgets.add(widget);
        getLifecycle().addObserver(widget);
        WidgetPerfManager.getInstance().onPerfEnd(widget, "onContinueLoad");
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Iterator<Widget> it = this.widgets.iterator();
        while (it.hasNext()) {
            it.next().onConfigurationChanged(configuration);
        }
    }

    public WidgetManager setDataCenter(DataCenter dataCenter) {
        this.dataCenter = dataCenter;
        Iterator<Widget> it = this.widgets.iterator();
        while (it.hasNext()) {
            it.next().dataCenter = dataCenter;
        }
        return this;
    }

    public WidgetInfo getWidgetInfo(Class<Widget> cls) {
        Iterator<Widget> it = this.widgets.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Widget next = it.next();
            if (next.getClass().equals(cls)) {
                View view = next.contentView;
                if (view != null) {
                    return WidgetInfoHelper.constructInfo(view);
                }
            }
        }
        return null;
    }

    public WidgetManager unload(Widget widget) {
        if (widget == null) {
            return this;
        }
        getLifecycle().removeObserver(widget);
        if (widget.isViewValid) {
            int i = AnonymousClass11.$SwitchMap$androidx$lifecycle$Lifecycle$State[getLifecycle().getCurrentState().ordinal()];
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            widget.onPause();
                            widget.onStop();
                            widget.onDestroy();
                        }
                    } else {
                        widget.onStop();
                        widget.onDestroy();
                    }
                } else {
                    widget.onDestroy();
                }
            } else if (!widget.isDestroyed) {
                widget.onDestroy();
            }
        }
        widget.containerView = null;
        widget.context = null;
        widget.widgetCallback = null;
        widget.dataCenter = null;
        IWidgetConfigHandler iWidgetConfigHandler = this.widgetConfigHandler;
        if (iWidgetConfigHandler != null) {
            iWidgetConfigHandler.onUnload(widget);
        }
        this.widgets.remove(widget);
        if (this.widgetViewGroupHashMap.containsKey(widget)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.widgetViewGroupHashMap.get(widget));
            this.widgetViewGroupHashMap.remove(widget);
        }
        return this;
    }

    public WidgetManager load(Widget widget) {
        load(widget, false);
        return this;
    }

    public static WidgetManager of(FragmentActivity fragmentActivity, View view) {
        WidgetManager widgetManager = new WidgetManager();
        widgetManager.config(fragmentActivity, null, view, fragmentActivity);
        return widgetManager;
    }

    public static WidgetManager of(Fragment fragment, View view) {
        WidgetManager widgetManager = new WidgetManager();
        widgetManager.config(null, fragment, view, fragment.getContext());
        return widgetManager;
    }

    public WidgetManager load(Widget widget, boolean z) {
        load(widget, z, false);
        return this;
    }

    public WidgetManager load(int i, Widget widget) {
        load(i, widget, true);
        return this;
    }

    private void mergeContainerAndContent(Widget widget, View view) {
        if (view.getClass() == widget.containerView.getClass()) {
            ViewGroup viewGroup = (ViewGroup) view;
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                arrayList.add(viewGroup.getChildAt(i));
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                View view2 = (View) it.next();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view2);
                widget.containerView.addView(view2, view2.getLayoutParams());
            }
            widget.contentView = widget.containerView;
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(widget.getClass());
        sb.append(" 的 containerView 和 contentView 必须是一个类型. 然而现在 contentView 是");
        sb.append(view.getClass());
        sb.append("  ,containerView 是");
        sb.append(widget.containerView.getClass());
        throw new WidgetMergeException(StringBuilderCache.release(sb));
    }

    public WidgetManager load(ViewGroup viewGroup, Widget widget, boolean z) {
        if (widget == null) {
            return this;
        }
        load(viewGroup, widget, z, (LoadCallback) null);
        return this;
    }

    public WidgetManager load(int i, Widget widget, boolean z) {
        load((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, i), widget, z);
        return this;
    }

    public void com_bytedance_ies_sdk_widgets_WidgetManager_fork_by_sceneContext_onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        Iterator<Widget> it = this.widgets.iterator();
        while (it.hasNext()) {
            it.next().onActivityResult(i, i2, intent);
        }
    }

    public void continueLoad(Widget widget, ViewGroup viewGroup, View view) {
        if (widget.containerView == null) {
            return;
        }
        WidgetPerfManager.getInstance().onPerfStart(widget, "onContinueLoad");
        if (widget.isMergeMode()) {
            mergeContainerAndContent(widget, view);
        } else {
            widget.contentView = view;
            if (viewGroup != null && view != null) {
                try {
                    viewGroup.addView(view);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.sd.wid.WidgetManager", "con20lo", "java/lang/Exception", ProfileManager.VERSION);
                    String name = widget.getClass().getName();
                    new StringBuilder();
                    RuntimeException runtimeException = new RuntimeException(O.C(e.getMessage(), " widget:", name));
                    runtimeException.setStackTrace(e.getStackTrace());
                    throw runtimeException;
                }
            }
        }
        this.widgets.add(widget);
        getLifecycle().addObserver(widget);
        WidgetPerfManager.getInstance().onPerfEnd(widget, "onContinueLoad");
    }

    public void innerLoad(final Widget widget, boolean z, boolean z2) {
        if (z) {
            WidgetPerfManager.getInstance().onPerfStart(widget, "inflate");
            onLoadByAsync(widget);
            if (z2) {
                mayInsertHighPriorityHandlerQueue(new ContinueLoadTask(widget, new Runnable() { // from class: com.bytedance.ies.sdk.widgets.WidgetManager.8
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        WidgetPerfManager.getInstance().onPerfEnd(widget, "inflate");
                        WidgetManager.this.onLoadSuccessByAsync(widget);
                        WidgetManager.this.continueLoad(widget);
                    }
                }));
            } else {
                mayInsertHandlerQueue(new ContinueLoadTask(widget, new Runnable() { // from class: com.bytedance.ies.sdk.widgets.WidgetManager.9
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        WidgetPerfManager.getInstance().onPerfEnd(widget, "inflate");
                        WidgetManager.this.onLoadSuccessByAsync(widget);
                        WidgetManager.this.continueLoad(widget);
                    }
                }));
            }
        } else {
            GroupSchedule.getInstance().enqueueContinueLoad(widget, new Runnable() { // from class: com.bytedance.ies.sdk.widgets.WidgetManager.10
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    WidgetManager.this.continueLoad(widget);
                }
            });
        }
        WidgetPerfManager.getInstance().onPerfEnd(widget, "onLoad");
    }

    public WidgetManager load(Widget widget, boolean z, boolean z2) {
        load(widget, z, z2, (LoadCallback) null);
        return this;
    }

    public void innerLoad(final ViewGroup viewGroup, final Widget widget, boolean z) throws Throwable {
        if (widget.getLayoutId() != 0 && widget.getLayoutView() == null) {
            if (z) {
                onLoadByAsync(widget);
                WidgetPerfManager.getInstance().onPerfStart(widget, "inflate");
                this.asyncLayoutInflater.inflate(widget.getLayoutId(), viewGroup, new AsyncLayoutInflater.OnInflateFinishedListener() { // from class: com.bytedance.ies.sdk.widgets.WidgetManager.5
                    @Override // androidx.asynclayoutinflater.view.AsyncLayoutInflater.OnInflateFinishedListener
                    public final /* synthetic */ void onCancel(int i) {
                        AsyncLayoutInflater.OnInflateFinishedListener.CC.$default$onCancel(this, i);
                    }

                    @Override // androidx.asynclayoutinflater.view.AsyncLayoutInflater.OnInflateFinishedListener
                    public void onInflateFinished(final View view, int i, ViewGroup viewGroup2) {
                        GroupSchedule.getInstance().enqueueContinueLoad(widget, new Runnable() { // from class: com.bytedance.ies.sdk.widgets.WidgetManager.5.1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public void run() {
                                WidgetPerfManager.getInstance().onPerfEnd(widget, "inflate");
                                AnonymousClass5 anonymousClass5 = AnonymousClass5.this;
                                WidgetManager.this.onLoadSuccessByAsync(widget);
                                if (!WidgetManager.this.isRemoving() && !WidgetManager.this.isDetached() && WidgetManager.this.getLifecycle().getCurrentState() != Lifecycle.State.DESTROYED) {
                                    AnonymousClass5 anonymousClass52 = AnonymousClass5.this;
                                    WidgetManager.this.continueLoad(widget, viewGroup, view);
                                }
                            }
                        });
                    }
                });
            } else {
                WidgetPerfManager.getInstance().onPerfStart(widget, "inflate");
                final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.syncLayoutInflater, widget.getLayoutId(), viewGroup, false);
                WidgetPerfManager.getInstance().onPerfEnd(widget, "inflate");
                GroupSchedule.getInstance().enqueueContinueLoad(widget, new Runnable() { // from class: com.bytedance.ies.sdk.widgets.WidgetManager.6
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        WidgetManager.this.continueLoad(widget, viewGroup, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    }
                });
            }
            WidgetPerfManager.getInstance().onPerfEnd(widget, "onLoad");
            return;
        }
        GroupSchedule.getInstance().enqueueContinueLoad(widget, new Runnable() { // from class: com.bytedance.ies.sdk.widgets.WidgetManager.4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                WidgetManager widgetManager = WidgetManager.this;
                Widget widget2 = widget;
                widgetManager.continueLoad(widget2, viewGroup, widget2.getLayoutView());
                WidgetPerfManager.getInstance().onPerfEnd(widget, "onLoad");
            }
        });
    }

    public void config(FragmentActivity fragmentActivity, Fragment fragment, View view, Context context) {
        config(fragmentActivity, fragment, view, context, false);
    }

    public WidgetManager load(final Widget widget, final boolean z, final boolean z2, final LoadCallback loadCallback) {
        if (widget == null) {
            return this;
        }
        WidgetService widgetService = WidgetService.getInstance();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load widget:");
        sb.append(widget.getClass().getCanonicalName());
        sb.append("@");
        sb.append(widget.hashCode());
        sb.append(", async: ");
        sb.append(z);
        widgetService.aLogI("【widget】", StringBuilderCache.release(sb));
        widget.setWidgetCallback(this.widgetCallback);
        widget.context = this.context;
        widget.dataCenter = this.dataCenter;
        widget.setStatusAsync(z);
        widget.setStatusRecycle(false);
        widget.setStatusHasUI(false);
        WidgetPerfManager.getInstance().onPerfStart(widget, "onLoad");
        IWidgetConfigHandler iWidgetConfigHandler = this.widgetConfigHandler;
        if (iWidgetConfigHandler != null) {
            iWidgetConfigHandler.onLoad(widget);
        }
        GroupSchedule.getInstance().enqueueLoad(widget, new ILoadTask<Widget>() { // from class: com.bytedance.ies.sdk.widgets.WidgetManager.7
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.bytedance.ies.sdk.widgets.priority.ILoadTask
            public Widget run() {
                WidgetManager.this.innerLoad(widget, z, z2);
                LoadCallback loadCallback2 = loadCallback;
                if (loadCallback2 != null) {
                    loadCallback2.onLoaded(widget);
                }
                return widget;
            }
        });
        return this;
    }

    public WidgetManager load(final ViewGroup viewGroup, final Widget widget, final boolean z, final LoadCallback loadCallback) {
        if (widget == null) {
            return this;
        }
        WidgetService widgetService = WidgetService.getInstance();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load widget:");
        sb.append(widget.getClass().getCanonicalName());
        sb.append("@");
        sb.append(widget.hashCode());
        sb.append(", async: ");
        sb.append(z);
        widgetService.aLogI("【widget】", StringBuilderCache.release(sb));
        widget.setWidgetCallback(this.widgetCallback);
        widget.context = this.context;
        widget.dataCenter = this.dataCenter;
        widget.containerView = viewGroup;
        widget.setStatusAsync(z);
        boolean z2 = false;
        widget.setStatusRecycle(false);
        if (widget.getLayoutId() != 0) {
            z2 = true;
        }
        widget.setStatusHasUI(z2);
        WidgetPerfManager.getInstance().onPerfStart(widget, "onLoad");
        this.widgetViewGroupHashMap.put(widget, viewGroup);
        IWidgetConfigHandler iWidgetConfigHandler = this.widgetConfigHandler;
        if (iWidgetConfigHandler != null) {
            iWidgetConfigHandler.onLoad(widget);
        }
        GroupSchedule.getInstance().enqueueLoad(widget, new ILoadTask<Widget>() { // from class: com.bytedance.ies.sdk.widgets.WidgetManager.3
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.bytedance.ies.sdk.widgets.priority.ILoadTask
            public Widget run() throws Throwable {
                WidgetManager.this.innerLoad(viewGroup, widget, z);
                LoadCallback loadCallback2 = loadCallback;
                if (loadCallback2 != null) {
                    loadCallback2.onLoaded(widget);
                }
                return widget;
            }
        });
        return this;
    }

    public void config(FragmentActivity fragmentActivity, Fragment fragment, View view, Context context, boolean z) {
        FragmentManager childFragmentManager;
        if (this.configured) {
            return;
        }
        if (fragmentActivity != null) {
            childFragmentManager = fragmentActivity.getSupportFragmentManager();
        } else if (fragment == null) {
            return;
        } else {
            childFragmentManager = fragment.getChildFragmentManager();
        }
        this.parentFragment = fragment;
        this.contentView = view;
        this.context = context;
        if (z) {
            this.asyncLayoutInflater = new PriorityAsyncLayoutInflater(context);
        } else {
            this.asyncLayoutInflater = new com.bytedance.ies.sdk.widgets.inflater.AsyncLayoutInflater(context);
        }
        this.syncLayoutInflater = LayoutInflater.from(context);
        if (fragment != null && fragment.getFragmentManager() != null) {
            fragment.getFragmentManager().registerFragmentLifecycleCallbacks(this.parentDestroyedCallback, false);
        }
        FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
        fragmentTransactionBeginTransaction.add(this, TAG);
        fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
        this.configured = true;
    }
}
