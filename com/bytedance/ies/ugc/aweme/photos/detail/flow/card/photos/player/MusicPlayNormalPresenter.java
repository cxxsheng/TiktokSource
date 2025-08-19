package com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.player;

import X.C1013860cNh;
import X.C1656570t6K;
import X.C1665120tK7;
import X.RunnableC1677960tep;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.photos.ab.PhotosFlowPageOpenOpt3AB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import com.xiaomi.camera.sdk.BuildConfig;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class MusicPlayNormalPresenter extends MusicPlayPresenter {
    public final Lazy x = CommonUtilsKt.LJJIIZ(AFLambdaS323S0000000_25.get$arr$(BuildConfig.VERSION_CODE));
    public RunnableC1677960tep y;

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.player.MusicPlayPresenter, X.AbstractC1077990e38
    public final void LJJIJ() {
        super.LJJIJ();
        LJJLIIIJJI();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.player.MusicPlayPresenter
    public final void LJJJLL() {
        LJJLIIIJJIZ().setOnUIPlayListener(this);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.player.MusicPlayPresenter
    public final void LJJJLZIJ() {
        LJJLIIIJJIZ().getConfigSetter().mute();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.player.MusicPlayPresenter
    public final void LJJL() {
        LJJLIIIJJIZ().setOnUIPlayListener(null);
        LJJLIIIJJIZ().release();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.player.MusicPlayPresenter
    public final void LJJLIIIIJ() {
        ISimPlayer.IVideoInfoProvider videoInfoProvider = LJJLIIIJJIZ().getVideoInfoProvider();
        if (videoInfoProvider != null) {
            videoInfoProvider.startSamplePlayProgress();
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.player.MusicPlayPresenter
    public final void LJJLIIIJ() {
        ISimPlayer.IVideoInfoProvider videoInfoProvider = LJJLIIIJJIZ().getVideoInfoProvider();
        if (videoInfoProvider != null) {
            videoInfoProvider.stopSamplePlayProgress();
        }
    }

    public final ISimPlayer LJJLIIIJJIZ() {
        return (ISimPlayer) this.x.getValue();
    }

    public final void LJJLIIIJJI() {
        if (this.y == null) {
            return;
        }
        TimonTransmit.android_view_View_removeCallbacks(LJJIFFI(), this.y);
        this.y = null;
    }

    public final void LJJLIIIJL() {
        if (!this.e) {
            return;
        }
        Ref.IntRef intRef = new Ref.IntRef();
        if (LJJJIL() && LJJIJL().getMusicPosition() > 0) {
            intRef.element = LJJIJL().getMusicPosition();
            LJJIJL().setMusicPosition(0);
        }
        LJJLIIIJJIZ().prepare(LJJJJLL(LJJJI(), new ALambdaS917S0100000_33(intRef, 65)));
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.player.MusicPlayPresenter
    public final void LJJJJZ(String trigger) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        LJJLIIIJJI();
        LJJLIIIJJIZ().pause();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.player.MusicPlayPresenter
    public final void LJJLIIIJILLIZJL(float f) {
        LJJLIIIJJIZ().getConfigSetter().setVolume(f, f);
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0tep] */
    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.player.MusicPlayPresenter
    public final void LJJJJZI(String trigger) {
        String sourceId;
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        Aweme awemeLJJJI = LJJJI();
        SimVideoUrlModel simVideoUrlModelLJJIII = LJJLIIIJJIZ().getVideoInfoProvider().LJJIII();
        if (simVideoUrlModelLJJIII != null) {
            sourceId = simVideoUrlModelLJJIII.getSourceId();
        } else {
            sourceId = null;
        }
        if (Intrinsics.areEqual(sourceId, awemeLJJJI.getAid())) {
            LJJLIIIJJIZ().resume();
        } else {
            if (PhotosFlowPageOpenOpt3AB.LIZ.getDelayMusicPlay()) {
                LJJLIIIJJI();
                this.y = new Runnable() { // from class: X.0tep
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LJJLIIIJL();
                        this.a.y = null;
                    }
                };
                C1013860cNh.LIZ(LJJIFFI(), new ALambdaS864S0100000_33(this, 76));
                return;
            }
            LJJLIIIJL();
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.player.MusicPlayPresenter, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayProgressChange(String str, long j, long j2) {
        super.onPlayProgressChange(str, j, j2);
        if (LJJJIL() && C1665120tK7.LIZ.LJJLIIIJJIZ(LJJIJL().getPlayerKey())) {
            EventBusWrapper.post(new C1656570t6K(LJJIJL().getEventType(), LJJJI().getAid(), (j / j2) * 100));
        }
    }
}
