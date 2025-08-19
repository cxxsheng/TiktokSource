package com.ss.android.ugc.aweme.homepage.tab.top.shadow;

import X.C0MLG;
import X.C0XNL;
import X.C2181041AHj;
import X.C562250Lue;
import X.C818160VwR;
import X.InterfaceC2181211AIa;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.ui.visibility.VisibilityControlledFrameLayout;
import com.ss.android.ugc.aweme.homepage.experiment.TopCoverOpt;
import com.ss.android.ugc.aweme.shadow.config.HpTopShadowDisable;
import com.ss.android.ugc.aweme.shadow.config.HpVideoTopShadowConfig;
import defpackage.v2;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class TopShadowViewProxy extends VisibilityControlledFrameLayout {
    public final InterfaceC2181211AIa g;
    public final boolean h;

    public final InterfaceC2181211AIa getShadowContainer() {
        return this.g;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        this.g.setBackground(drawable);
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.visibility.VisibilityControlledFrameLayout, android.view.View
    public void setVisibility(int i) {
        if (!this.h) {
            super.setVisibility(8);
        } else {
            super.setVisibility(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.visibility.VisibilityControlledFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.tab.top5.shadow.TopShadowViewProxy", "com_ss_android_ugc_aweme_homepage_tab_top_shadow_TopShadowViewProxy_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        ViewGroup.LayoutParams layoutParamsLIZIZ = this.g.LIZIZ(layoutParams);
        if (layoutParamsLIZIZ == null) {
            return;
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            synchronized (C818160VwR.g) {
                super.setLayoutParams(layoutParamsLIZIZ);
            }
            return;
        }
        super.setLayoutParams(layoutParamsLIZIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TopShadowViewProxy(Context context, AttributeSet attributeSet) {
        InterfaceC2181211AIa c0mlg;
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        switch (((Number) TopCoverOpt.LIZ.getValue()).intValue()) {
            case 1:
                final Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                c0mlg = new InterfaceC2181211AIa(context2) { // from class: X.0Lub
                    public final float LIZ;
                    public final ImageView LIZIZ;

                    @Override // X.InterfaceC2181211AIa
                    public final void setBackground(Drawable drawable) {
                    }

                    @Override // X.InterfaceC2181211AIa
                    public final void LIZ(ViewGroup parent) {
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        parent.addView(this.LIZIZ);
                    }

                    @Override // X.InterfaceC2181211AIa
                    public final ViewGroup.LayoutParams LIZIZ(ViewGroup.LayoutParams layoutParams) {
                        if (layoutParams == null) {
                            return null;
                        }
                        int i = layoutParams.height;
                        float f = this.LIZ;
                        if (i < ((int) f)) {
                            layoutParams.height = (int) f;
                        }
                        return layoutParams;
                    }

                    {
                        Intrinsics.checkNotNullParameter(context2, "context");
                        float fLIZIZ = C085A.LIZIZ(42) + UIUtils.getStatusBarHeight(context2);
                        float fLIZIZ2 = C085A.LIZIZ(22) + fLIZIZ;
                        this.LIZ = fLIZIZ2;
                        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context2.getResources(), R.color.__res_0x7f060261);
                        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context2.getResources(), R.color.__res_0x7f060e2a);
                        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context2.getResources(), R.color.Transparent);
                        ImageView imageView = new ImageView(context2);
                        this.LIZIZ = imageView;
                        final LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, fLIZIZ2, new int[]{iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor3}, new float[]{0.0f, fLIZIZ / fLIZIZ2, 1.0f}, Shader.TileMode.CLAMP);
                        imageView.setImageDrawable(new Drawable(linearGradient) { // from class: X.0Wko
                            public final Paint LIZ;

                            @Override // android.graphics.drawable.Drawable
                            @Deprecated(message = "Deprecated in Java", replaceWith = @ReplaceWith(expression = "PixelFormat.TRANSLUCENT", imports = {"android.graphics.PixelFormat"}))
                            public final int getOpacity() {
                                return -3;
                            }

                            @Override // android.graphics.drawable.Drawable
                            public final void setAlpha(int i) {
                                this.LIZ.setAlpha(i);
                            }

                            @Override // android.graphics.drawable.Drawable
                            public final void setColorFilter(ColorFilter colorFilter) {
                                this.LIZ.setColorFilter(colorFilter);
                            }

                            @Override // android.graphics.drawable.Drawable
                            public final void draw(Canvas canvas) {
                                Intrinsics.checkNotNullParameter(canvas, "canvas");
                                canvas.drawPaint(this.LIZ);
                            }

                            {
                                Intrinsics.checkNotNullParameter(linearGradient, "linearGradient");
                                Paint paint = new Paint();
                                this.LIZ = paint;
                                paint.setShader(linearGradient);
                            }
                        });
                    }
                };
                break;
            case 2:
                Context context3 = getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                c0mlg = new C2181041AHj(context3);
                break;
            case 3:
                Context context4 = getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                c0mlg = new C0MLG(context4);
                break;
            case 4:
                final Context context5 = getContext();
                Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                c0mlg = new C0MLG(context5) { // from class: X.0MLH
                    public final int LIZIZ;

                    @Override // X.C562250Lue, X.InterfaceC2181211AIa
                    public final ViewGroup.LayoutParams LIZIZ(ViewGroup.LayoutParams layoutParams) {
                        if (layoutParams == null) {
                            return null;
                        }
                        int i = layoutParams.height + this.LIZIZ;
                        if (i > 0) {
                            layoutParams.height = i;
                        }
                        return layoutParams;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context5);
                        Intrinsics.checkNotNullParameter(context5, "context");
                        this.LIZIZ = (int) C085A.LIZIZ(12);
                    }
                };
                break;
            case 5:
                final Context context6 = getContext();
                Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                c0mlg = new C562250Lue(context6) { // from class: X.0Luf
                    public final int LIZIZ;

                    @Override // X.C562250Lue, X.InterfaceC2181211AIa
                    public final ViewGroup.LayoutParams LIZIZ(ViewGroup.LayoutParams layoutParams) {
                        if (layoutParams == null) {
                            return null;
                        }
                        int i = layoutParams.height - this.LIZIZ;
                        if (i > 0) {
                            layoutParams.height = i;
                        }
                        return layoutParams;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context6);
                        Intrinsics.checkNotNullParameter(context6, "context");
                        this.LIZIZ = (int) C085A.LIZIZ(8);
                    }
                };
                break;
            case 6:
                c0mlg = new InterfaceC2181211AIa() { // from class: X.1AHk
                    @Override // X.InterfaceC2181211AIa
                    public final void LIZ(ViewGroup parent) {
                        Intrinsics.checkNotNullParameter(parent, "parent");
                    }

                    @Override // X.InterfaceC2181211AIa
                    public final ViewGroup.LayoutParams LIZIZ(ViewGroup.LayoutParams layoutParams) {
                        return layoutParams;
                    }

                    @Override // X.InterfaceC2181211AIa
                    public final void setBackground(Drawable drawable) {
                    }
                };
                break;
            default:
                Context context7 = getContext();
                Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
                c0mlg = new C562250Lue(context7);
                break;
        }
        this.g = c0mlg;
        this.h = true;
        c0mlg.LIZ(this);
        if (HpVideoTopShadowConfig.LIZIZ()) {
            this.h = false;
            setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.visibility.VisibilityControlledFrameLayout
    public final boolean LIZLLL(int i, int i2, boolean z, boolean z2) {
        if (!this.h) {
            Lazy lazy = HpTopShadowDisable.LIZ;
            if (((Boolean) HpTopShadowDisable.LIZ.getValue()).booleanValue()) {
                return super.LIZLLL(8, i2, z, z2);
            }
        }
        return super.LIZLLL(i, i2, z, z2);
    }
}
