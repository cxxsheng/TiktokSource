package com.ss.android.ugc.aweme.im.sdk.msgdetail.feed;

import X.C0AYQ;
import X.C0K4K;
import X.C0MZ2;
import X.C0MZM;
import X.C1740710vI2;
import X.C1752000vaF;
import X.C1752040vaJ;
import X.C1848800y6N;
import X.C1900090zR6;
import X.C20861016dR;
import X.InterfaceC1752120vaR;
import Y.ACListenerS50S0100000_13;
import android.view.View;
import android.view.ViewStub;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.LinearInterpolator;
import android.view.animation.TranslateAnimation;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.im.core.model.Message;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.TTVideoPlayerManager;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.widget.richtext.CaptionTextView;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class IMStoryXMsgVideoFeedViewHolder extends IMStoryVideoFeedViewHolder {
    public C0MZM V0;
    public boolean b1;

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryVideoFeedViewHolder, com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final boolean LIZIZ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryVideoFeedViewHolder
    public final boolean LJJIFFI() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryVideoFeedViewHolder
    public final void LJIJJ() {
        C0MZM c0mzm = this.V0;
        if (c0mzm == null) {
            Intrinsics.throwUninitializedPropertyAccessException("xMsgVideoUtil");
            c0mzm = null;
        }
        if (!c0mzm.LJI) {
            super.LJIJJ();
        } else {
            LJJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryVideoFeedViewHolder
    public final void LJIJJLI() {
        C0MZM c0mzm = this.V0;
        if (c0mzm == null) {
            Intrinsics.throwUninitializedPropertyAccessException("xMsgVideoUtil");
            c0mzm = null;
        }
        Message message = this.c;
        Intrinsics.checkNotNull(message);
        c0mzm.LIZ(message, this.e);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryVideoFeedViewHolder
    public final void LJIL() {
        this.b1 = true;
        if (!LJJIIZ().LJIIIZ()) {
            C0MZM c0mzm = this.V0;
            if (c0mzm == null) {
                Intrinsics.throwUninitializedPropertyAccessException("xMsgVideoUtil");
                c0mzm = null;
            }
            String strLJJII = LJJII();
            String str = this.x;
            if (c0mzm.LJI) {
                TTVideoPlayerManager tTVideoPlayerManager = c0mzm.LJFF;
                if (tTVideoPlayerManager != null) {
                    tTVideoPlayerManager.LJIJ(strLJJII, str);
                }
                c0mzm.LJI = false;
            }
        }
        super.LJIL();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryVideoFeedViewHolder, com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final void unBind() {
        super.unBind();
        C0MZM c0mzm = this.V0;
        CaptionTextView captionTextView = null;
        if (c0mzm == null) {
            Intrinsics.throwUninitializedPropertyAccessException("xMsgVideoUtil");
            c0mzm = null;
        }
        View view = c0mzm.LIZIZ;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMsgVideoFloatView");
            view = null;
        }
        view.setVisibility(8);
        CaptionTextView captionTextView2 = c0mzm.LIZ;
        if (captionTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("captionsTextView");
        } else {
            captionTextView = captionTextView2;
        }
        captionTextView.setVisibility(8);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryVideoFeedViewHolder, com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final void LJIIIIZZ() {
        super.LJIIIIZZ();
        LJJIIZ().LJJ(false);
        C0MZM c0mzm = new C0MZM();
        this.V0 = c0mzm;
        View rootView = this.q;
        TTVideoPlayerManager tTVideoPlayerManagerLJJIIZ = LJJIIZ();
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        c0mzm.LJFF = tTVideoPlayerManagerLJJIIZ;
        View viewInflate = ((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.k_4_res_0x7f0a4c5d)).inflate();
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.View");
        c0mzm.LIZIZ = viewInflate;
        View viewInflate2 = ((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.lfc)).inflate();
        Intrinsics.checkNotNull(viewInflate2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.videofileplay.widget.richtext.CaptionTextView");
        c0mzm.LIZ = (CaptionTextView) viewInflate2;
        View view = c0mzm.LIZIZ;
        CaptionTextView captionTextView = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMsgVideoFloatView");
            view = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS50S0100000_13(c0mzm, BuildConfig.VERSION_CODE));
        CaptionTextView captionTextView2 = c0mzm.LIZ;
        if (captionTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("captionsTextView");
        } else {
            captionTextView = captionTextView2;
        }
        captionTextView.setTextSize((C1740710vI2.LIZJ().getResources().getDisplayMetrics().density * 16) + 0.5f);
        captionTextView.setTextColor(-1);
        captionTextView.setMaxLines(2);
        captionTextView.setMaxExtendWidth(UIUtils.getScreenWidth(captionTextView.getContext()) - (((int) ((C1740710vI2.LIZJ().getResources().getDisplayMetrics().density * 40) + 0.5f)) * 2));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryVideoFeedViewHolder, X.InterfaceC2351151Gty
    public final void onPlayComplete() {
        StoryVideoContent storyVideoContent;
        String str;
        Integer numValueOf;
        final C0MZM c0mzm = this.V0;
        Integer numValueOf2 = null;
        if (c0mzm == null) {
            Intrinsics.throwUninitializedPropertyAccessException("xMsgVideoUtil");
            c0mzm = null;
        }
        AFLambdaS332S0000000_34 callback = AFLambdaS332S0000000_34.get$arr$(670);
        c0mzm.getClass();
        Intrinsics.checkNotNullParameter(callback, "callback");
        boolean z = false;
        c0mzm.LJI = false;
        Object obj = c0mzm.LJ;
        if ((obj instanceof StoryVideoContent) && (storyVideoContent = (StoryVideoContent) obj) != null && storyVideoContent.isXAppMsgVideo()) {
            TTVideoPlayerManager tTVideoPlayerManager = c0mzm.LJFF;
            if (tTVideoPlayerManager != null) {
                str = tTVideoPlayerManager.h;
            } else {
                str = null;
            }
            if (!Intrinsics.areEqual(str, "local_msg_video_tail_media_key")) {
                Message message = c0mzm.LIZLLL;
                if (message != null && (numValueOf = Integer.valueOf(message.getMsgType())) != null) {
                    numValueOf.intValue();
                    if (!C1900090zR6.LIZ(C0MZ2.LIZIZ(numValueOf))) {
                        callback.invoke();
                        return;
                    }
                }
                Message message2 = c0mzm.LIZLLL;
                if (message2 != null && !message2.isSelf()) {
                    z = true;
                }
                if (z) {
                    View view = c0mzm.LIZIZ;
                    if (view == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mMsgVideoFloatView");
                        view = null;
                    }
                    if (view.getVisibility() != 0) {
                        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, (C1740710vI2.LIZJ().getResources().getDisplayMetrics().density * 152) + 0.5f, 0.0f);
                        long j = 150;
                        translateAnimation.setDuration(j);
                        translateAnimation.setInterpolator(new LinearInterpolator());
                        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                        alphaAnimation.setDuration(j);
                        alphaAnimation.setInterpolator(new LinearInterpolator());
                        AnimationSet animationSet = new AnimationSet(true);
                        animationSet.setAnimationListener(new Animation.AnimationListener() { // from class: X.0MZN
                            public final /* synthetic */ boolean a = true;

                            @Override // android.view.animation.Animation.AnimationListener
                            public final void onAnimationRepeat(Animation animation) {
                            }

                            @Override // android.view.animation.Animation.AnimationListener
                            public final void onAnimationEnd(Animation animation) {
                                if (!this.a) {
                                    View view2 = c0mzm.LIZIZ;
                                    if (view2 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mMsgVideoFloatView");
                                        view2 = null;
                                    }
                                    view2.setVisibility(8);
                                }
                            }

                            @Override // android.view.animation.Animation.AnimationListener
                            public final void onAnimationStart(Animation animation) {
                                if (this.a) {
                                    View view2 = c0mzm.LIZIZ;
                                    if (view2 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mMsgVideoFloatView");
                                        view2 = null;
                                    }
                                    view2.setVisibility(0);
                                }
                            }
                        });
                        animationSet.addAnimation(translateAnimation);
                        animationSet.addAnimation(alphaAnimation);
                        View view2 = c0mzm.LIZIZ;
                        if (view2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mMsgVideoFloatView");
                            view2 = null;
                        }
                        view2.startAnimation(animationSet);
                    }
                }
                View view3 = c0mzm.LIZIZ;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mMsgVideoFloatView");
                    view3 = null;
                }
                C1848800y6N.LLFZ("duoshan_video_banner_show", C20861016dR.LIZ(view3.getContext()));
                CaptionTextView captionTextView = c0mzm.LIZ;
                if (captionTextView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("captionsTextView");
                    captionTextView = null;
                }
                captionTextView.setVisibility(8);
                TTVideoPlayerManager tTVideoPlayerManager2 = c0mzm.LJFF;
                if (tTVideoPlayerManager2 != null) {
                    Message message3 = c0mzm.LIZLLL;
                    if (message3 != null) {
                        numValueOf2 = Integer.valueOf(message3.getMsgType());
                    }
                    tTVideoPlayerManager2.LJIL("local_msg_video_tail_media_key", C0MZ2.LIZIZ(numValueOf2));
                }
                TTVideoPlayerManager tTVideoPlayerManager3 = c0mzm.LJFF;
                if (tTVideoPlayerManager3 == null) {
                    return;
                }
                tTVideoPlayerManager3.LJIIJJI();
                return;
            }
            c0mzm.LJI = true;
            callback.invoke();
            return;
        }
        callback.invoke();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryVideoFeedViewHolder
    public final void LJJIJL(boolean z) {
        String str;
        TTVideoPlayerManager tTVideoPlayerManagerLJJIIZ = LJJIIZ();
        if (tTVideoPlayerManagerLJJIIZ != null) {
            str = tTVideoPlayerManagerLJJIIZ.h;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, "local_msg_video_tail_media_key")) {
            super.LJJIJL(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryVideoFeedViewHolder
    public final void LJJI(C1752000vaF c1752000vaF) {
        String strLIZ;
        final C0MZM c0mzm = this.V0;
        CaptionTextView captionTextView = null;
        if (c0mzm == null) {
            Intrinsics.throwUninitializedPropertyAccessException("xMsgVideoUtil");
            c0mzm = null;
        }
        c0mzm.getClass();
        if (c1752000vaF != null) {
            strLIZ = c1752000vaF.LIZ();
        } else {
            strLIZ = null;
        }
        c0mzm.LIZJ = (C0K4K) GsonUtil.LJ(C0K4K.class, strLIZ);
        Object obj = c0mzm.LJ;
        if (obj instanceof StoryVideoContent) {
            StoryVideoContent storyVideoContent = (StoryVideoContent) obj;
            if (storyVideoContent.isXAppMsgVideo() && storyVideoContent.hasCaptions()) {
                InterfaceC1752120vaR interfaceC1752120vaR = new InterfaceC1752120vaR() { // from class: X.0vaK
                    @Override // X.InterfaceC1752120vaR
                    public final void LIZ(String text) {
                        boolean z;
                        Intrinsics.checkNotNullParameter(text, "text");
                        CaptionTextView captionTextView2 = c0mzm.LIZ;
                        if (captionTextView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("captionsTextView");
                            captionTextView2 = null;
                        }
                        if (text.length() > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        captionTextView2.setVisible(z);
                    }
                };
                CaptionTextView captionTextView2 = c0mzm.LIZ;
                if (captionTextView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("captionsTextView");
                    captionTextView2 = null;
                }
                captionTextView2.setVisibility(8);
                if (c0mzm.LIZJ != null) {
                    CaptionTextView captionTextView3 = c0mzm.LIZ;
                    if (captionTextView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("captionsTextView");
                        captionTextView3 = null;
                    }
                    C0K4K c0k4k = c0mzm.LIZJ;
                    captionTextView3.v = c0k4k;
                    captionTextView3.w = interfaceC1752120vaR;
                    if (c0k4k == null) {
                        captionTextView3.setText("");
                        captionTextView3.v = null;
                        captionTextView3.w = null;
                        return;
                    }
                    return;
                }
                return;
            }
            CaptionTextView captionTextView4 = c0mzm.LIZ;
            if (captionTextView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("captionsTextView");
            } else {
                captionTextView = captionTextView4;
            }
            captionTextView.setVisibility(8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003d  */
    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryVideoFeedViewHolder, X.InterfaceC2351151Gty
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m(boolean r5) {
        /*
            r4 = this;
            r3 = 0
            if (r5 != 0) goto L51
            boolean r0 = r4.b1
            if (r0 != 0) goto L51
            X.0MZM r0 = r4.V0
            r2 = 0
            if (r0 != 0) goto L12
            java.lang.String r0 = "xMsgVideoUtil"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = r2
        L12:
            java.lang.Object r1 = r0.LJ
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent
            if (r0 == 0) goto L51
            com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent r1 = (com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent) r1
            if (r1 == 0) goto L51
            boolean r0 = r1.isXAppMsgVideo()
            if (r0 == 0) goto L51
            com.bytedance.im.core.model.Message r0 = r4.c
            if (r0 == 0) goto L3d
            int r0 = r0.getMsgType()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            if (r0 == 0) goto L3d
            r0.intValue()
            java.lang.String r0 = X.C0MZ2.LIZIZ(r0)
            boolean r0 = X.C1900090zR6.LIZ(r0)
            if (r0 == 0) goto L51
        L3d:
            com.ss.android.ugc.aweme.im.sdk.videofileplay.TTVideoPlayerManager r0 = r4.LJJIIZ()
            if (r0 == 0) goto L45
            java.lang.String r2 = r0.h
        L45:
            java.lang.String r0 = "local_msg_video_tail_media_key"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 != 0) goto L51
            r4.LJJIJL(r5)
            return
        L51:
            r4.b1 = r3
            super.m(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryXMsgVideoFeedViewHolder.m(boolean):void");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryVideoFeedViewHolder, X.InterfaceC2351151Gty
    public final void onVideoSizeChanged(int i, int i2) {
        LJJIL(i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMStoryXMsgVideoFeedViewHolder(View view, VideoViewHolderProducerParams params) {
        super(view, params);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryVideoFeedViewHolder, X.InterfaceC2351151Gty
    public final void onProgressUpdate(int i, int i2) {
        String str;
        String strLIZJ;
        int i3;
        int iLIZ;
        List<C0AYQ> listLIZ;
        C0MZM c0mzm = this.V0;
        C0AYQ c0ayq = null;
        if (c0mzm == null) {
            Intrinsics.throwUninitializedPropertyAccessException("xMsgVideoUtil");
            c0mzm = null;
        }
        TTVideoPlayerManager tTVideoPlayerManager = c0mzm.LJFF;
        if (tTVideoPlayerManager != null) {
            str = tTVideoPlayerManager.h;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, "local_msg_video_tail_media_key")) {
            CaptionTextView captionTextView = c0mzm.LIZ;
            if (captionTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("captionsTextView");
                captionTextView = null;
            }
            C0K4K c0k4k = captionTextView.v;
            if (c0k4k != null && (listLIZ = c0k4k.LIZ()) != null) {
                Iterator<C0AYQ> it = listLIZ.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    C0AYQ next = it.next();
                    if (i >= next.LIZIZ() && i <= next.LIZ()) {
                        c0ayq = next;
                        break;
                    }
                }
            }
            String string = "";
            if (c0ayq != null && (strLIZJ = c0ayq.LIZJ()) != null && (i3 = captionTextView.x) > 0) {
                C1752040vaJ c1752040vaJLIZIZ = captionTextView.LIZIZ(i3, strLIZJ);
                if (c1752040vaJLIZIZ.LIZ <= captionTextView.getMaxLines()) {
                    string = c1752040vaJLIZIZ.LIZIZ.toString();
                } else {
                    if (strLIZJ.length() > 0) {
                        iLIZ = (c0ayq.LIZ() - c0ayq.LIZIZ()) / strLIZJ.length();
                    } else {
                        iLIZ = 0;
                    }
                    int iLIZIZ = c0ayq.LIZIZ();
                    while (strLIZJ.length() > 0 && iLIZIZ < c0ayq.LIZ()) {
                        C1752040vaJ c1752040vaJLIZIZ2 = captionTextView.LIZIZ(captionTextView.x, strLIZJ);
                        iLIZIZ = Math.min((c1752040vaJLIZIZ2.LIZIZ.length() * iLIZ) + iLIZIZ, c0ayq.LIZ());
                        if (i <= iLIZIZ) {
                            string = c1752040vaJLIZIZ2.LIZIZ.toString();
                            break;
                        } else if (strLIZJ.length() <= c1752040vaJLIZIZ2.LIZIZ.length()) {
                            strLIZJ = "";
                        } else {
                            strLIZJ = strLIZJ.substring(c1752040vaJLIZIZ2.LIZIZ.length());
                            Intrinsics.checkNotNullExpressionValue(strLIZJ, "substring(...)");
                        }
                    }
                    string = strLIZJ;
                }
            }
            InterfaceC1752120vaR interfaceC1752120vaR = captionTextView.w;
            if (interfaceC1752120vaR != null) {
                interfaceC1752120vaR.LIZ(string);
            }
            captionTextView.setText(string);
        }
    }
}
