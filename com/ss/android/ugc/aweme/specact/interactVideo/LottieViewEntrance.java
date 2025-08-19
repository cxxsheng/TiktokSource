package com.ss.android.ugc.aweme.specact.interactVideo;

import X.C1139780fen;
import X.C1149970fvE;
import X.C1FOJ;
import X.C1FOU;
import X.C2309971FNg;
import X.InterfaceC1139990ff8;
import X.InterfaceC1383410lzk;
import Y.ACListenerS40S0100000_2;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieListener;
import com.airbnb.lottie.LottieTask;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.specact.interactVideo.InteractVideoService;
import com.ss.android.ugc.aweme.specact.interactVideo.LottieViewEntrance;
import com.ss.android.ugc.aweme.specact.pendant.view.OptimizedLottieAnimationView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS174S1100000_50;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes47.dex */
public final class LottieViewEntrance extends AbstractActivityVideoEntrance {
    public OptimizedLottieAnimationView r;
    public OptimizedLottieAnimationView s;

    /* renamed from: t, reason: collision with root package name */
    public OptimizedLottieAnimationView f12741t;

    @Override // com.ss.android.ugc.aweme.specact.interactVideo.AbstractActivityVideoEntrance
    public final void LJIIL() {
        super.LJIIL();
        OptimizedLottieAnimationView optimizedLottieAnimationView = this.f12741t;
        if (optimizedLottieAnimationView != null) {
            optimizedLottieAnimationView.setImageDrawable(null);
        }
    }

    @Override // com.ss.android.ugc.aweme.specact.interactVideo.AbstractActivityVideoEntrance, X.C1BZ0
    public final void LIZLLL() {
        super.LIZLLL();
        OptimizedLottieAnimationView optimizedLottieAnimationView = this.f12741t;
        if (optimizedLottieAnimationView != null) {
            ViewExtensionsKt.makeGone(optimizedLottieAnimationView);
        }
        OptimizedLottieAnimationView optimizedLottieAnimationView2 = this.r;
        if (optimizedLottieAnimationView2 != null) {
            ViewExtensionsKt.makeGone(optimizedLottieAnimationView2);
        }
        OptimizedLottieAnimationView optimizedLottieAnimationView3 = this.s;
        if (optimizedLottieAnimationView3 != null) {
            ViewExtensionsKt.makeGone(optimizedLottieAnimationView3);
        }
    }

