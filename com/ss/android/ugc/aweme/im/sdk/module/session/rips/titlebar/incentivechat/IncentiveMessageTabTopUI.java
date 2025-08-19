package com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.incentivechat;

import X.C03HE;
import X.C0UQE;
import X.C1736990vC2;
import X.C1749990vX0;
import X.C1844490xzQ;
import X.C1847510y4I;
import X.C1854520yFb;
import X.C1865950yY2;
import X.C582070MlW;
import X.InterfaceC1728110uxi;
import Y.ACListenerS42S0100000_4;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.common.utils.UExKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.commonresource.CommonResourceManager;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.IMIncentiveMessageTabIconSettings;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.FragmentCompactApi;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.BasicTitleBarUI;
import com.ss.android.ugc.aweme.im.service.experiment.IMMessageTabBigFontOpt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.IMGrowthAsyncExtKt;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.io.File;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes31.dex */
public final class IncentiveMessageTabTopUI extends BasicTitleBarUI<IncentiveMessageTabTopLogic, C1847510y4I> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C1844490xzQ Companion;
    public static WeakReference<IncentiveMessageTabTopUI> lastUIRef;
    public final ReadOnlyProperty fragmentCompactApi$delegate;
    public ViewGroup fragmentRootContainer;
    public LottieAnimationView lottieView;
    public final int marginLeft;
    public View.OnLayoutChangeListener onLayoutChangeListener;
    public RemoteImageView redPacketImageView;
    public final CoroutineScope scope;

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.BasicTitleBarUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final int getMarginLeft() {
        return this.marginLeft;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1847510y4I initialState() {
        return new C1847510y4I(false, 0);
    }

    public final FragmentCompactApi getFragmentCompactApi() {
        return (FragmentCompactApi) this.fragmentCompactApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        Companion.getClass();
        return R.layout.__res_0x7f0d185a;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onDestroy() {
        super.onDestroy();
        CoroutineScopeKt.cancel$default(this.scope, null, 1, null);
        safeCancelAnim();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0xzQ] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(IncentiveMessageTabTopUI.class, "fragmentCompactApi", "getFragmentCompactApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/FragmentCompactApi;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
        Companion = new Object() { // from class: X.0xzQ
        };
    }

    public final Fragment findMessageTabFragment() {
        for (Fragment parentFragment = (Fragment) getInjectionAware().LIZ(Fragment.class, null); parentFragment != null; parentFragment = parentFragment.getParentFragment()) {
            if (parentFragment instanceof C1865950yY2) {
                return parentFragment;
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onResume() {
        super.onResume();
        C1854520yFb.LIZ(new ALambdaS867S0100000_36(this, 651), true);
        lastUIRef = new WeakReference<>(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean enableLottieAnmi() {
        boolean zLottieAnmiCanshow = ((IncentiveMessageTabTopLogic) getLogic()).lottieAnmiCanshow();
        IMModuleTag iMModuleTag = IMModuleTag.MANGO_INCENTIVE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("incentive enableLottieAnmi: ");
        sb.append(zLottieAnmiCanshow);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        return zLottieAnmiCanshow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void safeCancelAnim() {
        ViewGroup viewGroup;
        LottieAnimationView lottieAnimationView = this.lottieView;
        if (lottieAnimationView != null) {
            lottieAnimationView.cancelAnimation();
        }
        LottieAnimationView lottieAnimationView2 = this.lottieView;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.removeAllAnimatorListeners();
        }
        LottieAnimationView lottieAnimationView3 = this.lottieView;
        if (lottieAnimationView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(lottieAnimationView3, new View.OnClickListener() { // from class: X.04jW
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1221904jW.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1221904jW viewOnClickListenerC1221904jW, View view) {
                    String simpleName;
                    viewOnClickListenerC1221904jW.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1221904jW.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.ses.ri.tit.inc.IncentiveMessageTabTopUI$safeCancelAnim$1", "com_ss_android_ugc_aweme_im_sdk_module_session_rips_titlebar_incentivechat_IncentiveMessageTabTopUI$safeCancelAnim$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        LottieAnimationView lottieAnimationView4 = this.lottieView;
        if (lottieAnimationView4 != null && (viewGroup = this.fragmentRootContainer) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, lottieAnimationView4);
        }
        this.lottieView = null;
        ((IncentiveMessageTabTopLogic) getLogic()).setLottieAnimShowing(false);
    }

    private final void replaceIconBg() {
        String strLIZJ;
        Drawable background;
        Drawable drawableMutate;
        Object objCreateFailure;
        Lazy lazy = IMIncentiveMessageTabIconSettings.LIZIZ;
        if (!((C0UQE) lazy.getValue()).LIZIZ()) {
            return;
        }
        if (enableLottieAnmi()) {
            if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
                strLIZJ = ((C0UQE) lazy.getValue()).LIZLLL();
            } else {
                strLIZJ = ((C0UQE) lazy.getValue()).LJ();
            }
        } else if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
            strLIZJ = ((C0UQE) lazy.getValue()).LIZ();
        } else {
            strLIZJ = ((C0UQE) lazy.getValue()).LIZJ();
        }
        RemoteImageView remoteImageView = this.redPacketImageView;
        if (remoteImageView != null && (background = remoteImageView.getBackground()) != null && (drawableMutate = background.mutate()) != null) {
            try {
                IMModuleTag iMModuleTag = IMModuleTag.MANGO_INCENTIVE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("message tab entrance bg color: ");
                sb.append(strLIZJ);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                drawableMutate.setTint(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZJ));
                RemoteImageView remoteImageView2 = this.redPacketImageView;
                if (remoteImageView2 != null) {
                    remoteImageView2.setBackground(drawableMutate);
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.mod.ses.ri.tit.inc.inc19", "repicbg", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
    }

    public final Unit tryShowLottieAnim(boolean z) {
        RemoteImageView remoteImageView = this.redPacketImageView;
        if (remoteImageView != null) {
            doOnSizeReady(remoteImageView, new Runnable() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.incentivechat.IncentiveMessageTabTopUI.tryShowLottieAnim.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1847510y4I c1847510y4I = (C1847510y4I) IncentiveMessageTabTopUI.this.getUiState().getValue();
                    if (c1847510y4I == null || c1847510y4I.b != 0 || !IncentiveMessageTabTopUI.this.enableLottieAnmi()) {
                        return;
                    }
                    IncentiveMessageTabTopUI incentiveMessageTabTopUI = IncentiveMessageTabTopUI.this;
                    BuildersKt__Builders_commonKt.launch$default(incentiveMessageTabTopUI.scope, null, null, new C02851(incentiveMessageTabTopUI, null), 3, null);
                }

                @DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.incentivechat.IncentiveMessageTabTopUI$tryShowLottieAnim$1$1", f = "IncentiveMessageTabTopUI.kt", i = {}, l = {296}, m = "invokeSuspend", n = {}, s = {})
                /* renamed from: com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.incentivechat.IncentiveMessageTabTopUI$tryShowLottieAnim$1$1, reason: invalid class name and collision with other inner class name */
                public static final class C02851 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    public int label;
                    public final /* synthetic */ IncentiveMessageTabTopUI this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C02851(IncentiveMessageTabTopUI incentiveMessageTabTopUI, Continuation<? super C02851> continuation) {
                        super(2, continuation);
                        this.this$0 = incentiveMessageTabTopUI;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new C02851(this.this$0, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Integer numBoxInt;
                        Integer numBoxInt2;
                        Integer numBoxInt3;
                        String str;
                        String strRelease;
                        View view;
                        ViewGroup viewGroup;
                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i != 0) {
                            if (i == 1) {
                                ResultKt.throwOnFailure(obj);
                            } else {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        } else {
                            ResultKt.throwOnFailure(obj);
                            IncentiveMessageTabTopUI incentiveMessageTabTopUI = this.this$0;
                            obj = null;
                            if (incentiveMessageTabTopUI.fragmentRootContainer == null) {
                                Fragment fragmentFindMessageTabFragment = incentiveMessageTabTopUI.findMessageTabFragment();
                                if (fragmentFindMessageTabFragment != null) {
                                    view = fragmentFindMessageTabFragment.getView();
                                } else {
                                    view = null;
                                }
                                if (view instanceof ViewGroup) {
                                    viewGroup = (ViewGroup) view;
                                } else {
                                    viewGroup = null;
                                }
                                incentiveMessageTabTopUI.fragmentRootContainer = viewGroup;
                            }
                            IncentiveMessageTabTopUI incentiveMessageTabTopUI2 = this.this$0;
                            if (incentiveMessageTabTopUI2.fragmentRootContainer != null && ((IncentiveMessageTabTopLogic) incentiveMessageTabTopUI2.getLogic()).iconLottieAnimCanShow()) {
                                this.this$0.safeCancelAnim();
                                IncentiveMessageTabTopUI incentiveMessageTabTopUI3 = this.this$0;
                                LottieAnimationView lottieAnimationView = new LottieAnimationView((Context) this.this$0.getInjectionAware().get(Context.class, null));
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(lottieAnimationView, new ViewGroup.LayoutParams((int) UExKt.dp(162), (int) UExKt.dp(88)));
                                incentiveMessageTabTopUI3.lottieView = lottieAnimationView;
                                IncentiveMessageTabTopUI incentiveMessageTabTopUI4 = this.this$0;
                                Point topLeftInAncestor = incentiveMessageTabTopUI4.getTopLeftInAncestor(incentiveMessageTabTopUI4.redPacketImageView, incentiveMessageTabTopUI4.fragmentRootContainer);
                                int i2 = topLeftInAncestor.x;
                                RemoteImageView remoteImageView = this.this$0.redPacketImageView;
                                if (remoteImageView != null) {
                                    numBoxInt = Boxing.boxInt(remoteImageView.getWidth());
                                } else {
                                    numBoxInt = null;
                                }
                                int iLIZIZ = i2 + (C1749990vX0.LIZIZ(numBoxInt) / 2);
                                int i3 = topLeftInAncestor.y;
                                RemoteImageView remoteImageView2 = this.this$0.redPacketImageView;
                                if (remoteImageView2 != null) {
                                    numBoxInt2 = Boxing.boxInt(remoteImageView2.getHeight());
                                } else {
                                    numBoxInt2 = null;
                                }
                                int iLIZIZ2 = i3 + (C1749990vX0.LIZIZ(numBoxInt2) / 2);
                                ViewGroup viewGroup2 = this.this$0.fragmentRootContainer;
                                if (viewGroup2 != null) {
                                    numBoxInt3 = Boxing.boxInt(viewGroup2.getWidth());
                                } else {
                                    numBoxInt3 = null;
                                }
                                int iLIZIZ3 = C1749990vX0.LIZIZ(numBoxInt3) / 2;
                                C1736990vC2 c1736990vC2 = CommonResourceManager.LIZ;
                                String strLIZ = CommonResourceManager.LIZ(((IncentiveMessageTabTopLogic) this.this$0.getLogic()).getCommonResourcePathName(), CommonResourceManager.SceneFrom.SCENE_STRATEGY.getValue());
                                IMModuleTag iMModuleTag = IMModuleTag.MANGO_INCENTIVE;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("incentive lottiePath");
                                sb.append(strLIZ);
                                sb.append(' ');
                                sb.append(((IncentiveMessageTabTopLogic) this.this$0.getLogic()).getCommonResourcePathName());
                                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                                if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
                                    str = "_dark";
                                } else {
                                    str = "";
                                }
                                StringBuilder sb2 = StringBuilderCache.get();
                                if (iLIZIZ < iLIZIZ3) {
                                    LottieAnimationView lottieAnimationView2 = this.this$0.lottieView;
                                    if (lottieAnimationView2 != null) {
                                        lottieAnimationView2.setTranslationX(iLIZIZ - UExKt.dp(76));
                                    }
                                    LottieAnimationView lottieAnimationView3 = this.this$0.lottieView;
                                    if (lottieAnimationView3 != null) {
                                        lottieAnimationView3.setTranslationY(iLIZIZ2 - UExKt.dp(66));
                                    }
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append(strLIZ);
                                    sb3.append(File.separator);
                                    sb3.append("left");
                                    strRelease = StringBuilderCache.release(sb3);
                                } else {
                                    LottieAnimationView lottieAnimationView4 = this.this$0.lottieView;
                                    if (lottieAnimationView4 != null) {
                                        lottieAnimationView4.setTranslationX(iLIZIZ - UExKt.dp(86));
                                    }
                                    LottieAnimationView lottieAnimationView5 = this.this$0.lottieView;
                                    if (lottieAnimationView5 != null) {
                                        lottieAnimationView5.setTranslationY(iLIZIZ2 - UExKt.dp(66));
                                    }
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append(strLIZ);
                                    sb4.append(File.separator);
                                    sb4.append("right");
                                    strRelease = StringBuilderCache.release(sb4);
                                }
                                sb2.append(strRelease);
                                sb2.append(str);
                                String strRelease2 = StringBuilderCache.release(sb2);
                                IncentiveMessageTabTopUI incentiveMessageTabTopUI5 = this.this$0;
                                ViewGroup viewGroup3 = incentiveMessageTabTopUI5.fragmentRootContainer;
                                if (viewGroup3 != null) {
                                    viewGroup3.addView(incentiveMessageTabTopUI5.lottieView);
                                }
                                IncentiveMessageTabTopUI incentiveMessageTabTopUI6 = this.this$0;
                                LottieAnimationView lottieAnimationView6 = incentiveMessageTabTopUI6.lottieView;
                                if (lottieAnimationView6 != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(lottieAnimationView6, new ACListenerS42S0100000_4(incentiveMessageTabTopUI6, 377));
                                }
                                LottieAnimationView lottieAnimationView7 = this.this$0.lottieView;
                                if (lottieAnimationView7 != null) {
                                    this.label = 1;
                                    obj = C582070MlW.LIZ(strRelease2, lottieAnimationView7, this);
                                    if (obj == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                }
                            } else {
                                return Unit.INSTANCE;
                            }
                        }
                        if (!Intrinsics.areEqual(obj, Boxing.boxBoolean(true))) {
                            this.this$0.safeCancelAnim();
                        } else {
                            LottieAnimationView lottieAnimationView8 = this.this$0.lottieView;
                            if (lottieAnimationView8 != null) {
                                final IncentiveMessageTabTopUI incentiveMessageTabTopUI7 = this.this$0;
                                lottieAnimationView8.addAnimatorListener(new AnimatorListenerAdapter() { // from class: X.0yIF
                                    public DelegateAnimatorListener _d_p;

                                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                    public final void onAnimationEnd(Animator animation) {
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                        super.onAnimationEnd(animation);
                                        incentiveMessageTabTopUI7.safeCancelAnim();
                                    }
                                });
                            }
                            ((IncentiveMessageTabTopLogic) this.this$0.getLogic()).setLottieAnimShowing(true);
                            LottieAnimationView lottieAnimationView9 = this.this$0.lottieView;
                            if (lottieAnimationView9 != null) {
                                lottieAnimationView9.playAnimation();
                            }
                            ((IncentiveMessageTabTopLogic) this.this$0.getLogic()).mobShow();
                        }
                        return Unit.INSTANCE;
                    }
                }
            });
            return Unit.INSTANCE;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bindRedIcon(int r5) {
        /*
            r4 = this;
            r0 = 1
            if (r5 != r0) goto L4e
            X.0yGU r0 = X.C1855070yGU.LIZIZ
            X.0yGJ r0 = r0.LJI()
            X.0yFs r0 = r0.getUIConfig()
            if (r0 == 0) goto L5f
            java.lang.String r3 = r0.LJIILLIIL()
        L13:
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r1 = r4.redPacketImageView
            if (r1 == 0) goto L4a
            X.0Ljf r2 = new X.0Ljf
            r2.<init>(r1)
            java.lang.String r0 = "cause_IncentiveMessageTabTopUI"
            r2.LIZ(r0)
            com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams r0 = r2.LIZ
            r0.LIZLLL = r3
            android.content.Context r1 = r1.getContext()
            r0 = 2131245929(0x7f083b69, float:1.8108348E38)
            android.graphics.drawable.Drawable r1 = androidx.core.content.ContextCompat.getDrawable(r1, r0)
            com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams r0 = r2.LIZ
            r0.LJJIIZ = r1
            com.ss.android.ugc.aweme.im.internal.IAccessService r0 = X.C1754270vdu.LIZ()
            com.ss.android.ugc.aweme.im.service.IIMMainProxy r0 = r0.getProxy()
            boolean r1 = r0.userFrescoImPrivateCache()
            com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams r0 = r2.LIZ
            r0.setUsePrivate(r1)
            com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams r0 = r2.LIZ
            com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper.loadFresco(r0)
        L4a:
            r4.replaceIconBg()
            return
        L4e:
            X.0yGU r0 = X.C1855070yGU.LIZIZ
            X.0yGJ r0 = r0.LJI()
            X.0yFs r0 = r0.getUIConfig()
            if (r0 == 0) goto L5f
            java.lang.String r3 = r0.LJIILIIL()
            goto L13
        L5f:
            r3 = 0
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.incentivechat.IncentiveMessageTabTopUI.bindRedIcon(int):void");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.BasicTitleBarUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        RemoteImageView remoteImageView;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        RemoteImageView remoteImageView2 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.lpz);
        this.redPacketImageView = remoteImageView2;
        if (this.marginLeft > 0 && remoteImageView2 != null) {
            ViewGroup.LayoutParams layoutParams = remoteImageView2.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.setMargins(this.marginLeft, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
            }
        }
        RemoteImageView remoteImageView3 = this.redPacketImageView;
        if (remoteImageView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageView3, new ACListenerS42S0100000_4(this, 376));
        }
        if (IMMessageTabBigFontOpt.LIZ() && (remoteImageView = this.redPacketImageView) != null) {
            remoteImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            ZoomUtils.LIZ(32.0f, 32.0f, remoteImageView);
        }
        RipsLiveDataDslKt.LIZJ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.incentivechat.IncentiveMessageTabTopUI.onViewCreated.4
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1847510y4I) obj).a);
            }
        }, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.incentivechat.IncentiveMessageTabTopUI.onViewCreated.5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1847510y4I) obj).b);
            }
        }, (AnonymousClass6) new Function2<Boolean, Integer, Pair<? extends Boolean, ? extends Integer>>() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.incentivechat.IncentiveMessageTabTopUI.onViewCreated.6
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Pair<? extends Boolean, ? extends Integer> invoke(Boolean bool, Integer num) {
                return TuplesKt.to(Boolean.valueOf(bool.booleanValue()), Integer.valueOf(num.intValue()));
            }
        }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C03HE(new ALambdaS920S0100000_36(this, 324)));
        C1854520yFb.LIZIZ(new ALambdaS867S0100000_36(this, 652), true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IncentiveMessageTabTopUI(InterfaceC1728110uxi ripsContext, int i) {
        super(ripsContext, DisplayTiming.WithFirstFrame);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.marginLeft = i;
        this.fragmentCompactApi$delegate = getInjectionAware().LJIIIZ(this, FragmentCompactApi.class, null);
        this.scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain()).plus(IMGrowthAsyncExtKt.LJFF("IncentiveMessageTabTopUI")));
    }

    private final void doOnSizeReady(final View view, final Runnable runnable) {
        if (view.getWidth() > 0 && view.getHeight() > 0) {
            runnable.run();
            return;
        }
        View.OnLayoutChangeListener onLayoutChangeListener = this.onLayoutChangeListener;
        if (onLayoutChangeListener != null) {
            view.removeOnLayoutChangeListener(onLayoutChangeListener);
        }
        View.OnLayoutChangeListener onLayoutChangeListener2 = new View.OnLayoutChangeListener() { // from class: X.0yIE
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                if (view.getWidth() > 0 && view.getHeight() > 0) {
                    view.removeOnLayoutChangeListener(this);
                    if (Intrinsics.areEqual(this.onLayoutChangeListener, this)) {
                        this.onLayoutChangeListener = null;
                    }
                    runnable.run();
                }
            }
        };
        view.addOnLayoutChangeListener(onLayoutChangeListener2);
        this.onLayoutChangeListener = onLayoutChangeListener2;
    }

    public final Point getTopLeftInAncestor(View view, ViewGroup viewGroup) {
        int left = 0;
        if (view != null && viewGroup != null) {
            int top = 0;
            while (!Intrinsics.areEqual(view, viewGroup)) {
                left += view.getLeft() + ((int) view.getTranslationX());
                top += view.getTop() + ((int) view.getTranslationY());
                Object parent = view.getParent();
                if (!(parent instanceof View) || (view = (View) parent) == null) {
                    break;
                }
            }
            return new Point(left, top);
        }
        return new Point(0, 0);
    }
}
