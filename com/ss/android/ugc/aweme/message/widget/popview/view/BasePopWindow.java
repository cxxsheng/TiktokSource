package com.ss.android.ugc.aweme.message.widget.popview.view;

import X.C1261570ipE;
import X.C1740710vI2;
import X.C1864460yVd;
import X.C851540XLx;
import X.InterpolatorC827910WTa;
import Y.ACListenerS40S0100000_2;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.helios.statichook.window.WindowViewHook;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.message.widget.popview.view.BasePopWindow;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public class BasePopWindow extends PopupWindow {
    public final Context LIZ;
    public int LIZIZ;
    public LinearLayout LIZJ;
    public View LIZLLL;
    public View LJ;
    public boolean LJFF;
    public ImageView LJI;
    public final WindowManager LJII;
    public C1864460yVd LJIIIIZZ;

    public int LJ() {
        return R.layout.__res_0x7f0d1b0f;
    }

    public final void LIZJ() {
        View view;
        C1864460yVd c1864460yVd = this.LJIIIIZZ;
        if (c1864460yVd != null && c1864460yVd.LJFF && (view = this.LJ) != null) {
            this.LJII.removeViewImmediate(view);
            this.LJ = null;
        }
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            super.dismiss();
            return;
        }
        if (C1261570ipE.LIZIZ()) {
            C851540XLx.LIZ(this);
        }
        super.dismiss();
    }

    public void LJFF() {
        LinearLayout linearLayout;
        ImageView imageView;
        View view = this.LIZLLL;
        ImageView imageView2 = null;
        if (view != null) {
            linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lpe);
        } else {
            linearLayout = null;
        }
        this.LIZJ = linearLayout;
        View view2 = this.LIZLLL;
        if (view2 != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.gc__res_0x7f0a2d85);
        } else {
            imageView = null;
        }
        if (imageView instanceof ImageView) {
            imageView2 = imageView;
        }
        this.LJI = imageView2;
        LJI(this.LIZIZ);
    }

    public final void LJIIIIZZ() {
        int i;
        this.LJIIIIZZ = LIZLLL();
        View viewInflate = LayoutInflater.from(this.LIZ).inflate(LJ(), (ViewGroup) null);
        this.LIZLLL = viewInflate;
        setContentView(viewInflate);
        C1864460yVd c1864460yVd = this.LJIIIIZZ;
        if (c1864460yVd != null) {
            i = c1864460yVd.LIZLLL;
        } else {
            i = 0;
        }
        setWidth(i);
        setHeight(-2);
        setFocusable(true);
        setOutsideTouchable(true);
        setBackgroundDrawable(new ColorDrawable());
        LJFF();
    }

    public C1864460yVd LIZLLL() {
        int iRoundToInt;
        C1864460yVd c1864460yVd = new C1864460yVd();
        c1864460yVd.LIZ = MathKt__MathJVMKt.roundToInt(UIUtils.dip2Px(C1740710vI2.LIZIZ(), 20.0f));
        if (this.LIZIZ == 2) {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(UIUtils.dip2Px(C1740710vI2.LIZIZ(), 77.0f));
        } else {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(UIUtils.dip2Px(C1740710vI2.LIZIZ(), 10.0f));
        }
        c1864460yVd.LIZIZ = iRoundToInt;
        c1864460yVd.LIZJ = MathKt__MathJVMKt.roundToInt(UIUtils.dip2Px(C1740710vI2.LIZIZ(), 8.0f));
        c1864460yVd.LIZLLL = MathKt__MathJVMKt.roundToInt(UIUtils.dip2Px(C1740710vI2.LIZIZ(), 180.0f));
        return c1864460yVd;
    }

    public final void LJIIIZ() {
        float f;
        C1864460yVd c1864460yVd;
        View contentView = getContentView();
        if (this.LIZIZ != 0 && (c1864460yVd = this.LJIIIIZZ) != null) {
            f = c1864460yVd.LIZLLL;
        } else {
            f = 0.0f;
        }
        contentView.setPivotX(f);
        getContentView().setPivotY(0.0f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getContentView(), "scaleX", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(getContentView(), "scaleY", 0.0f, 1.0f);
        if (this.LJIIIIZZ != null) {
            int i = this.LIZIZ;
            if (i != 0 && i != 2) {
                getContentView().setPivotX(r4.LIZLLL - ((r4.LIZJ + r4.LIZIZ) + (r4.LIZ / 2)));
            } else {
                getContentView().setPivotX(r4.LIZJ + r4.LIZIZ + (r4.LIZ / 2));
            }
        }
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(getContentView(), "alpha", 0.0f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
        animatorSet.setInterpolator(new InterpolatorC827910WTa(0.3f, 1.0f, 0.7f, 1.0f));
        animatorSet.setDuration(250L);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0yVc
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LJFF = false;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LJFF = false;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LJFF = true;
            }
        });
        animatorSet.start();
    }

    @Override // android.widget.PopupWindow
    public final void dismiss() {
        float f;
        C1864460yVd c1864460yVd;
        View view;
        if (this.LJFF) {
            return;
        }
        C1864460yVd c1864460yVd2 = this.LJIIIIZZ;
        if (c1864460yVd2 != null && c1864460yVd2.LJFF && (view = this.LJ) != null) {
            this.LJII.removeViewImmediate(view);
            this.LJ = null;
        }
        View contentView = getContentView();
        if (this.LIZIZ != 0 && (c1864460yVd = this.LJIIIIZZ) != null) {
            f = c1864460yVd.LIZLLL;
        } else {
            f = 0.0f;
        }
        contentView.setPivotX(f);
        getContentView().setPivotY(0.0f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getContentView(), "scaleX", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(getContentView(), "scaleY", 1.0f, 0.0f);
        if (this.LJIIIIZZ != null) {
            int i = this.LIZIZ;
            if (i != 0 && i != 2) {
                getContentView().setPivotX(r6.LIZLLL - ((r6.LIZJ + r6.LIZIZ) + (r6.LIZ / 2)));
            } else {
                getContentView().setPivotX(r6.LIZJ + r6.LIZIZ + (r6.LIZ / 2));
            }
        }
        getContentView().setPivotY(1.0f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(getContentView(), "alpha", 1.0f, 0.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat3, objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.setInterpolator(new InterpolatorC827910WTa(0.25f, 0.1f, 0.25f, 1.0f));
        animatorSet.setDuration(300L);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0yVb
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                BasePopWindow basePopWindow = this.a;
                basePopWindow.LJFF = false;
                basePopWindow.LIZJ();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                BasePopWindow basePopWindow = this.a;
                basePopWindow.LJFF = false;
                basePopWindow.LIZJ();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LJFF = true;
            }
        });
        animatorSet.start();
    }

    public final void LJII(View parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        LJIIIIZZ();
        if (!this.LJFF && !isShowing()) {
            if (parentView.getWindowToken() != null) {
                IBinder windowToken = parentView.getWindowToken();
                Intrinsics.checkNotNullExpressionValue(windowToken, "getWindowToken(...)");
                LIZ(windowToken);
            }
            int[] iArrLIZIZ = LIZIZ(this.LIZIZ, 0, parentView);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(this, parentView, 0, iArrLIZIZ[0], iArrLIZIZ[1]);
            LJIIIZ();
        }
    }

    public final void LIZ(IBinder iBinder) {
        C1864460yVd c1864460yVd;
        if (this.LJ == null && (c1864460yVd = this.LJIIIIZZ) != null && c1864460yVd.LJFF) {
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -1;
            layoutParams.format = -3;
            layoutParams.type = 1000;
            layoutParams.token = iBinder;
            layoutParams.flags = 65800;
            View view = new View(this.LIZ);
            this.LJ = view;
            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ, R.color.__res_0x7f060265));
            view.setFitsSystemWindows(false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 3134));
            view.setOnKeyListener(new View.OnKeyListener() { // from class: X.0kZS
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view2, int i, KeyEvent keyEvent) {
                    if (i == 4) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(this.a);
                        return true;
                    }
                    return false;
                }
            });
            WindowManager windowManager = this.LJII;
            View view2 = this.LJ;
            WindowViewHook.onWindowViewAdded(new Object[]{view2, layoutParams});
            windowManager.addView(view2, layoutParams);
        }
    }

    public final void LJI(int i) {
        RelativeLayout.LayoutParams layoutParams;
        int i2;
        int i3;
        int i4;
        int i5;
        this.LIZIZ = i;
        ImageView imageView = this.LJI;
        if (imageView != null) {
            ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
            if ((layoutParams2 instanceof RelativeLayout.LayoutParams) && (layoutParams = (RelativeLayout.LayoutParams) layoutParams2) != null) {
                int i6 = this.LIZIZ;
                if (i6 != 0 && i6 != 2) {
                    layoutParams.leftMargin = 0;
                    C1864460yVd c1864460yVd = this.LJIIIIZZ;
                    if (c1864460yVd != null) {
                        i4 = c1864460yVd.LIZIZ;
                    } else {
                        i4 = 0;
                    }
                    layoutParams.rightMargin = i4;
                    layoutParams.setMarginStart(0);
                    C1864460yVd c1864460yVd2 = this.LJIIIIZZ;
                    if (c1864460yVd2 != null) {
                        i5 = c1864460yVd2.LIZIZ;
                    } else {
                        i5 = 0;
                    }
                    layoutParams.setMarginEnd(i5);
                    layoutParams.addRule(20, 0);
                    layoutParams.addRule(21, -1);
                    layoutParams.addRule(9, 0);
                    layoutParams.addRule(11, -1);
                } else {
                    C1864460yVd c1864460yVd3 = this.LJIIIIZZ;
                    if (c1864460yVd3 != null) {
                        i2 = c1864460yVd3.LIZIZ;
                    } else {
                        i2 = 0;
                    }
                    layoutParams.leftMargin = i2;
                    layoutParams.rightMargin = 0;
                    if (c1864460yVd3 != null) {
                        i3 = c1864460yVd3.LIZIZ;
                    } else {
                        i3 = 0;
                    }
                    layoutParams.setMarginStart(i3);
                    layoutParams.setMarginEnd(0);
                    layoutParams.addRule(20, -1);
                    layoutParams.addRule(21, 0);
                    layoutParams.addRule(9, -1);
                    layoutParams.addRule(11, 0);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasePopWindow(Context mContext, int i) {
        super(mContext);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.LIZ = mContext;
        this.LIZIZ = i;
        Object systemService = mContext.getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.LJII = (WindowManager) systemService;
    }

    public final int[] LIZIZ(int i, int i2, View view) {
        int width;
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view, iArr);
        int[] iArr2 = new int[2];
        C1864460yVd c1864460yVd = this.LJIIIIZZ;
        if (c1864460yVd != null) {
            int i3 = c1864460yVd.LJ;
            if (i3 >= 0) {
                iArr2[0] = i3;
            } else {
                if (i == 0) {
                    width = iArr[0] + ((view.getWidth() / 2) - ((c1864460yVd.LIZJ + c1864460yVd.LIZIZ) + (c1864460yVd.LIZ / 2)));
                } else {
                    width = iArr[0] - ((c1864460yVd.LIZLLL - (view.getWidth() / 2)) - ((c1864460yVd.LIZJ + c1864460yVd.LIZIZ) + (c1864460yVd.LIZ / 2)));
                }
                iArr2[0] = width;
            }
            iArr2[1] = iArr[1] + view.getHeight() + i2;
        }
        return iArr2;
    }
}
