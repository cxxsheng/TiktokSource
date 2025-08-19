package com.ss.android.ugc.aweme.ml.video.channel.newarch.component;

import X.C1292660jdN;
import X.C14GQ;
import X.C1B63;
import X.C1B8J;
import X.C2203401B5j;
import X.InterfaceC1231840i3H;
import Y.ASListenerS0S1000000_46;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.page.InitStyle;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.layout.MLChannelLayoutConfig;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS398S0000000_40;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes36.dex */
public final class MobComponent extends C1B8J implements InterfaceC1231840i3H {
    public final TransmitHandler b;

    @Override // X.InterfaceC1231840i3H
    public final void LJIIJ(Integer num) {
    }

    @Override // X.InterfaceC1231840i3H
    public final void handlePageResume(boolean z) {
    }

    @Override // X.InterfaceC1231840i3H
    public final void handlePageStop(boolean z) {
    }

    @Override // X.C1B8J
    public final void onDestroy() {
        if (EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.unregister(this);
        }
    }

    public MobComponent() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MobComponent_<init>_handler");
        this.b = transmitHandler;
    }

    @Override // X.InterfaceC1231840i3H
    public final void LJIIIIZZ(Integer num) {
        C2203401B5j.LJFF();
    }

    @Subscribe
    public final void onRefreshStartEvent(C14GQ event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ && C1292660jdN.LIZ()) {
            C2203401B5j.LJIILIIL(0);
        }
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(view, "view");
        if (!EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.register(this);
        }
        C1B63 c1b63 = LJIILIIL().getViewContext().LIZ;
        if (c1b63 != null && (recyclerView = c1b63.getRecyclerView()) != null) {
            recyclerView.addOnScrollListener(new ASListenerS0S1000000_46(0));
        }
        LJIILIIL().y31().LJII(AFLambdaS398S0000000_40.get$arr$(85));
        this.b.post(new Runnable(this) { // from class: X.036C
            public CallbackRunnable _d_p;

            /* JADX WARN: Type inference failed for: r0v1, types: [T, kotlin.Unit] */
            @Override // java.lang.Runnable
            public final void run() {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = Unit.INSTANCE;
                }
                callScope.getCallResult();
            }
        });
        InitStyle style = (InitStyle) MLChannelLayoutConfig.LJFF.getValue();
        Intrinsics.checkNotNullParameter(style, "style");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("style", style.ordinal());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mediumvideo_init_style", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLChannelCardMobKt", "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLChannelCardMobKt", "mobInitStyle", "(Lcom/ss/android/ugc/aweme/c2page/common/newarchitecture/config/page/InitStyle;)V", ProfileManager.VERSION);
    }
}
