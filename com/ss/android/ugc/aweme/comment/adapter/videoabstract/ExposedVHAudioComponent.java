package com.ss.android.ugc.aweme.comment.adapter.videoabstract;

import X.C1050390dKc;
import X.C1053160dP5;
import X.C1053950dQM;
import X.C1063240dfL;
import X.C1063490dfk;
import X.C1063510dfm;
import X.C1063530dfo;
import X.C1063560dfr;
import X.C1063650dg0;
import X.C14J8;
import X.InterfaceC1052840dOZ;
import X.InterfaceC1063680dg3;
import X.InterfaceC1076570e0q;
import Y.AObjectS162S0100000_24;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.toast.DuxToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.adapter.videoabstract.ExposedVHAudioComponent;
import com.ss.android.ugc.aweme.comment.audiocomment.ui.CommentAudioView;
import com.ss.android.ugc.aweme.comment.model.AudioCommentPlayStateModel;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentAudioStruct;
import com.ss.android.ugc.aweme.comment.model.CommentViewHolderParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.ui.ViewStubDelegate;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.player.sdk.smart.ISmartVolumeService;
import com.ss.ttvideoengine.VideoEngineCallback;
import com.ss.ttvideoengine.model.IVideoModel;
import com.ss.ttvideoengine.model.VideoModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ExposedVHAudioComponent {
    public final Context LIZ;
    public final boolean LIZIZ;
    public ViewStubDelegate<CommentAudioView> LIZJ;
    public CommentAudioView LIZLLL;
    public String LJ;
    public VideoModel LJFF;
    public Comment LJI;
    public String LJII;
    public CommentRoot<?> LJIIIIZZ;
    public InterfaceC1052840dOZ LJIIIZ;
    public String LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;
    public final Lazy LJIILIIL;
    public final Lazy LJIILJJIL;
    public final Lazy LJIILL;
    public final C1063650dg0 LJIILLIIL;
    public final AObjectS162S0100000_24 LJIIZILJ;

    public final C14J8 LIZLLL() {
        return (C14J8) this.LJIIJJI.getValue();
    }

    public final void LJI() {
        InterfaceC1052840dOZ interfaceC1052840dOZ = this.LJIIIZ;
        if (interfaceC1052840dOZ != null) {
            interfaceC1052840dOZ.LLILLIZIL(new C1053950dQM(this.LJII));
        }
    }

    public final void LJ() {
        Context context = this.LIZ;
        DuxToast.showToast(context, context.getResources().getString(R.string.__res_0x7f110933), 0);
        CommentAudioView commentAudioView = this.LIZLLL;
        if (commentAudioView != null) {
            commentAudioView.LIZJ();
        }
        LJI();
    }

    public final void LJFF() {
        String awemeId;
        if (!LIZLLL().LJI()) {
            CommentService.LIZ.getClass();
            CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
            Context context = this.LIZ;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            AudioCommentPlayStateModel audioCommentPlayStateModel = new AudioCommentPlayStateModel(2, null, null);
            audioCommentPlayStateModel.LJIIJJI();
            commentServiceLLLL.LLJJIJIL((FragmentActivity) context, audioCommentPlayStateModel);
            this.LJIILLIIL.LJFF = false;
        } else {
            this.LJIILLIIL.LJFF = true;
        }
        InterfaceC1052840dOZ interfaceC1052840dOZ = this.LJIIIZ;
        if (interfaceC1052840dOZ != null) {
            interfaceC1052840dOZ.B(new C1053950dQM(this.LJII));
        }
        C1063530dfo.LIZLLL(this.LJIIJ);
        Comment comment = this.LJI;
        if (comment != null && (awemeId = comment.getAwemeId()) != null) {
            float targetLoudness = ISmartVolumeService.CC.get().getTargetLoudness(awemeId, LiveAudienceAvatarConfig.DEFAULT);
            VideoModel videoModel = this.LJFF;
            if (videoModel != null) {
                LIZLLL().LJIIJJI(videoModel, targetLoudness);
            }
        }
    }

    public final void LIZ(Comment comment) {
        CommentAudioView commentAudioView;
        Integer numValueOf;
        Integer numValueOf2;
        CommentViewHolderParam commentViewHolderParam;
        CommentViewHolderParam commentViewHolderParam2;
        this.LJI = comment;
        CommentAudioStruct commentAudio = comment.getCommentAudio();
        if (commentAudio != null) {
            this.LJ = commentAudio.getVid();
            if (!this.LIZIZ) {
                if (LIZLLL().c.isReleased()) {
                    C14J8 c14j8LIZLLL = LIZLLL();
                    c14j8LIZLLL.c = c14j8LIZLLL.LIZLLL();
                }
                C14J8 c14j8LIZLLL2 = LIZLLL();
                VideoEngineCallback videoEngineCallback = (VideoEngineCallback) this.LJIILJJIL.getValue();
                c14j8LIZLLL2.getClass();
                Intrinsics.checkNotNullParameter(videoEngineCallback, "videoEngineCallback");
                c14j8LIZLLL2.c.setVideoEngineCallback(videoEngineCallback);
                String content = commentAudio.getContent();
                if (content != null) {
                    if (commentAudio.isLocal()) {
                        C14J8 c14j8LIZLLL3 = LIZLLL();
                        c14j8LIZLLL3.getClass();
                        c14j8LIZLLL3.c.setLocalURL(content);
                    } else {
                        VideoModel videoModel = C1053160dP5.LJFF(content);
                        this.LJFF = videoModel;
                        C14J8 c14j8LIZLLL4 = LIZLLL();
                        c14j8LIZLLL4.getClass();
                        Intrinsics.checkNotNullParameter(videoModel, "videoModel");
                        c14j8LIZLLL4.c.setVideoModel((IVideoModel) videoModel);
                    }
                }
            }
            ViewStubDelegate<CommentAudioView> viewStubDelegate = this.LIZJ;
            if (viewStubDelegate != null) {
                commentAudioView = (CommentAudioView) viewStubDelegate.LIZJ();
            } else {
                commentAudioView = null;
            }
            this.LIZLLL = commentAudioView;
            if (commentAudioView != null) {
                commentAudioView.LIZ(C1053160dP5.LJ(commentAudio), (InterfaceC1076570e0q) this.LJIILL.getValue(), (C1063510dfm) this.LJIILIIL.getValue(), (C1063560dfr) this.LJIIL.getValue());
            }
            Comment comment2 = this.LJI;
            if (comment2 != null && (commentViewHolderParam2 = comment2.getCommentViewHolderParam()) != null) {
                numValueOf = Integer.valueOf(commentViewHolderParam2.LIZ());
            } else {
                numValueOf = null;
            }
            Comment comment3 = this.LJI;
            if (comment3 != null && (commentViewHolderParam = comment3.getCommentViewHolderParam()) != null) {
                numValueOf2 = Integer.valueOf(commentViewHolderParam.LIZIZ());
            } else {
                numValueOf2 = null;
            }
            if (numValueOf != null && numValueOf.intValue() > 0 && numValueOf2 != null && numValueOf2.intValue() > 0) {
                LIZLLL().c.setStartTime(numValueOf.intValue());
                CommentAudioView commentAudioView2 = this.LIZLLL;
                if (commentAudioView2 != null) {
                    commentAudioView2.setPlayStatus(numValueOf.intValue() / numValueOf2.intValue());
                }
            }
            Context context = this.LIZ;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            FragmentActivity fragmentActivity = (FragmentActivity) context;
            C1050390dKc c1050390dKcLIZ = C1063240dfL.LIZ(fragmentActivity);
            AObjectS162S0100000_24 observer = this.LJIIZILJ;
            c1050390dKcLIZ.getClass();
            Intrinsics.checkNotNullParameter(observer, "observer");
            c1050390dKcLIZ.k.observe(fragmentActivity, observer);
            ViewStubDelegate<CommentAudioView> viewStubDelegate2 = this.LIZJ;
            if (viewStubDelegate2 != null) {
                viewStubDelegate2.LJII(0);
                if (Unit.INSTANCE != null) {
                    return;
                }
            }
        }
        this.LJ = "";
        this.LJFF = null;
        ViewStubDelegate<CommentAudioView> viewStubDelegate3 = this.LIZJ;
        if (viewStubDelegate3 != null && viewStubDelegate3.LIZJ) {
            viewStubDelegate3.LJII(8);
        }
    }

    public ExposedVHAudioComponent(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = z;
        this.LJIIJ = "";
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 250));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 249));
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 248));
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 251));
        this.LJIILL = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 247));
        this.LJIILLIIL = new C1063650dg0(new InterfaceC1063680dg3() { // from class: X.0dfw
            @Override // X.InterfaceC1063680dg3
            public void onEvent(long j) {
                Long duration;
                CommentAudioStruct commentAudio;
                Long lValueOf = Long.valueOf(j);
                ExposedVHAudioComponent exposedVHAudioComponent = this.LIZ;
                CommentRoot<?> commentRoot = exposedVHAudioComponent.LJIIIIZZ;
                Comment comment = exposedVHAudioComponent.LJI;
                if (comment != null && (commentAudio = comment.getCommentAudio()) != null) {
                    duration = commentAudio.getDuration();
                } else {
                    duration = null;
                }
                C1063490dfk.LIZLLL(lValueOf, commentRoot, comment, "consumption", duration);
            }
        });
        this.LJIIZILJ = new AObjectS162S0100000_24(this, 22);
    }

    public final void LIZJ(boolean z, boolean z2, boolean z3) {
        CommentAudioStruct commentAudio;
        CommentAudioStruct commentAudio2;
        InterfaceC1052840dOZ interfaceC1052840dOZ;
        CommentViewHolderParam commentViewHolderParam;
        this.LJIILLIIL.LIZJ();
        LIZLLL().LJIIL();
        Comment comment = this.LJI;
        if (comment != null && (commentViewHolderParam = comment.getCommentViewHolderParam()) != null) {
            commentViewHolderParam.LJII(0);
        }
        if (z) {
            LJI();
        }
        if (z2 && (interfaceC1052840dOZ = this.LJIIIZ) != null) {
            interfaceC1052840dOZ.h();
        }
        Long duration = null;
        if (z3) {
            CommentRoot<?> commentRoot = this.LJIIIIZZ;
            Comment comment2 = this.LJI;
            if (comment2 != null && (commentAudio2 = comment2.getCommentAudio()) != null) {
                duration = commentAudio2.getDuration();
            }
            C1063490dfk.LIZ(commentRoot, comment2, duration, "consumption");
            return;
        }
        String str = this.LJII;
        CommentRoot<?> commentRoot2 = this.LJIIIIZZ;
        Comment comment3 = this.LJI;
        if (comment3 != null && (commentAudio = comment3.getCommentAudio()) != null) {
            duration = commentAudio.getDuration();
        }
        C1063490dfk.LJ(comment3, commentRoot2, duration, str, "consumption");
    }

    public static void LIZIZ(ExposedVHAudioComponent exposedVHAudioComponent, boolean z, boolean z2, boolean z3, boolean z4, int i) {
        InterfaceC1052840dOZ interfaceC1052840dOZ;
        if ((i & 4) != 0) {
            z3 = true;
        }
        if ((i & 8) != 0) {
            z4 = true;
        }
        exposedVHAudioComponent.LJIILLIIL.LIZ(z3);
        exposedVHAudioComponent.LIZLLL().LJIIIIZZ(z4);
        if (z) {
            exposedVHAudioComponent.LJI();
        }
        if (z2 && (interfaceC1052840dOZ = exposedVHAudioComponent.LJIIIZ) != null) {
            interfaceC1052840dOZ.h();
        }
    }
}
