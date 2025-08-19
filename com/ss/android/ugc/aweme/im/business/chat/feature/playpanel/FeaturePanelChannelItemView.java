package com.ss.android.ugc.aweme.im.business.chat.feature.playpanel;

import X.AbstractC1718440ui7;
import X.C0XNL;
import X.C1712310uYE;
import X.C1723450uqC;
import X.C1729980v0j;
import X.C1730100v0v;
import X.C558280LoF;
import Y.AComparatorS55S0000000_1;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.listener.ImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.abtest.ABFeaturePanelExp;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.ImInputDrawerExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.bar.InputChannelItemView;
import com.ss.android.ugc.aweme.im.business.chat.feature.playpanel.FeaturePanelChannelItemView;
import com.ss.android.ugc.aweme.im.business.chat.root.strategy.StrategyConfigManager;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.FeaturePanelBreathAnimationConf;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.resource.StraExitConfig;
import com.ss.android.ugc.aweme.im.service.model.IBusinessData;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public final class FeaturePanelChannelItemView extends InputChannelItemView {
    public boolean k;
    public SessionInfo l;

    /* renamed from: m, reason: collision with root package name */
    public FeaturePanelBreathAnimationConf f10472m;

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.bar.InputChannelItemView
    public final void LJFF() {
        if (this.k) {
            return;
        }
        super.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.bar.InputChannelItemView
    public final Drawable LIZJ(AbstractC1718440ui7 channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        return super.LIZJ(channel);
    }

    public static void LJIIJJI(SpringAnimation springAnimation) {
        springAnimation.setMinimumVisibleChange(0.001f);
        springAnimation.getSpring().setFinalPosition(springAnimation.getSpring().getFinalPosition());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.bar.InputChannelItemView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.playpanel.FeaturePanelChannelItemView", "com_ss_android_ugc_aweme_im_business_chat_feature_playpanel_FeaturePanelChannelItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.bar.InputChannelItemView
    public final void LIZLLL(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        super.LIZLLL(conversationId);
        if (ABIMExperienceOptPart1.LJFF()) {
            View mItemView = getMItemView();
            if (mItemView != null) {
                mItemView.setBackgroundResource(R.color.transparent);
                return;
            }
            return;
        }
        if (ABIMExperienceOptPart1.LJIILJJIL() && !C558280LoF.LJII(conversationId)) {
            View mItemView2 = getMItemView();
            if (mItemView2 == null) {
                return;
            }
            mItemView2.setBackgroundResource(R.drawable.im_bg_feature_panel_channel_btn_reverse);
            return;
        }
        View mItemView3 = getMItemView();
        if (mItemView3 == null) {
            return;
        }
        mItemView3.setBackgroundResource(R.drawable.im_bg_feature_panel_channel_btn);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.bar.InputChannelItemView
    public final void LJ(AbstractC1718440ui7 abstractC1718440ui7) {
        SessionInfo sessionInfo;
        String str;
        String conversationId;
        List<StraExitConfig> listLIZ;
        InputPanelParams inputPanelParams;
        if (abstractC1718440ui7 == null || (inputPanelParams = abstractC1718440ui7.LIZ) == null || (sessionInfo = inputPanelParams.LIZ) == null) {
            sessionInfo = this.l;
        }
        String key = null;
        if (this.k) {
            if (sessionInfo != null) {
                conversationId = sessionInfo.getConversationId();
            } else {
                conversationId = null;
            }
            FeaturePanelBreathAnimationConf featurePanelBreathAnimationConf = this.f10472m;
            if (featurePanelBreathAnimationConf != null) {
                listLIZ = featurePanelBreathAnimationConf.LIZ();
            } else {
                listLIZ = null;
            }
            C1729980v0j.LIZ(conversationId, listLIZ);
        }
        if (sessionInfo != null) {
            String str2 = "default";
            if (!this.k) {
                key = "default";
            } else {
                FeaturePanelBreathAnimationConf featurePanelBreathAnimationConf2 = this.f10472m;
                if (featurePanelBreathAnimationConf2 != null) {
                    key = featurePanelBreathAnimationConf2.getKey();
                }
            }
            if (sessionInfo.getFromHalfScreen()) {
                str = "chat_half";
            } else {
                str = "chat";
            }
            C1712310uYE c1712310uYE = new C1712310uYE("im_input_game_module_click", sessionInfo.getConversationId(), str);
            if (key != null) {
                str2 = key;
            }
            c1712310uYE.LIZJ("button_name", str2);
            c1712310uYE.report();
        }
    }

    public final void LJIIL(final SessionInfo sessionInfo) {
        String exitScope;
        String exitScope2;
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        if (!ABFeaturePanelExp.LIZIZ(sessionInfo)) {
            return;
        }
        StrategyConfigManager strategyConfigManager = StrategyConfigManager.a;
        List<IBusinessData> listLJFF = StrategyConfigManager.LJFF("feature_panel_breath_animation", new C1730100v0v(C1723450uqC.LIZ().LJII(sessionInfo.getConversationId()), null, null, null, null, "FeaturePanelChannelItemView", null, null, null, null, sessionInfo, null, null, null, false, 63422));
        ArrayList arrayList = new ArrayList();
        for (IBusinessData iBusinessData : listLJFF) {
            if ((iBusinessData instanceof FeaturePanelBreathAnimationConf) && iBusinessData != null) {
                arrayList.add(iBusinessData);
            }
        }
        for (final FeaturePanelBreathAnimationConf element : CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS55S0000000_1(25))) {
            String conveId = sessionInfo.getConversationId();
            Intrinsics.checkNotNullParameter(conveId, "conveId");
            Intrinsics.checkNotNullParameter(element, "element");
            element.g = true;
            Pair pairLIZLLL = C1729980v0j.LIZLLL(conveId, element.LIZ());
            boolean zBooleanValue = ((Boolean) pairLIZLLL.getFirst()).booleanValue();
            StraExitConfig straExitConfig = (StraExitConfig) pairLIZLLL.getSecond();
            if (zBooleanValue) {
                if (straExitConfig != null) {
                    exitScope = straExitConfig.getExitScope();
                } else {
                    exitScope = null;
                }
                StraExitConfig.Companion.getClass();
                if (Intrinsics.areEqual(exitScope, StraExitConfig.EXIT_SOCPE_BTN)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("exit btn ");
                    sb.append(element.getConfigName());
                    sb.append('_');
                    sb.append(element.getKey());
                    IMLog.i(StringBuilderCache.release(sb));
                    element.g = false;
                } else {
                    if (straExitConfig != null) {
                        exitScope2 = straExitConfig.getExitScope();
                    } else {
                        exitScope2 = null;
                    }
                    if (Intrinsics.areEqual(exitScope2, StraExitConfig.EXIT_SOCPE_CONFIG)) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("exit config ");
                        sb2.append(element.getConfigName());
                        IMLog.i(StringBuilderCache.release(sb2));
                        element.g = false;
                    }
                }
            }
            if (element.g) {
                IMModuleTag iMModuleTag = IMModuleTag.FeturePanel;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("feature panel animation play, key = ");
                sb3.append(element.getKey());
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb3), null);
                String strLIZJ = element.LIZJ();
                if (strLIZJ != null && !this.k) {
                    this.k = true;
                    this.f10472m = element;
                    this.l = sessionInfo;
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    UrlModel urlModel = new UrlModel();
                    urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(strLIZJ));
                    ImFrescoHelper.LJJIIZI(context, urlModel, new ImageLoadListener() { // from class: X.0v0L
                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                        public final void onProgress(float f) {
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                        public final void onCanceled() {
                            this.a.k = false;
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                        public final void onFailed(Throwable th) {
                            this.a.k = false;
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                        public final void onCompleted(final Bitmap bitmap) {
                            String str;
                            C1275970jCS.LIZ(bitmap);
                            if (bitmap == null) {
                                this.a.k = false;
                                return;
                            }
                            final FeaturePanelChannelItemView featurePanelChannelItemView = this.a;
                            final RemoteImageView mIcon = featurePanelChannelItemView.getMIcon();
                            SessionInfo sessionInfo2 = sessionInfo;
                            FeaturePanelBreathAnimationConf featurePanelBreathAnimationConf = element;
                            if (mIcon == null) {
                                return;
                            }
                            DynamicAnimation.ViewProperty SCALE_X = DynamicAnimation.SCALE_X;
                            Intrinsics.checkNotNullExpressionValue(SCALE_X, "SCALE_X");
                            SpringAnimation springAnimationLJIIJ = FeaturePanelChannelItemView.LJIIJ(mIcon, SCALE_X, 0.0f, 1322.0f, 54.55f);
                            DynamicAnimation.ViewProperty SCALE_Y = DynamicAnimation.SCALE_Y;
                            Intrinsics.checkNotNullExpressionValue(SCALE_Y, "SCALE_Y");
                            SpringAnimation springAnimationLJIIJ2 = FeaturePanelChannelItemView.LJIIJ(mIcon, SCALE_Y, 0.0f, 1322.0f, 54.55f);
                            DynamicAnimation.ViewProperty ALPHA = DynamicAnimation.ALPHA;
                            Intrinsics.checkNotNullExpressionValue(ALPHA, "ALPHA");
                            SpringAnimation springAnimationLJIIJ3 = FeaturePanelChannelItemView.LJIIJ(mIcon, ALPHA, 0.0f, 1322.0f, 54.55f);
                            FeaturePanelChannelItemView.LJIIJJI(springAnimationLJIIJ);
                            FeaturePanelChannelItemView.LJIIJJI(springAnimationLJIIJ2);
                            FeaturePanelChannelItemView.LJIIJJI(springAnimationLJIIJ3);
                            final SpringAnimation springAnimationLJIIJ4 = FeaturePanelChannelItemView.LJIIJ(mIcon, SCALE_X, 1.3f, 275.4f, 20.0f);
                            final SpringAnimation springAnimationLJIIJ5 = FeaturePanelChannelItemView.LJIIJ(mIcon, SCALE_Y, 1.3f, 275.4f, 20.0f);
                            final SpringAnimation springAnimationLJIIJ6 = FeaturePanelChannelItemView.LJIIJ(mIcon, ALPHA, 1.0f, 275.4f, 20.0f);
                            FeaturePanelChannelItemView.LJIIJJI(springAnimationLJIIJ4);
                            FeaturePanelChannelItemView.LJIIJJI(springAnimationLJIIJ5);
                            FeaturePanelChannelItemView.LJIIJJI(springAnimationLJIIJ6);
                            final ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            valueAnimatorOfFloat.setDuration(800L);
                            final SpringAnimation springAnimationLJIIJ7 = FeaturePanelChannelItemView.LJIIJ(mIcon, SCALE_X, 0.0f, 400.0f, 30.0f);
                            final SpringAnimation springAnimationLJIIJ8 = FeaturePanelChannelItemView.LJIIJ(mIcon, SCALE_Y, 0.0f, 400.0f, 30.0f);
                            final SpringAnimation springAnimationLJIIJ9 = FeaturePanelChannelItemView.LJIIJ(mIcon, ALPHA, 0.0f, 400.0f, 30.0f);
                            FeaturePanelChannelItemView.LJIIJJI(springAnimationLJIIJ7);
                            FeaturePanelChannelItemView.LJIIJJI(springAnimationLJIIJ8);
                            FeaturePanelChannelItemView.LJIIJJI(springAnimationLJIIJ9);
                            final SpringAnimation springAnimationLJIIJ10 = FeaturePanelChannelItemView.LJIIJ(mIcon, SCALE_X, 1.0f, 400.0f, 30.0f);
                            final SpringAnimation springAnimationLJIIJ11 = FeaturePanelChannelItemView.LJIIJ(mIcon, SCALE_Y, 1.0f, 400.0f, 30.0f);
                            final SpringAnimation springAnimationLJIIJ12 = FeaturePanelChannelItemView.LJIIJ(mIcon, ALPHA, 1.0f, 400.0f, 30.0f);
                            FeaturePanelChannelItemView.LJIIJJI(springAnimationLJIIJ10);
                            FeaturePanelChannelItemView.LJIIJJI(springAnimationLJIIJ11);
                            FeaturePanelChannelItemView.LJIIJJI(springAnimationLJIIJ12);
                            springAnimationLJIIJ.addEndListener(new DynamicAnimation.OnAnimationEndListener() { // from class: X.0frE
                                @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener
                                public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
                                    mIcon.setImageBitmap(bitmap);
                                    springAnimationLJIIJ4.start();
                                    springAnimationLJIIJ5.start();
                                    springAnimationLJIIJ6.start();
                                }
                            });
                            springAnimationLJIIJ4.addEndListener(new DynamicAnimation.OnAnimationEndListener() { // from class: X.0v0M
                                @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener
                                public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
                                    valueAnimatorOfFloat.start();
                                }
                            });
                            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0WXS
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationCancel(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationRepeat(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    springAnimationLJIIJ7.start();
                                    springAnimationLJIIJ8.start();
                                    springAnimationLJIIJ9.start();
                                }
                            });
                            springAnimationLJIIJ7.addEndListener(new DynamicAnimation.OnAnimationEndListener() { // from class: X.0ujF
                                @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener
                                public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) throws Resources.NotFoundException {
                                    Drawable drawableLIZJ;
                                    AbstractC1718440ui7 channel = featurePanelChannelItemView.getChannel();
                                    if (channel != null) {
                                        FeaturePanelChannelItemView featurePanelChannelItemView2 = featurePanelChannelItemView;
                                        if (ImInputDrawerExp.LIZIZ(null) && channel.LIZLLL != null) {
                                            drawableLIZJ = channel.LIZLLL;
                                        } else {
                                            drawableLIZJ = featurePanelChannelItemView2.LIZJ(channel);
                                        }
                                        RemoteImageView mIcon2 = featurePanelChannelItemView2.getMIcon();
                                        if (mIcon2 != null) {
                                            mIcon2.setImageDrawable(drawableLIZJ);
                                        }
                                    }
                                    springAnimationLJIIJ10.start();
                                    springAnimationLJIIJ11.start();
                                    springAnimationLJIIJ12.start();
                                }
                            });
                            springAnimationLJIIJ10.addEndListener(new DynamicAnimation.OnAnimationEndListener() { // from class: X.0v0N
                                @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener
                                public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
                                    featurePanelChannelItemView.k = false;
                                }
                            });
                            springAnimationLJIIJ.start();
                            springAnimationLJIIJ2.start();
                            springAnimationLJIIJ3.start();
                            C1729980v0j.LJI(sessionInfo2.getConversationId(), featurePanelBreathAnimationConf.LIZ());
                            if (sessionInfo2.getFromHalfScreen()) {
                                str = "chat_half";
                            } else {
                                str = "chat";
                            }
                            C1712310uYE c1712310uYE = new C1712310uYE("im_input_game_module_show", sessionInfo2.getConversationId(), str);
                            c1712310uYE.LIZJ("button_name", featurePanelBreathAnimationConf.getKey());
                            c1712310uYE.report();
                        }
                    }, -1, -1, "ImFrescoHelper.loadBitmapLighten");
                    return;
                }
                return;
            }
            IMModuleTag iMModuleTag2 = IMModuleTag.FeturePanel;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("feature panel animation config is invalid, key = ");
            sb4.append(element.getKey());
            IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb4), null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeaturePanelChannelItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static SpringAnimation LJIIJ(RemoteImageView remoteImageView, DynamicAnimation.ViewProperty viewProperty, float f, float f2, float f3) {
        SpringAnimation springAnimation = new SpringAnimation(remoteImageView, viewProperty);
        SpringForce springForce = new SpringForce(f);
        springForce.setStiffness(f2);
        springForce.setDampingRatio(f3 / (2 * ((float) Math.sqrt(f2))));
        springAnimation.setSpring(springForce);
        springAnimation.setStartVelocity(0.0f);
        return springAnimation;
    }
}
