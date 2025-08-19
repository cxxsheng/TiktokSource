package com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.player;

import X.C1165704aS;
import X.C1312000k8Z;
import X.C1665120tK7;
import X.InterfaceC1310080k5T;
import X.InterfaceC1662920tGZ;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS158S1100000_33;
import kotlin.jvm.internal.ALambdaS160S1200000_33;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class MusicPlaySharedPresenter extends MusicPlayPresenter {
    public int A;
    public boolean B;
    public Disposable C;
    public final IPlayerManager x;
    public final InterfaceC1662920tGZ y;
    public boolean z;

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.player.MusicPlayPresenter
    public final void LJJJLZIJ() {
        this.x.LJFF();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.player.MusicPlayPresenter
    public final void LJJLIIIIJ() {
        this.x.startSamplePlayProgress();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.player.MusicPlayPresenter
    public final void LJJLIIIJ() {
        this.x.stopSamplePlayProgress();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.player.MusicPlayPresenter
    public final void LJJJLL() {
        String aid;
        InterfaceC1310080k5T legacy;
        SimVideoUrlModel simVideoUrlModel;
        ISimPlayer iSimPlayerLLIIJLIL = this.x.LLIIJLIL();
        if (iSimPlayerLLIIJLIL == null || (legacy = iSimPlayerLLIIJLIL.getLegacy()) == null || (simVideoUrlModel = ((C1312000k8Z) legacy).LIZ.LIZLLL) == null || (aid = simVideoUrlModel.getSourceId()) == null) {
            aid = LJJJI().getAid();
        }
        this.p = aid;
        if (LJJIZ().LJ) {
            boolean zIsPlaying = this.x.isPlaying();
            this.u = zIsPlaying;
            if (zIsPlaying) {
                this.y.LIZJ(this.p);
                onResumePlay(this.p);
            }
            this.x.setOnUIPlayListener(this);
        } else {
            this.x.LJIIIZ();
        }
        LJJJJI().h.LIZLLL(getOwner(), new C1165704aS(new ALambdaS917S0100000_33(this, 67)));
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.player.MusicPlayPresenter
    public final void LJJLIIIJILLIZJL(float f) {
        this.x.LJIIJJI(f, f);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.player.MusicPlayPresenter
    public final void LJJJJZ(String trigger) {
        Integer num;
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        this.A = (int) this.x.getCurrentPosition();
        Disposable disposable = this.C;
        if (disposable != null) {
            disposable.dispose();
            this.C = null;
        }
        if (!this.z) {
            this.x.LJIIIZ();
            return;
        }
        onPausePlay(this.p);
        String playerKey = LJJIJL().getPlayerKey();
        C1665120tK7 c1665120tK7 = C1665120tK7.LIZ;
        if (c1665120tK7.LJJLL(playerKey) == 0 && playerKey != null && (num = C1665120tK7.LJ.get(playerKey)) != null && num.intValue() == 0) {
            this.x.LJIIIZ();
        } else {
            this.y.LIZ(System.currentTimeMillis(), this.p);
        }
        this.x.setOnUIPlayListener(c1665120tK7.LJJLIL(playerKey));
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.player.MusicPlayPresenter
    public final void LJJJJZI(String trigger) {
        VideoUrlModel playAddr;
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        Aweme awemeLJJJI = LJJJI();
        String eventType = LJJIJL().getEventType();
        Video video = null;
        if (this.x.LJIL(this) && this.x.isPrepared()) {
            Video video2 = awemeLJJJI.getVideo();
            if (video2 != null) {
                video2.setSourceId(this.p);
                if (StringExtKt.isNotNullOrEmpty(this.q) && (playAddr = video2.getPlayAddr()) != null) {
                    playAddr.setUrlKey(this.q);
                }
                video = video2;
            }
            ALambdaS160S1200000_33 aLambdaS160S1200000_33 = new ALambdaS160S1200000_33(this, video, eventType, 0);
            if (this.B) {
                aLambdaS160S1200000_33.invoke();
                return;
            }
            Observable<Long> observableObserveOn = Observable.timer(150L, TimeUnit.MICROSECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
            Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
            this.C = CommonUtilsKt.LJIIIIZZ(observableObserveOn, new ALambdaS885S0100000_1(aLambdaS160S1200000_33, (Function0<Unit>) 31));
            return;
        }
        this.x.setOnUIPlayListener(this);
        this.x.setSurface(null);
        this.x.LJLJLLL(LJJJJLL(awemeLJJJI, new ALambdaS158S1100000_33(eventType, this, 0)));
        this.B = true;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.player.MusicPlayPresenter, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
        if (this.B) {
            onResumePlay(str);
        } else {
            super.onRenderFirstFrame(str, playerFirstFrameEvent);
        }
    }

    public MusicPlaySharedPresenter(IPlayerManager playerManager, InterfaceC1662920tGZ pageSharedBridge) {
        Intrinsics.checkNotNullParameter(playerManager, "playerManager");
        Intrinsics.checkNotNullParameter(pageSharedBridge, "pageSharedBridge");
        this.x = playerManager;
        this.y = pageSharedBridge;
    }
}
