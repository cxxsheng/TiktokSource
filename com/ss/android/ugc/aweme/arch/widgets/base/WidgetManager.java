package com.ss.android.ugc.aweme.arch.widgets.base;

import X.AbstractC1330370kcC;
import X.C02Q0;
import X.C1318760kJT;
import X.C1330380kcD;
import X.C792130UvY;
import X.InterfaceC1330390kcE;
import Y.ACallableS123S0200000_28;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.asynclayoutinflater.view.AsyncLayoutInflater;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.arch.widgets.base.WidgetManager;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolOptions;
import com.ss.android.ugc.aweme.thread.ThreadPoolType;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Function;

/* loaded from: classes22.dex */
public class WidgetManager extends Fragment {
    public static final String TAG = WidgetManager.class.getCanonicalName();
    public AsyncLayoutInflater asyncLayoutInflater;
    public View contentView;
    public Context context;
    public C1318760kJT dataCenter;
    public boolean fragmentManagerAdded;
    public Handler handler;
    public boolean isDebug;
    public Thread mainThread;
    public FragmentManager.FragmentLifecycleCallbacks parentDestroyedCallback;
    public Fragment parentFragment;
    public LayoutInflater syncLayoutInflater;
    public InterfaceC1330390kcE widgetCallback;
    public List<AbstractC1330370kcC> widgets;

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        com_ss_android_ugc_aweme_arch_widgets_base_WidgetManager_fork_by_sceneContext_onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }

    public C1318760kJT getDataCenter() {
        return this.dataCenter;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.parentFragment = null;
        this.contentView = null;
        this.context = null;
        this.widgets.clear();
    }

    private boolean isMainThread() {
        if (this.mainThread == null) {
            this.mainThread = ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        }
        if (ThreadMethodProxy.currentThread() == this.mainThread) {
            return true;
        }
        return false;
    }

    public WidgetManager() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "WidgetManager_<init>_handler");
        this.handler = transmitHandler;
        this.isDebug = false;
        this.widgetCallback = new C1330380kcD(this);
        this.widgets = new CopyOnWriteArrayList();
        this.fragmentManagerAdded = false;
        this.parentDestroyedCallback = new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.0kgd
            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentViewDestroyed(FragmentManager fragmentManager, Fragment fragment) {
                WidgetManager widgetManager = this.a;
                if (fragment == widgetManager.parentFragment) {
                    fragmentManager.unregisterFragmentLifecycleCallbacks(widgetManager.parentDestroyedCallback);
                    if (!this.a.fragmentManagerAdded) {
                        return;
                    }
                    FragmentTransaction fragmentTransactionBeginTransaction = fragment.getChildFragmentManager().beginTransaction();
                    fragmentTransactionBeginTransaction.remove(this.a);
                    fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                }
            }
        };
    }

    public void setContentView(View view) {
        this.contentView = view;
    }

    public static /* synthetic */ String lambda$addToFragmentManager$0(Fragment fragment) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(fragment.getClass().getSimpleName());
        sb.append("#");
        sb.append(fragment.hashCode());
        return StringBuilderCache.release(sb);
    }

    public static /* synthetic */ String lambda$removeFromFragmentManager$1(Fragment fragment) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(fragment.getClass().getSimpleName());
        sb.append("#");
        sb.append(fragment.hashCode());
        return StringBuilderCache.release(sb);
    }

    public WidgetManager load(AbstractC1330370kcC abstractC1330370kcC) {
        if (abstractC1330370kcC == null) {
            return this;
        }
        abstractC1330370kcC.e = this.widgetCallback;
        abstractC1330370kcC.a = this.context;
        abstractC1330370kcC.d = this.dataCenter;
        this.widgets.add(abstractC1330370kcC);
        getLifecycle().addObserver(abstractC1330370kcC);
        return this;
    }

    public WidgetManager setDataCenter(C1318760kJT c1318760kJT) {
        this.dataCenter = c1318760kJT;
        Iterator<AbstractC1330370kcC> it = this.widgets.iterator();
        while (it.hasNext()) {
            it.next().d = c1318760kJT;
        }
        return this;
    }

    public WidgetManager unBind(AbstractC1330370kcC abstractC1330370kcC) {
        if (abstractC1330370kcC == null) {
            return this;
        }
        getLifecycle().removeObserver(abstractC1330370kcC);
        int i = C792130UvY.LIZ[getLifecycle().getCurrentState().ordinal()];
        if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    if (i == 5 && !abstractC1330370kcC.f) {
                        abstractC1330370kcC.onDestroy();
                    }
                } else {
                    abstractC1330370kcC.onPause();
                    abstractC1330370kcC.onStop();
                    abstractC1330370kcC.onDestroy();
                }
            } else {
                abstractC1330370kcC.onStop();
                abstractC1330370kcC.onDestroy();
            }
        } else {
            abstractC1330370kcC.onDestroy();
        }
        abstractC1330370kcC.e = null;
        abstractC1330370kcC.d = null;
        this.widgets.remove(abstractC1330370kcC);
        return this;
    }

    public WidgetManager unload(AbstractC1330370kcC abstractC1330370kcC) {
        if (abstractC1330370kcC == null) {
            return this;
        }
        getLifecycle().removeObserver(abstractC1330370kcC);
        int i = C792130UvY.LIZ[getLifecycle().getCurrentState().ordinal()];
        if (i != 2) {
            if (i != 3) {
                if (i == 4) {
                    abstractC1330370kcC.onPause();
                    abstractC1330370kcC.onStop();
                    abstractC1330370kcC.onDestroy();
                }
            } else {
                abstractC1330370kcC.onStop();
                abstractC1330370kcC.onDestroy();
            }
        } else {
            abstractC1330370kcC.onDestroy();
        }
        abstractC1330370kcC.e = null;
        abstractC1330370kcC.d = null;
        this.widgets.remove(abstractC1330370kcC);
        View view = abstractC1330370kcC.b;
        if (view != abstractC1330370kcC.c && (view instanceof ViewGroup)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) view);
        }
        return this;
    }

    public static WidgetManager of(FragmentActivity fragmentActivity, View view) {
        return create(fragmentActivity, null, view, fragmentActivity);
    }

    public WidgetManager load(int i, AbstractC1330370kcC abstractC1330370kcC) {
        load(i, abstractC1330370kcC, true);
        return this;
    }

    public static WidgetManager of(Fragment fragment, View view) {
        return create(null, fragment, view, fragment.getContext());
    }

    public WidgetManager bind(int i, AbstractC1330370kcC abstractC1330370kcC) {
        if (abstractC1330370kcC == null) {
            return this;
        }
        bind(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, i), abstractC1330370kcC);
        return this;
    }

    public FragmentManager getFragmentManager(FragmentActivity fragmentActivity, Fragment fragment) {
        if (fragmentActivity != null) {
            return fragmentActivity.getSupportFragmentManager();
        }
        if (fragment != null) {
            return fragment.getChildFragmentManager();
        }
        return null;
    }

    public WidgetManager bind(View view, final AbstractC1330370kcC abstractC1330370kcC) {
        if (abstractC1330370kcC == null) {
            return this;
        }
        abstractC1330370kcC.e = this.widgetCallback;
        abstractC1330370kcC.a = this.context;
        abstractC1330370kcC.d = this.dataCenter;
        abstractC1330370kcC.c = view;
        this.widgets.add(abstractC1330370kcC);
        if (!isMainThread()) {
            this.handler.post(new Runnable() { // from class: X.0VvT
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.b.getLifecycle().addObserver(abstractC1330370kcC);
                }
            });
            return this;
        }
        getLifecycle().addObserver(abstractC1330370kcC);
        return this;
    }

    public void addToFragmentManager(FragmentActivity fragmentActivity, Fragment fragment) {
        FragmentManager fragmentManager = getFragmentManager(fragmentActivity, fragment);
        if (fragmentManager == null) {
            return;
        }
        if (this.fragmentManagerAdded && fragmentManager.getFragments().contains(this)) {
            if (this.isDebug && Build.VERSION.SDK_INT >= 24) {
                fragmentManager.getFragments().stream().map(new Function() { // from class: X.0kge
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return WidgetManager.lambda$addToFragmentManager$0((Fragment) obj);
                    }
                }).toArray();
                return;
            }
            return;
        }
        if (fragment != null && fragment.getFragmentManager() != null) {
            fragment.getFragmentManager().registerFragmentLifecycleCallbacks(this.parentDestroyedCallback, false);
        }
        try {
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(this, TAG);
            fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.arc.wid.ba.WidgetManager", "addToFragmentManager", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException("WidgetManager#addToFragmentManager", e);
        }
        this.fragmentManagerAdded = true;
    }

    public void asyncBind(Callable callable, boolean z) throws Exception {
        C1318760kJT c1318760kJT = this.dataCenter;
        if (c1318760kJT != null && !z) {
            c1318760kJT.g.getAndIncrement();
            ACallableS123S0200000_28 aCallableS123S0200000_28 = new ACallableS123S0200000_28(callable, this, 1);
            if (C1318760kJT.h == null) {
                synchronized (WidgetManager.class) {
                    if (C1318760kJT.h == null) {
                        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.SERIAL);
                        builderNewBuilder.LIZIZ = "widgetinit";
                        C1318760kJT.h = ThreadPoolHelper.createExecutor(builderNewBuilder.build());
                    }
                }
            }
            Task.call(aCallableS123S0200000_28, C1318760kJT.h);
            return;
        }
        try {
            callable.call();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.arc.wid.ba.WidgetManager", "asyncBind", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException("Widget disable AsyncBind:" + z, e);
        }
    }

    public void removeFromFragmentManager(FragmentActivity fragmentActivity, Fragment fragment) {
        FragmentManager fragmentManager = getFragmentManager(fragmentActivity, fragment);
        if (fragmentManager == null) {
            return;
        }
        if (!this.fragmentManagerAdded && !fragmentManager.getFragments().contains(this)) {
            if (this.isDebug && Build.VERSION.SDK_INT >= 24) {
                fragmentManager.getFragments().stream().map(new Function() { // from class: X.0kgf
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return WidgetManager.lambda$removeFromFragmentManager$1((Fragment) obj);
                    }
                }).toArray();
                return;
            }
            return;
        }
        if (fragment != null && fragment.getFragmentManager() != null) {
            fragment.getFragmentManager().unregisterFragmentLifecycleCallbacks(this.parentDestroyedCallback);
        }
        try {
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.remove(this);
            fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.arc.wid.ba.WidgetManager", "removeFromFragmentManager", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException("WidgetManager#removeFromFragmentManager", e);
        }
        this.fragmentManagerAdded = false;
    }

    public void com_ss_android_ugc_aweme_arch_widgets_base_WidgetManager_fork_by_sceneContext_onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        Iterator<AbstractC1330370kcC> it = this.widgets.iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
    }

    public void continueLoad(AbstractC1330370kcC abstractC1330370kcC, View view, View view2) {
        abstractC1330370kcC.c = view2;
        if ((view instanceof ViewGroup) && view2 != null) {
            ((ViewGroup) view).addView(view2);
        }
        this.widgets.add(abstractC1330370kcC);
        getLifecycle().addObserver(abstractC1330370kcC);
    }

    public WidgetManager load(int i, final AbstractC1330370kcC abstractC1330370kcC, boolean z) {
        if (abstractC1330370kcC == null) {
            return this;
        }
        abstractC1330370kcC.e = this.widgetCallback;
        abstractC1330370kcC.a = this.context;
        abstractC1330370kcC.d = this.dataCenter;
        final ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, i);
        abstractC1330370kcC.b = viewGroup;
        if (abstractC1330370kcC.LJIILLIIL() == 0) {
            continueLoad(abstractC1330370kcC, viewGroup, null);
            return this;
        }
        if (z) {
            this.asyncLayoutInflater.LIZ(abstractC1330370kcC.LJIILLIIL(), viewGroup, new AsyncLayoutInflater.OnInflateFinishedListener() { // from class: X.0aBc
                @Override // androidx.asynclayoutinflater.view.AsyncLayoutInflater.OnInflateFinishedListener
                public final /* synthetic */ void onCancel(int i2) {
                    AsyncLayoutInflater.OnInflateFinishedListener.CC.$default$onCancel(this, i2);
                }

                @Override // androidx.asynclayoutinflater.view.AsyncLayoutInflater.OnInflateFinishedListener
                public final void onInflateFinished(View view, int i2, ViewGroup viewGroup2) {
                    if (!this.LIZJ.isRemoving() && !this.LIZJ.isDetached() && this.LIZJ.getLifecycle().getCurrentState() != Lifecycle.State.DESTROYED) {
                        this.LIZJ.continueLoad(abstractC1330370kcC, viewGroup, view);
                    }
                }
            });
            return this;
        }
        continueLoad(abstractC1330370kcC, viewGroup, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.syncLayoutInflater, abstractC1330370kcC.LJIILLIIL(), viewGroup, false));
        return this;
    }

    public static WidgetManager create(FragmentActivity fragmentActivity, Fragment fragment, View view, Context context) {
        FragmentManager childFragmentManager;
        if (fragmentActivity != null) {
            childFragmentManager = fragmentActivity.getSupportFragmentManager();
        } else if (fragment != null) {
            childFragmentManager = fragment.getChildFragmentManager();
        } else {
            return null;
        }
        WidgetManager widgetManager = new WidgetManager();
        widgetManager.parentFragment = fragment;
        widgetManager.contentView = view;
        widgetManager.context = context;
        widgetManager.asyncLayoutInflater = new AsyncLayoutInflater(context);
        widgetManager.syncLayoutInflater = LayoutInflater.from(widgetManager.context);
        if (fragment != null && fragment.getFragmentManager() != null) {
            fragment.getFragmentManager().registerFragmentLifecycleCallbacks(widgetManager.parentDestroyedCallback, false);
        }
        if (C02Q0.LIZ(childFragmentManager)) {
            FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(widgetManager, TAG);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        } else {
            FragmentTransaction fragmentTransactionBeginTransaction2 = childFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction2.add(widgetManager, TAG);
            fragmentTransactionBeginTransaction2.commitNowAllowingStateLoss();
        }
        widgetManager.fragmentManagerAdded = true;
        return widgetManager;
    }
}
