package com.ss.android.ugc.aweme.comment.audiocomment.keyboard;

import X.C1037840d0N;
import X.C1050390dKc;
import X.C1053950dQM;
import X.C1055690dTA;
import X.C1056400dUJ;
import X.C1063070df4;
import X.C1063090df6;
import X.C1063230dfK;
import X.C1063240dfL;
import X.C1063490dfk;
import X.C1063530dfo;
import X.C1063650dg0;
import X.C1069860dq1;
import X.C14J8;
import X.InterfaceC1037010cz2;
import X.InterfaceC1052840dOZ;
import X.InterfaceC1063680dg3;
import X.InterfaceC1068970doa;
import X.InterfaceC1076560e0p;
import X.InterfaceC1076570e0q;
import X.InterfaceC1076580e0r;
import Y.ACListenerS61S0100000_24;
import Y.AObjectS162S0100000_24;
import android.media.AudioManager;
import android.media.AudioRecordingConfiguration;
import android.os.Build;
import android.view.Surface;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.audiocomment.keyboard.AudioCommentPreviewModule2;
import com.ss.android.ugc.aweme.comment.audiocomment.ui.CommentAudioView;
import com.ss.android.ugc.aweme.comment.input.InputContent;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.BaseCmtInputModule;
import com.ss.android.ugc.aweme.comment.model.AudioCommentPlayStateModel;
import com.ss.android.ugc.aweme.comment.model.AudioModel;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.ui.ViewStubDelegate;
import com.ss.texturerender.VideoSurface;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineCallback;
import com.ss.ttvideoengine.utils.Error;
import java.io.File;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS549S0200000_24;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes18.dex */
public final class AudioCommentPreviewModule2 extends BaseCmtInputModule<C1063070df4, C1063090df6> implements InterfaceC1037010cz2, InterfaceC1076560e0p {

    /* renamed from: m, reason: collision with root package name */
    public ViewStubDelegate<View> f8959m;
    public final AudioManager n;
    public final C1063650dg0 o;
    public final Lazy p;
    public CommentAudioView q;
    public View r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final C1069860dq1 f8960t;
    public final Lazy u;
    public final AObjectS162S0100000_24 v;

    @Override // X.InterfaceC1076560e0p
    public final void LJIILJJIL() {
    }

    @Override // X.InterfaceC1076560e0p
    public final void LJI() {
        LJJIJIIJI(true, false, true);
    }

    @Override // X.InterfaceC1076560e0p
    public final View.OnClickListener LJIIL() {
        return new ACListenerS61S0100000_24(this, 43);
    }

    @Override // X.InterfaceC1076560e0p
    public final boolean LJ() {
        return LJJIJIIJIL().LJII();
    }

    @Override // X.InterfaceC1076560e0p
    public final boolean LJIILL() {
        return LJJIJIIJIL().LJI();
    }

    @Override // X.InterfaceC1076560e0p
    public final float LJIJ() {
        return LJJIJIIJIL().LJFF();
    }

    public final C14J8 LJJIJIIJIL() {
        return (C14J8) this.p.getValue();
    }

    public final void LJJIJIL() {
        C1055690dTA c1055690dTA = this.e;
        InterfaceC1052840dOZ interfaceC1052840dOZ = c1055690dTA.c;
        if (interfaceC1052840dOZ != null) {
            interfaceC1052840dOZ.LLILLIZIL(new C1053950dQM(c1055690dTA.q));
        }
    }

