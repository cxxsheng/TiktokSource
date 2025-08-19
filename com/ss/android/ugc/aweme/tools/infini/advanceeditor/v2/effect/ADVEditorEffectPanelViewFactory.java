package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect;

import X.C1369710lde;
import X.C1826180xVt;
import X.C1826190xVu;
import X.C1826370xWC;
import X.InterfaceC1826520xWR;
import Y.ACListenerS57S0100000_20;
import Y.AUListenerS28S0201000_50;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.sticker.generic.mob.GenericEffectPanelInfoData;
import com.ss.android.ugc.aweme.sticker.generic.mob.IGenericEffectViewMob;
import com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectDataManager;
import com.ss.android.ugc.aweme.sticker.generic.util.AutoUseGenericEffectMatcher;
import com.ss.android.ugc.aweme.sticker.generic.util.AutoUseGenericEffectMatcherController;
import com.ss.android.ugc.aweme.sticker.generic.view.GenericEffectViewImpl;
import com.ss.android.ugc.aweme.sticker.generic.view.api.GenericEffectDependency$Optional;
import com.ss.android.ugc.aweme.sticker.generic.view.api.GenericEffectDependency$Required;
import com.ss.android.ugc.aweme.sticker.generic.view.api.GenericEffectPanelActions;
import com.ss.android.ugc.aweme.sticker.generic.view.api.IGenericEffectCategoryViewProvider;
import com.ss.android.ugc.aweme.sticker.generic.view.api.IGenericPanelView;
import com.ss.android.ugc.aweme.sticker.view.internal.main.DefaultTabBarProvider;
import com.ss.android.ugc.aweme.sticker.view.internal.main.StickerTransitionView;
import com.ss.android.ugc.aweme.transition.DefaultViewTransition;
import com.ss.android.ugc.aweme.transition.ITransition;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public final class ADVEditorEffectPanelViewFactory extends C1826180xVt {
    /* JADX WARN: Type inference failed for: r13v1, types: [X.0xTj] */
    @Override // X.C1826180xVt, X.InterfaceC1826220xVx
    public final IGenericPanelView LIZ(final AppCompatActivity activity, final FrameLayout rootContainer, final LifecycleOwner lifecycleOwner, final FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(rootContainer, "rootContainer");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        final GenericEffectDependency$Required genericEffectDependency$Required = new GenericEffectDependency$Required(this.LIZIZ, this.LIZLLL, this.LIZJ, this.LIZ.LJIIL);
        final GenericEffectDependency$Optional genericEffectDependency$Optional = new GenericEffectDependency$Optional(this.LIZJ, this.LJ, this.LIZ.LJIIJJI.LJJIFFI, this.LJFF, 604);
        genericEffectDependency$Optional.setAdvEffectDependency(new C1826190xVu(AFLambdaS354S0000000_2.get$arr$(174), (ADVEditorEffectPanelViewFactory$create$dependency$2) new Function5<ViewGroup, View, View, Long, Interpolator, InterfaceC1826520xWR>() { // from class: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect.ADVEditorEffectPanelViewFactory$create$dependency$2
            @Override // kotlin.jvm.functions.Function5
            public /* bridge */ /* synthetic */ InterfaceC1826520xWR invoke(ViewGroup viewGroup, View view, View view2, Long l, Interpolator interpolator) {
                ViewGroup root = viewGroup;
                View self = view;
                long jLongValue = l.longValue();
                Interpolator interpolator2 = interpolator;
                Intrinsics.checkNotNullParameter(root, "root");
                Intrinsics.checkNotNullParameter(self, "self");
                Intrinsics.checkNotNullParameter(interpolator2, "interpolator");
                return new StickerTransitionView(root, self, view2, jLongValue, interpolator2) { // from class: X.0xX9
                    public final C1FTV LJIIIZ;

                    @Override // com.ss.android.ugc.aweme.sticker.view.internal.main.StickerTransitionView
                    public final InterfaceC1375630lnC LIZ() {
                        return this.LJIIIZ;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r11v3, types: [X.1FTV] */
                    {
                        C1FTV c1ftv;
                        super(root, self, view2, jLongValue, 250L, interpolator2, false);
                        long j = 250;
                        Intrinsics.checkNotNullParameter(root, "root");
                        Intrinsics.checkNotNullParameter(self, "self");
                        Intrinsics.checkNotNullParameter(interpolator2, "interpolator");
                        if (view2 != null) {
                            c1ftv = new DefaultViewTransition(root, self, view2, jLongValue, j, interpolator2, TuplesKt.to("prop_panel_show", "prop_panel_hide")) { // from class: X.1FTV
                                @Override // com.ss.android.ugc.aweme.transition.DefaultViewTransition, X.InterfaceC1375630lnC
                                public final void endTransition(ITransition iTransition) {
                                    String second;
                                    InterfaceC696820REv listener = getListener();
                                    if (listener != null) {
                                        listener.LIZJ();
                                    }
                                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(getEndTransitionDuration());
                                    Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
                                    Pair<String, String> animatorTag = getAnimatorTag();
                                    if (animatorTag == null || (second = animatorTag.getSecond()) == null) {
                                        second = "";
                                    }
                                    C1415005Yz.LIZ(duration, second, false);
                                    Interpolator endInterpolator = getEndInterpolator();
                                    if (endInterpolator != null) {
                                        duration.setInterpolator(endInterpolator);
                                    }
                                    final C696830REw c696830REw = (C696830REw) iTransition;
                                    duration.addUpdateListener(new AUListenerS28S0201000_50(getTarget().getMeasuredHeight(), this, c696830REw, 8));
                                    TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: X.1FTX
                                        public DelegateAnimatorListener _d_p;

                                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                        public final void onAnimationEnd(Animator animation) {
                                            Intrinsics.checkNotNullParameter(animation, "animation");
                                            if (!ViewCompat.isAttachedToWindow(this.a.LIZIZ)) {
                                                return;
                                            }
                                            InterfaceC696820REv listener2 = getListener();
                                            if (listener2 != null) {
                                                listener2.LIZ();
                                            }
                                            ITransition iTransition2 = c696830REw;
                                            if (iTransition2 != null) {
                                                iTransition2.LIZ();
                                            }
                                        }
                                    });
                                    duration.start();
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(root, self, view2, jLongValue, j, interpolator2, (Interpolator) null, false, (Pair<String, String>) pair);
                                    Intrinsics.checkNotNullParameter(root, "root");
                                    Intrinsics.checkNotNullParameter(self, "self");
                                    Intrinsics.checkNotNullParameter(view2, "target");
                                }
                            };
                        } else {
                            c1ftv = null;
                        }
                        this.LJIIIZ = c1ftv;
                    }
                };
            }
        }));
        final C1826370xWC c1826370xWC = this.LIZ;
        final IGenericEffectCategoryViewProvider<C1369710lde, Fragment> iGenericEffectCategoryViewProvider = this.LJII;
        final ?? r13 = new DefaultTabBarProvider() { // from class: X.0xTj
            @Override // com.ss.android.ugc.aweme.sticker.view.internal.main.DefaultTabBarProvider, X.InterfaceC1826480xWN
            public final int LJ() {
                return R.layout.__res_0x7f0d1ece;
            }
        };
        GenericEffectViewImpl genericEffectViewImpl = new GenericEffectViewImpl(activity, rootContainer, lifecycleOwner, genericEffectDependency$Required, genericEffectDependency$Optional, c1826370xWC, fragmentManager, iGenericEffectCategoryViewProvider, r13) { // from class: X.0xW7
            public FrameLayout H;

            @Override // com.ss.android.ugc.aweme.sticker.generic.view.GenericEffectViewImpl, com.ss.android.ugc.aweme.sticker.generic.AbstractGenericEffectView, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner2, event);
            }

            @Override // com.ss.android.ugc.aweme.sticker.generic.AbstractGenericEffectView
            public final void LJIIIZ() {
                ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJI(), R.id.ba9);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.y5m);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                }
            }

            @Override // com.ss.android.ugc.aweme.sticker.generic.AbstractGenericEffectView
            public final void LJIIJ() {
                InterfaceC1826330xW8 interfaceC1826330xW8LJIILJJIL = LJIILJJIL(LJI());
                interfaceC1826330xW8LJIILJJIL.LIZIZ();
                interfaceC1826330xW8LJIILJJIL.setOnClickListener(new ACListenerS57S0100000_20(this, 185));
            }

            @Override // com.ss.android.ugc.aweme.sticker.generic.AbstractGenericEffectView, com.ss.android.ugc.aweme.sticker.generic.view.api.IGenericPanelView
            public final void prepare() throws Throwable {
                if (this.z) {
                    return;
                }
                this.z = true;
                LJFF();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.b);
                this.b.addView(LJI());
                this.A.onNext(new C0WNQ(LJI()));
            }

            @Override // com.ss.android.ugc.aweme.sticker.generic.view.GenericEffectViewImpl, com.ss.android.ugc.aweme.sticker.generic.AbstractGenericEffectView
            public final void LJIIJJI(ViewGroup content) throws Throwable {
                Intrinsics.checkNotNullParameter(content, "content");
                super.LJIIJJI(content);
            }

            @Override // com.ss.android.ugc.aweme.sticker.generic.AbstractGenericEffectView
            public final void LJIIL(C1826370xWC stickerViewConfigure) {
                Intrinsics.checkNotNullParameter(stickerViewConfigure, "stickerViewConfigure");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJI(), R.id.u7x);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ss.android.ugc.aweme.sticker.generic.AbstractGenericEffectView
            public final InterfaceC1826600xWZ LJIILLIIL(ViewGroup content) {
                Function1<FrameLayout, InterfaceC1826600xWZ> function1;
                Intrinsics.checkNotNullParameter(content, "content");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content, R.id.ojx);
                C1826190xVu c1826190xVu = this.e.LJIIIZ;
                if (c1826190xVu != null && (function1 = c1826190xVu.LIZLLL) != 0) {
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                    InterfaceC1826600xWZ interfaceC1826600xWZ = (InterfaceC1826600xWZ) function1.invoke(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                    if (interfaceC1826600xWZ != null) {
                        return interfaceC1826600xWZ;
                    }
                }
                return super.LJIILLIIL(content);
            }

            @Override // com.ss.android.ugc.aweme.sticker.generic.AbstractGenericEffectView
            public final InterfaceC1826520xWR LJIJI(ViewGroup content) {
                Function5<ViewGroup, View, View, Long, Interpolator, InterfaceC1826520xWR> function5;
                Intrinsics.checkNotNullParameter(content, "content");
                C1826190xVu c1826190xVu = this.e.LJIIIZ;
                if (c1826190xVu != null && (function5 = c1826190xVu.LJ) != null) {
                    ViewGroup viewGroup = this.b;
                    ViewGroup viewGroup2 = this.l;
                    if (viewGroup2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("bottomSheet");
                        viewGroup2 = null;
                    }
                    InterfaceC1826520xWR interfaceC1826520xWRInvoke = function5.invoke(viewGroup, content, viewGroup2, Long.valueOf(this.f.LJIIIZ), this.f.LJIIJJI.LJIIIIZZ);
                    if (interfaceC1826520xWRInvoke != null) {
                        return interfaceC1826520xWRInvoke;
                    }
                }
                return super.LJIJI(content);
            }

            @Override // com.ss.android.ugc.aweme.sticker.generic.AbstractGenericEffectView
            public final void LIZLLL(C1826370xWC stickerViewConfigure) {
                int i;
                Intrinsics.checkNotNullParameter(stickerViewConfigure, "stickerViewConfigure");
                super.LIZLLL(stickerViewConfigure);
                ViewGroup viewGroup = this.u;
                if (viewGroup == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stickerViewContainer");
                    viewGroup = null;
                }
                GradientDrawable gradientDrawable = new GradientDrawable();
                C1826190xVu c1826190xVu = this.e.LJIIIZ;
                int i2 = -14737633;
                if (c1826190xVu != null) {
                    i = c1826190xVu.LIZ;
                } else {
                    i = -14737633;
                }
                gradientDrawable.setColor(i);
                viewGroup.setBackground(gradientDrawable);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJI(), R.id.oic);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    GradientDrawable gradientDrawable2 = new GradientDrawable();
                    C1826190xVu c1826190xVu2 = this.e.LJIIIZ;
                    if (c1826190xVu2 != null) {
                        i2 = c1826190xVu2.LIZ;
                    }
                    gradientDrawable2.setColor(i2);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(gradientDrawable2);
                }
            }

            @Override // com.ss.android.ugc.aweme.sticker.generic.AbstractGenericEffectView
            public final ViewGroup LJIILIIL(ViewGroup content) {
                Intrinsics.checkNotNullParameter(content, "content");
                ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content, R.id.y3p);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                Intrinsics.checkNotNull(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.b.getContext()), R.layout.__res_0x7f0d212e, viewGroup, true), "null cannot be cast to non-null type android.view.ViewGroup");
                FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.it__res_0x7f0a3cb4);
                if (frameLayout != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new View.OnClickListener() { // from class: X.04iA
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ViewEventTracker.onViewClick(view);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view);
                            } else {
                                OperateMonitor.onClick(view, ViewOnClickListenerC1213504iA.class.getName());
                                LIZ(this, view);
                            }
                        }

                        public static void LIZ(ViewOnClickListenerC1213504iA viewOnClickListenerC1213504iA, View view) {
                            String simpleName;
                            viewOnClickListenerC1213504iA.getClass();
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(viewOnClickListenerC1213504iA.toString());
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
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.generic.v.ADVEditorEffectViewImpl$provideBottomSheet$1$1", "com_ss_android_ugc_aweme_sticker_generic_view_ADVEditorEffectViewImpl$provideBottomSheet$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                } else {
                    frameLayout = null;
                }
                this.H = frameLayout;
                ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.mox);
                if (imageView != null) {
                    C1826190xVu c1826190xVu = this.e.LJIIIZ;
                    if (c1826190xVu != null) {
                        imageView.setImageResource(c1826190xVu.LIZIZ);
                    }
                    imageView.setContentDescription("取消");
                    C1473905j4.LIZIZ(imageView);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS57S0100000_20(this, 187));
                }
                ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.mko);
                if (imageView2 != null) {
                    C1826190xVu c1826190xVu2 = this.e.LJIIIZ;
                    if (c1826190xVu2 != null) {
                        imageView2.setImageResource(c1826190xVu2.LIZJ);
                    }
                    imageView2.setContentDescription("完成");
                    C1473905j4.LIZIZ(imageView2);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS57S0100000_20(this, 186));
                }
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._1l9_res_0x7f0ab3ac);
                if (textView != null) {
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView.getResources(), R.color.__res_0x7f061be9));
                    textView.setImportantForAccessibility(1);
                    textView.setText("添加效果");
                }
                Intrinsics.checkNotNull(viewGroup);
                return viewGroup;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(activity, rootContainer, lifecycleOwner, genericEffectDependency$Required, genericEffectDependency$Optional, c1826370xWC, fragmentManager, null, iGenericEffectCategoryViewProvider, r13, true);
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(rootContainer, "root");
                Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                Intrinsics.checkNotNullParameter(genericEffectDependency$Required, "requiredDependency");
                Intrinsics.checkNotNullParameter(genericEffectDependency$Optional, "optionalDependency");
                Intrinsics.checkNotNullParameter(c1826370xWC, "stickerViewConfigure");
                Intrinsics.checkNotNullParameter(r13, "tabBarProvider");
            }
        };
        Iterator it = ((ArrayList) this.LJI).iterator();
        while (it.hasNext()) {
            AutoUseGenericEffectMatcher autoUseGenericEffectMatcher = (AutoUseGenericEffectMatcher) it.next();
            AutoUseGenericEffectMatcherController autoUseGenericEffectMatcherController = genericEffectViewImpl.getAutoUseGenericEffectMatcherController();
            if (autoUseGenericEffectMatcherController != null) {
                autoUseGenericEffectMatcherController.addMatcher(autoUseGenericEffectMatcher);
            }
        }
        return genericEffectViewImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ADVEditorEffectPanelViewFactory(C1826370xWC stickerViewConfigure, IGenericEffectDataManager genericEffectDataManager, IGenericEffectViewMob genericPanelMob, GenericEffectPanelActions uiAction, GenericEffectPanelInfoData genericEffectPanelInfoData) {
        super(stickerViewConfigure, genericEffectDataManager, genericPanelMob, uiAction, genericEffectPanelInfoData, null);
        Intrinsics.checkNotNullParameter(stickerViewConfigure, "stickerViewConfigure");
        Intrinsics.checkNotNullParameter(genericEffectDataManager, "genericEffectDataManager");
        Intrinsics.checkNotNullParameter(genericPanelMob, "genericPanelMob");
        Intrinsics.checkNotNullParameter(uiAction, "uiAction");
    }
}
