package com.ss.android.ugc.aweme.comment.commentlist.inputcontainer.inputbar.image;

import X.AbstractC1047660dGD;
import X.AbstractC1051160dLr;
import X.C1038650d1g;
import X.C1038870d22;
import X.C1038920d27;
import X.C1039090d2O;
import X.C1039110d2Q;
import X.C1041280d5v;
import X.C1043750d9u;
import X.C1046000dDX;
import X.C1047110dFK;
import X.C1047380dFl;
import X.C1047690dGG;
import X.C1050390dKc;
import X.C1051420dMH;
import X.C1051480dMN;
import X.C1052020dNF;
import X.C1053000dOp;
import X.C1055180dSL;
import X.C1056400dUJ;
import X.C1063240dfL;
import X.C508400Jpz;
import X.InterfaceC1039100d2P;
import X.InterfaceC1047300dFd;
import X.InterfaceC1047440dFr;
import X.InterfaceC1049520dJD;
import Y.AObjectS162S0100000_24;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.capture.CommentScreenshotPopviewManager;
import com.ss.android.ugc.aweme.comment.experiment.CommentScreenshotSettings;
import com.ss.android.ugc.aweme.comment.experiment.ScreenshotGuideConfig;
import com.ss.android.ugc.aweme.comment.input.InputContent;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.ImageModel;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.settings.CommentControlUtil;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentInputBarImageModule extends C1038650d1g<C1038870d22, C1038920d27<C1038870d22>> {
    public final C1047690dGG e;
    public ImageView f;
    public boolean g;
    public final Lazy h;
    public final InterfaceC1049520dJD i;

    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final void LJJII(View rootView) {
        ImageView imageView;
        View viewSy;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.LJJII(rootView);
        C1039090d2O c1039090d2O = InterfaceC1039100d2P.LLZLI;
        Fragment fragment = this.e.e;
        c1039090d2O.getClass();
        InterfaceC1039100d2P interfaceC1039100d2PLIZ = C1039090d2O.LIZ(fragment);
        if (interfaceC1039100d2PLIZ != null && (viewSy = interfaceC1039100d2PLIZ.sy()) != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewSy, R.id.iv_image);
        } else {
            imageView = null;
        }
        this.f = imageView;
        C1047690dGG c1047690dGG = this.e;
        if (!c1047690dGG.f) {
            if (C1041280d5v.LIZLLL(c1047690dGG.g)) {
                C1039110d2Q.LIZ(this.f, R.drawable.__res_0x7f082c29, R.color.TextPrimary, this.e.g);
            } else {
                C1039110d2Q.LIZ(this.f, R.drawable.__res_0x7f082c29, R.color.__res_0x7f06028c, this.e.g);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x005f, code lost:
    
        if (r1 >= com.ss.android.ugc.aweme.experiment.CommentMultiImageCountSetting.LIZ()) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIJZLJL(final com.ss.android.ugc.aweme.comment.model.ImageModel r8) {
        /*
            r7 = this;
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            boolean r0 = r0.isLogin()
            r4 = 0
            if (r0 != 0) goto L21
            X.0dGG r0 = r7.e
            androidx.fragment.app.FragmentActivity r3 = r0.b
            java.lang.String r2 = r0.getEventType()
            java.lang.String r1 = ""
            if (r2 != 0) goto L18
            r2 = r1
        L18:
            X.0dMI r0 = new X.0dMI
            r0.<init>()
            com.ss.android.ugc.aweme.account.AccountProxyService.showLogin(r3, r2, r1, r4, r0)
            return
        L21:
            if (r8 == 0) goto L72
            X.0dJD r0 = r7.i
            r2 = 1
            r1 = 0
            if (r0 == 0) goto L73
            com.ss.android.ugc.aweme.comment.input.InputContent r0 = r0.Na()
            if (r0 == 0) goto L73
            boolean r0 = r0.LIZIZ()
            if (r0 != r2) goto L73
            X.0dJD r0 = r7.i
            if (r0 == 0) goto L61
            com.ss.android.ugc.aweme.comment.input.InputContent r0 = r0.Na()
            if (r0 == 0) goto L61
            java.util.List<com.ss.android.ugc.aweme.comment.model.ImageModel> r0 = r0.LJFF
            if (r0 == 0) goto L61
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L61
            X.0dJD r0 = r7.i
            if (r0 == 0) goto L5b
            com.ss.android.ugc.aweme.comment.input.InputContent r0 = r0.Na()
            if (r0 == 0) goto L5b
            java.util.List<com.ss.android.ugc.aweme.comment.model.ImageModel> r0 = r0.LJFF
            if (r0 == 0) goto L5b
            int r1 = r0.size()
        L5b:
            int r0 = com.ss.android.ugc.aweme.experiment.CommentMultiImageCountSetting.LIZ()
            if (r1 < r0) goto L73
        L61:
            r1 = 0
            r2 = 0
            java.lang.String r4 = "click_screenshot"
            X.0dJD r5 = r7.i
            kotlin.jvm.internal.ALambdaS549S0200000_24 r6 = new kotlin.jvm.internal.ALambdaS549S0200000_24
            r0 = 24
            r6.<init>(r7, r8, r0)
            r3 = r2
            com.ss.android.ugc.aweme.comment.commentinputmanager.CommentInputManagerExtKt.LJI(r1, r2, r3, r4, r5, r6)
        L72:
            return
        L73:
            r7.LJJIIJ(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.commentlist.inputcontainer.inputbar.image.CommentInputBarImageModule.LJJIIJZLJL(com.ss.android.ugc.aweme.comment.model.ImageModel):void");
    }

    public final void LJJIIJ(ImageModel imageModel) {
        InputContent inputContentNa;
        InputContent inputContentNa2;
        InputContent inputContentNa3;
        List<ImageModel> list;
        InputContent inputContentNa4;
        InputContent inputContentNa5;
        String str;
        String cid;
        Comment replyComment;
        InterfaceC1049520dJD interfaceC1049520dJD = this.i;
        if (interfaceC1049520dJD != null) {
            inputContentNa = interfaceC1049520dJD.Na();
        } else {
            inputContentNa = null;
        }
        if (inputContentNa == null) {
            C1055180dSL c1055180dSLLIZ = C1047380dFl.LIZ(this.e.b);
            CommentRoot<?> commentRoot = this.e.d;
            if (commentRoot != null) {
                str = commentRoot.LIZ;
            } else {
                str = null;
            }
            InterfaceC1049520dJD interfaceC1049520dJD2 = this.i;
            if (interfaceC1049520dJD2 != null && (replyComment = interfaceC1049520dJD2.getReplyComment()) != null) {
                cid = replyComment.getCid();
            } else {
                cid = null;
            }
            InputContent inputContent = new InputContent();
            inputContent.LJFF(CollectionsKt__CollectionsKt.mutableListOf(imageModel));
            c1055180dSLLIZ.DR0(inputContent, str, cid);
        } else {
            InterfaceC1049520dJD interfaceC1049520dJD3 = this.i;
            if (interfaceC1049520dJD3 != null && (inputContentNa3 = interfaceC1049520dJD3.Na()) != null && inputContentNa3.LJFF != null) {
                InterfaceC1049520dJD interfaceC1049520dJD4 = this.i;
                if (interfaceC1049520dJD4 != null && (inputContentNa5 = interfaceC1049520dJD4.Na()) != null) {
                    list = inputContentNa5.LJFF;
                    if (list != null) {
                        list.add(imageModel);
                    }
                } else {
                    list = null;
                }
                InterfaceC1049520dJD interfaceC1049520dJD5 = this.i;
                if (interfaceC1049520dJD5 != null && (inputContentNa4 = interfaceC1049520dJD5.Na()) != null) {
                    InputContent.LJI(inputContentNa4, null, list, null, null, null, null, 125);
                }
            } else {
                InterfaceC1049520dJD interfaceC1049520dJD6 = this.i;
                if (interfaceC1049520dJD6 != null && (inputContentNa2 = interfaceC1049520dJD6.Na()) != null) {
                    inputContentNa2.LJFF(CollectionsKt__CollectionsKt.mutableListOf(imageModel));
                }
            }
        }
        InterfaceC1049520dJD interfaceC1049520dJD7 = this.i;
        if (interfaceC1049520dJD7 != null) {
            interfaceC1049520dJD7.LJII("screenshot_pic_comment", null, null);
        }
    }

    public final void LJJIIZI(boolean z) {
        String enterFrom;
        ImageView imageView = this.f;
        if (imageView != null) {
            if (!z && this.g) {
                C1053000dOp.LJI("CommentScreenshot: cannot show popview, keyboard is showing");
                return;
            }
            if (CommentControlUtil.LJ(this.e.d) && CommentControlUtil.LIZ(this.e.d)) {
                if (C1047110dFK.LIZIZ(C1052020dNF.LIZIZ(this.e.d))) {
                    C1053000dOp.LJI("CommentScreenshot: cannot show popview, from other platform");
                    return;
                }
                if (Intrinsics.areEqual(C1046000dDX.LIZ(this.e.b).c.getValue(), Boolean.TRUE)) {
                    C1053000dOp.LJI("CommentScreenshot: cannot show popview, egg is showing");
                    return;
                }
                C1047690dGG c1047690dGG = this.e;
                Fragment fragment = c1047690dGG.e;
                if (fragment == null) {
                    return;
                }
                CommentScreenshotPopviewManager commentScreenshotPopviewManager = CommentScreenshotPopviewManager.LIZ;
                final C1051420dMH c1051420dMH = new C1051420dMH(c1047690dGG.b, fragment, imageView);
                VideoCommentPageParam videoCommentPageParam = this.e.h;
                if (videoCommentPageParam != null) {
                    enterFrom = videoCommentPageParam.getEnterFrom();
                } else {
                    enterFrom = null;
                }
                c1051420dMH.LJ = enterFrom;
                c1051420dMH.LIZLLL = this.e.d;
                Lazy lazy = CommentScreenshotSettings.LIZIZ;
                long delayedShowTimeInCommentList = ((ScreenshotGuideConfig) lazy.getValue()).getDelayedShowTimeInCommentList() * 1000;
                commentScreenshotPopviewManager.getClass();
                if (c1051420dMH.LIZJ == null || CommentScreenshotPopviewManager.LJ == null) {
                    return;
                }
                long availableIntervalTime = ((ScreenshotGuideConfig) lazy.getValue()).getAvailableIntervalTime() * 1000;
                long jCurrentTimeMillis = System.currentTimeMillis();
                C1051480dMN c1051480dMN = CommentScreenshotPopviewManager.LJ;
                Intrinsics.checkNotNull(c1051480dMN);
                if (jCurrentTimeMillis - c1051480dMN.LIZJ >= availableIntervalTime) {
                    return;
                }
                if (delayedShowTimeInCommentList == 0) {
                    CommentScreenshotPopviewManager.LIZIZ(c1051420dMH);
                    return;
                }
                C1053000dOp.LJI("CommentScreenshot: show screenshot popview, count down start");
                CountDownTimer countDownTimer = CommentScreenshotPopviewManager.LJIIIIZZ;
                if (countDownTimer != null) {
                    countDownTimer.cancel();
                }
                CountDownTimer countDownTimer2 = new CountDownTimer(delayedShowTimeInCommentList, 1000L, new CountDownTimer.CountDownTimerListener() { // from class: X.0dMM
                    @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
                    public final void onStart() {
                    }

                    @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
                    public final void onTick(long j) {
                    }

                    @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
                    public final void onFinish() {
                        CommentScreenshotPopviewManager commentScreenshotPopviewManager2 = CommentScreenshotPopviewManager.LIZ;
                        C1051420dMH c1051420dMH2 = c1051420dMH;
                        commentScreenshotPopviewManager2.getClass();
                        CommentScreenshotPopviewManager.LIZIZ(c1051420dMH2);
                    }
                });
                CommentScreenshotPopviewManager.LJIIIIZZ = countDownTimer2;
                countDownTimer2.start();
                return;
            }
            C1053000dOp.LJI("CommentScreenshot: cannot show popview, do not allow comment");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentInputBarImageModule(C1047690dGG cmtContext, C1038920d27<C1038870d22> viewModel) {
        super(viewModel);
        Intrinsics.checkNotNullParameter(cmtContext, "cmtContext");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.e = cmtContext;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 278));
        this.h = lazy;
        this.i = ((C1043750d9u) lazy.getValue()).G;
        Fragment fragment = cmtContext.e;
        if (fragment != null) {
            InterfaceC1047300dFd interfaceC1047300dFd = (InterfaceC1047300dFd) C1056400dUJ.LIZ(InterfaceC1047300dFd.class, fragment);
            if (interfaceC1047300dFd != null) {
                interfaceC1047300dFd.OC(new AbstractC1051160dLr() { // from class: X.0dMG
                    @Override // X.AbstractC1051160dLr
                    public final void LIZIZ() {
                        CommentScreenshotPopviewManager.LIZ.getClass();
                        CommentScreenshotPopviewManager.LIZJ();
                        this.LIZ.g = true;
                    }

                    @Override // X.AbstractC1051160dLr
                    public final void LIZ(boolean z, CommentMobParameters commentMobParameters) {
                        String clickType;
                        this.LIZ.g = false;
                        if (commentMobParameters != null) {
                            clickType = commentMobParameters.getClickType();
                        } else {
                            clickType = null;
                        }
                        if (TextUtils.equals(clickType, "zero_enter_comment_board")) {
                            this.LIZ.LJJIIZI(true);
                        }
                    }
                });
            }
            InterfaceC1047440dFr interfaceC1047440dFr = (InterfaceC1047440dFr) C1056400dUJ.LIZ(InterfaceC1047440dFr.class, fragment);
            if (interfaceC1047440dFr != null) {
                interfaceC1047440dFr.pg0(new AbstractC1047660dGD() { // from class: X.0dMJ
                    @Override // X.AbstractC1047660dGD
                    public final void LIZJ() {
                        this.LIZ.LJJIIZI(false);
                    }

                    @Override // X.AbstractC1047660dGD
                    public final void LIZIZ() {
                        CommentScreenshotPopviewManager.LIZ.getClass();
                        CommentScreenshotPopviewManager.LIZJ();
                    }
                });
            }
        }
        C1050390dKc c1050390dKcLIZ = C1063240dfL.LIZ(cmtContext.b);
        Fragment fragment2 = cmtContext.e;
        AObjectS162S0100000_24 aObjectS162S0100000_24 = new AObjectS162S0100000_24(this, 27);
        c1050390dKcLIZ.getClass();
        if (fragment2 != null) {
            c1050390dKcLIZ.f2856m.observe(fragment2, aObjectS162S0100000_24);
        }
        Fragment fragment3 = cmtContext.e;
        if (fragment3 != null) {
            C1063240dfL.LIZ(cmtContext.b).f2857t.observe(fragment3, new C508400Jpz(new ALambdaS908S0100000_24(this, 167)));
        }
    }
}
