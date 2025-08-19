package com.ss.android.ugc.aweme.live.view;

import X.AbstractC288620BCv;
import X.AbstractC952640amx;
import X.C0XNL;
import X.C1FZO;
import X.C2226908hE;
import X.C952660amz;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.AnimationListener;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.live.view.LiveLifeAtmosphereAnimView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS547S0200000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public class LiveLifeAtmosphereAnimView extends AbstractC288620BCv implements View.OnAttachStateChangeListener {
    public static final C952660amz Companion = new Object() { // from class: X.0amz
    };
    public int animHeight;
    public int animType;
    public int animWidth;
    public AnimatedDrawable2 animatedDrawable2;
    public AnimatorSet animatorSet;
    public final ViewGroup content;
    public boolean isAnimating;
    public boolean isAnimatorLoadFinish;
    public final SmartImageView ivAnim;
    public final LinearLayout layoutTv;
    public AbstractC952640amx numCalculator;
    public Runnable smallBellRunnable;
    public final TextView tvBig;
    public final TextView tvSmall;

    public boolean com_ss_android_ugc_aweme_live_view_LiveLifeAtmosphereAnimView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // X.AbstractC288620BCv, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_ugc_aweme_live_view_LiveLifeAtmosphereAnimView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final void checkAndSetNumText() {
        AbstractC952640amx abstractC952640amx = this.numCalculator;
        if (abstractC952640amx == null) {
            return;
        }
        setTextWithAnimator(abstractC952640amx.LIZ());
    }

    public final void startAnim() {
        Animatable animatable;
        DraweeController controller = this.ivAnim.getController();
        AnimatedDrawable2 animatedDrawable2 = null;
        if (controller != null) {
            animatable = controller.getAnimatable();
        } else {
            animatable = null;
        }
        if (animatable instanceof AnimatedDrawable2) {
            animatedDrawable2 = (AnimatedDrawable2) animatable;
        }
        this.animatedDrawable2 = animatedDrawable2;
        if (animatedDrawable2 != null) {
            animatedDrawable2.setLoopCount(1);
            if (!animatedDrawable2.isRunning()) {
                animatedDrawable2.getLoopCount();
                animatedDrawable2.start();
                final int frameCount = animatedDrawable2.getFrameCount();
                final ALambdaS547S0200000_22 aLambdaS547S0200000_22 = new ALambdaS547S0200000_22(this, animatedDrawable2, 185);
                animatedDrawable2.setAnimationListener(new AnimationListener(frameCount, aLambdaS547S0200000_22) { // from class: X.0ams
                    public final int a;
                    public final Function0<Unit> b;
                    public int c;

                    @Override // com.facebook.fresco.animation.drawable.AnimationListener
                    public final void onAnimationRepeat(AnimatedDrawable2 animatedDrawable22) {
                    }

                    @Override // com.facebook.fresco.animation.drawable.AnimationListener
                    public final void onAnimationReset(AnimatedDrawable2 animatedDrawable22) {
                    }

                    @Override // com.facebook.fresco.animation.drawable.AnimationListener
                    public final void onAnimationStart(AnimatedDrawable2 animatedDrawable22) {
                    }

                    @Override // com.facebook.fresco.animation.drawable.AnimationListener
                    public final void onAnimationStop(AnimatedDrawable2 animatedDrawable22) {
                        if (animatedDrawable22 != null) {
                            animatedDrawable22.jumpToFrame(0);
                        }
                    }

                    {
                        Intrinsics.checkNotNullParameter(aLambdaS547S0200000_22, "onAnimationComplate");
                        this.a = frameCount;
                        this.b = aLambdaS547S0200000_22;
                        this.c = -1;
                    }

                    @Override // com.facebook.fresco.animation.drawable.AnimationListener
                    public final void onAnimationFrame(AnimatedDrawable2 animatedDrawable22, int i) {
                        if (this.c <= i && i < this.a - 1) {
                            this.c = i;
                        } else {
                            this.b.invoke();
                        }
                    }
                });
            }
        }
    }

    private final void changeBack() {
        String str;
        String str2;
        int i = this.animType;
        if (i != 1) {
            if (i != 2) {
                str = "#CCF18827";
                if (i != 1) {
                    if (i != 2) {
                        str2 = "#99F18827";
                    }
                }
                float fLIZIZ = C1FZO.LIZIZ(12.0f);
                int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
                GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2), 0});
                gradientDrawable.setCornerRadii(new float[]{fLIZIZ, fLIZIZ, 0.0f, 0.0f, 0.0f, 0.0f, fLIZIZ, fLIZIZ});
                setBackground(gradientDrawable);
            }
            str = "#CCFFB11A";
            str2 = "#99FFB11A";
            float fLIZIZ2 = C1FZO.LIZIZ(12.0f);
            int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
            GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2), 0});
            gradientDrawable2.setCornerRadii(new float[]{fLIZIZ2, fLIZIZ2, 0.0f, 0.0f, 0.0f, 0.0f, fLIZIZ2, fLIZIZ2});
            setBackground(gradientDrawable2);
        }
        str = "#CCFF45B5";
        str2 = "#B2FF45B5";
        float fLIZIZ22 = C1FZO.LIZIZ(12.0f);
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
        GradientDrawable gradientDrawable22 = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor22, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor22, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor22, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2), 0});
        gradientDrawable22.setCornerRadii(new float[]{fLIZIZ22, fLIZIZ22, 0.0f, 0.0f, 0.0f, 0.0f, fLIZIZ22, fLIZIZ22});
        setBackground(gradientDrawable22);
    }

    private final void startTvAnim() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.layoutTv, "scaleX", 1.0f, 1.1f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.layoutTv, "scaleY", 1.0f, 1.1f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0amu
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.animatorSet = null;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.isAnimating = true;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.checkAndSetNumText();
                LiveLifeAtmosphereAnimView liveLifeAtmosphereAnimView = this.a;
                liveLifeAtmosphereAnimView.isAnimating = false;
                liveLifeAtmosphereAnimView.animatorSet = null;
            }
        });
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.setDuration(300L);
        this.animatorSet = animatorSet;
        animatorSet.start();
    }

    private final void checkWidthScale() {
        float fMeasureText;
        float f;
        float fLIZIZ = C1FZO.LIZIZ(112);
        float fLIZIZ2 = C1FZO.LIZIZ(24);
        float f2 = 10;
        this.tvSmall.setTextSize(0, C1FZO.LIZIZ(f2));
        float f3 = 18;
        this.tvBig.setTextSize(0, C1FZO.LIZIZ(f3));
        float fMeasureText2 = this.tvBig.getPaint().measureText(this.tvBig.getText().toString());
        if (this.animType == 3) {
            fMeasureText = 0.0f;
        } else {
            fMeasureText = this.tvSmall.getPaint().measureText(this.tvSmall.getText().toString());
        }
        float f4 = (this.animWidth * fLIZIZ2) / this.animHeight;
        float fLIZIZ3 = f4 + fMeasureText2 + fMeasureText + C1FZO.LIZIZ(4.0f);
        if (fLIZIZ3 > fLIZIZ) {
            f = fLIZIZ / fLIZIZ3;
        } else {
            f = 1.0f;
        }
        ViewGroup.LayoutParams layoutParams = this.ivAnim.getLayoutParams();
        layoutParams.width = (int) (f4 * f);
        layoutParams.height = (int) (fLIZIZ2 * f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.ivAnim, layoutParams);
        this.tvSmall.setTextSize(0, C1FZO.LIZIZ(f2) * f);
        this.tvBig.setTextSize(0, C1FZO.LIZIZ(f3) * f);
        ViewGroup.LayoutParams layoutParams2 = this.tvSmall.getLayoutParams();
        layoutParams2.width = (int) ((fMeasureText * f) + C1FZO.LIZIZ(1.0f));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.tvSmall, layoutParams2);
        ViewGroup.LayoutParams layoutParams3 = this.tvBig.getLayoutParams();
        layoutParams3.width = (int) ((fMeasureText2 * f) + C1FZO.LIZIZ(2.0f));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.tvBig, layoutParams3);
    }

    private final void changeClip(Object obj) {
        ViewGroup viewGroup;
        if ((obj instanceof ViewGroup) && (viewGroup = (ViewGroup) obj) != null) {
            viewGroup.setClipChildren(false);
            viewGroup.setClipToPadding(false);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LiveLifeAtmosphereAnimView(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.AbstractC288620BCv
    public void changeAnimType(int i) {
        if (this.animType != i) {
            this.animType = i;
            int i2 = 0;
            this.isAnimatorLoadFinish = false;
            changeBack();
            TextView textView = this.tvSmall;
            if (i == 3) {
                i2 = 8;
            }
            textView.setVisibility(i2);
        }
    }

    public final void changeImageSize(ImageInfo imageInfo) {
        int height;
        int width = 0;
        if (imageInfo != null) {
            height = imageInfo.getHeight();
            width = imageInfo.getWidth();
        } else {
            height = 0;
        }
        this.animWidth = width;
        this.animHeight = height;
        checkWidthScale();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        AnimatorSet animatorSet = this.animatorSet;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.animatorSet = null;
        AnimatedDrawable2 animatedDrawable2 = this.animatedDrawable2;
        if (animatedDrawable2 != null) {
            animatedDrawable2.stop();
        }
        this.animatedDrawable2 = null;
        Runnable runnable = this.smallBellRunnable;
        if (runnable != null) {
            ThreadUtils.LIZ(runnable);
        }
    }

    @Override // X.AbstractC288620BCv
    public void setText(String textBig) {
        Intrinsics.checkNotNullParameter(textBig, "textBig");
        if (this.animType == 3) {
            this.tvBig.setText(textBig);
            checkWidthScale();
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View v) {
        ViewParent parent;
        Intrinsics.checkNotNullParameter(v, "v");
        changeClip(this.layoutTv);
        changeClip(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.content));
        changeClip(this);
        changeClip(getParent());
        ViewParent parent2 = getParent();
        if (parent2 != null) {
            parent = parent2.getParent();
        } else {
            parent = null;
        }
        changeClip(parent);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setTextWithAnimator(int r3) {
        /*
            r2 = this;
            int r1 = r2.animType
            r0 = 1
            if (r1 != r0) goto Ld
            if (r3 != 0) goto L2e
            r0 = 8
            r2.setVisibility(r0)
            return
        Ld:
            r0 = 2
            if (r1 != r0) goto L2e
            r0 = 999(0x3e7, float:1.4E-42)
            if (r3 <= r0) goto L2e
            java.lang.String r1 = "999+"
        L16:
            android.widget.TextView r0 = r2.tvBig
            java.lang.CharSequence r0 = r0.getText()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L2d
            android.widget.TextView r0 = r2.tvBig
            r0.setText(r1)
            r2.checkWidthScale()
            r2.startTvAnim()
        L2d:
            return
        L2e:
            java.lang.String r1 = java.lang.String.valueOf(r3)
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.view.LiveLifeAtmosphereAnimView.setTextWithAnimator(int):void");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LiveLifeAtmosphereAnimView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static boolean com_ss_android_ugc_aweme_live_view_LiveLifeAtmosphereAnimView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(LiveLifeAtmosphereAnimView liveLifeAtmosphereAnimView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(liveLifeAtmosphereAnimView.com_ss_android_ugc_aweme_live_view_LiveLifeAtmosphereAnimView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, liveLifeAtmosphereAnimView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.v.LiveLifeAtmosphereAnimView", "com_ss_android_ugc_aweme_live_view_LiveLifeAtmosphereAnimView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.AbstractC288620BCv
    public void setIcon(String str, List<String> list) {
        if (this.isAnimatorLoadFinish) {
            return;
        }
        setAlpha(0.0f);
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new C2226908hE(str, list));
        lightenImageRequestBuilderLoad.callerId("LiveLifeAtmosphereAnimView");
        lightenImageRequestBuilderLoad.into(this.ivAnim);
        lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
        lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.0amt
            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onFailed(Uri uri, View view, Throwable th) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                if (view == null) {
                    return;
                }
                this.LIZIZ.setAlpha(1.0f);
                LiveLifeAtmosphereAnimView liveLifeAtmosphereAnimView = this.LIZIZ;
                liveLifeAtmosphereAnimView.isAnimatorLoadFinish = true;
                liveLifeAtmosphereAnimView.changeImageSize(imageInfo);
                this.LIZIZ.startAnim();
            }
        });
    }

    @Override // X.AbstractC288620BCv
    public void setNum(int i, boolean z) {
        AbstractC952640amx abstractC952640amx;
        int i2 = this.animType;
        if (i2 == 3) {
            return;
        }
        if (this.numCalculator == null || z) {
            if (i2 != 1) {
                if (i2 != 2) {
                    abstractC952640amx = null;
                } else {
                    abstractC952640amx = new AbstractC952640amx() { // from class: X.0amw
                        @Override // X.AbstractC952640amx
                        public final void LIZIZ(int i3) {
                            if (i3 > 999) {
                                i3 = 1000;
                            }
                            int i4 = this.LIZ;
                            if (i3 > i4 || i4 == -1) {
                                this.LIZ = i3;
                                int i5 = this.LIZIZ;
                                if (i5 == -1) {
                                    this.LIZIZ = i3;
                                    Function1<? super Integer, Unit> function1 = this.LIZLLL;
                                    if (function1 != null) {
                                        function1.invoke(Integer.valueOf(i3));
                                        return;
                                    }
                                    return;
                                }
                                int iAbs = Math.abs(i3 - i5);
                                if (iAbs > 10) {
                                    this.LIZJ = 10;
                                } else {
                                    this.LIZJ = iAbs;
                                }
                            }
                        }
                    };
                }
            } else {
                abstractC952640amx = new AbstractC952640amx() { // from class: X.0amv
                    @Override // X.AbstractC952640amx
                    public final void LIZIZ(int i3) {
                        int i4 = this.LIZ;
                        if (i3 < i4 || i4 == -1) {
                            this.LIZ = i3;
                            int i5 = this.LIZIZ;
                            if (i5 == -1) {
                                this.LIZIZ = i3;
                                Function1<? super Integer, Unit> function1 = this.LIZLLL;
                                if (function1 != null) {
                                    function1.invoke(Integer.valueOf(i3));
                                    return;
                                }
                                return;
                            }
                            int iAbs = Math.abs(i3 - i5);
                            if (iAbs > 10) {
                                this.LIZJ = 10;
                            } else {
                                this.LIZJ = iAbs;
                            }
                            Function1<? super Integer, Unit> function12 = this.LIZLLL;
                            if (function12 == null) {
                                return;
                            }
                            function12.invoke(Integer.valueOf(LIZ()));
                        }
                    }
                };
            }
            this.numCalculator = abstractC952640amx;
            if (z) {
                this.tvBig.setText("");
            }
            AbstractC952640amx abstractC952640amx2 = this.numCalculator;
            if (abstractC952640amx2 != null) {
                abstractC952640amx2.LIZLLL = new ALambdaS906S0100000_22(this, 610);
            }
        }
        AbstractC952640amx abstractC952640amx3 = this.numCalculator;
        if (abstractC952640amx3 != null) {
            abstractC952640amx3.LIZIZ(i);
        }
        if (!this.isAnimating) {
            checkAndSetNumText();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveLifeAtmosphereAnimView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2247, this);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        this.content = (ViewGroup) viewInflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.mkf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.ivAnim = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2_e_res_0x7f0abe42);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.tvSmall = textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1r9_res_0x7f0ab49e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.tvBig = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ojg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.layoutTv = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        textView.setText("x");
        addOnAttachStateChangeListener(this);
        setAlpha(0.0f);
    }
}
