package com.ss.android.ugc.aweme.hubble.feed.component;

import X.C0ME3;
import X.C1224760hrr;
import X.C1229580hzd;
import X.C1230240i0h;
import X.C1B8J;
import X.C778010UXc;
import X.InterfaceC1231840i3H;
import X.InterfaceC534800KrT;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.aweme.hubble.feed.component.MobCardShowStatComponent;
import com.ss.android.ugc.aweme.hubble.feed.network.HubbleSearchFeedApi;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.mipush.sdk.Constants;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes20.dex */
public final class MobCardShowStatComponent extends C1B8J implements InterfaceC1231840i3H {
    public TransmitHandler b;
    public PthreadHandlerThreadV2 c;
    public final CopyOnWriteArraySet<String> d = new CopyOnWriteArraySet<>();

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
    public final void LJIL() {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = this.c;
        if (pthreadHandlerThreadV2 != null) {
            pthreadHandlerThreadV2.quitSafely();
        }
    }

    @Override // X.InterfaceC1231840i3H
    public final void LJIIIIZZ(Integer num) {
        LJIILIIL().M70(new InterfaceC534800KrT() { // from class: X.0hze
        }, IDispatcher.EventType.NONE);
    }

    public final void LJJIIJZLJL(Set set) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("gids", CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt___CollectionsKt.filterNotNull(set), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS381S0000000_23.get$arr$(224), 30, null));
        try {
            HubbleSearchFeedApi.LIZ.getClass();
            C778010UXc c778010UXcBody = C1224760hrr.LIZIZ.getMobShowStats(linkedHashMap).execute().body();
            Intrinsics.checkNotNullExpressionValue(c778010UXcBody, "body(...)");
            Integer numLIZ = c778010UXcBody.LIZ();
            if (numLIZ != null && numLIZ.intValue() == 0) {
                this.d.clear();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hub1.f.com3.MobCardShowStatComponent", "sendGidListForRemote", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("NetworkRequest failed: ");
            sb.append(e);
            C1230240i0h.LJ(StringBuilderCache.release(sb));
        }
    }

    @Override // X.C1B8J
    public final void LJIJJLI(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Looper looper;
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("mob_card_show");
        this.c = pthreadHandlerThreadV2;
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        PthreadHandlerThreadV2 pthreadHandlerThreadV22 = this.c;
        if (pthreadHandlerThreadV22 != null && (looper = pthreadHandlerThreadV22.getLooper()) != null) {
            TransmitHandler transmitHandler = new TransmitHandler(looper, new Handler.Callback() { // from class: X.0hzZ
                @Override // android.os.Handler.Callback
                public final boolean handleMessage(Message msg) {
                    try {
                        StackCarrier.replay(msg);
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        if (msg.what == 147) {
                            try {
                                if (!this.a.d.isEmpty()) {
                                    MobCardShowStatComponent mobCardShowStatComponent = this.a;
                                    mobCardShowStatComponent.LJJIIJZLJL(mobCardShowStatComponent.d);
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hub1.f.com3.MobCardShowStatComponent$onCreateView$1$1", "com_ss_android_ugc_aweme_hubble_feed_component_MobCardShowStatComponent$onCreateView$1$1_fork_by_async_handleMessage", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                        StackCarrier.restore();
                        return false;
                    } catch (Throwable th) {
                        StackCarrier.restore();
                        throw th;
                    }
                }
            });
            QmiHandler.setName2(transmitHandler, "MobCardShowStatComponent_onCreateView_mHandler");
            this.b = transmitHandler;
        }
        C0ME3 c0me3LJIILIIL = LJIILIIL();
        c0me3LJIILIIL.WE0(Reflection.getOrCreateKotlinClass(C1229580hzd.class), c0me3LJIILIIL.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS910S0100000_26(this, 219));
        TransmitHandler transmitHandler2 = this.b;
        if (transmitHandler2 != null) {
            Message messageObtain = Message.obtain();
            messageObtain.what = MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO;
            transmitHandler2.sendMessageDelayed(messageObtain, 500L);
        }
    }
}
