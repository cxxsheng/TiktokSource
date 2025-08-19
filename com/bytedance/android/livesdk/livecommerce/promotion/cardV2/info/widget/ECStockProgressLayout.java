package com.bytedance.android.livesdk.livecommerce.promotion.cardV2.info.widget;

import X.C0XNL;
import android.content.Context;
import android.graphics.Paint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.info.widget.ECStockProgressLayout;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class ECStockProgressLayout extends FrameLayout {
    public ProgressBar a;
    public ImageView b;
    public TextView c;
    public TextView d;
    public final Lazy e;
    public float f;

    private final void setTxStockDes(String str) {
        TextView textView = this.c;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvStockProgressDes");
            textView = null;
        }
        textView.setContentDescription(str);
        if (TextUtils.isEmpty(str)) {
            TextView textView3 = this.c;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvStockProgressDes");
            } else {
                textView2 = textView3;
            }
            textView2.setVisibility(8);
            return;
        }
        TextView textView4 = this.c;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvStockProgressDes");
            textView4 = null;
        }
        textView4.setVisibility(0);
        TextView textView5 = this.c;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvStockProgressDes");
        } else {
            textView2 = textView5;
        }
        textView2.setText(str);
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro17.car6.inf7.w.ECStockProgressLayout", "com_bytedance_android_livesdk_livecommerce_promotion_cardV2_info_widget_ECStockProgressLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void setLabel(String str) {
        TextView textView = this.d;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("svStockLabel");
            textView = null;
        }
        textView.setContentDescription(str);
        if (TextUtils.isEmpty(str)) {
            TextView textView3 = this.d;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("svStockLabel");
            } else {
                textView2 = textView3;
            }
            textView2.setVisibility(4);
            return;
        }
        TextView textView4 = this.d;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("svStockLabel");
            textView4 = null;
        }
        if (Intrinsics.areEqual(textView4.getText(), str)) {
            TextView textView5 = this.d;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("svStockLabel");
                textView5 = null;
            }
            if (textView5.getVisibility() == 0) {
                return;
            }
        }
        TextView textView6 = this.d;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("svStockLabel");
            textView6 = null;
        }
        textView6.setText(str);
        TextView textView7 = this.d;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("svStockLabel");
        } else {
            textView2 = textView7;
        }
        textView2.setVisibility(4);
    }

    public final void LIZ(float f) {
        FrameLayout.LayoutParams layoutParams;
        ProgressBar progressBar = this.a;
        ImageView imageView = null;
        if (progressBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            progressBar = null;
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        progressBar.setProgressDrawable(PluginResourcesKt.drawable(context, R.drawable.__res_0x7f081aeb));
        ImageView imageView2 = this.b;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivProgressBackground");
            imageView2 = null;
        }
        ViewGroup.LayoutParams layoutParams2 = imageView2.getLayoutParams();
        if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
            layoutParams.width = (int) f;
            ImageView imageView3 = this.b;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivProgressBackground");
                imageView3 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView3, layoutParams);
            ImageView imageView4 = this.b;
            if (imageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivProgressBackground");
            } else {
                imageView = imageView4;
            }
            imageView.setVisibility(0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECStockProgressLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d3495, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.g2a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (ProgressBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.grk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.g___res_0x7f0a334b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.gz9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(176));
        this.f = 10.0f;
    }

    public final void LIZIZ(final String str, final Float f, String str2) {
        setLabel(str2);
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0OE3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int i;
                float fFloatValue;
                if (!((Boolean) this.a.e.getValue()).booleanValue()) {
                    i = 48;
                } else {
                    i = 68;
                }
                int iLIZJ = UtilityKotlinExtentionsKt.LIZJ(Integer.valueOf(i));
                Float f2 = f;
                TextView textView = null;
                if (f2 != null) {
                    if (f2.floatValue() <= 10.0f) {
                        fFloatValue = iLIZJ;
                        float width = fFloatValue / this.a.getWidth();
                        ProgressBar progressBar = this.a.a;
                        if (progressBar == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                            progressBar = null;
                        }
                        progressBar.setProgress((int) (width * 100));
                        this.a.LIZ(fFloatValue);
                    } else {
                        float f3 = iLIZJ;
                        fFloatValue = f3 + (((f.floatValue() - 10) / 90) * (this.a.getWidth() - f3));
                        ProgressBar progressBar2 = this.a.a;
                        if (progressBar2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                            progressBar2 = null;
                        }
                        progressBar2.setProgress((int) ((fFloatValue / this.a.getWidth()) * 100));
                        this.a.LIZ(fFloatValue);
                    }
                } else {
                    fFloatValue = 0.0f;
                }
                TextView textView2 = this.a.d;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("svStockLabel");
                    textView2 = null;
                }
                if (fFloatValue >= textView2.getLeft()) {
                    TextView textView3 = this.a.d;
                    if (textView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("svStockLabel");
                        textView3 = null;
                    }
                    textView3.setVisibility(4);
                } else {
                    TextView textView4 = this.a.d;
                    if (textView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("svStockLabel");
                        textView4 = null;
                    }
                    textView4.setVisibility(0);
                }
                String str3 = str;
                if (str3 != null && str3.length() > 3) {
                    ECStockProgressLayout eCStockProgressLayout = this.a;
                    TextView textView5 = eCStockProgressLayout.c;
                    if (textView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvStockProgressDes");
                        textView5 = null;
                    }
                    if (textView5.getPaint().measureText(str3) + (UtilityKotlinExtentionsKt.LIZJ(8) * 2) > fFloatValue) {
                        Integer numValueOf = Integer.valueOf((int) eCStockProgressLayout.f);
                        if (numValueOf.intValue() > 1) {
                            int iIntValue = numValueOf.intValue();
                            int i2 = C0OE5.LIZ;
                            int iLIZJ2 = ((int) fFloatValue) - (UtilityKotlinExtentionsKt.LIZJ(8) * 2);
                            TextView textView6 = eCStockProgressLayout.c;
                            if (textView6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("tvStockProgressDes");
                            } else {
                                textView = textView6;
                            }
                            Intrinsics.checkNotNullParameter(textView, "textView");
                            if (1 <= iIntValue) {
                                while (true) {
                                    Paint paint = new Paint();
                                    float f4 = iIntValue;
                                    paint.setTextSize(C0OE5.LIZIZ(f4));
                                    if (iLIZJ2 > paint.measureText(str3)) {
                                        textView.setTextSize(1, f4);
                                        return;
                                    } else if (iIntValue == 1) {
                                        break;
                                    } else {
                                        iIntValue--;
                                    }
                                }
                            }
                            textView.setTextSize(1);
                        }
                    }
                }
            }
        });
        setTxStockDes(str);
    }
}
