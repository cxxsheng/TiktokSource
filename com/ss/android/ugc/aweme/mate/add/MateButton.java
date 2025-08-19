package com.ss.android.ugc.aweme.mate.add;

import X.C0XNL;
import X.C1223040hp5;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import defpackage.v2;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class MateButton extends FrameLayout {
    public final FrameLayout a;
    public final TextView b;
    public final ImageView c;
    public final ImageView d;
    public MateButtonStyle e;
    public Drawable f;
    public Drawable g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MateButton(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MateButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final TextView getTextView() {
        return this.b;
    }

    public final void LIZ() {
        ViewGroup.LayoutParams layoutParams;
        FrameLayout.LayoutParams layoutParams2;
        int i = C1223040hp5.LIZ[this.e.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            FrameLayout frameLayout = this.a;
                            if (frameLayout != null) {
                                frameLayout.setBackgroundResource(R.drawable.__res_0x7f082133);
                            }
                            FrameLayout frameLayout2 = this.a;
                            if (frameLayout2 != null) {
                                layoutParams = frameLayout2.getLayoutParams();
                            } else {
                                layoutParams = null;
                            }
                            if (layoutParams instanceof FrameLayout.LayoutParams) {
                                layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                                if (layoutParams2 != null) {
                                    layoutParams2.width = -2;
                                }
                            } else {
                                layoutParams2 = null;
                            }
                            FrameLayout frameLayout3 = this.a;
                            if (frameLayout3 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout3, layoutParams2);
                            }
                            FrameLayout frameLayout4 = this.a;
                            if (frameLayout4 != null) {
                                frameLayout4.setPadding(DuxUnitExtensionKt.dp2px(12), 0, DuxUnitExtensionKt.dp2px(12), 0);
                            }
                            TextView textView = this.b;
                            if (textView != null) {
                                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0602da));
                            }
                            TextView textView2 = this.b;
                            if (textView2 != null) {
                                ViewExtensionFunctionsKt.setBold(textView2, true, false);
                            }
                            TextView textView3 = this.b;
                            if (textView3 != null) {
                                textView3.setTextSize(1, 14.0f);
                            }
                            ImageView imageView = this.c;
                            if (imageView != null) {
                                LIZIZ(imageView, this.f, R.color.__res_0x7f0602da);
                            }
                            ImageView imageView2 = this.d;
                            if (imageView2 != null) {
                                LIZIZ(imageView2, this.g, R.color.__res_0x7f0602da);
                                return;
                            }
                            return;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    FrameLayout frameLayout5 = this.a;
                    if (frameLayout5 != null) {
                        frameLayout5.setBackgroundResource(R.drawable.__res_0x7f082132);
                    }
                    TextView textView4 = this.b;
                    if (textView4 != null) {
                        textView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0602db));
                    }
                    ImageView imageView3 = this.c;
                    if (imageView3 != null) {
                        LIZIZ(imageView3, this.f, R.color.__res_0x7f0602db);
                    }
                    ImageView imageView4 = this.d;
                    if (imageView4 == null) {
                        return;
                    }
                    LIZIZ(imageView4, this.g, R.color.__res_0x7f0602db);
                    return;
                }
                FrameLayout frameLayout6 = this.a;
                if (frameLayout6 != null) {
                    frameLayout6.setBackgroundResource(R.drawable.__res_0x7f082131);
                }
                TextView textView5 = this.b;
                if (textView5 != null) {
                    textView5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.TextPrimary));
                }
                ImageView imageView5 = this.c;
                if (imageView5 != null) {
                    LIZIZ(imageView5, this.f, R.color.TextPrimary);
                }
                ImageView imageView6 = this.d;
                if (imageView6 == null) {
                    return;
                }
                LIZIZ(imageView6, this.g, R.color.TextPrimary);
                return;
            }
            FrameLayout frameLayout7 = this.a;
            if (frameLayout7 != null) {
                frameLayout7.setBackgroundResource(R.drawable.__res_0x7f082130);
            }
            TextView textView6 = this.b;
            if (textView6 != null) {
                textView6.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0602da));
            }
            ImageView imageView7 = this.c;
            if (imageView7 != null) {
                LIZIZ(imageView7, this.f, R.color.__res_0x7f0602da);
            }
            ImageView imageView8 = this.d;
            if (imageView8 == null) {
                return;
            }
            LIZIZ(imageView8, this.g, R.color.__res_0x7f0602da);
            return;
        }
        FrameLayout frameLayout8 = this.a;
        if (frameLayout8 != null) {
            frameLayout8.setBackgroundResource(R.drawable.__res_0x7f082134);
        }
        TextView textView7 = this.b;
        if (textView7 != null) {
            textView7.setTextColor(getResources().getColorStateList(R.color.__res_0x7f060c64));
        }
        ImageView imageView9 = this.c;
        if (imageView9 != null) {
            LIZJ(imageView9, this.f);
        }
        ImageView imageView10 = this.d;
        if (imageView10 == null) {
            return;
        }
        LIZJ(imageView10, this.g);
    }

    public final void setBackground(int i) {
        FrameLayout frameLayout = this.a;
        if (frameLayout != null) {
            frameLayout.setBackgroundResource(i);
        }
    }

    public final void setText(String str) {
        TextView textView = this.b;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public final void setStyle(MateButtonStyle newStyle) {
        Intrinsics.checkNotNullParameter(newStyle, "newStyle");
        this.e = newStyle;
        LIZ();
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        setEnabled(z);
        if (z) {
            FrameLayout frameLayout = this.a;
            if (frameLayout != null) {
                frameLayout.setAlpha(1.0f);
                return;
            }
            return;
        }
        FrameLayout frameLayout2 = this.a;
        if (frameLayout2 == null) {
            return;
        }
        frameLayout2.setAlpha(0.34f);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mat1.add25.MateButton", "com_ss_android_ugc_aweme_mate_add_MateButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZJ(ImageView imageView, Drawable drawable) {
        int i;
        if (drawable != null) {
            DrawableCompat.setTintList(drawable, ContextCompat.getColorStateList(getContext(), R.color.__res_0x7f060c64));
        }
        imageView.setImageDrawable(drawable);
        if (drawable != null) {
            i = 0;
        } else {
            i = 8;
        }
        imageView.setVisibility(i);
    }

    public final void LIZLLL(int i, Drawable drawable) {
        ViewGroup.LayoutParams layoutParams;
        this.f = drawable;
        ImageView imageView = this.c;
        if (imageView != null) {
            layoutParams = imageView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = i;
                layoutParams.height = i;
            }
        } else {
            layoutParams = null;
        }
        ImageView imageView2 = this.c;
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView2, layoutParams);
        }
        LIZ();
    }

    public final void LJ(int i, Drawable drawable) {
        ViewGroup.LayoutParams layoutParams;
        this.g = drawable;
        ImageView imageView = this.d;
        if (imageView != null) {
            layoutParams = imageView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = i;
                layoutParams.height = i;
            }
        } else {
            layoutParams = null;
        }
        ImageView imageView2 = this.d;
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView2, layoutParams);
        }
        LIZ();
    }

    public final void LIZIZ(ImageView imageView, Drawable drawable, int i) {
        int i2;
        if (drawable != null) {
            DrawableCompat.setTint(drawable, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), i));
        }
        imageView.setImageDrawable(drawable);
        if (drawable != null) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        imageView.setVisibility(i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = MateButtonStyle.STYLE_STRONG;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d132b, this);
        this.a = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ggv);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tv_title);
        this.c = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.kxy);
        this.d = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.kye);
        LIZ();
    }

    public /* synthetic */ MateButton(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }
}
