package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.markdown.alphaplayer;

import X.C0XNL;
import X.C1FRC;
import X.C21245917yQ;
import X.C21549119Ew;
import X.C2339031GaQ;
import X.C2354571GzU;
import X.C658060Pkn;
import X.InterfaceC21406918jI;
import X.InterfaceC21407118jK;
import X.InterfaceC2335641GNz;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.Surface;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMAlphaVideoVibrateExp;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.live.alphaplayer.model.VideoInfo;
import com.ss.texturerender.VideoSurface;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineListener;
import com.ss.ttvideoengine.utils.Error;
import defpackage.v2;

/* loaded from: classes40.dex */
public class AlphaVideoView extends FrameLayout {
    public static final /* synthetic */ int d = 0;
    public RelativeLayout a;
    public C2354571GzU b;
    public C21549119Ew c;

    private int getResourceLayout() {
        return R.layout.__res_0x7f0d1ced;
    }

    public int getDuration() {
        C2354571GzU c2354571GzU = this.b;
        if (c2354571GzU == null) {
            return -1;
        }
        return c2354571GzU.getDuration();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.ai.mar4.alp.alp4", "com_ss_android_ugc_aweme_im_business_chat_msgcell_vh_ai_markdown_alphaplayer_AlphaVideoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public AlphaVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        LayoutInflater.from(context).inflate(getResourceLayout(), this);
        this.a = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.video_view);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0071  */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.String, java.lang.Throwable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ(java.lang.String r13, boolean r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 416
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.markdown.alphaplayer.AlphaVideoView.LIZIZ(java.lang.String, boolean):boolean");
    }

