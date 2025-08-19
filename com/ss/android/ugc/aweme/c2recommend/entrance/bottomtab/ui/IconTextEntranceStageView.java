package com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.ui;

import X.C0XNL;
import X.C1BUX;
import X.C1FJ0;
import X.C507870Jp8;
import X.C782350Ufm;
import X.C855430XaM;
import Y.AUListenerS205S0100000_20;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.c2feed.exp.C2TopHeaderRefactor;
import com.ss.android.ugc.aweme.c2feed.helper.C2FrameworkHelper;
import com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.data.IconTextEntranceConfig;
import com.ss.android.ugc.aweme.homepage.config.HomePageUIConfigProcessorImpl;
import com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor;
import com.ss.android.ugc.aweme.homepage.ui.view.antiburn.AntiBurnDuxImageView;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class IconTextEntranceStageView extends BaseTabStageView {
    public final IconTextEntranceConfig f;
    public final C855430XaM g;
    public final RelativeLayout h;
    public final AntiBurnDuxImageView i;
    public final DuxTextView j;
    public final String k;
    public final String l;

    /* renamed from: m, reason: collision with root package name */
    public AnimatorSet f8834m;
    public boolean n;
    public boolean o;

    @Override // com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.ui.BaseTabStageView
    public final boolean LIZ() {
        return this.o;
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.ui.BaseTabStageView
    public IconTextEntranceConfig getConfig() {
        return this.f;
    }

    public final C855430XaM getSupportReverseConfig() {
        return this.g;
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.ui.BaseTabStageView
    public final void LJI(Function0<Unit> function0) {
        function0.invoke();
        this.n = false;
        this.o = false;
        AnimatorSet animatorSet = this.f8834m;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.ui.BaseTabStageView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2r.ent.bot34.ui.IconTextEntranceStageView", "com_ss_android_ugc_aweme_c2recommend_entrance_bottomtab_ui_IconTextEntranceStageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIIIZ(boolean z) {
        Drawable drawable;
        int i;
        GradientDrawable gradientDrawable;
        String str;
        this.j.setTextColor(C1BUX.LIZIZ.LIZIZ(Boolean.FALSE, z, true));
        AntiBurnDuxImageView antiBurnDuxImageView = this.i;
        IconTextEntranceConfig config = getConfig();
        if (z) {
            drawable = config.LJIIL;
        } else {
            drawable = config.LJIILIIL;
        }
        antiBurnDuxImageView.setImageDrawable(drawable);
        Context context = getContext();
        if (z) {
            i = R.color.ConstTextInverse;
        } else {
            i = R.color.TextPrimary;
        }
        this.i.setImageTintList(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i)));
        RelativeLayout relativeLayout = this.h;
        Drawable background = null;
        if (relativeLayout != null) {
            background = relativeLayout.getBackground();
        }
        if ((background instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) background) != null) {
            if (z) {
                str = this.k;
            } else {
                str = this.l;
            }
            gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
        }
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.ui.BaseTabStageView
    public final void LJFF(Function0<Unit> function0) {
        String str;
        String str2;
        int i;
        String str3;
        String str4;
        if (function0 != null) {
            function0.invoke();
        }
        AnimatorSet animatorSet = this.f8834m;
        if (animatorSet != null) {
            animatorSet.start();
            return;
        }
        final boolean zIsNightMode = TiktokSkinHelper.isNightMode();
        AnimatorSet animatorSet2 = new AnimatorSet();
        ArgbEvaluator argbEvaluator = new ArgbEvaluator();
        Object[] objArr = new Object[2];
        C855430XaM c855430XaM = this.g;
        if (zIsNightMode) {
            str = c855430XaM.LIZJ;
        } else {
            str = c855430XaM.LIZIZ;
        }
        objArr[0] = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
        if (zIsNightMode) {
            str2 = this.k;
        } else {
            str2 = this.l;
        }
        objArr[1] = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2));
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(argbEvaluator, objArr);
        Context context = getContext();
        if (zIsNightMode) {
            i = R.color.ConstTextInverse;
        } else {
            i = R.color.TextPrimary;
        }
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i);
        ArgbEvaluator argbEvaluator2 = new ArgbEvaluator();
        Object[] objArr2 = new Object[2];
        C855430XaM c855430XaM2 = this.g;
        if (zIsNightMode) {
            str3 = c855430XaM2.LJ;
        } else {
            str3 = c855430XaM2.LIZLLL;
        }
        objArr2[0] = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str3));
        objArr2[1] = Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        ValueAnimator valueAnimatorOfObject2 = ValueAnimator.ofObject(argbEvaluator2, objArr2);
        int iLIZIZ = C1BUX.LIZIZ.LIZIZ(Boolean.FALSE, zIsNightMode, true);
        ArgbEvaluator argbEvaluator3 = new ArgbEvaluator();
        Object[] objArr3 = new Object[2];
        C855430XaM c855430XaM3 = this.g;
        if (zIsNightMode) {
            str4 = c855430XaM3.LJ;
        } else {
            str4 = c855430XaM3.LIZLLL;
        }
        objArr3[0] = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str4));
        objArr3[1] = Integer.valueOf(iLIZIZ);
        ValueAnimator valueAnimatorOfObject3 = ValueAnimator.ofObject(argbEvaluator3, objArr3);
        valueAnimatorOfObject.addUpdateListener(new AUListenerS205S0100000_20(this, 52));
        valueAnimatorOfObject2.addUpdateListener(new AUListenerS205S0100000_20(this, 53));
        valueAnimatorOfObject3.addUpdateListener(new AUListenerS205S0100000_20(this, 54));
        TimonTransmit.android_animation_Animator_addListener(animatorSet2, new AnimatorListenerAdapter() { // from class: X.0XaN
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LJIIIZ(zIsNightMode);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LJIIIZ(zIsNightMode);
            }
        });
        animatorSet2.playTogether(valueAnimatorOfObject, valueAnimatorOfObject2, valueAnimatorOfObject3);
        animatorSet2.setStartDelay(this.g.LJFF);
        animatorSet2.setDuration(this.g.LJI);
        this.f8834m = animatorSet2;
        animatorSet2.start();
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.ui.BaseTabStageView
    public final void LIZJ(C1FJ0 disappear, C1FJ0 appear) {
        String str;
        String str2;
        GradientDrawable gradientDrawable;
        String str3;
        Intrinsics.checkNotNullParameter(disappear, "disappear");
        Intrinsics.checkNotNullParameter(appear, "appear");
        List<String> list = this.g.LJII;
        if (list != null && CollectionsKt___CollectionsKt.contains(list, getConfig().LIZJ) && this.g.LIZ) {
            int i = disappear.LIZ;
            if (i == 2 || i == 99) {
                Lazy lazy = C2FrameworkHelper.LIZJ;
                Keva keva = (Keva) lazy.getValue();
                String str4 = C2FrameworkHelper.LIZLLL;
                if (keva.getInt(str4, 0) < C2TopHeaderRefactor.LIZIZ().LJIIIIZZ()) {
                    ((Keva) lazy.getValue()).storeInt(str4, ((Keva) lazy.getValue()).getInt(str4, 0) + 1);
                    this.o = true;
                    boolean zIsNightMode = TiktokSkinHelper.isNightMode();
                    this.n = true;
                    RelativeLayout relativeLayout = this.h;
                    Drawable background = null;
                    if (relativeLayout != null) {
                        background = relativeLayout.getBackground();
                    }
                    if ((background instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) background) != null) {
                        C855430XaM c855430XaM = this.g;
                        if (zIsNightMode) {
                            str3 = c855430XaM.LIZJ;
                        } else {
                            str3 = c855430XaM.LIZIZ;
                        }
                        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str3));
                    }
                    Drawable drawable = this.i.getDrawable();
                    C855430XaM c855430XaM2 = this.g;
                    if (zIsNightMode) {
                        str = c855430XaM2.LJ;
                    } else {
                        str = c855430XaM2.LIZLLL;
                    }
                    DrawableCompat.setTint(drawable, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
                    DuxTextView duxTextView = this.j;
                    if (zIsNightMode) {
                        str2 = this.g.LJ;
                    } else {
                        str2 = this.g.LIZLLL;
                    }
                    duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2));
                    return;
                }
                this.o = false;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public IconTextEntranceStageView(Context context, IconTextEntranceConfig config, C855430XaM supportReverseConfig) {
        IHomePageUIConfigProcessor iHomePageUIConfigProcessorLIZ;
        boolean zBooleanValue;
        int iIntValue;
        LifecycleOwner lifecycleOwner;
        IHomeBottomTabAbility bottomTabAbility;
        C782350Ufm viewModel;
        MutableLiveData<Boolean> mutableLiveData;
        boolean zBooleanValue2;
        int iIntValue2;
        C782350Ufm viewModel2;
        MutableLiveData<Boolean> mutableLiveData2;
        Boolean value;
        super(context, config);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(supportReverseConfig, "supportReverseConfig");
        this.f = config;
        this.g = supportReverseConfig;
        this.k = "#14FFFFFF";
        this.l = "#0D161823";
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHomePageUIConfigProcessor.class, false);
        if (serviceFromMap != null) {
            iHomePageUIConfigProcessorLIZ = (IHomePageUIConfigProcessor) serviceFromMap;
        } else {
            iHomePageUIConfigProcessorLIZ = HomePageUIConfigProcessorImpl.LIZ();
        }
        IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility2 != null && (viewModel2 = bottomTabAbility2.getViewModel()) != null && (mutableLiveData2 = viewModel2.a) != null && (value = mutableLiveData2.getValue()) != null) {
            zBooleanValue = value.booleanValue();
        } else {
            zBooleanValue = false;
        }
        Integer num = getConfig().LJIIIZ;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        if (iIntValue == 0) {
            RelativeLayout relativeLayout = new RelativeLayout(context);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(13);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout, layoutParams);
            Boolean bool = getConfig().LJIIJ;
            if (bool != null) {
                zBooleanValue2 = bool.booleanValue();
            } else {
                zBooleanValue2 = false;
            }
            if (!zBooleanValue2) {
                float f = 4;
                relativeLayout.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            } else {
                float f2 = 4;
                relativeLayout.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            relativeLayout.setGravity(17);
            float f3 = 2;
            relativeLayout.setTranslationX(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            this.h = relativeLayout;
            Boolean bool2 = getConfig().LJIIJ;
            if (bool2 != null && bool2.booleanValue()) {
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(0);
                gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(zBooleanValue ? "#14FFFFFF" : "#0D161823"));
                relativeLayout.setBackground(gradientDrawable);
                ViewTreeObserver viewTreeObserver = relativeLayout.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0WNq
                        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                        public final void onGlobalLayout() {
                            Integer numValueOf;
                            GradientDrawable gradientDrawable2;
                            RelativeLayout relativeLayout2 = this.a.h;
                            Drawable background = null;
                            if (relativeLayout2 != null && (numValueOf = Integer.valueOf(relativeLayout2.getHeight())) != null && numValueOf.intValue() != 0) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.a.getViewTreeObserver(), this);
                                RelativeLayout relativeLayout3 = this.a.h;
                                if (relativeLayout3 != null) {
                                    background = relativeLayout3.getBackground();
                                }
                                if ((background instanceof GradientDrawable) && (gradientDrawable2 = (GradientDrawable) background) != null) {
                                    gradientDrawable2.setCornerRadius(numValueOf.intValue() / 2.0f);
                                }
                            }
                        }
                    });
                }
            }
            Integer num2 = getConfig().LJIIJJI;
            if (num2 != null) {
                iIntValue2 = num2.intValue();
            } else {
                iIntValue2 = 10;
            }
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iIntValue2 * iHomePageUIConfigProcessorLIZ.E3(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            AntiBurnDuxImageView antiBurnDuxImageView = new AntiBurnDuxImageView(context, null, 6, 0);
            antiBurnDuxImageView.setId(View.generateViewId());
            SceneContextHookUtil.setViewInvokePoint(antiBurnDuxImageView, "com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.ui.IconTextEntranceStageView.<init>()");
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(iRoundToInt, iRoundToInt);
            layoutParams2.addRule(15);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(antiBurnDuxImageView, layoutParams2);
            antiBurnDuxImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            if (zBooleanValue) {
                antiBurnDuxImageView.setImageDrawable(getConfig().LJIIL);
            } else {
                antiBurnDuxImageView.setImageDrawable(getConfig().LJIILIIL);
            }
            this.i = antiBurnDuxImageView;
            DuxTextView duxTextView = new DuxTextView(context, null, 0);
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams3.addRule(15);
            layoutParams3.addRule(1, antiBurnDuxImageView.getId());
            layoutParams3.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, layoutParams3);
            iHomePageUIConfigProcessorLIZ.v3(duxTextView);
            duxTextView.setMaxLines(1);
            duxTextView.setTypeface(duxTextView.getTypeface(), 1);
            duxTextView.setTextColor(C1BUX.LIZIZ.LIZIZ(Boolean.FALSE, zBooleanValue, true));
            String str = getConfig().LJIIIIZZ;
            duxTextView.setText(str != null ? str : "");
            this.j = duxTextView;
            relativeLayout.addView(antiBurnDuxImageView);
            relativeLayout.addView(duxTextView);
            addView(relativeLayout);
        } else {
            DuxTextView duxTextView2 = new DuxTextView(context, null, 0);
            duxTextView2.setId(View.generateViewId());
            SceneContextHookUtil.setViewInvokePoint(duxTextView2, "com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.ui.IconTextEntranceStageView.<init>()");
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams4.addRule(13);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView2, layoutParams4);
            iHomePageUIConfigProcessorLIZ.v3(duxTextView2);
            duxTextView2.setMaxLines(1);
            duxTextView2.setTypeface(duxTextView2.getTypeface(), 1);
            duxTextView2.setTextColor(C1BUX.LIZIZ.LIZIZ(Boolean.FALSE, zBooleanValue, true));
            String str2 = getConfig().LJIIIIZZ;
            duxTextView2.setText(str2 != null ? str2 : "");
            this.j = duxTextView2;
            int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8 * iHomePageUIConfigProcessorLIZ.E3(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            AntiBurnDuxImageView antiBurnDuxImageView2 = new AntiBurnDuxImageView(context, null, 6, 0);
            RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(iRoundToInt2, iRoundToInt2);
            layoutParams5.addRule(15);
            layoutParams5.addRule(1, duxTextView2.getId());
            layoutParams5.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(antiBurnDuxImageView2, layoutParams5);
            antiBurnDuxImageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
            if (zBooleanValue) {
                antiBurnDuxImageView2.setImageDrawable(getConfig().LJIIL);
            } else {
                antiBurnDuxImageView2.setImageDrawable(getConfig().LJIILIIL);
            }
            this.i = antiBurnDuxImageView2;
            addView(duxTextView2);
            addView(antiBurnDuxImageView2);
        }
        if ((context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null && (bottomTabAbility = EzHomePage.getBottomTabAbility()) != null && (viewModel = bottomTabAbility.getViewModel()) != null && (mutableLiveData = viewModel.a) != null) {
            mutableLiveData.observe(lifecycleOwner, new C507870Jp8(new ALambdaS904S0100000_20(this, 107)));
        }
    }
}
