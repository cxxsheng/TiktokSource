package com.ss.android.ugc.aweme.im.sdk.msgdetail.feed;

import X.C0FF8;
import X.C0KO3;
import X.C0MZI;
import X.C1707880uR5;
import X.C1723450uqC;
import X.C1728280uxz;
import X.C1754270vdu;
import X.C1776510wDm;
import X.C20456814uR;
import X.C847200X5f;
import X.InterpolatorC827910WTa;
import Y.ACListenerS40S0100000_2;
import Y.AUListenerS218S0100000_34;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.request.Postprocessor;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMExchangeLocationSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImStoryChangeShowExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeMediaContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre.GroupPFPHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.view.RoundCornerFrameLayout;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMChangeStoryImageAnimFeedViewHolder;
import com.ss.android.ugc.aweme.im.sdk.widget.EllipsizeLayout;
import com.ss.android.ugc.aweme.im.sdk.widget.photodraweeview.PhotoDraweeView;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS257S0300000_34;
import kotlin.jvm.internal.ALambdaS588S0200000_12;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public final class IMChangeStoryImageAnimFeedViewHolder extends IMStoryImageFeedViewHolder {
    public final View C;
    public boolean D;
    public Bitmap E;
    public C847200X5f F;
    public ValueAnimator G;
    public LinearLayout H;
    public Message H0;
    public DmtTextView I;

    /* renamed from: J, reason: collision with root package name */
    public DmtTextView f10773J;
    public LinearLayout K;
    public ImageView L;
    public ExchangeMediaContent L0;
    public SimpleDraweeView M;
    public View N;

    /* renamed from: O, reason: collision with root package name */
    public RoundCornerFrameLayout f10774O;
    public ViewStub P;
    public final IMChangeStoryImageAnimFeedViewHolder$groupPFPBatchInfoChangeListener$1 P0;
    public ViewStub Q;
    public View R;
    public TextView S;
    public SimpleDraweeView T;
    public View U;
    public TextView V;
    public SimpleDraweeView W;

    /* renamed from: X, reason: collision with root package name */
    public EllipsizeLayout f10775X;

    /* renamed from: Y, reason: collision with root package name */
    public DuxTextView f10776Y;
    public DuxTextView Z;

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryImageFeedViewHolder, com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final int LJI() {
        return R.layout.__res_0x7f0d17dc;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryImageFeedViewHolder, com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final boolean LJIIZILJ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryImageFeedViewHolder
    public final boolean LJIJJ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final void unBind() {
        GroupPFPHelper groupPFPHelper = GroupPFPHelper.a;
        GroupPFPHelper.LJIJI(this.P0);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final void LJIILL() {
        C847200X5f c847200X5f = this.F;
        if (c847200X5f != null) {
            c847200X5f.cancel();
        }
        ValueAnimator valueAnimator = this.G;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    public final SimpleDraweeView LJJIJIIJI() {
        SimpleDraweeView simpleDraweeView = this.M;
        if (simpleDraweeView != null) {
            return simpleDraweeView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mosaicsPictureIv");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryImageFeedViewHolder, com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final void onDestroy() {
        super.onDestroy();
        GroupPFPHelper groupPFPHelper = GroupPFPHelper.a;
        GroupPFPHelper.LJIJI(this.P0);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryImageFeedViewHolder
    public final boolean LJJIIJ() {
        StoryPictureContent storyPictureContent;
        if (ABIMExchangeLocationSetting.LIZ()) {
            BaseContent baseContent = this.e;
            if ((baseContent instanceof StoryPictureContent) && (storyPictureContent = (StoryPictureContent) baseContent) != null && storyPictureContent.isExchangeLocation()) {
                Context context = this.d;
                BaseContent baseContent2 = this.e;
                Intrinsics.checkNotNull(baseContent2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent");
                C1728280uxz.LJFF(context, (StoryPictureContent) baseContent2);
                return true;
            }
        }
        return false;
    }

    public final void LJJIJIIJIL() {
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startFirstReverseAnim ");
        sb.append(this.D);
        sb.append(" bitmapSend ");
        sb.append(this.E);
        log.d("PictureSwitchManager", StringBuilderCache.release(sb));
        RoundCornerFrameLayout roundCornerFrameLayout = this.f10774O;
        if (roundCornerFrameLayout != null && this.D && this.E != null) {
            final float width = roundCornerFrameLayout.getWidth() / 2.0f;
            final float height = roundCornerFrameLayout.getHeight() / 2.0f;
            C847200X5f c847200X5f = new C847200X5f(0.0f, 90.0f, width, height, 0.0f);
            c847200X5f.setInterpolator(new InterpolatorC827910WTa(0.32f, 0.0f, 0.68f, 0.0f));
            c847200X5f.setDuration(680L);
            c847200X5f.setAnimationListener(new Animation.AnimationListener() { // from class: X.0uxv
                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationStart(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationEnd(Animation animation) {
                    Log log2 = Log.INSTANCE;
                    log2.d("PictureSwitchManager", "startFirstReverseAnim onAnimationEnd ");
                    View view = this.a.N;
                    if (view != null) {
                        view.setVisibility(0);
                    }
                    RoundCornerFrameLayout roundCornerFrameLayout2 = this.a.f10774O;
                    if (roundCornerFrameLayout2 != null) {
                        roundCornerFrameLayout2.setVisibility(8);
                    }
                    final IMChangeStoryImageAnimFeedViewHolder iMChangeStoryImageAnimFeedViewHolder = this.a;
                    View view2 = iMChangeStoryImageAnimFeedViewHolder.N;
                    float f = width;
                    float f2 = height;
                    if (view2 != null) {
                        log2.d("PictureSwitchManager", "startSecondReverseAnim ");
                        C847200X5f c847200X5f2 = new C847200X5f(90.0f, 180.0f, f, f2, 0.0f);
                        c847200X5f2.setInterpolator(new InterpolatorC827910WTa(0.32f, 1.0f, 0.68f, 1.0f));
                        c847200X5f2.setDuration(680L);
                        c847200X5f2.setAnimationListener(new Animation.AnimationListener() { // from class: X.0uxu
                            @Override // android.view.animation.Animation.AnimationListener
                            public final void onAnimationRepeat(Animation animation2) {
                            }

                            @Override // android.view.animation.Animation.AnimationListener
                            public final void onAnimationStart(Animation animation2) {
                                Log.INSTANCE.d("PictureSwitchManager", "startSecondReverseAnim onAnimationStart");
                            }

                            @Override // android.view.animation.Animation.AnimationListener
                            public final void onAnimationEnd(Animation animation2) {
                                String string;
                                Log.INSTANCE.d("PictureSwitchManager", "startSecondReverseAnim onAnimationEnd");
                                IMChangeStoryImageAnimFeedViewHolder iMChangeStoryImageAnimFeedViewHolder2 = iMChangeStoryImageAnimFeedViewHolder;
                                DmtTextView dmtTextView = iMChangeStoryImageAnimFeedViewHolder2.I;
                                if (dmtTextView != null) {
                                    dmtTextView.setText(C1728280uxz.LIZLLL(iMChangeStoryImageAnimFeedViewHolder2.e));
                                }
                                DmtTextView dmtTextView2 = iMChangeStoryImageAnimFeedViewHolder2.f10773J;
                                if (dmtTextView2 != null) {
                                    Context context = dmtTextView2.getContext();
                                    if (context != null) {
                                        string = context.getString(R.string.__res_0x7f113c35);
                                    } else {
                                        string = null;
                                    }
                                    dmtTextView2.setText(string);
                                }
                                DmtTextView dmtTextView3 = iMChangeStoryImageAnimFeedViewHolder2.I;
                                if (dmtTextView3 != null) {
                                    dmtTextView3.setVisibility(0);
                                }
                                DmtTextView dmtTextView4 = iMChangeStoryImageAnimFeedViewHolder2.f10773J;
                                if (dmtTextView4 != null) {
                                    dmtTextView4.setVisibility(0);
                                }
                                final IMChangeStoryImageAnimFeedViewHolder iMChangeStoryImageAnimFeedViewHolder3 = iMChangeStoryImageAnimFeedViewHolder;
                                iMChangeStoryImageAnimFeedViewHolder3.getClass();
                                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                                valueAnimatorOfFloat.addUpdateListener(new AUListenerS218S0100000_34(iMChangeStoryImageAnimFeedViewHolder3, 12));
                                Intrinsics.checkNotNull(valueAnimatorOfFloat);
                                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0uxw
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
                                        iMChangeStoryImageAnimFeedViewHolder3.LJJIJIIJI().setVisibility(8);
                                    }
                                });
                                valueAnimatorOfFloat.setDuration(200L);
                                valueAnimatorOfFloat.start();
                                iMChangeStoryImageAnimFeedViewHolder3.G = valueAnimatorOfFloat;
                            }
                        });
                        view2.startAnimation(c847200X5f2);
                        iMChangeStoryImageAnimFeedViewHolder.F = c847200X5f2;
                    }
                    IMChangeStoryImageAnimFeedViewHolder iMChangeStoryImageAnimFeedViewHolder2 = this.a;
                    Message message = iMChangeStoryImageAnimFeedViewHolder2.H0;
                    if (message != null) {
                        iMChangeStoryImageAnimFeedViewHolder2.LJJIJ(message);
                    }
                }
            });
            roundCornerFrameLayout.startAnimation(c847200X5f);
            this.F = c847200X5f;
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryImageFeedViewHolder, com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final void LJIIIIZZ() {
        super.LJIIIIZZ();
        this.H = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.zot);
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id._0lh_res_0x7f0aad35);
        if (dmtTextView != null) {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            dmtTextView.setText(platformAbility.getBrand().getString(R.string.__res_0x7f113c40, platformAbility.getBrand().getDefaultMapForMoment()));
        } else {
            dmtTextView = null;
        }
        this.I = dmtTextView;
        this.f10773J = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id._0li_res_0x7f0aad36);
        this.K = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.da0);
        this.N = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.tc__res_0x7f0a7f9c);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.rk__res_0x7f0a745f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(simpleDraweeView, "<set-?>");
        this.M = simpleDraweeView;
        this.L = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.xtf);
        this.f10774O = (RoundCornerFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.xtg);
        this.P = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.pz2);
        this.Q = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.xs9);
        this.f10775X = (EllipsizeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.j___res_0x7f0a45d1);
        this.f10776Y = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.j___res_0x7f0a45d2);
        this.Z = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.j_a_res_0x7f0a45d3);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryImageFeedViewHolder
    public final Postprocessor LJIL(SimpleDraweeView pictureIv) {
        Intrinsics.checkNotNullParameter(pictureIv, "pictureIv");
        if (pictureIv.getId() == R.id.rk__res_0x7f0a745f) {
            return new C1776510wDm(Bitmap.Config.RGB_565);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryImageFeedViewHolder
    public final void LJJIIZ(ImageInfo imageInfo) {
        PhotoDraweeView photoDraweeView;
        Intrinsics.checkNotNullParameter(imageInfo, "imageInfo");
        super.LJJIIZ(imageInfo);
        SimpleDraweeView simpleDraweeViewLJJIJIIJI = LJJIJIIJI();
        if ((simpleDraweeViewLJJIJIIJI instanceof PhotoDraweeView) && (photoDraweeView = (PhotoDraweeView) simpleDraweeViewLJJIJIIJI) != null) {
            photoDraweeView.update(imageInfo.getWidth(), imageInfo.getHeight());
        }
    }

    public final void LJJIIZI(Message message) {
        LinearLayout linearLayout = this.H;
        if (linearLayout != null) {
            C1707880uR5.LIZLLL(linearLayout);
        }
        LinearLayout linearLayout2 = this.K;
        if (linearLayout2 != null) {
            C1707880uR5.LIZLLL(linearLayout2);
        }
        EllipsizeLayout ellipsizeLayout = this.f10775X;
        if (ellipsizeLayout != null) {
            C1707880uR5.LIZLLL(ellipsizeLayout);
        }
        DuxTextView duxTextView = this.Z;
        if (duxTextView != null) {
            C1707880uR5.LIZLLL(duxTextView);
        }
        DuxTextView duxTextView2 = this.f10776Y;
        if (duxTextView2 != null) {
            C1707880uR5.LIZLLL(duxTextView2);
        }
        Object contentObj = message.getContentObj();
        if (contentObj == null) {
            contentObj = C1754270vdu.LIZIZ().LJLIL(message, true);
        }
        if (!(contentObj instanceof StoryPictureContent)) {
            contentObj = null;
        }
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_PFP;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMChangeStoryImageAnimFeedViewHolder bindGroupPFPStyle quoteMsg = ");
        sb.append(message.getSecSender());
        sb.append(" quoteMsg = ");
        sb.append(message.getSender());
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZIZ = message.getSecSender();
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "changestoryiamge-bindUser";
        IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS257S0300000_34(message, this, (StoryPictureContent) contentObj, 28));
    }

    public final void LJJIJ(Message message) {
        StoryPictureContent storyPictureContent;
        ViewParent parent;
        View viewInflate;
        View viewInflate2;
        if (!ABIMExchangeLocationSetting.LIZ()) {
            return;
        }
        View view = this.R;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.U;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        BaseContent baseContent = this.e;
        View view3 = null;
        if (!(baseContent instanceof StoryPictureContent) || (storyPictureContent = (StoryPictureContent) baseContent) == null || !storyPictureContent.isExchangeLocation()) {
            return;
        }
        LinearLayout linearLayout = this.K;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        ViewStub viewStub = this.P;
        if (viewStub != null) {
            parent = viewStub.getParent();
        } else {
            parent = null;
        }
        if (parent != null) {
            ViewStub viewStub2 = this.P;
            if (viewStub2 != null && (viewInflate2 = viewStub2.inflate()) != null) {
                this.T = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id.a8z);
                this.S = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id.xz9);
            } else {
                viewInflate2 = null;
            }
            this.R = viewInflate2;
        }
        ViewStub viewStub3 = this.Q;
        if (viewStub3 != null && viewStub3.getParent() != null) {
            ViewStub viewStub4 = this.Q;
            if (viewStub4 != null && (viewInflate = viewStub4.inflate()) != null) {
                this.W = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.a8z);
                this.V = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.xz9);
                view3 = viewInflate;
            }
            this.U = view3;
        }
        LJJIJIL(message, storyPictureContent, this.R, this.T, this.S);
        LJJIJIL(message, storyPictureContent, this.U, this.W, this.V);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMChangeStoryImageAnimFeedViewHolder$groupPFPBatchInfoChangeListener$1] */
    public IMChangeStoryImageAnimFeedViewHolder(View view, VideoViewHolderProducerParams params) {
        super(view, params);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(params, "params");
        this.C = view;
        this.P0 = new C0KO3() { // from class: com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMChangeStoryImageAnimFeedViewHolder$groupPFPBatchInfoChangeListener$1
            @Override // X.C0KO3
            public final void LIZ(long j) {
                IMModuleTag iMModuleTag = IMModuleTag.GROUP_PFP;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("notifyGroupPFPInfoChange 轮次信息更新 IMChangeStoryImageAnimFeedViewHolder batchId = ");
                sb.append(j);
                sb.append(" threadName = ");
                sb.append(ThreadMethodProxy.currentThread().getName());
                IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
                Message message = this.LIZ.H0;
                if (message != null) {
                    GroupPFPHelper groupPFPHelper = GroupPFPHelper.a;
                    if (GroupPFPHelper.LIZLLL(message) == j) {
                        GroupPFPHelper.LIZIZ(message, new ALambdaS588S0200000_12(message, this.LIZ, 12));
                    }
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryImageFeedViewHolder, com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final void LIZ(Message msg, BaseContent baseContent) {
        Message message;
        Message message2;
        Bitmap bitmap;
        float f;
        int width;
        int height;
        int width2;
        int height2;
        int i;
        ImageView imageView;
        LinearLayout linearLayout;
        int width3;
        int height3;
        int width4;
        int height4;
        Intrinsics.checkNotNullParameter(msg, "msg");
        GroupPFPHelper groupPFPHelper = GroupPFPHelper.a;
        GroupPFPHelper.LJIILJJIL(this.P0);
        Object localCache = msg.getLocalCache(10005);
        String string = null;
        if ((localCache instanceof Message) && (message = (Message) localCache) != null) {
            Object localCache2 = msg.getLocalCache(10004);
            if ((localCache2 instanceof Message) && (message2 = (Message) localCache2) != null) {
                Object localCache3 = msg.getLocalCache(10006);
                if (localCache3 instanceof Bitmap) {
                    bitmap = (Bitmap) localCache3;
                } else {
                    bitmap = null;
                }
                this.E = bitmap;
                ImageView imageView2 = this.L;
                if (imageView2 != null) {
                    imageView2.setImageBitmap(bitmap);
                }
                this.H0 = message2;
                Object contentObj = message2.getContentObj();
                boolean z = true;
                if (contentObj == null) {
                    contentObj = C1754270vdu.LIZIZ().LJLIL(message2, true);
                }
                if (!(contentObj instanceof ExchangeMediaContent)) {
                    contentObj = null;
                }
                ExchangeMediaContent exchangeMediaContent = (ExchangeMediaContent) contentObj;
                this.L0 = exchangeMediaContent;
                super.LIZ(message2, exchangeMediaContent);
                LJIJI(message2, LJJIJIIJI());
                ExchangeMediaContent exchangeMediaContent2 = this.L0;
                if (exchangeMediaContent2 == null) {
                    int i2 = C0MZI.LIZ;
                    Bitmap bitmap2 = this.E;
                    if (bitmap2 != null) {
                        width3 = bitmap2.getWidth();
                    } else {
                        width3 = 0;
                    }
                    Bitmap bitmap3 = this.E;
                    if (bitmap3 != null) {
                        height3 = bitmap3.getHeight();
                    } else {
                        height3 = 0;
                    }
                    if (C0MZI.LIZLLL(width3, height3, C0MZI.LIZJ)) {
                        RoundCornerFrameLayout roundCornerFrameLayout = this.f10774O;
                        Bitmap bitmap4 = this.E;
                        if (bitmap4 != null) {
                            width4 = bitmap4.getWidth();
                        } else {
                            width4 = 0;
                        }
                        Bitmap bitmap5 = this.E;
                        if (bitmap5 != null) {
                            height4 = bitmap5.getHeight();
                        } else {
                            height4 = 0;
                        }
                        C0MZI.LJFF(roundCornerFrameLayout, width4, height4, C0MZI.LIZIZ);
                        int i3 = (int) C0MZI.LIZLLL;
                        RoundCornerFrameLayout roundCornerFrameLayout2 = this.f10774O;
                        if (roundCornerFrameLayout2 != null) {
                            roundCornerFrameLayout2.LIZ(i3, i3, i3, i3);
                        }
                    }
                } else {
                    int i4 = C0MZI.LIZ;
                    Pair pairLIZIZ = C0MZI.LIZIZ(exchangeMediaContent2);
                    int iIntValue = ((Number) pairLIZIZ.getFirst()).intValue();
                    int iIntValue2 = ((Number) pairLIZIZ.getSecond()).intValue();
                    int i5 = C0MZI.LIZJ;
                    boolean zLIZLLL = C0MZI.LIZLLL(iIntValue, iIntValue2, i5);
                    if (zLIZLLL) {
                        f = C0MZI.LIZLLL;
                    } else {
                        f = 0.0f;
                    }
                    RoundingParams roundingParamsFromCornersRadius = RoundingParams.fromCornersRadius(f);
                    roundingParamsFromCornersRadius.setCornersRadius(f);
                    roundingParamsFromCornersRadius.setRoundingMethod(RoundingParams.RoundingMethod.OVERLAY_COLOR);
                    roundingParamsFromCornersRadius.setOverlayColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.d, R.color.__res_0x7f0603d9));
                    GenericDraweeHierarchy hierarchy = LJIJJLI().getHierarchy();
                    if (hierarchy != null) {
                        hierarchy.setRoundingParams(roundingParamsFromCornersRadius);
                    }
                    GenericDraweeHierarchy hierarchy2 = LJJIJIIJI().getHierarchy();
                    if (hierarchy2 != null) {
                        hierarchy2.setRoundingParams(roundingParamsFromCornersRadius);
                    }
                    if (zLIZLLL) {
                        GenericDraweeHierarchy hierarchy3 = LJIJJLI().getHierarchy();
                        if (hierarchy3 != null) {
                            hierarchy3.setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
                        }
                        GenericDraweeHierarchy hierarchy4 = LJJIJIIJI().getHierarchy();
                        if (hierarchy4 != null) {
                            hierarchy4.setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
                        }
                        C0MZI.LJFF(this.N, ((Number) pairLIZIZ.getFirst()).intValue(), ((Number) pairLIZIZ.getSecond()).intValue(), C0MZI.LIZIZ);
                    }
                    Bitmap bitmap6 = this.E;
                    if (bitmap6 != null) {
                        width = bitmap6.getWidth();
                    } else {
                        width = 0;
                    }
                    Bitmap bitmap7 = this.E;
                    if (bitmap7 != null) {
                        height = bitmap7.getHeight();
                    } else {
                        height = 0;
                    }
                    if (C0MZI.LIZLLL(width, height, i5)) {
                        RoundCornerFrameLayout roundCornerFrameLayout3 = this.f10774O;
                        Bitmap bitmap8 = this.E;
                        if (bitmap8 != null) {
                            width2 = bitmap8.getWidth();
                        } else {
                            width2 = 0;
                        }
                        Bitmap bitmap9 = this.E;
                        if (bitmap9 != null) {
                            height2 = bitmap9.getHeight();
                        } else {
                            height2 = 0;
                        }
                        C0MZI.LJFF(roundCornerFrameLayout3, width2, height2, C0MZI.LIZIZ);
                        int i6 = (int) f;
                        RoundCornerFrameLayout roundCornerFrameLayout4 = this.f10774O;
                        if (roundCornerFrameLayout4 != null) {
                            roundCornerFrameLayout4.LIZ(i6, i6, i6, i6);
                        }
                    }
                }
                if (C20456814uR.LIZIZ(message2)) {
                    IMLog2.LIZ(IMModuleTag.GROUP_PFP, "bindGroupPFPStyle", null);
                    LJJIIZI(message2);
                } else {
                    EllipsizeLayout ellipsizeLayout = this.f10775X;
                    if (ellipsizeLayout != null) {
                        C1707880uR5.LIZLLL(ellipsizeLayout);
                    }
                    if (!CommonExtKt.LJIILIIL(message) && !Intrinsics.areEqual(msg.getExt().get("s:pic_for_pic_acked"), "true")) {
                        Conversation conversationLJII = C1723450uqC.LIZ().LJII(msg.getConversationId());
                        if (conversationLJII == null || !conversationLJII.isGroupChat()) {
                            z = false;
                        }
                        DmtTextView dmtTextView = this.I;
                        if (dmtTextView != null) {
                            Context context = dmtTextView.getContext();
                            if (context != null) {
                                string = context.getString(C1728280uxz.LJ(this.e, z));
                            }
                            dmtTextView.setText(string);
                        }
                        DmtTextView dmtTextView2 = this.I;
                        if (dmtTextView2 != null) {
                            dmtTextView2.setVisibility(0);
                        }
                        DmtTextView dmtTextView3 = this.f10773J;
                        if (dmtTextView3 != null) {
                            dmtTextView3.setVisibility(8);
                        }
                        LinearLayout linearLayout2 = this.K;
                        if (linearLayout2 != null) {
                            linearLayout2.setVisibility(8);
                        }
                    } else {
                        DmtTextView dmtTextView4 = this.I;
                        if (dmtTextView4 != null) {
                            dmtTextView4.setText(C1728280uxz.LIZLLL(this.e));
                        }
                        DmtTextView dmtTextView5 = this.f10773J;
                        if (dmtTextView5 != null) {
                            Context context2 = dmtTextView5.getContext();
                            if (context2 != null) {
                                string = context2.getString(R.string.__res_0x7f113c35);
                            }
                            dmtTextView5.setText(string);
                        }
                        DmtTextView dmtTextView6 = this.I;
                        if (dmtTextView6 != null) {
                            dmtTextView6.setVisibility(0);
                        }
                        DmtTextView dmtTextView7 = this.f10773J;
                        if (dmtTextView7 != null) {
                            dmtTextView7.setVisibility(0);
                        }
                        LinearLayout linearLayout3 = this.K;
                        if (linearLayout3 != null) {
                            Lazy lazy = ImStoryChangeShowExperiment.LIZ;
                            if (ImStoryChangeShowExperiment.LIZ(msg.getConversationId(), 2) && !C20456814uR.LIZIZ(msg)) {
                                i = 0;
                            } else {
                                i = 8;
                            }
                            linearLayout3.setVisibility(i);
                        }
                    }
                }
                LinearLayout linearLayout4 = this.K;
                if (linearLayout4 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout4, new ACListenerS40S0100000_2(msg, 2824));
                }
                Lazy lazy2 = ImStoryChangeShowExperiment.LIZ;
                if (!ImStoryChangeShowExperiment.LIZ(msg.getConversationId(), 2) && (linearLayout = this.K) != null) {
                    linearLayout.setVisibility(8);
                }
                boolean z2 = msg.getLocalCache(10001) instanceof Bitmap;
                View view = this.N;
                if (view != null) {
                    view.setVisibility(8);
                }
                RoundCornerFrameLayout roundCornerFrameLayout5 = this.f10774O;
                if (roundCornerFrameLayout5 != null) {
                    roundCornerFrameLayout5.setVisibility(0);
                }
                if (!message2.isRecalled() && (imageView = this.L) != null) {
                    TimonTransmit.android_view_View_postDelayed(imageView, new Runnable() { // from class: X.0uy9
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            String str;
                            String conversationId;
                            final IMChangeStoryImageAnimFeedViewHolder iMChangeStoryImageAnimFeedViewHolder = this.a;
                            iMChangeStoryImageAnimFeedViewHolder.D = true;
                            if (iMChangeStoryImageAnimFeedViewHolder.LJIJJLI().getWidth() > 0) {
                                iMChangeStoryImageAnimFeedViewHolder.LJJIJIIJIL();
                            } else {
                                TimonTransmit.android_view_View_post(iMChangeStoryImageAnimFeedViewHolder.LJIJJLI(), new Runnable() { // from class: X.0uy8
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        iMChangeStoryImageAnimFeedViewHolder.LJJIJIIJIL();
                                    }
                                });
                            }
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            Message message3 = iMChangeStoryImageAnimFeedViewHolder.c;
                            if (message3 != null && C20456814uR.LIZIZ(message3)) {
                                str = "group";
                            } else {
                                str = "private";
                            }
                            eventMapBuilderNewBuilder.appendParam("chat_type", str);
                            Message message4 = iMChangeStoryImageAnimFeedViewHolder.c;
                            if (message4 != null) {
                                conversationId = message4.getConversationId();
                            } else {
                                conversationId = null;
                            }
                            eventMapBuilderNewBuilder.appendParam("conversation_id", conversationId);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("exchange_photo_reverse_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMChangeStoryImageAnimFeedViewHolder", "com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMChangeStoryImageAnimFeedViewHolder", "mobReverseShow", "()V", "0");
                        }
                    }, 300L);
                }
                LJJIJ(message);
            }
        }
    }

    public static void LJJIJIL(Message message, StoryPictureContent storyPictureContent, View view, SimpleDraweeView simpleDraweeView, TextView textView) {
        if (view != null) {
            view.setVisibility(0);
        }
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZ = String.valueOf(message.getSender());
        c0ff8.LIZ.LIZIZ = message.getSecSender();
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "showLocationContainer-bindUser";
        IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS892S0100000_8(simpleDraweeView, 277));
        if (textView != null) {
            textView.setText(storyPictureContent.getPoiName());
        }
    }
}
