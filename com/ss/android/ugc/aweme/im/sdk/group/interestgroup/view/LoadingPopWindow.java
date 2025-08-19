package com.ss.android.ugc.aweme.im.sdk.group.interestgroup.view;

import X.C1261570ipE;
import X.C398500Fd7;
import X.C851540XLx;
import android.app.Activity;
import android.view.View;
import android.widget.PopupWindow;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;

/* loaded from: classes14.dex */
public final class LoadingPopWindow extends PopupWindow implements ByteXGenericLifecycleObserver {
    public static final Lazy<WeakHashMap<Activity, LoadingPopWindow>> c = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(461));
    public final FragmentActivity a;
    public final View b;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        C398500Fd7.LIZ(this.a);
    }

    @Override // android.widget.PopupWindow
    public final void dismiss() {
        DmtStatusView dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.k___res_0x7f0a4cdc);
        if (dmtStatusView != null) {
            dmtStatusView.reset(false);
        }
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            super.dismiss();
            return;
        }
        if (C1261570ipE.LIZIZ()) {
            C851540XLx.LIZ(this);
        }
        super.dismiss();
    }

    public LoadingPopWindow(FragmentActivity fragmentActivity, View view) {
        super(view, -1, -1);
        this.a = fragmentActivity;
        this.b = view;
        fragmentActivity.getLifecycle().addObserver(this);
        DmtStatusView dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.k___res_0x7f0a4cdc);
        if (dmtStatusView != null) {
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(view.getContext());
            builderCreateDefaultBuilder.useDefaultLoadingView();
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        }
        DmtStatusView dmtStatusView2 = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.k___res_0x7f0a4cdc);
        if (dmtStatusView2 != null) {
            dmtStatusView2.reset(false);
        }
        DmtStatusView dmtStatusView3 = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.k___res_0x7f0a4cdc);
        if (dmtStatusView3 != null) {
            dmtStatusView3.showLoading();
        }
        setClippingEnabled(false);
    }
}
