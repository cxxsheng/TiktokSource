package com.bytedance.android.livesdk.player.monitor;

import X.C905720ZYh;
import X.C905790ZYo;
import X.C907150Zba;
import X.C907160Zbb;
import X.InterfaceC907220Zbh;
import X.RunnableC907140ZbZ;
import Y.AObjectS160S0100000_22;
import android.os.Handler;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.player.LivePlayerClient;
import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdk.player.monitor.BackGroundStreamCheckMonitor;
import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes16.dex */
public final class BackGroundStreamCheckMonitor implements InterfaceC907220Zbh {
    public final WeakReference<LivePlayerClient> a;
    public final C907160Zbb b;
    public final Lazy c;
    public boolean d;
    public boolean e;
    public int f;
    public boolean g;
    public final List<String> h;
    public final List<String> i;
    public boolean j;
    public final RunnableC907140ZbZ k;
    public final AObjectS160S0100000_22 l;

    /* renamed from: m, reason: collision with root package name */
    public final AObjectS160S0100000_22 f6898m;
    public final AObjectS160S0100000_22 n;
    public final C907150Zba o;

    public final void LIZIZ() {
        ILivePlayerHostService iLivePlayerHostServiceHostService = LivePlayerService.INSTANCE.hostService();
        if (iLivePlayerHostServiceHostService != null) {
            iLivePlayerHostServiceHostService.isLocalTest();
        }
    }

    public final void LIZ() {
        IRoomEventHub eventHub;
        LivePlayerClient livePlayerClient = this.a.get();
        if (livePlayerClient != null && (eventHub = livePlayerClient.getEventHub()) != null) {
            ProcessLifecycleOwner.Companion.get().getLifecycle().addObserver(this.o);
            eventHub.getPlaying().observeForever(this.l);
            eventHub.getStopped().observeForever(this.f6898m);
            eventHub.getReleased().observeForever(this.n);
            this.j = false;
        }
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.0Zba] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0ZbZ] */
    public BackGroundStreamCheckMonitor(WeakReference<LivePlayerClient> client) {
        Intrinsics.checkNotNullParameter(client, "client");
        this.a = client;
        C907160Zbb c907160Zbb = (C907160Zbb) LivePlayerService.INSTANCE.getConfig(C907160Zbb.class);
        this.b = c907160Zbb;
        this.c = LazyKt__LazyJVMKt.lazy((BackGroundStreamCheckMonitor$checkHandler$2) new Function0<Handler>() { // from class: com.bytedance.android.livesdk.player.monitor.BackGroundStreamCheckMonitor$checkHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "BackGroundStreamCheckMonitor$checkHandler$2_invoke");
                return transmitHandler;
            }
        });
        this.h = StringsKt__StringsKt.split$default((CharSequence) c907160Zbb.LJIIIIZZ(), new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
        this.i = StringsKt__StringsKt.split$default((CharSequence) c907160Zbb.LJIIJJI(), new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
        this.j = true;
        this.k = new Runnable() { // from class: X.0ZbZ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String strLIZ;
                C903530ZPw c903530ZPwContext;
                C0ZP4 c0zp4;
                LivePlayerClient livePlayerClient = this.a.a.get();
                if (livePlayerClient != null) {
                    BackGroundStreamCheckMonitor backGroundStreamCheckMonitor = this.a;
                    LivePlayerClient livePlayerClient2 = backGroundStreamCheckMonitor.a.get();
                    if (livePlayerClient2 == null || (c903530ZPwContext = livePlayerClient2.context()) == null || (c0zp4 = c903530ZPwContext.LIZJ) == null || (strLIZ = c0zp4.LIZ()) == null) {
                        strLIZ = "";
                    }
                    if (livePlayerClient.isPlaying() && backGroundStreamCheckMonitor.d && strLIZ.length() > 0 && StringsKt__StringsKt.contains$default((CharSequence) backGroundStreamCheckMonitor.b.LIZIZ(), (CharSequence) strLIZ, false, 2, (Object) null)) {
                        livePlayerClient.release();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append('[');
                        sb.append(strLIZ);
                        sb.append("]background check, release player");
                        StringBuilderCache.release(sb);
                        backGroundStreamCheckMonitor.LIZIZ();
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put(Scene.SCENE_SERVICE, "background_check");
                        backGroundStreamCheckMonitor.LIZJ("ttliveplayer_livesdk_live_background_check_process", linkedHashMap);
                        return;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append('[');
                    sb2.append(strLIZ);
                    sb2.append("]not background check");
                    StringBuilderCache.release(sb2);
                    backGroundStreamCheckMonitor.LIZIZ();
                }
            }
        };
        this.l = new AObjectS160S0100000_22(this, 134);
        this.f6898m = new AObjectS160S0100000_22(this, 136);
        this.n = new AObjectS160S0100000_22(this, 135);
        this.o = new ByteXGenericLifecycleObserver() { // from class: X.0Zba
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_START) {
                    onAppForeground();
                } else if (event == Lifecycle.Event.ON_STOP) {
                    onAppBackground();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_START)
            public final void onAppForeground() {
                BackGroundStreamCheckMonitor backGroundStreamCheckMonitor = this.a;
                backGroundStreamCheckMonitor.d = false;
                QmiHandler.removeCallbacks2((Handler) backGroundStreamCheckMonitor.c.getValue(), this.a.k);
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
            public final void onAppBackground() {
                IRoomEventHub eventHub;
                MutableLiveData<Boolean> startPullStream;
                BackGroundStreamCheckMonitor backGroundStreamCheckMonitor = this.a;
                backGroundStreamCheckMonitor.d = true;
                LivePlayerClient livePlayerClient = backGroundStreamCheckMonitor.a.get();
                if (livePlayerClient != null && (eventHub = livePlayerClient.getEventHub()) != null && (startPullStream = eventHub.getStartPullStream()) != null && Intrinsics.areEqual(startPullStream.getValue(), Boolean.TRUE)) {
                    Handler handler = (Handler) this.a.c.getValue();
                    BackGroundStreamCheckMonitor backGroundStreamCheckMonitor2 = this.a;
                    handler.postDelayed(backGroundStreamCheckMonitor2.k, backGroundStreamCheckMonitor2.b.LIZ());
                }
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00ae  */
    @Override // X.InterfaceC907220Zbh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(long r16) {
        /*
            Method dump skipped, instructions count: 442
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.player.monitor.BackGroundStreamCheckMonitor.LIZLLL(long):void");
    }

    public final void LIZJ(String str, Map<String, String> map) {
        C905720ZYh livePlayerLogger$live_player_impl_release;
        C905790ZYo c905790ZYo;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LivePlayerClient livePlayerClient = this.a.get();
        if (livePlayerClient != null && (livePlayerLogger$live_player_impl_release = livePlayerClient.getLivePlayerLogger$live_player_impl_release()) != null && (c905790ZYo = livePlayerLogger$live_player_impl_release.LJFF) != null) {
            linkedHashMap.putAll(c905790ZYo.LJII());
            linkedHashMap.putAll(c905790ZYo.LIZ());
        }
        linkedHashMap.putAll(map);
        ILivePlayerHostService iLivePlayerHostServiceHostService = LivePlayerService.INSTANCE.hostService();
        if (iLivePlayerHostServiceHostService != null) {
            iLivePlayerHostServiceHostService.teaLog("ttliveplayer_livesdk_live_background_check_process", linkedHashMap);
        }
    }
}