    public final void LIZ(final Context context, LifecycleOwner lifecycleOwner, InterfaceC21407118jK interfaceC21407118jK, InterfaceC21406918jI interfaceC21406918jI) {
        C2339031GaQ c2339031GaQ = new C2339031GaQ();
        c2339031GaQ.LIZ = context;
        c2339031GaQ.LIZIZ = lifecycleOwner;
        c2339031GaQ.LIZJ = 1;
        try {
            this.b = new C2354571GzU(c2339031GaQ, new C658060Pkn<C21245917yQ>(context) { // from class: X.17yQ
                public TTVideoEngine g;
                public final C212626182r h;

                @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                public final void LIZIZ() {
                }

                @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                public final String LJI() {
                    return "TTEnginePlayerImpl";
                }

                @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                public final void reset() {
                }

                @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                public final int getCurrentPosition() {
                    return this.g.getCurrentPlaybackTime();
                }

                @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                public final void pause() {
                    TTVideoEngine tTVideoEngine = this.g;
                    if (tTVideoEngine != null) {
                        tTVideoEngine.pause();
                    }
                }

                @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                public final void prepareAsync() {
                    this.d.LIZ(this);
                }

                @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                public final void release() {
                    TTVideoEngine tTVideoEngine = this.g;
                    if (tTVideoEngine != null) {
                        tTVideoEngine.release();
                    }
                }

                @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                public final void start() {
                    TTVideoEngine tTVideoEngine = this.g;
                    if (tTVideoEngine != null) {
                        tTVideoEngine.play();
                    }
                }

                @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                public final void stop() {
                    TTVideoEngine tTVideoEngine = this.g;
                    if (tTVideoEngine != null) {
                        tTVideoEngine.stop();
                    }
                }

                @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                public final VideoInfo getVideoInfo() {
                    return new VideoInfo(this.g.getVideoWidth(), this.g.getVideoHeight(), this.g.getDuration());
                }

                @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                public final void LIZLLL() throws Exception {
                    TTVideoEngine tTVideoEngine = new TTVideoEngine(this.b, 0);
                    this.g = tTVideoEngine;
                    if (!tTVideoEngine.isSystemPlayer()) {
                        this.g.setIntOption(4, 1);
                        this.g.setListener(this.h);
                        return;
                    }
                    throw new Exception("create ttVideoEngine failure");
                }

                @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                public final void setDataSource(String str) {
                    TTVideoEngine tTVideoEngine = this.g;
                    if (tTVideoEngine != null) {
                        tTVideoEngine.setLocalURL(str);
                    }
                }

                @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                public final void setLooping(boolean z) {
                    TTVideoEngine tTVideoEngine = this.g;
                    if (tTVideoEngine != null) {
                        tTVideoEngine.setLooping(z);
                    }
                }

                @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                public final void setSurface(Surface surface) {
                    TTVideoEngine tTVideoEngine = this.g;
                    if (tTVideoEngine != null) {
                        tTVideoEngine.setSurface(surface);
                    }
                }

                /* JADX WARN: Type inference failed for: r0v0, types: [X.182r] */
                {
                    super(context);
                    this.h = new VideoEngineListener() { // from class: X.182r
                        @Override // com.ss.ttvideoengine.VideoEngineListener
                        public final void onBufferingUpdate(TTVideoEngine tTVideoEngine, int i) {
                        }

                        @Override // com.ss.ttvideoengine.VideoEngineListener
                        public final /* synthetic */ void onFirstAVSyncFrame(TTVideoEngine tTVideoEngine) {
                            VideoEngineListener.CC.$default$onFirstAVSyncFrame(this, tTVideoEngine);
                        }

                        @Override // com.ss.ttvideoengine.VideoEngineListener
                        public void onLoadStateChanged(TTVideoEngine tTVideoEngine, int i) {
                        }

                        @Override // com.ss.ttvideoengine.VideoEngineListener
                        public void onPlaybackStateChanged(TTVideoEngine tTVideoEngine, int i) {
                        }

                        @Override // com.ss.ttvideoengine.VideoEngineListener
                        public final void onPrepare(TTVideoEngine tTVideoEngine) {
                        }

                        @Override // com.ss.ttvideoengine.VideoEngineListener
                        public final /* synthetic */ void onRefreshSurface(TTVideoEngine tTVideoEngine) {
                            VideoEngineListener.CC.$default$onRefreshSurface(this, tTVideoEngine);
                        }

                        @Override // com.ss.ttvideoengine.VideoEngineListener
                        public final /* synthetic */ int onSetSurface(TTVideoEngine tTVideoEngine, VideoSurface videoSurface, Surface surface) {
                            return VideoEngineListener.CC.$default$onSetSurface(this, tTVideoEngine, videoSurface, surface);
                        }

                        @Override // com.ss.ttvideoengine.VideoEngineListener
                        public final void onStreamChanged(TTVideoEngine tTVideoEngine, int i) {
                        }

                        @Override // com.ss.ttvideoengine.VideoEngineListener
                        public final /* synthetic */ void onVideoSecondFrame(TTVideoEngine tTVideoEngine) {
                            VideoEngineListener.CC.$default$onVideoSecondFrame(this, tTVideoEngine);
                        }

                        @Override // com.ss.ttvideoengine.VideoEngineListener
                        public final void onVideoSizeChanged(TTVideoEngine tTVideoEngine, int i, int i2) {
                        }

                        @Override // com.ss.ttvideoengine.VideoEngineListener
                        public final void onVideoStatusException(int i) {
                        }

                        @Override // com.ss.ttvideoengine.VideoEngineListener
                        public final void onCompletion(TTVideoEngine tTVideoEngine) {
                            C21245917yQ c21245917yQ = this.a;
                            InterfaceC657960Pkd<C658060Pkn<T>> interfaceC657960Pkd = c21245917yQ.c;
                            if (interfaceC657960Pkd != 0) {
                                interfaceC657960Pkd.LIZ(c21245917yQ.a);
                            }
                        }

                        @Override // com.ss.ttvideoengine.VideoEngineListener
                        public final void onPrepared(TTVideoEngine tTVideoEngine) {
                            C21245917yQ c21245917yQ = this.a;
                            InterfaceC657990Pkg<C658060Pkn<T>> interfaceC657990Pkg = c21245917yQ.d;
                            if (interfaceC657990Pkg != 0) {
                                interfaceC657990Pkg.LIZ(c21245917yQ.a);
                            }
                        }

                        @Override // com.ss.ttvideoengine.VideoEngineListener
                        public void onRenderStart(TTVideoEngine tTVideoEngine) {
                            C21245917yQ c21245917yQ = this.a;
                            InterfaceC657980Pkf<C658060Pkn<T>> interfaceC657980Pkf = c21245917yQ.f;
                            if (interfaceC657980Pkf != 0) {
                                interfaceC657980Pkf.LIZ(c21245917yQ.a);
                            }
                        }

                        @Override // com.ss.ttvideoengine.VideoEngineListener
                        public final void onError(Error error) {
                            C21245917yQ c21245917yQ = this.a;
                            InterfaceC657970Pke<C658060Pkn<T>> interfaceC657970Pke = c21245917yQ.e;
                            if (interfaceC657970Pke != 0) {
                                interfaceC657970Pke.LIZ(error.code, error.internalCode, error.description, c21245917yQ.a);
                            }
                        }
                    };
                    this.b = context;
                }
            });
            IMLog.i("use TTEnginePlayerImpl");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.ai.mar4.alp.alp4", "inplacon25", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            this.b = new C2354571GzU(c2339031GaQ, new C1FRC());
            IMLog.i("use DefaultSystemPlayer");
        }
        try {
            if (IMAlphaVideoVibrateExp.LIZ()) {
                this.c = new C21549119Ew();
                IMLog.i("mVibrateController create success");
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.bu.cha.msgcell.vh.ai.mar4.alp.alp4", "inplacon25", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            IMLog.e("mVibrateController create fail", e2);
        }
        C2354571GzU c2354571GzU = this.b;
        if (c2354571GzU != null) {
            c2354571GzU.h = interfaceC21407118jK;
            c2354571GzU.LIZIZ(interfaceC21406918jI);
            this.b.LJFF(new InterfaceC2335641GNz() { // from class: X.19Ey
                @Override // X.InterfaceC2335641GNz
                public final void onProgress(long j) {
                }
            }, 300L);
        }
    }
}
