package com.ss.android.ugc.aweme.dsp.playpage.playerview.common;

import X.AbstractC2194381Anh;
import X.C0XNL;
import X.C1362700lSL;
import X.C1363520lTf;
import X.C18RH;
import X.C2194581Ao1;
import X.C2195581Apd;
import X.HandlerC826200WMl;
import X.InterfaceC2193541AmL;
import X.InterfaceC2195061Aon;
import X.InterfaceC2199061AvF;
import Y.ACListenerS57S0100000_20;
import Y.ACListenerS66S0100000_29;
import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.player.player.LoadingState;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.player.SeekState;
import com.ss.android.ugc.aweme.player.queue.IMusicQueueListener;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MDBottomCtrlView extends FrameLayout implements InterfaceC2199061AvF, IMusicQueueListener {
    public C2194581Ao1 a;
    public InterfaceC2193541AmL b;
    public ImageView c;
    public ImageView d;
    public ImageView e;
    public ImageView f;
    public ImageView g;
    public boolean h;
    public final HandlerC826200WMl i;

    @Override // X.InterfaceC2199061AvF
    public final void onBufferingUpdate(float f) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onCompletion() {
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onCurrentDataSourceChanged(C2194581Ao1 c2194581Ao1, C18RH c18rh) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackTimeChanged(long j) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackTimeChangedFast(long j) {
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onPlaylistChanged(InterfaceC2195061Aon interfaceC2195061Aon) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPrepare() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPrepared() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onRenderStart() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onVideoSizeChanged(int i, int i2) {
    }

    public void setPageIndex(int i) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        AbstractC2194381Anh abstractC2194381AnhLJLLLL;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL2;
        super.onAttachedToWindow();
        InterfaceC2193541AmL interfaceC2193541AmL = this.b;
        if (interfaceC2193541AmL != null && (abstractC2194381AnhLJLLLL2 = interfaceC2193541AmL.LJLLLL()) != null) {
            abstractC2194381AnhLJLLLL2.LJIJ(this);
        }
        InterfaceC2193541AmL interfaceC2193541AmL2 = this.b;
        if (interfaceC2193541AmL2 != null && (abstractC2194381AnhLJLLLL = interfaceC2193541AmL2.LJLLLL()) != null) {
            abstractC2194381AnhLJLLLL.addMusicQueueListener(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        AbstractC2194381Anh abstractC2194381AnhLJLLLL;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL2;
        InterfaceC2193541AmL interfaceC2193541AmL = this.b;
        if (interfaceC2193541AmL != null && (abstractC2194381AnhLJLLLL2 = interfaceC2193541AmL.LJLLLL()) != null) {
            abstractC2194381AnhLJLLLL2.LJII(this);
        }
        InterfaceC2193541AmL interfaceC2193541AmL2 = this.b;
        if (interfaceC2193541AmL2 != null && (abstractC2194381AnhLJLLLL = interfaceC2193541AmL2.LJLLLL()) != null) {
            abstractC2194381AnhLJLLLL.removeMusicQueueListener(this);
        }
        QmiHandler.removeCallbacksAndMessages2(this.i, null);
        this.b = null;
        super.onDetachedFromWindow();
    }

    public final void setEnablePlayModeSwitch(boolean z) {
        this.h = z;
    }

    @Override // X.InterfaceC2199061AvF
    public final void onError(C2195581Apd errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onLoadStateChanged(LoadingState loadingState) {
        Intrinsics.checkNotNullParameter(loadingState, "loadingState");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlayableChanged(C2194581Ao1 playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlayerInfoSet(IPlayable playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onSeekStateChanged(SeekState seekState) {
        Intrinsics.checkNotNullParameter(seekState, "seekState");
    }

    public final void setPlaylistListener(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ImageView imageView = this.g;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, listener);
        }
    }

    public void setPlayPage(InterfaceC2193541AmL playPage) {
        AbstractC2194381Anh abstractC2194381AnhLJLLLL;
        Intrinsics.checkNotNullParameter(playPage, "playPage");
        this.b = playPage;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL2 = playPage.LJLLLL();
        if (abstractC2194381AnhLJLLLL2 != null) {
            abstractC2194381AnhLJLLLL2.LJIJ(this);
        }
        InterfaceC2193541AmL interfaceC2193541AmL = this.b;
        if (interfaceC2193541AmL != null && (abstractC2194381AnhLJLLLL = interfaceC2193541AmL.LJLLLL()) != null) {
            abstractC2194381AnhLJLLLL.addMusicQueueListener(this);
        }
    }

    private final void setLoopBtnStatus(PlayMode playMode) {
        int i;
        int i2;
        if (playMode != null) {
            int i3 = C1363520lTf.LIZ[playMode.ordinal()];
            if (i3 != 1) {
                if (i3 != 2) {
                    i = R.drawable.__res_0x7f084557;
                    i2 = R.string.__res_0x7f11574d;
                } else {
                    i = R.drawable.__res_0x7f08458e;
                    i2 = R.string.__res_0x7f11574c;
                }
            } else {
                i = R.drawable.__res_0x7f08458d;
                i2 = R.string.__res_0x7f11574e;
            }
            ImageView imageView = this.f;
            if (imageView != null) {
                imageView.setImageResource(i);
                imageView.setContentDescription(imageView.getResources().getString(i2));
            }
        }
    }

    private final void setPlayBtnStatus(PlaybackState playbackState) {
        int i;
        if (playbackState == null) {
            i = -1;
        } else {
            i = C1363520lTf.LIZIZ[playbackState.ordinal()];
        }
        if (i != 1) {
            if (i != 2) {
                sendEmptyMessageDelayed(1, 1000L);
            }
        } else {
            QmiHandler.removeMessages2(this.i, 1);
            ImageView imageView = this.c;
            if (imageView == null) {
                return;
            }
            imageView.setImageResource(R.drawable.__res_0x7f084572);
            imageView.setContentDescription(imageView.getResources().getString(R.string.__res_0x7f115742));
        }
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onPlayModeChanged(PlayMode playMode) {
        int i;
        Intrinsics.checkNotNullParameter(playMode, "playMode");
        int i2 = C1363520lTf.LIZ[playMode.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                i = R.drawable.__res_0x7f084557;
            } else {
                i = R.drawable.__res_0x7f08458e;
            }
        } else {
            i = R.drawable.__res_0x7f08458d;
        }
        ImageView imageView = this.f;
        if (imageView != null) {
            imageView.setImageResource(i);
        }
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackStateChanged(PlaybackState currentState) {
        String id;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL;
        C2194581Ao1 current;
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        C2194581Ao1 c2194581Ao1 = this.a;
        String id2 = null;
        if (c2194581Ao1 != null) {
            id = c2194581Ao1.getId();
        } else {
            id = null;
        }
        InterfaceC2193541AmL interfaceC2193541AmL = this.b;
        if (interfaceC2193541AmL != null && (abstractC2194381AnhLJLLLL = interfaceC2193541AmL.LJLLLL()) != null && (current = abstractC2194381AnhLJLLLL.getCurrent()) != null) {
            id2 = current.getId();
        }
        if (!Intrinsics.areEqual(id, id2)) {
            return;
        }
        C1362700lSL c1362700lSL = InterfaceC2193541AmL.s0;
        InterfaceC2193541AmL interfaceC2193541AmL2 = this.b;
        c1362700lSL.getClass();
        if (!C1362700lSL.LIZ(interfaceC2193541AmL2)) {
            return;
        }
        setPlayBtnStatus(currentState);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pla9.pla140.com.MDBottomCtrlView", "com_ss_android_ugc_aweme_dsp_playpage_playerview_common_MDBottomCtrlView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setDataSource(C2194581Ao1 c2194581Ao1) {
        PlaybackState playbackStateLIZ;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL;
        DspPlaylist dspPlaylistLJIILIIL;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL2;
        this.a = c2194581Ao1;
        InterfaceC2193541AmL interfaceC2193541AmL = this.b;
        PlayMode playModeLJIIIZ = null;
        if (interfaceC2193541AmL != null && (abstractC2194381AnhLJLLLL2 = interfaceC2193541AmL.LJLLLL()) != null) {
            playbackStateLIZ = abstractC2194381AnhLJLLLL2.LIZ();
        } else {
            playbackStateLIZ = null;
        }
        setPlayBtnStatus(playbackStateLIZ);
        InterfaceC2193541AmL interfaceC2193541AmL2 = this.b;
        if (interfaceC2193541AmL2 != null && (abstractC2194381AnhLJLLLL = interfaceC2193541AmL2.LJLLLL()) != null && (dspPlaylistLJIILIIL = abstractC2194381AnhLJLLLL.LJIILIIL()) != null) {
            playModeLJIIIZ = dspPlaylistLJIILIIL.LJIIIZ();
        }
        setLoopBtnStatus(playModeLJIIIZ);
    }

    public final void setPlayBtnStatusImmediately(PlaybackState playbackState) {
        int i;
        int i2;
        QmiHandler.removeMessages2(this.i, 1);
        if (playbackState != null && playbackState.isPlayingState()) {
            i = R.drawable.__res_0x7f084572;
            i2 = R.string.__res_0x7f115742;
        } else {
            i = R.drawable.__res_0x7f084574;
            i2 = R.string.__res_0x7f115744;
        }
        ImageView imageView = this.c;
        if (imageView != null) {
            imageView.setImageResource(i);
            imageView.setContentDescription(imageView.getResources().getString(i2));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MDBottomCtrlView(Context context, AttributeSet attributeSet) throws Throwable {
        AbstractC2194381Anh abstractC2194381AnhLJLLLL;
        PlayMode playMode;
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.h = true;
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0WMl
            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                ImageView imageView;
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    if (msg.what == 1 && (imageView = this.r.c) != null) {
                        imageView.setImageResource(R.drawable.__res_0x7f084574);
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "MDBottomCtrlView_<init>");
        this.i = (HandlerC826200WMl) transmitHandler;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2456, this, true);
        this.c = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.skm);
        this.d = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.uep);
        this.e = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r_j_res_0x7f0a7862);
        this.f = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.p8c);
        this.g = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tih);
        ImageView imageView = this.c;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS66S0100000_29(this, 21));
        }
        ImageView imageView2 = this.d;
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS57S0100000_20(this, 79));
        }
        ImageView imageView3 = this.e;
        if (imageView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView3, new ACListenerS57S0100000_20(this, 78));
        }
        InterfaceC2193541AmL interfaceC2193541AmL = this.b;
        if (interfaceC2193541AmL != null && (abstractC2194381AnhLJLLLL = interfaceC2193541AmL.LJLLLL()) != null && (playMode = abstractC2194381AnhLJLLLL.getPlayMode()) != null) {
            setLoopBtnStatus(playMode);
        }
        ImageView imageView4 = this.f;
        if (imageView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView4, new ACListenerS66S0100000_29(this, 20));
        }
    }
}
