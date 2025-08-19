package com.ss.android.ugc.aweme.o.oplayer.client.live;

import X.C0ZP5;
import X.C1029150cmM;
import X.C2362191HSc;
import X.C878700YSj;
import X.C941480aUx;
import X.C941500aUz;
import X.C942170aW4;
import X.C942180aW5;
import X.C942200aW7;
import X.InterfaceC669630Q8g;
import X.InterfaceC909370ZfA;
import X.InterfaceC941490aUy;
import X.InterfaceC942190aW6;
import android.content.Context;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.replay.IReplayPlayerHelper;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.o.common.logger.DPlayerLogger;
import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import com.ss.android.ugc.aweme.o.oplayer.config.RenderType;
import com.ss.android.ugc.aweme.o.oplayer.internal.DBaseViewAbility;
import com.xiaomi.camera.sdk.BuildConfig;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS495S0200000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class DLiveAbility extends DBaseViewAbility<FrameLayout> implements InterfaceC909370ZfA {
    public InterfaceC941490aUy g;
    public IReplayPlayerHelper h;
    public final C942180aW5 i;
    public C942200aW7 j;

    @Override // X.InterfaceC909370ZfA
    public final InterfaceC669630Q8g LJJIIJZLJL() {
        InterfaceC941490aUy interfaceC941490aUy = this.g;
        if (interfaceC941490aUy != null) {
            return interfaceC941490aUy.LJJIIJZLJL();
        }
        return null;
    }

    @Override // X.InterfaceC909370ZfA
    public final C2362191HSc LJLLLLLL() {
        IReplayPlayerHelper iReplayPlayerHelper = this.h;
        if (iReplayPlayerHelper != null) {
            return iReplayPlayerHelper.getVideoSnapshotInfo();
        }
        return null;
    }

    @Override // X.InterfaceC909370ZfA
    public final LivePlayerView getPlayerView() {
        InterfaceC941490aUy interfaceC941490aUy = this.g;
        if (interfaceC941490aUy != null) {
            return interfaceC941490aUy.getPlayerView();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.o.oplayer.internal.DBaseViewAbility, X.AbstractC1685710trK, X.InterfaceC1685690trI
    public final void LJJLJLI() {
        super.LJJLJLI();
        LJJIIZ();
        this.i.b.clear();
        this.j = null;
    }

    @Override // X.InterfaceC909370ZfA
    public final void LLILL() {
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DPlayerLogger.LJIIIIZZ(this.a, "DLiveAbility", "pauseReplay", null, null, 56);
        IReplayPlayerHelper iReplayPlayerHelper = this.h;
        if (iReplayPlayerHelper != null) {
            iReplayPlayerHelper.pause();
        }
    }

    @Override // X.InterfaceC909370ZfA
    public final ILivePlayerClient getLivePlayClient() {
        LivePlayerView playerView;
        InterfaceC941490aUy interfaceC941490aUy = this.g;
        if (interfaceC941490aUy != null && (playerView = interfaceC941490aUy.getPlayerView()) != null) {
            return playerView.getClient();
        }
        return null;
    }

    @Override // X.InterfaceC909370ZfA
    public final void stopLive() {
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DPlayerLogger.LJIIIIZZ(this.a, "DLiveAbility", "stopLive", "stopLive", null, 48);
        InterfaceC941490aUy interfaceC941490aUy = this.g;
        if (interfaceC941490aUy != null) {
            interfaceC941490aUy.stop();
        }
    }

    @Override // com.ss.android.ugc.aweme.o.oplayer.internal.DBaseViewAbility, X.AbstractC1685710trK, X.InterfaceC1685690trI
    public final void LJJIIZ() {
        IReplayPlayerHelper iReplayPlayerHelper;
        super.LJJIIZ();
        V v = this.f;
        if (v != 0 && v.getContext() != null && this.j != null && (iReplayPlayerHelper = this.h) != null) {
            V v2 = this.f;
            Intrinsics.checkNotNull(v2);
            Context context = v2.getContext();
            Intrinsics.checkNotNull(context);
            C942200aW7 c942200aW7 = this.j;
            Intrinsics.checkNotNull(c942200aW7);
            iReplayPlayerHelper.LLIIIZ(context, c942200aW7);
        }
        InterfaceC941490aUy interfaceC941490aUy = this.g;
        if (interfaceC941490aUy != null) {
            interfaceC941490aUy.destroy();
        }
        IReplayPlayerHelper iReplayPlayerHelper2 = this.h;
        if (iReplayPlayerHelper2 != null) {
            iReplayPlayerHelper2.release();
        }
        this.g = null;
        this.h = null;
    }

    @Override // X.InterfaceC909370ZfA
    public final void LJJIZ() {
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DClientConfig dClientConfig = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loop = ");
        sb.append(true);
        DPlayerLogger.LJIIIIZZ(dClientConfig, "DLiveAbility", "setReplayLoop", StringBuilderCache.release(sb), null, 48);
        IReplayPlayerHelper iReplayPlayerHelper = this.h;
        if (iReplayPlayerHelper != null) {
            iReplayPlayerHelper.setLoop(true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DLiveAbility(DClientConfig clientConfig) {
        super(clientConfig);
        Intrinsics.checkNotNullParameter(clientConfig, "clientConfig");
        this.i = new C942180aW5(clientConfig);
    }

    @Override // X.InterfaceC909370ZfA
    public final void LJJIJIIJIL(C941480aUx request) {
        Intrinsics.checkNotNullParameter(request, "request");
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DClientConfig dClientConfig = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request=");
        sb.append(request.LIZ);
        DPlayerLogger.LJIIIIZZ(dClientConfig, "DLiveAbility", "playLive", StringBuilderCache.release(sb), null, 48);
        LJLJJI(new ALambdaS495S0200000_22(this, request, BuildConfig.VERSION_CODE));
    }

    @Override // X.InterfaceC909370ZfA
    public final void LJJIJLIJ(boolean z) {
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DClientConfig dClientConfig = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mute = ");
        sb.append(z);
        DPlayerLogger.LJIIIIZZ(dClientConfig, "DLiveAbility", "setLiveMute", StringBuilderCache.release(sb), null, 48);
        InterfaceC941490aUy interfaceC941490aUy = this.g;
        if (interfaceC941490aUy != null) {
            interfaceC941490aUy.setMute(z);
        }
    }

    @Override // X.InterfaceC909370ZfA
    public final void LJJJJI(InterfaceC942190aW6 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DClientConfig dClientConfig = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("listener=");
        sb.append(C878700YSj.LIZIZ(listener.getClass()));
        DPlayerLogger.LJIIIIZZ(dClientConfig, "DLiveAbility", "addLiveListener", StringBuilderCache.release(sb), null, 48);
        C942180aW5 c942180aW5 = this.i;
        c942180aW5.getClass();
        if (!c942180aW5.b.contains(listener)) {
            c942180aW5.b.add(listener);
        }
    }

    @Override // X.InterfaceC909370ZfA
    public final void LJJJLIIL(boolean z) {
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DClientConfig dClientConfig = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mute = ");
        sb.append(z);
        DPlayerLogger.LJIIIIZZ(dClientConfig, "DLiveAbility", "setReplayMute", StringBuilderCache.release(sb), null, 48);
        IReplayPlayerHelper iReplayPlayerHelper = this.h;
        if (iReplayPlayerHelper != null) {
            iReplayPlayerHelper.setMute(z);
        }
    }

    @Override // X.InterfaceC909370ZfA
    public final void LJJLIIIJJI(C942170aW4 request) {
        Intrinsics.checkNotNullParameter(request, "request");
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DClientConfig dClientConfig = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request = ");
        sb.append(request.LIZ);
        DPlayerLogger.LJIIIIZZ(dClientConfig, "DLiveAbility", "playReplay", StringBuilderCache.release(sb), null, 48);
        LJLJJI(new ALambdaS495S0200000_22(this, request, 122));
    }

    @Override // X.InterfaceC909370ZfA
    public final void LJJLIIIJLJLI(InterfaceC942190aW6 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DClientConfig dClientConfig = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("listener=");
        sb.append(C878700YSj.LIZIZ(listener.getClass()));
        DPlayerLogger.LJIIIIZZ(dClientConfig, "DLiveAbility", "addLiveListener", StringBuilderCache.release(sb), null, 48);
        C942180aW5 c942180aW5 = this.i;
        c942180aW5.getClass();
        c942180aW5.b.remove(listener);
    }

    @Override // X.InterfaceC909370ZfA
    public final void LJLJLJ(boolean z) {
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DClientConfig dClientConfig = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enable = ");
        sb.append(z);
        DPlayerLogger.LJIIIIZZ(dClientConfig, "DLiveAbility", "setReplayReleaseEnable", StringBuilderCache.release(sb), null, 48);
        IReplayPlayerHelper iReplayPlayerHelper = this.h;
        if (iReplayPlayerHelper != null) {
            iReplayPlayerHelper.setReleaseEnable(z);
        }
    }

    @Override // X.InterfaceC909370ZfA
    public final void LJJJI(RenderType type) {
        LivePlayerView playerView;
        Intrinsics.checkNotNullParameter(type, "type");
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DClientConfig dClientConfig = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("type=");
        sb.append(type);
        DPlayerLogger.LJIIIIZZ(dClientConfig, "DLiveAbility", "changeLiveRenderType", StringBuilderCache.release(sb), null, 48);
        InterfaceC941490aUy interfaceC941490aUy = this.g;
        if (interfaceC941490aUy != null && (playerView = interfaceC941490aUy.getPlayerView()) != null) {
            int i = C941500aUz.LIZ[type.ordinal()];
            int i2 = 1;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    i2 = 2;
                }
            } else {
                i2 = 0;
            }
            playerView.setScaleType(i2);
        }
    }

    public final void LLJJ(LifecycleOwner lifecycleOwner) {
        LivePlayerView playerView;
        ILivePlayerClient client;
        IRoomEventHub eventHub;
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DClientConfig dClientConfig = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("owner = ");
        sb.append(lifecycleOwner);
        DPlayerLogger.LJIIIIZZ(dClientConfig, "DLiveAbility", "registerPlayerEvent", StringBuilderCache.release(sb), null, 48);
        InterfaceC941490aUy interfaceC941490aUy = this.g;
        if (interfaceC941490aUy != null && (playerView = interfaceC941490aUy.getPlayerView()) != null && (client = playerView.getClient()) != null && (eventHub = client.getEventHub()) != null) {
            eventHub.getFirstFrame().observe(lifecycleOwner, new C1029150cmM(new ALambdaS906S0100000_22(this, 637)));
            eventHub.getVideoSizeChanged().observe(lifecycleOwner, new C1029150cmM(new ALambdaS906S0100000_22(this, 638)));
            eventHub.getPlayComplete().observe(lifecycleOwner, new C1029150cmM(new ALambdaS906S0100000_22(this, 639)));
            eventHub.getPlayerMediaError().observe(lifecycleOwner, new C1029150cmM(new ALambdaS906S0100000_22(this, 640)));
            eventHub.getPlayResume().observe(lifecycleOwner, new C1029150cmM(new ALambdaS906S0100000_22(this, 641)));
            eventHub.getPlaying().observe(lifecycleOwner, new C1029150cmM(new ALambdaS906S0100000_22(this, 642)));
            eventHub.getStopped().observe(lifecycleOwner, new C1029150cmM(new ALambdaS906S0100000_22(this, 643)));
            eventHub.getLiveEnd().observe(lifecycleOwner, new C1029150cmM(new ALambdaS906S0100000_22(this, 644)));
            eventHub.getStallStart().observe(lifecycleOwner, new C1029150cmM(new ALambdaS906S0100000_22(this, 645)));
            eventHub.getSeiUpdate().observe(lifecycleOwner, new C1029150cmM(new ALambdaS906S0100000_22(this, 636)));
        }
    }

    @Override // X.InterfaceC909370ZfA
    public final void LLILIL(final boolean z, final C0ZP5 scene, final Room room) {
        final String str = "paid_live_refresh_stream";
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(room, "room");
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DClientConfig dClientConfig = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scene = ");
        sb.append(scene.LIZJ);
        sb.append(", room=");
        sb.append(room.getId());
        sb.append(", reason = ");
        sb.append("paid_live_refresh_stream");
        sb.append(", isMute = ");
        sb.append(z);
        DPlayerLogger.LJIIIIZZ(dClientConfig, "DLiveAbility", "changeStreamUrl", StringBuilderCache.release(sb), null, 48);
        LJLJJI(new Function1<FrameLayout, Unit>() { // from class: com.ss.android.ugc.aweme.o.oplayer.client.live.DLiveAbility$changeStreamUrl$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(FrameLayout frameLayout) {
                FrameLayout v = frameLayout;
                Intrinsics.checkNotNullParameter(v, "v");
                DLiveAbility dLiveAbility = this.this$0;
                InterfaceC941490aUy interfaceC941490aUy = dLiveAbility.g;
                if (interfaceC941490aUy != null) {
                    interfaceC941490aUy.LJJIIZ(z, scene, room, v, str, new ALambdaS906S0100000_22(dLiveAbility, 633));
                }
                return Unit.INSTANCE;
            }
        });
    }
}
