package com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.video;

import X.C0FF8;
import X.C0KO3;
import X.C0MZI;
import X.C1707880uR5;
import X.C1728400uyB;
import X.C1776510wDm;
import X.C847200X5f;
import X.InterpolatorC827910WTa;
import Y.AUListenerS198S0100000_13;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.drawable.Animatable;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.request.Postprocessor;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMExcMediaShareExp;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeMediaContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre.GroupPFPHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.view.RoundCornerFrameLayout;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryVideoFeedViewHolder;
import com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.video.IMChangeStoryVideoAnimFeedViewHolder;
import com.ss.android.ugc.aweme.im.sdk.widget.EllipsizeLayout;
import com.ss.android.ugc.aweme.im.sdk.widget.photodraweeview.PhotoDraweeView;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.ALambdaS588S0200000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public final class IMChangeStoryVideoAnimFeedViewHolder extends IMStoryVideoFeedViewHolder {
    public View C1;
    public boolean C2;
    public boolean G2;
    public ImageView H1;
    public RoundCornerFrameLayout L1;
    public SimpleDraweeView P1;
    public SimpleDraweeView T1;
    public final View V0;
    public EllipsizeLayout V1;
    public Bitmap b1;
    public DuxTextView b2;
    public View g1;
    public DuxTextView g2;
    public LinearLayout p1;
    public boolean p2;
    public boolean u1;
    public final C1728400uyB u2;
    public LinearLayout v1;
    public final IMChangeStoryVideoAnimFeedViewHolder$groupPFPBatchInfoChangeListener$1 v2;
    public DmtTextView x1;
    public Message x2;
    public DmtTextView y1;
    public ExchangeMediaContent y2;

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final void LJ(float f, float f2) {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryVideoFeedViewHolder, com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final int LJI() {
        return R.layout.__res_0x7f0d17de;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryVideoFeedViewHolder
    public final boolean LJJIFFI() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryVideoFeedViewHolder
    public final Postprocessor LJJIIZI() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryVideoFeedViewHolder
    public final void LJIJJ() {
        if (this.p2) {
            super.LJIJJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryVideoFeedViewHolder
    public final void LJIL() {
        if (this.p2) {
            super.LJIL();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryVideoFeedViewHolder, com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final boolean LIZIZ() {
        if (IMExcMediaShareExp.LIZ() && this.u1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryVideoFeedViewHolder
    public final int LJJJJIZL() {
        if (this.C2) {
            int i = C0MZI.LIZ;
            return (int) C0MZI.LIZLLL;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryVideoFeedViewHolder, com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final void onDestroy() {
        super.onDestroy();
        GroupPFPHelper groupPFPHelper = GroupPFPHelper.a;
        GroupPFPHelper.LJIJI(this.v2);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryVideoFeedViewHolder, com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final void unBind() {
        super.unBind();
        GroupPFPHelper groupPFPHelper = GroupPFPHelper.a;
        GroupPFPHelper.LJIJI(this.v2);
    }

    public final void LJJJJL() {
        RoundCornerFrameLayout roundCornerFrameLayout = this.L1;
        if (roundCornerFrameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sendCoverViewWrapper");
            roundCornerFrameLayout = null;
        }
        final float width = roundCornerFrameLayout.getWidth() / 2.0f;
        final float height = roundCornerFrameLayout.getHeight() / 2.0f;
        C847200X5f c847200X5f = new C847200X5f(0.0f, 90.0f, width, height, 0.0f);
        c847200X5f.setInterpolator(new InterpolatorC827910WTa(0.32f, 0.0f, 0.68f, 0.0f));
        c847200X5f.setDuration(680L);
        c847200X5f.setAnimationListener(new Animation.AnimationListener() { // from class: X.0uyA
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                String string;
                IMChangeStoryVideoAnimFeedViewHolder iMChangeStoryVideoAnimFeedViewHolder = this.a;
                DmtTextView dmtTextView = iMChangeStoryVideoAnimFeedViewHolder.x1;
                if (dmtTextView != null) {
                    dmtTextView.setText(C1728280uxz.LIZLLL(iMChangeStoryVideoAnimFeedViewHolder.e));
                }
                DmtTextView dmtTextView2 = iMChangeStoryVideoAnimFeedViewHolder.y1;
                View view = null;
                if (dmtTextView2 != null) {
                    Context context = dmtTextView2.getContext();
                    if (context != null) {
                        string = context.getString(R.string.__res_0x7f113c35);
                    } else {
                        string = null;
                    }
                    dmtTextView2.setText(string);
                }
                DmtTextView dmtTextView3 = iMChangeStoryVideoAnimFeedViewHolder.x1;
                if (dmtTextView3 != null) {
                    dmtTextView3.setVisibility(0);
                }
                DmtTextView dmtTextView4 = iMChangeStoryVideoAnimFeedViewHolder.y1;
                if (dmtTextView4 != null) {
                    dmtTextView4.setVisibility(0);
                }
                RoundCornerFrameLayout roundCornerFrameLayout2 = this.a.L1;
                if (roundCornerFrameLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sendCoverViewWrapper");
                    roundCornerFrameLayout2 = null;
                }
                roundCornerFrameLayout2.setVisibility(8);
                View view2 = this.a.C1;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mediaContainer");
                    view2 = null;
                }
                view2.setVisibility(0);
                final IMChangeStoryVideoAnimFeedViewHolder iMChangeStoryVideoAnimFeedViewHolder2 = this.a;
                View view3 = iMChangeStoryVideoAnimFeedViewHolder2.C1;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mediaContainer");
                } else {
                    view = view3;
                }
                C847200X5f c847200X5f2 = new C847200X5f(90.0f, 180.0f, width, height, 0.0f);
                c847200X5f2.setInterpolator(new InterpolatorC827910WTa(0.32f, 1.0f, 0.68f, 1.0f));
                c847200X5f2.setDuration(680L);
                c847200X5f2.setAnimationListener(new Animation.AnimationListener() { // from class: X.0MGE
                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationRepeat(Animation animation2) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationStart(Animation animation2) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationEnd(Animation animation2) {
                        final IMChangeStoryVideoAnimFeedViewHolder iMChangeStoryVideoAnimFeedViewHolder3 = iMChangeStoryVideoAnimFeedViewHolder2;
                        iMChangeStoryVideoAnimFeedViewHolder3.getClass();
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                        valueAnimatorOfFloat.addUpdateListener(new AUListenerS198S0100000_13(iMChangeStoryVideoAnimFeedViewHolder3, 19));
                        Intrinsics.checkNotNull(valueAnimatorOfFloat);
                        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0MGF
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animator) {
                                Intrinsics.checkNotNullParameter(animator, "animator");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animator) {
                                Intrinsics.checkNotNullParameter(animator, "animator");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationRepeat(Animator animator) {
                                Intrinsics.checkNotNullParameter(animator, "animator");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animator) {
                                Intrinsics.checkNotNullParameter(animator, "animator");
                            }
                        });
                        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0MGG
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animator) {
                                Intrinsics.checkNotNullParameter(animator, "animator");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationRepeat(Animator animator) {
                                Intrinsics.checkNotNullParameter(animator, "animator");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animator) {
                                Intrinsics.checkNotNullParameter(animator, "animator");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animator) {
                                Intrinsics.checkNotNullParameter(animator, "animator");
                                SimpleDraweeView simpleDraweeView = iMChangeStoryVideoAnimFeedViewHolder3.P1;
                                if (simpleDraweeView == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mosaicsCoverView");
                                    simpleDraweeView = null;
                                }
                                simpleDraweeView.setVisibility(8);
                                IMChangeStoryVideoAnimFeedViewHolder iMChangeStoryVideoAnimFeedViewHolder4 = iMChangeStoryVideoAnimFeedViewHolder3;
                                if (iMChangeStoryVideoAnimFeedViewHolder4.y2 instanceof StoryVideoContent) {
                                    iMChangeStoryVideoAnimFeedViewHolder4.p2 = true;
                                    iMChangeStoryVideoAnimFeedViewHolder4.LJIJJ();
                                }
                            }
                        });
                        valueAnimatorOfFloat.setDuration(200L);
                        valueAnimatorOfFloat.start();
                    }
                });
                view.startAnimation(c847200X5f2);
            }
        });
        roundCornerFrameLayout.startAnimation(c847200X5f);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryVideoFeedViewHolder, com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final void LJIIIIZZ() {
        PhotoDraweeView photoDraweeView;
        PhotoDraweeView photoDraweeView2;
        super.LJIIIIZZ();
        this.v1 = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.zot);
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id._0lh_res_0x7f0aad35);
        if (dmtTextView != null) {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            dmtTextView.setText(platformAbility.getBrand().getString(R.string.__res_0x7f113c40, platformAbility.getBrand().getDefaultMapForMoment()));
        } else {
            dmtTextView = null;
        }
        this.x1 = dmtTextView;
        this.y1 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id._0li_res_0x7f0aad36);
        this.p1 = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.da0);
        this.g1 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.e7s);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.xr4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.H1 = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.xr5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.L1 = (RoundCornerFrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.va__res_0x7f0a8bfd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.C1 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, R.id.awp);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.P1 = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View view = this.C1;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaContainer");
            view = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.awh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.T1 = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.V1 = (EllipsizeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.j___res_0x7f0a45d1);
        this.b2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.j___res_0x7f0a45d2);
        this.g2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.j_a_res_0x7f0a45d3);
        SimpleDraweeView simpleDraweeView = this.T1;
        if (simpleDraweeView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coverView");
            simpleDraweeView = null;
        }
        if (simpleDraweeView instanceof PhotoDraweeView) {
            photoDraweeView = (PhotoDraweeView) simpleDraweeView;
        } else {
            photoDraweeView = null;
        }
        if (photoDraweeView != null) {
            photoDraweeView.setHorizontalScroll(false);
        }
        SimpleDraweeView simpleDraweeView2 = this.P1;
        if (simpleDraweeView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mosaicsCoverView");
            simpleDraweeView2 = null;
        }
        if ((simpleDraweeView2 instanceof PhotoDraweeView) && (photoDraweeView2 = (PhotoDraweeView) simpleDraweeView2) != null) {
            photoDraweeView2.setHorizontalScroll(false);
        }
    }

    public final void LJJJJJ(Message message) {
        LinearLayout linearLayout = this.v1;
        if (linearLayout != null) {
            C1707880uR5.LIZLLL(linearLayout);
        }
        LinearLayout linearLayout2 = this.p1;
        if (linearLayout2 != null) {
            C1707880uR5.LIZLLL(linearLayout2);
        }
        EllipsizeLayout ellipsizeLayout = this.V1;
        if (ellipsizeLayout != null) {
            C1707880uR5.LIZLLL(ellipsizeLayout);
        }
        IMLog2.LIZ(IMModuleTag.GROUP_PFP, "bindGroupPFPStyle IMChangeStoryVideoAnimFeedViewHolder", null);
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZIZ = message.getSecSender();
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "changestoryiamge-bindUser";
        IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS486S0200000_13(message, this, 106));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0uyB] */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.video.IMChangeStoryVideoAnimFeedViewHolder$groupPFPBatchInfoChangeListener$1] */
    public IMChangeStoryVideoAnimFeedViewHolder(View view, VideoViewHolderProducerParams params) {
        super(view, params);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(params, "params");
        this.V0 = view;
        this.u2 = new BaseControllerListener<ImageInfo>() { // from class: X.0uyB
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFailure(String str, Throwable th) {
                super.onFailure(str, th);
                if (th == null) {
                    th = new Exception();
                }
                IMLog.e("loadImage onFailure", th);
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                PhotoDraweeView photoDraweeView;
                PhotoDraweeView photoDraweeView2;
                ImageInfo imageInfo = (ImageInfo) obj;
                super.onFinalImageSet(str, imageInfo, animatable);
                IMLog.i("loadImage onFinalImageSet");
                if (imageInfo != null) {
                    SimpleDraweeView simpleDraweeView = this.LIZ.P1;
                    if (simpleDraweeView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mosaicsCoverView");
                        simpleDraweeView = null;
                    }
                    if ((simpleDraweeView instanceof PhotoDraweeView) && (photoDraweeView2 = (PhotoDraweeView) simpleDraweeView) != null) {
                        photoDraweeView2.update(imageInfo.getWidth(), imageInfo.getHeight());
                    }
                    SimpleDraweeView simpleDraweeView2 = this.LIZ.T1;
                    if (simpleDraweeView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("coverView");
                        simpleDraweeView2 = null;
                    }
                    if ((simpleDraweeView2 instanceof PhotoDraweeView) && (photoDraweeView = (PhotoDraweeView) simpleDraweeView2) != null) {
                        photoDraweeView.update(imageInfo.getWidth(), imageInfo.getHeight());
                    }
                }
            }
        };
        this.v2 = new C0KO3() { // from class: com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.video.IMChangeStoryVideoAnimFeedViewHolder$groupPFPBatchInfoChangeListener$1
            @Override // X.C0KO3
            public final void LIZ(long j) {
                IMModuleTag iMModuleTag = IMModuleTag.GROUP_PFP;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("notifyGroupPFPInfoChange 轮次信息更新 IMChangeStoryVideoAnimFeedViewHolder batchId = ");
                sb.append(j);
                IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
                Message message = this.LIZ.x2;
                if (message != null) {
                    GroupPFPHelper groupPFPHelper = GroupPFPHelper.a;
                    if (GroupPFPHelper.LIZLLL(message) == j) {
                        GroupPFPHelper.LIZIZ(message, new ALambdaS588S0200000_12(message, this.LIZ, 14));
                    }
                }
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0273 A[PHI: r9
      0x0273: PHI (r9v1 boolean) = (r9v0 boolean), (r9v4 boolean) binds: [B:140:0x0270, B:126:0x0219] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v4, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v51, types: [T, java.lang.String] */
    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryVideoFeedViewHolder, com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.bytedance.im.core.model.Message r22, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r23) {
        /*
            Method dump skipped, instructions count: 781
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.video.IMChangeStoryVideoAnimFeedViewHolder.LIZ(com.bytedance.im.core.model.Message, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent):void");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryVideoFeedViewHolder
    public final void LJJIJLIJ(float f, float f2, int i, int i2) {
        float f3;
        int i3;
        if (i > 0 && i2 > 0) {
            int i4 = C0MZI.LIZ;
            int i5 = C0MZI.LIZ;
            int i6 = C0MZI.LIZIZ;
            if (i5 <= 0) {
                return;
            }
            ExchangeMediaContent exchangeMediaContent = this.y2;
            SimpleDraweeView simpleDraweeView = null;
            if (!(exchangeMediaContent instanceof ExchangeMediaContent)) {
                exchangeMediaContent = null;
            }
            Pair pairLIZIZ = C0MZI.LIZIZ(exchangeMediaContent);
            boolean zLIZLLL = C0MZI.LIZLLL(((Number) pairLIZIZ.getFirst()).intValue(), ((Number) pairLIZIZ.getSecond()).intValue(), C0MZI.LIZJ);
            this.C2 = zLIZLLL;
            if (zLIZLLL) {
                f3 = C0MZI.LIZLLL;
            } else {
                f3 = 0.0f;
            }
            RoundingParams roundingParamsFromCornersRadius = RoundingParams.fromCornersRadius(f3);
            roundingParamsFromCornersRadius.setCornersRadius(f3);
            roundingParamsFromCornersRadius.setRoundingMethod(RoundingParams.RoundingMethod.OVERLAY_COLOR);
            roundingParamsFromCornersRadius.setOverlayColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.d, R.color.__res_0x7f0603d9));
            SimpleDraweeView simpleDraweeView2 = this.T1;
            if (simpleDraweeView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("coverView");
                simpleDraweeView2 = null;
            }
            GenericDraweeHierarchy hierarchy = simpleDraweeView2.getHierarchy();
            if (hierarchy != null) {
                hierarchy.setRoundingParams(roundingParamsFromCornersRadius);
            }
            SimpleDraweeView simpleDraweeView3 = this.P1;
            if (simpleDraweeView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mosaicsCoverView");
                simpleDraweeView3 = null;
            }
            GenericDraweeHierarchy hierarchy2 = simpleDraweeView3.getHierarchy();
            if (hierarchy2 != null) {
                hierarchy2.setRoundingParams(roundingParamsFromCornersRadius);
            }
            GenericDraweeHierarchy hierarchy3 = LJJIJ().getHierarchy();
            if (hierarchy3 != null) {
                hierarchy3.setRoundingParams(roundingParamsFromCornersRadius);
            }
            LJJJJI();
            if (zLIZLLL) {
                GenericDraweeHierarchy hierarchy4 = LJJIJ().getHierarchy();
                if (hierarchy4 != null) {
                    hierarchy4.setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
                }
                SimpleDraweeView simpleDraweeView4 = this.T1;
                if (simpleDraweeView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("coverView");
                    simpleDraweeView4 = null;
                }
                GenericDraweeHierarchy hierarchy5 = simpleDraweeView4.getHierarchy();
                if (hierarchy5 != null) {
                    hierarchy5.setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
                }
                SimpleDraweeView simpleDraweeView5 = this.P1;
                if (simpleDraweeView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mosaicsCoverView");
                    simpleDraweeView5 = null;
                }
                GenericDraweeHierarchy hierarchy6 = simpleDraweeView5.getHierarchy();
                if (hierarchy6 != null) {
                    hierarchy6.setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
                }
                SimpleDraweeView simpleDraweeView6 = this.T1;
                if (simpleDraweeView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("coverView");
                    simpleDraweeView6 = null;
                }
                C0MZI.LJFF(simpleDraweeView6, ((Number) pairLIZIZ.getFirst()).intValue(), ((Number) pairLIZIZ.getSecond()).intValue(), i6);
                SimpleDraweeView simpleDraweeView7 = this.P1;
                if (simpleDraweeView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mosaicsCoverView");
                } else {
                    simpleDraweeView = simpleDraweeView7;
                }
                C0MZI.LJFF(simpleDraweeView, ((Number) pairLIZIZ.getFirst()).intValue(), ((Number) pairLIZIZ.getSecond()).intValue(), i6);
                C0MZI.LJFF(LJJIIJ(), ((Number) pairLIZIZ.getFirst()).intValue(), ((Number) pairLIZIZ.getSecond()).intValue(), i6);
            } else {
                float f4 = i2 / i;
                ViewGroup.LayoutParams layoutParams = LJJIIJ().getLayoutParams();
                if (f4 > i5 / i6) {
                    layoutParams.width = (int) (i5 / f4);
                    layoutParams.height = i5;
                } else {
                    layoutParams.width = i6;
                    layoutParams.height = (int) (i6 * f4);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LJJIIJ(), layoutParams);
            }
            ViewGroup.LayoutParams layoutParams2 = LJJIIJ().getLayoutParams();
            int i7 = 0;
            if (layoutParams2 != null) {
                i3 = layoutParams2.width;
            } else {
                i3 = 0;
            }
            ViewGroup.LayoutParams layoutParams3 = LJJIIJ().getLayoutParams();
            if (layoutParams3 != null) {
                i7 = layoutParams3.height;
            }
            float f5 = i3 * 1.0f;
            float f6 = f5 / i;
            float f7 = i7 * 1.0f;
            float f8 = f7 / i2;
            float fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(f6, f8);
            float f9 = 2;
            Matrix matrix = new Matrix();
            matrix.setScale(fCoerceAtLeast / f6, fCoerceAtLeast / f8, f5 / f9, f7 / f9);
            LJJIJIIJIL().setTransform(matrix);
        }
    }

    public static void LJJJJJL(IMChangeStoryVideoAnimFeedViewHolder iMChangeStoryVideoAnimFeedViewHolder, SimpleDraweeView simpleDraweeView, UrlModel urlModel, boolean z, boolean z2, int i) {
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            z2 = false;
        }
        iMChangeStoryVideoAnimFeedViewHolder.getClass();
        FrescoLoadParams frescoLoadParams = new FrescoLoadParams(simpleDraweeView);
        frescoLoadParams.setUrlModel(urlModel);
        frescoLoadParams.setUsePrivate(z);
        frescoLoadParams.setUseEncrypt(z2);
        frescoLoadParams.setLowUrl(null);
        frescoLoadParams.setFrescoDisplayListener(iMChangeStoryVideoAnimFeedViewHolder.u2);
        if (simpleDraweeView.getId() == R.id.awp) {
            frescoLoadParams.setPostprocessor(new C1776510wDm(Bitmap.Config.RGB_565));
        } else {
            frescoLoadParams.setPostprocessor(null);
        }
        frescoLoadParams.LJFF = UIUtils.getScreenWidth(simpleDraweeView.getContext());
        frescoLoadParams.LJI = UIUtils.getScreenHeight(simpleDraweeView.getContext());
        frescoLoadParams.LJII = 10240.0f;
        frescoLoadParams.setCallerId(iMChangeStoryVideoAnimFeedViewHolder.b);
        frescoLoadParams.setAutoPlayAnimations(true);
        frescoLoadParams.setConfig(Bitmap.Config.ARGB_8888);
        ImFrescoHelper.loadFresco(frescoLoadParams);
    }
}
