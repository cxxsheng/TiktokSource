package com.bytedance.android.livesdk.player.xlive;

import X.C0ZP4;
import X.C0ZP5;
import X.C0ZP6;
import X.C0ZZ2;
import X.C903750ZQs;
import X.InterfaceC943840aYl;
import android.content.Context;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IPlayerLogger;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.android.livesdkapi.roomplayer.PlayerClientType;
import com.bytedance.android.livesdkapi.xlive.XLivePlayerViewConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class XLivePlayerView implements InterfaceC943840aYl {
    public final Context LIZ;
    public final XLivePlayerViewConfig LIZIZ;
    public LivePlayerView LIZJ;

    @Override // X.InterfaceC943840aYl
    public final void LIZJ(String type, Map<String, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.InterfaceC943840aYl
    public final LivePlayerView LIZ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC943840aYl
    public final XLivePlayerViewConfig config() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC943840aYl
    public final void LJII() {
        LJIIIZ("onPropsUpdated");
    }

    @Override // X.InterfaceC943840aYl
    public final void destroy() {
        LJIIIZ("destroy");
    }

    @Override // X.InterfaceC943840aYl
    public final void onAttach() {
        LJIIIZ("onAttach");
    }

    @Override // X.InterfaceC943840aYl
    public final void onDetach() {
        LJIIIZ("onDetach");
    }

    @Override // X.InterfaceC943840aYl
    public final void stop() {
        LivePlayerView livePlayerView = this.LIZJ;
        if (livePlayerView != null) {
            livePlayerView.stop();
        }
    }

    @Override // X.InterfaceC943840aYl
    public final ILivePlayerClient LIZLLL() {
        LivePlayerView livePlayerView = this.LIZJ;
        if (livePlayerView != null) {
            return livePlayerView.getClient();
        }
        return null;
    }

    @Override // X.InterfaceC943840aYl
    public final void pause() {
        ILivePlayerClient client;
        LJIIIZ("pause()");
        LivePlayerView livePlayerView = this.LIZJ;
        if (livePlayerView != null && (client = livePlayerView.getClient()) != null) {
            client.pause();
        }
    }

    @Override // X.InterfaceC943840aYl
    public final LivePlayerView LJI() {
        Integer numValueOf;
        C0ZP5 c0zp5 = C0ZP4.LIZ;
        C0ZP5 c0zp5LIZ = C0ZP6.LIZ(this.LIZIZ.LIZJ);
        XLivePlayerViewConfig xLivePlayerViewConfig = this.LIZIZ;
        C903750ZQs c903750ZQs = new C903750ZQs(c0zp5LIZ, xLivePlayerViewConfig.LIZ, PlayerClientType.NORMAL, xLivePlayerViewConfig.LIZLLL, xLivePlayerViewConfig.LJ, false, null, false, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
        c903750ZQs.LJIIL = true;
        c903750ZQs.LJIILIIL = false;
        LivePlayerView livePlayerView = new LivePlayerView(this.LIZ, c903750ZQs);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(livePlayerView, new FrameLayout.LayoutParams(-1, -1));
        livePlayerView.setScaleType(this.LIZIZ.LJII);
        this.LIZJ = livePlayerView;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createPlayerView ");
        LivePlayerView livePlayerView2 = this.LIZJ;
        if (livePlayerView2 != null) {
            numValueOf = Integer.valueOf(livePlayerView2.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        LJIIIZ(StringBuilderCache.release(sb));
        return livePlayerView;
    }

    @Override // X.InterfaceC943840aYl
    public final void play() {
        ILivePlayerClient client;
        ILivePlayerClient client2;
        LiveRequest.Builder builder = new LiveRequest.Builder();
        builder.mute(this.LIZIZ.LJIIIIZZ);
        builder.streamData(this.LIZIZ.LJFF);
        builder.LIZIZ(this.LIZIZ.LJIIIZ);
        builder.LIZ(this.LIZIZ.LJIIJ);
        LiveRequest liveRequestBuild = builder.build();
        LivePlayerView livePlayerView = this.LIZJ;
        if (livePlayerView != null && (client2 = livePlayerView.getClient()) != null) {
            client2.stream(liveRequestBuild, new ALambdaS906S0100000_22(this, 255));
        }
        LivePlayerView livePlayerView2 = this.LIZJ;
        if (livePlayerView2 != null && (client = livePlayerView2.getClient()) != null) {
            client.updateBizDomain(this.LIZIZ.LIZIZ);
        }
    }

    @Override // X.InterfaceC943840aYl
    public final void LJIIIIZZ(Function1<? super LifecycleOwner, Unit> function1) {
        LJIIIZ("resumePlay()");
        LivePlayerView livePlayerView = this.LIZJ;
        if (livePlayerView != null) {
            livePlayerView.resumePlay(function1);
        }
    }

    public XLivePlayerView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = new XLivePlayerViewConfig();
    }

    @Override // X.InterfaceC943840aYl
    public final void LIZIZ(String itemKey) {
        Intrinsics.checkNotNullParameter(itemKey, "itemKey");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onListCellDisAppear itemKey:");
        sb.append(itemKey);
        sb.append(' ');
        LJIIIZ(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC943840aYl
    public final void LJ(String itemKey) {
        Intrinsics.checkNotNullParameter(itemKey, "itemKey");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onListCellAppear itemKey:");
        sb.append(itemKey);
        sb.append(' ');
        LJIIIZ(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC943840aYl
    public final void LJFF(String itemKey) {
        Intrinsics.checkNotNullParameter(itemKey, "itemKey");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onListCellPrepareForReuse itemKey:");
        sb.append(itemKey);
        sb.append(' ');
        LJIIIZ(StringBuilderCache.release(sb));
    }

    public final void LJIIIZ(String msg) {
        ILivePlayerClient client;
        IPlayerLogger iPlayerLoggerLogger;
        Intrinsics.checkNotNullParameter(msg, "msg");
        LivePlayerView livePlayerView = this.LIZJ;
        if (livePlayerView != null && (client = livePlayerView.getClient()) != null && (iPlayerLoggerLogger = client.logger()) != null) {
            iPlayerLoggerLogger.logPlayerClient(msg, null, true, "");
        } else {
            C0ZZ2.LIZIZ("ttlive_player_x_live");
        }
    }
}
