package com.bytedance.dux.dialog.alert;

import X.C1CMK;
import X.InterfaceC857550Xdm;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.IDuxImageLoadDelegate;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes43.dex */
public final class ImageStyleController implements StyleController {
    public final Context LIZ;
    public final int LIZIZ;
    public Drawable LIZJ;
    public String LIZLLL;
    public IDuxImageLoadDelegate LJ;
    public InterfaceC857550Xdm LJFF;
    public Integer LJI;
    public Integer LJII;
    public int LJIIIIZZ;
    public boolean LJIIIZ;
    public float LJIIJ;
    public final C1CMK LJIIJJI;

    @Override // com.bytedance.dux.dialog.alert.StyleController
    public final void attachToDialog(DuxAlertDialog dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
    }

    public final View LIZIZ() {
        IDuxImageLoadDelegate iDuxImageLoadDelegate;
        ImageView imageView = new ImageView(this.LIZ);
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        Drawable drawable = this.LIZJ;
        String str = this.LIZLLL;
        InterfaceC857550Xdm interfaceC857550Xdm = this.LJFF;
        if (interfaceC857550Xdm != null) {
            interfaceC857550Xdm.loadTopImg(imageView);
        } else {
            if (drawable != null) {
                imageView.setImageDrawable(drawable);
                return imageView;
            }
            if (str != null && str.length() != 0 && (iDuxImageLoadDelegate = this.LJ) != null) {
                iDuxImageLoadDelegate.load(imageView, str);
                return imageView;
            }
        }
        return imageView;
    }

    public final Pair<Integer, Integer> LIZ() {
        int iIntValue;
        int iIntValue2;
        Integer numValueOf;
        Integer num = this.LJII;
        if (num != null) {
            if (this.LJIIJJI != null) {
                int i = this.LJIIIIZZ;
                if (i != 1 && i != 2) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, num.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
            } else {
                int i2 = this.LJIIIIZZ;
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            iIntValue = num.intValue();
                        } else {
                            iIntValue = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, num.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        }
                    } else {
                        iIntValue = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, num.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    }
                } else {
                    iIntValue = num.intValue();
                }
            }
        } else {
            iIntValue = 0;
        }
        Integer num2 = this.LJI;
        if (num2 != null) {
            if (this.LJIIJJI != null) {
                int i3 = this.LJIIIIZZ;
                if (i3 != 1 && i3 != 2) {
                    iIntValue2 = num2.intValue();
                } else {
                    iIntValue2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, num2.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
            } else {
                int i4 = this.LJIIIIZZ;
                if (i4 != 0) {
                    if (i4 != 1) {
                        if (i4 != 2) {
                            iIntValue2 = num2.intValue();
                        } else {
                            iIntValue2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, num2.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        }
                    } else {
                        iIntValue2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, num2.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    }
                } else {
                    iIntValue2 = num2.intValue();
                }
            }
        } else {
            iIntValue2 = 0;
        }
        Integer numValueOf2 = null;
        if (iIntValue > MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 280, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
            Integer num3 = 280;
            numValueOf = Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, num3.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            if (iIntValue2 > 0) {
                float f = iIntValue2 / iIntValue;
                numValueOf2 = f > 0.0f ? Integer.valueOf((int) (numValueOf.intValue() * f)) : Integer.valueOf(iIntValue2);
            }
        } else {
            numValueOf = Integer.valueOf(iIntValue);
            if (numValueOf.intValue() <= 0) {
                numValueOf = null;
            }
            Integer numValueOf3 = Integer.valueOf(iIntValue2);
            if (numValueOf3.intValue() > 0) {
                numValueOf2 = numValueOf3;
            }
        }
        return TuplesKt.to(numValueOf, numValueOf2);
    }

    public ImageStyleController(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = i;
        this.LJIIJ = 2.0f;
        this.LJIIJJI = C1CMK.LJIIIIZZ.LIZ(false);
    }

    @Override // com.bytedance.dux.dialog.alert.StyleController
    public final void attachToParent(final Context context, FrameLayout parent) {
        int iIntValue;
        FrameLayout frameLayout;
        int iIntValue2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        int iIntValue3 = -2;
        if (this.LIZIZ == 0) {
            Pair<Integer, Integer> pairLIZ = LIZ();
            Integer first = pairLIZ.getFirst();
            if (first != null) {
                iIntValue2 = first.intValue();
            } else {
                iIntValue2 = -2;
            }
            Integer second = pairLIZ.getSecond();
            if (second != null) {
                iIntValue3 = second.intValue();
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iIntValue2, iIntValue3);
            layoutParams.gravity = 1;
            layoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            parent.addView(LIZIZ(), layoutParams);
            return;
        }
        Pair<Integer, Integer> pairLIZ2 = LIZ();
        Integer first2 = pairLIZ2.getFirst();
        if (first2 != null) {
            iIntValue = first2.intValue();
        } else {
            iIntValue = -1;
        }
        Integer second2 = pairLIZ2.getSecond();
        if (second2 != null) {
            iIntValue3 = second2.intValue();
        }
        ViewGroup.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(iIntValue, iIntValue3);
        if (this.LJIIIZ) {
            frameLayout = new FrameLayout(context);
        } else {
            final float f = this.LJIIJ;
            frameLayout = new FrameLayout(f, context) { // from class: X.03xm
                public final float a;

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
                            CatcherTrace.reportThrowable(e, "c.b.du.di.ale1.ImageStyleController$FixRatioLayout", "com_bytedance_dux_dialog_alert_ImageStyleController$FixRatioLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context);
                    Intrinsics.checkNotNullParameter(context, "context");
                    this.a = f;
                }

                @Override // android.widget.FrameLayout, android.view.View
                public final void onMeasure(int i, int i2) {
                    super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (View.MeasureSpec.getSize(i) / this.a), 1073741824));
                }
            };
        }
        frameLayout.addView(LIZIZ(), new FrameLayout.LayoutParams(-1, -1));
        parent.addView(frameLayout, layoutParams2);
    }
}