    @Override // X.InterfaceC1076560e0p
    public final boolean isDraggable() {
        if (!LJJIJIIJIL().LJI() && !LJJIJIIJIL().LJII()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1076560e0p
    public final void LJIIZILJ() {
        if (!LJJIJIIJIL().LJI()) {
            CommentService.LIZ.getClass();
            CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
            FragmentActivity fragmentActivity = this.e.b;
            Intrinsics.checkNotNull(fragmentActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            AudioCommentPlayStateModel audioCommentPlayStateModel = new AudioCommentPlayStateModel(2, null, null);
            audioCommentPlayStateModel.LJIIJJI();
            commentServiceLLLL.LLJJIJIL(fragmentActivity, audioCommentPlayStateModel);
            this.o.LJFF = false;
        } else {
            this.o.LJFF = true;
        }
        C1055690dTA c1055690dTA = this.e;
        InterfaceC1052840dOZ interfaceC1052840dOZ = c1055690dTA.c;
        if (interfaceC1052840dOZ != null) {
            interfaceC1052840dOZ.B(new C1053950dQM(c1055690dTA.q));
        }
        C1063530dfo.LIZLLL("input_preview");
        LJJIJIIJIL().LJIIIZ();
    }

    @Override // X.InterfaceC1037010cz2
    public final void mI0() {
        AudioModel audioModel;
        File fileLIZIZ;
        AudioManager audioManager;
        if (Build.VERSION.SDK_INT >= 24 && (audioManager = this.n) != null) {
            audioManager.unregisterAudioRecordingCallback((AudioManager.AudioRecordingCallback) this.u.getValue());
        }
        LJJIJIIJIL().LJIIL();
        LJJIJIL();
        InputContent inputContentLJI = this.e.LJI();
        if (inputContentLJI != null && (audioModel = inputContentLJI.LJII) != null && (fileLIZIZ = audioModel.LIZIZ()) != null && fileLIZIZ.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileLIZIZ);
        }
        InputContent inputContentLJI2 = this.e.LJI();
        if (inputContentLJI2 != null) {
            inputContentLJI2.LIZ();
        }
        C14J8 c14j8LJJIJIIJIL = LJJIJIIJIL();
        c14j8LJJIJIIJIL.LIZIZ();
        c14j8LJJIJIIJIL.c.release();
        c14j8LJJIJIIJIL.e = null;
        View view = this.r;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    @Override // X.InterfaceC1076560e0p
    public final void LJIIJ(float f) {
        this.o.LJFF = true;
        C1055690dTA c1055690dTA = this.e;
        InterfaceC1052840dOZ interfaceC1052840dOZ = c1055690dTA.c;
        if (interfaceC1052840dOZ != null) {
            interfaceC1052840dOZ.B(new C1053950dQM(c1055690dTA.q));
        }
        LJJIJIIJIL().LJIIJ(f);
        C14J8 c14j8LJJIJIIJIL = LJJIJIIJIL();
        c14j8LJJIJIIJIL.c.prepare();
        c14j8LJJIJIIJIL.e = null;
        LJJIJIIJIL().LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final void LJJII(View rootView) {
        View viewLIZJ;
        CommentAudioView commentAudioView;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.LJJII(rootView);
        ViewStubDelegate<View> viewStubDelegateLIZ = C1037840d0N.LIZ(R.id._4q__res_0x7f0ac760, rootView, false);
        if (viewStubDelegateLIZ != null) {
            viewStubDelegateLIZ.LJII(8);
        } else {
            viewStubDelegateLIZ = null;
        }
        this.f8959m = viewStubDelegateLIZ;
        if (viewStubDelegateLIZ != null) {
            viewLIZJ = viewStubDelegateLIZ.LIZJ();
        } else {
            viewLIZJ = null;
        }
        this.r = viewLIZJ;
        ViewStubDelegate<View> viewStubDelegate = this.f8959m;
        if (viewStubDelegate != null) {
            commentAudioView = (CommentAudioView) viewStubDelegate.LIZLLL(R.id.lwq);
        } else {
            commentAudioView = null;
        }
        this.q = commentAudioView;
        C14J8 c14j8LJJIJIIJIL = LJJIJIIJIL();
        C1069860dq1 videoEngineCallback = this.f8960t;
        c14j8LJJIJIIJIL.getClass();
        Intrinsics.checkNotNullParameter(videoEngineCallback, "videoEngineCallback");
        c14j8LJJIJIIJIL.c.setVideoEngineCallback(videoEngineCallback);
        C1050390dKc c1050390dKcLIZ = C1063240dfL.LIZ(this.e.b);
        Fragment fragment = this.e.e;
        AObjectS162S0100000_24 observer = this.v;
        c1050390dKcLIZ.getClass();
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (fragment != null) {
            c1050390dKcLIZ.k.observe(fragment, observer);
        }
        this.a.gl1(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.comment.audiocomment.keyboard.AudioCommentPreviewModule2$initView$2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1063070df4) obj).LIZ;
            }
        }, new AudioCommentPreviewModule2$initView$3(this, null));
        this.a.gl1(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.comment.audiocomment.keyboard.AudioCommentPreviewModule2$initView$4
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1063070df4) obj).LIZIZ;
            }
        }, new AudioCommentPreviewModule2$initView$5(this, null));
    }

    @Override // X.InterfaceC1076560e0p
    public final void LJIIIIZZ(boolean z, boolean z2) {
        LJJIJ(this, z, false, z2, false, 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.0dq1] */
    public AudioCommentPreviewModule2(final C1055690dTA inputContext, C1063090df6 viewModel) {
        super(inputContext, viewModel);
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Fragment fragment = inputContext.e;
        if (fragment != null) {
            C1056400dUJ.LIZLLL(InterfaceC1037010cz2.class, this, fragment);
        }
        this.n = (AudioManager) inputContext.b.getSystemService("audio");
        this.o = new C1063650dg0(new InterfaceC1063680dg3() { // from class: X.0dfH
            @Override // X.InterfaceC1063680dg3
            public void onEvent(long j) {
                Long lLIZ;
                AudioModel audioModel;
                Long lValueOf = Long.valueOf(j);
                C1055690dTA c1055690dTA = inputContext;
                CommentRoot<?> commentRoot = c1055690dTA.d;
                InputContent inputContentLJI = c1055690dTA.LJI();
                if (inputContentLJI != null && (audioModel = inputContentLJI.LJII) != null) {
                    lLIZ = audioModel.LIZ();
                } else {
                    lLIZ = null;
                }
                C1063490dfk.LIZLLL(lValueOf, commentRoot, null, "preview", lLIZ);
            }
        });
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS549S0200000_24(inputContext, this, 18));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(inputContext, 281));
        this.f8960t = new VideoEngineCallback() { // from class: X.0dq1
            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ String getEncryptedLocalTime() {
                return VideoEngineCallback.CC.$default$getEncryptedLocalTime(this);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onABRPredictBitrate(int i, int i2) {
                VideoEngineCallback.CC.$default$onABRPredictBitrate(this, i, i2);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onAVBadInterlaced(Map map) {
                VideoEngineCallback.CC.$default$onAVBadInterlaced(this, map);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onBufferEnd(int i) {
                VideoEngineCallback.CC.$default$onBufferEnd(this, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onBufferStart(int i, int i2, int i3) {
                VideoEngineCallback.CC.$default$onBufferStart(this, i, i2, i3);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onBufferingUpdate(TTVideoEngine tTVideoEngine, int i) {
                VideoEngineCallback.CC.$default$onBufferingUpdate(this, tTVideoEngine, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onCurrentPlaybackTimeUpdate(TTVideoEngine tTVideoEngine, int i) {
                VideoEngineCallback.CC.$default$onCurrentPlaybackTimeUpdate(this, tTVideoEngine, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onError(Error error) {
                VideoEngineCallback.CC.$default$onError(this, error);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onFirstAVSyncFrame(TTVideoEngine tTVideoEngine) {
                VideoEngineCallback.CC.$default$onFirstAVSyncFrame(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onFirstFrameAfterSurfaceChanged(TTVideoEngine tTVideoEngine) {
                VideoEngineCallback.CC.$default$onFirstFrameAfterSurfaceChanged(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onFrameAboutToBeRendered(TTVideoEngine tTVideoEngine, int i, long j, long j2, Map map) {
                VideoEngineCallback.CC.$default$onFrameAboutToBeRendered(this, tTVideoEngine, i, j, j2, map);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onFrameDraw(int i, Map map) {
                VideoEngineCallback.CC.$default$onFrameDraw(this, i, map);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onInfoIdChanged(int i) {
                VideoEngineCallback.CC.$default$onInfoIdChanged(this, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onLoadStateChanged(TTVideoEngine tTVideoEngine, int i) {
                VideoEngineCallback.CC.$default$onLoadStateChanged(this, tTVideoEngine, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onPrepare(TTVideoEngine tTVideoEngine) {
                VideoEngineCallback.CC.$default$onPrepare(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onPrepared(TTVideoEngine tTVideoEngine) {
                VideoEngineCallback.CC.$default$onPrepared(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onReadyForDisplay(TTVideoEngine tTVideoEngine) {
                VideoEngineCallback.CC.$default$onReadyForDisplay(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onRefreshSurface(TTVideoEngine tTVideoEngine) {
                VideoEngineCallback.CC.$default$onRefreshSurface(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onRenderStart(TTVideoEngine tTVideoEngine) {
                VideoEngineCallback.CC.$default$onRenderStart(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onSARChanged(int i, int i2) {
                VideoEngineCallback.CC.$default$onSARChanged(this, i, i2);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ int onSetSurface(TTVideoEngine tTVideoEngine, VideoSurface videoSurface, Surface surface) {
                return VideoEngineCallback.CC.$default$onSetSurface(this, tTVideoEngine, videoSurface, surface);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onStreamChanged(TTVideoEngine tTVideoEngine, int i) {
                VideoEngineCallback.CC.$default$onStreamChanged(this, tTVideoEngine, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onVideoEngineAutoReleased(TTVideoEngine tTVideoEngine, int i) {
                VideoEngineCallback.CC.$default$onVideoEngineAutoReleased(this, tTVideoEngine, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onVideoSecondFrame(TTVideoEngine tTVideoEngine) {
                VideoEngineCallback.CC.$default$onVideoSecondFrame(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onVideoSizeChanged(TTVideoEngine tTVideoEngine, int i, int i2) {
                VideoEngineCallback.CC.$default$onVideoSizeChanged(this, tTVideoEngine, i, i2);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onVideoStatusException(int i) {
                VideoEngineCallback.CC.$default$onVideoStatusException(this, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onVideoStreamBitrateChanged(Resolution resolution, int i) {
                VideoEngineCallback.CC.$default$onVideoStreamBitrateChanged(this, resolution, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onVideoURLRouteFailed(Error error, String str) {
                VideoEngineCallback.CC.$default$onVideoURLRouteFailed(this, error, str);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final void onCompletion(TTVideoEngine tTVideoEngine) {
                Long lLIZ;
                AudioModel audioModel;
                C1055690dTA c1055690dTA = inputContext;
                CommentRoot<?> commentRoot = c1055690dTA.d;
                InputContent inputContentLJI = c1055690dTA.LJI();
                if (inputContentLJI != null && (audioModel = inputContentLJI.LJII) != null) {
                    lLIZ = audioModel.LIZ();
                } else {
                    lLIZ = null;
                }
                C1063490dfk.LIZ(commentRoot, null, lLIZ, "preview");
                this.o.LIZJ();
                this.LJJIJIL();
                this.LJJIJIIJIL().LIZIZ();
                CommentAudioView commentAudioView = this.q;
                if (commentAudioView != null) {
                    commentAudioView.LIZLLL();
                }
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final void onPlaybackStateChanged(TTVideoEngine tTVideoEngine, int i) {
                AudioCommentPreviewModule2 audioCommentPreviewModule2;
                CommentAudioView commentAudioView;
                if (i != 0) {
                    if (i != 1) {
                        if (i == 2 && (commentAudioView = (audioCommentPreviewModule2 = this).q) != null) {
                            commentAudioView.setPlayStatus(audioCommentPreviewModule2.LJJIJIIJIL().LJFF());
                            return;
                        }
                        return;
                    }
                    this.o.LIZIZ();
                    CommentAudioView commentAudioView2 = this.q;
                    if (commentAudioView2 == null) {
                        return;
                    }
                    commentAudioView2.LJ();
                    return;
                }
                CommentAudioView commentAudioView3 = this.q;
                if (commentAudioView3 == null) {
                    return;
                }
                commentAudioView3.LIZLLL();
            }
        };
        this.u = LazyKt__LazyJVMKt.lazy(new Function0<C1063230dfK>() { // from class: com.ss.android.ugc.aweme.comment.audiocomment.keyboard.AudioCommentPreviewModule2$mAudioRecordingChangedListener$2
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r1v0, types: [X.0dfK] */
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C1063230dfK invoke() {
                final AudioCommentPreviewModule2 audioCommentPreviewModule2 = this.this$0;
                return new AudioManager.AudioRecordingCallback() { // from class: X.0dfK
                    @Override // android.media.AudioManager.AudioRecordingCallback
                    public final void onRecordingConfigChanged(List<AudioRecordingConfiguration> list) {
                        if (audioCommentPreviewModule2.LJJIJIIJIL().LJII() || audioCommentPreviewModule2.LJJIJIIJIL().LJI()) {
                            AudioCommentPreviewModule2.LJJIJ(audioCommentPreviewModule2, false, true, false, false, 12);
                        }
                    }
                };
            }
        });
        this.v = new AObjectS162S0100000_24(this, 25);
    }

    public final void LJJIJIIJI(boolean z, boolean z2, boolean z3) {
        Long lLIZ;
        AudioModel audioModel;
        Long lLIZ2;
        AudioModel audioModel2;
        InterfaceC1052840dOZ interfaceC1052840dOZ;
        this.o.LIZJ();
        LJJIJIIJIL().LJIIL();
        if (z) {
            LJJIJIL();
        }
        if (z2 && (interfaceC1052840dOZ = this.e.c) != null) {
            interfaceC1052840dOZ.h();
        }
        if (z3) {
            C1055690dTA c1055690dTA = this.e;
            CommentRoot<?> commentRoot = c1055690dTA.d;
            InputContent inputContentLJI = c1055690dTA.LJI();
            if (inputContentLJI != null && (audioModel2 = inputContentLJI.LJII) != null) {
                lLIZ2 = audioModel2.LIZ();
            } else {
                lLIZ2 = null;
            }
            C1063490dfk.LIZ(commentRoot, null, lLIZ2, "preview");
            return;
        }
        C1055690dTA c1055690dTA2 = this.e;
        String str = c1055690dTA2.q;
        CommentRoot<?> commentRoot2 = c1055690dTA2.d;
        InputContent inputContentLJI2 = c1055690dTA2.LJI();
        if (inputContentLJI2 != null && (audioModel = inputContentLJI2.LJII) != null) {
            lLIZ = audioModel.LIZ();
        } else {
            lLIZ = null;
        }
        C1063490dfk.LJ(null, commentRoot2, lLIZ, str, "preview");
    }

    @Override // X.InterfaceC1037010cz2
    public final void gG0(File audioFile, final List<Float> finalWaveList, final Long l) {
        AudioManager audioManager;
        CommentAudioView commentAudioView;
        Intrinsics.checkNotNullParameter(audioFile, "audioFile");
        Intrinsics.checkNotNullParameter(finalWaveList, "finalWaveList");
        View view = this.r;
        if (view != null) {
            view.setVisibility(0);
        }
        InputContent inputContentLJI = this.e.LJI();
        if (inputContentLJI != null) {
            InputContent.LJI(inputContentLJI, null, null, null, new AudioModel(audioFile, finalWaveList, l), null, null, 119);
        }
        C14J8 c14j8LJJIJIIJIL = LJJIJIIJIL();
        String absolutePath = audioFile.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        c14j8LJJIJIIJIL.getClass();
        c14j8LJJIJIIJIL.c.setLocalURL(absolutePath);
        C14J8 c14j8LJJIJIIJIL2 = LJJIJIIJIL();
        c14j8LJJIJIIJIL2.c.prepare();
        c14j8LJJIJIIJIL2.e = null;
        CommentAudioView commentAudioView2 = this.q;
        if (commentAudioView2 != null) {
            commentAudioView2.LIZ(new InterfaceC1068970doa() { // from class: X.0dfI
                @Override // X.InterfaceC1068970doa
                public final List<Float> LIZ() {
                    return finalWaveList;
                }

                @Override // X.InterfaceC1068970doa
                public final Long getDuration() {
                    return l;
                }
            }, (InterfaceC1076570e0q) this.s.getValue(), this, new InterfaceC1076580e0r() { // from class: X.0dfJ
                @Override // X.InterfaceC1076580e0r
                public final void LIZ() {
                    Long lLIZ;
                    AudioModel audioModel;
                    C1055690dTA c1055690dTA = this.LIZ.e;
                    String str = c1055690dTA.q;
                    CommentRoot<?> commentRoot = c1055690dTA.d;
                    InputContent inputContentLJI2 = c1055690dTA.LJI();
                    if (inputContentLJI2 != null && (audioModel = inputContentLJI2.LJII) != null) {
                        lLIZ = audioModel.LIZ();
                    } else {
                        lLIZ = null;
                    }
                    C1063490dfk.LIZJ(new C1063550dfq(str, commentRoot, null, "pause", "preview", lLIZ, null, null, 192));
                }

                @Override // X.InterfaceC1076580e0r
                public final void LIZJ(boolean z) {
                    Long lLIZ;
                    AudioModel audioModel;
                    C1055690dTA c1055690dTA = this.LIZ.e;
                    String str = c1055690dTA.q;
                    CommentRoot<?> commentRoot = c1055690dTA.d;
                    InputContent inputContentLJI2 = c1055690dTA.LJI();
                    if (inputContentLJI2 != null && (audioModel = inputContentLJI2.LJII) != null) {
                        lLIZ = audioModel.LIZ();
                    } else {
                        lLIZ = null;
                    }
                    C1063490dfk.LIZJ(new C1063550dfq(str, commentRoot, null, "start", "preview", lLIZ, null, Boolean.valueOf(z), 64));
                }

                @Override // X.InterfaceC1076580e0r
                public final void LIZIZ(long j, String direction) {
                    Intrinsics.checkNotNullParameter(direction, "direction");
                    C1063490dfk.LJI(null, this.LIZ.e.d, Long.valueOf(Math.abs(j)), "preview", direction);
                }
            });
        }
        if (LJJIJIIJIL().LJI() && (commentAudioView = this.q) != null) {
            commentAudioView.setPlayStatus(LJJIJIIJIL().LJFF());
        }
        if (Build.VERSION.SDK_INT >= 24 && (audioManager = this.n) != null) {
            audioManager.registerAudioRecordingCallback((AudioManager.AudioRecordingCallback) this.u.getValue(), ThreadUtils.getMainThreadHandler());
        }
    }

    public static void LJJIJ(AudioCommentPreviewModule2 audioCommentPreviewModule2, boolean z, boolean z2, boolean z3, boolean z4, int i) {
        InterfaceC1052840dOZ interfaceC1052840dOZ;
        if ((i & 4) != 0) {
            z3 = true;
        }
        if ((i & 8) != 0) {
            z4 = true;
        }
        audioCommentPreviewModule2.o.LIZ(z3);
        audioCommentPreviewModule2.LJJIJIIJIL().LJIIIIZZ(z4);
        if (z) {
            audioCommentPreviewModule2.LJJIJIL();
        }
        if (z2 && (interfaceC1052840dOZ = audioCommentPreviewModule2.e.c) != null) {
            interfaceC1052840dOZ.h();
        }
    }
}