    @Override // com.ss.android.ugc.aweme.specact.interactVideo.AbstractActivityVideoEntrance
    public final void LJIILLIIL() {
        final InputStream inputStreamLIZ;
        OptimizedLottieAnimationView optimizedLottieAnimationView;
        super.LJIILLIIL();
        final OptimizedLottieAnimationView optimizedLottieAnimationView2 = this.f12741t;
        if (optimizedLottieAnimationView2 == null) {
            return;
        }
        C1FOJ c1foj = this.a.LJII;
        String strLJII = null;
        if (c1foj != null) {
            inputStreamLIZ = c1foj.LIZ();
        } else {
            inputStreamLIZ = null;
        }
        if (inputStreamLIZ == null) {
            C1FOU c1fou = this.a;
            C2309971FNg.LIZIZ(1, c1fou.LIZLLL, 1, 0, c1fou.LJFF, null);
            return;
        }
        if (((Boolean) ActivityVideoShowSmallOptimize.LIZ.getValue()).booleanValue() && (optimizedLottieAnimationView = this.r) != null) {
            ViewExtensionsKt.makeGone(optimizedLottieAnimationView);
        }
        C1FOJ c1foj2 = this.a.LJII;
        if (c1foj2 != null) {
            strLJII = c1foj2.LJII();
        }
        optimizedLottieAnimationView2.setImageAssetDelegate(new C1139780fen(strLJII));
        ViewExtensionsKt.LJIIIIZZ(optimizedLottieAnimationView2);
        LJIIJ();
        C1FOU c1fou2 = this.a;
        C2309971FNg.LIZIZ(0, c1fou2.LIZLLL, 1, 0, c1fou2.LJFF, null);
        LottieTask<LottieComposition> lottieTaskFromJsonInputStream = LottieCompositionFactory.fromJsonInputStream(inputStreamLIZ, "mBigEntranceLayout");
        lottieTaskFromJsonInputStream.addListener(new LottieListener() { // from class: X.1FNa
            @Override // com.airbnb.lottie.LottieListener
            public final void onResult(Object obj) throws IOException {
                final Integer numLJFF;
                LottieComposition lottieComposition = (LottieComposition) obj;
                OptimizedLottieAnimationView optimizedLottieAnimationView3 = optimizedLottieAnimationView2;
                Intrinsics.checkNotNull(lottieComposition);
                optimizedLottieAnimationView3.setComposition(lottieComposition);
                C1FOU c1fou3 = this.a;
                c1fou3.getClass();
                C1140990fgk c1140990fgkLIZ = InteractVideoService.LIZLLL().LIZ(c1fou3.LIZLLL);
                if (c1140990fgkLIZ != null && (numLJFF = c1140990fgkLIZ.LJFF()) != null && numLJFF.intValue() != 0) {
                    OptimizedLottieAnimationView optimizedLottieAnimationView4 = this.f12741t;
                    if (optimizedLottieAnimationView4 != null) {
                        optimizedLottieAnimationView4.setMinAndMaxFrame(0, numLJFF.intValue());
                    }
                    OptimizedLottieAnimationView optimizedLottieAnimationView5 = this.f12741t;
                    if (optimizedLottieAnimationView5 != null) {
                        final LottieViewEntrance lottieViewEntrance = this;
                        optimizedLottieAnimationView5.addAnimatorListener(new AnimatorListenerAdapter() { // from class: X.1FKW
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                super.onAnimationEnd(animation);
                                OptimizedLottieAnimationView optimizedLottieAnimationView6 = lottieViewEntrance.f12741t;
                                if (optimizedLottieAnimationView6 != null) {
                                    Integer num = numLJFF;
                                    optimizedLottieAnimationView6.setRepeatCount(-1);
                                    optimizedLottieAnimationView6.setRepeatMode(1);
                                    optimizedLottieAnimationView6.setMinAndMaxFrame(num.intValue(), UserPublishActiveness.INVALID_VALUE);
                                    optimizedLottieAnimationView6.playAnimation();
                                }
                            }
                        });
                    }
                }
                OptimizedLottieAnimationView optimizedLottieAnimationView6 = this.f12741t;
                if (optimizedLottieAnimationView6 != null) {
                    optimizedLottieAnimationView6.playAnimation();
                }
                try {
                    InputStream inputStream = inputStreamLIZ;
                    if (inputStream != null) {
                        inputStream.close();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spe.int24.LottieViewEntrance$showBigView$1$1", "ores", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        lottieTaskFromJsonInputStream.addFailureListener(new LottieListener() { // from class: X.0XhN
            @Override // com.airbnb.lottie.LottieListener
            public final void onResult(Object obj) throws IOException {
                String strCurrentShowTab;
                InterfaceC829820Wa9 homeSideBarAbility;
                ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                String strCurrentShowTab2 = null;
                if (topTabAbility != null) {
                    strCurrentShowTab = topTabAbility.currentShowTab();
                } else {
                    strCurrentShowTab = null;
                }
                if (Intrinsics.areEqual(strCurrentShowTab, "homepage_hot_container")) {
                    IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                    if (bottomTabAbility != null) {
                        strCurrentShowTab2 = bottomTabAbility.currentShowTab();
                    }
                    if (Intrinsics.areEqual(strCurrentShowTab2, "homepage_home") && ((homeSideBarAbility = EzHomePage.INSTANCE.getHomeSideBarAbility()) == null || !homeSideBarAbility.LJIILIIL())) {
                        ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).resumePlay();
                    }
                }
                try {
                    InputStream inputStream = inputStreamLIZ;
                    if (inputStream != null) {
                        inputStream.close();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spe.int24.LottieViewEntrance$showBigView$1$2", "ores", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.specact.interactVideo.AbstractActivityVideoEntrance
    public final void LJIIIZ() {
        OptimizedLottieAnimationView optimizedLottieAnimationView;
        OptimizedLottieAnimationView optimizedLottieAnimationView2;
        OptimizedLottieAnimationView optimizedLottieAnimationView3;
        ImageView imageView;
        super.LJIIIZ();
        View view = this.k;
        FrameLayout frameLayout = null;
        if (view != null) {
            optimizedLottieAnimationView = (OptimizedLottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3tr_res_0x7f0ac17b);
        } else {
            optimizedLottieAnimationView = null;
        }
        this.s = optimizedLottieAnimationView;
        View view2 = this.f12739m;
        if (view2 != null && (optimizedLottieAnimationView2 = (OptimizedLottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._3tp_res_0x7f0ac179)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(optimizedLottieAnimationView2, new ACListenerS40S0100000_2(this, 4034));
        } else {
            optimizedLottieAnimationView2 = null;
        }
        this.r = optimizedLottieAnimationView2;
        View view3 = this.k;
        if (view3 != null && (optimizedLottieAnimationView3 = (OptimizedLottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._3tl_res_0x7f0ac175)) != null) {
            optimizedLottieAnimationView3.setOnConfigurationChangedListener(new InterfaceC1383410lzk() { // from class: X.1FON
                @Override // X.InterfaceC1383410lzk
                public final void onChanged() {
                    LottieViewEntrance lottieViewEntrance = this.LIZ;
                    OptimizedLottieAnimationView optimizedLottieAnimationView4 = lottieViewEntrance.f12741t;
                    if (optimizedLottieAnimationView4 != null) {
                        lottieViewEntrance.LJIJ(optimizedLottieAnimationView4);
                    }
                }
            });
        } else {
            optimizedLottieAnimationView3 = null;
        }
        this.f12741t = optimizedLottieAnimationView3;
        View view4 = this.k;
        if (view4 != null && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id._3tk_res_0x7f0ac174)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 4035));
        } else {
            imageView = null;
        }
        this.c = imageView;
        View view5 = this.k;
        if (view5 != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.amn);
        }
        this.g = frameLayout;
        OptimizedLottieAnimationView optimizedLottieAnimationView4 = this.f12741t;
        if (optimizedLottieAnimationView4 != null) {
            LJIJ(optimizedLottieAnimationView4);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LottieViewEntrance(C1FOU mSubData) {
        super(mSubData);
        Intrinsics.checkNotNullParameter(mSubData, "mSubData");
    }

    @Override // X.C1BZ0
    public final void LIZJ(String showType) {
        Intrinsics.checkNotNullParameter(showType, "showType");
        LJIIZILJ(new ALambdaS174S1100000_50(this, showType, 22));
    }

    @Override // com.ss.android.ugc.aweme.specact.interactVideo.AbstractActivityVideoEntrance
    public final void LJIILJJIL(boolean z) {
        super.LJIILJJIL(z);
        OptimizedLottieAnimationView optimizedLottieAnimationView = this.f12741t;
        if (optimizedLottieAnimationView != null) {
            optimizedLottieAnimationView.setImageDrawable(null);
        }
        if (this.e != null) {
            LJIIZILJ(new ALambdaS934S0100000_50(this, 227));
        }
    }

    public final void LJIIZILJ(final Function1<? super LottieComposition, Unit> function1) {
        C1FOJ c1foj;
        View view = this.e;
        if (view == null || (c1foj = this.a.LJII) == null) {
            return;
        }
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        c1foj.LJIIIIZZ(context, new InterfaceC1139990ff8() { // from class: X.1FNd
            @Override // X.InterfaceC1139990ff8
            public final void onFail(String activityId) {
                Intrinsics.checkNotNullParameter(activityId, "activityId");
                C1FOU c1fou = this.LIZ.a;
                C2309971FNg.LIZIZ(1, c1fou.LIZLLL, 2, 0, c1fou.LJFF, null);
            }

            @Override // X.InterfaceC1139990ff8
            public final void onSuccess(String activityId) {
                final InputStream inputStreamLJI;
                Intrinsics.checkNotNullParameter(activityId, "activityId");
                if (Intrinsics.areEqual(activityId, this.LIZ.a.LIZLLL)) {
                    C1FOJ c1foj2 = this.LIZ.a.LJII;
                    if (c1foj2 != null) {
                        inputStreamLJI = c1foj2.LJI();
                    } else {
                        inputStreamLJI = null;
                    }
                    LottieTask<LottieComposition> lottieTaskFromJsonInputStream = LottieCompositionFactory.fromJsonInputStream(inputStreamLJI, "mSmallEntranceIv");
                    final Function1<LottieComposition, Unit> function12 = function1;
                    final LottieViewEntrance lottieViewEntrance = this.LIZ;
                    lottieTaskFromJsonInputStream.addListener(new LottieListener() { // from class: X.1FNc
                        @Override // com.airbnb.lottie.LottieListener
                        public final void onResult(Object obj) throws IOException {
                            Function1<LottieComposition, Unit> function13 = function12;
                            Intrinsics.checkNotNull(obj);
                            function13.invoke(obj);
                            C1FOU c1fou = lottieViewEntrance.a;
                            C2309971FNg.LIZIZ(0, c1fou.LIZLLL, 2, 0, c1fou.LJFF, null);
                            try {
                                InputStream inputStream = inputStreamLJI;
                                if (inputStream != null) {
                                    inputStream.close();
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spe.int24.LottieViewEntrance$loadSmallLottieRes$1$onSuccess$1", "ores", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                    final LottieViewEntrance lottieViewEntrance2 = this.LIZ;
                    lottieTaskFromJsonInputStream.addFailureListener(new LottieListener() { // from class: X.1FNb
                        @Override // com.airbnb.lottie.LottieListener
                        public final void onResult(Object obj) throws IOException {
                            try {
                                InputStream inputStream = inputStreamLJI;
                                if (inputStream != null) {
                                    inputStream.close();
                                }
                                C1FOU c1fou = lottieViewEntrance2.a;
                                C2309971FNg.LIZIZ(1, c1fou.LIZLLL, 2, 0, c1fou.LJFF, null);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spe.int24.LottieViewEntrance$loadSmallLottieRes$1$onSuccess$2", "ores", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                }
            }
        });
    }

    public final void LJIJ(final OptimizedLottieAnimationView optimizedLottieAnimationView) {
        ViewGroup.LayoutParams layoutParams;
        final int i;
        final int i2;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AbstractActivityVideoEntrance updateResolution(): bigView = ");
        sb.append(optimizedLottieAnimationView);
        campaignLogger.i("activity_video", StringBuilderCache.release(sb));
        int screenWidth = UIUtils.getScreenWidth(this.h);
        int screenHeight = UIUtils.getScreenHeight(this.h);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("AbstractActivityVideoEntrance updateResolution(): 屏幕宽高 = ");
        sb2.append(screenWidth);
        sb2.append(" x ");
        sb2.append(screenHeight);
        campaignLogger.i("activity_video", StringBuilderCache.release(sb2));
        FrameLayout frameLayout = this.g;
        if (frameLayout != null) {
            layoutParams = frameLayout.getLayoutParams();
        } else {
            layoutParams = null;
        }
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        int iMin = (int) (Math.min(screenWidth, screenHeight) * 0.7847f);
        layoutParams.width = iMin;
        layoutParams.height = iMin;
        FrameLayout frameLayout2 = this.g;
        if (frameLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, layoutParams);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("AbstractActivityVideoEntrance updateResolution(): mAnchorLayout 设置宽高 = ");
        sb3.append(iMin);
        campaignLogger.i("activity_video", StringBuilderCache.release(sb3));
        if (screenHeight >= screenWidth) {
            float f = screenWidth * 1.34f;
            float f2 = 2.16691f * f;
            i = (int) f;
            i2 = (int) f2;
            int i3 = (int) (0.59f * f);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("AbstractActivityVideoEntrance updateResolution(): 竖屏: w=");
            sb4.append(f);
            sb4.append(", h=");
            sb4.append(f2);
            sb4.append(", anchorWH=");
            sb4.append(i3);
            sb4.append(", 设置mAnchorLayout宽高 ");
            sb4.append(i3);
            sb4.append(", lottieWidth=");
            sb4.append(i);
            sb4.append(", lottieHeight=");
            sb4.append(i2);
            campaignLogger.i("activity_video", StringBuilderCache.release(sb4));
            FrameLayout frameLayout3 = this.g;
            if (frameLayout3 != null) {
                C1149970fvE.LJII(i3, i3, frameLayout3);
            }
        } else {
            float f3 = screenWidth;
            float f4 = screenHeight / 3.0f;
            if (f3 / 4.0f > f4) {
                f3 = 4 * f4;
                campaignLogger.i("activity_video", "AbstractActivityVideoEntrance updateResolution: screen resolution is more than 4:3");
            }
            int i4 = (int) (0.59f * f3);
            FrameLayout frameLayout4 = this.g;
            if (frameLayout4 != null) {
                C1149970fvE.LJII(i4, i4, frameLayout4);
            }
            i = (int) f3;
            i2 = (int) (2.16691f * f3);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("AbstractActivityVideoEntrance updateResolution(): 横屏: w=");
            sb5.append(f3);
            sb5.append(", anchorWH=");
            sb5.append(i4);
            sb5.append(", 设置mAnchorLayout宽高 ");
            sb5.append(i4);
            sb5.append(", lottieWidth=");
            sb5.append(i);
            sb5.append(", lottieHeight=");
            sb5.append(i2);
            campaignLogger.i("activity_video", StringBuilderCache.release(sb5));
        }
        campaignLogger.i("activity_video", "AbstractActivityVideoEntrance updateResolution(): 大弹窗计算得出最终的宽高:" + i + " x " + i2);
        TimonTransmit.android_view_View_post(optimizedLottieAnimationView, new Runnable() { // from class: X.1EIV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int width = optimizedLottieAnimationView.getWidth();
                int height = optimizedLottieAnimationView.getHeight();
                CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("AbstractActivityVideoEntrance updateResolution():大弹窗初始宽高: width=");
                sb6.append(optimizedLottieAnimationView.getWidth());
                sb6.append(" height=");
                sb6.append(optimizedLottieAnimationView.getHeight());
                campaignLogger2.i("activity_video", StringBuilderCache.release(sb6));
                if (width == 0) {
                    width = i;
                }
                if (height == 0) {
                    height = i2;
                }
                float f5 = width;
                float f6 = height;
                float fMax = Math.max(i / f5, i2 / f6);
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("AbstractActivityVideoEntrance updateResolution():缩放比例: (lottieWidth.toFloat()/width)=");
                sb7.append(i / f5);
                sb7.append(", (lottieHeight.toFloat()/height)=");
                sb7.append(i2 / f6);
                sb7.append(",scale=");
                sb7.append(fMax);
                campaignLogger2.i("activity_video", StringBuilderCache.release(sb7));
                optimizedLottieAnimationView.setScaleX(fMax);
                optimizedLottieAnimationView.setScaleY(fMax);
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("AbstractActivityVideoEntrance updateResolution(): view final scale=");
                sb8.append(fMax);
                campaignLogger2.i("activity_video", StringBuilderCache.release(sb8));
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.specact.interactVideo.AbstractActivityVideoEntrance, X.C1BZ0
    public final void LIZ(Aweme aweme, float f) {
        OptimizedLottieAnimationView optimizedLottieAnimationView;
        OptimizedLottieAnimationView optimizedLottieAnimationView2;
        super.LIZ(aweme, f);
        OptimizedLottieAnimationView optimizedLottieAnimationView3 = this.r;
        if (optimizedLottieAnimationView3 != null && optimizedLottieAnimationView3.getVisibility() == 0 && (optimizedLottieAnimationView = this.r) != null && !optimizedLottieAnimationView.isAnimating() && (optimizedLottieAnimationView2 = this.r) != null) {
            optimizedLottieAnimationView2.playAnimation();
        }
    }
}
