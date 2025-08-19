package com.ss.android.ugc.aweme.live.distribute.player;

import X.C1311204xv;
import X.C941380aUn;
import X.C941410aUq;
import X.C941590aV8;
import X.C941610aVA;
import X.InterfaceC279930ArM;
import android.content.Context;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.paidlive.IPaidLivePresenter;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerScene;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.live.ILive;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.distribute.ILiveDistributePlayerHelper;
import com.ss.android.ugc.aweme.live.distribute.LiveDistributeCardActionHandler;
import com.ss.android.ugc.aweme.live.distribute.LiveDistributePlayerConfig;
import com.ss.android.ugc.aweme.live.distribute.LiveDistributePlayerListener;
import com.ss.android.ugc.aweme.live.distribute.player.LiveDistributePlayerHelper;
import com.ss.android.ugc.aweme.live.player.LivePlayHelper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import java.net.URLDecoder;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveDistributePlayerHelper implements ILiveDistributePlayerHelper {
    public final LiveDistributePlayerConfig LIZ;
    public final Room LIZIZ;
    public LivePlayHelper LIZJ;
    public final SmartImageView LIZLLL;
    public final FrameLayout LJ;
    public final FrameLayout LJFF;
    public final C941410aUq LJI;
    public final DuxImageView LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public boolean LJIIJ;
    public long LJIIJJI;
    public long LJIIL;
    public long LJIILIIL;
    public boolean LJIILJJIL;
    public LiveDistributePlayerListener LJIILL;
    public IPaidLivePresenter LJIILLIIL;
    public final LiveDistributePlayerHelper$paidLiveCallback$1 LJIIZILJ;
    public IMessageManager LJIJ;
    public final C941590aV8 LJIJI;

    @Override // com.ss.android.ugc.aweme.live.distribute.ILiveDistributePlayerHelper
    public final void onHide() {
    }

    @Override // com.ss.android.ugc.aweme.live.distribute.ILiveDistributePlayerHelper
    public final void onRelease() {
    }

    @Override // com.ss.android.ugc.aweme.live.distribute.ILiveDistributePlayerHelper
    public final ILivePlayerClient getLivePlayClient() {
        LivePlayerView livePlayerView;
        LivePlayHelper livePlayHelper = this.LIZJ;
        if (livePlayHelper != null && (livePlayerView = livePlayHelper.k) != null) {
            return livePlayerView.getClient();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.live.distribute.ILiveDistributePlayerHelper
    public final boolean isVS() {
        LiveDistributePlayerConfig liveDistributePlayerConfig = this.LIZ;
        Intrinsics.checkNotNullParameter(liveDistributePlayerConfig, "<this>");
        return liveDistributePlayerConfig.getRoom().isMergeVSRoom();
    }

    public final void LIZ() {
        if (System.currentTimeMillis() - this.LJIIJJI <= PageSessionHandleDelay.DEFAULT) {
            return;
        }
        this.LJIIJJI = System.currentTimeMillis();
        Room room = this.LIZIZ;
        if (room != null) {
            LiveOuterService.LLLLLLIL().getLive().asyncCheckRoomStatus(room.getId(), new InterfaceC279930ArM() { // from class: X.0aV9
                @Override // X.InterfaceC279930ArM
                public final void onFailed() {
                }

                @Override // X.InterfaceC279930ArM
                public final void onSuccess(boolean z) {
                    if (!z) {
                        this.LIZ.showCover();
                        LiveDistributePlayerHelper liveDistributePlayerHelper = this.LIZ;
                        liveDistributePlayerHelper.LJIIJ = false;
                        IPaidLivePresenter iPaidLivePresenter = liveDistributePlayerHelper.LJIILLIIL;
                        if (iPaidLivePresenter != null) {
                            iPaidLivePresenter.LIZ();
                        }
                        LiveDistributePlayerListener liveDistributePlayerListener = this.LIZ.LJIILL;
                        if (liveDistributePlayerListener != null) {
                            liveDistributePlayerListener.onPlayEnd();
                        }
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.live.distribute.ILiveDistributePlayerHelper
    public final boolean isVerticalStream() {
        boolean z;
        StreamUrl streamUrl;
        EpisodeExtraInfo episodeExtraInfo;
        Room room = this.LIZIZ;
        if (room != null && room.isMergeVSRoom()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Room room2 = this.LIZIZ;
            if (room2 == null || (episodeExtraInfo = room2.episodeExtra) == null || episodeExtraInfo.style != 2) {
                return false;
            }
        } else {
            Room room3 = this.LIZIZ;
            if (room3 != null && (streamUrl = room3.getStreamUrl()) != null && streamUrl.streamOrientation == 2) {
                return false;
            }
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.live.distribute.ILiveDistributePlayerHelper
    public final void release() {
        this.LJIIL = 0L;
        this.LJIILIIL = 0L;
        LivePlayHelper livePlayHelper = this.LIZJ;
        if (livePlayHelper != null) {
            livePlayHelper.stop();
        }
        LivePlayHelper livePlayHelper2 = this.LIZJ;
        if (livePlayHelper2 != null) {
            livePlayHelper2.destroy();
        }
        this.LIZJ = null;
        IMessageManager iMessageManager = this.LJIJ;
        if (iMessageManager != null) {
            iMessageManager.stopMessage(false);
        }
        IMessageManager iMessageManager2 = this.LJIJ;
        if (iMessageManager2 != null) {
            iMessageManager2.release();
        }
        this.LJIJ = null;
        IPaidLivePresenter iPaidLivePresenter = this.LJIILLIIL;
        if (iPaidLivePresenter != null) {
            iPaidLivePresenter.release();
        }
        this.LJIILLIIL = null;
        this.LJIILL = null;
    }

    @Override // com.ss.android.ugc.aweme.live.distribute.ILiveDistributePlayerHelper
    public final void showCover() {
        if (this.LIZ.getCoverUrl() == null || this.LIZLLL.getVisibility() == 0) {
            return;
        }
        this.LIZLLL.setVisibility(0);
        DuxImageView duxImageView = this.LJII;
        if (duxImageView != null) {
            duxImageView.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.live.distribute.ILiveDistributePlayerHelper
    public final void stop() {
        boolean z;
        if (this.LJIIJ) {
            LIZJ(true);
        }
        this.LJIIJ = false;
        C941410aUq c941410aUq = this.LJI;
        if (c941410aUq != null) {
            IPaidLivePresenter iPaidLivePresenter = this.LJIILLIIL;
            if (iPaidLivePresenter != null && iPaidLivePresenter.LJIIIZ()) {
                z = true;
            } else {
                z = false;
            }
            c941410aUq.updatePaidStatus(true, z, 0L);
        }
        LivePlayHelper livePlayHelper = this.LIZJ;
        if (livePlayHelper != null) {
            livePlayHelper.stop();
        }
        IMessageManager iMessageManager = this.LJIJ;
        if (iMessageManager != null) {
            iMessageManager.stopMessage(false);
        }
        IPaidLivePresenter iPaidLivePresenter2 = this.LJIILLIIL;
        if (iPaidLivePresenter2 != null) {
            iPaidLivePresenter2.LIZIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.live.distribute.ILiveDistributePlayerHelper
    public final void enterRoom() {
        Context contextLIZ = C941610aVA.LIZ(this.LIZ);
        Room room = this.LIZIZ;
        String str = this.LJIIIIZZ;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String str3 = this.LJIIIZ;
        if (str3 != null) {
            str2 = str3;
        }
        LiveDistributeCardActionHandler.LIZIZ(contextLIZ, room, str, str2, this.LIZ.getLogParams());
        Room room2 = this.LIZIZ;
        HashMap<String, String> logParams = this.LIZ.getLogParams();
        Intrinsics.checkNotNullParameter(logParams, "logParams");
        HashMap mapLIZ = C941380aUn.LIZ(room2);
        mapLIZ.putAll(logParams);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_window_cover_click", mapLIZ, "com.ss.android.ugc.aweme.live.distribute.LiveDistributeCardMob", "com.ss.android.ugc.aweme.live.distribute.LiveDistributeCardMob", "mobLivePreviewWindowCardClick", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;Ljava/util/HashMap;)V", "0");
        LIZJ(true);
    }

    @Override // com.ss.android.ugc.aweme.live.distribute.ILiveDistributePlayerHelper
    public final void hideCover() {
        IPaidLivePresenter iPaidLivePresenter;
        IPaidLivePresenter iPaidLivePresenter2;
        if (this.LIZ.getCoverUrl() == null || this.LIZLLL.getVisibility() == 8) {
            return;
        }
        this.LIZLLL.setVisibility(8);
        Room room = this.LIZIZ;
        if (room != null && room.isPaidRoom() && (iPaidLivePresenter = this.LJIILLIIL) != null && !iPaidLivePresenter.LJIIIZ() && (iPaidLivePresenter2 = this.LJIILLIIL) != null && iPaidLivePresenter2.checkTempWatchEndMaskShow()) {
            DuxImageView duxImageView = this.LJII;
            if (duxImageView != null) {
                duxImageView.setVisibility(8);
                return;
            }
            return;
        }
        DuxImageView duxImageView2 = this.LJII;
        if (duxImageView2 == null) {
            return;
        }
        duxImageView2.setVisibility(0);
    }

    @Override // com.ss.android.ugc.aweme.live.distribute.ILiveDistributePlayerHelper
    public final void onShow() {
        Room room = this.LIZIZ;
        HashMap<String, String> logParams = this.LIZ.getLogParams();
        Intrinsics.checkNotNullParameter(logParams, "logParams");
        HashMap mapLIZ = C941380aUn.LIZ(room);
        mapLIZ.putAll(logParams);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_window_show", mapLIZ, "com.ss.android.ugc.aweme.live.distribute.LiveDistributeCardMob", "com.ss.android.ugc.aweme.live.distribute.LiveDistributeCardMob", "mobLivePreviewWindowCardShow", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;Ljava/util/HashMap;)V", "0");
        Room room2 = this.LIZIZ;
        HashMap<String, String> logParams2 = this.LIZ.getLogParams();
        Intrinsics.checkNotNullParameter(logParams2, "logParams");
        HashMap mapLIZ2 = C941380aUn.LIZ(room2);
        mapLIZ2.putAll(logParams2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_show", mapLIZ2, "com.ss.android.ugc.aweme.live.distribute.LiveDistributeCardMob", "com.ss.android.ugc.aweme.live.distribute.LiveDistributeCardMob", "mobLivePreviewCardShow", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;Ljava/util/HashMap;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.live.distribute.ILiveDistributePlayerHelper
    public final void registerLiveListener(LiveDistributePlayerListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJIILL = listener;
    }

    @Override // com.ss.android.ugc.aweme.live.distribute.ILiveDistributePlayerHelper
    public final void mute(boolean z) {
        LivePlayHelper livePlayHelper = this.LIZJ;
        if (livePlayHelper != null) {
            livePlayHelper.setMute(z);
        }
        LIZIZ(z);
    }

    @Override // com.ss.android.ugc.aweme.live.distribute.ILiveDistributePlayerHelper
    public final void unregisterLiveListener(LiveDistributePlayerListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJIILL = null;
    }

    public final void LIZIZ(boolean z) {
        LiveDistributePlayerListener liveDistributePlayerListener = this.LJIILL;
        if (liveDistributePlayerListener != null) {
            liveDistributePlayerListener.onMute(z);
        }
        if (z) {
            DuxImageView duxImageView = this.LJII;
            if (duxImageView != null) {
                duxImageView.setImageResource(R.drawable.__res_0x7f082edb);
            }
        } else {
            DuxImageView duxImageView2 = this.LJII;
            if (duxImageView2 != null) {
                duxImageView2.setImageResource(R.drawable.__res_0x7f082ee5);
            }
        }
        DuxImageView duxImageView3 = this.LJII;
        if (duxImageView3 != null) {
            duxImageView3.setImageTintList(ContextCompat.getColorStateList(C941610aVA.LIZ(this.LIZ), R.color.ConstTextInverse));
        }
    }

    public final void LIZJ(boolean z) {
        if (this.LJIIL > 0) {
            this.LJIILIIL += System.currentTimeMillis() - this.LJIIL;
        }
        this.LJIIL = 0L;
        if (z) {
            Room room = this.LIZIZ;
            long j = this.LJIILIIL;
            HashMap<String, String> logParams = this.LIZ.getLogParams();
            Intrinsics.checkNotNullParameter(logParams, "logParams");
            if (j > 0) {
                HashMap mapLIZ = C941380aUn.LIZ(room);
                mapLIZ.put("duration", String.valueOf(j));
                mapLIZ.putAll(logParams);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_window_duration_v2", mapLIZ, "com.ss.android.ugc.aweme.live.distribute.LiveDistributeCardMob", "com.ss.android.ugc.aweme.live.distribute.LiveDistributeCardMob", "mobLivePreviewWindowDuration", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;JLjava/util/HashMap;)V", "0");
            }
            this.LJIILIIL = 0L;
        }
    }

    public final void LIZLLL(LifecycleOwner lifecycleOwner) {
        LivePlayerView livePlayerView;
        ILivePlayerClient client;
        IRoomEventHub eventHub;
        LivePlayHelper livePlayHelper = this.LIZJ;
        if (livePlayHelper != null && (livePlayerView = livePlayHelper.k) != null && (client = livePlayerView.getClient()) != null && (eventHub = client.getEventHub()) != null) {
            eventHub.getFirstFrame().observe(lifecycleOwner, new C1311204xv(new ALambdaS906S0100000_22(this, 589)));
            eventHub.getPlayComplete().observe(lifecycleOwner, new C1311204xv(new ALambdaS906S0100000_22(this, 590)));
            eventHub.getStopped().observe(lifecycleOwner, new C1311204xv(new ALambdaS906S0100000_22(this, 591)));
            eventHub.getLiveEnd().observe(lifecycleOwner, new C1311204xv(new ALambdaS906S0100000_22(this, 592)));
        }
    }

    @Override // com.ss.android.ugc.aweme.live.distribute.ILiveDistributePlayerHelper
    public final void play(boolean z) {
        Room room;
        if (this.LJIIJ) {
            return;
        }
        IMessageManager iMessageManagerCreateCustomSceneMessageManager = null;
        if (this.LIZJ == null) {
            this.LIZJ = new LivePlayHelper(null);
        }
        LiveDistributePlayerConfig liveDistributePlayerConfig = this.LIZ;
        Intrinsics.checkNotNullParameter(liveDistributePlayerConfig, "<this>");
        boolean z2 = false;
        if (liveDistributePlayerConfig.getMsgManager().getEnable()) {
            IMessageManager iMessageManager = this.LJIJ;
            if (iMessageManager != null) {
                iMessageManager.stopMessage(false);
            }
            IMessageManager iMessageManager2 = this.LJIJ;
            if (iMessageManager2 != null) {
                iMessageManager2.release();
            }
            ILive live = LiveOuterService.LLLLLLIL().getLive();
            if (live != null) {
                LiveDistributePlayerConfig liveDistributePlayerConfig2 = this.LIZ;
                Intrinsics.checkNotNullParameter(liveDistributePlayerConfig2, "<this>");
                String msgScene = liveDistributePlayerConfig2.getMsgManager().getMsgScene();
                LiveDistributePlayerConfig liveDistributePlayerConfig3 = this.LIZ;
                Intrinsics.checkNotNullParameter(liveDistributePlayerConfig3, "<this>");
                iMessageManagerCreateCustomSceneMessageManager = live.createCustomSceneMessageManager(msgScene, liveDistributePlayerConfig3.getRoom().getId(), C941610aVA.LIZ(this.LIZ), new HashMap());
            }
            this.LJIJ = iMessageManagerCreateCustomSceneMessageManager;
        }
        LiveDistributePlayerConfig liveDistributePlayerConfig4 = this.LIZ;
        Intrinsics.checkNotNullParameter(liveDistributePlayerConfig4, "<this>");
        if (liveDistributePlayerConfig4.getPaidBusiness().getEnable() && (room = this.LIZIZ) != null && room.isPaidRoom()) {
            IPaidLivePresenter iPaidLivePresenterLJIL = LiveOuterService.LLLLLLIL().LJIL();
            this.LJIILLIIL = iPaidLivePresenterLJIL;
            if (iPaidLivePresenterLJIL != null) {
                Room room2 = this.LIZIZ;
                FrameLayout frameLayout = this.LJ;
                HashMap map = new HashMap();
                map.putAll(this.LIZ.getLogParams());
                map.put("extra_log", URLDecoder.decode(GsonUtil.toJson(this.LIZ.getLogParams())));
                LiveDistributePlayerHelper$paidLiveCallback$1 liveDistributePlayerHelper$paidLiveCallback$1 = this.LJIIZILJ;
                LiveDistributePlayerConfig liveDistributePlayerConfig5 = this.LIZ;
                Intrinsics.checkNotNullParameter(liveDistributePlayerConfig5, "<this>");
                IPaidLivePresenter.DefaultImpls.bindData$default(iPaidLivePresenterLJIL, room2, frameLayout, false, map, liveDistributePlayerHelper$paidLiveCallback$1, Integer.valueOf(liveDistributePlayerConfig5.getPaidBusiness().getScene()), null, this.LJIJI, null, 320, null);
            }
        }
        this.LJIIL = System.currentTimeMillis();
        String scene = this.LIZ.getScene();
        LiveDistributePlayerConfig liveDistributePlayerConfig6 = this.LIZ;
        Intrinsics.checkNotNullParameter(liveDistributePlayerConfig6, "<this>");
        long id = liveDistributePlayerConfig6.getRoom().getId();
        Room room3 = this.LIZIZ;
        if (room3 != null && room3.isMergeVSRoom()) {
            z2 = true;
        }
        C941380aUn.LIZLLL(id, scene, "live", z2);
        showCover();
        this.LJIILJJIL = z;
        LIZIZ(z);
        LivePlayHelper livePlayHelper = this.LIZJ;
        if (livePlayHelper != null) {
            boolean z3 = this.LJIILJJIL;
            Room room4 = this.LIZIZ;
            Intrinsics.checkNotNull(room4);
            FrameLayout frameLayout2 = this.LJFF;
            LivePlayerScene.LIZ.getClass();
            livePlayHelper.LJJIJ(z3, room4, frameLayout2, LivePlayerScene.LIZJ, new ALambdaS906S0100000_22(this, 588));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0268  */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.ss.android.ugc.aweme.live.distribute.player.LiveDistributePlayerHelper$paidLiveCallback$1] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0aV8] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LiveDistributePlayerHelper(com.ss.android.ugc.aweme.live.distribute.LiveDistributePlayerConfig r12) {
        /*
            Method dump skipped, instructions count: 629
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.distribute.player.LiveDistributePlayerHelper.<init>(com.ss.android.ugc.aweme.live.distribute.LiveDistributePlayerConfig):void");
    }
}
