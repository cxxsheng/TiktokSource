package com.ss.android.ugc.aweme.teen.host.service.eyeprotection;

import Y.AUListenerS22S0101000_4;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.core.widget.NestedScrollView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.interpolator.EaseOutInterpolator;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class EyeProtectionManager {
    public static final Lazy<EyeProtectionManager> LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(666));
    public static final Lazy<Keva> LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(667));
    public boolean LIZ = true;
    public boolean LIZIZ;
    public volatile boolean LIZJ;

    public final void LIZIZ() {
        boolean z = false;
        if (ComplianceServiceProvider.teenModeService().isTeenModeON() && LJ.getValue().getBoolean("is_eye_protection_open", false)) {
            z = true;
        }
        this.LIZJ = z;
    }

    public EyeProtectionManager() {
        this.LIZJ = ComplianceServiceProvider.teenModeService().isTeenModeON() && LJ.getValue().getBoolean("is_eye_protection_open", false);
    }

    public static void LIZLLL(View view, Drawable drawable) {
        if (drawable instanceof GradientDrawable) {
            GradientDrawable gradientDrawable = (GradientDrawable) drawable;
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            if (Build.VERSION.SDK_INT >= 24) {
                gradientDrawable2.setCornerRadius(gradientDrawable.getCornerRadius());
                try {
                    gradientDrawable2.setCornerRadii(gradientDrawable.getCornerRadii());
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.hos.se.ey.eye", "grad1dra1", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            gradientDrawable2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26FF9B0F"));
            view.setBackground(gradientDrawable2);
            return;
        }
        view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26FF9B0F"));
    }

    public final void LIZ(Activity activity, boolean z) {
        final View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        final Window window = activity.getWindow();
        if (window != null && (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.z65)) != null) {
            if (z) {
                AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
                alphaAnimation.setDuration(300L);
                alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: X.0Wlv
                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationRepeat(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationStart(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationEnd(Animation animation) {
                        if (!this.a.LIZIZ) {
                            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
                            final View view = viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById;
                            TimonTransmit.android_view_View_post(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, new Runnable() { // from class: X.03Ys
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    ViewGroup viewGroup3;
                                    ViewParent parent = view.getParent();
                                    if ((parent instanceof ViewGroup) && (viewGroup3 = (ViewGroup) parent) != null) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup3, view);
                                    }
                                }
                            });
                        }
                        this.a.LIZIZ = false;
                    }
                });
                viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.startAnimation(alphaAnimation);
            } else {
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
                if ((viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup) && (viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) != null) {
                    viewGroup2.setOnHierarchyChangeListener(null);
                }
                ViewParent parent = viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.getParent();
                if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById);
                }
            }
            this.LIZ = true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, android.view.View] */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, android.view.View, android.widget.FrameLayout] */
    public static void LIZJ(EyeProtectionManager eyeProtectionManager, Window window, DialogType dialogType, boolean z, int i) {
        final View view;
        Drawable background;
        ViewGroup viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        ViewGroup viewGroup4;
        ViewGroup viewGroup5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2;
        Drawable background2 = null;
        if ((i & 2) != 0) {
            dialogType = null;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        eyeProtectionManager.getClass();
        if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ?? Com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.z65);
            objectRef.element = Com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById;
            if (Com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById == 0) {
                ?? frameLayout = new FrameLayout(window.getContext());
                objectRef.element = frameLayout;
                frameLayout.setId(R.id.z65);
                SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.ss.android.ugc.aweme.teen.host.service.eyeprotection.EyeProtectionManager.openInternal()");
                ViewGroup viewGroup6 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, android.R.id.content);
                View view2 = (View) objectRef.element;
                if (viewGroup6 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup6, 0)) != null) {
                    background = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getBackground();
                } else {
                    background = null;
                }
                LIZLLL(view2, background);
                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                layoutParams.flags = 1080;
                layoutParams.width = -1;
                layoutParams.height = -1;
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
                if ((viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup) && (viewGroup5 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) != null) {
                    viewGroup5.setOnHierarchyChangeListener(new ViewGroup.OnHierarchyChangeListener() { // from class: X.0E5B
                        @Override // android.view.ViewGroup.OnHierarchyChangeListener
                        public final void onChildViewRemoved(View view3, View view4) {
                        }

                        @Override // android.view.ViewGroup.OnHierarchyChangeListener
                        public final void onChildViewAdded(View view3, View view4) {
                            ViewGroup viewGroup7;
                            View view5;
                            if ((view3 instanceof ViewGroup) && (viewGroup7 = (ViewGroup) view3) != null) {
                                Ref.ObjectRef<View> objectRef2 = objectRef;
                                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup7, viewGroup7.getChildCount() - 1).getId() != R.id.z65) {
                                    View view6 = objectRef2.element;
                                    if ((view6 instanceof View) && (view5 = view6) != null) {
                                        view5.bringToFront();
                                    }
                                }
                            }
                        }
                    });
                }
                if (dialogType == DialogType.INTERNAL_ALERT) {
                    View view3 = (View) objectRef.element;
                    LinearLayout linearLayout = new LinearLayout(window.getContext());
                    int iDip2Px = (int) UIUtils.dip2Px(window.getContext(), 45.0f);
                    int iDip2Px2 = (int) UIUtils.dip2Px(window.getContext(), 5.0f);
                    linearLayout.setPadding(iDip2Px, iDip2Px2, iDip2Px, iDip2Px2);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams);
                    linearLayout.addView(view3);
                    View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
                    if ((viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 instanceof FrameLayout) && (viewGroup4 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2) != null) {
                        viewGroup4.addView(linearLayout, layoutParams);
                        return;
                    }
                    return;
                }
                if (dialogType == DialogType.BOTTOM_SHEET) {
                    View view4 = (View) objectRef.element;
                    View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.ehu);
                    if ((viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById instanceof ViewGroup) && (viewGroup3 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById) != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup3, 0);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                            background2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getBackground();
                        }
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
                    }
                    LIZLLL(view4, background2);
                    if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof FrameLayout) && !(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof ScrollView) && !(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof HorizontalScrollView) && !(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof NestedScrollView)) {
                        ((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt).addView(view4, layoutParams);
                        return;
                    }
                    if ((viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById instanceof ScrollView) || (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById instanceof HorizontalScrollView) || (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById instanceof NestedScrollView) || !(viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById instanceof FrameLayout) || (viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById) == null) {
                        return;
                    }
                    viewGroup2.addView(view4, layoutParams);
                    return;
                }
                if (dialogType == DialogType.CANCELABLE_PROGRESS_DIALOG) {
                    if (Build.VERSION.SDK_INT < 24) {
                        return;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.root).setForeground(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26FF9B0F")));
                    return;
                }
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
                if ((viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView3 instanceof FrameLayout) && (viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView3) != null) {
                    viewGroup.addView((View) objectRef.element, layoutParams);
                }
                if (z) {
                    AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                    alphaAnimation.setDuration(300L);
                    ((View) objectRef.element).startAnimation(alphaAnimation);
                }
                if (eyeProtectionManager.LIZ) {
                    TrackerAttributionWrapper.LIZLLL("teen_eye_protection_cover_show", "com.ss.android.ugc.aweme.teen.host.service.eyeprotection.EyeProtectionManager", "com.ss.android.ugc.aweme.teen.host.service.eyeprotection.EyeProtectionManager", "openInternal", "(Landroid/view/Window;Lcom/ss/android/ugc/aweme/teen/api/constant/DialogType;Z)V", "0");
                    eyeProtectionManager.LIZ = false;
                }
            } else if (Com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.getAnimation() != null) {
                eyeProtectionManager.LIZIZ = true;
                ((View) objectRef.element).getAnimation().cancel();
            }
            if (dialogType != DialogType.DMT_DIALOG || (view = (View) objectRef.element) == null) {
                return;
            }
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.08G1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
                    Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
                    objectAnimatorOfFloat.setDuration(300L);
                    objectAnimatorOfFloat.addUpdateListener(new AUListenerS22S0101000_4((int) (view.getHeight() * 0.075f), view, 11));
                    objectAnimatorOfFloat.setInterpolator(new EaseOutInterpolator());
                    objectAnimatorOfFloat.start();
                }
            });
        }
    }
}
