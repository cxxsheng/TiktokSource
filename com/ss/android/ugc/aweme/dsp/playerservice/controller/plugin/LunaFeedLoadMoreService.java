package com.ss.android.ugc.aweme.dsp.playerservice.controller.plugin;

import X.C18RH;
import X.C2187991AdO;
import X.C2188001AdP;
import X.C2194581Ao1;
import X.C2195731Aps;
import X.InterfaceC2194171AnM;
import X.InterfaceC2194751AoI;
import X.InterfaceC2194801AoN;
import X.InterfaceC2195061Aon;
import Y.AConsumerS133S0100000_46;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.DspScene;
import com.ss.android.ugc.aweme.dsp.playerservice.playlist.LunaDailyMixPlaylist;
import com.ss.android.ugc.aweme.player.queue.IMusicQueueListener;
import com.ss.android.ugc.aweme.player.queue.IMusicQueueListenerRegistry;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class LunaFeedLoadMoreService extends C2195731Aps implements InterfaceC2194171AnM, IMusicQueueListener {
    public final String a;
    public final int b;
    public Disposable c;

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onPlaylistChanged(InterfaceC2195061Aon interfaceC2195061Aon) {
    }

    public LunaFeedLoadMoreService() {
        String curSecUserId = AccountProxyService.userService().getCurSecUserId();
        Intrinsics.checkNotNullExpressionValue(curSecUserId, "getCurSecUserId(...)");
        this.a = curSecUserId;
        this.b = 6;
    }

    @Override // X.C2195731Aps, X.InterfaceC2199861AwX
    public final void onUnRegister() {
        super.onUnRegister();
        IMusicQueueListenerRegistry iMusicQueueListenerRegistry = (IMusicQueueListenerRegistry) getService(InterfaceC2194801AoN.class);
        if (iMusicQueueListenerRegistry != null) {
            iMusicQueueListenerRegistry.removeMusicQueueListener(this);
        }
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onPlayModeChanged(PlayMode playMode) {
        Intrinsics.checkNotNullParameter(playMode, "playMode");
    }

    @Override // X.C2195731Aps, X.InterfaceC2199861AwX
    public final void onRegister(String namespace) {
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        super.onRegister(namespace);
        IMusicQueueListenerRegistry iMusicQueueListenerRegistry = (IMusicQueueListenerRegistry) getService(InterfaceC2194801AoN.class);
        if (iMusicQueueListenerRegistry != null) {
            iMusicQueueListenerRegistry.addMusicQueueListener(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onCurrentDataSourceChanged(C2194581Ao1 c2194581Ao1, C18RH c18rh) {
        LunaDailyMixPlaylist lunaDailyMixPlaylist;
        if (c2194581Ao1 == null) {
            return;
        }
        InterfaceC2194751AoI interfaceC2194751AoI = (InterfaceC2194751AoI) getService(InterfaceC2194801AoN.class);
        InterfaceC2195061Aon interfaceC2195061AonLJIILIIL = null;
        if (interfaceC2194751AoI != null) {
            interfaceC2195061AonLJIILIIL = interfaceC2194751AoI.LJIILIIL();
        }
        if ((interfaceC2195061AonLJIILIIL instanceof LunaDailyMixPlaylist) && (lunaDailyMixPlaylist = (LunaDailyMixPlaylist) interfaceC2195061AonLJIILIIL) != null && lunaDailyMixPlaylist.LJIILJJIL(c2194581Ao1)) {
            Disposable disposable = this.c;
            if (disposable != null && !disposable.isDisposed()) {
                return;
            }
            LunaDailyMixPlaylist.LunaRecommendDataLoader lunaRecommendDataLoader = lunaDailyMixPlaylist.LJIJJ;
            C2187991AdO c2187991AdO = new C2187991AdO();
            c2187991AdO.LIZ = this.b;
            c2187991AdO.LIZIZ = DspScene.FULL_SONG;
            c2187991AdO.LIZLLL = this.a;
            c2187991AdO.LJI = true;
            this.c = lunaRecommendDataLoader.LIZJ(new C2188001AdP(c2187991AdO)).subscribe(new AConsumerS133S0100000_46((Function1) AFLambdaS405S0000000_46.get$arr$(122), 44), new AConsumerS133S0100000_46((Function1) AFLambdaS383S0000000_25.get$arr$(309), 44));
        }
    }
}
