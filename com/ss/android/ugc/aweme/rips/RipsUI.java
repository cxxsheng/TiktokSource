package com.ss.android.ugc.aweme.rips;

import X.C1737900vDV;
import X.C19527011Ld;
import X.C1E66;
import X.C302500Bmf;
import X.InterfaceC1728110uxi;
import X.InterfaceC1738350vEE;
import X.InterfaceC834820WiD;
import Y.AObserverS264S0100000_34;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.IMRipsUIOnDestroyOptExp;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.ALambdaS559S0200000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS971S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public abstract class RipsUI<Logic extends BasicRipsLogic<State>, State extends State> implements DI, C1E66, ByteXGenericLifecycleObserver {
    public boolean activeLifecycle;
    public DisplayTiming displayTiming;
    public final Handler handler;
    public final InjectionAware injectionAware;
    public MediatorLiveData<State> internalState;
    public boolean isDestroyed;
    public boolean isPause;
    public LifecycleOwner lifecycleOwner;
    public Logic logic;
    public final boolean logicMustRunOnMain;
    public final TaskPriority logicPriority;
    public View myView;
    public State overrideState;
    public NestedRipsUI<?, ?> parent;
    public Class<? extends NestedRipsUI<?, ?>> parentClazz;
    public final InterfaceC1728110uxi ripsContext;
    public View rootView;
    public final boolean shareLogic;
    public boolean stickyResume;
    public final boolean uiMustRunOnMain;
    public final TaskPriority uiPriority;
    public final LiveData<State> uiState;
    public boolean viewInstalled;

    public void doUILogicAfterFirstFrame() {
    }

    @Deprecated(message = "rips3可以不用覆写这个函数，只要相应的State有默认参数即可", replaceWith = @ReplaceWith(expression = "provideInitialState", imports = {}))
    public abstract State initialState();

    public abstract int layoutResource();

    public boolean needDoFirstFrameOpt() {
        return false;
    }

    public void observerDataAfterBootFinish() {
    }

    public void onActivityFinishWhenBackPressed() {
    }

    public void onActivityResult(int i, Intent intent) {
    }

    public boolean onBackPressed() {
        return false;
    }

    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public State provideInitialState() {
        return null;
    }

    public Logic provideLogic() {
        return null;
    }

    public final boolean getActiveLifecycle() {
        return this.activeLifecycle;
    }

    public final DisplayTiming getDisplayTiming() {
        return this.displayTiming;
    }

    public final Handler getHandler() {
        return this.handler;
    }

    @Override // com.ss.android.ugc.aweme.rips.DI
    public InjectionAware getInjectionAware() {
        return this.injectionAware;
    }

    public final boolean getLogicMustRunOnMain() {
        return this.logicMustRunOnMain;
    }

    public final TaskPriority getLogicPriority() {
        return this.logicPriority;
    }

    public final NestedRipsUI<?, ?> getParent() {
        return this.parent;
    }

    public final Class<? extends NestedRipsUI<?, ?>> getParentClazz() {
        return this.parentClazz;
    }

    public final InterfaceC1728110uxi getRipsContext() {
        return this.ripsContext;
    }

    public final boolean getShareLogic() {
        return this.shareLogic;
    }

    public final boolean getStickyResume() {
        return this.stickyResume;
    }

    public final boolean getUiMustRunOnMain() {
        return this.uiMustRunOnMain;
    }

    public final TaskPriority getUiPriority() {
        return this.uiPriority;
    }

    public final LiveData<State> getUiState() {
        return this.uiState;
    }

    public final boolean getViewInstalled() {
        return this.viewInstalled;
    }

    public final boolean isDestroyed() {
        return this.isDestroyed;
    }

    private final void callInitialState() {
        this.overrideState = (State) provideInitialState();
    }

    public void afterLogicCreate() {
        NestedRipsUI<?, ?> nestedRipsUI = this.parent;
        if (nestedRipsUI != null) {
            nestedRipsUI.onChildActive(this);
        }
    }

    public final boolean isStateOverride$rips_release() {
        if (this.overrideState != null) {
            return true;
        }
        return false;
    }

    public final LifecycleOwner getLifecycleOwner() {
        LifecycleOwner lifecycleOwner = this.lifecycleOwner;
        if (lifecycleOwner == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lifecycleOwner");
        }
        return lifecycleOwner;
    }

    public final Logic getLogic() {
        Logic logic = this.logic;
        if (logic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("logic");
        }
        return logic;
    }

    public final InterfaceC1738350vEE getLogic$rips_release() {
        Logic logic = this.logic;
        if (logic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("logic");
        }
        return logic;
    }

    public final View getMyView() {
        View view = this.myView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("myView");
        }
        return view;
    }

    public final View getRootView() {
        View view = this.rootView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
        }
        return view;
    }

    public void onAttach() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RipsUI call onAttach ");
        sb.append(this);
        C1737900vDV.LIZIZ(StringBuilderCache.release(sb));
        setupActivityObserver();
    }

    public void onCreate() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RipsUI call onCreate ");
        sb.append(this);
        C1737900vDV.LIZIZ(StringBuilderCache.release(sb));
        callInitialState();
    }

    public void onDestroy() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RipsUI call onDestroy ");
        sb.append(this);
        C1737900vDV.LIZIZ(StringBuilderCache.release(sb));
    }

    public void onPause() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RipsUI call onPause ");
        sb.append(this);
        C1737900vDV.LIZIZ(StringBuilderCache.release(sb));
    }

    public void onResume() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RipsUI call onResume ");
        sb.append(this);
        C1737900vDV.LIZIZ(StringBuilderCache.release(sb));
    }

    public void onStop() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RipsUI call onStop ");
        sb.append(this);
        C1737900vDV.LIZIZ(StringBuilderCache.release(sb));
    }

    private final void setupActivityObserver() {
        RipsBackPressDispatcher ripsBackPressDispatcherLJII = this.ripsContext.LJII();
        ALambdaS559S0200000_34 aLambdaS559S0200000_34 = new ALambdaS559S0200000_34(ripsBackPressDispatcherLJII, this, 91);
        ripsBackPressDispatcherLJII.getClass();
        ((ArrayList) ripsBackPressDispatcherLJII.LIZIZ).add(aLambdaS559S0200000_34);
        ((ArrayList) ripsBackPressDispatcherLJII.LIZJ).add(new ALambdaS865S0100000_34(this, 951));
    }

    public final void callLazyResume$rips_release() {
        if (!this.isPause) {
            C19527011Ld c19527011LdLJ = this.ripsContext.LJ();
            String simpleName = getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "this::class.java.simpleName");
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            onResume();
            c19527011LdLJ.LIZJ(SystemClock.elapsedRealtime() - jElapsedRealtime, "rips_lazy_resume_duration_detail", simpleName);
        }
    }

    public void onBootFinished() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RipsUI call onBootFinished ");
        sb.append(this);
        C1737900vDV.LIZIZ(StringBuilderCache.release(sb));
        Logic logic = this.logic;
        if (logic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("logic");
        }
        logic.onBootFinished();
        if (needDoFirstFrameOpt()) {
            doUILogicAfterFirstFrame();
            observerDataAfterBootFinish();
        }
    }

    @Override // X.C1E66
    public void pageStop() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RipsUI call pageStop ");
        sb.append(this);
        sb.append(", activeLifecycle=");
        sb.append(this.activeLifecycle);
        sb.append(", viewInstalled=");
        sb.append(this.viewInstalled);
        C1737900vDV.LIZIZ(StringBuilderCache.release(sb));
        if (this.activeLifecycle) {
            Logic logic = this.logic;
            if (logic == null) {
                Intrinsics.throwUninitializedPropertyAccessException("logic");
            }
            logic.onStop();
            if (this.viewInstalled) {
                onStop();
            }
        }
    }

    public void activeLogic$rips_release() {
        final C19527011Ld c19527011LdLJ = this.ripsContext.LJ();
        Logic logic = this.logic;
        if (logic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("logic");
        }
        String simpleName = logic.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "logic::class.java.simpleName");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.activeLifecycle = true;
        Logic logic2 = this.logic;
        if (logic2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("logic");
        }
        if (logic2.needFirstFrameOpt()) {
            Logic logic3 = this.logic;
            if (logic3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("logic");
            }
            logic3.onCreateOpt();
        } else {
            Logic logic4 = this.logic;
            if (logic4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("logic");
            }
            logic4.onCreate();
        }
        afterLogicCreate();
        if (this.stickyResume) {
            final boolean z = this.viewInstalled;
            this.handler.post(new Runnable() { // from class: X.0uqJ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C19527011Ld c19527011Ld = c19527011LdLJ;
                    String simpleName2 = this.getLogic().getClass().getSimpleName();
                    Intrinsics.checkNotNullExpressionValue(simpleName2, "logic::class.java.simpleName");
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    this.getLogic().onResume();
                    c19527011Ld.LIZJ(SystemClock.elapsedRealtime() - jElapsedRealtime2, "rips_logic_resume_duration_detail", simpleName2);
                    if (z) {
                        C19527011Ld c19527011Ld2 = c19527011LdLJ;
                        String simpleName3 = this.getClass().getSimpleName();
                        Intrinsics.checkNotNullExpressionValue(simpleName3, "this::class.java.simpleName");
                        long jElapsedRealtime3 = SystemClock.elapsedRealtime();
                        this.onResume();
                        c19527011Ld2.LIZJ(SystemClock.elapsedRealtime() - jElapsedRealtime3, "rips_logic_resume_duration_detail", simpleName3);
                    }
                }
            });
        }
        c19527011LdLJ.LIZJ(SystemClock.elapsedRealtime() - jElapsedRealtime, "rips_active_logic_duration_detail", simpleName);
    }

    @Override // X.C1E66
    public void pageDestroy() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RipsUI call pageDestroy ");
        sb.append(this);
        sb.append(", activeLifecycle=");
        sb.append(this.activeLifecycle);
        sb.append(", viewInstalled=");
        sb.append(this.viewInstalled);
        C1737900vDV.LIZIZ(StringBuilderCache.release(sb));
        if (this.activeLifecycle) {
            Logic logic = this.logic;
            if (logic == null) {
                Intrinsics.throwUninitializedPropertyAccessException("logic");
            }
            logic.onDestroy();
            this.isDestroyed = true;
            Lazy lazy = IMRipsUIOnDestroyOptExp.LIZ;
            if (((Boolean) IMRipsUIOnDestroyOptExp.LIZIZ.getValue()).booleanValue() || this.viewInstalled) {
                onDestroy();
            }
        }
    }

    @Override // X.C1E66
    public void pagePause() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RipsUI call pagePause ");
        sb.append(this);
        sb.append(", activeLifecycle=");
        sb.append(this.activeLifecycle);
        sb.append(", viewInstalled=");
        sb.append(this.viewInstalled);
        C1737900vDV.LIZIZ(StringBuilderCache.release(sb));
        if (this.activeLifecycle) {
            Logic logic = this.logic;
            if (logic == null) {
                Intrinsics.throwUninitializedPropertyAccessException("logic");
            }
            logic.onPause();
            this.isPause = true;
            if (this.viewInstalled) {
                onPause();
            }
        }
    }

    @Override // X.C1E66
    public void pageResume() {
        C19527011Ld c19527011LdLJ = this.ripsContext.LJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RipsUI call pageResume ");
        sb.append(this);
        sb.append(", activeLifecycle=");
        sb.append(this.activeLifecycle);
        sb.append(", viewInstalled=");
        sb.append(this.viewInstalled);
        C1737900vDV.LIZIZ(StringBuilderCache.release(sb));
        if (this.activeLifecycle) {
            Logic logic = this.logic;
            if (logic == null) {
                Intrinsics.throwUninitializedPropertyAccessException("logic");
            }
            String simpleName = logic.getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "logic::class.java.simpleName");
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            Logic logic2 = this.logic;
            if (logic2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("logic");
            }
            logic2.onResume();
            c19527011LdLJ.LIZJ(SystemClock.elapsedRealtime() - jElapsedRealtime, "rips_logic_resume_duration_detail", simpleName);
            if (this.viewInstalled) {
                String simpleName2 = getClass().getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName2, "this@RipsUI::class.java.simpleName");
                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                onResume();
                c19527011LdLJ.LIZJ(SystemClock.elapsedRealtime() - jElapsedRealtime2, "rips_ui_resume_duration_detail", simpleName2);
                return;
            }
            return;
        }
        this.stickyResume = true;
    }

    public final void setActiveLifecycle(boolean z) {
        this.activeLifecycle = z;
    }

    public final void setDestroyed(boolean z) {
        this.isDestroyed = z;
    }

    public final void setParent(NestedRipsUI<?, ?> nestedRipsUI) {
        this.parent = nestedRipsUI;
    }

    public final void setParentClazz(Class<? extends NestedRipsUI<?, ?>> cls) {
        this.parentClazz = cls;
    }

    public final void setStickyResume(boolean z) {
        this.stickyResume = z;
    }

    public final void setViewInstalled(boolean z) {
        this.viewInstalled = z;
    }

    public final void setDisplayTiming(DisplayTiming displayTiming) {
        Intrinsics.checkNotNullParameter(displayTiming, "<set-?>");
        this.displayTiming = displayTiming;
    }

    public final void setLifecycleOwner(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "<set-?>");
        this.lifecycleOwner = lifecycleOwner;
    }

    public final void setLogic(Logic logic) {
        Intrinsics.checkNotNullParameter(logic, "<set-?>");
        this.logic = logic;
    }

    public final void setMyView(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.myView = view;
    }

    public final void setRootView(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.rootView = view;
    }

    private final void attachLifecycleOwner(LifecycleOwner lifecycleOwner) {
        this.lifecycleOwner = lifecycleOwner;
        lifecycleOwner.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0uu7
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_RESUME) {
                    resume();
                    return;
                }
                if (event == Lifecycle.Event.ON_PAUSE) {
                    pause();
                } else if (event == Lifecycle.Event.ON_STOP) {
                    stop();
                } else if (event == Lifecycle.Event.ON_DESTROY) {
                    destroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void destroy() {
                this.a.pageDestroy();
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
            public final void pause() {
                this.a.pagePause();
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
            public final void resume() {
                this.a.pageResume();
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
            public final void stop() {
                this.a.pageStop();
            }
        });
    }

    public void onHidden(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RipsUI call onHidden ");
        sb.append(this);
        C1737900vDV.LIZIZ(StringBuilderCache.release(sb));
    }

    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RipsUI call onViewCreated ");
        sb.append(this);
        C1737900vDV.LIZIZ(StringBuilderCache.release(sb));
        this.viewInstalled = true;
    }

    public void onViewCreatedOpt(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RipsUI call onViewCreatedOpt ");
        sb.append(this);
        C1737900vDV.LIZIZ(StringBuilderCache.release(sb));
        this.viewInstalled = true;
    }

    public final void bindLogic$rips_release(InterfaceC1738350vEE l) {
        LiveData initState$rips_release;
        Intrinsics.checkNotNullParameter(l, "l");
        Logic logic = (Logic) l;
        this.logic = logic;
        State state = this.overrideState;
        if (state != null) {
            if (logic == null) {
                Intrinsics.throwUninitializedPropertyAccessException("logic");
            }
            initState$rips_release = logic.initState$rips_release(state);
        } else {
            if (logic == null) {
                Intrinsics.throwUninitializedPropertyAccessException("logic");
            }
            initState$rips_release = logic.getInitState$rips_release();
        }
        this.internalState.addSource(initState$rips_release, new AObserverS264S0100000_34(this, 15));
    }

    public View onCreateView(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RipsUI call onCreateView ");
        sb.append(this);
        C1737900vDV.LIZIZ(StringBuilderCache.release(sb));
        InterfaceC834820WiD interfaceC834820WiDLIZ = this.ripsContext.LIZ();
        int iLayoutResource = layoutResource();
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "parent.context");
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "this::class.java.simpleName");
        return interfaceC834820WiDLIZ.LIZ(context, iLayoutResource, parent, simpleName);
    }

    public final void startActivityForResult(Intent intent, int i) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        ALambdaS971S0100000_34 aLambdaS971S0100000_34 = new ALambdaS971S0100000_34(this, 47);
        Fragment fragment = null;
        FragmentActivity activity = (FragmentActivity) getInjectionAware().get(FragmentActivity.class, null);
        Intrinsics.checkNotNullParameter(activity, "activity");
        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "activity.supportFragmentManager");
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("rips_dispatch_result");
        if (fragmentFindFragmentByTag instanceof C302500Bmf) {
            fragment = fragmentFindFragmentByTag;
        }
        C302500Bmf c302500Bmf = (C302500Bmf) fragment;
        if (c302500Bmf == null) {
            c302500Bmf = new C302500Bmf();
            FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(c302500Bmf, "rips_dispatch_result");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            supportFragmentManager.executePendingTransactions();
        }
        if (c302500Bmf.c.indexOfKey(i) < 0) {
            c302500Bmf.c.put(i, aLambdaS971S0100000_34);
            c302500Bmf.startActivityForResult(intent, i);
        }
    }

    public RipsUI(InterfaceC1728110uxi ripsContext, boolean z, boolean z2, TaskPriority logicPriority, TaskPriority uiPriority, DisplayTiming displayTiming, boolean z3) {
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        Intrinsics.checkNotNullParameter(logicPriority, "logicPriority");
        Intrinsics.checkNotNullParameter(uiPriority, "uiPriority");
        Intrinsics.checkNotNullParameter(displayTiming, "displayTiming");
        this.ripsContext = ripsContext;
        this.logicMustRunOnMain = z;
        this.uiMustRunOnMain = z2;
        this.logicPriority = logicPriority;
        this.uiPriority = uiPriority;
        this.displayTiming = displayTiming;
        this.shareLogic = z3;
        MediatorLiveData<State> mediatorLiveData = new MediatorLiveData<>();
        this.internalState = mediatorLiveData;
        this.uiState = mediatorLiveData;
        this.injectionAware = ripsContext.LJI();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "RipsUI_<init>_handler");
        this.handler = transmitHandler;
    }
}
