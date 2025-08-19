package com.ss.android.ugc.aweme.publish.settingsmanager.items.base;

import X.AbstractC747520TDv;
import X.C0TA2;
import X.C0TA9;
import X.C0TAI;
import X.C0TDI;
import X.C431450GpA;
import X.C511600Jv9;
import X.C747000TBv;
import X.C747500TDt;
import X.C747530TDw;
import X.C769230Tzi;
import X.ViewTreeObserverOnScrollChangedListenerC763550TqY;
import Y.AObjectS156S0100000_18;
import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.publish.settingsmanager.apimanager.PageApi;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.DisplayPosition;
import com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public abstract class BasePublishSettingItem<API extends C0TA2> {
    public final PublishData LIZ;
    public final PageApi LIZIZ;
    public final C747000TBv LIZJ;
    public final C511600Jv9 LIZLLL;
    public final Lazy LJ;
    public final AbstractC747520TDv LJFF;
    public final MutableLiveData<Integer> LJI;
    public final C747530TDw LJII;
    public final C747500TDt LJIIIIZZ;
    public View LJIIIZ;
    public AObjectS156S0100000_18 LJIIJ;

    public abstract API LJIIZILJ();

    public abstract C0TA9 LJIJ();

    public C0TAI LJIJI() {
        return null;
    }

    public abstract SettingUseDataMonitor LJIJJ();

    public void LJJ(LogicComponent pageLifecycleOwner) {
        Intrinsics.checkNotNullParameter(pageLifecycleOwner, "pageLifecycleOwner");
    }

    public abstract View LJJI(LifecycleOwner lifecycleOwner, DisplayPosition displayPosition, int i);

    public final MutableLiveData<DisplayPosition> LJIJJLI() {
        return (MutableLiveData) this.LJ.getValue();
    }

    public final void LJJIFFI() {
        this.LIZLLL.LIZ.setValue(Boolean.FALSE);
    }

    public final void LJJII() {
        this.LIZLLL.LIZ.setValue(Boolean.TRUE);
    }

    public static void LJIILLIIL(View view) {
        ViewGroup viewGroup;
        ViewParent parent = view.getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
        }
    }

    public final void LJIL(LogicComponent pageLifecycleOwner) {
        Intrinsics.checkNotNullParameter(pageLifecycleOwner, "pageLifecycleOwner");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        LJJ(pageLifecycleOwner);
        final SettingUseDataMonitor settingUseDataMonitorLJIJJ = LJIJJ();
        settingUseDataMonitorLJIJJ.getClass();
        pageLifecycleOwner.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0TD7
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_CREATE) {
                    onCreate();
                } else if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                SettingUseDataMonitor settingUseDataMonitor = settingUseDataMonitorLJIJJ;
                QmiHandler.removeCallbacks2(settingUseDataMonitor.LIZ, new C0T7A(settingUseDataMonitor.LIZIZ));
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
            public final void onCreate() {
                SettingUseDataMonitor settingUseDataMonitor = settingUseDataMonitorLJIJJ;
                settingUseDataMonitor.LIZ.postDelayed(new C0T7A(settingUseDataMonitor.LIZIZ), 300L);
            }
        });
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
        C747500TDt c747500TDt = this.LJIIIIZZ;
        Long lValueOf = Long.valueOf(jElapsedRealtime2);
        if (c747500TDt.LIZ == null) {
            c747500TDt.LIZ = lValueOf;
        }
    }

    public BasePublishSettingItem(C0TDI params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = params.LIZ;
        this.LIZIZ = params.LIZIZ;
        this.LIZJ = params.LIZJ;
        this.LIZLLL = new C511600Jv9();
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS543S0200000_18(params, (C0TDI) this, 4));
        this.LJFF = params.LIZLLL;
        this.LJI = new MutableLiveData<>();
        this.LJII = new C747530TDw();
        this.LJIIIIZZ = new C747500TDt();
    }

    public final void LJIILL(C769230Tzi rootContainerProxy, LifecycleOwner containerLifecycleOwner, ViewGroup container, DisplayPosition position, int i) {
        View view;
        Intrinsics.checkNotNullParameter(rootContainerProxy, "rootContainerProxy");
        Intrinsics.checkNotNullParameter(containerLifecycleOwner, "containerLifecycleOwner");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(position, "position");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        LJIJJLI().setValue(position);
        this.LJI.setValue(Integer.valueOf(i));
        if (!this.LJII.LIZ && !this.LJII.LIZIZ) {
            View child = LJJI(containerLifecycleOwner, position, i);
            LJIILLIIL(child);
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -2);
            Intrinsics.checkNotNullParameter(child, "child");
            Context context = child.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ViewTreeObserverOnScrollChangedListenerC763550TqY viewTreeObserverOnScrollChangedListenerC763550TqY = new ViewTreeObserverOnScrollChangedListenerC763550TqY(context);
            viewTreeObserverOnScrollChangedListenerC763550TqY.addView(child, layoutParams);
            viewTreeObserverOnScrollChangedListenerC763550TqY.setRootContainerProxy(rootContainerProxy);
            viewTreeObserverOnScrollChangedListenerC763550TqY.d.observe(containerLifecycleOwner, new C431450GpA(new ALambdaS902S0100000_18(this, 82)));
            viewTreeObserverOnScrollChangedListenerC763550TqY.e.observe(containerLifecycleOwner, new C431450GpA(new ALambdaS902S0100000_18(this, 83)));
            view = viewTreeObserverOnScrollChangedListenerC763550TqY;
        } else {
            View viewLJJI = LJJI(containerLifecycleOwner, position, i);
            LJIILLIIL(viewLJJI);
            view = viewLJJI;
        }
        this.LJIIIZ = view;
        MutableLiveData<Boolean> mutableLiveData = this.LIZLLL.LIZ;
        AObjectS156S0100000_18 aObjectS156S0100000_18 = new AObjectS156S0100000_18(this, 1);
        this.LJIIJ = aObjectS156S0100000_18;
        mutableLiveData.observe(containerLifecycleOwner, aObjectS156S0100000_18);
        container.addView(this.LJIIIZ);
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
        C747500TDt c747500TDt = this.LJIIIIZZ;
        Long lValueOf = Long.valueOf(jElapsedRealtime2);
        if (c747500TDt.LIZIZ == null) {
            c747500TDt.LIZIZ = lValueOf;
        }
    }
}
