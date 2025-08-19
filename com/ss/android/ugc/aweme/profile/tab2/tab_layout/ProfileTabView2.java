package com.ss.android.ugc.aweme.profile.tab2.tab_layout;

import X.C0XNL;
import X.C1044620dBJ;
import X.C10SN;
import X.C564520LyJ;
import X.C853980XVh;
import android.R;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.indicator.IndicatorExternalsKt;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.experiment.ProfileLargeFontRefineExp;
import com.ss.android.ugc.aweme.experiment.ProfileTabSpaceUIOptExp;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public final class ProfileTabView2 extends ConstraintLayout implements C10SN {
    public TextView a;
    public ImageView b;
    public ImageView c;
    public ImageView d;
    public boolean e;

    public ProfileTabView2() {
        throw null;
    }

    public void setDescription(String str) {
    }

    @Override // X.C10SN
    public ImageView getQuickToTopView() {
        return this.c;
    }

    @Override // X.C10SN
    public ImageView getSortIcon() {
        return this.d;
    }

    @Override // X.C10SN
    public final boolean E() {
        ImageView imageView = this.c;
        if (imageView == null || imageView.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    @Override // X.C10SN
    public final void P0() {
        ImageView imageView = this.d;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    @Override // X.C10SN
    public final void W0() {
        ImageView imageView = this.d;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
    }

    @Override // X.C10SN
    public final void LJLJJLL() {
        if (this.e) {
            ImageView imageView = this.b;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            ImageView imageView2 = this.d;
            if (imageView2 != null) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView2, "rotation", 180.0f, 0.0f);
                objectAnimatorOfFloat.setDuration(200L);
                objectAnimatorOfFloat.start();
            }
            this.e = false;
        }
    }

    @Override // X.C10SN
    public final void LLJJLIIIJLLLLLLLZ() {
        if (!this.e) {
            ImageView imageView = this.b;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            ImageView imageView2 = this.d;
            if (imageView2 != null) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView2, "rotation", 0.0f, 180.0f);
                objectAnimatorOfFloat.setDuration(200L);
                objectAnimatorOfFloat.start();
            }
            this.e = true;
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        int iRoundToInt;
        int iLJIIZILJ;
        super.onFinishInflate();
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.text1);
        this.a = textView;
        C564520LyJ.LIZ(textView);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, com.ss.android.ugc.aweme.R.id.nc9);
        if (imageView != null) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            IndicatorExternalsKt.LIZ(imageView, ProfileLargeFontModeUtil.LJIIZILJ(15));
            C1044620dBJ.LJJJLL(imageView, ProfileLargeFontModeUtil.LJIIZILJ(24));
            imageView.setPadding(PandaViewUtils.LJIIL(-5.0f), 0, PandaViewUtils.LJIIL(-5.0f), 0);
        } else {
            imageView = null;
        }
        this.d = imageView;
        this.b = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, com.ss.android.ugc.aweme.R.id.my__res_0x7f0a5728);
        this.c = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, com.ss.android.ugc.aweme.R.id.neq);
        ImageView imageView2 = this.b;
        if (imageView2 != null) {
            C853980XVh c853980XVh = C853980XVh.LIZ;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            imageView2.setImageDrawable(c853980XVh.LIZ(context));
        }
        TextView textView2 = this.a;
        if (textView2 != null) {
            if (ProfileLargeFontRefineExp.LIZ()) {
                iLJIIZILJ = ProfileLargeFontModeUtil.LIZ.LIZIZ(15, 2, 4);
            } else {
                ProfileLargeFontModeUtil.LIZ.getClass();
                iLJIIZILJ = ProfileLargeFontModeUtil.LJIIZILJ(15);
            }
            textView2.setTextSize(0, iLJIIZILJ);
        }
        ViewExtensionFunctionsKt.setMargin(this.b, 0, 0, 0, 0);
        if (ProfileTabSpaceUIOptExp.LIZ()) {
            ImageView imageView3 = this.b;
            ProfileLargeFontModeUtil.LIZ.getClass();
            if (ProfileLargeFontModeUtil.LJIL() && ScreenUtils.getScreenWidth(AppContextManager.INSTANCE.getApplicationContext()) <= MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 600, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
                iRoundToInt = 0;
            } else {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            ViewExtensionFunctionsKt.setMargin(imageView3, iRoundToInt, 0, 0, 0);
        }
    }

    @Override // X.C10SN
    public void setText(String str) {
        TextView textView = this.a;
        if (textView != null) {
            textView.setText(str);
        }
    }

    @Override // X.C10SN
    public final void Y0(boolean z) {
        int i;
        ImageView imageView = this.b;
        if (imageView != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            imageView.setVisibility(i);
        }
        setTitleLockStatusForAccessibility(this.a);
    }

    private final void setTitleLockStatusForAccessibility(TextView textView) {
        if (textView == null) {
            return;
        }
        ImageView imageView = this.b;
        if (imageView != null && imageView.getVisibility() == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append((Object) textView.getText());
            sb.append("，仅自己可见");
            textView.setContentDescription(StringBuilderCache.release(sb));
            return;
        }
        textView.setContentDescription(textView.getText());
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab2.tab_layout.ProfileTabView2", "com_ss_android_ugc_aweme_profile_tab2_tab_layout_ProfileTabView2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C10SN
    public final boolean y8(boolean z) {
        if (E()) {
            return false;
        }
        ImageView imageView = this.c;
        if (imageView != null) {
            imageView.clearAnimation();
        }
        if (z) {
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
            alphaAnimation.setDuration(300L);
            ImageView imageView2 = this.c;
            if (imageView2 != null) {
                imageView2.startAnimation(alphaAnimation);
            }
        }
        ImageView imageView3 = this.c;
        if (imageView3 != null) {
            imageView3.setVisibility(0);
            return true;
        }
        return true;
    }

    @Override // X.C10SN
    public final void z8(boolean z) {
        if (!E()) {
            return;
        }
        ImageView imageView = this.c;
        if (imageView != null) {
            imageView.clearAnimation();
        }
        if (z) {
            AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
            alphaAnimation.setDuration(300L);
            alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: X.0XVf
                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationRepeat(Animation animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationStart(Animation animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationEnd(Animation animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    ImageView imageView2 = this.a.c;
                    if (imageView2 != null) {
                        imageView2.setVisibility(8);
                    }
                }
            });
            ImageView imageView2 = this.c;
            if (imageView2 != null) {
                imageView2.startAnimation(alphaAnimation);
                return;
            }
            return;
        }
        ImageView imageView3 = this.c;
        if (imageView3 == null) {
            return;
        }
        imageView3.setVisibility(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileTabView2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
