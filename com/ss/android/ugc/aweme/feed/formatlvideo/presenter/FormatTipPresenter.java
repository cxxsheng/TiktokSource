package com.ss.android.ugc.aweme.feed.formatlvideo.presenter;

import X.C1348700l5l;
import Y.AObjectS144S0100000_4;
import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.feed.helper.HighlightPlayHelper;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.HashSet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class FormatTipPresenter extends C1348700l5l implements ByteXGenericLifecycleObserver {
    public static final HashSet<String> x = new HashSet<>();
    public final Lazy u = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 243));
    public final TransmitHandler v;
    public final AObjectS144S0100000_4 w;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    private final void onDestroy() {
        x.clear();
        HighlightPlayHelper.LIZ();
    }

    public final boolean LJJJIL() {
        String eventType = this.g.getEventType();
        if (!Intrinsics.areEqual(eventType, "others_homepage") && !Intrinsics.areEqual(eventType, "personal_homepage")) {
            return false;
        }
        return true;
    }

    public FormatTipPresenter() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FormatTipPresenter_<init>_mHandler");
        this.v = transmitHandler;
        this.w = new AObjectS144S0100000_4(this, 42);
    }

    @Override // X.C1348700l5l
    public final void LJJJ(VideoItemParams videoItemParams) {
        if (!LJJJIL()) {
            getQuery().LJIIL();
        }
    }

    @Override // X.C1348700l5l
    public final void LJJIJLIJ(Fragment fragment) {
        ComponentActivity componentActivity;
        if (fragment == null) {
            return;
        }
        if (LJJJIL()) {
            ((FeedItemFragmentVM) this.u.getValue()).p1.observe(fragment, this.w);
        }
        Context context = getQContext().context();
        if ((context instanceof AppCompatActivity) && (componentActivity = (ComponentActivity) context) != null) {
            componentActivity.getLifecycle().addObserver(this);
        }
    }
}
