package com.ss.android.ugc.aweme.profile.panda.avatar;

import X.AbstractViewOnClickListenerC2164708Ti;
import X.C0W3D;
import X.C0XZV;
import X.C10RI;
import X.C10TV;
import X.C10W6;
import X.C11B3;
import X.C1280360jJX;
import X.C1758240vkJ;
import X.C1783520wP5;
import X.C19348710g6;
import X.C19499311Am;
import X.C19499511Ao;
import X.C19499611Ap;
import X.C19500211Av;
import X.C1AVY;
import X.C221200mV;
import X.C2264041Dcl;
import X.C290730BKy;
import X.C914610Znc;
import X.C928760aAR;
import X.InterfaceC19500511Ay;
import X.RunnableC19499411An;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS175S0100000_38;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieOnCompositionLoadedListener;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.value.LottieFrameInfo;
import com.airbnb.lottie.value.SimpleLottieValueCallback;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.depend.model.live.LabelInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.widget.DuxRadiusImageView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AnimationImageView;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarBorderView;
import com.ss.android.ugc.aweme.clonex.CloneXSmartAvatarView;
import com.ss.android.ugc.aweme.commercialize.IAvatarDecorationViewService;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService;
import com.ss.android.ugc.aweme.commercialize.service.AvatarDecorationViewService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.draft.model.DataTransferHelperKt;
import com.ss.android.ugc.aweme.experiment.OptDrawLeakV1;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.avatar.PandaHeaderAvatar;
import com.ss.android.ugc.aweme.profile.panda.core.PandaEventViewModel;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.settings.LoadLiveDynamicLabelSetting;
import com.ss.android.ugc.aweme.profile.ui.widget.AvatarLiveCircleView;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.sharer.panelmodel.view.RoundLayout;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.aweme.views.DmtGradientDrawableTextView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import defpackage.v2;
import java.io.File;
import java.util.List;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public abstract class PandaHeaderAvatar extends C10TV implements ByteXGenericLifecycleObserver {
    public static final /* synthetic */ int H = 0;
    public int A;
    public Drawable B;
    public boolean C;
    public boolean D;
    public RunnableC19499411An E;
    public InterfaceC19500511Ay F;
    public final C19499311Am G;
    public boolean d;
    public final String e = "PandaHeaderAvatar";
    public final int f;
    public FrameLayout g;
    public View h;
    public View i;
    public SmartAvatarBorderView j;
    public CloneXSmartAvatarView k;
    public AvatarLiveCircleView l;

    /* renamed from: m, reason: collision with root package name */
    public SmartImageView f11822m;
    public AnimationImageView n;
    public FrameLayout o;
    public FrameLayout p;
    public LottieAnimationView q;
    public IAvatarDecorationViewService r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public SmartImageView f11823t;
    public RoundLayout u;
    public User v;
    public long w;
    public final IFeedRawAdLogService x;
    public boolean y;
    public int z;

    @Override // X.C10TV
    public final boolean LJJLIIIJ() {
        return true;
    }

    public abstract void LJJZZIII(User user);

    public abstract void LJL(boolean z, boolean z2, DisplayLiveSource displayLiveSource);

    public abstract void LJLIIIL(UrlModel urlModel);

    public abstract void LJLIIL(UrlModel urlModel);

    public void LJLJI(File localFile) {
        Intrinsics.checkNotNullParameter(localFile, "localFile");
    }

    public abstract void LJLJL();

    public abstract void LJLLILLLL();

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // X.C10TV
    public final View LJJJJZ() {
        return this.g;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class DisplayLiveSource {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DisplayLiveSource[] $VALUES;
        public static final DisplayLiveSource DEFAULT;
        public static final DisplayLiveSource LIVE_LIFE;
        public static final DisplayLiveSource PREVIEW_END;
        public static final DisplayLiveSource RESUME;
        public static final DisplayLiveSource USER_SET_VISIBLE;

        public static EnumEntries<DisplayLiveSource> getEntries() {
            return $ENTRIES;
        }

        public static DisplayLiveSource[] values() {
            return (DisplayLiveSource[]) $VALUES.clone();
        }

        static {
            DisplayLiveSource displayLiveSource = new DisplayLiveSource("DEFAULT", 0);
            DEFAULT = displayLiveSource;
            DisplayLiveSource displayLiveSource2 = new DisplayLiveSource("RESUME", 1);
            RESUME = displayLiveSource2;
            DisplayLiveSource displayLiveSource3 = new DisplayLiveSource("USER_SET_VISIBLE", 2);
            USER_SET_VISIBLE = displayLiveSource3;
            DisplayLiveSource displayLiveSource4 = new DisplayLiveSource("PREVIEW_END", 3);
            PREVIEW_END = displayLiveSource4;
            DisplayLiveSource displayLiveSource5 = new DisplayLiveSource("LIVE_LIFE", 4);
            LIVE_LIFE = displayLiveSource5;
            DisplayLiveSource[] displayLiveSourceArr = {displayLiveSource, displayLiveSource2, displayLiveSource3, displayLiveSource4, displayLiveSource5};
            $VALUES = displayLiveSourceArr;
            $ENTRIES = EnumEntriesKt.enumEntries(displayLiveSourceArr);
        }

        public static DisplayLiveSource valueOf(String str) {
            return (DisplayLiveSource) Enum.valueOf(DisplayLiveSource.class, str);
        }

        public DisplayLiveSource(String str, int i) {
        }
    }

    public final void LJLLLLLL() {
        SmartAvatarBorderView smartAvatarBorderView = this.j;
        if (smartAvatarBorderView != null) {
            smartAvatarBorderView.setBackgroundResource(R.drawable.__res_0x7f084ea2);
        }
        int i = this.f;
        SmartAvatarBorderView smartAvatarBorderView2 = this.j;
        if (smartAvatarBorderView2 != null) {
            smartAvatarBorderView2.setPadding(i, i, i, i);
        }
    }

    public final void LJLL() {
        AnimationImageView animationImageView = this.n;
        if (animationImageView != null) {
            animationImageView.setVisibility(8);
            animationImageView.cancelAnimation();
            animationImageView.removeAllAnimatorListeners();
        }
        LottieAnimationView lottieAnimationView = this.q;
        if (lottieAnimationView != null) {
            RunnableC19499411An runnableC19499411An = this.E;
            if (runnableC19499411An != null) {
                FrameLayout frameLayout = this.g;
                if (frameLayout != null) {
                    TimonTransmit.android_view_View_removeCallbacks(frameLayout, runnableC19499411An);
                }
                this.E = null;
            }
            lottieAnimationView.setVisibility(8);
            lottieAnimationView.cancelAnimation();
        }
    }

    public final void LJLLJ() {
        LJLL();
        AvatarLiveCircleView avatarLiveCircleView = this.l;
        if (avatarLiveCircleView != null) {
            avatarLiveCircleView.setVisibility(8);
        }
        FrameLayout frameLayout = this.p;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
            frameLayout.setVisibility(8);
        }
        SmartImageView smartImageView = this.f11822m;
        if (smartImageView != null && smartImageView.getVisibility() == 0) {
            return;
        }
        LJLLLLLL();
    }

    public final Aweme getAweme() {
        Aweme aweme;
        C19348710g6 c19348710g6LJJJJLL = LJJJJLL();
        String authorUid = null;
        if (c19348710g6LJJJJLL != null) {
            aweme = c19348710g6LJJJJLL.LIZIZ;
            if (aweme != null) {
                return aweme;
            }
        } else {
            aweme = null;
        }
        Aweme awemeLJJJJLI = LJJJJLI();
        if (awemeLJJJJLI != null) {
            authorUid = awemeLJJJJLI.getAuthorUid();
        }
        if (TextUtils.equals(authorUid, C10W6.LJII(this.v))) {
            return LJJJJLI();
        }
        return aweme;
    }

    @Override // X.C10TV
    public void LJJIIZI() {
        IAvatarDecorationViewService iAvatarDecorationViewService = this.r;
        if (iAvatarDecorationViewService != null) {
            iAvatarDecorationViewService.LJI();
        }
        View view = this.h;
        if (view != null) {
            view.setBackground(this.B);
        }
        LJLLLLLL();
        LJLL();
        AvatarLiveCircleView avatarLiveCircleView = this.l;
        if (avatarLiveCircleView != null) {
            avatarLiveCircleView.setVisibility(8);
        }
        FrameLayout frameLayout = this.p;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
            frameLayout.setVisibility(8);
        }
        SmartImageView smartImageView = this.f11822m;
        if (smartImageView != null) {
            smartImageView.setVisibility(8);
            smartImageView.stopAnimation();
        }
        if (!LJJJLIIL()) {
            SmartAvatarBorderView smartAvatarBorderView = this.j;
            if (smartAvatarBorderView != null) {
                smartAvatarBorderView.setImageURI("");
            }
            SmartAvatarBorderView smartAvatarBorderView2 = this.j;
            if (smartAvatarBorderView2 != null) {
                smartAvatarBorderView2.setPlaceholderImage(R.drawable.ic_img_signin_defaultavatar);
            }
            CloneXSmartAvatarView cloneXSmartAvatarView = this.k;
            if (cloneXSmartAvatarView != null) {
                cloneXSmartAvatarView.setImageURI("");
            }
            CloneXSmartAvatarView cloneXSmartAvatarView2 = this.k;
            if (cloneXSmartAvatarView2 != null) {
                cloneXSmartAvatarView2.setPlaceholderImage(R.drawable.ic_img_signin_defaultavatar);
            }
        }
    }

    public PandaHeaderAvatar() {
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        UIUtils.dip2Px(appContextManager.getApplicationContext(), 67.0f);
        UIUtils.dip2Px(appContextManager.getApplicationContext(), 25.0f);
        UIUtils.dip2Px(appContextManager.getApplicationContext(), 10.0f);
        UIUtils.dip2Px(appContextManager.getApplicationContext(), 9.0f);
        UIUtils.dip2Px(appContextManager.getApplicationContext(), -4.0f);
        UIUtils.dip2Px(appContextManager.getApplicationContext(), -3.0f);
        UIUtils.dip2Px(appContextManager.getApplicationContext(), -2.0f);
        UIUtils.dip2Px(appContextManager.getApplicationContext(), 3.5f);
        UIUtils.dip2Px(appContextManager.getApplicationContext(), 1.5f);
        this.f = (int) UIUtils.dip2Px(appContextManager.getApplicationContext(), 2.0f);
        UIUtils.dip2Px(appContextManager.getApplicationContext(), 3.0f);
        UIUtils.dip2Px(appContextManager.getApplicationContext(), -0.5f);
        this.x = FeedRawAdLogServiceImpl.LJLLI();
        this.y = true;
        this.A = -1;
        this.G = new C19499311Am(this);
    }

    public final void LJLLLL() {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        ViewGroup.LayoutParams layoutParams4;
        AvatarLiveCircleView avatarLiveCircleView = this.l;
        int i = C0XZV.LIZ;
        C10RI.LJIJJ(112, avatarLiveCircleView);
        AvatarLiveCircleView avatarLiveCircleView2 = this.l;
        if (avatarLiveCircleView2 != null) {
            avatarLiveCircleView2.setPaintStrokeWidth(2.0f);
        }
        AvatarLiveCircleView avatarLiveCircleView3 = this.l;
        if (avatarLiveCircleView3 != null) {
            avatarLiveCircleView3.setStrokeWidth(PandaViewUtils.LJIIL(2.0f));
        }
        AvatarLiveCircleView avatarLiveCircleView4 = this.l;
        if (avatarLiveCircleView4 != null) {
            avatarLiveCircleView4.setPadding(0, 0, 0, 0);
        }
        ViewGroup.LayoutParams layoutParams5 = null;
        if (C10W6.LJJI(this.v)) {
            FrameLayout frameLayout = this.o;
            if (frameLayout != null) {
                layoutParams5 = frameLayout.getLayoutParams();
            }
            if (layoutParams5 instanceof FrameLayout.LayoutParams) {
                FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) layoutParams5;
                layoutParams6.setMargins(0, 0, -PandaViewUtils.LJIIL(3.0f), -PandaViewUtils.LJIIL(5.0f));
                layoutParams6.gravity = 8388693;
                layoutParams6.width = PandaViewUtils.LJIIL(60.0f);
                layoutParams6.height = PandaViewUtils.LJIIL(20.0f);
            }
            AnimationImageView animationImageView = this.n;
            if (animationImageView != null && (layoutParams4 = animationImageView.getLayoutParams()) != null) {
                layoutParams4.width = PandaViewUtils.LJIIL(60.0f);
            }
            AnimationImageView animationImageView2 = this.n;
            if (animationImageView2 != null && (layoutParams3 = animationImageView2.getLayoutParams()) != null) {
                layoutParams3.height = PandaViewUtils.LJIIL(20.0f);
            }
        } else {
            FrameLayout frameLayout2 = this.o;
            if (frameLayout2 != null) {
                layoutParams5 = frameLayout2.getLayoutParams();
            }
            if (layoutParams5 instanceof FrameLayout.LayoutParams) {
                FrameLayout.LayoutParams layoutParams7 = (FrameLayout.LayoutParams) layoutParams5;
                layoutParams7.setMargins(0, 0, 0, -PandaViewUtils.LJIIL(5.0f));
                layoutParams7.gravity = 81;
                layoutParams7.width = PandaViewUtils.LJIIL(64.0f);
                layoutParams7.height = PandaViewUtils.LJIIL(20.0f);
            }
            AnimationImageView animationImageView3 = this.n;
            if (animationImageView3 != null && (layoutParams2 = animationImageView3.getLayoutParams()) != null) {
                layoutParams2.width = PandaViewUtils.LJIIL(64.0f);
            }
            AnimationImageView animationImageView4 = this.n;
            if (animationImageView4 != null && (layoutParams = animationImageView4.getLayoutParams()) != null) {
                layoutParams.height = PandaViewUtils.LJIIL(20.0f);
            }
        }
        AnimationImageView animationImageView5 = this.n;
        if (animationImageView5 != null) {
            animationImageView5.addLottieOnCompositionLoadedListener(new LottieOnCompositionLoadedListener() { // from class: X.11Aq
                @Override // com.airbnb.lottie.LottieOnCompositionLoadedListener
                public final void onCompositionLoaded(LottieComposition lottieComposition) {
                    AnimationImageView animationImageView6 = this.LIZ.n;
                    if (animationImageView6 != null) {
                        animationImageView6.addValueCallback(new KeyPath("**", "描边 1"), (KeyPath) LottieProperty.LJIIJ, (SimpleLottieValueCallback<KeyPath>) new SimpleLottieValueCallback() { // from class: X.11At
                            @Override // com.airbnb.lottie.value.SimpleLottieValueCallback
                            public final Object getValue(LottieFrameInfo lottieFrameInfo) {
                                return Float.valueOf(0.0f);
                            }
                        });
                    }
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.11An, java.lang.Runnable] */
    public final void LJZ() {
        AnimationImageView animationImageView;
        String str;
        T t2;
        T t3;
        AnimationImageView animationImageView2;
        if (!this.D) {
            AnimationImageView animationImageView3 = this.n;
            if (animationImageView3 != null) {
                animationImageView3.setVisibility(0);
            }
            SmartAvatarBorderView smartAvatarBorderView = this.j;
            if (smartAvatarBorderView != null && (animationImageView2 = this.n) != null && animationImageView2.getVisibility() == 0) {
                smartAvatarBorderView.setContentDescription(ResUtilKt.getString(R.string.__res_0x7f116d1d));
            }
            AnimationImageView animationImageView4 = this.n;
            if (animationImageView4 != null) {
                if (C928760aAR.LIZ(this.v)) {
                    if (TiktokSkinHelper.isNightMode()) {
                        str = "profile_vs_shoubo_android.json";
                    } else {
                        str = "profile_vs_shoubo_android_light.json";
                    }
                } else if (C10W6.LJJI(this.v)) {
                    str = "profile_vs_live_android.json";
                } else {
                    User user = this.v;
                    if (user != null && user.liveStatus == 2) {
                        CallScope callScope = new CallScope();
                        AwemePaasTargetUtilsKt.getCurrentAppTarget();
                        if (!callScope.getHasMatched()) {
                            CallResult callResult = callScope.getCallResult();
                            if (TiktokSkinHelper.isNightMode()) {
                                t3 = "profile_tag_live_link_open_dark.json";
                            } else {
                                t3 = "profile_tag_live_link_open_light.json";
                            }
                            callResult.value = t3;
                        }
                        str = (String) callScope.getCallResult().value;
                    } else {
                        CallScope callScope2 = new CallScope();
                        AwemePaasTargetUtilsKt.getCurrentAppTarget();
                        if (!callScope2.getHasMatched()) {
                            CallResult callResult2 = callScope2.getCallResult();
                            if (TiktokSkinHelper.isNightMode()) {
                                t2 = "profile_tag_live_open_dark.json";
                            } else {
                                t2 = "profile_tag_live_open_light.json";
                            }
                            callResult2.value = t2;
                        }
                        str = (String) callScope2.getCallResult().value;
                    }
                }
                animationImageView4.setAnimation(str);
            }
            if (!LJJJLIIL() && C928760aAR.LIZIZ(this.v) && (animationImageView = this.n) != null) {
                animationImageView.addValueCallback(new KeyPath("bg", "**"), (KeyPath) LottieProperty.COLOR_FILTER, (SimpleLottieValueCallback<KeyPath>) new SimpleLottieValueCallback() { // from class: X.11As
                    @Override // com.airbnb.lottie.value.SimpleLottieValueCallback
                    public final Object getValue(LottieFrameInfo lottieFrameInfo) {
                        return new PorterDuffColorFilter(this.LIZ.z, PorterDuff.Mode.SRC_ATOP);
                    }
                });
            }
            if (!this.d) {
                AnimationImageView animationImageView5 = this.n;
                if (animationImageView5 != null) {
                    animationImageView5.playAnimation();
                }
                this.d = true;
            }
            ?? r3 = new Runnable() { // from class: X.11An
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.a.q, "alpha", 0.0f, 1.0f);
                    objectAnimatorOfFloat.setDuration(200L);
                    final PandaHeaderAvatar pandaHeaderAvatar = this.a;
                    TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.11Ar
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
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            LottieAnimationView lottieAnimationView = pandaHeaderAvatar.q;
                            if (lottieAnimationView != null) {
                                lottieAnimationView.resumeAnimation();
                            }
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            LottieAnimationView lottieAnimationView = pandaHeaderAvatar.q;
                            if (lottieAnimationView != null) {
                                lottieAnimationView.setVisibility(0);
                            }
                            LottieAnimationView lottieAnimationView2 = pandaHeaderAvatar.q;
                            if (lottieAnimationView2 != null) {
                                lottieAnimationView2.resumeAnimation();
                            }
                        }
                    });
                    objectAnimatorOfFloat.start();
                }
            };
            FrameLayout frameLayout = this.g;
            if (frameLayout != null) {
                TimonTransmit.android_view_View_postDelayed(frameLayout, r3, 200L);
            }
            this.E = r3;
        }
    }

    /* JADX WARN: Type inference failed for: r0v77, types: [T, kotlin.Unit] */
    public final void LJLLL() {
        Context context;
        String uid;
        String str;
        LabelInfo labelInfo;
        DuxRadiusImageView duxRadiusImageView;
        DmtGradientDrawableTextView dmtGradientDrawableTextView;
        LabelInfo labelInfo2;
        ImageModel wholeLabel;
        List<String> list;
        DmtGradientDrawableTextView dmtGradientDrawableTextView2;
        AnimationImageView animationImageView;
        FrameLayout frameLayout;
        User user = this.v;
        if (user == null) {
            return;
        }
        SmartImageView smartImageView = this.f11822m;
        if (smartImageView != null) {
            smartImageView.setVisibility(8);
            smartImageView.stopAnimation();
        }
        if (!this.y || this.n == null) {
            return;
        }
        LJLLILLLL();
        SmartAvatarBorderView smartAvatarBorderView = this.j;
        if (smartAvatarBorderView != null) {
            smartAvatarBorderView.setBackgroundResource(0);
        }
        SmartAvatarBorderView smartAvatarBorderView2 = this.j;
        if (smartAvatarBorderView2 != null) {
            smartAvatarBorderView2.setPadding(0, 0, 0, 0);
        }
        AvatarLiveCircleView avatarLiveCircleView = this.l;
        if (avatarLiveCircleView != null) {
            int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF1764");
            int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ED3495");
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Unit.INSTANCE;
            }
            callScope.getCallResult();
            if (C928760aAR.LIZ(user)) {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0075FF");
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#15B1F4");
            }
            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 100.0f, 100.0f, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2, Shader.TileMode.MIRROR);
            Paint paint = avatarLiveCircleView.a;
            if (paint != null) {
                paint.setShader(linearGradient);
            }
            Paint paint2 = avatarLiveCircleView.g;
            if (paint2 != null) {
                paint2.setShader(linearGradient);
            }
            avatarLiveCircleView.postInvalidate();
        }
        AvatarLiveCircleView avatarLiveCircleView2 = this.l;
        if (avatarLiveCircleView2 != null) {
            avatarLiveCircleView2.setVisibility(0);
        }
        if (((Boolean) LoadLiveDynamicLabelSetting.LIZ.getValue()).booleanValue()) {
            FrameLayout frameLayout2 = this.g;
            C19500211Av c19500211AvLJIILLIIL = null;
            if (frameLayout2 != null) {
                context = frameLayout2.getContext();
            } else {
                context = null;
            }
            User user2 = this.v;
            if (user2 != null) {
                uid = user2.getUid();
            } else {
                uid = null;
            }
            long jLJFF = DataTransferHelperKt.LJFF(uid);
            User user3 = this.v;
            if (user3 != null) {
                str = user3.roomData;
            } else {
                str = null;
            }
            Room roomLIZ = C290730BKy.LIZ(str);
            if (context != null && jLJFF != 0 && roomLIZ != null && roomLIZ.getId() != 0 && (labelInfo = roomLIZ.dynamicLabel) != null && labelInfo.getWholeLabel() != null) {
                if (this.F == null) {
                    ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
                    if (iLiveOuterServiceLLLLLLIL != null) {
                        c19500211AvLJIILLIIL = iLiveOuterServiceLLLLLLIL.LJIILLIIL(context);
                    }
                    this.F = c19500211AvLJIILLIIL;
                }
                final C19499511Ao c19499511Ao = new C19499511Ao(roomLIZ, new C1758240vkJ(0), 4);
                InterfaceC19500511Ay interfaceC19500511Ay = this.F;
                if (interfaceC19500511Ay != null) {
                    C19500211Av c19500211Av = (C19500211Av) interfaceC19500511Ay;
                    if (c19500211Av.LIZIZ == null) {
                        c19500211Av.LIZIZ = new C914610Znc(c19500211Av.LIZ);
                    }
                    C914610Znc c914610Znc = c19500211Av.LIZIZ;
                    if (c914610Znc != null && (frameLayout = this.p) != null && frameLayout.indexOfChild(c914610Znc) < 0) {
                        FrameLayout frameLayout3 = this.p;
                        if (frameLayout3 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout3);
                        }
                        FrameLayout frameLayout4 = this.p;
                        if (frameLayout4 != null) {
                            frameLayout4.addView(c914610Znc);
                        }
                    }
                }
                FrameLayout frameLayout5 = this.p;
                if (frameLayout5 != null) {
                    frameLayout5.setVisibility(0);
                }
                SmartAvatarBorderView smartAvatarBorderView3 = this.j;
                if (smartAvatarBorderView3 != null && (animationImageView = this.n) != null && animationImageView.getVisibility() == 0) {
                    smartAvatarBorderView3.setContentDescription(ResUtilKt.getString(R.string.__res_0x7f116d1d));
                }
                InterfaceC19500511Ay interfaceC19500511Ay2 = this.F;
                if (interfaceC19500511Ay2 != null) {
                    final C19499311Am c19499311Am = this.G;
                    final C914610Znc c914610Znc2 = ((C19500211Av) interfaceC19500511Ay2).LIZIZ;
                    if (c914610Znc2 != null) {
                        DuxRadiusImageView duxRadiusImageView2 = c914610Znc2.b;
                        if ((duxRadiusImageView2 == null || duxRadiusImageView2.getVisibility() != 0) && (duxRadiusImageView = c914610Znc2.b) != null) {
                            duxRadiusImageView.setVisibility(0);
                        }
                        DmtGradientDrawableTextView dmtGradientDrawableTextView3 = c914610Znc2.c;
                        if ((dmtGradientDrawableTextView3 == null || dmtGradientDrawableTextView3.getVisibility() != 8) && (dmtGradientDrawableTextView = c914610Znc2.c) != null) {
                            dmtGradientDrawableTextView.setVisibility(8);
                        }
                        C1758240vkJ c1758240vkJ = c19499511Ao.LIZIZ;
                        if (c1758240vkJ != null) {
                            c914610Znc2.LIZ(c1758240vkJ.LIZ, c1758240vkJ.LIZIZ, c914610Znc2.b);
                        }
                        C19499611Ap c19499611Ap = c19499511Ao.LIZJ;
                        if (c19499611Ap != null) {
                            c914610Znc2.LIZ(c19499611Ap.LIZ, c19499611Ap.LIZIZ, c914610Znc2.c);
                        }
                        C19499611Ap c19499611Ap2 = c19499511Ao.LIZJ;
                        if (c19499611Ap2 != null) {
                            DmtGradientDrawableTextView dmtGradientDrawableTextView4 = c914610Znc2.c;
                            if (dmtGradientDrawableTextView4 != null) {
                                dmtGradientDrawableTextView4.setText(c19499611Ap2.LIZJ);
                            }
                            int i = c19499611Ap2.LIZLLL;
                            if (i > 0 && (dmtGradientDrawableTextView2 = c914610Znc2.c) != null) {
                                dmtGradientDrawableTextView2.setTextSize(1, i);
                            }
                            try {
                                int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(c19499611Ap2.LJ);
                                DmtGradientDrawableTextView dmtGradientDrawableTextView5 = c914610Znc2.c;
                                if (dmtGradientDrawableTextView5 != null) {
                                    dmtGradientDrawableTextView5.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor3);
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dyn35.liv504", "ada1defcon", "java/lang/Exception", ProfileManager.VERSION);
                                ALogger.e(c914610Znc2.a, e);
                            }
                        }
                        Room room = c19499511Ao.LIZ;
                        if (room != null && (labelInfo2 = room.dynamicLabel) != null && (wholeLabel = labelInfo2.getWholeLabel()) != null && (list = wholeLabel.mUrls) != null) {
                            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(list));
                            lightenImageRequestBuilderLoad.with(c914610Znc2.getContext());
                            lightenImageRequestBuilderLoad.callerId(c914610Znc2.a);
                            lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.11Al
                                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                                public final void onFailed(Throwable th) {
                                    ALogger.e(c914610Znc2.a, "load bitmap failed", th);
                                    InterfaceC19500311Aw interfaceC19500311Aw = c19499311Am;
                                    if (interfaceC19500311Aw != null) {
                                        interfaceC19500311Aw.onLoadFailed(th);
                                    }
                                }

                                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                                public final void onCompleted(Bitmap bitmap) {
                                    if (bitmap == null) {
                                        ALogger.i(c914610Znc2.a, "load empty bitmap");
                                        if (c19499511Ao.LIZJ != null) {
                                            C914610Znc c914610Znc3 = c914610Znc2;
                                            DuxRadiusImageView duxRadiusImageView3 = c914610Znc3.b;
                                            if (duxRadiusImageView3 != null) {
                                                duxRadiusImageView3.setVisibility(8);
                                            }
                                            DmtGradientDrawableTextView dmtGradientDrawableTextView6 = c914610Znc3.c;
                                            if (dmtGradientDrawableTextView6 != null) {
                                                dmtGradientDrawableTextView6.setVisibility(0);
                                            }
                                        }
                                        InterfaceC19500311Aw interfaceC19500311Aw = c19499311Am;
                                        if (interfaceC19500311Aw != null) {
                                            interfaceC19500311Aw.onLoadFailed(new Exception("load empty bitmap"));
                                            return;
                                        }
                                        return;
                                    }
                                    DuxRadiusImageView duxRadiusImageView4 = c914610Znc2.b;
                                    if (duxRadiusImageView4 != null) {
                                        duxRadiusImageView4.setImageBitmap(bitmap);
                                    }
                                    InterfaceC19500311Aw interfaceC19500311Aw2 = c19499311Am;
                                    if (interfaceC19500311Aw2 != null) {
                                        interfaceC19500311Aw2.LIZ();
                                    }
                                }
                            });
                        } else if (c19499311Am != null) {
                            c19499311Am.onLoadFailed(new Exception("no label url"));
                        }
                    }
                }
            } else {
                FrameLayout frameLayout6 = this.p;
                if (frameLayout6 != null) {
                    frameLayout6.setVisibility(8);
                }
                LJZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("live label is null, userId=");
                sb.append(jLJFF);
                ALog.e("LiveLabelView", StringBuilderCache.release(sb));
            }
        } else {
            FrameLayout frameLayout7 = this.p;
            if (frameLayout7 != null) {
                frameLayout7.setVisibility(8);
            }
            LJZ();
        }
        if (this.D) {
            this.D = false;
        }
    }

    @Override // X.C10TV
    public final void LJJLI(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        this.v = user;
        LJJZ(user);
        LJLIL(user);
    }

    public static boolean LJJLJ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme == null || !aweme.isAd() || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || !awemeRawAdLIZIZ.isCloseRoomIcon()) {
            return false;
        }
        return true;
    }

    @Override // X.C10TV
    public void LJJJZ(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        this.v = user;
        SmartAvatarBorderView smartAvatarBorderView = this.j;
        if (smartAvatarBorderView != null) {
            smartAvatarBorderView.setContentDescription(ResUtilKt.getString(R.string.__res_0x7f116d10));
        }
        LJJZ(user);
        LJLIL(user);
        LJL(user.isLive(), true, DisplayLiveSource.DEFAULT);
        LJJZZIII(user);
    }

    public final void LJJLJLI(boolean z) {
        EventBusWrapper.post(new Object() { // from class: X.0dzU
        });
        if (z) {
            UIUtils.setViewVisibility(this.k, 0);
            UIUtils.setViewVisibility(this.j, 8);
        } else {
            UIUtils.setViewVisibility(this.j, 0);
            UIUtils.setViewVisibility(this.k, 8);
        }
    }

    public final void LJJZ(final User user) {
        final IAvatarDecorationViewService iAvatarDecorationViewService = this.r;
        if (iAvatarDecorationViewService != null) {
            if (user != null && user.isLive() && !user.isBlock()) {
                iAvatarDecorationViewService.LJI();
                return;
            }
            iAvatarDecorationViewService.LIZ();
            iAvatarDecorationViewService.LIZIZ();
            iAvatarDecorationViewService.LJII();
            FragmentActivity fragmentActivityLJJIJIIJI = LJJIJIIJI();
            final SmartAvatarBorderView smartAvatarBorderView = this.j;
            iAvatarDecorationViewService.LIZJ(user, fragmentActivityLJJIJIIJI, new AbstractViewOnClickListenerC2164708Ti(smartAvatarBorderView) { // from class: X.08Th
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, C2164608Th.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(C2164608Th c2164608Th, View v) {
                    String uid;
                    c2164608Th.getClass();
                    Intrinsics.checkNotNullParameter(v, "v");
                    String strLJIIIIZZ = iAvatarDecorationViewService.LJIIIIZZ(user);
                    User user2 = user;
                    if (user2 != null) {
                        uid = user2.getUid();
                    } else {
                        uid = null;
                    }
                    C10CZ.LIZIZ(this.LJJIJIIJI(), user, strLJIIIIZZ);
                    iAvatarDecorationViewService.LJFF("headdecoration_homepage_click", uid, strLJIIIIZZ);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + c2164608Th.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pan.ava.PandaHeaderAvatar$displayAvatarDeco$1$1", "com_ss_android_ugc_aweme_profile_panda_avatar_PandaHeaderAvatar$displayAvatarDeco$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    public final void LJLIL(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        C1AVY c1avy = C1AVY.b;
        C11B3 c11b3 = C11B3.LIZ;
        if (c1avy.LIZJ(user, c11b3)) {
            UrlModel urlModelLJIIJ = c1avy.LJIIJ(user, c11b3);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("displayUserHeader clonex dest=");
            sb.append(urlModelLJIIJ);
            C1783520wP5.LIZ("PandaHeaderAvatar", StringBuilderCache.release(sb));
            if (urlModelLJIIJ != null) {
                LJJLJLI(true);
                LJLIIIL(urlModelLJIIJ);
                return;
            } else {
                LJJLJLI(false);
                LJLIIL(C0W3D.LIZIZ(user));
                return;
            }
        }
        if (c1avy.LJ(user, c11b3)) {
            LJJLJLI(true);
            File fileLJIIJJI = c1avy.LJIIJJI(user, c11b3);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("displayUserHeader local ");
            sb2.append(fileLJIIJJI.getAbsolutePath());
            C1783520wP5.LIZ("PandaHeaderAvatar", StringBuilderCache.release(sb2));
            LJLJI(fileLJIIJJI);
            return;
        }
        LJJLJLI(false);
        C1783520wP5.LIZ("PandaHeaderAvatar", "displayUserHeader original");
        LJLIIL(C0W3D.LIZIZ(user));
    }

    public void LJZI(PandaEventViewModel.PageVisibleChangedEvent event) {
        LottieAnimationView lottieAnimationView;
        User user;
        String aid;
        FragmentActivity fragmentActivityLJJIJIIJI;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.pageChangeBySwipOrPage == 0) {
            boolean zIsVisible = event.isVisible();
            if (this.r != null) {
                if (!zIsVisible && (fragmentActivityLJJIJIIJI = LJJIJIIJI()) != null) {
                    C2264041Dcl.LIZIZ.LJI(C1280360jJX.LIZIZ(fragmentActivityLJJIJIIJI), true);
                }
                this.y = zIsVisible;
                if (zIsVisible) {
                    Aweme awemeLJJJJLI = LJJJJLI();
                    if (awemeLJJJJLI == null || (aid = awemeLJJJJLI.getAid()) == null) {
                        aid = "";
                    }
                    IAvatarDecorationViewService iAvatarDecorationViewService = this.r;
                    if (iAvatarDecorationViewService != null) {
                        iAvatarDecorationViewService.LIZLLL(this.v, aid, LJJIJL());
                    }
                } else {
                    this.d = false;
                }
                if (!LJJJLIIL() && this.y && (user = this.v) != null) {
                    LJL(user.isLive(), false, DisplayLiveSource.USER_SET_VISIBLE);
                }
            }
        }
        if (OptDrawLeakV1.LIZ("panda_header_live_avatar") > 0 && (lottieAnimationView = this.q) != null && lottieAnimationView.getVisibility() == 0) {
            if (!event.isVisible()) {
                LottieAnimationView lottieAnimationView2 = this.q;
                if (lottieAnimationView2 != null) {
                    lottieAnimationView2.pauseAnimation();
                    return;
                }
                return;
            }
            LottieAnimationView lottieAnimationView3 = this.q;
            if (lottieAnimationView3 == null) {
                return;
            }
            lottieAnimationView3.resumeAnimation();
        }
    }

    @Override // X.C10TV
    public View LJJJJZI(ViewGroup viewGroup, FragmentActivity activity) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (viewGroup != null && (viewGroup instanceof FrameLayout)) {
            FrameLayout frameLayout = (FrameLayout) viewGroup;
            frameLayout.addView(PandaViewUtils.LJII(activity, R.layout.__res_0x7f0d2b87, LJJJLIIL()));
            this.g = frameLayout;
            this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.s0z);
            this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.fom);
            this.j = (SmartAvatarBorderView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.klw);
            this.k = (CloneXSmartAvatarView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.dwn);
            this.f11822m = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.jhr);
            this.l = (AvatarLiveCircleView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.llx);
            this.n = (AnimationImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.afo);
            this.o = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.afq);
            this.q = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.n_z_res_0x7f0a5f46);
            this.p = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.o47);
            FrameLayout frameLayout2 = this.g;
            if (frameLayout2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout2, R.id.bc7);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            this.s = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            this.B = ContextCompat.getDrawable(activity, R.drawable.__res_0x7f084ea1);
            this.f11823t = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.bd3);
            this.u = (RoundLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.bfu);
            SmartAvatarBorderView smartAvatarBorderView = this.j;
            if (smartAvatarBorderView != null) {
                smartAvatarBorderView.setRoundingParamsPadding(0.0f);
                int i = C221200mV.LIZ;
                if (2 <= i && i < 4 && smartAvatarBorderView.getHierarchy() != null) {
                    smartAvatarBorderView.getHierarchy().setFadeDuration(0);
                }
                smartAvatarBorderView.setBorderWidthPx(0);
            }
            SmartAvatarBorderView smartAvatarBorderView2 = this.j;
            if (smartAvatarBorderView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartAvatarBorderView2, new ACListenerS40S0100000_2(this, 3495));
            }
            CloneXSmartAvatarView cloneXSmartAvatarView = this.k;
            if (cloneXSmartAvatarView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(cloneXSmartAvatarView, new ACListenerS40S0100000_2(this, 3496));
            }
            View view = this.h;
            int i2 = C0XZV.LIZ;
            C10RI.LJIJJ(104, view);
            C10RI.LJIJJ(104, this.i);
            C10RI.LJIJJ(104, this.j);
            C10RI.LJIJJ(104, this.u);
            RoundLayout roundLayout = this.u;
            if (roundLayout != null) {
                roundLayout.setRadius((MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 104, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * 1.0f) / 2);
            }
            CloneXSmartAvatarView cloneXSmartAvatarView2 = this.k;
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(140.4f);
            int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(130.0f);
            if (cloneXSmartAvatarView2 != null && (layoutParams = cloneXSmartAvatarView2.getLayoutParams()) != null) {
                layoutParams.width = (int) UIUtils.dip2Px(cloneXSmartAvatarView2.getContext(), iRoundToInt);
                layoutParams.height = (int) UIUtils.dip2Px(cloneXSmartAvatarView2.getContext(), iRoundToInt2);
            }
            C10RI.LJIJJ(102, this.s);
            View view2 = this.i;
            if (view2 != null) {
                view2.setBackgroundResource(0);
            }
            LJLLLLLL();
            SmartImageView smartImageView = this.f11823t;
            if (smartImageView != null) {
                smartImageView.setVisibility(8);
            }
            C10RI.LJIJJ(102, this.s);
            FrameLayout frameLayout3 = this.g;
            if (frameLayout3 != null) {
                frameLayout3.requestLayout();
            }
            FrameLayout frameLayout4 = this.g;
            if (frameLayout4 != null) {
                frameLayout4.invalidate();
            }
            IAvatarDecorationViewService iAvatarDecorationViewServiceLJIIIZ = AvatarDecorationViewService.LJIIIZ();
            iAvatarDecorationViewServiceLJIIIZ.LJ(viewGroup, false);
            this.r = iAvatarDecorationViewServiceLJIIIZ;
            LJJLIIJ(new AObjectS175S0100000_38(this, 120));
            LJJLIIIJILLIZJL(this);
            return this.g;
        }
        "rootView is Illegal".toString();
        throw new IllegalArgumentException("rootView is Illegal");
    }

    public final void LJLLI(String str, boolean z, boolean z2) {
        String str2;
        if (z) {
            str2 = "profile_image_load_monitor";
        } else {
            str2 = "profile_image_error_monitor";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("is_self", z2 ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("type", "avatar");
        String str3 = LJJIL().LJIIJJI;
        if (str3.length() == 0) {
            str3 = LJJIL().LJIIIZ;
        }
        eventMapBuilderNewBuilder.appendParam("page_enter_from", str3);
        eventMapBuilderNewBuilder.appendParam("page_enter_method", LJJIL().LJIIJ);
        if (z2) {
            eventMapBuilderNewBuilder.appendParam("is_from_home", LJJJLL() ? 1 : 0);
        }
        if (!z) {
            if (str == null) {
                str = "";
            }
            eventMapBuilderNewBuilder.appendParam("error_msg", str);
            Context contextLJJIJIIJI = LJJIJIIJI();
            if (contextLJJIJIIJI == null) {
                contextLJJIJIIJI = AppContextManager.INSTANCE.getApplicationContext();
            }
            eventMapBuilderNewBuilder.appendParam("is_no_network", !NetworkUtils.isNetworkAvailable(contextLJJIJIIJI) ? 1 : 0);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str2, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.avatar.PandaHeaderAvatar", "com.ss.android.ugc.aweme.profile.panda.avatar.PandaHeaderAvatar", "mobImageLoadResult", "(ZZLjava/lang/String;)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:201:0x0390 A[Catch: JsonException -> 0x03a3, TryCatch #5 {JsonException -> 0x03a3, blocks: (B:194:0x0362, B:195:0x0368, B:198:0x0372, B:199:0x037c, B:201:0x0390, B:202:0x0394), top: B:380:0x0362 }] */
    /* JADX WARN: Removed duplicated region for block: B:203:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x042a  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0453  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x045d  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0462  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x046b  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x052f  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0556  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0578  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x057b  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x057e  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x05ea  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0627  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0632  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0737  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0753  */
    /* JADX WARN: Removed duplicated region for block: B:382:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:383:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLJJLL(X.C19348710g6 r32, com.ss.android.ugc.aweme.profile.model.User r33, X.C1281390jLC r34, boolean r35) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1929
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.panda.avatar.PandaHeaderAvatar.LJLJJLL(X.10g6, com.ss.android.ugc.aweme.profile.model.User, X.0jLC, boolean):void");
    }
}
