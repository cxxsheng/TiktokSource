package com.ss.android.ugc.aweme.bullet.transcode.video.player;

import X.C09DR;
import X.C1683830toI;
import X.C1683890toO;
import X.C1683920toR;
import X.C1683980toX;
import X.C1684080toh;
import X.C1684730tpk;
import X.C1684740tpl;
import X.C1684750tpm;
import X.C1684760tpn;
import X.C1684770tpo;
import X.C1689340txB;
import X.C2292708rq;
import X.C2293008rt;
import X.C405790Fos;
import X.InterfaceC1684230tow;
import X.InterfaceC1685040tqF;
import X.InterfaceC1689750txq;
import X.InterfaceC2363391HWs;
import Y.AObjectS170S0100000_33;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.bullet.transcode.video.player.VideoTranscodePlayer;
import com.ss.android.ugc.aweme.bullet.transcode.video.player.VideoTranscodePlayerScene;
import com.ss.android.ugc.aweme.bullet.transcode.video.player.module.BottomControlModule;
import com.ss.android.ugc.aweme.bullet.transcode.video.player.module.LoadingModule;
import com.ss.android.ugc.aweme.bullet.transcode.video.viewmodel.VideoStatusViewModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.o.oplayer.DPlayerScene;
import com.ss.android.ugc.aweme.o.oplayer.client.gesture.detector.ScrollMode;
import com.ss.android.ugc.aweme.o.oplayer.client.gesture.detector.TouchSide;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import com.ss.android.ugc.aweme.o.oplayer.modules.container.DVideoContainerModule;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.xiaomi.push.BuildConfig;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS101S0110000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class VideoTranscodePlayer {
    public static final /* synthetic */ int LJIILLIIL = 0;
    public final FragmentActivity LIZ;
    public final FrameLayout LIZIZ;
    public final C1684750tpm LIZJ;
    public final Lazy LIZLLL;
    public final QUIManager LJ;
    public DVideoContainerModule LJFF;
    public final Aweme LJI;
    public int LJII;
    public int LJIIIIZZ;
    public String LJIIIZ;
    public int LJIIJ;
    public final Lazy LJIIJJI;
    public final AObjectS170S0100000_33 LJIIL;
    public long LJIILIIL;
    public final C1684730tpk LJIILJJIL;
    public final C1684740tpl LJIILL;

    public final InterfaceC1684230tow LIZJ() {
        return (InterfaceC1684230tow) this.LIZLLL.getValue();
    }

    public final void LJ() throws JSONException {
        LiveData liveData;
        VideoStatusViewModel videoStatusViewModel = (VideoStatusViewModel) this.LJIIJJI.getValue();
        if (videoStatusViewModel != null && (liveData = (LiveData) videoStatusViewModel.a.getValue()) != null) {
            liveData.removeObserver(this.LJIIL);
        }
        LIZJ().getPlayer().LLJIJIL(this.LJIILL);
        LIZJ().getGesture().LLFF(this.LJIILJJIL);
        LIZJ().getPlayer().stop();
        QUIManager qUIManager = this.LJ;
        DVideoContainerModule dVideoContainerModule = this.LJFF;
        if (dVideoContainerModule == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootModule");
            dVideoContainerModule = null;
        }
        qUIManager.unbind(dVideoContainerModule.getClass());
    }

    public final void LIZLLL() {
        DPlayerScene dPlayerScene;
        VideoStatusViewModel videoStatusViewModel;
        LiveData liveData;
        C1684770tpo c1684770tpo = VideoTranscodePlayerScene.Companion;
        VideoTranscodePlayerScene scene = this.LIZJ.LIZ;
        c1684770tpo.getClass();
        Intrinsics.checkNotNullParameter(scene, "scene");
        int i = C1684760tpn.LIZ[scene.ordinal()];
        if (i != 1) {
            if (i == 2) {
                dPlayerScene = DPlayerScene.VIDEO_TRANSCODE_ORIGIN;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            dPlayerScene = DPlayerScene.VIDEO_TRANSCODE;
        }
        C1683830toI c1683830toI = new C1683830toI(dPlayerScene);
        c1683830toI.LIZ.LJIILJJIL.LIZ = true;
        C1683890toO c1683890toO = new C1683890toO();
        C2293008rt c2293008rt = new C2293008rt();
        c2293008rt.LIZ = false;
        c1683890toO.LIZIZ = c2293008rt;
        C2292708rq c2292708rq = new C2292708rq();
        c2292708rq.LIZ = false;
        c1683890toO.LIZ = c2292708rq;
        c1683830toI.LIZ.LJIILLIIL = c1683890toO;
        C1683980toX c1683980toX = new C1683980toX();
        c1683980toX.LJFF = true;
        c1683980toX.LJIIIIZZ = true;
        c1683980toX.LIZJ = 8.0f;
        c1683830toI.LIZ.LJIIJJI = c1683980toX;
        C1683920toR c1683920toR = new C1683920toR();
        c1683920toR.LIZJ = true;
        c1683830toI.LIZ.LJIILIIL = c1683920toR;
        c1683830toI.LIZ(new BottomControlModule(new C405790Fos(this.LIZJ.LIZIZ)));
        c1683830toI.LIZ(new LoadingModule());
        DClientConfig dClientConfig = c1683830toI.LIZ;
        DVideoContainerModule dVideoContainerModule = new DVideoContainerModule(dClientConfig, dClientConfig.LJ, dClientConfig.LJFF);
        this.LJFF = dVideoContainerModule;
        this.LJ.init(dVideoContainerModule, this.LIZ);
        QUIManager qUIManager = this.LJ;
        DVideoContainerModule dVideoContainerModule2 = this.LJFF;
        if (dVideoContainerModule2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootModule");
            dVideoContainerModule2 = null;
        }
        qUIManager.bind(dVideoContainerModule2.getClass(), new C1684080toh(this.LJI));
        this.LIZIZ.addView(this.LJ.rootView(), new ViewGroup.LayoutParams(-1, -1));
        if (this.LIZJ.LIZIZ && (videoStatusViewModel = (VideoStatusViewModel) this.LJIIJJI.getValue()) != null && (liveData = (LiveData) videoStatusViewModel.a.getValue()) != null) {
            liveData.observe(this.LIZ, this.LJIIL);
        }
        LIZJ().getPlayer().LJLZ(this.LJIILL);
        LIZJ().getGesture().LL(this.LJIILJJIL);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:5:0x0009  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(java.lang.String r4) {
        /*
            r3 = this;
            if (r4 == 0) goto L9
            int r0 = r4.hashCode()
            switch(r0) {
                case -1992012396: goto L77;
                case -1625571829: goto L62;
                case -1293667902: goto L49;
                case -1073342556: goto L30;
                case 713886082: goto L1b;
                default: goto L9;
            }
        L9:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
        Lb:
            boolean r0 = r1 instanceof java.lang.Long
            if (r0 == 0) goto L1a
            java.lang.Number r1 = (java.lang.Number) r1
            long r1 = r1.longValue()
            int r0 = (int) r1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        L1a:
            return r1
        L1b:
            java.lang.String r0 = "videoHeight"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L9
            android.widget.FrameLayout r0 = r3.LIZIZ
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            int r0 = r0.height
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            goto Lb
        L30:
            java.lang.String r0 = "isPlaying"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L9
            X.0tow r0 = r3.LIZJ()
            X.09DR r0 = r0.getPlayer()
            boolean r0 = r0.isPlaying()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
            goto Lb
        L49:
            java.lang.String r0 = "currentPosition"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L9
            X.0tow r0 = r3.LIZJ()
            X.09DR r0 = r0.getPlayer()
            long r0 = r0.getCurrentPosition()
            java.lang.Long r1 = java.lang.Long.valueOf(r0)
            goto Lb
        L62:
            java.lang.String r0 = "videoWidth"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L9
            android.widget.FrameLayout r0 = r3.LIZIZ
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            int r0 = r0.width
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            goto Lb
        L77:
            java.lang.String r0 = "duration"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L9
            X.0tow r0 = r3.LIZJ()
            X.09DR r0 = r0.getPlayer()
            long r0 = r0.getDuration()
            java.lang.Long r1 = java.lang.Long.valueOf(r0)
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bullet.transcode.video.player.VideoTranscodePlayer.LIZIZ(java.lang.String):java.lang.Object");
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [X.0tpk] */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.0tpl] */
    public VideoTranscodePlayer(FragmentActivity activity, FrameLayout videoContainer, C1684750tpm config) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(videoContainer, "videoContainer");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = activity;
        this.LIZIZ = videoContainer;
        this.LIZJ = config;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 154));
        this.LJ = new QUIManager();
        Aweme aweme = new Aweme();
        aweme.setAid(UUID.randomUUID().toString());
        Video video = new Video();
        video.setPlayAddr(new VideoUrlModel());
        video.setDuration(100000.0d);
        aweme.setVideo(video);
        this.LJI = aweme;
        this.LJIIIZ = "";
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 155));
        this.LJIIL = new AObjectS170S0100000_33(this, 72);
        this.LJIILJJIL = new InterfaceC2363391HWs() { // from class: X.0tpk
            @Override // X.InterfaceC2363391HWs
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC2363391HWs
            public final void LIZJ() {
            }

            @Override // X.InterfaceC2363391HWs
            public final void LJJIJIIJI(MotionEvent motionEvent, MotionEvent motionEvent2, float f) {
            }

            @Override // X.InterfaceC2363391HWs
            public final void LJJL(MotionEvent motionEvent, MotionEvent motionEvent2, float f) {
            }

            @Override // X.InterfaceC2363391HWs
            public final void LJJLL(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            }

            @Override // X.InterfaceC2363391HWs
            public final void LLILIL(MotionEvent motionEvent, MotionEvent motionEvent2, float f) {
            }

            @Override // X.InterfaceC2363391HWs
            public final void onUp(MotionEvent motionEvent) {
            }

            @Override // X.InterfaceC2363391HWs
            public void onTouchEvent(MotionEvent motionEvent) {
                C2334508ya.onTouchEvent(this, motionEvent);
            }

            @Override // X.InterfaceC2363391HWs
            public final void LJJIZ(ScrollMode mode) {
                Intrinsics.checkNotNullParameter(mode, "mode");
            }

            @Override // X.InterfaceC2363391HWs
            public final void LJLJJL(ScrollMode mode) {
                Intrinsics.checkNotNullParameter(mode, "mode");
            }

            @Override // X.InterfaceC2363391HWs
            public final void LLILLL(C09F6 scaleParams) {
                Intrinsics.checkNotNullParameter(scaleParams, "scaleParams");
            }

            @Override // X.InterfaceC2363391HWs
            public final void onLongPress(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // X.InterfaceC2363391HWs
            public final void LLIIZ(MotionEvent motionEvent) {
                WebView webView = this.a.LIZJ.LIZJ;
                if (webView != null) {
                    webView.evaluateJavascript("window.__sj_hide_page_dialog()", null);
                }
            }

            @Override // X.InterfaceC2363391HWs
            public final void LJJLJ(MotionEvent motionEvent) {
                if (C878700YSj.LIZ(this.a.LIZJ().getPlayer().getPlayerState())) {
                    this.a.LIZJ().getPlayer().pause();
                } else {
                    this.a.LIZJ().getPlayer().resume();
                }
            }

            @Override // X.InterfaceC2363391HWs
            public final void LLJJIJIIJIL(MotionEvent motionEvent, TouchSide touchSide) {
                Intrinsics.checkNotNullParameter(touchSide, "touchSide");
            }
        };
        this.LJIILL = new InterfaceC1689750txq() { // from class: X.0tpl
            @Override // X.InterfaceC1689750txq
            public final void LJIILL() {
            }

            @Override // X.InterfaceC1689750txq
            public final void LJIJ() {
            }

            @Override // X.InterfaceC1689750txq
            public final void LJJZZIII(boolean z) {
            }

            @Override // X.InterfaceC1689750txq
            public final void LJLLJ(float f) {
            }

            @Override // X.InterfaceC1689750txq
            public final void LJLLLLLL(float f, int i) {
            }

            @Override // X.InterfaceC1689750txq
            public final void LLILZ(long j, long j2) {
            }

            @Override // X.InterfaceC1689750txq
            public final void O0(BarrageMaskData barrageMaskData) {
            }

            @Override // X.InterfaceC1689750txq
            public final void X0() {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
                return OnUIPlayListener.CC.$default$getWrapperedListener(this);
            }

            @Override // X.InterfaceC1689750txq
            public final void j1() {
            }

            @Override // X.InterfaceC1689750txq
            public final void jr(int i, long j) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBufferedPercent(String str, long j, int i) {
                OnUIPlayListener.CC.$default$onBufferedPercent(this, str, j, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBufferedTimeMs(String str, long j) {
                OnUIPlayListener.CC.$default$onBufferedTimeMs(this, str, j);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(String str, boolean z) {
                OnUIPlayListener.CC.$default$onBuffering(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(String str, boolean z, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onBuffering(this, str, z, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(boolean z) {
                OnUIPlayListener.CC.$default$onBuffering(this, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onCompleteLoaded(String str, boolean z) {
                OnUIPlayListener.CC.$default$onCompleteLoaded(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(String str, boolean z) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(String str, boolean z, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(boolean z) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onFrameAboutToBeRendered(int i, long j, long j2, Map map) {
                OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i, j, j2, map);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
                OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str, manualResolution, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onMaskInfoCallback(String str, BarrageMaskData barrageMaskData) {
                OnUIPlayListener.CC.$default$onMaskInfoCallback(this, str, barrageMaskData);
            }

            @Override // X.InterfaceC1689750txq
            public final void onPause() {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPausePlay(String str) {
                OnUIPlayListener.CC.$default$onPausePlay(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
            }

            @Override // X.InterfaceC1689750txq
            public final void onPlayCompleted() {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompleted(String str) {
                OnUIPlayListener.CC.$default$onPlayCompleted(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompleted(String str, int i) {
                OnUIPlayListener.CC.$default$onPlayCompleted(this, str, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompletedFirstTime(String str) {
                OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayFailed(MediaError mediaError) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayPause(String str) {
                OnUIPlayListener.CC.$default$onPlayPause(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayPrepare(String str) {
                OnUIPlayListener.CC.$default$onPlayPrepare(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayPrepared(String str) {
                OnUIPlayListener.CC.$default$onPlayPrepared(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayProgressChange(float f) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, f);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2, boolean z) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayRelease(String str) {
                OnUIPlayListener.CC.$default$onPlayRelease(this, str);
            }

            @Override // X.InterfaceC1689750txq
            public final void onPlayStop() {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str, boolean z) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
                OnUIPlayListener.CC.$default$onPlayerInternalEvent(this, str, i, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlaying(String str) {
                OnUIPlayListener.CC.$default$onPlaying(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlaying(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlaying(this, str, playerEvent);
            }

            @Override // X.InterfaceC1689750txq
            public final void onPreRenderReady(String str) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPreRenderSessionMissed(String str) {
                OnUIPlayListener.CC.$default$onPreRenderSessionMissed(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPreparePlay(String str) {
                OnUIPlayListener.CC.$default$onPreparePlay(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPreparePlay(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPreparePlay(this, str, playerEvent);
            }

            @Override // X.InterfaceC1689750txq
            public final void onPrepared() {
            }

            @Override // X.InterfaceC1689750txq
            public final void onPreparing() {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
                OnUIPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
                OnUIPlayListener.CC.$default$onRenderFirstFrame(this, str, playerFirstFrameEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderFirstFrameFromResume(String str) {
                OnUIPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onRenderReady(this, playerEvent);
            }

            @Override // X.InterfaceC1689750txq
            public final void onReplay() {
            }

            @Override // X.InterfaceC1689750txq
            public final void onResume() {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onResumePlay(String str) {
                OnUIPlayListener.CC.$default$onResumePlay(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onResumePlay(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onResumePlay(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSeekEnd(String str, boolean z) {
                OnUIPlayListener.CC.$default$onSeekEnd(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSeekStart(String str, int i, float f) {
                OnUIPlayListener.CC.$default$onSeekStart(this, str, i, f);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSpeedChanged(String str, float f) {
                OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
                OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
            }

            public final void LIZ() {
                C09DT c09dt;
                QArchLiveData<Pair<Float, Float>> qArchLiveData;
                VideoTranscodePlayer videoTranscodePlayer = this.a;
                int i = videoTranscodePlayer.LJII;
                int i2 = videoTranscodePlayer.LJIIIIZZ;
                videoTranscodePlayer.LJII = videoTranscodePlayer.LIZJ().getPlayer().getWidth();
                VideoTranscodePlayer videoTranscodePlayer2 = this.a;
                videoTranscodePlayer2.LJIIIIZZ = videoTranscodePlayer2.LIZJ().getPlayer().getHeight();
                Video video2 = this.a.LJI.getVideo();
                if (video2 != null) {
                    video2.setWidth(this.a.LJII);
                }
                Video video3 = this.a.LJI.getVideo();
                if (video3 != null) {
                    video3.setHeight(this.a.LJIIIIZZ);
                }
                VideoTranscodePlayer videoTranscodePlayer3 = this.a;
                if ((i != videoTranscodePlayer3.LJII || i2 != videoTranscodePlayer3.LJIIIIZZ) && (c09dt = (C09DT) C09CR.LIZ(videoTranscodePlayer3.LJ, C09DT.class)) != null && (qArchLiveData = c09dt.b) != null) {
                    qArchLiveData.setValue(new Pair<>(Float.valueOf(i), Float.valueOf(i2)));
                }
            }

            @Override // X.InterfaceC1689750txq
            public final void onRenderFirstFrame() throws JSONException {
                NextLiveData<Long> nextLiveData;
                LIZ();
                long duration = this.a.LIZJ().getPlayer().getDuration();
                if (duration <= 0) {
                    if (SearchTool.LJIIJJI()) {
                        throw new RuntimeException("get video duration failed");
                    }
                } else {
                    Video video2 = this.a.LJI.getVideo();
                    if (video2 != null) {
                        video2.setDuration(duration);
                    }
                    C2337208z1 c2337208z1 = (C2337208z1) C09CR.LIZ(this.a.LJ, C2337208z1.class);
                    if (c2337208z1 != null && (nextLiveData = c2337208z1.f1308m) != null) {
                        nextLiveData.setValue(Long.valueOf(duration));
                    }
                }
                if (this.a.LIZJ.LIZ != VideoTranscodePlayerScene.ORIGIN_PAGE) {
                    JSONObject jSONObject = new JSONObject();
                    VideoTranscodePlayer videoTranscodePlayer = this.a;
                    JSONObject jSONObject2 = videoTranscodePlayer.LIZJ.LJ;
                    if (jSONObject2 != null) {
                        C1027510cji.LIZJ(jSONObject, jSONObject2);
                    }
                    C2218001Bkh c2218001Bkh = videoTranscodePlayer.LIZJ.LJFF;
                    if (c2218001Bkh != null) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        jSONObject.put("cost", jCurrentTimeMillis - c2218001Bkh.LIZ());
                        jSONObject.put("video_load_time", jCurrentTimeMillis - videoTranscodePlayer.LJIILIIL);
                        jSONObject.put("render_time", c2218001Bkh.LIZJ() - c2218001Bkh.LIZ());
                        jSONObject.put("play_url", videoTranscodePlayer.LJIIIZ);
                        jSONObject.put("is_pre_transcode", c2218001Bkh.LIZLLL());
                        jSONObject.put("player_type", 1);
                    }
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("search_h5_movie_first_frame", jSONObject, "com.ss.android.ugc.aweme.bullet.transcode.video.player.VideoTranscodePlayer", "com.ss.android.ugc.aweme.bullet.transcode.video.player.VideoTranscodePlayer$playerListener$1", "mobFirstFrame", "()V", "0");
                }
            }

            @Override // X.InterfaceC1689750txq
            public final void Ya(DPlayerState newState) {
                Intrinsics.checkNotNullParameter(newState, "newState");
                if (newState == DPlayerState.STATE_PAUSED) {
                    LIZ();
                }
            }
        };
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final boolean LIZ(Bundle bundle, String str, boolean z) throws JSONException {
        LiveData liveData;
        String string;
        VideoUrlModel playAddr;
        VideoUrlModel playAddr2;
        if (str != null) {
            switch (str.hashCode()) {
                case -1756568010:
                    if (str.equals("updateVideoRect") && bundle != null) {
                        this.LJII = bundle.getInt("width");
                        this.LJIIIIZZ = bundle.getInt("height");
                        VideoStatusViewModel videoStatusViewModel = (VideoStatusViewModel) this.LJIIJJI.getValue();
                        if (videoStatusViewModel != null && (liveData = (LiveData) videoStatusViewModel.a.getValue()) != null && Intrinsics.areEqual(liveData.getValue(), Boolean.TRUE)) {
                            return false;
                        }
                        ViewGroup.LayoutParams layoutParams = this.LIZIZ.getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                        layoutParams2.width = this.LJII;
                        layoutParams2.height = this.LJIIIIZZ;
                        int i = bundle.getInt("y");
                        this.LJIIJ = i;
                        layoutParams2.topMargin = i;
                        layoutParams2.gravity = 1;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LIZIZ, layoutParams2);
                        return true;
                    }
                    break;
                case 106440182:
                    if (str.equals("pause")) {
                        LIZJ().getPlayer().pause();
                        return true;
                    }
                    break;
                case 109757538:
                    if (str.equals("start")) {
                        C09DR player = LIZJ().getPlayer();
                        C1689340txB c1689340txB = InterfaceC1685040tqF.LIZIZ;
                        String url = this.LJIIIZ;
                        c1689340txB.getClass();
                        Intrinsics.checkNotNullParameter(url, "url");
                        player.LJJLJ(c1689340txB.LIZ.LIZJ(url, null));
                        return true;
                    }
                    break;
                case 1090594823:
                    if (str.equals(BuildConfig.BUILD_TYPE)) {
                        LJ();
                        return true;
                    }
                    break;
                case 1748853351:
                    if (str.equals("setDataSource")) {
                        if (bundle != null && (string = bundle.getString("url")) != null) {
                            this.LJIIIZ = string;
                            this.LJIILIIL = System.currentTimeMillis();
                            C09DR player2 = LIZJ().getPlayer();
                            C1689340txB c1689340txB2 = InterfaceC1685040tqF.LIZIZ;
                            Aweme aweme = this.LJI;
                            Video video = aweme.getVideo();
                            if (video != null && (playAddr2 = video.getPlayAddr()) != null) {
                                playAddr2.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(this.LJIIIZ));
                            }
                            Video video2 = aweme.getVideo();
                            if (video2 != null && (playAddr = video2.getPlayAddr()) != null) {
                                playAddr.setUri(this.LJIIIZ);
                            }
                            player2.LJJLJ(c1689340txB2.LIZIZ(aweme, new ALambdaS101S0110000_33(z, this, 0)));
                            return true;
                        }
                        return true;
                    }
                    break;
            }
        }
        return false;
    }
}
